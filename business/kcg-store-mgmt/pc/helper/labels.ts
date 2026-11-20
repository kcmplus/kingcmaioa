import { getAuthMediaUrl } from '#/utils/kingcmaioa';

export const accountMap: Record<string, string> = {
  profile: '仅建档',
  auditing: '审核中',
  opened: '已开户',
  rejected: '已拒绝',
};

export const creditMap: Record<string, string> = {
  none: '未申请',
  pending: '审核中',
  approved: '已授信',
  rejected: '已拒绝',
};

export const tradeMap: Record<string, string> = {
  cannot_order: '不可下单',
  prepaid: '预付款',
  credit: '额度账期',
};

export const applyStatusMap: Record<string, string> = {
  draft: '草稿',
  pending: '待审核',
  approved: '已通过',
  rejected: '已拒绝',
  returned: '退回补充',
};

export function lb(map: Record<string, string>, key?: string) {
  if (!key) return '-';
  return map[key] || key;
}

export function creditDisplay(row: Recordable) {
  if (row.creditStatus === 'approved' && (row.creditLimit || row.paymentTerm)) {
    const limit = row.creditLimit != null ? `$${Number(row.creditLimit).toLocaleString()}` : '';
    const term = row.paymentTerm || '';
    return [limit, term].filter(Boolean).join(' / ') || '已授信';
  }
  return lb(creditMap, row.creditStatus);
}

export function storePhotoSrc(url?: string) {
  if (!url) return '';
  if (/^https?:\/\//i.test(url) || url.startsWith('data:') || url.startsWith('blob:')) return url;
  return getAuthMediaUrl(url);
}
