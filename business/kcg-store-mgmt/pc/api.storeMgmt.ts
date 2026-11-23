import { defHttp } from '#/api/request';

const Prefix = '/api/example/KcgStoreMgmt';

export const getCompanyList = (d: Recordable) => defHttp.post({ url: `${Prefix}/company/getList`, data: d });
export const getCompanyInfo = (id: string) => defHttp.get({ url: `${Prefix}/company/${id}` });
export const createCompany = (d: Recordable) => defHttp.post({ url: `${Prefix}/company`, data: d });
export const updateCompany = (d: Recordable) => defHttp.put({ url: `${Prefix}/company/${d.id}`, data: d });
export const deleteCompany = (id: string) => defHttp.delete({ url: `${Prefix}/company/${id}` });
export const batchDeleteCompany = (ids: string[]) =>
  defHttp.delete({ url: `${Prefix}/company/batchRemove`, data: ids });
export const createCustomerFromCompany = (id: string) =>
  defHttp.post({ url: `${Prefix}/company/${id}/createCustomer` });
export const linkCustomerToCompany = (id: string, customerId: string) =>
  defHttp.post({ url: `${Prefix}/company/${id}/linkCustomer`, data: { customerId } });

export const getStoreList = (d: Recordable) => defHttp.post({ url: `${Prefix}/store/getList`, data: d });
export const getStoreStats = () => defHttp.get({ url: `${Prefix}/store/stats` });
export const getStoreInfo = (id: string) => defHttp.get({ url: `${Prefix}/store/${id}` });
export const createStore = (d: Recordable) => defHttp.post({ url: `${Prefix}/store`, data: d });
export const updateStore = (d: Recordable) => defHttp.put({ url: `${Prefix}/store/${d.id}`, data: d });
/** 转让门店负责人（影响门店订单「我的门店」归属） */
export const transferStoreOwner = (id: string, ownerId: string) =>
  defHttp.post({ url: `${Prefix}/store/${id}/transferOwner`, data: { ownerId } });
export const deleteStore = (id: string) => defHttp.delete({ url: `${Prefix}/store/${id}` });
export const batchDeleteStore = (ids: string[]) =>
  defHttp.delete({ url: `${Prefix}/store/batchRemove`, data: ids });

export const getOnboardList = (d: Recordable) => defHttp.post({ url: `${Prefix}/onboard/getList`, data: d });
export const getOnboardInfo = (id: string) => defHttp.get({ url: `${Prefix}/onboard/${id}` });
export const createOnboard = (d: Recordable) => defHttp.post({ url: `${Prefix}/onboard`, data: d });
export const updateOnboard = (d: Recordable) => defHttp.put({ url: `${Prefix}/onboard/${d.id}`, data: d });
export const auditOnboard = (d: Recordable) => defHttp.post({ url: `${Prefix}/onboard/audit`, data: d });
export const deleteOnboard = (id: string) => defHttp.delete({ url: `${Prefix}/onboard/${id}` });
export const batchDeleteOnboard = (ids: string[]) =>
  defHttp.delete({ url: `${Prefix}/onboard/batchRemove`, data: ids });

export const getCreditList = (d: Recordable) => defHttp.post({ url: `${Prefix}/credit/getList`, data: d });
export const getCreditInfo = (id: string) => defHttp.get({ url: `${Prefix}/credit/${id}` });
export const createCredit = (d: Recordable) => defHttp.post({ url: `${Prefix}/credit`, data: d });
export const updateCredit = (d: Recordable) => defHttp.put({ url: `${Prefix}/credit/${d.id}`, data: d });
export const auditCredit = (d: Recordable) => defHttp.post({ url: `${Prefix}/credit/audit`, data: d });
export const deleteCredit = (id: string) => defHttp.delete({ url: `${Prefix}/credit/${id}` });
export const batchDeleteCredit = (ids: string[]) =>
  defHttp.delete({ url: `${Prefix}/credit/batchRemove`, data: ids });
