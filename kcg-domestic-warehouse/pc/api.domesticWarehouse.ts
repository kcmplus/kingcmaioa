import { defHttp } from '#/api/request';

const Prefix = '/api/example/KcgDomesticStock';

/** 商品视图分页 */
export function getList(data: Recordable) {
  return defHttp.post({ url: `${Prefix}/getList`, data });
}

/** 采购单视图 */
export function getListByPo(data: Recordable) {
  return defHttp.post({ url: `${Prefix}/getListByPo`, data });
}

/** 商品详情（含采购单追溯） */
export function getDetail(params: { warehouseCode: string; productId: string }) {
  return defHttp.get({ url: `${Prefix}/detail`, params });
}

export function manualAdjust(data: Recordable) {
  return defHttp.post({ url: `${Prefix}/manualAdjust`, data });
}

/** 出库占位 */
export function outbound(data: Recordable) {
  return defHttp.post({ url: `${Prefix}/outbound`, data });
}

export function del(id: string) {
  return defHttp.delete({ url: `${Prefix}/${id}` });
}
export function batchDelete(ids: string[]) {
  return defHttp.delete({ url: `${Prefix}/batchRemove`, data: ids });
}
