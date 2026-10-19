import { defHttp } from '#/api/request';

enum Api {
  Prefix = '/api/ai/Skills',
}

// 获取Skills列表
export function getAiSkillsList(data = {}) {
  return defHttp.get({ url: Api.Prefix, data });
}
// 通过ids获取Skills列表
export function getAiSkillsListByIds(ids) {
  return defHttp.post({ url: `${Api.Prefix}/getListByIds`, data: { ids } });
}
// 获取Skills详情
export function getInfo(id) {
  return defHttp.get({ url: `${Api.Prefix}/${id}` });
}
