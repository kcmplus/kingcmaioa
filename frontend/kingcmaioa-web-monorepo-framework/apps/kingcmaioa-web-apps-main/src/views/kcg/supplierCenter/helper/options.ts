import dayjs from 'dayjs';

/** 供应商管理字典 / 选项 —— 取值与 《KCG-供应商管理交互演示 V1.0》 保持一致 */

export type DictOption = {
  label: string;
  value: string;
  color?: string;
  tone?: string;
  soft?: string;
};

/** 表单分区（与演示页一致：5 个分区） */
export const FORM_TABS = [
  { key: 'basic', label: '基础信息' },
  { key: 'business', label: '业务信息' },
  { key: 'contact', label: '联系与资质' },
  { key: 'finance', label: '银行与财务' },
  { key: 'other', label: '其他' },
];

export const FORM_TAB_HINTS: Record<string, string> = {
  basic: '提交合作审核所需的核心资料集中在本页',
  business: '采购、交付与合作约定，可在建联过程中补充',
  contact: '补充联系人、地址及其他证照，可后续维护',
  finance: '可暂不录入，正式付款前补充并复核',
  other: '内部管理与补充附件',
};

/** 供应商区域：国内 / 海外 —— 全局唯一口径，列表、表单、详情、银行、财务共用 */
export const SUPPLIER_REGION_OPTIONS: DictOption[] = [
  { label: '国内', value: '国内', tone: '#1f65bc', soft: '#eaf3ff' },
  { label: '海外', value: '海外', tone: '#6941c6', soft: '#f1ebff' },
];

export const COUNTRY_OPTIONS: DictOption[] = [
  { label: '中国', value: '中国' },
  { label: '美国', value: '美国' },
  { label: '日本', value: '日本' },
  { label: '德国', value: '德国' },
  { label: '韩国', value: '韩国' },
];

export const COUNTRY_CITY_OPTIONS: DictOption[] = [
  { label: '中国/深圳', value: '中国/深圳' },
  { label: '中国/武汉', value: '中国/武汉' },
  { label: '中国/上海', value: '中国/上海' },
  { label: '中国/义乌', value: '中国/义乌' },
  { label: '中国/东莞', value: '中国/东莞' },
  { label: '中国/杭州', value: '中国/杭州' },
  { label: '中国/宁波', value: '中国/宁波' },
  { label: '美国/纽约', value: '美国/纽约' },
  { label: '美国/洛杉矶', value: '美国/洛杉矶' },
  { label: '日本/东京', value: '日本/东京' },
  { label: '德国/柏林', value: '德国/柏林' },
  { label: '韩国/首尔', value: '韩国/首尔' },
];

export const SUPPLIER_TYPE_OPTIONS: DictOption[] = [
  { label: '制造商', value: '制造商', color: '#1677ff' },
  { label: '品牌商', value: '品牌商', color: '#6941c6' },
  { label: '经销商', value: '经销商', color: '#00a6a6' },
  { label: '贸易商', value: '贸易商', color: '#ae5b00' },
];

export const SUPPLIER_SOURCE_OPTIONS: DictOption[] = [
  { label: '自主开发', value: '自主开发' },
  { label: '展会', value: '展会' },
  { label: '转介绍', value: '转介绍' },
  { label: '美国团队建联', value: '美国团队建联' },
  { label: '美国市场调研', value: '美国市场调研' },
  { label: '平台招商', value: '平台招商' },
  { label: '邮件开发', value: '邮件开发' },
  { label: '供应链推荐', value: '供应链推荐' },
];

export const MAIN_CATEGORY_OPTIONS: DictOption[] = [
  { label: '休闲食品', value: '休闲食品' },
  { label: '饮料', value: '饮料' },
  { label: '方便食品', value: '方便食品' },
  { label: '家居日用', value: '家居日用' },
  { label: '厨房用品', value: '厨房用品' },
  { label: '消费电子', value: '消费电子' },
  { label: '3C配件', value: '3C配件' },
  { label: '电子配件', value: '电子配件' },
  { label: '节日用品', value: '节日用品' },
];

/** 品牌：基础数据（kcgSupplierBrand）维护，弹框多选（搜索/分页/新增） */
export const BRAND_OPTIONS: DictOption[] = [
  { label: '自有品牌', value: '自有品牌' },
  { label: '代理品牌', value: '代理品牌' },
  { label: '白牌', value: '白牌' },
];

