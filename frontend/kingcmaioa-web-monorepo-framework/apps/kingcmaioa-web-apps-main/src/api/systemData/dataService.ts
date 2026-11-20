import { defHttp } from '#/api/request';

enum Api {
  Prefix = '/api/system/DataInterface',
}

// 获取接口列表(分页)
export function getList(data) {
  return defHttp.get({ url: Api.Prefix, data });
}
// 获取接口列表(分页带出参入参)
export function getDataServiceList(data) {
  return defHttp.get({ url: `${Api.Prefix}/getList`, data });
}
// 新建接口
export function create(data) {
  return defHttp.post({ url: Api.Prefix, data });
}
// 修改接口
export function update(data) {
  return defHttp.put({ url: `${Api.Prefix}/${data.id}`, data });
}
// 获取接口
export function getInfo(id) {
  return defHttp.get({ url: `${Api.Prefix}/${id}` });
}
// 删除接口
export function delDataService(id) {
  return defHttp.delete({ url: `${Api.Prefix}/${id}` });
}
// 复制接口数据
export function copy(id) {
  return defHttp.post({ url: `${Api.Prefix}/${id}/Actions/Copy` });
}
// 导出数据接口数据
export function exportData(id) {
  return defHttp.get({ url: `${Api.Prefix}/${id}/Actions/Export` });
}
// 获取设计内容
export function getDataServiceInfo(id) {
  return defHttp.get({ url: `${Api.Prefix}/${id}/get` });
}
// 保存设计内容
export function save(data) {
  return defHttp.post({ url: `${Api.Prefix}/${data.id}/save`, data });
}
// 获取接口数据
export function getDataServiceRes(id, data = {}, errorMessageMode: any = 'message') {
  return defHttp.post({ url: `${Api.Prefix}/${id}/Actions/Preview`, data }, { errorMessageMode });
}
// 获取数据接口参数
export function getDataServiceParam(id) {
  return defHttp.get({ url: `${Api.Prefix}/GetParam/${id}` });
}
