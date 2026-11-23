import type { KpiItem, TodoItem } from './types';
import { kcgUi } from '#/locales/kcg-ui';

// These are API-owned UI metadata, not product/customer/store record fields.
// Resolve by stable keys; never translate a recent document's business title.
const kpiLabels: Record<string, string> = {
  supplierActive: '合作中供应商',
  supplierPending: '供应商待审',
  skuTotal: '商品 SKU',
  purchasePending: '采购待审',
  purchaseShipping: '采购在途',
  domesticPending: '国内待入库',
  firstMileTransit: '头程在途',
  overseasPending: '海外待入库',
  storeTotal: '门店数',
  salesPending: '销售待审',
  financePending: '财务待办',
};

const systemLabels: Record<string, string> = {
  '供应商待审': '供应商待审',
  '采购待审': '采购待审',
  '国内待入库': '国内待入库',
  '头程在途': '头程在途',
  '海外待入库': '海外待入库',
  '销售待审': '销售待审',
  '财务待办': '财务待办',
  '供应商': '供应商',
  '采购': '采购',
  '销售': '销售',
  '仓储': '仓储',
  '财务': '财务',
};

const todoTemplates: Record<string, string> = {
  supplierPending: '{0} 家待合作审核',
  purchasePending: '{0} 笔采购待审',
  domesticPending: '{0} 单国内待入库',
  firstMileTransit: '{0} 单头程在途',
  overseasPending: '{0} 单海外待入库',
  salesPending: '{0} 笔销售待审',
  financePending: '{0} 笔财务待办',
};
const fallbackIds: Record<string, string> = {
  s: 'supplierPending', p: 'purchasePending', d: 'domesticPending',
  f: 'firstMileTransit', so: 'salesPending',
};

export function kpiLabel(item: KpiItem): string {
  const source = kpiLabels[item.key];
  return source ? kcgUi(source) : item.label;
}

export function systemLabel(source: string | undefined): string {
  return (source && systemLabels[source]) ? kcgUi(source) : source || '';
}

export function todoTitle(item: TodoItem): string {
  const template = todoTemplates[fallbackIds[item.id] || item.id];
  return template && item.count !== undefined ? kcgUi(template, [item.count]) : item.title;
}