export const OWNER_OPTIONS: DictOption[] = [
  { label: '张三', value: '张三' },
  { label: '李四', value: '李四' },
  { label: '王芳', value: '王芳' },
];

/** 合作状态 */
export const SUPPLIER_STATUS_OPTIONS: DictOption[] = [
  { label: '建联中', value: '建联中', tone: '#475a72', soft: '#edf2f7' },
  { label: '合作审核中', value: '合作审核中', tone: '#ad5900', soft: '#fff0dc' },
  { label: '合作中', value: '合作中', tone: '#137c45', soft: '#e8f8ee' },
  { label: '暂停合作', value: '暂停合作', tone: '#bc3641', soft: '#fdebed' },
  { label: '已终止', value: '已终止', tone: '#586273', soft: '#eef0f3' },
];

/** 资质状态 */
export const QUAL_OPTIONS: DictOption[] = [
  { label: '资料齐全', value: '资料齐全', tone: '#157f48', soft: '#e9f8ee' },
  { label: '待补充', value: '待补充', tone: '#826100', soft: '#fff7d7' },
  { label: '即将到期', value: '即将到期', tone: '#ae5b00', soft: '#fff0dd' },
];

export const CURRENCY_OPTIONS: DictOption[] = [
  { label: 'CNY 人民币', value: 'CNY', color: '#1677ff' },
  { label: 'USD 美元', value: 'USD', color: '#157f48' },
  { label: 'EUR 欧元', value: 'EUR', color: '#6941c6' },
  { label: 'JPY 日元', value: 'JPY', color: '#bc3641' },
  { label: 'HKD 港币', value: 'HKD', color: '#ae5b00' },
];

export const SUPPLY_CURRENCY_OPTIONS: DictOption[] = [
  { label: 'CNY 人民币', value: 'CNY 人民币' },
  { label: 'USD 美元', value: 'USD 美元' },
  { label: 'EUR 欧元', value: 'EUR 欧元' },
  { label: 'JPY 日元', value: 'JPY 日元' },
];

export const DELIVERY_METHOD_OPTIONS: DictOption[] = [
  { label: '送货到仓', value: '送货到仓' },
  { label: '上门提货', value: '上门提货' },
  { label: '港口交付', value: '港口交付' },
  { label: '国际运输', value: '国际运输' },
];

export const WAREHOUSE_OPTIONS: DictOption[] = [
  { label: '深圳集货仓', value: '深圳集货仓' },
  { label: '宁波集货仓', value: '宁波集货仓' },
  { label: '洛杉矶仓', value: '洛杉矶仓' },
  { label: '纽约仓', value: '纽约仓' },
];

export const TRADE_TERMS_OPTIONS: DictOption[] = [
  { label: 'EXW', value: 'EXW' },
  { label: 'FOB', value: 'FOB' },
  { label: 'CIF', value: 'CIF' },
  { label: 'DDP', value: 'DDP' },
];

/** 付款方式 */
export const PAY_METHOD_OPTIONS: DictOption[] = [
  { label: '电汇', value: '电汇' },
  { label: '银行转账', value: '银行转账' },
  { label: '支票', value: '支票' },
];

/** 结算方式 */
export const SETTLE_MODE_OPTIONS: DictOption[] = [
  { label: '现结', value: '现结' },
  { label: '月结', value: '月结' },
  { label: '预付+尾款', value: '预付+尾款' },
];

export const TAX_RATE_OPTIONS: DictOption[] = [
  { label: '0%', value: '0%' },
  { label: '6%', value: '6%' },
  { label: '9%', value: '9%' },
  { label: '13%', value: '13%' },
];

export const INVOICE_TYPE_OPTIONS: DictOption[] = [
  { label: '增值税专用发票', value: '增值税专用发票' },
  { label: '增值税普通发票', value: '增值税普通发票' },
];

/** 海外税务表类型 */
export const TAX_FORM_OPTIONS: DictOption[] = [
  { label: 'W-8BEN', value: 'W-8BEN' },
  { label: 'W-8BEN-E', value: 'W-8BEN-E' },
  { label: 'W-9', value: 'W-9' },
  { label: '其他', value: '其他' },
];

export const COOP_TAG_OPTIONS: DictOption[] = [
  { label: '核心供应商', value: '核心供应商' },
  { label: '重点培育', value: '重点培育' },
  { label: '一般供应商', value: '一般供应商' },
  { label: '观察供应商', value: '观察供应商' },
];

