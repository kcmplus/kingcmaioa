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

export type SalesFlowQuery = {
  start?: number;
  end?: number;
  keyword?: string;
  salesId?: string;
  storeId?: string;
  invoiceStatus?: 'not_invoiced' | 'partial' | 'invoiced';
  paymentStatus?: 'open' | 'not_due' | 'pending_clear' | 'cleared';
  currentPage?: number;
  pageSize?: number;
};

export function getSalesFlow(params: SalesFlowQuery) {
  return defHttp.get({ url: `${Prefix}/sales-flow`, params });
}
