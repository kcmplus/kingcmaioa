import { defHttp } from '#/api/request';

const Prefix = '/api/example/KcgInboundException';

export function getList(data: Recordable) {
  return defHttp.post({ url: `${Prefix}/getList`, data });
}

export function getKpi() {
  return defHttp.get({ url: `${Prefix}/kpi` });
}

export function getDetail(id: string) {
  return defHttp.get({ url: `${Prefix}/${id}` });
}

export function getByBiz(bizType: string, bizId: string) {
  return defHttp.get({ url: `${Prefix}/byBiz`, params: { bizType, bizId } });
}

export function updateLines(id: string, lines: Recordable[]) {
  return defHttp.put({ url: `${Prefix}/${id}/lines`, data: lines });
}

export function updateStatus(id: string, data: { status: string; handleResult?: string }) {
  return defHttp.post({ url: `${Prefix}/${id}/updateStatus`, data });
}

export function del(id: string) {
  return defHttp.delete({ url: `${Prefix}/${id}` });
}
export function batchDelete(ids: string[]) {
  return defHttp.delete({ url: `${Prefix}/batchRemove`, data: ids });
}
