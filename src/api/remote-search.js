import request from '@/utils/request'

export function searchUser(name) {
  return request({
    // url: "/vue-element-admin/search/user",
    url: '',
    method: 'get',
    params: { name }
  })
}

export function transactionList(query) {
  console.log(1, 'transactionList')
  return request({
    // url: "/vue-element-admin/transaction/list",
    url: '',
    method: 'get',
    params: query
  })
}
