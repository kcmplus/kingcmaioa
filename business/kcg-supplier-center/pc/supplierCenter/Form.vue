<script lang="ts" setup>
import { computed, onMounted, reactive, ref } from 'vue';
import dayjs from 'dayjs';
import { useMessage } from '@kingcmaioa/hooks';
import { BasicPopup, usePopupInner } from '@kingcmaioa/ui/popup';
import { checkName, create, getInfo, update } from '#/api/kcg/supplierCenter';
import VxSelect from './VxSelect.vue';
import DictSelect from './DictSelect.vue';
import BrandSelect from './BrandSelect.vue';
import VxDatePicker from './VxDatePicker.vue';
import {
  ADDRESS_TYPE_OPTIONS,
  BANK_MODE_OPTIONS,
  CERT_TYPE_OPTIONS,
  CONTACT_TYPE_OPTIONS,
  COOP_TAG_OPTIONS,
  CURRENCY_OPTIONS,
  DELIVERY_METHOD_OPTIONS,
  ENTERPRISE_TYPE_OPTIONS,
  FINANCE_MODE_OPTIONS,
  FORM_TABS,
  INVOICE_TYPE_OPTIONS,
  KCG_DICT_CODES,
  MAIN_CATEGORY_OPTIONS,
  PAY_METHOD_OPTIONS,
  SETTLE_MODE_OPTIONS,
  SUPPLIER_REGION_OPTIONS,
  SUPPLIER_SOURCE_OPTIONS,
  SUPPLIER_TYPE_OPTIONS,
  SUPPLY_CURRENCY_OPTIONS,
  TAX_FORM_OPTIONS,
  TAX_RATE_OPTIONS,
  TRADE_TERMS_OPTIONS,
  WAREHOUSE_OPTIONS,
  decodeAreaValue,
  encodeAreaValue,
  loadDictOptions,
  parseJsonList,
  withStyleFallback,
  type DictOption,
} from './helper/options';

const emit = defineEmits(['register', 'reload', 'openChange']);
function onPopupOpenChange(open: boolean) {
  emit('openChange', open);
}
const { createMessage } = useMessage();
const isEdit = ref(false);
const activeTab = ref('basic');
const loadingDetail = ref(false);

/** 供应商资料附件：营业执照 / 公司介绍 / 资质与其他资料 */
const ATTACH_GROUP_LICENSE = 'license';
const ATTACH_GROUP_INTRO = 'intro';
const ATTACH_GROUP_QUAL = 'qualification';
const licenseAttachList = ref<any[]>([]);
const introAttachList = ref<any[]>([]);
const qualAttachList = ref<any[]>([]);
const contractAttachList = ref<any[]>([]);
const extraAttachList = ref<any[]>([]);
const certFileList = ref<any[]>([]);
const bankRows = ref<Recordable[]>([]);
const contactRows = ref<Recordable[]>([]);
const addressRows = ref<Recordable[]>([]);
const certRows = ref<Recordable[]>([]);

const regionOptions = ref<DictOption[]>(SUPPLIER_REGION_OPTIONS);
const bankModeOptions = ref<DictOption[]>(BANK_MODE_OPTIONS);
const financeModeOptions = ref<DictOption[]>(FINANCE_MODE_OPTIONS);
const supplierTypeOptions = ref<DictOption[]>(withStyleFallback(SUPPLIER_TYPE_OPTIONS));
const supplierSourceOptions = ref<DictOption[]>(SUPPLIER_SOURCE_OPTIONS);
const mainCategoryOptions = ref<DictOption[]>(MAIN_CATEGORY_OPTIONS);
const enterpriseTypeOptions = ref<DictOption[]>(withStyleFallback(ENTERPRISE_TYPE_OPTIONS));
/** 省市区组件绑定值（区域 ID 数组） */
const provinceAreaIds = ref<string[]>([]);
const certTypeOptions = ref<DictOption[]>(CERT_TYPE_OPTIONS);
const contactTypeOptions = ref<DictOption[]>(CONTACT_TYPE_OPTIONS);
const addressTypeOptions = ref<DictOption[]>(ADDRESS_TYPE_OPTIONS);
const deliveryMethodOptions = ref<DictOption[]>(DELIVERY_METHOD_OPTIONS);
const warehouseOptions = ref<DictOption[]>(WAREHOUSE_OPTIONS);
const supplyCurrencyOptions = ref<DictOption[]>(SUPPLY_CURRENCY_OPTIONS);
const tradeTermsOptions = ref<DictOption[]>(TRADE_TERMS_OPTIONS);
const payMethodOptions = ref<DictOption[]>(PAY_METHOD_OPTIONS);
const settleModeOptions = ref<DictOption[]>(SETTLE_MODE_OPTIONS);
const currencyOptions = ref<DictOption[]>(withStyleFallback(CURRENCY_OPTIONS));
const taxRateOptions = ref<DictOption[]>(TAX_RATE_OPTIONS);
const taxFormOptions = ref<DictOption[]>(TAX_FORM_OPTIONS);
const invoiceTypeOptions = ref<DictOption[]>(INVOICE_TYPE_OPTIONS);
const coopTagOptions = ref<DictOption[]>(COOP_TAG_OPTIONS);

const form = reactive<Recordable>({
  id: undefined,
  // 基础信息
  supplierRegion: '国内',
  supplierName: undefined,
  supplierCode: undefined,
  supplierShort: undefined,
  provinceCityDistrict: undefined,
  supplierType: undefined,
  supplierSource: undefined,
  mainCategory: undefined,
  brand: undefined,
  buyerOwner: undefined,
  businessAddress: undefined,
  businessScope: undefined,
  // 公司信息（国内）
  creditCode: undefined,
  legalPerson: undefined,
  foundDate: undefined,
  regCapital: undefined,
  regAddress: undefined,
  // 公司信息（海外）
  englishName: undefined,
  regNo: undefined,
  taxIdNo: undefined,
  regCountry: undefined,
  // 主要联系人
  contactName: undefined,
  contactTitle: undefined,
  contactPhone: undefined,
  contactEmail: undefined,
  imAccount: undefined,
  telephone: undefined,
  supplierAttach: undefined,
  // 业务信息
  leadTimeDays: undefined,
  minOrderQty: undefined,
  minOrderAmount: undefined,
  priceValidDays: undefined,
  supplyMethod: '送货到仓',
  defaultWarehouse: undefined,
  leadTime: undefined,
  supplyCurrency: 'CNY 人民币',
  tradeTerms: undefined,
  originPort: undefined,
  destinationPort: undefined,
  contractAttach: undefined,
  businessNotes: undefined,
  // 银行与财务（选填）
  bankBranchCode: undefined,
  bankAddress: undefined,
  swiftCode: undefined,
  ibanNo: undefined,
  settleType: undefined,
  settleDays: undefined,
  taxRate: '13%',
  currency: 'CNY',
  invoiceType: undefined,
  taxFormType: undefined,
  settleMode: undefined,
  invoiceHeader: undefined,
  invoiceTaxNo: undefined,
  invoiceAddrTel: undefined,
  invoiceBankAccount: undefined,
  billingAddress: undefined,
  prepaidRatio: undefined,
  creditLimit: undefined,
  // 其他
  coopTags: undefined,
  supplierRemark: undefined,
  riskRemark: undefined,
  majorFoodSafetyIssue: undefined,
  majorFoodSafetyDesc: undefined,
  followNote: undefined,
  extraAttach: undefined,
  creatorTime: undefined,
  lastModifyTime: undefined,
  lastSubmitBy: undefined,
  lastAuditAt: undefined,
});

