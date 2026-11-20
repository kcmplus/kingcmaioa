import { defHttp } from '#/api/request';

const Prefix = '/api/example/KcgOverseasStock';

export function getList(data: Recordable) {
  return defHttp.post({ url: `${Prefix}/getList`, data });
}

export function warehouseOptions() {
  return defHttp.get({ url: `${Prefix}/warehouseOptions` });
}

/** 商品详情（含头程入库流水） */
export function getDetail(params: { warehouseCode: string; productId: string }) {
  return defHttp.get({ url: `${Prefix}/detail`, params });
}

export function createOrderFromCart(data: Recordable) {
  return defHttp.post({ url: `${Prefix}/createOrderFromCart`, data });
}

/** 批量改售卖价（门店进货价） */
export function batchUpdateSalePrice(data: {
  salePrice?: number;
  ids?: string[];
  items?: { id: string; salePrice: number }[];
}) {
  return defHttp.post({ url: `${Prefix}/batchUpdateSalePrice`, data });
}

/** 同步门店进货（门店进货单仅展示已同步商品） */
export function syncStorePool(ids: string[]) {
  return defHttp.post({ url: `${Prefix}/syncStorePool`, data: { ids } });
}

export function del(id: string) {
  return defHttp.delete({ url: `${Prefix}/${id}` });
}
export function batchDelete(ids: string[]) {
  return defHttp.delete({ url: `${Prefix}/batchRemove`, data: ids });
}
