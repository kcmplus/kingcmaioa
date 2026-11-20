import { defHttp } from '@/utils/http/axios';

enum Api {
  Prefix = '/api/tenant',
}

// 获取租户列表
export function getList(data) {
  return defHttp.get({ url: Api.Prefix, data });
}

// 新建
export function createTenant(data) {
  return defHttp.post({ url: Api.Prefix, data });
}

// 修改
export function updateTenant(data) {
  return defHttp.put({ url: Api.Prefix + `/${data.id}`, data });
}

// 删除
export function delTenant(id, data) {
  return defHttp.delete({ url: Api.Prefix + `/${id}`, data });
}

// 详情
export function getInfo(id) {
  return defHttp.get({ url: Api.Prefix + `/${id}` });
}

// 测试连接
export function testConnection(data) {
  return defHttp.post({ url: Api.Prefix + '/Actions/Test', data });
}

//修改密码
export function updatePassword(data) {
  return defHttp.post({ url: Api.Prefix + `/${data.id}/ResetPassword`, data });
}

//获取菜单
export function getMenuInfo(id) {
  return defHttp.get({ url: Api.Prefix + `/${id}/Menu` });
}

//授权菜单
export function updateMenu(id, data) {
  return defHttp.post({ url: Api.Prefix + `/${id}/SaveMenu`, data });
}

//获取租户管理员信息
export function getAdminInfo(id) {
  return defHttp.get({ url: Api.Prefix + `/${id}/AdminInfo` });
}

//授权菜单
export function updateAdminInfo(id, data) {
  return defHttp.post({ url: Api.Prefix + `/${id}/UpdateAdminInfo`, data });
}
