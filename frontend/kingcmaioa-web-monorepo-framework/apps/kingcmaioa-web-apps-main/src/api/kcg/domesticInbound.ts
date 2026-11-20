import { defHttp } from '#/api/request';

const Prefix = '/api/example/KcgDomesticInbound';

export function getList(data: Recordable) {
  return defHttp.post({ url: `${Prefix}/getList`, data });
}

export function getKpi() {
  return defHttp.get({ url: `${Prefix}/kpi` });
}

export function getDetail(id: string) {
  return defHttp.get({ url: `${Prefix}/${id}` });
}

export function createFromPurchase(data: { purchaseId: string; warehouseCode?: string }) {
  return defHttp.post({ url: `${Prefix}/createFromPurchase`, data });
}

export function saveAccept(id: string, data: Recordable) {
  return defHttp.put({ url: `${Prefix}/${id}/saveAccept`, data: data || {} });
}

export function submitAccept(id: string) {
  return defHttp.post({ url: `${Prefix}/${id}/submitAccept` });
}

export function previewAlloc(id: string) {
  return defHttp.post({ url: `${Prefix}/${id}/previewAlloc` });
}

export function confirmAlloc(id: string) {
  return defHttp.post({ url: `${Prefix}/${id}/confirmAlloc` });
}

export function pendingPurchaseOptions() {
  return defHttp.get({ url: `${Prefix}/pendingPurchaseOptions` });
}

export function del(id: string) {
  return defHttp.delete({ url: `${Prefix}/${id}` });
}
export function batchDelete(ids: string[]) {
  return defHttp.delete({ url: `${Prefix}/batchRemove`, data: ids });
}
