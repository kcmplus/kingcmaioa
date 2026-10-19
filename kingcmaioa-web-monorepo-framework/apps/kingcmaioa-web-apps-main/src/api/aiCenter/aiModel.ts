import { defHttp } from '#/api/request';

enum Api {
  Prefix = '/api/ai/AiSupplier',
}

// 获取AI模型列表
export function getAiSupplierList(data?) {
  return defHttp.get({ url: Api.Prefix, data });
}
// 获取AI模型下拉框列表
export function getAiSupplierSelector(type = '') {
  return defHttp.get({ url: `${Api.Prefix}/Selector`, data: { type } });
}
// 新建AI模型
export function create(data) {
  return defHttp.post({ url: Api.Prefix, data });
}
// 修改AI模型
export function update(data) {
  return defHttp.put({ url: `${Api.Prefix}/${data.id}`, data });
}
// 获取AI模型详情
export function getInfo(id) {
  return defHttp.get({ url: `${Api.Prefix}/${id}` });
}
// 删除AI模型
export function delAiSupplier(id) {
  return defHttp.delete({ url: `${Api.Prefix}/${id}` });
}
// 测试AI模型
export function checkAi(data) {
  return defHttp.post({ url: `${Api.Prefix}/checkAi`, data });
}
