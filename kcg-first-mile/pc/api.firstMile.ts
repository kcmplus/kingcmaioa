import { defHttp } from '#/api/request';

const Prefix = '/api/example/KcgFirstMile';

export function getList(data: Recordable) {
  return defHttp.post({ url: `${Prefix}/getList`, data });
}

export function getKpi() {
  return defHttp.get({ url: `${Prefix}/kpi` });
}

export function getDetail(id: string) {
  return defHttp.get({ url: `${Prefix}/${id}` });
}

export function createFirstMile(data: Recordable) {
  return defHttp.post({ url: `${Prefix}/create`, data });
}

export function markPacked(id: string, data?: Recordable) {
  return defHttp.post({ url: `${Prefix}/${id}/markPacked`, data: data || {} });
}

export function markShip(id: string, data?: Recordable) {
  return defHttp.post({ url: `${Prefix}/${id}/markShip`, data: data || {} });
}

/** 完善物流信息（货代/港口/ETD/ETA 等） */
export function updateLogistics(id: string, data: Recordable) {
  return defHttp.post({ url: `${Prefix}/${id}/updateLogistics`, data: data || {} });
}

export function markArrive(id: string) {
  return defHttp.post({ url: `${Prefix}/${id}/markArrive` });
}

export function confirmInbound(id: string) {
  return defHttp.post({ url: `${Prefix}/${id}/confirmInbound` });
}

export function cancelFirstMile(id: string) {
  return defHttp.post({ url: `${Prefix}/${id}/cancel` });
}

export function del(id: string) {
  return defHttp.delete({ url: `${Prefix}/${id}` });
}
export function batchDelete(ids: string[]) {
  return defHttp.delete({ url: `${Prefix}/batchRemove`, data: ids });
}

/** warehouseCodes：逗号分隔；空或 all=全部国内仓 */
export function poOptions(warehouseCodes: string) {
  return defHttp.get({ url: `${Prefix}/poOptions`, params: { warehouseCodes } });
}

/** warehouseCodes：逗号分隔；空或 all=全部国内仓 */
export function productOptions(warehouseCodes: string, keyword?: string) {
  return defHttp.get({
    url: `${Prefix}/productOptions`,
    params: { warehouseCodes, keyword },
  });
}
