/** 商品中心字典 / 选项（与低代码字典编码对齐，前端可先本地兜底） */
import dayjs from 'dayjs';
import { getAuthMediaUrl } from '#/utils/kingcmaioa';

export const PRODUCT_TYPE_OPTIONS = [
  { label: '标准商品', value: 'standard', color: '#7367f0' },
  { label: '组合商品', value: 'combo', color: '#00cfe8' },
  { label: '服务商品', value: 'service', color: '#28c76f' },
  { label: '称重商品', value: 'weigh', color: '#ff9f43' },
];

export const MATERIAL_TYPE_OPTIONS = [
  { label: '成品', value: 'finished', color: '#7367f0' },
  { label: '半成品', value: 'semi', color: '#00cfe8' },
  { label: '原材料', value: 'raw', color: '#ff9f43' },
  { label: '包材', value: 'pack', color: '#a5a3ae' },
];

/** 品牌：与供应商中心共用基础数据（kcgSupplierBrand），弹框选择维护 */
export const BRAND_OPTIONS = [
  { label: '自有品牌', value: '自有品牌', color: '#7367f0' },
  { label: '代理品牌', value: '代理品牌', color: '#ff9f43' },
  { label: '白牌', value: '白牌', color: '#00cfe8' },
];

export const CATEGORY1_OPTIONS = [
  {
    label: '方便食品',
    value: 'instant',
    color: '#28c76f',
    children: [
      { label: '方便面', value: 'instant_noodle', color: '#28c76f' },
      { label: '速食粥', value: 'instant_porridge', color: '#00cfe8' },
      { label: '自热食品', value: 'self_heating', color: '#ff9f43' },
    ],
  },
  {
    label: '休闲食品',
    value: 'snack',
    color: '#ff9f43',
    children: [
      { label: '坚果炒货', value: 'nuts', color: '#ff9f43' },
      { label: '膨化食品', value: 'puffed', color: '#ea5455' },
      { label: '糖果巧克力', value: 'candy', color: '#7367f0' },
    ],
  },
  {
    label: '乳制品',
    value: 'dairy',
    color: '#00cfe8',
    children: [
      { label: '液态奶', value: 'milk', color: '#00cfe8' },
      { label: '酸奶', value: 'yogurt', color: '#28c76f' },
      { label: '奶粉', value: 'milk_powder', color: '#7367f0' },
    ],
  },
  {
    label: '饮料',
    value: 'beverage',
    color: '#ea5455',
    children: [
      { label: '冰红茶', value: 'iced_tea', color: '#ff9f43' },
      { label: '矿泉水', value: 'water', color: '#00cfe8' },
      { label: '果汁', value: 'juice', color: '#28c76f' },
    ],
  },
];

export const SALE_STATUS_OPTIONS = [
  { label: '待上架', value: 'pending', color: 'warning', tone: '#ff9f43', soft: 'rgba(255, 159, 67, 0.14)' },
  { label: '在售', value: 'onsale', color: 'success', tone: '#28c76f', soft: 'rgba(40, 199, 111, 0.14)' },
  { label: '暂停销售', value: 'paused', color: 'default', tone: '#a5a3ae', soft: 'rgba(165, 163, 174, 0.16)' },
  { label: '已停用', value: 'disabled', color: 'error', tone: '#ea5455', soft: 'rgba(234, 84, 85, 0.14)' },
];

export const CURRENCY_OPTIONS = [
  { label: 'CNY 人民币', value: 'CNY', color: '#7367f0' },
  { label: 'USD 美元', value: 'USD', color: '#28c76f' },
  { label: 'HKD 港币', value: 'HKD', color: '#ff9f43' },
];

export const VIRTUAL_CATEGORY_OPTIONS = [
  { label: '爆品专区', value: 'hot', color: '#ea5455' },
  { label: '新品推荐', value: 'new', color: '#7367f0' },
  { label: '高毛利', value: 'margin', color: '#28c76f' },
  { label: '季节限定', value: 'season', color: '#ff9f43' },
];

export const TAG_OPTIONS = [
  { label: '新品', value: '新品', color: '#7367f0' },
  { label: '高毛利', value: '高毛利', color: '#28c76f' },
  { label: '适合送礼', value: '适合送礼', color: '#ff9f43' },
  { label: '爆款', value: '爆款', color: '#ea5455' },
];