/** 供应商区域：国内 / 海外 —— 单一数据源，银行账户与财务类型共用同一值 */
const supplierRegion = computed({
  get: () => (form.supplierRegion === '海外' ? '海外' : '国内'),
  set: (v: string) => {
    form.supplierRegion = v;
    if (v === '海外') {
      form.supplyCurrency = 'USD 美元';
      form.currency = 'USD';
    } else {
      form.supplyCurrency = 'CNY 人民币';
      form.currency = 'CNY';
    }
  },
});
const isOverseas = computed(() => supplierRegion.value === '海外');

function onProvinceAreaChange(ids: string[], path?: { fullName?: string }) {
  const idList = Array.isArray(ids) ? ids.map(String) : [];
  provinceAreaIds.value = idList;
  form.provinceCityDistrict = encodeAreaValue(idList, path?.fullName || '');
}

function applyProvinceArea(raw: any) {
  const decoded = decodeAreaValue(raw);
  provinceAreaIds.value = decoded.ids;
  form.provinceCityDistrict = encodeAreaValue(decoded.ids, decoded.text) || decoded.text || undefined;
}

const title = computed(() => (isEdit.value ? '编辑供应商' : '新增供应商'));

function fmtDateTime(val: any) {
  if (val == null || val === '') return '';
  const n = Number(val);
  const d = typeof val === 'number' || (/^\d+$/.test(String(val).trim()) && String(val).trim().length >= 10)
    ? dayjs(n < 1e12 ? n * 1000 : n)
    : dayjs(val);
  return d.isValid() ? d.format('YYYY-MM-DD HH:mm:ss') : String(val);
}
function normalizeDate(val: any) {
  if (val == null || val === '') return undefined;
  const n = Number(val);
  const d = typeof val === 'number' || (/^\d+$/.test(String(val).trim()) && String(val).trim().length >= 10)
    ? dayjs(n < 1e12 ? n * 1000 : n)
    : dayjs(val);
  return d.isValid() ? d.format('YYYY-MM-DD') : undefined;
}
const creatorTimeText = computed(() => fmtDateTime(form.creatorTime) || (isEdit.value ? '-' : '保存后生成'));
const modifyTimeText = computed(() => fmtDateTime(form.lastModifyTime) || (isEdit.value ? '-' : '保存后生成'));

async function loadDictBundles() {
  // 全部下拉走 KCG 基础数据维护（基础数据页面按编码建分类），取不到时用本地兜底
  await Promise.all([
    loadDictOptions(KCG_DICT_CODES.supplierType, SUPPLIER_TYPE_OPTIONS).then((d) => { supplierTypeOptions.value = d; }),
    loadDictOptions(KCG_DICT_CODES.mainCategory, MAIN_CATEGORY_OPTIONS).then((d) => { mainCategoryOptions.value = d; }),
    loadDictOptions(KCG_DICT_CODES.supplierSource, SUPPLIER_SOURCE_OPTIONS).then((d) => { supplierSourceOptions.value = d; }),
    loadDictOptions(KCG_DICT_CODES.enterpriseType, ENTERPRISE_TYPE_OPTIONS).then((d) => { enterpriseTypeOptions.value = d; }),
    loadDictOptions(KCG_DICT_CODES.certType, CERT_TYPE_OPTIONS).then((d) => { certTypeOptions.value = d; }),
    loadDictOptions(KCG_DICT_CODES.supplyMethod, DELIVERY_METHOD_OPTIONS).then((d) => { deliveryMethodOptions.value = d; }),
    loadDictOptions(KCG_DICT_CODES.warehouse, WAREHOUSE_OPTIONS).then((d) => { warehouseOptions.value = d; }),
    loadDictOptions(KCG_DICT_CODES.settleType, PAY_METHOD_OPTIONS).then((d) => { payMethodOptions.value = d; }),
    loadDictOptions(KCG_DICT_CODES.settleMode, SETTLE_MODE_OPTIONS).then((d) => { settleModeOptions.value = d; }),
    loadDictOptions(KCG_DICT_CODES.currency, CURRENCY_OPTIONS).then((d) => { currencyOptions.value = d; }),
    loadDictOptions(KCG_DICT_CODES.taxRate, TAX_RATE_OPTIONS).then((d) => { taxRateOptions.value = d; }),
    loadDictOptions(KCG_DICT_CODES.invoiceType, INVOICE_TYPE_OPTIONS).then((d) => { invoiceTypeOptions.value = d; }),
    loadDictOptions(KCG_DICT_CODES.coopTag, COOP_TAG_OPTIONS).then((d) => { coopTagOptions.value = d; }),
  ]);
}
onMounted(loadDictBundles);

function resetForm() {
  Object.keys(form).forEach((k) => { form[k] = undefined; });
  form.supplierRegion = '国内';
  form.provinceCityDistrict = undefined;
  form.brand = undefined;
  form.businessAddress = undefined;
  provinceAreaIds.value = [];
  form.supplyMethod = '送货到仓';
  form.supplyCurrency = 'CNY 人民币';
  form.currency = 'CNY';
  form.taxRate = '13%';
  licenseAttachList.value = [];
  introAttachList.value = [];
  qualAttachList.value = [];
  contractAttachList.value = [];
  extraAttachList.value = [];
  certFileList.value = [];
  bankRows.value = [];
  contactRows.value = [];
  addressRows.value = [];
  certRows.value = [];
  activeTab.value = 'basic';
}

function addBankRow() {
  bankRows.value.push({ isDefault: bankRows.value.length === 0 ? 1 : 0, accountName: undefined, bankName: undefined, bankCode: undefined, accountNo: undefined, currency: form.currency });
}
function removeBankRow(i: number) { bankRows.value.splice(i, 1); }
function addContactRow() { contactRows.value.push({ contactType: '业务联系人', isDefault: 0 }); }
function removeContactRow(i: number) { contactRows.value.splice(i, 1); }
function addAddressRow() { addressRows.value.push({ addressType: '办公地址', isDefault: 0 }); }
function removeAddressRow(i: number) { addressRows.value.splice(i, 1); }
function addCertRow() { certRows.value.push({ certType: undefined, certWarnDays: 30, certFile: [] }); }
function removeCertRow(i: number) { certRows.value.splice(i, 1); }
function toJson(list: any[]) { return JSON.stringify(list || []); }

