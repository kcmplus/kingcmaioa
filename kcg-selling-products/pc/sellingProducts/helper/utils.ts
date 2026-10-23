/** 销售选品 · 展示工具 */
import { firstImageUrl, labelOf, type DictOption } from '#/views/kcg/productCenter/helper/options';

export { firstImageUrl, labelOf };
export type { DictOption };

export function money(v: any, digits = 2): string {
  const n = Number(v);
  if (!Number.isFinite(n)) return '-';
  return n.toLocaleString('en-US', { minimumFractionDigits: digits, maximumFractionDigits: digits });
}

export function packText(row: Recordable): string {
  if (row.packConvert) return String(row.packConvert);
  const qty = row.pcsPerCase ?? row.boxQty ?? row.casePack ?? row.unitsPerCase;
  if (qty != null && qty !== '') return `${qty}盒/箱`;
  const parts = [row.netContent, row.specModel].filter(Boolean);
  if (parts.length) return parts.join(' · ');
  return row.salesUnit ? `${row.salesUnit}` : '';
}

/** 参考采购价（人民币） */
export function refPurchasePrice(row: Recordable): number | undefined {
  const n = Number(row.purchasePrice ?? row.salePrice ?? row.wholesalePrice);
  return Number.isFinite(n) ? n : undefined;
}

export function isLowStock(row: Recordable): boolean {
  const stock = Number(row.availableStock);
  if (!Number.isFinite(stock)) return false;
  const safety = Number(row.safetyStock);
  if (Number.isFinite(safety) && safety > 0) return stock > 0 && stock <= safety;
  return stock > 0 && stock <= 20;
}

export function isInStock(row: Recordable): boolean {
  return Number(row.availableStock) > 0;
}

export function customerLabel(row: Recordable): string {
  const name = row.dbaName || row.legalName || '-';
  const code = row.applyNo || '';
  return code ? `${name}  ${code}` : name;
}

export function storeLabel(row: Recordable): string {
  const name = row.storeName || '-';
  const code = row.storeCode || '';
  return code ? `${name}  ${code}` : name;
}
