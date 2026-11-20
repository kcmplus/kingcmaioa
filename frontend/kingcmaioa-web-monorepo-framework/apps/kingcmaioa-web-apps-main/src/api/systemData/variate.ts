import { defHttp } from '#/api/request';

enum Api {
  Prefix = '/api/system/DataInterfaceVariate',
}

// 获取变量
export function getVariateSelector() {
  return defHttp.get({ url: `${Api.Prefix}/Selector` });
}