/** 给附件打上分类标记，便于详情页按类展示 */
function markGroup(list: any[], group: string) {
  return (list || []).map((f) => (f && typeof f === 'object' ? { ...f, group } : f));
}

/**
 * 按分类拆分供应商资料附件。
 * 历史数据没有 group 标记，统一归入「资质与其他资料」，避免老附件丢失。
 */
function splitSupplierAttach(raw: any) {
  const list = parseJsonList(raw);
  const license: any[] = [];
  const intro: any[] = [];
  const qual: any[] = [];
  list.forEach((f) => {
    const g = f && typeof f === 'object' ? f.group : undefined;
    if (g === ATTACH_GROUP_LICENSE) license.push(f);
    else if (g === ATTACH_GROUP_INTRO) intro.push(f);
    else qual.push(f);
  });
  return { license, intro, qual };
}

const contactColumns = [
  { title: '联系人类型', key: 'contactType', width: 130 },
  { title: '姓名', key: 'name', width: 120 },
  { title: '职务', key: 'title', width: 120 },
  { title: '手机', key: 'mobile', width: 140 },
  { title: '邮箱', key: 'email', width: 170 },
  { title: '微信/WhatsApp', key: 'imAccount', width: 140 },
  { title: '是否默认', key: 'isDefault', width: 80 },
  { title: '操作', key: 'action', width: 70, fixed: 'right' },
];
const addressColumns = [
  { title: '地址类型', key: 'addressType', width: 120 },
  { title: '国家/地区', key: 'country', width: 110 },
  { title: '州/省', key: 'province', width: 110 },
  { title: '市', key: 'city', width: 100 },
  { title: '详细地址', key: 'detail', width: 220 },
  { title: '邮政编码', key: 'zipCode', width: 100 },
  { title: '联系人', key: 'contact', width: 100 },
  { title: '联系电话', key: 'phone', width: 130 },
  { title: '默认地址', key: 'isDefault', width: 80 },
  { title: '操作', key: 'action', width: 70, fixed: 'right' },
];
const certColumns = [
  { title: '证件名称', key: 'certType', width: 150 },
  { title: '证件编号', key: 'certNo', width: 150 },
  { title: '有效期开始', key: 'certStart', width: 140 },
  { title: '有效期结束', key: 'certEnd', width: 140 },
  { title: '到期提醒（天）', key: 'certWarnDays', width: 110 },
  { title: '附件', key: 'certFile', width: 130 },
  { title: '状态', key: 'status', width: 90 },
  { title: '操作', key: 'action', width: 70, fixed: 'right' },
];
const bankColumns = [
  { title: '默认', key: 'isDefault', width: 60 },
  { title: '账户名称', key: 'accountName', width: 150 },
  { title: '开户银行', key: 'bankName', width: 150 },
  { title: isOverseas.value ? '银行地址' : '支行名称', key: 'bankCode', width: 160 },
  { title: isOverseas.value ? '账号/IBAN' : '银行账号', key: 'accountNo', width: 170 },
  { title: 'SWIFT/BIC', key: 'swiftCode', width: 130 },
  { title: '币种', key: 'currency', width: 90 },
  { title: '操作', key: 'action', width: 70, fixed: 'right' },
];

function toWarnDays(val: any, fallback = 30) {
  if (val == null || val === '') return fallback;
  const n = Number(val);
  return Number.isFinite(n) && n >= 0 ? Math.floor(n) : fallback;
}

const [registerPopup, { closePopup, changeLoading, changeOkLoading }] = usePopupInner(init);

async function init(data: Recordable) {
  resetForm();
  isEdit.value = !!(data?.id || data?.f_id);
  changeLoading(true);
  loadingDetail.value = true;
  try {
    await loadDictBundles();
    const id = data?.id || data?.f_id;
    if (id) {
      const res = await getInfo(id);
      const info = (res?.data && typeof res.data === 'object' ? res.data : null) || (res && typeof res === 'object' && !res.code ? res : null) || (data.record || {});
      Object.keys(form).forEach((k) => { if (info[k] !== undefined) form[k] = info[k]; });
      form.id = info.id || info.f_id || id;
      // 经营范围：前端 businessScope ↔ 后端 bizScope
      form.businessScope = info.businessScope || info.bizScope || form.businessScope;
      if (!form.supplierRegion) form.supplierRegion = '国内';
      if (!form.developDate && info.firstCoopDate) form.developDate = info.firstCoopDate;
      form.foundDate = normalizeDate(form.foundDate);
      applyProvinceArea(info.provinceCityDistrict || info.countryCity);
      const attachGroups = splitSupplierAttach(info.supplierAttach);
      licenseAttachList.value = attachGroups.license;
      introAttachList.value = attachGroups.intro;
      qualAttachList.value = attachGroups.qual;
      contractAttachList.value = parseJsonList(info.contractAttach);
      extraAttachList.value = parseJsonList(info.extraAttach);
      bankRows.value = parseJsonList(info.bankAccountsJson);
      contactRows.value = parseJsonList(info.contactListJson);
      addressRows.value = parseJsonList(info.addressListJson);
      certRows.value = parseJsonList(info.tableCert);
    } else if (data?.record && Object.keys(data.record).length) {
      Object.keys(form).forEach((k) => { if (data.record[k] !== undefined) form[k] = data.record[k]; });
      if (!form.supplierRegion) form.supplierRegion = '国内';
      applyProvinceArea(data.record.provinceCityDistrict || data.record.countryCity);
    }
  } finally {
    loadingDetail.value = false;
    changeLoading(false);
  }
}

/** 供应商名称输入后即时查重，重复则前端提示并禁止保存/提交 */
const nameDup = ref<Recordable | null>(null);
const nameChecking = ref(false);
let nameCheckTimer: ReturnType<typeof setTimeout> | null = null;

async function runNameCheck(raw?: string) {
  const name = String(raw ?? form.supplierName ?? '').trim();
  nameDup.value = null;
  if (!name) return;
  nameChecking.value = true;
  try {
    const res: any = await checkName(name, isEdit.value ? form.id : undefined);
    const data = res?.data || res;
    if (data?.exists) {
      nameDup.value = data;
      createMessage.warning(`供应商名称「${data.supplierName || name}」已存在，请更换名称后再保存`);
    }
  } catch {
    // 查重接口异常时不阻断录入，仍由保存兜底
  } finally {
    nameChecking.value = false;
  }
}

function onSupplierNameInput() {
  nameDup.value = null;
  if (nameCheckTimer) clearTimeout(nameCheckTimer);
  nameCheckTimer = setTimeout(() => {
    runNameCheck();
  }, 400);
}

