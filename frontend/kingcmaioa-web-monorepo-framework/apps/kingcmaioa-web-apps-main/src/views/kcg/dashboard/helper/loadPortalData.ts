import { getPortalOverview } from '#/api/kcg/portal';
import { getList as getSupplierList } from '#/api/kcg/supplierCenter';
import { getList as getProductList } from '#/api/kcg/productCenter';
import { getKpi as getPurchaseKpi, getList as getPurchaseList } from '#/api/kcg/purchaseCenter';
import { getKpi as getDomesticInboundKpi } from '#/api/kcg/domesticInbound';
import { getKpi as getFirstMileKpi } from '#/api/kcg/firstMile';
import { getStoreStats } from '#/api/kcg/storeMgmt';
import { getSoKpi, getSoList } from '#/api/kcg/storeSales';

import type { PortalOverview, PortalView } from './types';

function unwrap(res: any) {
  if (!res) return {};
  if (res.data !== undefined && res.list === undefined && !res.kpis) return res.data;
  return res;
}

function emptyOverview(): PortalOverview {
  return {
    kpis: [],
    todoBar: { labels: [], values: [] },
    statusPie: [],
    trend: { dates: [], purchase: [], inbound: [], sales: [] },
    hotProducts: [],
    todos: [],
    recentDocs: [],
  };
}

function normalize(raw: any): PortalOverview {
  const r = unwrap(raw) || {};
  return {
    start: r.start,
    end: r.end,
    view: r.view,
    kpis: Array.isArray(r.kpis) ? r.kpis : [],
    todoBar: {
      labels: r.todoBar?.labels || [],
      values: (r.todoBar?.values || []).map((n: any) => Number(n) || 0),
    },
    statusPie: Array.isArray(r.statusPie) ? r.statusPie : [],
    trend: {
      dates: r.trend?.dates || [],
      purchase: (r.trend?.purchase || []).map((n: any) => Number(n) || 0),
      inbound: (r.trend?.inbound || []).map((n: any) => Number(n) || 0),
      sales: (r.trend?.sales || []).map((n: any) => Number(n) || 0),
    },
    hotProducts: Array.isArray(r.hotProducts) ? r.hotProducts : [],
    todos: Array.isArray(r.todos) ? r.todos : [],
    recentDocs: Array.isArray(r.recentDocs) ? r.recentDocs : [],
  };
}

/** 主路径：门户聚合接口；失败则降级拼装各模块 KPI（无趋势） */
export async function loadPortalData(opts: {
  start: number;
  end: number;
  view: PortalView;
}): Promise<PortalOverview> {
  try {
    const res = await getPortalOverview({ start: opts.start, end: opts.end, view: opts.view });
    const data = normalize(res);
    if (data.kpis.length || data.trend.dates.length || data.hotProducts.length) {
      return data;
    }
  } catch {
    /* fallback below */
  }
  return fallbackOverview();
}

