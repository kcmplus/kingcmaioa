import { defHttp } from '#/api/request';

enum Api {
  Prefix = '/api/system/Variate',
}

// 公有变量列表
export function getVariableList(data) {
  return defHttp.get({ url: Api.Prefix, data });
}
// 新建公有变量
export function createVariable(data) {
  return defHttp.post({ url: Api.Prefix, data });
}
// 修改公有变量
export function updateVariable(data) {
  return defHttp.put({ url: `${Api.Prefix}/${data.id}`, data });
}
// 获取公有变量
export function getVariable(id) {
  return defHttp.get({ url: `${Api.Prefix}/${id}` });
}
// 删除公有变量
export function delVariable(id) {
  return defHttp.delete({ url: `${Api.Prefix}/${id}` });
}
// 获取下拉列表
export function getVariableSelector(data = {}) {
  return defHttp.get({ url: `${Api.Prefix}/selector`, data });
}
// 获取系统变量列表
export function getSysVariableList(data = {}) {
  return defHttp.get({ url: `${Api.Prefix}/sysvariate`, data });
}
// 获取系统函数分类列表
export function getSysFuncCategoryList() {
  return defHttp.get({ url: `${Api.Prefix}/sysfunccategory` });
}
// 获取系统函数列表
export function getSysFunctionList(data) {
  return defHttp.get({ url: `${Api.Prefix}/${data.category}/sysfunc`, data });
}
// 获取系统函数树形列表
export function getSysFuncTree() {
  return defHttp.get({ url: `${Api.Prefix}/sysfunctree` });
}
