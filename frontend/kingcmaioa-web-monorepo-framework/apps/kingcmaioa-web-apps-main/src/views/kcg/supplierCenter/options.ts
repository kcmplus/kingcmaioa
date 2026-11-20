/** 供应商中心字典 / 选项 */

export type DictOption = {
  label: string;
  value: string;
  color?: string;
  tone?: string;
  soft?: string;
  children?: DictOption[];
};

export const FORM_TABS = [
  { key: 'basic', label: '基础信息' },
  { key: 'business', label: '业务信息' },
  { key: 'contact', label: '联系方式' },
  { key: 'perf', label: '绩效信息' },
  { key: 'qualify', label: '资质信息' },
  { key: 'bank', label: '银行信息' },
  { key: 'finance', label: '财务信息' },
  { key: 'other', label: '其他' },
];

/** 业务性质（截图多选） */
export const BIZ_NATURE_OPTIONS = [
  { label: '型号库存现货', value: 'stock_spot' },
  { label: '调货零售现货', value: 'retail_spot' },
  { label: '可接受期货现货', value: 'futures_spot' },
  { label: '工业入库原装标胶', value: 'industrial_glue' },
  { label: '原厂直供(原厂渠道)', value: 'factory_direct' },
];

export const QUOTE_INCLUDE_OPTIONS: DictOption[] = [
  { label: '含运费', value: 'freight', color: '#28c76f' },
  { label: '不含运费', value: 'no_freight', color: '#ff9f43' },
  { label: '含税运', value: 'tax_freight', color: '#7367f0' },
];

export const SETTLE_CYCLE_OPTIONS: DictOption[] = [
  { label: '月结', value: 'monthly', color: '#7367f0' },
  { label: '周结', value: 'weekly', color: '#00cfe8' },
  { label: '日结', value: 'daily', color: '#28c76f' },
  { label: '季度结', value: 'quarterly', color: '#ff9f43' },
];

export const PERF_CYCLE_OPTIONS: DictOption[] = [
  { label: '月度', value: 'month', color: '#7367f0' },
  { label: '季度', value: 'quarter', color: '#00cfe8' },
  { label: '半年度', value: 'half_year', color: '#28c76f' },
  { label: '年度', value: 'year', color: '#ff9f43' },
];

export const ENTERPRISE_NATURE_OPTIONS: DictOption[] = [
  { label: '生产型', value: 'produce', color: '#7367f0' },
  { label: '贸易型', value: 'trade', color: '#28c76f' },
  { label: '服务型', value: 'service', color: '#00cfe8' },
  { label: '综合型', value: 'mixed', color: '#ff9f43' },
];

export const SUPPLIER_TYPE_OPTIONS: DictOption[] = [
  { label: '生产商', value: 'manufacturer', color: '#7367f0' },
  { label: '品牌商', value: 'brand', color: '#00cfe8' },
  { label: '经销商', value: 'dealer', color: '#28c76f' },
  { label: '服务商', value: 'service', color: '#ff9f43' },
];

export const MAIN_CATEGORY_OPTIONS: DictOption[] = [
  { label: '方便食品', value: 'instant', color: '#28c76f' },
  { label: '休闲食品', value: 'snack', color: '#ff9f43' },
  { label: '乳制品', value: 'dairy', color: '#00cfe8' },
  { label: '饮料', value: 'beverage', color: '#ea5455' },
];

export const SUPPLIER_STATUS_OPTIONS: DictOption[] = [
  { label: '待准入', value: 'admit_pending', color: '#ff9f43', tone: '#ff9f43', soft: 'rgba(255,159,67,0.14)' },
  { label: '正常合作', value: 'active', color: '#28c76f', tone: '#28c76f', soft: 'rgba(40,199,111,0.14)' },
  { label: '资质待更新', value: 'cert_update', color: '#00cfe8', tone: '#00cfe8', soft: 'rgba(0,207,232,0.14)' },
  { label: '暂停', value: 'paused', color: '#a5a3ae', tone: '#a5a3ae', soft: 'rgba(165,163,174,0.16)' },
  { label: '退出', value: 'exit', color: '#ea5455', tone: '#ea5455', soft: 'rgba(234,84,85,0.14)' },
];

