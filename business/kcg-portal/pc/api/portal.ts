import { defHttp } from '#/api/request';

const Prefix = '/api/example/KcgPortal';

export type PortalOverviewQuery = {
  start?: number;
  end?: number;
  view?: 'all' | 'purchase' | 'warehouse' | 'sales' | string;
};

export function getPortalOverview(params: PortalOverviewQuery) {
  return defHttp.get({ url: `${Prefix}/overview`, params });
}
