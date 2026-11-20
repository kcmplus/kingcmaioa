import { defHttp } from '#/api/request';

enum Api {
  Prefix = '/api/ai/Serve',
}

// 获取智能服务列表
export function getAgentServiceList(data?) {
  return defHttp.get({ url: Api.Prefix, data });
}
// 获取智能服务下拉框列表
export function getAgentServiceSelector() {
  return defHttp.get({ url: `${Api.Prefix}/Selector` });
}
// 新建智能服务
export function create(data) {
  return defHttp.post({ url: Api.Prefix, data });
}
// 修改智能服务
export function update(data) {
  return defHttp.put({ url: `${Api.Prefix}/${data.id}`, data });
}
// 获取智能服务详情
export function getInfo(id) {
  return defHttp.get({ url: `${Api.Prefix}/${id}` });
}
// 删除智能服务
export function delAgentService(id) {
  return defHttp.delete({ url: `${Api.Prefix}/${id}` });
}
