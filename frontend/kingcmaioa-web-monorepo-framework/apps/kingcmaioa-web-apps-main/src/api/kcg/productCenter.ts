import { defHttp } from '#/api/request';

const Prefix = '/api/example/KcgProduct';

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

export function moveToRecycleBin(ids: string[]) {
  return defHttp.post({ url: `${Prefix}/recycle`, data: ids });
}

export function restoreFromRecycleBin(ids: string[]) {
  return defHttp.post({ url: `${Prefix}/restore`, data: ids });
}

export function getRecycleCapabilities() {
  return defHttp.get({ url: `${Prefix}/recycleCapabilities` });
}

export function getSupplierOptions() {
  return defHttp.get({ url: `${Prefix}/supplierOptions` });
}

export function batchEnable(data: { ids: string[]; enable: boolean }) {
  return defHttp.post({ url: `${Prefix}/batchEnable`, data });
}

export function submitCompliance(ids: string[]) {
  return defHttp.post({ url: `${Prefix}/submitCompliance`, data: { ids } });
}

export function auditCompliance(data: Recordable) {
  return defHttp.post({ url: `${Prefix}/auditCompliance`, data });
}

export function syncCluePool(ids: string[]) {
  return defHttp.post({ url: `${Prefix}/syncCluePool`, data: { ids } });
}

/** 批量关联供应商：对勾选商品追加同一供应商（已关联则跳过） */
export function batchLinkSupplier(data: {
  productIds: string[];
  supplierId: string;
  setAsDefault?: boolean;
}) {
  return defHttp.post({ url: `${Prefix}/batchLinkSupplier`, data });
}

export function exportTemplate() {
  return defHttp.get({ url: `${Prefix}/exportTemplate` });
}

export function exportData(data: { query?: Recordable; ids?: string[] }) {
  return defHttp.post({ url: `${Prefix}/exportData`, data });
}

export function importData(file: File) {
  const formData = new FormData();
  formData.append('file', file);
  return defHttp.post({
    url: `${Prefix}/importData`,
    data: formData,
    headers: { 'Content-Type': 'multipart/form-data' },
  });
}

export function getSupplierQuotes(id: string) {
  return defHttp.get({ url: `${Prefix}/${id}/supplierQuotes` });
}

export function getClueOrders(id: string) {
  return defHttp.get({ url: `${Prefix}/${id}/clueOrders` });
}

export function getStoreOrders(id: string) {
  return defHttp.get({ url: `${Prefix}/${id}/storeOrders` });
}

/** 设为默认供应商（productSupplierId 为商品-供应商子表行 ID） */
export function setDefaultSupplier(productId: string, productSupplierId: string) {
  return defHttp.post({
    url: `${Prefix}/${productId}/setDefaultSupplier`,
    data: { productSupplierId },
  });
}

/** 按条码查重：已存在则提示去该商品关联供应商，避免重复建品 */
export function checkBarcode(barcode: string, excludeId?: string) {
  return defHttp.get({
    url: `${Prefix}/checkBarcode`,
    params: { barcode, excludeId },
  });
}

/** 提交审核 type=supplier|internal */
export function submitAudit(id: string, type: 'supplier' | 'internal' = 'internal') {
  return defHttp.post({ url: `${Prefix}/${id}/submitAudit`, data: { type } });
}

/** 审核通过/驳回 type=supplier|internal */
export function audit(
  id: string,
  data: { pass: boolean; comment?: string; type?: 'supplier' | 'internal' },
) {
  return defHttp.post({
    url: `${Prefix}/${id}/audit`,
    data: { ...data, type: data.type || 'internal' },
  });
}