function onSupplierNameBlur() {
  if (nameCheckTimer) {
    clearTimeout(nameCheckTimer);
    nameCheckTimer = null;
  }
  runNameCheck();
}

async function handleSubmit(submitAudit = false) {
  const name = String(form.supplierName ?? '').trim();
  if (!name) {
    createMessage.warning('请填写供应商名称');
    activeTab.value = 'basic';
    return;
  }
  // 提交前再查一次，避免输入后未失焦就点保存
  await runNameCheck(name);
  if (nameDup.value) {
    createMessage.warning(`供应商名称「${nameDup.value.supplierName || name}」已存在，不能保存草稿或提交审核`);
    activeTab.value = 'basic';
    return;
  }
  changeOkLoading(true);
  try {
    const scopeText = String(form.businessScope ?? form.bizScope ?? '').trim() || undefined;
    const payload = {
      ...form,
      bizScope: scopeText,
      businessScope: scopeText,
      majorFoodSafetyDesc: form.majorFoodSafetyIssue === '是' ? form.majorFoodSafetyDesc : undefined,
      supplierStatus: submitAudit ? '合作审核中' : (form.supplierStatus || '建联中'),
      supplierAttach: toJson([
        ...markGroup(licenseAttachList.value, ATTACH_GROUP_LICENSE),
        ...markGroup(introAttachList.value, ATTACH_GROUP_INTRO),
        ...markGroup(qualAttachList.value, ATTACH_GROUP_QUAL),
      ]),
      contractAttach: toJson(contractAttachList.value),
      extraAttach: toJson(extraAttachList.value),
      bankAccountsJson: toJson(bankRows.value),
      contactListJson: toJson(contactRows.value),
      addressListJson: toJson(addressRows.value),
      tableCert: certRows.value.filter((r) => r.certType).map((r) => ({ ...r, certWarnDays: toWarnDays(r.certWarnDays), certFile: toJson(r.certFile || []) })),
    };
    if (isEdit.value) { await update(payload); createMessage.success('保存成功'); }
    else { await create(payload); createMessage.success('创建成功'); }
    closePopup();
    emit('reload');
  } finally { changeOkLoading(false); }
}
</script>

