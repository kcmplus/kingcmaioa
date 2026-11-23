import { defHttp } from '#/api/request';

const Prefix = '/api/example/KcgSupplier';

export function getList(data: Recordable) {
  return defHttp.post({ url: `${Prefix}/getList`, data });
}

export function getInfo(id: string) {
  return defHttp.get({ url: `${Prefix}/${id}` });
}

/** 供应商名称查重：输入后即时校验，存在时返回 {exists, id, supplierName, supplierCode} */
export function checkName(supplierName: string, excludeId?: string) {
  return defHttp.get({
    url: `${Prefix}/checkName`,
    params: { supplierName, excludeId },
  });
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

/** 供应商关联商品（分页+筛选） */
export function getProducts(
  id: string,
  params?: {
    currentPage?: number;
    pageSize?: number;
    keyword?: string;
    productAuditStatus?: string;
    supplierAuditStatus?: string;
    productStatus?: string;
    inPreCoop?: number | string;
  },
) {
  return defHttp.get({ url: `${Prefix}/${id}/products`, params });
}
