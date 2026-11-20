import { defHttp } from '#/api/request';

enum Api {
  Prefix = '/api/ai/Mcp',
}

// 获取Mcp列表
export function getMcpList(data) {
  return defHttp.get({ url: Api.Prefix, data });
}
// 获取Mcp下拉框列表
export function getMcpSelector(data) {
  return defHttp.get({ url: `${Api.Prefix}/Selector`, data });
}
// 通过ids获取Mcp列表
export function getMcpListByIds(ids) {
  return defHttp.post({ url: `${Api.Prefix}/getListByIds`, data: { ids } });
}
// 新建Mcp
export function create(data) {
  return defHttp.post({ url: Api.Prefix, data });
}
// 修改Mcp
export function update(data) {
  return defHttp.put({ url: `${Api.Prefix}/${data.id}`, data });
}
// 获取Mcp详情
export function getInfo(id) {
  return defHttp.get({ url: `${Api.Prefix}/${id}` });
}
// 删除Mcp
export function delMcp(id) {
  return defHttp.delete({ url: `${Api.Prefix}/${id}` });
}
// 同步Mcp
export function syncMcp(id) {
  return defHttp.get({ url: `${Api.Prefix}/Sync/${id}` });
}