export const PURCHASE_UNIT_OPTIONS = [
  { label: '箱', value: '箱', color: '#7367f0' },
  { label: '盒', value: '盒', color: '#00cfe8' },
  { label: '袋', value: '袋', color: '#28c76f' },
  { label: '件', value: '件', color: '#ff9f43' },
  { label: '瓶', value: '瓶', color: '#ea5455' },
  { label: '公斤', value: '公斤', color: '#a5a3ae' },
];

export const UNIT_OPTIONS = [
  { label: '盒', value: '盒', color: '#00cfe8' },
  { label: '箱', value: '箱', color: '#7367f0' },
  { label: '袋', value: '袋', color: '#28c76f' },
  { label: '件', value: '件', color: '#ff9f43' },
  { label: '瓶', value: '瓶', color: '#ea5455' },
  { label: '包', value: '包', color: '#a5a3ae' },
  { label: '公斤', value: '公斤', color: '#826fd7' },
  { label: '个', value: '个', color: '#4b465c' },
];

export const TAX_INCLUSIVE_OPTIONS = [
  { label: '含税', value: '含税', color: '#28c76f', tone: '#28c76f', soft: 'rgba(40, 199, 111, 0.14)' },
  { label: '未税', value: '未税', color: '#ff9f43', tone: '#ff9f43', soft: 'rgba(255, 159, 67, 0.14)' },
];

export const SHELF_LIFE_UNIT_OPTIONS = [
  { label: '天', value: 'day', color: '#00cfe8' },
  { label: '月', value: 'month', color: '#7367f0' },
  { label: '年', value: 'year', color: '#ff9f43' },
];

export const BARCODE_TYPE_OPTIONS = [
  { label: 'EAN-13', value: 'ean13', color: '#7367f0' },
  { label: 'UPC', value: 'upc', color: '#00cfe8' },
  { label: '箱码', value: 'case', color: '#ff9f43' },
  { label: '自定义', value: 'custom', color: '#a5a3ae' },
];

export const PACKAGE_LEVEL_OPTIONS = [
  { label: '单品', value: 'item', color: '#28c76f' },
  { label: '内包装', value: 'inner', color: '#00cfe8' },
  { label: '箱', value: 'case', color: '#7367f0' },
  { label: '托盘', value: 'pallet', color: '#ff9f43' },
];

export const WAREHOUSE_OPTIONS = [
  { label: '华东中心仓', value: 'wh_east', color: '#7367f0' },
  { label: '华南中心仓', value: 'wh_south', color: '#28c76f' },
  { label: '华北中心仓', value: 'wh_north', color: '#00cfe8' },
  { label: '西南仓', value: 'wh_west', color: '#ff9f43' },
];

export const PRODUCT_STATUS_OPTIONS = [
  // 草稿与启用是两个维度：草稿表示主档尚未补齐，不等同于“已启用”
  { label: '草稿', value: 'draft', color: '#ff9f43', tone: '#ff9f43', soft: 'rgba(255, 159, 67, 0.14)' },
  { label: '启用', value: 'enabled', color: '#28c76f', tone: '#28c76f', soft: 'rgba(40, 199, 111, 0.14)' },
  { label: '停用', value: 'disabled', color: '#ea5455', tone: '#ea5455', soft: 'rgba(234, 84, 85, 0.14)' },
];

export const PURCHASE_STATUS_OPTIONS = [
  { label: '可采购', value: 'enabled', color: '#28c76f', tone: '#28c76f', soft: 'rgba(40, 199, 111, 0.14)' },
  { label: '暂停采购', value: 'paused', color: '#ff9f43', tone: '#ff9f43', soft: 'rgba(255, 159, 67, 0.14)' },
  { label: '禁止采购', value: 'disabled', color: '#ea5455', tone: '#ea5455', soft: 'rgba(234, 84, 85, 0.14)' },
];

export const FORM_TABS = [
  { key: 'basic', label: '基础信息', sec: 's-basic' },
  { key: 'barcode', label: '条码与包装', sec: 's-barcode' },
  { key: 'ingredient', label: '统一配料表', sec: 's-ingredient' },
  { key: 'supplier', label: '关联供应商', sec: 's-supplier' },
];

