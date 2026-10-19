import { defHttp } from '#/api/request';

enum Api {
  Prefix = '/api/ai/Agent',
}

// 获取智能体列表
export function getAgentList(data?) {
  return defHttp.get({ url: Api.Prefix, data });
}
// 获取智能体下拉框列表
export function getAgentSelector() {
  return defHttp.get({ url: `${Api.Prefix}/Selector` });
}
// 新建智能体
export function create(data) {
  return defHttp.post({ url: Api.Prefix, data });
}
// 修改智能体
export function update(data) {
  return defHttp.put({ url: `${Api.Prefix}/${data.id}`, data });
}
// 获取智能体详情
export function getInfo(id) {
  return defHttp.get({ url: `${Api.Prefix}/${id}` });
}
// 删除智能体
export function delAgent(id) {
  return defHttp.delete({ url: `${Api.Prefix}/${id}` });
}
// 复制智能体
export function copyAgent(id) {
  return defHttp.post({ url: `${Api.Prefix}/${id}/Actions/Copy` });
}
// 修改智能体小版本
export function saveVersion(data) {
  return defHttp.post({ url: `${Api.Prefix}/Save`, data });
}
// 获取智能体小版本详情
export function getVersionInfo(id) {
  return defHttp.get({ url: `${Api.Prefix}/Info/${id}` });
}
// 获取智能体版本列表
export function getVersionList(id) {
  return defHttp.get({ url: `${Api.Prefix}/Version/${id}` });
}
// 删除智能体小版本
export function delVersion(id) {
  return defHttp.delete({ url: `${Api.Prefix}/Info/${id}` });
}
// 复制智能体小版本
export function copyVersion(id) {
  return defHttp.post({ url: `${Api.Prefix}/Info/${id}` });
}
