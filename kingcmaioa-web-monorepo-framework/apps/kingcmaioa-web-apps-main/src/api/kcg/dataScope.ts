import { defHttp } from '#/api/request';

const Prefix = '/api/example/KcgDataScope';

/** 读取权限组的数据范围配置 */
export function getDataScope(groupId: string) {
  return defHttp.get({ url: `${Prefix}/config/${groupId}` });
}

/** 保存权限组的数据范围配置：self / subordinate / all */
export function saveDataScope(data: { groupId: string; scopeType: string }) {
  return defHttp.post({ url: `${Prefix}/save`, data });
}

/** 当前登录用户的数据范围与可切换销售人员 */
export function getCurrentDataScope() {
  return defHttp.get({ url: `${Prefix}/current` });
}
