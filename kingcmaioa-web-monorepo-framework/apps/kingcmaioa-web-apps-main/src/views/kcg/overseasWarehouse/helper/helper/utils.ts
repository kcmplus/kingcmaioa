/** 国外仓库 · 展示工具 */
import { firstImageUrl, labelOf, type DictOption } from '#/views/kcg/productCenter/helper/options';

export { firstImageUrl, labelOf };
export type { DictOption };

export function money(v: any, digits = 2): string {
  const n = Number(v);
  if (!Number.isFinite(n)) return '-';
  return n.toLocaleString('en-US', { minimumFractionDigits: digits, maximumFractionDigits: digits });
}

export function packText(row: Recordable): string {
  const parts = [row.packConvert, row.specModel].filter(Boolean);
  if (parts.length) return parts.join(' · ');
  return row.baseUnit || '箱';
}

export function isLowStock(row: Recordable): boolean {
  const stock = Number(row.availableQty);
  if (!Number.isFinite(stock)) return false;
  return stock > 0 && stock <= 20;
}

export function isInStock(row: Recordable): boolean {
  return Number(row.availableQty) > 0;
}