export const ENTERPRISE_TYPE_OPTIONS: DictOption[] = [
  { label: '有限责任公司', value: '有限责任公司' },
  { label: '股份有限公司', value: '股份有限公司' },
  { label: '个体工商户', value: '个体工商户' },
  { label: '合伙企业', value: '合伙企业' },
];

export const CERT_TYPE_OPTIONS: DictOption[] = [
  { label: '营业执照', value: '营业执照' },
  { label: '食品生产许可证', value: '食品生产许可证' },
  { label: '品牌授权书', value: '品牌授权书' },
  { label: 'ISO认证', value: 'ISO认证' },
  { label: '其他', value: '其他' },
];

export const CONTACT_TYPE_OPTIONS: DictOption[] = [
  { label: '业务联系人', value: '业务联系人' },
  { label: '物流联系人', value: '物流联系人' },
  { label: '财务联系人', value: '财务联系人' },
];

export const ADDRESS_TYPE_OPTIONS: DictOption[] = [
  { label: '办公地址', value: '办公地址' },
  { label: '发货地址', value: '发货地址' },
  { label: '注册地址', value: '注册地址' },
];

/** 银行账户类型 / 财务类型：与供应商区域同一口径 */
export const BANK_MODE_OPTIONS: DictOption[] = [
  { label: '国内账户', value: '国内' },
  { label: '海外账户', value: '海外' },
];

export const FINANCE_MODE_OPTIONS: DictOption[] = [
  { label: '国内财务', value: '国内' },
  { label: '海外财务', value: '海外' },
];

export const KCG_DICT_CODES = {
  supplierType: 'kcgSupplierType',
  mainCategory: 'kcgMainCategory',
  supplierStatus: 'kcgSupplierStatus',
  qualification: 'kcgQualification',
  country: 'kcgCountry',
  partnerLevel: 'kcgPartnerLevel',
  settleType: 'kcgSettleType',
  currency: 'kcgCurrency',
  invoiceType: 'kcgInvoiceType',
  taxRate: 'kcgTaxRate',
  certType: 'kcgCertType',
  supplyMethod: 'kcgSupplyMethod',
  settleMode: 'kcgSettleMode',
  enterpriseType: 'kcgEnterpriseType',
  supplierSource: 'kcgSupplierSource',
  warehouse: 'kcgWarehouse',
  coopTag: 'kcgCoopTag',
  brand: 'kcgSupplierBrand',
};

/** 省市区存储：{ ids, text }，兼容历史纯文本 / 纯 ID 数组 */
export function encodeAreaValue(ids?: string[] | null, text?: string | null): string | undefined {
  const idList = Array.isArray(ids) ? ids.filter(Boolean).map(String) : [];
  const label = (text || '').trim();
  if (!idList.length && !label) return undefined;
  return JSON.stringify({ ids: idList, text: label });
}

export function decodeAreaValue(val: any): { ids: string[]; text: string } {
  if (val == null || val === '') return { ids: [], text: '' };
  if (Array.isArray(val)) return { ids: val.map(String), text: '' };
  if (typeof val === 'string') {
    const s = val.trim();
    if (!s) return { ids: [], text: '' };
    try {
      const o = JSON.parse(s);
      if (Array.isArray(o)) return { ids: o.map(String), text: '' };
      if (o && typeof o === 'object') {
        const ids = Array.isArray(o.ids) ? o.ids.map(String) : [];
        const text = String(o.text || o.fullName || '').trim();
        return { ids, text };
      }
    } catch {
      /* 历史纯文本：中国/深圳、广东省/深圳市/南山区 */
    }
    return { ids: [], text: s };
  }
  return { ids: [], text: String(val) };
}

export function areaDisplayText(val: any, fallback?: any): string {
  const primary = decodeAreaValue(val).text;
  if (primary) return primary;
  const fb = decodeAreaValue(fallback).text;
  if (fb) return fb;
  if (typeof fallback === 'string' && fallback.trim()) return fallback.trim();
  return '';
}

const STYLE_PALETTE = [
  { color: '#1677ff', soft: '#eaf3ff' },
  { color: '#6941c6', soft: '#f1ebff' },
  { color: '#157f48', soft: '#e9f8ee' },
  { color: '#ae5b00', soft: '#fff0dd' },
  { color: '#bc3641', soft: '#fdebed' },
  { color: '#586273', soft: '#eef0f3' },
];

