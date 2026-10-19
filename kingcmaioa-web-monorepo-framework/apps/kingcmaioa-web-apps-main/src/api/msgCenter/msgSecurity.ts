import { defHttp } from '#/api/request';

enum Api {
  Prefix = '/api/message/Sensitive',
}

// 获取安全设置列表
export function getList(data) {
  return defHttp.get({ url: `${Api.Prefix}`, data });
}
// 获取安全设置详情
export function getInfo(id) {
  return defHttp.get({ url: `${Api.Prefix}/${id}` });
}
// 更新安全设置
export function update(data) {
  return defHttp.put({ url: `${Api.Prefix}/${data.id}`, data });
}
// 新增安全设置
export function create(data) {
  return defHttp.post({ url: `${Api.Prefix}`, data });
}
// 删除安全设置
export function deleteSecurity(id) {
  return defHttp.delete({ url: `${Api.Prefix}/${id}` });
}
