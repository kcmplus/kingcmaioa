import { defHttp } from '#/api/request';

enum Api {
  RulePrefix = '/api/system/BizTodoRule',
  Prefix = '/api/system/BizTodo',
}

export function getBizTodoRuleList(data) {
  return defHttp.get({ url: Api.RulePrefix, data });
}

export function getBizTodoRuleInfo(id: string) {
  return defHttp.get({ url: `${Api.RulePrefix}/${id}` });
}

export function createBizTodoRule(data) {
  return defHttp.post({ url: Api.RulePrefix, data });
}

export function updateBizTodoRule(data: { id: string }) {
  return defHttp.put({ url: `${Api.RulePrefix}/${data.id}`, data });
}

export function delBizTodoRule(id: string) {
  return defHttp.delete({ url: `${Api.RulePrefix}/${id}` });
}

export function updateBizTodoRuleState(id: string, enabledMark: number) {
  return defHttp.put({ url: `${Api.RulePrefix}/${id}/Actions/State?enabledMark=${enabledMark}` });
}

export function copyBizTodoRule(id: string) {
  return defHttp.post({ url: `${Api.RulePrefix}/${id}/Actions/Copy` });
}

export function previewBizTodoRule(id: string) {
  return defHttp.get({ url: `${Api.RulePrefix}/${id}/preview` });
}

export function testSendBizTodoRule(id: string) {
  return defHttp.post({ url: `${Api.RulePrefix}/${id}/Actions/TestSend` });
}

export function getBizTodoConsole() {
  return defHttp.get({ url: `${Api.Prefix}/console` });
}

/** 待办门户：按应用分组的业务待办汇总 */
export function getBizTodoPortal(query?: { keyword?: string; level?: string; systemId?: string }) {
  return defHttp.get({ url: `${Api.Prefix}/portal`, data: query });
}

export function ackBizTodoPopup() {
  return defHttp.post({ url: `${Api.Prefix}/popup/ack` });
}

export function resetBizTodoPopup() {
  return defHttp.post({ url: `${Api.Prefix}/popup/reset` });
}

export function scanBizTodo() {
  return defHttp.post({ url: `${Api.Prefix}/scan` });
}