export const PARTNER_LEVEL_OPTIONS: DictOption[] = [
  { label: '待评估', value: 'pending', color: '#a5a3ae' },
  { label: '战略伙伴', value: 'strategic', color: '#7367f0' },
  { label: '核心伙伴', value: 'core', color: '#28c76f' },
  { label: '标准伙伴', value: 'standard', color: '#00cfe8' },
];

export const SETTLE_TYPE_OPTIONS: DictOption[] = [
  { label: '月结30天', value: 'm30', color: '#7367f0' },
  { label: '月结45天', value: 'm45', color: '#00cfe8' },
  { label: '货到付款', value: 'cod', color: '#28c76f' },
  { label: '预付款', value: 'prepay', color: '#ff9f43' },
];

export const CURRENCY_OPTIONS: DictOption[] = [
  { label: 'CNY 人民币', value: 'CNY', color: '#7367f0' },
  { label: 'USD 美元', value: 'USD', color: '#28c76f' },
  { label: 'HKD 港币', value: 'HKD', color: '#ff9f43' },
];

export const INVOICE_TYPE_OPTIONS: DictOption[] = [
  { label: '增值税专用发票', value: 'special', color: '#7367f0' },
  { label: '普通发票', value: 'normal', color: '#28c76f' },
];

export const TAX_RATE_OPTIONS: DictOption[] = [
  { label: '13%', value: '13', color: '#7367f0' },
  { label: '9%', value: '9', color: '#00cfe8' },
  { label: '6%', value: '6', color: '#28c76f' },
  { label: '3%', value: '3', color: '#ff9f43' },
  { label: '0%', value: '0', color: '#a5a3ae' },
];

export const SUPPLY_METHOD_OPTIONS: DictOption[] = [
  { label: '直发仓库', value: 'warehouse', color: '#7367f0' },
  { label: '送到门店', value: 'store', color: '#28c76f' },
  { label: '自提', value: 'pickup', color: '#ff9f43' },
  { label: '第三方物流', value: 'logistics', color: '#00cfe8' },
];

export const RETURN_BIZ_OPTIONS: DictOption[] = [
  { label: '支持退货', value: 'yes', color: '#28c76f' },
  { label: '不支持退货', value: 'no', color: '#ea5455' },
  { label: '条件退货', value: 'conditional', color: '#ff9f43' },
];

export const ENTERPRISE_TYPE_OPTIONS: DictOption[] = [
  { label: '有限责任公司', value: 'llc', color: '#7367f0' },
  { label: '股份有限公司', value: 'corp', color: '#00cfe8' },
  { label: '个体工商户', value: 'individual', color: '#ff9f43' },
  { label: '合伙企业', value: 'partnership', color: '#28c76f' },
];

export const EVAL_RESULT_OPTIONS: DictOption[] = [
  { label: '优秀', value: 'excellent', color: '#28c76f' },
  { label: '良好', value: 'good', color: '#00cfe8' },
  { label: '合格', value: 'pass', color: '#ff9f43' },
  { label: '不合格', value: 'fail', color: '#ea5455' },
];

export const CERT_TYPE_OPTIONS: DictOption[] = [
  { label: '营业执照', value: 'license', color: '#7367f0' },
  { label: '食品经营许可证', value: 'food', color: '#28c76f' },
  { label: 'ISO认证', value: 'iso', color: '#00cfe8' },
  { label: '其他', value: 'other', color: '#a5a3ae' },
];

export const CONTRACT_STATUS_OPTIONS: DictOption[] = [
  { label: '生效中', value: 'active', color: '#28c76f' },
  { label: '已到期', value: 'expired', color: '#a5a3ae' },
  { label: '已终止', value: 'terminated', color: '#ea5455' },
];

export const SETTLE_MODE_OPTIONS: DictOption[] = [
  { label: '对公转账', value: 'transfer', color: '#7367f0' },
  { label: '承兑汇票', value: 'acceptance', color: '#00cfe8' },
  { label: '现金', value: 'cash', color: '#ff9f43' },
];

export const REGION_OPTIONS: DictOption[] = [
  { label: '华东', value: 'east', color: '#7367f0' },
  { label: '华南', value: 'south', color: '#28c76f' },
  { label: '华北', value: 'north', color: '#00cfe8' },
  { label: '华中', value: 'central', color: '#ff9f43' },
  { label: '西南', value: 'southwest', color: '#ea5455' },
  { label: '西北', value: 'northwest', color: '#a5a3ae' },
  { label: '东北', value: 'northeast', color: '#826fd7' },
  { label: '全国', value: 'nationwide', color: '#4b465c' },
];

