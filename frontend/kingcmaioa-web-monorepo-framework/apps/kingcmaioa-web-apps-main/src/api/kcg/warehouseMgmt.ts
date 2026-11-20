import { defHttp } from '#/api/request';

const Prefix = '/api/example/KcgWarehouse';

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

/** regionType: domestic | overseas */
export function warehouseOptions(regionType?: string) {
  return defHttp.get({
    url: `${Prefix}/options`,
    params: regionType ? { regionType } : {},
  });
}
