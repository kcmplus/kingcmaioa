import { defHttp } from '#/api/request';

enum Api {
  Prefix = '/api/ai/Chat',
}

// ai发送对话
export function sendChat(data) {
  return defHttp.post(
    { url: `${Api.Prefix}/Send`, data, adapter: 'fetch', responseType: 'stream', timeout: 5 * 60 * 1000 },
    {
      isTransformResponse: false,
      errorMessageMode: 'none',
    },
  );
}
// 全局翻译
export function sendTranslate(data) {
  return defHttp.post({ url: `${Api.Prefix}/Translate`, data }, { errorMessageMode: 'none' });
}
// 终止流式
export function stopChat(id) {
  return defHttp.get({ url: `${Api.Prefix}/Close/${id}` });
}
// ai会话列表
export function getHistoryList(data) {
  return defHttp.get({ url: `${Api.Prefix}/history/list`, data });
}
// ai会话记录
export function getHistoryInfoList(id) {
  return defHttp.get({ url: `${Api.Prefix}/history/get/${id}` });
}
// 更新历史记录
export function updateHistory(data) {
  return defHttp.put({ url: `${Api.Prefix}/history/update/${data.id}`, data });
}
// 删除历史记录
export function deleteHistory(id) {
  return defHttp.delete({ url: `${Api.Prefix}/history/delete/${id}` });
}
// 清除全部
export function deleteAllHistory() {
  return defHttp.delete({ url: `${Api.Prefix}/history/cleanAll` });
}
// 优化提示词
export function optimize(data) {
  return defHttp.post({ url: `${Api.Prefix}/Optimize`, data });
}

// 旧版AI创表单
export function getAiFormInfo(data) {
  return defHttp.post({ url: '/api/ai/visualdev', data });
}
// 旧版AI创流程
export function getAiFlowInfo(data) {
  return defHttp.post({ url: '/api/ai/workflow', data });
}
