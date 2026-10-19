import { defHttp } from '#/api/request';

enum Api {
  Prefix = '/api/ai/Knowledge',
}

// 获取知识库列表
export function getKnowledgeList(data?) {
  return defHttp.get({ url: Api.Prefix, data });
}
// 获取知识库下拉框列表
export function getKnowledgeSelector() {
  return defHttp.get({ url: `${Api.Prefix}/Selector` });
}
// 通过ids获取知识库列表
export function getKnowledgeListByIds(ids) {
  return defHttp.post({ url: `${Api.Prefix}/getListByIds`, data: { ids } });
}
// 新建知识库
export function create(data) {
  return defHttp.post({ url: Api.Prefix, data });
}
// 修改知识库
export function update(data) {
  return defHttp.put({ url: `${Api.Prefix}/${data.id}`, data });
}
// 获取知识库详情
export function getInfo(id) {
  return defHttp.get({ url: `${Api.Prefix}/${id}` });
}
// 删除知识库
export function delKnowledge(id) {
  return defHttp.delete({ url: `${Api.Prefix}/${id}` });
}
// 召回测试
export function recallTest(data) {
  return defHttp.post({ url: `${Api.Prefix}/${data.id}/Test`, data });
}
// 获取关联智能体列表
export function getRelationAgentList(id) {
  return defHttp.get({ url: `${Api.Prefix}/Relation/${id}` });
}