/** 详情页分区（严格对齐 kcg-pages.html #p3） */
export const DETAIL_TABS = [
  { key: 'basic', label: '基础信息', sec: 's31' },
  { key: 'barcode', label: '条码与包装', sec: 's32' },
  { key: 'compliance', label: '核验与合规', sec: 's33' },
  { key: 'stock', label: '库存状态', sec: 's34' },
  { key: 'orders', label: '关联订单', sec: 's35' },
  { key: 'maint', label: '维护记录', sec: 's36' },
];

export const VERIFY_PATH_OPTIONS = [
  { label: '国内审批审核', value: 'cn_audit', color: '#6d5ef0' },
  { label: '美国标签核验', value: 'us_label', color: '#00cfe8' },
];

export const YES_NO_OPTIONS = [
  { label: '是', value: '1', color: '#28c76f' },
  { label: '否', value: '0', color: '#a5a3ae' },
];

export const SETTLE_TYPE_LABELS: Record<string, string> = {
  m30: '月结30天',
  m45: '月结45天',
  cod: '货到付款',
  prepay: '预付款',
};

export const INVOICE_TYPE_LABELS: Record<string, string> = {
  special: '增值税专用发票',
  normal: '普通发票',
};

export const PARTNER_LEVEL_LABELS: Record<string, string> = {
  pending: '待评估',
  strategic: '战略伙伴',
  core: '核心伙伴',
  standard: '标准伙伴',
};

export const SUPPLIER_TYPE_LABELS: Record<string, string> = {
  manufacturer: '生产商',
  brand: '品牌商',
  dealer: '经销商',
  service: '服务商',
};

export const CATEGORY_SUPPLIER_LABELS: Record<string, string> = {
  instant: '方便食品',
  snack: '休闲食品',
  dairy: '乳制品',
  beverage: '饮料',
};

export function settleLabel(code?: string) {
  if (!code) return '';
  return SETTLE_TYPE_LABELS[code] || code;
}

export function invoiceLabel(code?: string) {
  if (!code) return '';
  return INVOICE_TYPE_LABELS[code] || code;
}

export function partnerLevelLabel(code?: string) {
  if (!code) return '';
  return PARTNER_LEVEL_LABELS[code] || code;
}

export function supplierTypeLabel(code?: string) {
  if (!code) return '';
  return SUPPLIER_TYPE_LABELS[code] || code;
}

export function supplierCategoryLabel(code?: string) {
  if (!code) return '';
  return CATEGORY_SUPPLIER_LABELS[code] || code;
}

/** 报价状态：current | pending | expired */
export function priceStatusOf(row: { priceEffectiveDate?: any; priceExpiryDate?: any }) {
  const today = new Date();
  today.setHours(0, 0, 0, 0);
  const start = row.priceEffectiveDate ? new Date(row.priceEffectiveDate) : null;
  const end = row.priceExpiryDate ? new Date(row.priceExpiryDate) : null;
  if (start) start.setHours(0, 0, 0, 0);
  if (end) end.setHours(0, 0, 0, 0);
  if (start && start.getTime() > today.getTime()) return 'pending';
  if (end && end.getTime() < today.getTime()) return 'expired';
  return 'current';
}

export const PRICE_STATUS_META: Record<string, { label: string; color: string }> = {
  current: { label: '当前有效', color: 'success' },
  pending: { label: '待生效', color: 'warning' },
  expired: { label: '已失效', color: 'default' },
};

export function labelOf(options: { label: string; value: string }[], value?: string) {
  if (!value) return '-';
  const parts = String(value).split(/[,，;；|]/).map((s) => s.trim()).filter(Boolean);
  if (parts.length <= 1) {
    return options.find((o) => o.value === value || o.label === value)?.label || value || '-';
  }
  return parts
    .map((p) => options.find((o) => o.value === p || o.label === p)?.label || p)
    .join('、');
}

export function splitFlags(val?: string | null): string[] {
  if (!val) return [];
  return String(val).split(/[,，;；|]/).map((s) => s.trim()).filter(Boolean);
}

