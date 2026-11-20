import { defHttp } from '#/api/request';

enum Api {
  Prefix = '/api/ai/Prompt',
}

// 获取提示词列表
export function getPromptList(data?) {
  return defHttp.get({ url: Api.Prefix, data });
}
// 新建提示词
export function create(data) {
  return defHttp.post({ url: Api.Prefix, data });
}
// 修改提示词
export function update(data) {
  return defHttp.put({ url: `${Api.Prefix}/${data.id}`, data });
}
// 获取提示词详情
export function getInfo(id) {
  return defHttp.get({ url: `${Api.Prefix}/${id}` });
}
// 删除提示词
export function delPrompt(id) {
  return defHttp.delete({ url: `${Api.Prefix}/${id}` });
}
