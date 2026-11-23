/** 客户与门店 · 字典 / 选项 */

export type DictOption = {
  label: string;
  value: string;
  color?: string;
  tone?: string;
  soft?: string;
  bgColor?: string;
  textColor?: string;
  children?: DictOption[];
};

/** 新建/编辑客户表单分区（不含门店：门店在门店管理中按客户新建） */
export const FORM_TABS = [
  { key: 'profile', label: '客户资料' },
  { key: 'apply', label: '申请信息' },
  { key: 'business', label: '企业与地址' },
  { key: 'ap', label: '财务联系人' },
  { key: 'owner', label: '负责人参考' },
  { key: 'bank', label: '银行与信用' },
  { key: 'tax', label: '税务与附件' },
];

/** 详情页分区（与 Detail.vue 面板 key 对齐） */
export const DETAIL_TABS = [
  { key: 'business', label: '企业与地址' },
  { key: 'store', label: '关联门店' },
  { key: 'apply', label: '申请信息' },
  { key: 'ap', label: '财务联系人' },
  { key: 'owner', label: '负责人参考' },
  { key: 'bank', label: '银行与信用' },
  { key: 'tax', label: '税务与附件' },
];

export const FORM_TAB_HINTS: Record<string, string> = {
  profile: '手填公司主体资料（执照/证件信息），无需关联门店或客户公司',
  apply: '申请编号、来源、区域及负责销售',
  business: '法律主体、经营信息与注册/收货地址',
  ap: 'Accounts Payable 联系人及单据接收方式',
  owner: '可添加多位负责人与贸易参考',
  bank: '开户与授信在客户公司办理；授信额度按 $5,000 × 门店数',
  store: '门店只建档与收货，不开户不授信；开户/授信请在「银行与信用」填写',
  tax: '免税证明、授权签署、个人担保与附件',
};

/** 公司授信：每家关联门店对应 $5,000 额度 */
export const CREDIT_PER_STORE_USD = 5000;

export const KCG_DICT_CODES = {
  customerSource: 'kcg_customer_source',
  bizRegion: 'kcg_biz_region',
  businessType: 'kcg_business_type',
  ownershipType: 'kcg_ownership_type',
  usState: 'kcg_us_state',
  yearsInBusiness: 'kcg_years_in_business',
  employeeCount: 'kcg_employee_count',
  invoiceRecvMethod: 'kcg_invoice_recv_method',
  statementRecvMethod: 'kcg_statement_recv_method',
  ownerType: 'kcg_owner_type',
  coopYears: 'kcg_coop_years',
  bankAccountType: 'kcg_bank_account_type',
  settleMethod: 'kcg_settle_method',
  paymentTerm: 'kcg_payment_term',
  taxExempt: 'kcg_tax_exempt',
  customerStatus: 'kcg_customer_status',
} as const;

export const CUSTOMER_SOURCE_OPTIONS: DictOption[] = [
  { label: '自主开发', value: 'self', color: '#7367f0' },
  { label: '同行推荐', value: 'referral', color: '#00cfe8' },
  { label: '展会获取', value: 'expo', color: '#28c76f' },
  { label: '线上获客', value: 'online', color: '#ff9f43' },
  { label: '老客户转介', value: 'existing', color: '#ea5455' },
];

export const BIZ_REGION_OPTIONS: DictOption[] = [
  { label: '美东', value: 'east', color: '#7367f0' },
  { label: '美西', value: 'west', color: '#00cfe8' },
  { label: '美中', value: 'midwest', color: '#28c76f' },
  { label: '美南', value: 'south', color: '#ff9f43' },
  { label: '加拿大', value: 'canada', color: '#ea5455' },
];

export const BUSINESS_TYPE_OPTIONS: DictOption[] = [
  { label: 'Corporation', value: 'corporation', color: '#7367f0' },
  { label: 'LLC', value: 'llc', color: '#00cfe8' },
  { label: 'Partnership', value: 'partnership', color: '#28c76f' },
  { label: 'Sole Proprietor', value: 'sole', color: '#ff9f43' },
  { label: 'Non-Profit', value: 'nonprofit', color: '#a5a3ae' },
];

export const OWNERSHIP_TYPE_OPTIONS: DictOption[] = [
  { label: 'Private', value: 'private', color: '#7367f0' },
  { label: 'Public', value: 'public', color: '#00cfe8' },
  { label: 'Franchise', value: 'franchise', color: '#28c76f' },
  { label: 'Family Owned', value: 'family', color: '#ff9f43' },
];

export const US_STATE_OPTIONS: DictOption[] = [
  { label: 'CA', value: 'CA', color: '#7367f0' },
  { label: 'NY', value: 'NY', color: '#00cfe8' },
  { label: 'TX', value: 'TX', color: '#28c76f' },
  { label: 'FL', value: 'FL', color: '#ff9f43' },
  { label: 'WA', value: 'WA', color: '#ea5455' },
  { label: 'IL', value: 'IL', color: '#a5a3ae' },
  { label: 'NJ', value: 'NJ', color: '#7367f0' },
  { label: 'Other', value: 'OTHER', color: '#4b465c' },
];

export const YEARS_OPTIONS: DictOption[] = [
  { label: '< 1年', value: 'lt1', color: '#ff9f43' },
  { label: '1-3年', value: 'y1_3', color: '#00cfe8' },
  { label: '3-5年', value: 'y3_5', color: '#28c76f' },
  { label: '5-10年', value: 'y5_10', color: '#7367f0' },
  { label: '10年以上', value: 'gt10', color: '#ea5455' },
];