export function joinFlags(list: string[]): string {
  return (list || []).filter(Boolean).join(',');
}

export function optionTone(options: { value: string; color?: string; tone?: string }[], value?: string) {
  const hit = options.find((o) => o.value === value);
  return hit?.tone || hit?.color || '#7367f0';
}

export function parseImages(raw: any): any[] {
  if (!raw) return [];
  if (Array.isArray(raw)) return raw;
  if (typeof raw === 'string') {
    const s = raw.trim();
    if (!s) return [];
    try {
      const parsed = JSON.parse(s);
      if (Array.isArray(parsed)) return parsed;
      // 个别接口可能再包一层字符串
      if (typeof parsed === 'string') {
        try {
          const nested = JSON.parse(parsed);
          return Array.isArray(nested) ? nested : [];
        } catch {
          return [];
        }
      }
      return [];
    } catch {
      return [];
    }
  }
  return [];
}

/** 取出文件对象上的相对路径（优先缩略图） */
export function pickMediaPath(item: any, preferThumb = true): string {
  if (!item) return '';
  if (typeof item === 'string') return item;
  const thumb = item.thumbUrl || item.response?.thumbUrl || '';
  const full = item.url || item.response?.url || '';
  if (preferThumb) return thumb || full;
  return full || thumb;
}

/**
 * 转为可在浏览器直接展示的鉴权地址。
 * isRedirect=false 走 /api/file/Image 直出，避免 302 到 Download 的额外往返。
 */
export function resolveMediaUrl(item: any, preferThumb = true): string {
  const path = pickMediaPath(item, preferThumb);
  return path ? getAuthMediaUrl(path, false) : '';
}

/** 原图地址（点击预览用） */
export function resolveOriginalUrl(item: any): string {
  return resolveMediaUrl(item, false);
}

export function firstImageUrl(raw: any, preferThumb = true): string {
  const list = parseImages(raw);
  if (!list.length) return '';
  return resolveMediaUrl(list[0], preferThumb);
}

/** 默认色板：未配置 bg/text 时按序号轮换 */
export const DEFAULT_OPTION_PALETTE = [
  { bg: 'rgba(115,103,240,0.14)', text: '#7367f0' },
  { bg: 'rgba(40,199,111,0.14)', text: '#28c76f' },
  { bg: 'rgba(0,207,232,0.14)', text: '#00cfe8' },
  { bg: 'rgba(255,159,67,0.14)', text: '#ff9f43' },
  { bg: 'rgba(234,84,85,0.14)', text: '#ea5455' },
  { bg: 'rgba(165,163,174,0.16)', text: '#a5a3ae' },
];

export type DictOption = {
  label: string;
  value: string;
  bgColor?: string;
  textColor?: string;
  color?: string;
  soft?: string;
  tone?: string;
  children?: DictOption[];
};

function hexToSoft(hex: string, alpha = 0.14): string {
  const h = String(hex || '').replace('#', '').trim();
  if (!/^[0-9a-fA-F]{3}$|^[0-9a-fA-F]{6}$/.test(h)) return `rgba(115, 103, 240, ${alpha})`;
  const full = h.length === 3 ? h.split('').map((c) => c + c).join('') : h;
  const n = Number.parseInt(full, 16);
  const r = (n >> 16) & 255;
  const g = (n >> 8) & 255;
  const b = n & 255;
  return `rgba(${r}, ${g}, ${b}, ${alpha})`;
}

/** 有配置用配置；缺省用默认色板 */
export function resolveOptionStyle(
  opt?: { bgColor?: string; textColor?: string; color?: string; soft?: string; tone?: string } | null,
  index = 0,
): { color: string; background: string } {
  const palette = DEFAULT_OPTION_PALETTE[Math.abs(index) % DEFAULT_OPTION_PALETTE.length];
  const text = opt?.textColor || opt?.tone || opt?.color || palette.text;
  let bg = opt?.bgColor || opt?.soft || '';
  if (!bg) {
    bg = text && String(text).startsWith('#') ? hexToSoft(String(text), 0.14) : palette.bg;
  }
  return { color: text, background: bg };
}