export function resolveOptionStyle(opt?: Partial<DictOption> | null, index = 0) {
  const p = STYLE_PALETTE[Math.abs(Number(index) || 0) % STYLE_PALETTE.length] || STYLE_PALETTE[0];
  const color = opt?.color || opt?.tone || p.color;
  return { color, tone: opt?.tone || opt?.color || p.color, soft: opt?.soft || p.soft };
}

export function withStyleFallback(list: DictOption[]): DictOption[] {
  return (list || []).map((o, i) => {
    const s = resolveOptionStyle(o, i);
    return { ...o, get label() { return o.label; }, color: s.color, tone: s.tone, soft: s.soft };
  });
}

export function labelOf(options: DictOption[], value?: string | number | null) {
  if (value == null || value === '') return '-';
  const hit = options.find((o) => String(o.value) === String(value));
  return hit?.label || String(value);
}

export function optionStyleOf(options?: DictOption[] | null, value?: string | number | null) {
  const list = options || [];
  const idx = list.findIndex((o) => o && String(o.value) === String(value));
  if (idx < 0) return resolveOptionStyle({}, 0);
  return resolveOptionStyle(list[idx], idx);
}

/** 状态/资质等标签样式：优先用选项自带色，找不到时回退 */
export function tagStyleOf(options: DictOption[], value?: string | null) {
  const hit = (options || []).find((o) => String(o.value) === String(value));
  const s = optionStyleOf(options, value);
  return { color: hit?.tone || s.tone, background: hit?.soft || s.soft };
}

export function splitFlags(val?: string | null): string[] {
  if (!val) return [];
  return String(val).split(/[,，;；|]/).map((s) => s.trim()).filter(Boolean);
}

export function joinFlags(list: string[]): string {
  return (list || []).filter(Boolean).join(',');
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

/** 从 KCG 基础数据（基础数据页面维护）拉取字典；失败则回退本地 options */
const dictCache = new Map<string, DictOption[]>();

function mapApiOption(item: any, index: number): DictOption {
  const style = resolveOptionStyle(item, index);
  const children = Array.isArray(item?.children)
    ? item.children.map((c: any, i: number) => mapApiOption(c, i))
    : undefined;
  const opt: DictOption = {
    label: item?.label || item?.fullName || '',
    value: String(item?.value ?? item?.enCode ?? ''),
    color: item?.textColor || item?.color || style.color,
    tone: item?.textColor || item?.color || style.tone,
    soft: item?.bgColor || style.soft,
  };
  if (children?.length) (opt as any).children = children;
  return opt;
}

export async function loadDictOptions(code: string, fallback: DictOption[] = []): Promise<DictOption[]> {
  if (dictCache.has(code)) return dictCache.get(code)!;
  try {
    const { getDictSelectorByCode } = await import('#/api/kcg/baseData');
    const res = await getDictSelectorByCode(code);
    const list = res?.data || res || [];
    if (Array.isArray(list) && list.length) {
      const mapped = list
        .map((item: any, i: number) => mapApiOption(item, i))
        .filter((o: DictOption) => o.value);
      if (mapped.length) {
        dictCache.set(code, mapped);
        return mapped;
      }
    }
  } catch (e) {
    console.warn('[KcgSupplierDict] load failed', code, e);
  }
  // 兜底不进缓存：用户在基础数据里建好分类后，回来即能拉到真实数据
  return withStyleFallback(fallback);
}

export function clearDictCache(code?: string) {
  if (code) dictCache.delete(code);
  else dictCache.clear();
}

/** 时间戳（秒/毫秒）或日期字符串统一格式化，默认 YYYY-MM-DD HH:mm */
export function formatTime(val: any, withTime = true): string {
  if (val == null || val === '') return '-';
  let d: DayjsLike | null = null;
  if (typeof val === 'number' || (/^\d+$/.test(String(val).trim()) && String(val).trim().length >= 10)) {
    const n = Number(val);
    d = parseDayjs(n < 1e12 ? n * 1000 : n);
  } else {
    d = parseDayjs(val);
  }
  if (!d || !d.isValid()) return String(val);
  return d.format(withTime ? 'YYYY-MM-DD HH:mm' : 'YYYY-MM-DD');
}

type DayjsLike = { isValid: () => boolean; format: (t: string) => string };
function parseDayjs(v: any): DayjsLike | null {
  try {
    return dayjs(v);
  } catch {
    return null;
  }
}