<template>
  <BasicPopup
    class="full-popup"
    v-bind="$attrs"
    @register="registerPopup"
    @open-change="onPopupOpenChange"
    :title="title"
    :show-ok-btn="false"
    destroy-on-close
  >
    <template #insertToolbar>
      <a-button class="kcg-soft" @click="handleSubmit(false)">保存草稿</a-button>
      <a-button type="primary" class="ml-[10px]" @click="handleSubmit(true)">保存并提交审核</a-button>
    </template>
    <div class="kcg-form">
      <div class="kcg-form-shell">
        <aside class="kcg-form-nav">
          <div class="kcg-nav-label">表单分区</div>
          <button v-for="(tab, i) in FORM_TABS" :key="tab.key" type="button" class="kcg-step" :class="{ active: activeTab === tab.key }" @click="activeTab = tab.key">
            <span class="kcg-step-no">{{ i + 1 }}</span>{{ tab.label }}
          </button>
        </aside>

        <div class="kcg-form-body" v-loading="loadingDetail">
          <!-- 1 基础信息 -->
          <section v-show="activeTab === 'basic'" class="kcg-card">
            <div class="kcg-card-head">基础信息<small>提交合作审核所需的核心资料集中在本页</small></div>
            <div class="kcg-section-title">供应商身份</div>
            <div class="kcg-grid">
              <div class="kcg-field">
                <label><span class="req">*</span>供应商名称</label>
                <div class="kcg-field-ctrl">
                  <a-input
                    v-model:value="form.supplierName"
                    placeholder="请输入供应商名称"
                    :status="nameDup ? 'error' : undefined"
                    allow-clear
                    @change="onSupplierNameInput"
                    @blur="onSupplierNameBlur"
                  />
                  <div v-if="nameChecking" class="kcg-name-hint">正在查重…</div>
                  <div v-else-if="nameDup" class="kcg-dup-tip">
                    供应商名称「<b>{{ nameDup.supplierName }}</b>」已存在
                    <template v-if="nameDup.supplierCode">（编码 {{ nameDup.supplierCode }}）</template>
                    ，请更换名称后再保存草稿或提交审核。
                  </div>
                </div>
              </div>
              <div class="kcg-field"><label>供应商编码</label><a-input v-model:value="form.supplierCode" placeholder="系统自动生成" disabled /></div>
              <div class="kcg-field"><label>供应商简称</label><a-input v-model:value="form.supplierShort" placeholder="请输入供应商简称" /></div>
              <div class="kcg-field"><label>供应商区域</label>
                <a-radio-group v-model:value="supplierRegion" button-style="solid">
                  <a-radio-button v-for="o in regionOptions" :key="o.value" :value="o.value">{{ o.label }}</a-radio-button>
                </a-radio-group>
              </div>
              <div class="kcg-field"><label>省/市/区</label>
                <kingcmaioa-area-select
                  v-model:value="provinceAreaIds"
                  :level="2"
                  placeholder="请选择省/市/区"
                  allow-clear
                  @change="onProvinceAreaChange"
                />
              </div>
              <div class="kcg-field"><label>供应商类型</label><DictSelect v-model="form.supplierType" :options="supplierTypeOptions" code="kcgSupplierType" dict-name="供应商类型" placeholder="请选择供应商类型" allow-clear /></div>
              <div class="kcg-field"><label>供应商来源</label><DictSelect v-model="form.supplierSource" :options="supplierSourceOptions" code="kcgSupplierSource" dict-name="供应商来源" placeholder="请选择供应商来源" allow-clear /></div>
              <div class="kcg-field"><label>主营商品分类</label><DictSelect v-model="form.mainCategory" :options="mainCategoryOptions" code="kcgMainCategory" dict-name="主营品类" placeholder="请选择主营商品分类" allow-clear /></div>
              <div class="kcg-field"><label>品牌</label><BrandSelect v-model="form.brand" placeholder="请选择品牌（可多选）" allow-clear /></div>
              <div class="kcg-field"><label>内部负责人</label><kingcmaioa-user-select v-model:value="form.buyerOwner" placeholder="请选择内部负责人" /></div>
              <div class="kcg-field"><label>具体经营地址</label><a-input v-model:value="form.businessAddress" placeholder="请输入具体经营地址，如街道门牌号" /></div>
              <div class="kcg-field full"><label>经营范围</label><a-textarea v-model:value="form.businessScope" :rows="3" placeholder="请输入经营范围" /></div>

              <div class="kcg-dynamic">
                <div class="kcg-dynamic-head">
                  公司信息（{{ isOverseas ? '海外' : '国内' }}）
                  <span class="kcg-dynamic-note">{{ isOverseas ? '以下字段均为选填；不同国家可按当地登记资料填写' : '以下字段均为选填；切换海外后显示海外登记字段' }}</span>
                </div>
                <div class="kcg-grid inner">
                  <template v-if="!isOverseas">
                    <div class="kcg-field"><label>统一社会信用代码</label><a-input v-model:value="form.creditCode" placeholder="请输入统一社会信用代码" /></div>
                    <div class="kcg-field"><label>法定代表人</label><a-input v-model:value="form.legalPerson" placeholder="请输入法定代表人" /></div>
                    <div class="kcg-field"><label>成立日期</label><VxDatePicker v-model="form.foundDate" placeholder="请选择成立日期" /></div>
                    <div class="kcg-field"><label>注册资本</label><a-input v-model:value="form.regCapital" placeholder="请输入注册资本" /></div>
                    <div class="kcg-field"><label>注册地址</label><a-input v-model:value="form.regAddress" placeholder="请输入注册地址" /></div>
                  </template>
                  <template v-else>
                    <div class="kcg-field"><label>英文注册名称</label><a-input v-model:value="form.englishName" placeholder="请输入英文注册名称" /></div>
                    <div class="kcg-field"><label>公司注册号</label><a-input v-model:value="form.regNo" placeholder="请输入公司注册号 / BRN" /></div>
                    <div class="kcg-field"><label>税务识别号/EIN</label><a-input v-model:value="form.taxIdNo" placeholder="请输入税务识别号或 EIN" /></div>
                    <div class="kcg-field"><label>注册国家/州</label><a-input v-model:value="form.regCountry" placeholder="请输入注册国家或州" /></div>
                    <div class="kcg-field"><label>成立日期</label><VxDatePicker v-model="form.foundDate" placeholder="请选择成立日期" /></div>
                    <div class="kcg-field"><label>注册地址</label><a-input v-model:value="form.regAddress" placeholder="请输入海外注册地址" /></div>
                  </template>
                </div>
              </div>
            </div>

            <div class="kcg-section-title">主要联系人</div>
            <div class="kcg-grid">
              <div class="kcg-field"><label>联系人姓名</label><a-input v-model:value="form.contactName" placeholder="请输入联系人姓名" /></div>
              <div class="kcg-field"><label>联系人职务</label><a-input v-model:value="form.contactTitle" placeholder="请输入联系人职务" /></div>
              <div class="kcg-field"><label>手机号码</label><a-input v-model:value="form.contactPhone" placeholder="请输入手机号码" /></div>
              <div class="kcg-field"><label>联系邮箱</label><a-input v-model:value="form.contactEmail" placeholder="请输入联系邮箱" /></div>
              <div class="kcg-field"><label>微信/WhatsApp</label><a-input v-model:value="form.imAccount" placeholder="请输入账号" /></div>
              <div class="kcg-field"><label>联系电话</label><a-input v-model:value="form.telephone" placeholder="请输入联系电话" /></div>
            </div>

            <div class="kcg-section-title">准入资质与资料附件<small>营业执照与统一社会信用代码均为选填</small></div>
            <div class="kcg-grid attach">
              <div class="kcg-field col"><label>营业执照</label>
                <kingcmaioa-upload-file :file-size="0" v-model:value="licenseAttachList" show-type="dragger" tip-text="点击或拖拽上传营业执照 / 公司注册证明（数量不限）" />
              </div>
              <div class="kcg-field col"><label>公司介绍</label>
                <kingcmaioa-upload-file :file-size="0" v-model:value="introAttachList" show-type="dragger" tip-text="点击或拖拽上传公司介绍、商品清单、产品目录（数量不限）" />
              </div>
              <div class="kcg-field col"><label>资质与其他资料</label>
                <kingcmaioa-upload-file :file-size="0" v-model:value="qualAttachList" show-type="dragger" tip-text="点击或拖拽上传资质证书、报价单等其他附属资料（数量不限）" />
              </div>
            </div>
          </section>

          <!-- 2 业务信息 -->
          <section v-show="activeTab === 'business'" class="kcg-card">
            <div class="kcg-card-head">业务信息<small>采购、交付与合作约定，可在建联过程中补充</small></div>
            <div class="kcg-section-title">采购与交付</div>
            <div class="kcg-grid">
              <div class="kcg-field"><label>采购周期（天）</label><a-input-number v-model:value="form.leadTimeDays" :min="0" style="width: 100%" placeholder="请输入采购周期" /></div>
              <div class="kcg-field"><label>最小起订数量</label><a-input-number v-model:value="form.minOrderQty" :min="0" style="width: 100%" placeholder="请输入最小起订数量" /></div>
              <div class="kcg-field"><label>最小起订金额</label><a-input-number v-model:value="form.minOrderAmount" :min="0" :precision="2" style="width: 100%" placeholder="请输入最小起订金额" /></div>
              <div class="kcg-field"><label>价格有效期（天）</label><a-input-number v-model:value="form.priceValidDays" :min="0" style="width: 100%" placeholder="请输入价格有效期" /></div>
              <div class="kcg-field"><label>默认交货方式</label><DictSelect v-model="form.supplyMethod" :options="deliveryMethodOptions" code="kcgSupplyMethod" dict-name="交货方式" placeholder="请选择交货方式" allow-clear /></div>
              <div class="kcg-field"><label>默认收货仓库</label><DictSelect v-model="form.defaultWarehouse" :options="warehouseOptions" code="kcgWarehouse" dict-name="收货仓库" placeholder="请选择收货仓库" allow-clear /></div>
              <div class="kcg-field"><label>交货周期（天）</label><a-input-number v-model:value="form.leadTime" :min="0" style="width: 100%" placeholder="请输入交货周期" /></div>
              <div class="kcg-field"><label>供应币种</label><VxSelect v-model="form.supplyCurrency" :options="supplyCurrencyOptions" placeholder="请选择供应币种" allow-clear /></div>
              <div class="kcg-field"><label>贸易条款</label><VxSelect v-model="form.tradeTerms" :options="tradeTermsOptions" placeholder="请选择贸易条款" allow-clear /></div>
              <div class="kcg-field"><label>起运地/港口</label><a-input v-model:value="form.originPort" placeholder="请输入起运地或港口" /></div>
              <div class="kcg-field"><label>目的地/港口</label><a-input v-model:value="form.destinationPort" placeholder="请输入目的地或港口" /></div>
            </div>
            <div class="kcg-section-title">合同与报价资料</div>
            <div class="kcg-grid">
              <div class="kcg-field full top"><label>合同附件</label>
                <kingcmaioa-upload-file :file-size="0" v-model:value="contractAttachList" show-type="dragger" :limit="5" accept=".pdf,.doc,.docx,.jpg,.jpeg,.png" tip-text="点击或拖拽上传合同文件，支持 PDF、DOC、DOCX、JPG、PNG" />
              </div>
              <div class="kcg-field full top"><label>业务备注</label><a-textarea v-model:value="form.businessNotes" :rows="3" placeholder="请输入采购、交货、质量或合作说明" /></div>
            </div>
          </section>

          <!-- 3 联系与资质 -->
          <section v-show="activeTab === 'contact'" class="kcg-card">
            <div class="kcg-card-head">联系与资质<small>补充联系人、地址及其他证照，可后续维护</small></div>

            <div class="kcg-section-title">更多联系人<a class="kcg-add" @click="addContactRow">＋ 添加联系人</a></div>
            <a-table :data-source="contactRows" :columns="contactColumns" :pagination="false" size="small" bordered :scroll="{ x: 1100 }" :row-key="(_, i) => i">
              <template #bodyCell="{ column, record, index }">
                <template v-if="column.key === 'contactType'"><VxSelect v-model="record.contactType" :options="contactTypeOptions" placeholder="类型" /></template>
                <template v-else-if="column.key === 'name'"><a-input v-model:value="record.name" /></template>
                <template v-else-if="column.key === 'title'"><a-input v-model:value="record.title" /></template>
                <template v-else-if="column.key === 'mobile'"><a-input v-model:value="record.mobile" /></template>
                <template v-else-if="column.key === 'email'"><a-input v-model:value="record.email" /></template>
                <template v-else-if="column.key === 'imAccount'"><a-input v-model:value="record.imAccount" /></template>
                <template v-else-if="column.key === 'isDefault'"><a-radio :checked="Number(record.isDefault) === 1" @change="contactRows.forEach((r, i) => (r.isDefault = i === index ? 1 : 0))" /></template>
                <template v-else-if="column.key === 'action'"><a class="kcg-danger" @click="removeContactRow(index)">删除</a></template>
              </template>
            </a-table>

            <div class="kcg-section-title">地址管理<a class="kcg-add" @click="addAddressRow">＋ 添加地址</a></div>
            <a-table :data-source="addressRows" :columns="addressColumns" :pagination="false" size="small" bordered :scroll="{ x: 1300 }" :row-key="(_, i) => i">
              <template #bodyCell="{ column, record, index }">
                <template v-if="column.key === 'addressType'"><VxSelect v-model="record.addressType" :options="addressTypeOptions" placeholder="类型" /></template>
                <template v-else-if="column.key === 'country'"><a-input v-model:value="record.country" /></template>
                <template v-else-if="column.key === 'province'"><a-input v-model:value="record.province" /></template>
                <template v-else-if="column.key === 'city'"><a-input v-model:value="record.city" /></template>
                <template v-else-if="column.key === 'detail'"><a-input v-model:value="record.detail" /></template>
                <template v-else-if="column.key === 'zipCode'"><a-input v-model:value="record.zipCode" /></template>
                <template v-else-if="column.key === 'contact'"><a-input v-model:value="record.contact" /></template>
                <template v-else-if="column.key === 'phone'"><a-input v-model:value="record.phone" /></template>
                <template v-else-if="column.key === 'isDefault'"><a-radio :checked="Number(record.isDefault) === 1" @change="addressRows.forEach((r, i) => (r.isDefault = i === index ? 1 : 0))" /></template>
                <template v-else-if="column.key === 'action'"><a class="kcg-danger" @click="removeAddressRow(index)">删除</a></template>
              </template>
            </a-table>

            <div class="kcg-section-title">食品安全</div>
            <div class="kcg-grid">
              <div class="kcg-field"><label>是否出现重大食品安全问题</label>
                <VxSelect v-model="form.majorFoodSafetyIssue" :options="[{ value: '否', label: '否' }, { value: '是', label: '是' }]" placeholder="请选择" allow-clear />
              </div>
              <div v-if="form.majorFoodSafetyIssue === '是'" class="kcg-field full top"><label>问题说明</label>
                <a-textarea v-model:value="form.majorFoodSafetyDesc" :rows="3" placeholder="请填写重大食品安全问题的时间、事项及处理结果" />
              </div>
            </div>

            <div class="kcg-section-title">其他资质证照<a class="kcg-add" @click="addCertRow">＋ 添加证照</a></div>
            <a-table :data-source="certRows" :columns="certColumns" :pagination="false" size="small" bordered :scroll="{ x: 1200 }" :row-key="(_, i) => i">
              <template #bodyCell="{ column, record, index }">
                <template v-if="column.key === 'certType'"><VxSelect v-model="record.certType" :options="certTypeOptions" placeholder="证件名称" /></template>
                <template v-else-if="column.key === 'certNo'"><a-input v-model:value="record.certNo" /></template>
                <template v-else-if="column.key === 'certStart'"><VxDatePicker v-model="record.certStart" placeholder="选择日期" /></template>
                <template v-else-if="column.key === 'certEnd'"><VxDatePicker v-model="record.certEnd" placeholder="选择日期" /></template>
                <template v-else-if="column.key === 'certWarnDays'"><a-input-number v-model:value="record.certWarnDays" :min="0" style="width: 100%" /></template>
                <template v-else-if="column.key === 'certFile'"><kingcmaioa-upload-file :file-size="0" v-model:value="record.certFile" :limit="3" tip-text="上传附件" /></template>
                <template v-else-if="column.key === 'status'"><span class="kcg-tag" :class="record.certEnd && record.certEnd < '2027-01-01' ? 'warn' : 'ok'">{{ record.certEnd && record.certEnd < '2027-01-01' ? '即将到期' : '有效' }}</span></template>
                <template v-else-if="column.key === 'action'"><a class="kcg-danger" @click="removeCertRow(index)">删除</a></template>
              </template>
            </a-table>
          </section>

          <!-- 4 银行与财务（选填） -->
          <section v-show="activeTab === 'finance'" class="kcg-card">
            <div class="kcg-card-head">银行与财务<small>可暂不录入，正式付款前补充并复核</small></div>
            <div class="kcg-info-strip">ⓘ　保存与提交审核均不做必填校验，字段可按需填写。</div>

            <div class="kcg-section-title">
              收款账户（选填）
              <a-radio-group v-model:value="supplierRegion" button-style="solid" size="small">
                <a-radio-button v-for="o in bankModeOptions" :key="o.value" :value="o.value">{{ o.label }}</a-radio-button>
              </a-radio-group>
              <span class="kcg-hint">{{ isOverseas ? '海外账户使用 SWIFT/BIC、IBAN 或 ABA/Routing Number。' : '国内账户使用联行号；可维护多个账户并设置默认账户。' }}</span>
            </div>
            <div class="kcg-grid">
              <div v-if="!isOverseas" class="kcg-field"><label>开户行联行号</label><a-input v-model:value="form.bankBranchCode" placeholder="请输入联行号" /></div>
              <div v-else class="kcg-field"><label>SWIFT/BIC</label><a-input v-model:value="form.swiftCode" placeholder="请输入 SWIFT/BIC" /></div>
              <div v-if="!isOverseas" class="kcg-field"><label>开户地址</label><a-input v-model:value="form.bankAddress" placeholder="请输入银行开户地址" /></div>
              <div v-else class="kcg-field"><label>账号/IBAN</label><a-input v-model:value="form.ibanNo" placeholder="请输入账号或 IBAN" /></div>
            </div>
            <div class="kcg-table-wrap">
              <a-table :data-source="bankRows" :columns="bankColumns" :pagination="false" size="small" bordered :scroll="{ x: 1100 }" :row-key="(_, i) => i">
                <template #bodyCell="{ column, record, index }">
                  <template v-if="column.key === 'isDefault'"><a-radio :checked="Number(record.isDefault) === 1" @change="bankRows.forEach((r, i) => (r.isDefault = i === index ? 1 : 0))" /></template>
                  <template v-else-if="column.key === 'accountName'"><a-input v-model:value="record.accountName" /></template>
                  <template v-else-if="column.key === 'bankName'"><a-input v-model:value="record.bankName" /></template>
                  <template v-else-if="column.key === 'bankCode'"><a-input v-model:value="record.bankCode" /></template>
                  <template v-else-if="column.key === 'accountNo'"><a-input v-model:value="record.accountNo" /></template>
                  <template v-else-if="column.key === 'swiftCode'"><a-input v-model:value="record.swiftCode" /></template>
                  <template v-else-if="column.key === 'currency'"><span>{{ record.currency || form.currency }}</span></template>
                  <template v-else-if="column.key === 'action'"><a class="kcg-danger" @click="removeBankRow(index)">删除</a></template>
                </template>
              </a-table>
              <a class="kcg-add" @click="addBankRow">＋ 添加账户</a>
            </div>

            <div class="kcg-section-title">
              财务与结算（选填）
              <a-radio-group v-model:value="supplierRegion" button-style="solid" size="small">
                <a-radio-button v-for="o in financeModeOptions" :key="o.value" :value="o.value">{{ o.label }}</a-radio-button>
              </a-radio-group>
              <span class="kcg-hint">{{ isOverseas ? '海外财务显示税务识别号、W-8/W-9 与账单地址。' : '国内财务显示增值税及开票信息。' }}</span>
            </div>
            <div class="kcg-grid">
              <div class="kcg-field"><label>付款方式</label><DictSelect v-model="form.settleType" :options="payMethodOptions" code="kcgSettleType" dict-name="付款方式" placeholder="请选择付款方式" allow-clear /></div>
              <div class="kcg-field"><label>账期天数</label><a-input-number v-model:value="form.settleDays" :min="0" style="width: 100%" placeholder="请输入账期天数" /></div>
              <div class="kcg-field"><label>结算币种</label><DictSelect v-model="form.currency" :options="currencyOptions" code="kcgCurrency" dict-name="结算币种" placeholder="请选择结算币种" allow-clear /></div>
              <div class="kcg-field"><label>结算方式</label><DictSelect v-model="form.settleMode" :options="settleModeOptions" code="kcgSettleMode" dict-name="结算方式" placeholder="请选择结算方式" allow-clear /></div>
              <div class="kcg-field"><label>预付款比例</label><a-input-number v-model:value="form.prepaidRatio" :min="0" :max="100" :precision="2" style="width: 100%" placeholder="请输入预付款比例" /></div>
              <div class="kcg-field"><label>信用额度</label><a-input-number v-model:value="form.creditLimit" :min="0" :precision="2" style="width: 100%" placeholder="请输入信用额度" /></div>
              <template v-if="!isOverseas">
                <div class="kcg-field"><label>税率</label><DictSelect v-model="form.taxRate" :options="taxRateOptions" code="kcgTaxRate" dict-name="税率" placeholder="请选择税率" allow-clear /></div>
                <div class="kcg-field"><label>发票类型</label><DictSelect v-model="form.invoiceType" :options="invoiceTypeOptions" code="kcgInvoiceType" dict-name="发票类型" placeholder="请选择发票类型" allow-clear /></div>
                <div class="kcg-field"><label>开票抬头</label><a-input v-model:value="form.invoiceHeader" placeholder="请输入开票抬头" /></div>
                <div class="kcg-field"><label>开票税号</label><a-input v-model:value="form.invoiceTaxNo" placeholder="请输入开票税号" /></div>
                <div class="kcg-field"><label>开票地址电话</label><a-input v-model:value="form.invoiceAddrTel" placeholder="请输入地址及电话" /></div>
                <div class="kcg-field"><label>开票开户行账号</label><a-input v-model:value="form.invoiceBankAccount" placeholder="请输入开户行及账号" /></div>
              </template>
              <template v-else>
                <div class="kcg-field"><label>税务识别号/EIN</label><a-input v-model:value="form.taxIdNo" placeholder="请输入税务识别号或 EIN" /></div>
                <div class="kcg-field"><label>税务表类型</label><VxSelect v-model="form.taxFormType" :options="taxFormOptions" placeholder="请选择税务表类型" allow-clear /></div>
                <div class="kcg-field"><label>账单地址</label><a-input v-model:value="form.billingAddress" placeholder="请输入账单地址" /></div>
              </template>
            </div>
          </section>

          <!-- 5 其他 -->
          <section v-show="activeTab === 'other'" class="kcg-card">
            <div class="kcg-card-head">其他<small>内部管理与补充附件</small></div>
            <div class="kcg-section-title">内部管理</div>
            <div class="kcg-grid">
              <div class="kcg-field"><label>合作标签</label><DictSelect v-model="form.coopTags" :options="coopTagOptions" code="kcgCoopTag" dict-name="合作标签" placeholder="请选择合作标签" allow-clear /></div>
              <div class="kcg-field"><label>供应商备注</label><a-input v-model:value="form.supplierRemark" placeholder="请输入供应商备注" /></div>
              <div class="kcg-field"><label>风险备注</label><a-input v-model:value="form.riskRemark" placeholder="请输入风险备注" /></div>
              <div class="kcg-field"><label>跟进说明</label><a-input v-model:value="form.followNote" placeholder="请输入跟进说明" /></div>
            </div>
            <div class="kcg-section-title">补充附件</div>
            <div class="kcg-grid">
              <div class="kcg-field full top"><label>其他文件</label>
                <kingcmaioa-upload-file :file-size="0" v-model:value="extraAttachList" show-type="dragger" accept=".xlsx,.xls,.pdf,.doc,.docx,.jpg,.jpeg,.png" tip-text="点击或拖拽上传其他补充文件（数量不限）" />
              </div>
            </div>
            <div class="kcg-section-title">系统信息</div>
            <div class="kcg-grid">
              <div class="kcg-field"><label>创建人</label><kingcmaioa-user-select v-if="form.creatorUserId" :value="form.creatorUserId" disabled /><a-input v-else value="保存后生成" disabled /></div>
              <div class="kcg-field"><label>创建时间</label><a-input :value="creatorTimeText" disabled /></div>
              <div class="kcg-field"><label>更新人</label><kingcmaioa-user-select v-if="form.lastModifyUserId" :value="form.lastModifyUserId" disabled /><a-input v-else value="保存后生成" disabled /></div>
              <div class="kcg-field"><label>更新时间</label><a-input :value="modifyTimeText" disabled /></div>
              <div class="kcg-field"><label>最后提交审核人</label><kingcmaioa-user-select v-if="form.lastSubmitBy" :value="form.lastSubmitBy" disabled /><a-input v-else value="保存后生成" disabled /></div>
              <div class="kcg-field"><label>最后审核时间</label><a-input :value="fmtDateTime(form.lastAuditAt) || '保存后生成'" disabled /></div>
            </div>
          </section>

        </div>
      </div>
    </div>
  </BasicPopup>
