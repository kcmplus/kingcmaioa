import { defHttp } from '#/api/request';

const Prefix = '/api/example/KcgPreCoopProduct';

export function getList(data: Recordable) {
  return defHttp.post({ url: `${Prefix}/getList`, data });
}

export function getInfo(id: string) {
  return defHttp.get({ url: `${Prefix}/${id}` });
}
