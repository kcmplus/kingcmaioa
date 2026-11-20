import { defHttp } from '#/api/request';
const Wf = '/api/workFlow/task';
export function getCandidates(flowId: string) {
  return defHttp.get({ url: `${Wf}/getCandidates`, params: { flowId } });
}
// 复用 dynamicModel/list 同一套发起参数: flowId + formData + status
export function launchFlow(flowId: string, formData: Recordable, extra: Recordable = {}) {
  return defHttp.post({ url: `${Wf}/create`, data: { flowId, formData, status: 1, ...extra } });
}
// 字典真实接口: GET /api/example/KcgBaseData/Selector/ByCode/{enCode}
export function getFlowBinding() {
  return defHttp.get({ url: '/api/example/KcgBaseData/Selector/ByCode/kcg_flow_binding' });
}
