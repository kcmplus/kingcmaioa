import { defHttp } from '#/api/request';
const P = '/api/example/KcgChain';
export const chainList = async (table: string, data: Recordable = {}) => {
  try {
    const r: any = await defHttp.post({ url: `${P}/list/${table}`, data });
    // #region agent log
    const payload = r && r.data !== undefined && r.list === undefined ? r.data : r;
    fetch('http://127.0.0.1:7261/ingest/94638963-3d86-4f52-a44a-4f2a3940461a',{method:'POST',headers:{'Content-Type':'application/json','X-Debug-Session-Id':'90be72'},body:JSON.stringify({sessionId:'90be72',runId:'post-fix',hypothesisId:'A',location:'chainFull.ts:chainList',message:'chainList http ok',data:{table,rType:typeof r,rKeys:r&&typeof r==='object'?Object.keys(r):[],code:r&&r.code,listLen:Array.isArray(r&&r.list)?r.list.length:null,dataListLen:Array.isArray(r&&r.data&&r.data.list)?r.data.list.length:null,payloadListLen:Array.isArray(payload&&payload.list)?payload.list.length:null},timestamp:Date.now()})}).catch(()=>{});
    // #endregion
    return payload;
  } catch (e: any) {
    // #region agent log
    fetch('http://127.0.0.1:7261/ingest/94638963-3d86-4f52-a44a-4f2a3940461a',{method:'POST',headers:{'Content-Type':'application/json','X-Debug-Session-Id':'90be72'},body:JSON.stringify({sessionId:'90be72',runId:'pre-fix',hypothesisId:'C',location:'chainFull.ts:chainList',message:'chainList http fail',data:{table,err:String(e&&e.message||e)},timestamp:Date.now()})}).catch(()=>{});
    // #endregion
    throw e;
  }
};
export const syncCluePool = (productIds: string[]) => defHttp.post({ url: `${P}/syncCluePool`, data: { productIds } });
export const createClueOrder = (data: Recordable) => defHttp.post({ url: `${P}/clueOrder`, data });
export const auditClue = (id: string, action: string) => defHttp.post({ url: `${P}/clueOrder/${id}/audit`, data: { action } });
export const createFromClueOrders = (ids: string[]) => defHttp.post({ url: `${P}/createFromClueOrders`, data: { ids } });
export const saveReceipt = (data: Recordable) => defHttp.post({ url: `${P}/receipt`, data });
export const createFirstMile = (data: Recordable) => defHttp.post({ url: `${P}/firstMile`, data });
export const saveExpense = (data: Recordable) => defHttp.post({ url: `${P}/expense`, data });
export const saveInbound = (data: Recordable) => defHttp.post({ url: `${P}/inbound`, data });
export const confirmAllocate = (shipId: string, rows: Recordable[]) => defHttp.post({ url: `${P}/allocate/${shipId}`, data: { rows } });
export const newProducts = () => defHttp.post({ url: `${P}/newProducts`, data: {} });
export const createSales = (data: Recordable) => defHttp.post({ url: `${P}/salesOrder`, data });
export const createFinance = (data: Recordable) => defHttp.post({ url: `${P}/financeDoc`, data });
export const financeSummary = (salesOrderId = '') => defHttp.post({ url: `${P}/financeSummary`, data: { salesOrderId } });
export const storeAccount = (data: Recordable) => defHttp.post({ url: `${P}/storeAccount`, data });
export const saveVisit = (data: Recordable) => defHttp.post({ url: `${P}/visit`, data });
export const saveCostAdjust = (data: Recordable) => defHttp.post({ url: `${P}/costAdjust`, data });
export const productBatch = (action: string, ids: string[]) => defHttp.post({ url: `${P}/productBatch`, data: { action, ids } });
