export type DictOption = { label: string; value: string; color?: string };

export const PO_SCENE_OPTIONS: DictOption[] = [
  { label: '需求采购', value: 'clue' },
  { label: '安全库存补货', value: 'safety' },
  { label: '销售缺货补货', value: 'salesOos' },
  { label: '新品首次采购', value: 'newProduct' },
  { label: '直接新采购', value: 'direct' },
  { label: '常规商品补货', value: 'regular' },
];

export const PURCHASE_TYPE_OPTIONS: DictOption[] = [
  { label: '国内采购', value: 'domestic' },
  { label: '国外采购', value: 'usLocal' },
];

export const PO_STATUS_OPTIONS: DictOption[] = [
  { label: '草稿', value: 'draft', color: 'default' },
  { label: '待审批', value: 'approving', color: 'orange' },
  { label: '待发货', value: 'toShip', color: 'gold' },
  { label: '国内在途', value: 'shipping', color: 'blue' },
  /** 历史数据兼容：国内到仓后原写入此状态，现统一按待收货展示 */
  { label: '待收货', value: 'domesticArrived', color: 'error' },
  { label: '待收货', value: 'toReceive', color: 'error' },
  { label: '部分入库', value: 'partial', color: 'warning' },
  { label: '已完成', value: 'done', color: 'success' },
  { label: '已关闭', value: 'closed', color: 'default' },
];

export const SOURCE_TYPE_OPTIONS: DictOption[] = [
  { label: '需求订单', value: 'clue' },
  { label: '选品购物车', value: 'cart' },
  { label: '补货需求单', value: 'replenish' },
  { label: '销售订单', value: 'salesOrder' },
  { label: '直接采购', value: 'direct' },
];

export const DEMAND_TYPE_OPTIONS: DictOption[] = [
  { label: '门店需求', value: 'store' },
  { label: '销售补货', value: 'sales' },
  { label: '安全库存', value: 'safety' },
  { label: '新品备货', value: 'newProduct' },
];

/** 仅国内仓；页面不再区分海外 */
export const WAREHOUSE_OPTIONS: DictOption[] = [
  { label: '国内集货仓-上海', value: '国内集货仓-上海' },
  { label: '国内集货仓-广州', value: '国内集货仓-广州' },
  { label: '国内集货仓-深圳', value: '国内集货仓-深圳' },
];

export const PAY_METHOD_OPTIONS: DictOption[] = [
  { label: '月结30天', value: '月结30天' },
  { label: '月结60天', value: '月结60天' },
  { label: '货到付款', value: '货到付款' },
  { label: '预付全款', value: '预付全款' },
];

/** KPI：待发货 = toShip；在途 = shipping；其余直通收货完成 */
export const ORDERED_STATUS_IN = 'toShip,shipping';
export const DOMESTIC_TOSHIP_IN = 'toShip';

export const LOG_TYPE_LABELS: Record<string, string> = {
  draft: '采购草稿',
  submit: '提交审批',
  approve_sup: '主管审批',
  approve_fin: '财务审批',
  place: '采购下单',
  ship: '供应商发货',
  transit: '运输中',
  arrive_cn: '到达国内仓',
  arrive: '到货',
  receive: '待收货',
  done: '已完成',
  close: '关闭',
  other: '其他',
};

export function labelOf(options: DictOption[], value?: string) {
  if (value == null || value === '') return '-';
  return options.find((o) => o.value === value)?.label || value;
}

export function statusColor(value?: string) {
  return PO_STATUS_OPTIONS.find((o) => o.value === value)?.color || 'default';
}

export function money(val: any) {
  if (val == null || val === '') return '—';
  return `¥${Number(val).toLocaleString(undefined, { minimumFractionDigits: 0, maximumFractionDigits: 2 })}`;
}

export function displayStatus(row: Recordable) {
  const hit = PO_STATUS_OPTIONS.find((o) => o.value === row?.poStatus);
  return { label: hit?.label || row?.poStatus || '-', color: hit?.color || 'default' };
}