export function mapApiOption(item: any, index = 0): DictOption {
  const style = resolveOptionStyle(item, index);
  const children = Array.isArray(item?.children)
    ? item.children.map((c: any, i: number) => mapApiOption(c, i))
    : undefined;
  return {
    label: item?.label || item?.fullName || '',
    value: item?.value || item?.enCode || '',
    bgColor: item?.bgColor || undefined,
    textColor: item?.textColor || item?.color || undefined,
    color: item?.textColor || item?.color || style.color,
    tone: item?.textColor || item?.color || style.color,
    soft: item?.bgColor || style.background,
    children,
  };
}

/** 静态兜底 → 带 soft/tone 的选项（含树形 children） */
export function withStyleFallback(list: any[]): DictOption[] {
  return (list || []).map((o, i) => {
    const style = resolveOptionStyle(o, i);
    return {
      ...o,
      get label() { return o.label; },
      color: o.color || style.color,
      tone: o.tone || o.color || style.color,
      soft: o.soft || style.background,
      textColor: o.tone || o.color,
      bgColor: o.soft,
      children: o.children?.length ? withStyleFallback(o.children) : undefined,
    };
  });
}

export const KCG_DICT_CODES = {
  productType: 'kcg_product_type',
  materialType: 'kcg_material_type',
  /** 与供应商中心共用品牌库 */
  brand: 'kcgSupplierBrand',
  category: 'kcg_category',
  saleStatus: 'kcg_sale_status',
  productStatus: 'kcg_product_status',
  purchaseStatus: 'kcg_purchase_status',
  currency: 'kcg_currency',
  unit: 'kcg_unit',
  purchaseUnit: 'kcg_purchase_unit',
  taxInclusive: 'kcg_tax_inclusive',
  shelfLifeUnit: 'kcg_shelf_life_unit',
  barcodeType: 'kcg_barcode_type',
  /** 商品条码/UPC 值列表（基础数据维护，商品主档下拉） */
  productBarcode: 'kcg_product_barcode',
  packageLevel: 'kcg_package_level',
  warehouse: 'kcg_warehouse',
  virtualCategory: 'kcg_virtual_category',
  productTag: 'kcg_product_tag',
  settleType: 'kcg_settle_type',
  invoiceType: 'kcg_invoice_type',
  partnerLevel: 'kcg_partner_level',
  supplierType: 'kcg_supplier_type',
} as const;

const dictCache = new Map<string, DictOption[]>();

/** 从基础数据加载下拉；失败回退静态 */
export async function loadDictOptions(
  typeCode: string,
  fallback: { label: string; value: string; color?: string; tone?: string; soft?: string }[] = [],
): Promise<DictOption[]> {
  if (dictCache.has(typeCode)) return dictCache.get(typeCode)!;
  try {
    const { getDictSelectorByCode } = await import('#/api/kcg/baseData');
    const res = await getDictSelectorByCode(typeCode);
    const list = res?.data || res || [];
    if (Array.isArray(list) && list.length) {
      const mapped = list.map((item: any, i: number) => mapApiOption(item, i));
      dictCache.set(typeCode, mapped);
      return mapped;
    }
  } catch (e) {
    console.warn('[KcgDict] load failed', typeCode, e);
  }
  const fb = withStyleFallback(fallback);
  dictCache.set(typeCode, fb);
  return fb;
}

export function clearDictCache(typeCode?: string) {
  if (typeCode) dictCache.delete(typeCode);
  else dictCache.clear();
}

/** 扁平化树选项（级联用） */
export function flattenDictOptions(list: DictOption[], parentPath: string[] = []): { option: DictOption; path: string[] }[] {
  const out: { option: DictOption; path: string[] }[] = [];
  (list || []).forEach((o) => {
    const path = [...parentPath, o.value];
    out.push({ option: o, path });
    if (o.children?.length) out.push(...flattenDictOptions(o.children, path));
  });
  return out;
}

export function findDictLabel(list: DictOption[], value?: string): string {
  if (!value) return '-';
  const flat = flattenDictOptions(list);
  return flat.find((x) => x.option.value === value)?.option.label || value;
}

/** 由 category1/category2 还原 Cascader 路径 */
export function toCategoryPath(category1?: string, category2?: string): string[] | undefined {
  if (!category1) return undefined;
  if (category2) return [category1, category2];
  return [category1];
}

