import { defHttp } from '#/api/request';

enum Api {
  Prefix = '/api/ai/Model',
}

// 获取模型配置列表
export function getModelConfigList(data?) {
  return defHttp.get({ url: Api.Prefix, data });
}
// 修改模型配置
export function update(data) {
  return defHttp.put({ url: `${Api.Prefix}/${data.id}`, data });
}
// 获取模型配置详情
export function getInfo(id) {
  return defHttp.get({ url: `${Api.Prefix}/${id}` });
}
