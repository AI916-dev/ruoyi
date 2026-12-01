# 用 Docker 在虚拟机里运行 RuoYi-Vue3 项目

> 适用对象：老师要求讲解 Docker，并以本若依前后端分离项目为例在虚拟机中完整跑起来。
> 本文基于当前项目实际配置编写（后端 8080、MySQL `ry-new`、Redis 6379）。

---

## 一、常见疑问：虚拟机里跑起来后，本地是不是就跑不了了？

**不会，本地照样能跑，两边互不冲突。**

- 虚拟机里的 Docker 容器占用的是**虚拟机自己的端口**（80 / 8080 / 3306 / 6379）。
- 你本地开发启动的服务占用的是**你电脑本机的端口**。
- 两套环境是完全隔离的，可以同时运行。访问时分别用：
  - 本地：`http://localhost`
  - 虚拟机：`http://虚拟机IP`

唯一要注意的是：如果你把虚拟机的端口做了端口转发到宿主机，并且宿主机本地也监听了同一个端口，才会冲突；正常情况下不会遇到。

---

## 二、需要先准备 Docker 文件吗？

**需要，而且本项目里一个都没有，必须自己写。**

当前项目里没有 `Dockerfile`、没有 `docker-compose.yml`。想把整个项目用 Docker 跑起来，至少要准备下面这些文件：

| 文件 | 作用 |
|---|---|
| `Dockerfile`（后端） | 把 Spring Boot 项目打成镜像 |
| `Dockerfile`（前端） | 把 Vue 项目构建并托管到 nginx |
| `nginx.conf` | 前端静态文件 + 接口反向代理 |
| `docker-compose.yml` | 一次性编排 MySQL、Redis、后端、前端 |

> 如果同学只是用 Docker 装了 MySQL / Redis，而项目本身用 `java -jar` + `npm run dev` 在虚拟机里跑，那就不需要这些文件。但既然老师让讲 Docker，通常是**整个项目容器化**，就按本文来。

---

## 三、给老师讲时可以这么说（核心概念）

- **镜像（Image）**：一个只读的“安装包”，里面带着运行环境和代码。类比：系统 ISO。
- **容器（Container）**：镜像跑起来的实例，互相隔离。类比：装好的虚拟机。
- **Dockerfile**：描述“怎么一步步做镜像”的脚本。
- **Docker Compose**：用一个 YAML 文件同时管理多个容器（数据库 + 后端 + 前端），并让它们能互相通信。

---

## 四、具体步骤

### 第 1 步：虚拟机里装 Docker

Ubuntu / CentOS 均可，装 Docker Engine + Docker Compose 插件。Ubuntu 示例：

```bash
curl -fsSL https://get.docker.com | sudo sh
sudo systemctl enable --now docker
docker --version
docker compose version
```

### 第 2 步：把项目整体拷到虚拟机

用 `scp`、共享文件夹或直接拖进去，最终虚拟机里要有：

- 前端：`RuoYi-Vue3-master`
- 后端：`RuoYi-Vue-springboot3`（包含 `sql/ry_20260417.sql` 和 `sql/quartz.sql`）

### 第 3 步：改后端配置（关键）

后端现在连的是 `localhost`，容器里必须改成 Compose 里的服务名。

修改 `ruoyi-admin/src/main/resources/application-druid.yml`：

```yaml
url: jdbc:mysql://mysql:3306/ry-new?useUnicode=true&characterEncoding=utf8&serverTimezone=GMT%2B8
username: root
password: 123456
```

修改 `ruoyi-admin/src/main/resources/application.yml`：

- `spring.data.redis.host: localhost` → `redis`
- `ruoyi.profile: D:/ruoyi/uploadPath` → `/home/ruoyi/uploadPath`

> 原理：在 Compose 网络里，服务名就是域名，`mysql` 指向 MySQL 容器，`redis` 指向 Redis 容器。

### 第 4 步：写后端 Dockerfile

在后端根目录新建 `Dockerfile`：

```dockerfile
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY . .
RUN mvn clean package -DskipTests

FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /app/ruoyi-admin/target/ruoyi-admin.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
```

### 第 5 步：写前端 Dockerfile

在前端根目录新建 `Dockerfile`（多阶段构建：Node 打包，nginx 运行）：

```dockerfile
FROM node:18-alpine AS build
WORKDIR /app
COPY package*.json ./
RUN npm install
COPY . .
RUN npm run build:prod

FROM nginx:alpine
COPY --from=build /app/dist /usr/share/nginx/html
COPY nginx.conf /etc/nginx/conf.d/default.conf
EXPOSE 80
```

### 第 6 步：写 nginx.conf

前端目录新建 `nginx.conf`，把 `/dev-api` 代理到后端：

```nginx
server {
    listen 80;
    location / {
        root /usr/share/nginx/html;
        try_files $uri $uri/ /index.html;
    }
    location /dev-api/ {
        proxy_pass http://backend:8080/;
    }
}
```

> 前端 `.env.production` 里的 `VITE_API_BASE_URL` 保持 `/dev-api`，才能对上这个代理。

### 第 7 步：写 docker-compose.yml

新建一个 `docker-compose.yml`（可放在统一目录，如 `docker/`）：

```yaml
services:
  mysql:
    image: mysql:8.0
    environment:
      MYSQL_ROOT_PASSWORD: 123456
      MYSQL_DATABASE: ry-new
    ports:
      - "3306:3306"
    volumes:
      - ./sql/ry_20260417.sql:/docker-entrypoint-initdb.d/1.sql
      - ./sql/quartz.sql:/docker-entrypoint-initdb.d/2.sql
      - mysql-data:/var/lib/mysql

  redis:
    image: redis:7-alpine
    ports:
      - "6379:6379"

  backend:
    build: ./RuoYi-Vue-springboot3
    ports:
      - "8080:8080"
    depends_on:
      - mysql
      - redis
    volumes:
      - ./uploadPath:/home/ruoyi/uploadPath

  frontend:
    build: ./RuoYi-Vue3-master
    ports:
      - "80:80"
    depends_on:
      - backend

volumes:
  mysql-data:
```

### 第 8 步：构建并启动

在 `docker-compose.yml` 所在目录执行：

```bash
docker compose up -d --build
```

第一次会拉镜像、装依赖、打包，慢一些。看日志：

```bash
docker compose logs -f backend
docker compose logs -f frontend
```

### 第 9 步：访问

浏览器打开虚拟机 IP：

- 前端：`http://虚拟机IP/`
- 后端接口：`http://虚拟机IP:8080/`
- 默认账号密码：`admin / admin123`

---

## 五、常用 Docker 命令

```bash
docker ps                 # 看正在跑的容器
docker compose ps         # 看 compose 管理的容器
docker compose down       # 停掉并删除容器
docker compose restart    # 重启
docker images             # 看镜像
docker exec -it 容器名 sh # 进入容器排查
```

---

## 六、老师追问“为什么用 Docker”可以这么说

以前要在每台机器装 JDK、Node、MySQL、Redis，版本不一致就各种问题；Docker 把环境和代码打包成镜像，**一次构建，到处运行**；Compose 再解决多服务编排，特别适合前后端分离项目。
