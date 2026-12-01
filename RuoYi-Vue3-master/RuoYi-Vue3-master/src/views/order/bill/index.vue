<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryRef" :inline="true" v-show="showSearch" label-width="68px">

      <el-form-item label="商品名称" prop="productName">
        <el-input
          v-model="queryParams.productName"
          placeholder="请输入商品名称"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="商品描述" prop="productDesc">
        <el-input
          v-model="queryParams.productDesc"
          placeholder="请输入商品描述"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
        <el-button icon="Refresh" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="Plus"
          @click="handleAdd"
          v-hasPermi="['system:bill:add']"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="Edit"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['system:bill:edit']"
        >修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="Delete"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['system:bill:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="Download"
          @click="handleExport"
          v-hasPermi="['system:bill:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="billList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="账单编码" align="center" prop="billCode" />
      <el-table-column label="商品名称" align="center" prop="productName" />
      <el-table-column label="商品描述" align="center" prop="productDesc" />
      <el-table-column label="商品单位" align="center" prop="productUnit" />
      <el-table-column label="商品数量" align="center" prop="productCount" />
      <el-table-column label="商品总额" align="center" prop="totalPrice" />
      <el-table-column label="是否支付" align="center" prop="isPayment">
        <template #default="scope">
          <dict-tag :options="bill_payment_status" :value="scope.row.isPayment" />
        </template>
      </el-table-column>
      <el-table-column label="创建时间" align="center" prop="creationDate" width="180">
        <template #default="scope">
          <span>{{ parseTime(scope.row.creationDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="供应商" align="center">
        <template #default="scope">
          {{ scope.row.provider && scope.row.provider.proName ? scope.row.provider.proName : '-' }}
        </template>
      </el-table-column>

      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template #default="scope">
          <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['system:bill:edit']">修改</el-button>
          <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['system:bill:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    
    <pagination
      v-show="total>0"
      :total="total"
      v-model:page="queryParams.pageNum"
      v-model:limit="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 添加或修改【请填写功能名称】对话框 -->
    <el-dialog :title="title" v-model="open" width="500px" append-to-body>
      <el-form ref="billRef" :model="form" :rules="rules" label-width="100px">
        <el-row>
          <el-col :span="24">
            <el-form-item label="商品名称" prop="productName">
              <el-input v-model="form.productName" placeholder="请输入商品名称" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="商品描述" prop="productDesc">
              <el-input v-model="form.productDesc" placeholder="请输入商品名称" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="商品数量" prop="productCount">
              <el-input v-model="form.productCount" placeholder="请输入商品数量" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="商品总额" prop="totalPrice">
              <el-input v-model="form.totalPrice" placeholder="请输入商品总额" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="是否支付" prop="isPayment">
              <el-radio-group v-model="form.isPayment">
                <el-radio
                    v-for="dict in bill_payment_status"
                    :key="dict.value"
                    :value="Number(dict.value)"
                >{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>

          </el-col>
          <el-col :span="24">
            <el-form-item label="供应商">
              <el-input v-model="form.provider.proName" placeholder="请选择供应商" readonly>
                <template #append>
                  <el-button icon="Search" @click="openProviderDialog">选择</el-button>
                </template>
              </el-input>
            </el-form-item>

          </el-col>
        </el-row>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button type="primary" @click="submitForm">确 定</el-button>
          <el-button @click="cancel">取 消</el-button>
        </div>
      </template>
    </el-dialog>
    <el-dialog title="选择供应商" v-model="providerOpen" width="800px" append-to-body>
      <el-form :model="providerQuery" :inline="true">
        <el-form-item label="供应商名称">
          <el-input
              v-model="providerQuery.proName"
              placeholder="请输入供应商名称"
              clearable
              @keyup.enter="getProviderList"
          />
        </el-form-item>
        <el-form-item label="供应商描述">
          <el-input
              v-model="providerQuery.proDesc"
              placeholder="请输入供应商描述"
              clearable
              @keyup.enter="getProviderList"
          />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" icon="Search" @click="getProviderList">搜索</el-button>
          <el-button icon="Refresh" @click="resetProviderQuery">重置</el-button>
        </el-form-item>
      </el-form>

      <el-table v-loading="providerLoading" :data="providerList">
        <el-table-column label="供应商编码" prop="proCode" />
        <el-table-column label="供应商名称" prop="proName" />
        <el-table-column label="供应商描述" prop="proDesc" />
        <el-table-column label="操作" width="80" align="center">
          <template #default="scope">
            <el-button link type="primary" @click="selectProvider(scope.row)">选择</el-button>
          </template>
        </el-table-column>
      </el-table>

      <pagination
          v-show="providerTotal > 0"
          :total="providerTotal"
          v-model:page="providerQuery.pageNum"
          v-model:limit="providerQuery.pageSize"
          @pagination="getProviderList"
      />
    </el-dialog>


  </div>
</template>

<script setup name="Bill">
import { listBill, getBill, delBill, addBill, updateBill } from "@/api/order/bill"
import { listPro } from "@/api/provider/pro"

const { proxy } = getCurrentInstance()
const { bill_payment_status } = proxy.useDict('bill_payment_status')

const billList = ref([])
const open = ref(false)
const loading = ref(true)
const showSearch = ref(true)
const ids = ref([])
const single = ref(true)
const multiple = ref(true)
const total = ref(0)
const title = ref("")

const data = reactive({
  form: {
    provider: {
      id: null,
      proName: null}
  },
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    billCode: undefined,
    productName: undefined,
    productDesc: undefined,
    productUnit: undefined,
    productCount: undefined,
    totalPrice: undefined,
    isPayment: undefined,
    providerId: undefined
  },
  rules: {
  }
})
const providerOpen = ref(false)
const providerLoading = ref(false)
const providerList = ref([])
const providerTotal = ref(0)

const providerQuery = reactive({
  pageNum: 1,
  pageSize: 10,
  proName: undefined,
  proDesc: undefined
})

const { queryParams, form, rules } = toRefs(data)


function openProviderDialog() {
  providerQuery.pageNum = 1
  providerOpen.value = true
  getProviderList()
}

function getProviderList() {
  providerLoading.value = true
  listPro(providerQuery).then(response => {
    providerList.value = response.rows
    providerTotal.value = response.total
    providerLoading.value = false
  }).catch(() => {
    providerLoading.value = false
  })
}

function resetProviderQuery() {
  providerQuery.proName = undefined
  providerQuery.proDesc = undefined
  providerQuery.pageNum = 1
  getProviderList()
}

function selectProvider(row) {
  form.value.providerId = row.id
  form.value.provider = {
    id: row.id,
    proName: row.proName
  }
  providerOpen.value = false
}

/** 查询【请填写功能名称】列表 */
function getList() {
  loading.value = true
  listBill(queryParams.value).then(response => {
    billList.value = response.rows
    total.value = response.total
    loading.value = false
  })
}

/** 取消按钮 */
function cancel() {
  open.value = false
  reset()
}

/** 表单重置 */
function reset() {
  form.value = {
    id: null,
    billCode: null,
    productName: null,
    productDesc: null,
    productUnit: null,
    productCount: null,
    totalPrice: null,
    isPayment: null,
    createdBy: null,
    creationDate: null,
    modifyBy: null,
    modifyDate: null,
    providerId: null,
    provider: { id: null, proName: null }
  }
  proxy.resetForm("billRef")
}

/** 搜索按钮操作 */
function handleQuery() {
  queryParams.value.pageNum = 1
  getList()
}

/** 重置按钮操作 */
function resetQuery() {
  proxy.resetForm("queryRef")
  handleQuery()
}

/** 多选框选中数据 */
function handleSelectionChange(selection) {
  ids.value = selection.map(item => item.id)
  single.value = selection.length != 1
  multiple.value = !selection.length
}

/** 新增按钮操作 */
function handleAdd() {
  reset()
  open.value = true
  title.value = "添加订单"
}

/** 修改按钮操作 */
function handleUpdate(row) {
  reset()
  const _id = row.id || ids.value
  getBill(_id).then(response => {
    form.value = response.data
    form.value.isPayment = Number(form.value.isPayment)
    form.value.provider = form.value.provider || {
      id: form.value.providerId,
      proName: null
    }
    open.value = true
    title.value = "修改订单"
  })
}

/** 提交按钮 */
function submitForm() {
  proxy.$refs["billRef"].validate(valid => {
    if (valid) {
      if (form.value.id != null) {
        updateBill(form.value).then(() => {
          proxy.$modal.msgSuccess("修改成功")
          open.value = false
          getList()
        })
      } else {
        addBill(form.value).then(() => {
          proxy.$modal.msgSuccess("新增成功")
          open.value = false
          getList()
        })
      }
    }
  })
}

/** 删除按钮操作 */
function handleDelete(row) {
  const _ids = row.id || ids.value
  proxy.$modal.confirm('是否确认删除【请填写功能名称】编号为"' + _ids + '"的数据项？').then(function() {
    return delBill(_ids)
  }).then(() => {
    getList()
    proxy.$modal.msgSuccess("删除成功")
  }).catch(() => {})
}

/** 导出按钮操作 */
function handleExport() {
  proxy.download('system/bill/export', {
    ...queryParams.value
  }, `bill_${new Date().getTime()}.xlsx`)
}

getList()
</script>
