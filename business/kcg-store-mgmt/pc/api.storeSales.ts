import { defHttp } from '#/api/request';

const Prefix = '/api/example/KcgStoreSales';

export function getMyStores(onlyMine = false, ownerId?: string) {
  return defHttp.get({ url: `${Prefix}/myStores`, params: { onlyMine, ownerId } });
}

export function getSalesStaff() {
  return defHttp.get({ url: `${Prefix}/salesStaff` });
}

export function getProductPool(data: Recordable) {
  return defHttp.post({ url: `${Prefix}/productPool`, data });
}

export function createSo(data: Recordable) {
  return defHttp.post({ url: `${Prefix}/so/create`, data });
}

/** 修改门店订单下单日期 */
export function updateSoOrderDate(id: string, data: Recordable) {
  return defHttp.post({ url: `${Prefix}/so/${id}/orderDate`, data });
}

export function getSoList(data: Recordable) {
  return defHttp.post({ url: `${Prefix}/so/getList`, data });
}

export function getSoKpi(params?: Recordable) {
  return defHttp.get({ url: `${Prefix}/so/kpi`, params });
}

export function getSoDetail(id: string) {
  return defHttp.get({ url: `${Prefix}/so/${id}` });
}

export function auditSo(id: string, data: Recordable) {
  return defHttp.post({ url: `${Prefix}/so/${id}/audit`, data });
}

export function cancelSo(id: string, data?: Recordable) {
  return defHttp.post({ url: `${Prefix}/so/${id}/cancel`, data: data || {} });
}

export function createOut(data: Recordable) {
  return defHttp.post({ url: `${Prefix}/out/create`, data });
}

export function getOutList(data: Recordable) {
  return defHttp.post({ url: `${Prefix}/out/getList`, data });
}

export function getOutDetail(id: string) {
  return defHttp.get({ url: `${Prefix}/out/${id}` });
}

export function confirmOut(id: string, data?: Recordable) {
  return defHttp.post({ url: `${Prefix}/out/${id}/confirm`, data: data || {} });
}

export function getDeliveryList(data: Recordable) {
  return defHttp.post({ url: `${Prefix}/delivery/getList`, data });
}

export function getDeliveryDetail(id: string) {
  return defHttp.get({ url: `${Prefix}/delivery/${id}` });
}

export function signDelivery(id: string, data?: Recordable) {
  return defHttp.post({ url: `${Prefix}/delivery/${id}/sign`, data: data || {} });
}

export function createReturn(data: Recordable) {
  return defHttp.post({ url: `${Prefix}/return/create`, data });
}

export function getReturnList(data: Recordable) {
  return defHttp.post({ url: `${Prefix}/return/getList`, data });
}

export function getReturnDetail(id: string) {
  return defHttp.get({ url: `${Prefix}/return/${id}` });
}

export function inspectReturn(id: string, data?: Recordable) {
  return defHttp.post({ url: `${Prefix}/return/${id}/inspect`, data: data || {} });
}

export function deleteSo(id: string) {
  return defHttp.delete({ url: `${Prefix}/so/${id}` });
}
export function batchDeleteSo(ids: string[]) {
  return defHttp.delete({ url: `${Prefix}/so/batchRemove`, data: ids });
}
export function deleteOut(id: string) {
  return defHttp.delete({ url: `${Prefix}/out/${id}` });
}
export function batchDeleteOut(ids: string[]) {
  return defHttp.delete({ url: `${Prefix}/out/batchRemove`, data: ids });
}
export function deleteDelivery(id: string) {
  return defHttp.delete({ url: `${Prefix}/delivery/${id}` });
}
export function batchDeleteDelivery(ids: string[]) {
  return defHttp.delete({ url: `${Prefix}/delivery/batchRemove`, data: ids });
}
export function deleteReturn(id: string) {
  return defHttp.delete({ url: `${Prefix}/return/${id}` });
}
export function batchDeleteReturn(ids: string[]) {
  return defHttp.delete({ url: `${Prefix}/return/batchRemove`, data: ids });
}
