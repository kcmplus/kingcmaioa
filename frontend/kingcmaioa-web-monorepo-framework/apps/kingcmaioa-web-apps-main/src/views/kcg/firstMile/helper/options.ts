export const STATUS_OPTIONS = [
  { value: 'pending_pack', label: '待装箱', color: 'default' },
  { value: 'pending_ship', label: '待发运', color: 'processing' },
  { value: 'in_transit', label: '在途', color: 'cyan' },
  { value: 'arrived', label: '已到仓', color: 'warning' },
  { value: 'inbounded', label: '已到仓(已入库)', color: 'success' },
  { value: 'cancelled', label: '已作废', color: 'error' },
];

/** 主流程步骤（不含作废） */
export const FLOW_STEPS = [
  {
    key: 'pending_pack',
    title: '待装箱',
    desc: '锁定国内库存，等待装箱',
  },
  {
    key: 'pending_ship',
    title: '待发运',
    desc: '装箱完成，等待出库发运',
  },
  {
    key: 'in_transit',
    title: '在途',
    desc: '已扣国内库存，运输中',
  },
  {
    key: 'arrived',
    title: '已到仓',
    desc: '到达国外仓，待确认入库',
  },
  {
    key: 'inbounded',
    title: '已入库',
    desc: '国外仓库存已增加',
  },
];

export const SHIP_METHOD_OPTIONS = [
  { value: '海运', label: '海运' },
  { value: '空运', label: '空运' },
  { value: '铁路', label: '铁路' },
  { value: '快递', label: '快递' },
  { value: '卡航', label: '卡航' },
];

export const INBOUND_STATUS_LABEL: Record<string, string> = {
  none: '未到入库环节',
  pending: '待入库',
  done: '已入库',
};

export function statusLabel(v?: string) {
  return STATUS_OPTIONS.find((o) => o.value === v)?.label || v || '—';
}

export function statusColor(v?: string) {
  return STATUS_OPTIONS.find((o) => o.value === v)?.color || 'default';
}

/** 列表 Tab「已到仓」展示文案 */
export function displayStatus(row: Recordable) {
  if (row?.status === 'inbounded') return '已到仓·已入库';
  if (row?.status === 'arrived') return '已到仓·待入库';
  return statusLabel(row?.status);
}

export function inboundStatusLabel(v?: string) {
  if (!v) return '—';
  return INBOUND_STATUS_LABEL[v] || v;
}

/** 当前状态在主流程中的下标；作废返回 -1 */
export function flowStepIndex(status?: string): number {
  if (!status || status === 'cancelled') return -1;
  const idx = FLOW_STEPS.findIndex((s) => s.key === status);
  return idx >= 0 ? idx : 0;
}