/** Cascader 路径写回 category1/category2 */
export function fromCategoryPath(path?: (string | number)[] | null): { category1?: string; category2?: string } {
  const arr = (path || []).map(String).filter(Boolean);
  return {
    category1: arr[0] || undefined,
    category2: arr[1] || undefined,
  };
}

export function categoryIconColor(list: DictOption[], value?: string) {
  const flat = flattenDictOptions(list);
  const idx = flat.findIndex((x) => x.option.value === value);
  const hit = idx >= 0 ? flat[idx].option : undefined;
  return resolveOptionStyle(hit, Math.max(idx, 0)).color;
}

export function optionStyleOf(options?: DictOption[] | null, value?: string | number | null) {
  const list = options || [];
  const idx = list.findIndex((o) => o && String(o.value) === String(value));
  if (idx < 0) return resolveOptionStyle({}, 0);
  return resolveOptionStyle(list[idx], idx);
}

export function parseJsonList(val: any): any[] {
  if (Array.isArray(val)) return val;
  if (!val) return [];
  if (typeof val === 'string') {
    try {
      const parsed = JSON.parse(val);
      return Array.isArray(parsed) ? parsed : [];
    } catch {
      return [];
    }
  }
  return [];
}

export const INGREDIENT_STATUS_OPTIONS = withStyleFallback([
  { label: '审核通过', value: 'passed', color: '#28c76f' },
  { label: '待补齐', value: 'auditing', color: '#ff9f43' },
  { label: '美国标签核验', value: 'us_label', color: '#7367f0' },
]);

/** 商品合作审核状态（双审核入预合作池） */
export const PRODUCT_AUDIT_STATUS_OPTIONS = withStyleFallback([
  { label: '待提交', value: 'draft', color: '#a5a3ae', tone: '#a5a3ae', soft: 'rgba(165, 163, 174, 0.14)' },
  { label: '审核中', value: 'auditing', color: '#7367f0', tone: '#7367f0', soft: 'rgba(115, 103, 240, 0.14)' },
  { label: '已通过', value: 'passed', color: '#28c76f', tone: '#28c76f', soft: 'rgba(40, 199, 111, 0.14)' },
  { label: '已驳回', value: 'rejected', color: '#ea5455', tone: '#ea5455', soft: 'rgba(234, 84, 85, 0.14)' },
]);

export const CLUE_SYNC_OPTIONS = withStyleFallback([
  { label: '已同步', value: '1', color: '#28c76f' },
  { label: '未同步', value: '0', color: '#7367f0' },
]);

/** 供应商资料状态（列表筛选 / 详情展示） */
export const SUPPLIER_DOC_STATUS_OPTIONS = withStyleFallback([
  { label: '资料齐全', value: 'ready', color: '#28c76f' },
  { label: '待补齐', value: 'pending', color: '#ff9f43' },
  { label: '审核中', value: 'auditing', color: '#7367f0' },
  { label: '版本不一致', value: 'mismatch', color: '#ea5455' },
]);

/** 库存位置筛选 */
export const STOCK_LOCATION_OPTIONS = withStyleFallback([
  { label: '国内仓有货', value: 'domestic', color: '#7367f0' },
  { label: '头程在途', value: 'transit', color: '#ff9f43' },
  { label: '美国仓有货', value: 'us', color: '#28c76f' },
  { label: '全链路无库存', value: 'empty', color: '#a5a3ae' },
]);

export const VERIFY_STATUS_LABELS: Record<string, string> = {
  pending: '待审核',
  auditing: '审核中',
  passed: '版本一致',
  consistent: '版本一致',
  us_label: '标签已核验',
  mismatch: '版本不一致',
  rejected: '已驳回',
};

export function formatTime(val: any, withTime = true): string {
  if (val == null || val === '') return '-';
  let d = dayjs(val);
  if (typeof val === 'number' || (/^\d+$/.test(String(val).trim()) && String(val).trim().length >= 10)) {
    const n = Number(val);
    d = dayjs(n < 1e12 ? n * 1000 : n);
  }
  if (!d.isValid()) return String(val);
  return d.format(withTime ? 'YYYY-MM-DD HH:mm' : 'YYYY-MM-DD');
}

