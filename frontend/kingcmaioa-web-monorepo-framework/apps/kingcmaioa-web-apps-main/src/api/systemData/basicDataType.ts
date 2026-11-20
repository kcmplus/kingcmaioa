import { defHttp } from '#/api/request';

enum Api {
  Prefix = '/api/system/BasicDataType',
}

// 获取基准数据类型列表
export function getBasicDataTypeList() {
  return defHttp.get({ url: Api.Prefix });
}
// 新建基准数据类型
export function create(data) {
  return defHttp.post({ url: Api.Prefix, data });
}
// 修改基准数据类型
export function update(data) {
  return defHttp.put({ url: `${Api.Prefix}/${data.id}`, data });
}
// 获取基准数据类型
export function getInfo(id) {
  return defHttp.get({ url: `${Api.Prefix}/${id}` });
}
// 删除基准数据类型
export function delBasicDataType(id) {
  return defHttp.delete({ url: `${Api.Prefix}/${id}` });
}
