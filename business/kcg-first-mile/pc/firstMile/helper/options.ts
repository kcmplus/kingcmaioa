export const STATUS_OPTIONS = [
  { value: 'pending_pack', label: '待装箱', color: 'default' },
  { value: 'pending_ship', label: '待发运', color: 'processing' },
  { value: 'in_transit', label: '在途', color: 'cyan' },
  { value: 'arrived', label: '已到仓', color: 'warning' },
  { value: 'inbounded', label: '已到仓(已入库)', color: 'success' },
  { value: 'cancelled', label: '已作废', color: 'error' },
];

export const SHIP_METHOD_OPTIONS = [
  { value: '海运', label: '海运' },
  { value: '空运', label: '空运' },
  { value: '铁路', label: '铁路' },
  { value: '快递', label: '快递' },
  { value: '卡航', label: '卡航' },
];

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
