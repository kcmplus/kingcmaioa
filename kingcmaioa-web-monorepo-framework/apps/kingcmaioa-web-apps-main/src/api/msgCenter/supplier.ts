import { defHttp } from '#/api/request';

enum Api {
  Prefix = '/api/message/Supplier',
}

// 获取供应商列表
export function getSupplierList(data) {
  return defHttp.get({ url: Api.Prefix, data });
}
// 新建供应商
export function create(data) {
  return defHttp.post({ url: Api.Prefix, data });
}
// 获取供应商下拉列表
export function getSupplierSelector(data) {
  return defHttp.get({ url: `${Api.Prefix}/Selector`, data });
}
// 供应商详情
export function getSupplierInfo(id) {
  return defHttp.get({ url: `${Api.Prefix}/${id}` });
}
// 修改供应商
export function update(data: { id: string }) {
  return defHttp.put({ url: `${Api.Prefix}/${data.id}`, data });
}
// 删除供应商
export function delSupplier(id) {
  return defHttp.delete({ url: `${Api.Prefix}/${id}` });
}
// 供应商模版列表
export function getSupplierTemplatelist(data) {
  return defHttp.get({ url: `${Api.Prefix}/TemplateList`, data });
}
// 供应商模版复制
export function copySupplier(id) {
  return defHttp.post({ url: `${Api.Prefix}/${id}/Actions/Copy` });
}
// 同步供应商模版列表
export function syncSupplierTemplate(data) {
  return defHttp.post({ url: `${Api.Prefix}/SyncTemplate`, data });
}
// 链接测试
export function testConnectSupplier(data) {
  return defHttp.post({ url: `${Api.Prefix}/TestConnect`, data });
}
// 修改供应商状态
export function updateSupplierState(data) {
  return defHttp.put({ url: `${Api.Prefix}/${data.id}/Actions/State`, data });
}
// 获取供应商模版变量列表
export function getVariableList(id) {
  return defHttp.get({ url: `${Api.Prefix}/${id}/VariableList` });
}