</template>

<style scoped lang="scss">
@import './helper/vx-select.scss';

.kcg-form { background: #f3f7fc; padding: 14px 20px 12px; max-height: calc(100vh - 130px); overflow-y: auto; overflow-x: hidden; }
:deep(.kingcmaioa-popup__body),
:deep(.ant-modal-body),
:deep(.ant-modal-content) { max-height: calc(100vh - 60px); overflow: hidden; display: flex; flex-direction: column; }
:deep(.kingcmaioa-popup__body) > div,
:deep(.ant-modal-body) > div { min-height: 0; }
.kcg-form-head { position: sticky; top: 0; z-index: 20; background: #f3f7fc; padding: 4px 0 12px; display: flex; align-items: center; gap: 18px; margin-bottom: 14px; }
.kcg-form-head h1 { font-size: 22px; margin: 0; }
.kcg-form-head-actions { margin-left: auto; display: flex; gap: 9px; align-items: center; }
.kcg-soft { background: #edf5ff; border-color: #cfe3ff; color: #1769d7; }
.kcg-form-shell { display: grid; grid-template-columns: 190px 1fr; gap: 14px; align-items: start; padding-bottom: 12px; }
.kcg-form-nav { background: #fff; border: 1px solid #dfe7f1; border-radius: 10px; padding: 12px; position: sticky; top: 0; }
.kcg-nav-label { color: #9aa7b7; font-size: 13px; font-weight: 700; margin: 3px 7px 10px; }
.kcg-step { width: 100%; height: 48px; border: 0; background: transparent; border-radius: 7px; text-align: left; color: #445770; padding: 0 10px; font-weight: 600; cursor: pointer; }
.kcg-step.active { background: #efefff; color: #514ee9; box-shadow: inset 4px 0 0 #625cff; }
.kcg-step-no { display: inline-grid; place-items: center; width: 24px; height: 24px; margin-right: 9px; border-radius: 50%; background: #f0f1ff; color: #615cf4; font-size: 12px; }
.kcg-form-body { min-width: 0; min-height: 0; }
.kcg-form-nav { max-height: calc(100vh - 220px); overflow-y: auto; }
.kcg-card { background: #fff; border: 1px solid #dfe7f1; border-radius: 10px; overflow: hidden; margin-bottom: 14px; }
.kcg-card-head { min-height: 52px; padding: 0 18px; display: flex; align-items: center; border-bottom: 1px solid #edf2f7; font-size: 17px; font-weight: 800; background: linear-gradient(90deg, #fff, #f8fbff); }
.kcg-card-head small { margin-left: auto; color: #8d9bae; font-size: 12px; font-weight: 500; }
.kcg-section-title { min-height: 44px; padding: 0 14px; display: flex; align-items: center; gap: 12px; background: #f4f7fb; font-size: 15px; font-weight: 700; }
.kcg-hint, .kcg-note { color: #2877d9; font-size: 12px; font-weight: 500; }
.kcg-grid { display: grid; grid-template-columns: repeat(2, minmax(0, 1fr)); gap: 16px 26px; padding: 18px; }
.kcg-grid.inner { padding: 0; }
/* 附件分类：营业执照 / 公司介绍 / 资质与其他资料，三栏横排 */
.kcg-grid.attach { grid-template-columns: repeat(3, minmax(0, 1fr)); gap: 16px 20px; }
.kcg-field { display: grid; grid-template-columns: 200px 1fr; align-items: center; min-width: 0; }
.kcg-field.full { grid-column: 1 / -1; }
.kcg-field.top { align-items: start; }
.kcg-field.col { display: block; }
.kcg-field.col > label { display: block; text-align: left; padding: 0 0 7px; }
.kcg-field > label { text-align: right; padding-right: 12px; color: #31455f; font-weight: 600; font-size: 13px; white-space: nowrap; }
.kcg-field .req { color: #ea5455; margin-right: 2px; }
.kcg-field-ctrl { min-width: 0; display: flex; flex-direction: column; gap: 6px; }
.kcg-name-hint { font-size: 12px; color: #8d9bae; }
.kcg-dup-tip {
  padding: 8px 10px; border-radius: 8px; font-size: 12px; line-height: 1.6;
  color: #8a5a00; background: #fff8e6; border: 1px solid #ffe1a3;
}
.kcg-dup-tip b { color: #2f2b3d; }
.kcg-grid.attach :deep(.file-uploader-drop.uploader-drop),
.kcg-grid.attach :deep(.file-upload-wrapper) { width: 100%; }
.kcg-dynamic { grid-column: 1 / -1; border: 1px solid #d8e7fb; background: #f8fbff; border-radius: 8px; padding: 13px 14px; }
.kcg-dynamic-head { display: flex; align-items: center; margin-bottom: 12px; font-weight: 800; color: #304865; }
.kcg-dynamic-note { margin-left: auto; color: #2877d9; font-size: 12px; font-weight: 500; }
.kcg-info-strip { margin: 14px 18px 0; background: #eaf4ff; color: #216ac2; border: 1px solid #d3e8ff; border-radius: 7px; padding: 10px 12px; font-size: 12px; }
.kcg-table-wrap { padding: 0 18px 18px; }
.kcg-add { color: #1677ff; cursor: pointer; font-size: 13px; font-weight: 600; }
.kcg-danger { color: #ea5455; cursor: pointer; }
.kcg-tag { display: inline-flex; padding: 3px 9px; border-radius: 6px; font-size: 12px; font-weight: 700; }
.kcg-tag.ok { background: #e9f8ee; color: #157f48; }
.kcg-tag.warn { background: #fff0dd; color: #ae5b00; }
.kcg-form-footer { position: sticky; bottom: 0; z-index: 10; height: 66px; background: rgba(255, 255, 255, 0.96); border: 1px solid #dfe7f1; border-radius: 9px; display: flex; align-items: center; justify-content: flex-end; gap: 9px; padding: 0 16px; }
.kcg-footer-info { margin-right: auto; color: #7a8ba0; font-size: 12px; }
</style>

