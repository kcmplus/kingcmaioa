import { defHttp } from '#/api/request';

const Prefix = '/api/example/KcgPurchase';

export function getList(data: Recordable) {
  return defHttp.post({ url: `${Prefix}/getList`, data });
}

export function getKpi() {
  return defHttp.get({ url: `${Prefix}/kpi` });
}

export function getInfo(id: string) {
  return defHttp.get({ url: `${Prefix}/${id}` });
}

export function create(data: Recordable) {
  return defHttp.post({ url: Prefix, data });
}

export function update(data: Recordable) {
  return defHttp.put({ url: `${Prefix}/${data.id}`, data });
}

export function del(id: string) {
  return defHttp.delete({ url: `${Prefix}/${id}` });
}

export function batchDelete(data: string[]) {
  return defHttp.delete({ url: `${Prefix}/batchRemove`, data });
}

export function createFromCart(data: Recordable) {
  return defHttp.post({ url: `${Prefix}/createFromCart`, data });
}

export function replenish(id: string, data: Recordable = {}) {
  return defHttp.post({ url: `${Prefix}/${id}/replenish`, data });
}

export function submitApprove(id: string) {
  return defHttp.post({ url: `${Prefix}/${id}/submitApprove` });
}

export function approvePass(id: string) {
  return defHttp.post({ url: `${Prefix}/${id}/approvePass` });
}

export function invalidate(id: string) {
  return defHttp.post({ url: `${Prefix}/${id}/invalidate` });
}

export function markShip(id: string, data: Recordable = {}) {
  return defHttp.post({ url: `${Prefix}/${id}/markShip`, data });
}

export function markArriveDomestic(id: string) {
  return defHttp.post({ url: `${Prefix}/${id}/markArriveDomestic` });
}

export function markFirstLeg(id: string, data: Recordable = {}) {
  return defHttp.post({ url: `${Prefix}/${id}/markFirstLeg`, data });
}

export function markArrive(id: string) {
  return defHttp.post({ url: `${Prefix}/${id}/markArrive` });
}

/** 确认收货；data.lines 可选：id/intactQty/damageQty/lostQty */
export function markReceive(id: string, data: Recordable = {}) {
  return defHttp.post({ url: `${Prefix}/${id}/markReceive`, data });
}

export function previewFromClueOrders(data: { clueOrderIds: string[] } | string[]) {
  const body = Array.isArray(data) ? { clueOrderIds: data } : data;
  return defHttp.post({ url: `${Prefix}/previewFromClueOrders`, data: body });
}

export function createFromClueOrders(data: string[] | Recordable) {
  return defHttp.post({ url: `${Prefix}/createFromClueOrders`, data });
}
export function clueCreate(data: Recordable) {
  return defHttp.post({ url: `${Prefix}/clueCreate`, data });
}
export function clueList(data: Recordable = {}) {
  return defHttp.post({ url: `${Prefix}/clueList`, data });
}
export function clueInfo(id: string) {
  return defHttp.get({ url: `${Prefix}/clueInfo/${id}` });
}
export function clueAudit(data: Recordable) {
  return defHttp.post({ url: `${Prefix}/clueAudit`, data });
}
export function deleteClueOrder(id: string) {
  return defHttp.delete({ url: `${Prefix}/clueOrder/${id}` });
}
export function batchDeleteClueOrders(ids: string[]) {
  return defHttp.delete({ url: `${Prefix}/clueOrder/batchRemove`, data: ids });
}
export function shipCreate(data: Recordable) {
  return defHttp.post({ url: `${Prefix}/shipCreate`, data });
}
export function calcAllocation(data: Recordable) {
  return defHttp.post({ url: `${Prefix}/calcAllocation`, data });
}
export function financeCreate(data: Recordable) {
  return defHttp.post({ url: `${Prefix}/financeCreate`, data });
}