async function fallbackOverview(): Promise<PortalOverview> {
  const page = { currentPage: 1, pageSize: 1 };
  const settle = async <T>(p: Promise<T>, fb: T): Promise<T> => {
    try {
      return await p;
    } catch {
      return fb;
    }
  };

  const [supActive, supPending, products, purchaseKpi, domesticKpi, firstMileKpi, storeStats, soKpi, purchaseList, soList] =
    await Promise.all([
      settle(getSupplierList({ ...page, supplierStatus: '合作中' }), null),
      settle(getSupplierList({ ...page, supplierStatus: '合作审核中' }), null),
      settle(getProductList({ currentPage: 1, pageSize: 12 }), null),
      settle(getPurchaseKpi(), null),
      settle(getDomesticInboundKpi(), null),
      settle(getFirstMileKpi(), null),
      settle(getStoreStats(), null),
      settle(getSoKpi(), null),
      settle(getPurchaseList({ currentPage: 1, pageSize: 6 }), null),
      settle(getSoList({ currentPage: 1, pageSize: 6 }), null),
    ]);

  const totalOf = (res: any) => {
    const r = unwrap(res);
    return Number(r?.pagination?.total ?? r?.total ?? (Array.isArray(r?.list) ? r.list.length : 0)) || 0;
  };
  const listOf = (res: any) => {
    const r = unwrap(res);
    return Array.isArray(r?.list) ? r.list : Array.isArray(r) ? r : [];
  };
  const num = (v: any) => Number(v) || 0;

  const pk = unwrap(purchaseKpi) || {};
  const dk = unwrap(domesticKpi) || {};
  const fk = unwrap(firstMileKpi) || {};
  const ss = unwrap(storeStats) || {};
  const sk = unwrap(soKpi) || {};

  const supplierPending = totalOf(supPending);
  const purchasePending = num(pk.approving ?? pk.pendingApprove ?? pk.todo);
  const domesticPending = num(dk.pendingAccept ?? dk.pending ?? dk.todo);
  const firstMileTransit = num(fk.inTransit ?? fk.shipping ?? fk.todo);
  const salesPending = num(sk.pending ?? sk.pendingAudit ?? sk.todo);

  const kpis = [
    { key: 'supplierActive', label: '合作中供应商', value: totalOf(supActive), stage: 'master', path: '/kcg/supplierCenter/index' },
    { key: 'supplierPending', label: '供应商待审', value: supplierPending, stage: 'master', path: '/kcg/supplierCenter/index' },
    { key: 'skuTotal', label: '商品 SKU', value: totalOf(products), stage: 'master', path: '/kcg/productCenter/index' },
    { key: 'purchasePending', label: '采购待审', value: purchasePending, stage: 'purchase', path: '/kcg/purchaseCenter/index' },
    { key: 'purchaseShipping', label: '采购在途', value: num(pk.shipping ?? pk.inTransit), stage: 'purchase', path: '/kcg/purchaseCenter/index' },
    { key: 'domesticPending', label: '国内待入库', value: domesticPending, stage: 'warehouse', path: '/kcg/domesticInbound/index' },
    { key: 'firstMileTransit', label: '头程在途', value: firstMileTransit, stage: 'warehouse', path: '/kcg/firstMile/index' },
    { key: 'storeTotal', label: '门店数', value: num(ss.total ?? ss.storeCount), stage: 'sales', path: '/kcg/storeMgmt/store/index' },
    { key: 'salesPending', label: '销售待审', value: salesPending, stage: 'sales', path: '/kcg/salesOrder/index' },
  ];

  const todoBar = {
    labels: ['供应商待审', '采购待审', '国内待入库', '头程在途', '销售待审'],
    values: [supplierPending, purchasePending, domesticPending, firstMileTransit, salesPending],
  };

  const todos = [
    supplierPending && { id: 's', tag: '供应商', title: `${supplierPending} 家待合作审核`, path: '/kcg/supplierCenter/index', count: supplierPending },
    purchasePending && { id: 'p', tag: '采购', title: `${purchasePending} 笔采购待审`, path: '/kcg/purchaseCenter/index', count: purchasePending },
    domesticPending && { id: 'd', tag: '仓储', title: `${domesticPending} 单国内待入库`, path: '/kcg/domesticInbound/index', count: domesticPending },
    firstMileTransit && { id: 'f', tag: '仓储', title: `${firstMileTransit} 单头程在途`, path: '/kcg/firstMile/index', count: firstMileTransit },
    salesPending && { id: 'so', tag: '销售', title: `${salesPending} 笔销售待审`, path: '/kcg/salesOrder/index', count: salesPending },
  ].filter(Boolean) as PortalOverview['todos'];

  const hotProducts = listOf(products).slice(0, 12).map((p: any) => ({
    id: p.id,
    name: p.productName,
    skuCode: p.skuCode,
    salePrice: p.salePrice,
    purchasePrice: p.purchasePrice,
    image: typeof p.productImages === 'string' && p.productImages.startsWith('[')
      ? (() => {
          try {
            const arr = JSON.parse(p.productImages);
            return arr?.[0]?.url || arr?.[0] || '';
          } catch {
            return '';
          }
        })()
      : p.productImages || p.image || '',
    path: '/kcg/productCenter/index',
  }));

  const recentDocs = [
    ...listOf(purchaseList).slice(0, 5).map((row: any) => ({
      id: `po-${row.id}`,
      billNo: row.poNo || row.billNo || '-',
      title: row.supplierName || '采购单',
      status: row.poStatus || row.status || '-',
      type: '采购',
      path: '/kcg/purchaseCenter/index',
    })),
    ...listOf(soList).slice(0, 5).map((row: any) => ({
      id: `so-${row.id}`,
      billNo: row.soNo || row.billNo || '-',
      title: row.storeName || '销售订单',
      status: row.status || row.auditStatus || '-',
      type: '销售',
      path: '/kcg/salesOrder/index',
    })),
  ];

  return {
    ...emptyOverview(),
    kpis,
    todoBar,
    todos,
    hotProducts,
    recentDocs,
  };
}
