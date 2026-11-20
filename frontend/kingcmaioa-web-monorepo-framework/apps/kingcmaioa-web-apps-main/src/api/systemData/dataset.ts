import { defHttp } from '#/api/request';

enum Api {
  Prefix = '/api/system/Dataset',
}

// 获取数据集列表
export function getDatasetList(data) {
  return defHttp.get({ url: Api.Prefix, data });
}
// 新建数据集
export function create(data) {
  return defHttp.post({ url: Api.Prefix, data });
}
// 修改数据集
export function update(data) {
  return defHttp.put({ url: `${Api.Prefix}/${data.id}`, data });
}
// 获取数据集
export function getInfo(id) {
  return defHttp.get({ url: `${Api.Prefix}/${id}` });
}
// 删除数据集
export function delDataset(id) {
  return defHttp.delete({ url: `${Api.Prefix}/${id}` });
}
// 获取数据集数据
export function getDatasetRes(id, data = {}, errorMessageMode: any = 'message') {
  return defHttp.post({ url: `${Api.Prefix}/${id}/Actions/Preview`, data }, { errorMessageMode });
}
// 获取数据数据集参数
export function getDatasetParam(id) {
  return defHttp.get({ url: `${Api.Prefix}/GetParam/${id}` });
}
// 导出数据数据集数据
export function exportData(id) {
  return defHttp.get({ url: `${Api.Prefix}/${id}/Actions/Export` });
}
// 获取数据数据集调用日志列表
export function getDataSetLog(id, data) {
  return defHttp.get({ url: `${Api.Prefix}Log/${id}`, data });
}
// 复制接口数据
export function copy(id) {
  return defHttp.post({ url: `${Api.Prefix}/${id}/Actions/Copy` });
}
// 获取设计内容
export function getDatasetInfo(id) {
  return defHttp.get({ url: `${Api.Prefix}/${id}/get` });
}
// 保存设计内容
export function save(data) {
  return defHttp.post({ url: `${Api.Prefix}/${data.id}/save`, data });
}
// 根据数据集配置获取预览数据
export function getPreviewSql(data) {
  return defHttp.post({ url: `${Api.Prefix}/previewSql`, data });
}
// 根据数据集配置获取返回结果
export function getPreviewRes(data) {
  return defHttp.post({ url: `${Api.Prefix}/${data.id}/Actions/getRes`, data });
}
// 获取数据集列表(调用数据集时，带分页)
export function getDatasetSelectorList(data) {
  return defHttp.get({ url: `${Api.Prefix}/getList`, data });
}
// 获取数据集列表数据
export function getDatasetDataSelect(data) {
  return defHttp.post({ url: `${Api.Prefix}/${data.interfaceId}/Actions/List`, data });
}
// 获取多条数据集详情数据
export function getDatasetDataInfoByIds(id, data) {
  return defHttp.post({ url: `${Api.Prefix}/${id}/Actions/InfoByIds`, data });
}
// 获取数据集列表下拉框
export function getDatasetSelector() {
  return defHttp.get({ url: `${Api.Prefix}/Selector` });
}
// 根据数据集配置获取字段列表
export function getFields(data) {
  return defHttp.post({ url: `${Api.Prefix}/fields`, data });
}
