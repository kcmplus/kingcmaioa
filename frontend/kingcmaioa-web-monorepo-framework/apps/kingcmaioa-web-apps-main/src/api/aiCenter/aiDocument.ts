import { defHttp } from '#/api/request';

enum Api {
  Prefix = '/api/ai/Document',
}

// 获取知识库文档列表
export function getAiDocumentList(data?) {
  return defHttp.get({ url: Api.Prefix, data });
}
// 新建知识库文档
export function create(data) {
  return defHttp.post({ url: Api.Prefix, data });
}
// 修改知识库文档
export function update(data) {
  return defHttp.put({ url: `${Api.Prefix}/${data.id}`, data });
}
// 获取知识库文档详情
export function getInfo(id) {
  return defHttp.get({ url: `${Api.Prefix}/${id}` });
}
// 删除知识库文档
export function delAiDocument(id) {
  return defHttp.delete({ url: `${Api.Prefix}/${id}` });
}
// 知识库文档分段
export function documentSection(data) {
  return defHttp.post({ url: `${Api.Prefix}/${data.id}/section`, data });
}
// 知识库文档学习
export function documentStudy(data) {
  return defHttp.post({ url: `${Api.Prefix}/${data.id}/study`, data });
}
// 获取原文
export function getText(id) {
  return defHttp.get({ url: `${Api.Prefix}/${id}/getText` });
}