export const SCOPE_FLAG_OPTIONS = BIZ_NATURE_OPTIONS;

export const CREDIT_LIMIT_OPTIONS: DictOption[] = [
  { label: '无额度', value: '0', color: '#a5a3ae' },
  { label: '10万', value: '100000', color: '#ff9f43' },
  { label: '50万', value: '500000', color: '#00cfe8' },
  { label: '100万', value: '1000000', color: '#28c76f' },
  { label: '500万', value: '5000000', color: '#7367f0' },
];

/** 与低代码 / 基础数据字典编码对齐 */
export const KCG_DICT_CODES = {
  supplierType: 'kcgSupplierType',
  mainCategory: 'kcgSupplierCategory',
  settleType: 'kcgSettleType',
  currency: 'kcgCurrency',
  invoiceType: 'kcgInvoiceType',
  taxRate: 'kcgTaxRate',
  partnerLevel: 'kcgPartnerLevel',
  supplierStatus: 'kcgSupplierStatus',
  contractStatus: 'kcgContractStatus',
  certType: 'kcgCertType',
  /** 基础数据侧也可能用下划线编码 */
  supplierTypeAlt: 'kcg_supplier_type',
  settleTypeAlt: 'kcg_settle_type',
  currencyAlt: 'kcg_currency',
  invoiceTypeAlt: 'kcg_invoice_type',
  partnerLevelAlt: 'kcg_partner_level',
} as const;

const PALETTE = ['#7367f0', '#28c76f', '#00cfe8', '#ff9f43', '#ea5455', '#a5a3ae', '#826fd7'];

export function resolveOptionStyle(opt?: Partial<DictOption>, index = 0) {
  const color = opt?.color || opt?.tone || PALETTE[index % PALETTE.length];
  return { color, tone: opt?.tone || color, soft: opt?.soft || hexToSoft(color) };
}

function hexToSoft(hex: string, alpha = 0.14) {
  const h = String(hex || '').replace('#', '');
  if (!/^[0-9a-fA-F]{3}$|^[0-9a-fA-F]{6}$/.test(h)) return `rgba(115,103,240,${alpha})`;
  const full = h.length === 3 ? h.split('').map((c) => c + c).join('') : h;
  const n = Number.parseInt(full, 16);
  return `rgba(${(n >> 16) & 255},${(n >> 8) & 255},${n & 255},${alpha})`;
}

export function mapApiOption(item: any, index = 0): DictOption {
  const value = String(item?.enCode ?? item?.id ?? item?.value ?? '');
  const label = String(item?.fullName ?? item?.label ?? item?.name ?? value);
  const style = resolveOptionStyle(
    { color: item?.color || item?.f_color, tone: item?.tone },
    index,
  );
  return {
    label,
    value,
    ...style,
    children: Array.isArray(item?.children)
      ? item.children.map((c: any, i: number) => mapApiOption(c, i))
      : undefined,
  };
}

export function withStyleFallback(list: any[]): DictOption[] {
  return (list || []).map((o, i) => {
    const style = resolveOptionStyle(o, i);
    return {
      ...o,
      ...style,
      bgColor: o.soft || style.soft,
      children: o.children?.length ? withStyleFallback(o.children) : undefined,
    };
  });
}

const dictCache = new Map<string, DictOption[]>();

export async function loadDictOptions(
  typeCode: string,
  fallback: DictOption[] = [],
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
  } catch {
    /* fallback */
  }
  const fb = withStyleFallback(fallback);
  dictCache.set(typeCode, fb);
  return fb;
}

export function labelOf(options: DictOption[], value?: string | number | null) {
  if (value == null || value === '') return '-';
  return options.find((o) => o.value === String(value))?.label || String(value);
}

export function parseJsonList(raw: any): any[] {
  if (!raw) return [];
  if (Array.isArray(raw)) return raw;
  if (typeof raw === 'string') {
    try {
      const v = JSON.parse(raw);
      return Array.isArray(v) ? v : [];
    } catch {
      return [];
    }
  }
  return [];
}

export function splitFlags(raw?: string | null): string[] {
  if (!raw) return [];
  return String(raw)
    .split(/[,，]/)
    .map((s) => s.trim())
    .filter(Boolean);
}

export function joinFlags(list?: string[]): string {
  return (list || []).filter(Boolean).join(',');
}
