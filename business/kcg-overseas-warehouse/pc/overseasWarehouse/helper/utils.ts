/** 国外仓库商品 · 展示工具（对齐国内仓库商品） */
import { firstImageUrl } from '#/views/kcg/productCenter/helper/options';

export { firstImageUrl };

export function money(v: any, digits = 2): string {
  const n = Number(v);
  if (!Number.isFinite(n)) return '-';
  return n.toLocaleString('zh-CN', { minimumFractionDigits: digits, maximumFractionDigits: digits });
}

export function qtyText(v: any): string {
  const n = Number(v);
  if (!Number.isFinite(n)) return '0';
  return String(n);
}

export function isInStock(row: Recordable): boolean {
  return Number(row.availableQty) > 0;
}
