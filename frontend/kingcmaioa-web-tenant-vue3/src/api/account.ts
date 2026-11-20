import { defHttp } from '@/utils/http/axios';

enum Api {
  Prefix = '/api/tenant/account',
}

// 获取租户列表
export function getList(data) {
  return defHttp.get({ url: Api.Prefix + '/getList', data });
}

// 新建
export function createAccount(data) {
  return defHttp.post({ url: Api.Prefix, data });
}

// 修改
export function updateAccount(data) {
  return defHttp.put({ url: Api.Prefix + `/${data.id}`, data });
}

// 删除
export function delAccount(id) {
  return defHttp.delete({ url: Api.Prefix + `/${id}` });
}

// 详情
export function getInfo(id) {
  return defHttp.get({ url: Api.Prefix + `/${id}` });
}

//修改密码
export function updatePassword(data) {
  return defHttp.put({ url: Api.Prefix + `/ModifyPassword/${data.id}`, data });
}
