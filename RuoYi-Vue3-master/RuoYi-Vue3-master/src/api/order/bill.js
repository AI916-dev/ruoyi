import request from '@/utils/request'

// 查询【请填写功能名称】列表
export function listBill(query) {
  return request({
    url: '/system/bill/list',
    method: 'get',
    params: query
  })
}

// 查询【请填写功能名称】详细
export function getBill(id) {
  return request({
    url: '/system/bill/' + id,
    method: 'get'
  })
}

// 新增【请填写功能名称】
export function addBill(data) {
  return request({
    url: '/system/bill',
    method: 'post',
    data: data
  })
}

// 修改【请填写功能名称】
export function updateBill(data) {
  return request({
    url: '/system/bill',
    method: 'put',
    data: data
  })
}

// 删除【请填写功能名称】
export function delBill(id) {
  return request({
    url: '/system/bill/' + id,
    method: 'delete'
  })
}
