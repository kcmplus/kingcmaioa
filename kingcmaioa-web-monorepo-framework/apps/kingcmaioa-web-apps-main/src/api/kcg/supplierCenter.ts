import { defHttp } from '#/api/request';

const Prefix = '/api/example/KcgSupplier';

export function getList(data: Recordable) {
  return defHttp.post({ url: `${Prefix}/getList`, data });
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

export function audit(id: string, data: { pass: boolean; comment?: string }) {
  return defHttp.post({ url: `${Prefix}/${id}/audit`, data });
}

/** 批量合作审核：仅处理「合作审核中」的选中项 */
export function batchAudit(data: { ids: string[]; pass: boolean; comment?: string }) {
  return defHttp.post({ url: `${Prefix}/batchAudit`, data });
}

/**
 * 批量变更合作状态
 * @param allowFrom 允许的来源状态；不匹配的记录会被跳过
 */
export function batchChangeStatus(data: {
  ids: string[];
  supplierStatus: string;
  allowFrom?: string[];
}) {
  return defHttp.post({ url: `${Prefix}/batchChangeStatus`, data });
}
