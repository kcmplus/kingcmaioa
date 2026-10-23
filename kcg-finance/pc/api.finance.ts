import { defHttp } from '#/api/request';

const Prefix = '/api/example/KcgFinance';

export function getInvoiceList(data: Recordable) {
  return defHttp.post({ url: `${Prefix}/invoice/getList`, data });
}

export function getInvoiceDetail(id: string) {
  return defHttp.get({ url: `${Prefix}/invoice/${id}` });
}

export function getCreditMemoList(data: Recordable) {
  return defHttp.post({ url: `${Prefix}/creditMemo/getList`, data });
}

export function getCreditMemoDetail(id: string) {
  return defHttp.get({ url: `${Prefix}/creditMemo/${id}` });
}

export function confirmCreditMemo(id: string) {
  return defHttp.post({ url: `${Prefix}/creditMemo/${id}/confirm`, data: {} });
}

export function createPayment(data: Recordable) {
  return defHttp.post({ url: `${Prefix}/payment/create`, data });
}

export function getPaymentList(data: Recordable) {
  return defHttp.post({ url: `${Prefix}/payment/getList`, data });
}

export function generateStatement(data: Recordable) {
  return defHttp.post({ url: `${Prefix}/statement/generate`, data });
}

export function getStatementList(data: Recordable) {
  return defHttp.post({ url: `${Prefix}/statement/getList`, data });
}

export function getStatementDetail(id: string) {
  return defHttp.get({ url: `${Prefix}/statement/${id}` });
}

export function updateStatementStatus(id: string, status: string) {
  return defHttp.post({ url: `${Prefix}/statement/${id}/status`, data: { status } });
}

export function getCreditExposure(companyId: string) {
  return defHttp.get({ url: `${Prefix}/creditExposure`, params: { companyId } });
}
