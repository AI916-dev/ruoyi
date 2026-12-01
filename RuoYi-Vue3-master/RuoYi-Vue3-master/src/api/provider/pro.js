import request from '@/utils/request'

// 查询角色列表
export function listPro(query) {
    return request({
        url: '/provider/pro/list',
        method: 'get',
        params: query
    })
}
export function updatePro(data) {
    return request({
        url: '/provider/pro/update',
        method: 'put',
        data: data
    })
}
export function addPro(data) {
    return request({
        url: '/provider/pro/add',
        method: 'post',
        data: data
    })
}
// 查询供应商详细
export function getPro(proId) {
    return request({
        url: '/provider/pro/' + proId,
        method: 'get'
    })
}
// 删除供应商
export function delPro(proId) {
    return request({
        url: '/provider/pro/' + proId,
        method: 'delete'
    })
}

