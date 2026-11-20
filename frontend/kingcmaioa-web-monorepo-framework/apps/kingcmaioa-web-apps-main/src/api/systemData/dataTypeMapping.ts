import { defHttp } from '#/api/request';

enum Api {
  Prefix = '/api/system/DataTypeMapping',
}

// 获取控件映射列表
export function getDataTypeMappingList(data) {
  return defHttp.get({ url: Api.Prefix, data });
}
// 新建控件映射
export function create(data) {
  return defHttp.post({ url: Api.Prefix, data });
}
// 修改控件映射
export function update(data) {
  return defHttp.put({ url: `${Api.Prefix}/${data.id}`, data });
}
// 获取控件映射
export function getInfo(id) {
  return defHttp.get({ url: `${Api.Prefix}/${id}` });
}
// 删除控件映射
export function delDataTypeMapping(id) {
  return defHttp.delete({ url: `${Api.Prefix}/${id}` });
}
// 获取控件映射
export function getKeyList() {
  return defHttp.get({ url: `${Api.Prefix}/getKeyList` });
}
