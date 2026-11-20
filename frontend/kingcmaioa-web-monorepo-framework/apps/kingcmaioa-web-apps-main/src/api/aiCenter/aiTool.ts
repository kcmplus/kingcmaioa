import { defHttp } from '#/api/request';

enum Api {
  Prefix = '/api/ai/Tool',
}

// 获取工具列表
export function getAiToolList(data = {}) {
  return defHttp.get({ url: Api.Prefix, data });
}
// 通过ids获取工具列表
export function getAiToolListByIds(ids) {
  return defHttp.post({ url: `${Api.Prefix}/getListByIds`, data: { ids } });
}
// 获取工具详情
export function getInfo(id) {
  return defHttp.get({ url: `${Api.Prefix}/${id}` });
}