export const EMPLOYEE_OPTIONS: DictOption[] = [
  { label: '1-10', value: 'e1_10', color: '#7367f0' },
  { label: '11-50', value: 'e11_50', color: '#00cfe8' },
  { label: '51-200', value: 'e51_200', color: '#28c76f' },
  { label: '201-500', value: 'e201_500', color: '#ff9f43' },
  { label: '500+', value: 'e500p', color: '#ea5455' },
];

export const RECV_METHOD_OPTIONS: DictOption[] = [
  { label: 'Email', value: 'email', color: '#7367f0' },
  { label: 'Portal', value: 'portal', color: '#00cfe8' },
  { label: 'Mail', value: 'mail', color: '#28c76f' },
  { label: 'EDI', value: 'edi', color: '#ff9f43' },
];

export const OWNER_TYPE_OPTIONS: DictOption[] = [
  { label: 'Owner', value: 'owner', color: '#7367f0' },
  { label: 'Partner', value: 'partner', color: '#00cfe8' },
  { label: 'Officer', value: 'officer', color: '#28c76f' },
  { label: 'Manager', value: 'manager', color: '#ff9f43' },
];

export const COOP_YEARS_OPTIONS: DictOption[] = [
  { label: '< 1年', value: 'lt1', color: '#ff9f43' },
  { label: '1-3年', value: 'y1_3', color: '#00cfe8' },
  { label: '3-5年', value: 'y3_5', color: '#28c76f' },
  { label: '5年以上', value: 'gt5', color: '#7367f0' },
];

export const ACCOUNT_TYPE_OPTIONS: DictOption[] = [
  { label: 'Checking', value: 'checking', color: '#7367f0' },
  { label: 'Savings', value: 'savings', color: '#00cfe8' },
  { label: 'Business', value: 'business', color: '#28c76f' },
];

export const SETTLE_METHOD_OPTIONS: DictOption[] = [
  { label: 'Cash & Carry', value: 'cash_carry', color: '#28c76f' },
  { label: '申请信用账期', value: 'credit', color: '#7367f0' },
];

export const PAYMENT_TERM_OPTIONS: DictOption[] = [
  { label: 'COD', value: 'cod', color: '#ea5455' },
  { label: 'Net 7', value: 'net7', color: '#ff9f43' },
  { label: 'Net 15', value: 'net15', color: '#00cfe8' },
  { label: 'Net 30', value: 'net30', color: '#7367f0' },
  { label: 'Net 45', value: 'net45', color: '#28c76f' },
];

export const TAX_EXEMPT_OPTIONS: DictOption[] = [
  { label: '是', value: 'yes', color: '#28c76f' },
  { label: '否', value: 'no', color: '#a5a3ae' },
];

export const CUSTOMER_STATUS_OPTIONS: DictOption[] = [
  { label: '待审核', value: 'pending', color: '#ff9f43', tone: '#ff9f43', soft: 'rgba(255,159,67,0.14)' },
  { label: '已准入', value: 'approved', color: '#28c76f', tone: '#28c76f', soft: 'rgba(40,199,111,0.14)' },
  { label: '暂停', value: 'paused', color: '#a5a3ae', tone: '#a5a3ae', soft: 'rgba(165,163,174,0.16)' },
  { label: '拒绝', value: 'rejected', color: '#ea5455', tone: '#ea5455', soft: 'rgba(234,84,85,0.14)' },
];

const STYLE_PALETTE = [
  { color: '#7367f0', soft: 'rgba(115,103,240,0.14)' },
  { color: '#00cfe8', soft: 'rgba(0,207,232,0.14)' },
  { color: '#28c76f', soft: 'rgba(40,199,111,0.14)' },
  { color: '#ff9f43', soft: 'rgba(255,159,67,0.14)' },
  { color: '#ea5455', soft: 'rgba(234,84,85,0.14)' },
  { color: '#a5a3ae', soft: 'rgba(165,163,174,0.16)' },
];

export function resolveOptionStyle(opt: DictOption, index = 0) {
  const p = STYLE_PALETTE[index % STYLE_PALETTE.length];
  return {
    color: opt.color || opt.tone || p.color,
    tone: opt.tone || opt.color || p.color,
    soft: opt.soft || p.soft,
  };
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

export function optionStyleOf(options: DictOption[], value?: string | number | null) {
  const idx = Math.max(0, options.findIndex((o) => String(o.value) === String(value)));
  const hit = options[idx];
  if (!hit) return resolveOptionStyle({}, 0);
  return resolveOptionStyle(hit, idx);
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

function mapApiOption(item: any, index = 0): DictOption {
  const s = resolveOptionStyle(
    { color: item?.textColor || item?.color, soft: item?.bgColor },
    index,
  );
  return {
    label: item?.label || item?.fullName || '',
    value: item?.value || item?.enCode || '',
    color: s.color,
    tone: s.tone,
    soft: s.soft,
    textColor: s.color,
    bgColor: s.soft,
  };
}

const dictCache = new Map<string, DictOption[]>();

export async function loadDictOptions(typeCode: string, fallback: DictOption[] = []): Promise<DictOption[]> {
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
    console.warn('[KcgCustomerDict] load failed', typeCode, e);
  }
  const fb = withStyleFallback(fallback);
  dictCache.set(typeCode, fb);
  return fb;
}

export function clearDictCache(typeCode?: string) {
  if (typeCode) dictCache.delete(typeCode);
  else dictCache.clear();
}
