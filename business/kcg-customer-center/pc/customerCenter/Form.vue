<script lang="ts" setup>
import { computed, onMounted, reactive, ref, watch } from 'vue';
import dayjs from 'dayjs';
import { useMessage } from '@kingcmaioa/hooks';
import { BasicPopup, usePopupInner } from '@kingcmaioa/ui/popup';
import { create, getInfo, update } from '#/api/kcg/customerCenter';
import VxSelect from './VxSelect.vue';
import VxDatePicker from './VxDatePicker.vue';
import {
  ACCOUNT_TYPE_OPTIONS,
  BIZ_REGION_OPTIONS,
  BUSINESS_TYPE_OPTIONS,
  COOP_YEARS_OPTIONS,
  CREDIT_PER_STORE_USD,
  CUSTOMER_SOURCE_OPTIONS,
  CUSTOMER_STATUS_OPTIONS,
  EMPLOYEE_OPTIONS,
  FORM_TAB_HINTS,
  FORM_TABS,
  KCG_DICT_CODES,
  OWNER_TYPE_OPTIONS,
  OWNERSHIP_TYPE_OPTIONS,
  PAYMENT_TERM_OPTIONS,
  RECV_METHOD_OPTIONS,
  SETTLE_METHOD_OPTIONS,
  TAX_EXEMPT_OPTIONS,
  US_STATE_OPTIONS,
  YEARS_OPTIONS,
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
const formRef = ref();
const activeTab = ref('profile');
const loadingDetail = ref(false);
const showBankNo = ref(false);
const showSsn = ref(false);

const tableOwner = ref<Recordable[]>([]);
const tableTradeRef = ref<Recordable[]>([]);
/** 门店改在门店管理中按客户新建；此处仅回传已有子表以免编辑时被清空 */
const tableStore = ref<Recordable[]>([]);

const attBusinessLicense = ref<any[]>([]);
const attFederalTaxId = ref<any[]>([]);
const attResaleCert = ref<any[]>([]);
const attTaxExempt = ref<any[]>([]);
const attBankCert = ref<any[]>([]);
const attOther = ref<any[]>([]);
const eSignatureList = ref<any[]>([]);
const pgDocumentList = ref<any[]>([]);

const customerSourceOptions = ref<DictOption[]>(withStyleFallback(CUSTOMER_SOURCE_OPTIONS));
const bizRegionOptions = ref<DictOption[]>(withStyleFallback(BIZ_REGION_OPTIONS));
const businessTypeOptions = ref<DictOption[]>(withStyleFallback(BUSINESS_TYPE_OPTIONS));
const ownershipTypeOptions = ref<DictOption[]>(withStyleFallback(OWNERSHIP_TYPE_OPTIONS));
const usStateOptions = ref<DictOption[]>(withStyleFallback(US_STATE_OPTIONS));
const yearsOptions = ref<DictOption[]>(withStyleFallback(YEARS_OPTIONS));
const employeeOptions = ref<DictOption[]>(withStyleFallback(EMPLOYEE_OPTIONS));
const invoiceRecvOptions = ref<DictOption[]>(withStyleFallback(RECV_METHOD_OPTIONS));
const statementRecvOptions = ref<DictOption[]>(withStyleFallback(RECV_METHOD_OPTIONS));
const ownerTypeOptions = ref<DictOption[]>(withStyleFallback(OWNER_TYPE_OPTIONS));
const coopYearsOptions = ref<DictOption[]>(withStyleFallback(COOP_YEARS_OPTIONS));
const accountTypeOptions = ref<DictOption[]>(withStyleFallback(ACCOUNT_TYPE_OPTIONS));
const settleMethodOptions = ref<DictOption[]>(withStyleFallback(SETTLE_METHOD_OPTIONS));
const paymentTermOptions = ref<DictOption[]>(withStyleFallback(PAYMENT_TERM_OPTIONS));
const taxExemptOptions = ref<DictOption[]>(withStyleFallback(TAX_EXEMPT_OPTIONS));
const customerStatusOptions = ref<DictOption[]>(withStyleFallback(CUSTOMER_STATUS_OPTIONS));

const form = reactive<Recordable>({
  id: undefined,
  applyNo: undefined,
  smCompanyId: undefined,
  applyDate: dayjs().format('YYYY-MM-DD'),
  customerSource: undefined,
  bizRegion: undefined,
  salesOwner: undefined,
  salesOwnerName: undefined,
  legalName: undefined,
  dbaName: undefined,
  federalTaxId: undefined,
  businessType: undefined,
  ownershipType: undefined,
  regState: undefined,
  foundDate: undefined,
  companyPhone: undefined,
  fax: undefined,
  companyEmail: undefined,
  yearsInBusiness: undefined,
  employeeCount: undefined,
  leasedPremises: 0,
  monthlyRent: undefined,
  regStreet: undefined,
  regCity: undefined,
  regStateAddr: undefined,
  regZip: undefined,
  shipSameAsReg: 0,
  shipStreet: undefined,
  shipCity: undefined,
  shipState: undefined,
  shipZip: undefined,
  apName: undefined,
  apTitle: undefined,
  apPhone: undefined,
  apFax: undefined,
  apEmail: undefined,
  invoiceRecvMethod: undefined,
  statementRecvMethod: undefined,
  bankName: undefined,
  bankBranch: undefined,
  bankContact: undefined,
  bankPhone: undefined,
  accountType: undefined,
  bankAccountNo: undefined,
  settleMethod: undefined,
  applyCreditLimit: undefined,
  applyPaymentTerm: undefined,
  estMonthlyPurchase: undefined,
  creditRemark: undefined,
  taxExempt: undefined,
  resaleCertNo: undefined,
  taxEffectiveDate: undefined,
  taxExpireDate: undefined,
  authRepName: undefined,
  authRepTitle: undefined,
  eSignature: undefined,
  signDate: undefined,
  needPersonalGuarantee: 0,
  guarantorName: undefined,
  guarantorSsn: undefined,
  pgDocument: undefined,
  attBusinessLicense: undefined,
  attFederalTaxId: undefined,
  attResaleCert: undefined,
  attTaxExempt: undefined,
  attBankCert: undefined,
  attOther: undefined,
  customerStatus: 'pending',
  disabledMark: 0,
});

const rules: Recordable = {
  // 客户资料和所属公司均可后续补充
};

const title = computed(() => (isEdit.value ? '编辑客户' : '新增客户'));

/** 授信按门店数：$5,000 × 关联门店（至少按 1 家估算） */
const storeCountForCredit = computed(() => Math.max(tableStore.value?.length || 0, 1));
const suggestedCredit = computed(() => storeCountForCredit.value * CREDIT_PER_STORE_USD);
function applySuggestedCredit() {
  form.applyCreditLimit = suggestedCredit.value;
}

function toJson(list: any[]) {
  return list?.length ? JSON.stringify(list) : undefined;
}

function resetForm() {
  Object.keys(form).forEach((k) => {
    form[k] = undefined;
  });
  form.applyDate = dayjs().format('YYYY-MM-DD');
  form.customerStatus = undefined;
  form.disabledMark = 0;
  form.leasedPremises = 0;
  form.shipSameAsReg = 0;
  form.needPersonalGuarantee = 0;
  tableOwner.value = [];
  tableTradeRef.value = [];
  tableStore.value = [];
  attBusinessLicense.value = [];
  attFederalTaxId.value = [];
  attResaleCert.value = [];
  attTaxExempt.value = [];
  attBankCert.value = [];
  attOther.value = [];
  eSignatureList.value = [];
  pgDocumentList.value = [];
  showBankNo.value = false;
  showSsn.value = false;
  activeTab.value = 'profile';
}

function addOwner() {
  tableOwner.value.push({ ownerType: 'owner', name: undefined, title: undefined, phone: undefined, email: undefined, address: undefined });
}
function removeOwner(i: number) {
  tableOwner.value.splice(i, 1);
}
function addTradeRef() {
  tableTradeRef.value.push({ companyName: undefined, contactName: undefined, phone: undefined, email: undefined, coopYears: undefined });
}
function removeTradeRef(i: number) {
  tableTradeRef.value.splice(i, 1);
}

function syncShipFromReg() {
  if (Number(form.shipSameAsReg) === 1) {
    form.shipStreet = form.regStreet;
    form.shipCity = form.regCity;
    form.shipState = form.regStateAddr;
    form.shipZip = form.regZip;
  }
}

watch(
  () => [form.shipSameAsReg, form.regStreet, form.regCity, form.regStateAddr, form.regZip],
  () => syncShipFromReg(),
);

function onSalesChange(_ids: any, data: any) {
  form.salesOwnerName = data?.fullName || data?.realName || data?.name || form.salesOwnerName;
}
function onSalesLabelChange(text: string) {
  if (text) form.salesOwnerName = text;
}

function assignAttach(info: Recordable) {
  attBusinessLicense.value = parseJsonList(info.attBusinessLicense);
  attFederalTaxId.value = parseJsonList(info.attFederalTaxId);
  attResaleCert.value = parseJsonList(info.attResaleCert);
  attTaxExempt.value = parseJsonList(info.attTaxExempt);
  attBankCert.value = parseJsonList(info.attBankCert);
  attOther.value = parseJsonList(info.attOther);
  eSignatureList.value = parseJsonList(info.eSignature);
  pgDocumentList.value = parseJsonList(info.pgDocument);
}

const [registerPopup, { closePopup, changeLoading, changeOkLoading }] = usePopupInner(async (data) => {
  resetForm();
  isEdit.value = !!data?.id;
  const openTab = String(data?.tab || '').trim();
  if (openTab && FORM_TABS.some((t) => t.key === openTab)) {
    activeTab.value = openTab;
  }
  if (!data?.id) return;
  loadingDetail.value = true;
  try {
    const res = await getInfo(data.id);
    const info = res?.data || res || {};
    Object.keys(form).forEach((k) => {
      if (info[k] !== undefined) form[k] = info[k];
    });
    form.id = info.id || data.id;
    if (form.applyDate) form.applyDate = dayjs(form.applyDate).format('YYYY-MM-DD');
    if (form.foundDate) form.foundDate = dayjs(form.foundDate).format('YYYY-MM-DD');
    if (form.taxEffectiveDate) form.taxEffectiveDate = dayjs(form.taxEffectiveDate).format('YYYY-MM-DD');
    if (form.taxExpireDate) form.taxExpireDate = dayjs(form.taxExpireDate).format('YYYY-MM-DD');
    if (form.signDate) form.signDate = dayjs(form.signDate).format('YYYY-MM-DD');
    tableOwner.value = Array.isArray(info.tableOwner) ? info.tableOwner : [];
    tableTradeRef.value = Array.isArray(info.tableTradeRef) ? info.tableTradeRef : [];
    // 保留已有门店子表，避免编辑保存时被后端清空；表单内不再编辑门店
    tableStore.value = Array.isArray(info.tableStore) ? info.tableStore : [];
    assignAttach(info);
    // 载入后若未填额度，按门店数自动建议 $5,000/店
    if (form.applyCreditLimit == null || form.applyCreditLimit === '') {
      form.applyCreditLimit = suggestedCredit.value;
    }
  } finally {
    loadingDetail.value = false;
  }
});

async function loadDicts() {
  await Promise.all([
    loadDictOptions(KCG_DICT_CODES.customerSource, CUSTOMER_SOURCE_OPTIONS).then((d) => { customerSourceOptions.value = d; }),
    loadDictOptions(KCG_DICT_CODES.bizRegion, BIZ_REGION_OPTIONS).then((d) => { bizRegionOptions.value = d; }),
    loadDictOptions(KCG_DICT_CODES.businessType, BUSINESS_TYPE_OPTIONS).then((d) => { businessTypeOptions.value = d; }),
    loadDictOptions(KCG_DICT_CODES.ownershipType, OWNERSHIP_TYPE_OPTIONS).then((d) => { ownershipTypeOptions.value = d; }),
    loadDictOptions(KCG_DICT_CODES.usState, US_STATE_OPTIONS).then((d) => { usStateOptions.value = d; }),
    loadDictOptions(KCG_DICT_CODES.yearsInBusiness, YEARS_OPTIONS).then((d) => { yearsOptions.value = d; }),
    loadDictOptions(KCG_DICT_CODES.employeeCount, EMPLOYEE_OPTIONS).then((d) => { employeeOptions.value = d; }),
    loadDictOptions(KCG_DICT_CODES.invoiceRecvMethod, RECV_METHOD_OPTIONS).then((d) => { invoiceRecvOptions.value = d; }),
    loadDictOptions(KCG_DICT_CODES.statementRecvMethod, RECV_METHOD_OPTIONS).then((d) => { statementRecvOptions.value = d; }),
    loadDictOptions(KCG_DICT_CODES.ownerType, OWNER_TYPE_OPTIONS).then((d) => { ownerTypeOptions.value = d; }),
    loadDictOptions(KCG_DICT_CODES.coopYears, COOP_YEARS_OPTIONS).then((d) => { coopYearsOptions.value = d; }),
    loadDictOptions(KCG_DICT_CODES.bankAccountType, ACCOUNT_TYPE_OPTIONS).then((d) => { accountTypeOptions.value = d; }),
    loadDictOptions(KCG_DICT_CODES.settleMethod, SETTLE_METHOD_OPTIONS).then((d) => { settleMethodOptions.value = d; }),
    loadDictOptions(KCG_DICT_CODES.paymentTerm, PAYMENT_TERM_OPTIONS).then((d) => { paymentTermOptions.value = d; }),
    loadDictOptions(KCG_DICT_CODES.taxExempt, TAX_EXEMPT_OPTIONS).then((d) => { taxExemptOptions.value = d; }),
    loadDictOptions(KCG_DICT_CODES.customerStatus, CUSTOMER_STATUS_OPTIONS).then((d) => { customerStatusOptions.value = d; }),
  ]);
}

async function handleSubmit() {
  try {
    await formRef.value?.validate();
  } catch {
    createMessage.warning('请完善必填项');
    return;
  }

  // 客户名称：法律名称或 DBA 至少填一个（手填公司主体，不关联客户公司/门店）
  if (!form.legalName && !form.dbaName) {
    createMessage.warning('请填写客户名称');
    activeTab.value = 'profile';
    return;
  }
  if (!form.legalName) form.legalName = form.dbaName;
  if (!form.dbaName) form.dbaName = form.legalName;

  const payload = {
    ...form,
    // 新建不传公司；编辑保留已有 smCompanyId，后端无壳时自动建壳
    smCompanyId: isEdit.value ? form.smCompanyId : undefined,
    leasedPremises: Number(form.leasedPremises) ? 1 : 0,
    shipSameAsReg: Number(form.shipSameAsReg) ? 1 : 0,
    needPersonalGuarantee: Number(form.needPersonalGuarantee) ? 1 : 0,
    eSignature: toJson(eSignatureList.value),
    pgDocument: toJson(pgDocumentList.value),
    attBusinessLicense: toJson(attBusinessLicense.value),
    attFederalTaxId: toJson(attFederalTaxId.value),
    attResaleCert: toJson(attResaleCert.value),
    attTaxExempt: toJson(attTaxExempt.value),
    attBankCert: toJson(attBankCert.value),
    attOther: toJson(attOther.value),
    tableOwner: tableOwner.value.filter((r) => r?.name),
    tableTradeRef: tableTradeRef.value.filter((r) => r?.companyName),
    tableStore: (tableStore.value || [])
      .filter((r) => r?.storeName)
      .map((r) => ({
        ...r,
        billToSameAsReg: Number(r.billToSameAsReg) ? 1 : 0,
        shipToSameAsShip: Number(r.shipToSameAsShip) ? 1 : 0,
      })),
  };
  changeOkLoading(true);
  changeLoading(true);
  try {
    if (isEdit.value && form.id) {
      await update(payload);
      createMessage.success('保存成功');
    } else {
      await create(payload);
      createMessage.success('创建成功');
    }
    closePopup();
    emit('reload');
  } catch (e: any) {
    createMessage.error(e?.message || '保存失败');
  } finally {
    changeOkLoading(false);
    changeLoading(false);
  }
}

onMounted(() => {
  loadDicts();
});
</script>

<template>
  <BasicPopup
    class="full-popup vx-product-popup"
    v-bind="$attrs"
    @register="registerPopup"
    @open-change="onPopupOpenChange"
    :title="title"
    show-ok-btn
    ok-text="保存"
    destroy-on-close
    @ok="handleSubmit"
  >
    <div class="vx-form-shell">
      <div class="vx-form-body">
        <aside class="vx-form-nav">
          <div class="vx-nav-title">表单分区</div>
          <button
            v-for="(tab, idx) in FORM_TABS"
            :key="tab.key"
            type="button"
            class="vx-nav-item"
            :class="{ active: activeTab === tab.key }"
            @click="activeTab = tab.key"
          >
            <span class="vx-nav-idx">{{ idx + 1 }}</span>
            <span class="vx-nav-label">{{ tab.label }}</span>
          </button>
        </aside>

        <div class="vx-form-panel" v-loading="loadingDetail">
          <a-form ref="formRef" :model="form" :rules="rules" layout="horizontal" class="vx-form" :colon="false" :label-col="{ style: { width: '152px' } }">
            <!-- 客户资料：录入客户只需这一页 -->
            <div v-show="activeTab === 'profile'" class="vx-panel-block">
              <div class="vx-panel-head">
                <span class="vx-panel-bar" />
                <span>客户资料</span>
                <span class="vx-panel-hint">{{ FORM_TAB_HINTS.profile }}</span>
              </div>
              <a-row :gutter="[16, 0]">
                <a-col :span="12">
                  <a-form-item label="客户名称" name="legalName">
                    <a-input v-model:value="form.legalName" placeholder="公司/客户名称" />
                  </a-form-item>
                </a-col>
                <a-col :span="12">
                  <a-form-item label="经营名称(DBA)" name="dbaName">
                    <a-input v-model:value="form.dbaName" placeholder="对外经营名称，可不填" />
                  </a-form-item>
                </a-col>
                <a-col :span="12">
                  <a-form-item label="联系电话" name="companyPhone">
                    <a-input v-model:value="form.companyPhone" placeholder="请输入" />
                  </a-form-item>
                </a-col>
                <a-col :span="12">
                  <a-form-item label="联系邮箱" name="companyEmail">
                    <a-input v-model:value="form.companyEmail" placeholder="请输入" />
                  </a-form-item>
                </a-col>
                <a-col :span="12">
                  <a-form-item label="客户来源" name="customerSource">
                    <VxSelect v-model="form.customerSource" :options="customerSourceOptions" placeholder="请选择" allow-clear />
                  </a-form-item>
                </a-col>
                <a-col :span="12">
                  <a-form-item label="所属区域" name="bizRegion">
                    <VxSelect v-model="form.bizRegion" :options="bizRegionOptions" placeholder="请选择" allow-clear />
                  </a-form-item>
                </a-col>
                <a-col :span="12">
                  <a-form-item label="负责销售" name="salesOwner">
                    <kingcmaioa-user-select
                      v-model:value="form.salesOwner"
                      placeholder="请选择负责销售"
                      allow-clear
                      @change="onSalesChange"
                      @label-change="onSalesLabelChange"
                    />
                  </a-form-item>
                </a-col>
                <a-col :span="12">
                  <a-form-item label="客户状态" name="customerStatus">
                    <VxSelect v-model="form.customerStatus" :options="customerStatusOptions" placeholder="不选则按填写内容自动判定" allow-clear />
                  </a-form-item>
                </a-col>
                <a-col :span="24">
                  <a-form-item label="注册地址">
                    <a-input v-model:value="form.regStreet" placeholder="Street" />
                  </a-form-item>
                </a-col>
                <a-col :span="8">
                  <a-form-item label="城市" :label-col="{ style: { width: '60px' } }">
                    <a-input v-model:value="form.regCity" placeholder="City" />
                  </a-form-item>
                </a-col>
                <a-col :span="8">
                  <a-form-item label="州" :label-col="{ style: { width: '40px' } }">
                    <VxSelect v-model="form.regStateAddr" :options="usStateOptions" placeholder="State" allow-clear />
                  </a-form-item>
                </a-col>
                <a-col :span="8">
                  <a-form-item label="邮编" :label-col="{ style: { width: '60px' } }">
                    <a-input v-model:value="form.regZip" placeholder="ZIP" />
                  </a-form-item>
                </a-col>
                <a-col :span="24">
                  <a-form-item label="备注">
                    <a-textarea v-model:value="form.creditRemark" :rows="2" :maxlength="500" show-count placeholder="可选，记录客户相关说明" />
                  </a-form-item>
                </a-col>
              </a-row>
            </div>

            <!-- 申请信息 -->
            <div v-show="activeTab === 'apply'" class="vx-panel-block">
              <div class="vx-panel-head">
                <span class="vx-panel-bar" />
                <span>申请信息</span>
                <span class="vx-panel-hint">{{ FORM_TAB_HINTS.apply }}</span>
              </div>
              <a-row :gutter="[16, 0]">
                <a-col :span="12">
                  <a-form-item label="申请编号">
                    <a-input :value="form.applyNo || '系统自动生成'" disabled />
                  </a-form-item>
                </a-col>
                <a-col :span="12">
                  <a-form-item label="申请日期" name="applyDate">
                    <VxDatePicker v-model="form.applyDate" placeholder="请选择" />
                  </a-form-item>
                </a-col>
                <a-col :span="12">
                  <a-form-item label="客户来源" name="customerSource">
                    <VxSelect v-model="form.customerSource" :options="customerSourceOptions" placeholder="请选择" />
                  </a-form-item>
                </a-col>
                <a-col :span="12">
                  <a-form-item label="所属区域" name="bizRegion">
                    <VxSelect v-model="form.bizRegion" :options="bizRegionOptions" placeholder="请选择" />
                  </a-form-item>
                </a-col>
                <a-col :span="12">
                  <a-form-item label="负责销售" name="salesOwner">
                    <kingcmaioa-user-select
                      v-model:value="form.salesOwner"
                      placeholder="请选择负责销售"
                      allow-clear
                      @change="onSalesChange"
                      @label-change="onSalesLabelChange"
                    />
                  </a-form-item>
                </a-col>
                <a-col :span="12">
                  <a-form-item label="客户状态" name="customerStatus">
                    <VxSelect v-model="form.customerStatus" :options="customerStatusOptions" placeholder="请选择" />
                  </a-form-item>
                </a-col>
              </a-row>
            </div>

            <!-- 企业与地址 -->
            <div v-show="activeTab === 'business'" class="vx-panel-block">
              <div class="vx-panel-head">
                <span class="vx-panel-bar" />
                <span>企业与地址信息</span>
                <span class="vx-panel-hint">{{ FORM_TAB_HINTS.business }}</span>
              </div>
              <a-row :gutter="[16, 0]">
                <a-col :span="12">
                  <a-form-item label="法律公司名称" name="legalName">
                    <a-input v-model:value="form.legalName" placeholder="Legal Business Name" />
                  </a-form-item>
                </a-col>
                <a-col :span="12">
                  <a-form-item label="DBA经营名称" name="dbaName">
                    <a-input v-model:value="form.dbaName" placeholder="DBA Name" />
                  </a-form-item>
                </a-col>
                <a-col :span="12">
                  <a-form-item label="Federal Tax ID / EIN" name="federalTaxId">
                    <a-input v-model:value="form.federalTaxId" placeholder="请输入EIN" />
                  </a-form-item>
                </a-col>
                <a-col :span="12">
                  <a-form-item label="企业类型" name="businessType">
                    <VxSelect v-model="form.businessType" :options="businessTypeOptions" placeholder="请选择" />
                  </a-form-item>
                </a-col>
                <a-col :span="12">
                  <a-form-item label="所有权类型" name="ownershipType">
                    <VxSelect v-model="form.ownershipType" :options="ownershipTypeOptions" placeholder="请选择" />
                  </a-form-item>
                </a-col>
                <a-col :span="12">
                  <a-form-item label="注册州" name="regState">
                    <VxSelect v-model="form.regState" :options="usStateOptions" placeholder="请选择" />
                  </a-form-item>
                </a-col>
                <a-col :span="12">
                  <a-form-item label="成立日期" name="foundDate">
                    <VxDatePicker v-model="form.foundDate" placeholder="请选择" />
                  </a-form-item>
                </a-col>
                <a-col :span="12">
                  <a-form-item label="公司电话" name="companyPhone">
                    <a-input v-model:value="form.companyPhone" placeholder="请输入" />
                  </a-form-item>
                </a-col>
                <a-col :span="12">
                  <a-form-item label="传真" name="fax">
                    <a-input v-model:value="form.fax" placeholder="请输入" />
                  </a-form-item>
                </a-col>
                <a-col :span="12">
                  <a-form-item label="公司邮箱" name="companyEmail">
                    <a-input v-model:value="form.companyEmail" placeholder="请输入" />
                  </a-form-item>
                </a-col>
                <a-col :span="12">
                  <a-form-item label="经营年限" name="yearsInBusiness">
                    <VxSelect v-model="form.yearsInBusiness" :options="yearsOptions" placeholder="请选择" />
                  </a-form-item>
                </a-col>
                <a-col :span="12">
                  <a-form-item label="员工人数" name="employeeCount">
                    <VxSelect v-model="form.employeeCount" :options="employeeOptions" placeholder="请选择" />
                  </a-form-item>
                </a-col>
                <a-col :span="12">
                  <a-form-item label="经营场所为租赁">
                    <a-checkbox :checked="Number(form.leasedPremises) === 1" @change="(e: any) => (form.leasedPremises = e.target.checked ? 1 : 0)">
                      是
                    </a-checkbox>
                  </a-form-item>
                </a-col>
                <a-col :span="12">
                  <a-form-item label="月租金" name="monthlyRent">
                    <a-input-number v-model:value="form.monthlyRent" :min="0" :precision="2" style="width: 100%" addon-before="$" placeholder="请输入" />
                  </a-form-item>
                </a-col>
              </a-row>

              <div class="vx-sub-title">注册地址 Registered Address</div>
              <a-row :gutter="[16, 0]">
                <a-col :span="12">
                  <a-form-item label="Street" name="regStreet">
                    <a-input v-model:value="form.regStreet" placeholder="Street" />
                  </a-form-item>
                </a-col>
                <a-col :span="12">
                  <a-form-item label="City" name="regCity">
                    <a-input v-model:value="form.regCity" placeholder="City" />
                  </a-form-item>
                </a-col>
                <a-col :span="12">
                  <a-form-item label="State" name="regStateAddr">
                    <VxSelect v-model="form.regStateAddr" :options="usStateOptions" placeholder="State" />
                  </a-form-item>
                </a-col>
                <a-col :span="12">
                  <a-form-item label="ZIP" name="regZip">
                    <a-input v-model:value="form.regZip" placeholder="ZIP" />
                  </a-form-item>
                </a-col>
              </a-row>

              <div class="vx-sub-title">
                收货地址 Shipping Address
                <a-checkbox
                  class="vx-inline-check"
                  :checked="Number(form.shipSameAsReg) === 1"
                  @change="(e: any) => (form.shipSameAsReg = e.target.checked ? 1 : 0)"
                >
                  与注册地址一致
                </a-checkbox>
              </div>
              <a-row :gutter="[16, 0]">
                <a-col :span="12">
                  <a-form-item label="Street">
                    <a-input v-model:value="form.shipStreet" placeholder="Street" :disabled="Number(form.shipSameAsReg) === 1" />
                  </a-form-item>
                </a-col>
                <a-col :span="12">
                  <a-form-item label="City">
                    <a-input v-model:value="form.shipCity" placeholder="City" :disabled="Number(form.shipSameAsReg) === 1" />
                  </a-form-item>
                </a-col>
                <a-col :span="12">
                  <a-form-item label="State">
                    <VxSelect v-model="form.shipState" :options="usStateOptions" placeholder="State" :disabled="Number(form.shipSameAsReg) === 1" />
                  </a-form-item>
                </a-col>
                <a-col :span="12">
                  <a-form-item label="ZIP">
                    <a-input v-model:value="form.shipZip" placeholder="ZIP" :disabled="Number(form.shipSameAsReg) === 1" />
                  </a-form-item>
                </a-col>
              </a-row>
            </div>

            <!-- AP -->
            <div v-show="activeTab === 'ap'" class="vx-panel-block">
              <div class="vx-panel-head">
                <span class="vx-panel-bar" />
                <span>财务联系人 Accounts Payable</span>
                <span class="vx-panel-hint">{{ FORM_TAB_HINTS.ap }}</span>
              </div>
              <a-row :gutter="[16, 0]">
                <a-col :span="12">
                  <a-form-item label="AP联系人姓名" name="apName">
                    <a-input v-model:value="form.apName" placeholder="请输入" />
                  </a-form-item>
                </a-col>
                <a-col :span="12">
                  <a-form-item label="部门/职位" name="apTitle">
                    <a-input v-model:value="form.apTitle" placeholder="请输入" />
                  </a-form-item>
                </a-col>
                <a-col :span="12">
                  <a-form-item label="电话" name="apPhone">
                    <a-input v-model:value="form.apPhone" placeholder="请输入" />
                  </a-form-item>
                </a-col>
                <a-col :span="12">
                  <a-form-item label="传真" name="apFax">
                    <a-input v-model:value="form.apFax" placeholder="请输入" />
                  </a-form-item>
                </a-col>
                <a-col :span="12">
                  <a-form-item label="邮箱" name="apEmail">
                    <a-input v-model:value="form.apEmail" placeholder="请输入" />
                  </a-form-item>
                </a-col>
                <a-col :span="12">
                  <a-form-item label="Invoice接收方式" name="invoiceRecvMethod">
                    <VxSelect v-model="form.invoiceRecvMethod" :options="invoiceRecvOptions" placeholder="请选择" allow-clear />
                  </a-form-item>
                </a-col>
                <a-col :span="12">
                  <a-form-item label="Statement接收方式" name="statementRecvMethod">
                    <VxSelect v-model="form.statementRecvMethod" :options="statementRecvOptions" placeholder="请选择" allow-clear />
                  </a-form-item>
                </a-col>
              </a-row>
            </div>

            <!-- 负责人与贸易参考 -->
            <div v-show="activeTab === 'owner'" class="vx-panel-block">
              <div class="vx-panel-head">
                <span class="vx-panel-bar" />
                <span>负责人信息</span>
                <span class="vx-panel-hint">{{ FORM_TAB_HINTS.owner }}</span>
              </div>
              <a-table :data-source="tableOwner" :pagination="false" size="small" :row-key="(_r: any, i: number) => `o-${i}`">
                <a-table-column title="类型" width="120">
                  <template #default="{ record }">
                    <VxSelect v-model="record.ownerType" :options="ownerTypeOptions" placeholder="类型" />
                  </template>
                </a-table-column>
                <a-table-column title="姓名" width="120">
                  <template #default="{ record }"><a-input v-model:value="record.name" placeholder="姓名" /></template>
                </a-table-column>
                <a-table-column title="职位" width="120">
                  <template #default="{ record }"><a-input v-model:value="record.title" placeholder="职位" /></template>
                </a-table-column>
                <a-table-column title="电话" width="130">
                  <template #default="{ record }"><a-input v-model:value="record.phone" placeholder="电话" /></template>
                </a-table-column>
                <a-table-column title="邮箱" width="160">
                  <template #default="{ record }"><a-input v-model:value="record.email" placeholder="邮箱" /></template>
                </a-table-column>
                <a-table-column title="地址">
                  <template #default="{ record }"><a-input v-model:value="record.address" placeholder="地址" /></template>
                </a-table-column>
                <a-table-column title="操作" width="70" fixed="right">
                  <template #default="{ index }">
                    <a class="vx-link danger" @click="removeOwner(index)">删除</a>
                  </template>
                </a-table-column>
              </a-table>
              <a class="vx-add-row" @click="addOwner">+ 添加负责人</a>

              <div class="vx-panel-head" style="margin-top: 20px">
                <span class="vx-panel-bar" />
                <span>贸易参考</span>
              </div>
              <a-table :data-source="tableTradeRef" :pagination="false" size="small" :row-key="(_r: any, i: number) => i">
                <a-table-column title="公司名称" width="180">
                  <template #default="{ record }"><a-input v-model:value="record.companyName" placeholder="公司名称" /></template>
                </a-table-column>
                <a-table-column title="联系人" width="120">
                  <template #default="{ record }"><a-input v-model:value="record.contactName" placeholder="联系人" /></template>
                </a-table-column>
                <a-table-column title="电话" width="130">
                  <template #default="{ record }"><a-input v-model:value="record.phone" placeholder="电话" /></template>
                </a-table-column>
                <a-table-column title="邮箱" width="160">
                  <template #default="{ record }"><a-input v-model:value="record.email" placeholder="邮箱" /></template>
                </a-table-column>
                <a-table-column title="合作年限" width="140">
                  <template #default="{ record }">
                    <VxSelect v-model="record.coopYears" :options="coopYearsOptions" placeholder="请选择" allow-clear />
                  </template>
                </a-table-column>
                <a-table-column title="操作" width="70" fixed="right">
                  <template #default="{ index }">
                    <a class="vx-link danger" @click="removeTradeRef(index)">删除</a>
                  </template>
                </a-table-column>
              </a-table>
              <a class="vx-add-row" @click="addTradeRef">+ 添加贸易参考</a>
            </div>

            <!-- 银行与信用 -->
            <div v-show="activeTab === 'bank'" class="vx-panel-block">
              <div class="vx-panel-head">
                <span class="vx-panel-bar" />
                <span>银行信息</span>
                <span class="vx-panel-hint">{{ FORM_TAB_HINTS.bank }}</span>
              </div>
              <a-row :gutter="[16, 0]">
                <a-col :span="12">
                  <a-form-item label="银行名称" name="bankName">
                    <a-input v-model:value="form.bankName" placeholder="请输入" />
                  </a-form-item>
                </a-col>
                <a-col :span="12">
                  <a-form-item label="分行名称" name="bankBranch">
                    <a-input v-model:value="form.bankBranch" placeholder="请输入" />
                  </a-form-item>
                </a-col>
                <a-col :span="12">
                  <a-form-item label="银行联系人" name="bankContact">
                    <a-input v-model:value="form.bankContact" placeholder="请输入" />
                  </a-form-item>
                </a-col>
                <a-col :span="12">
                  <a-form-item label="银行电话" name="bankPhone">
                    <a-input v-model:value="form.bankPhone" placeholder="请输入" />
                  </a-form-item>
                </a-col>
                <a-col :span="12">
                  <a-form-item label="账户类型" name="accountType">
                    <VxSelect v-model="form.accountType" :options="accountTypeOptions" placeholder="请选择" allow-clear />
                  </a-form-item>
                </a-col>
                <a-col :span="12">
                  <a-form-item label="银行账号" name="bankAccountNo">
                    <a-input
                      v-model:value="form.bankAccountNo"
                      :type="showBankNo ? 'text' : 'password'"
                      placeholder="敏感信息，仅财务可见"
                      autocomplete="new-password"
                    >
                      <template #suffix>
                        <a class="vx-link" @click="showBankNo = !showBankNo">{{ showBankNo ? '隐藏' : '显示' }}</a>
                      </template>
                    </a-input>
                  </a-form-item>
                </a-col>
              </a-row>

              <div class="vx-panel-head" style="margin-top: 12px">
                <span class="vx-panel-bar" />
                <span>信用申请（公司开户授信）</span>
                <span class="vx-panel-hint">开户/授信挂在客户公司；额度默认 $5,000 × 门店数</span>
              </div>
              <a-row :gutter="[16, 0]">
                <a-col :span="24">
                  <a-form-item label="结算方式" name="settleMethod">
                    <a-radio-group v-model:value="form.settleMethod">
                      <a-radio v-for="o in settleMethodOptions" :key="o.value" :value="o.value">{{ o.label }}</a-radio>
                    </a-radio-group>
                  </a-form-item>
                </a-col>
                <a-col :span="12">
                  <a-form-item label="申请信用额度" name="applyCreditLimit">
                    <a-input-number v-model:value="form.applyCreditLimit" :min="0" :precision="2" style="width: 100%" addon-before="$" />
                    <div class="vx-credit-tip">
                      建议额度 ${{ suggestedCredit.toLocaleString() }}
                      （{{ storeCountForCredit }} 家门店 × $5,000）
                      <a class="vx-link" @click="applySuggestedCredit">一键填入</a>
                    </div>
                  </a-form-item>
                </a-col>
                <a-col :span="24">
                  <a-form-item label="申请账期" name="applyPaymentTerm">
                    <a-radio-group v-model:value="form.applyPaymentTerm">
                      <a-radio v-for="o in paymentTermOptions" :key="o.value" :value="o.value">{{ o.label }}</a-radio>
                    </a-radio-group>
                  </a-form-item>
                </a-col>
                <a-col :span="12">
                  <a-form-item label="预计月采购额" name="estMonthlyPurchase">
                    <a-input-number v-model:value="form.estMonthlyPurchase" :min="0" :precision="2" style="width: 100%" addon-before="$" />
                  </a-form-item>
                </a-col>
                <a-col :span="24">
                  <a-form-item label="信用申请备注" name="creditRemark">
                    <a-textarea v-model:value="form.creditRemark" :rows="3" :maxlength="500" show-count placeholder="请输入备注" />
                  </a-form-item>
                </a-col>
              </a-row>
            </div>

            <!-- 税务授权附件 -->
            <div v-show="activeTab === 'tax'" class="vx-panel-block">
              <div class="vx-panel-head">
                <span class="vx-panel-bar" />
                <span>税务信息</span>
                <span class="vx-panel-hint">{{ FORM_TAB_HINTS.tax }}</span>
              </div>
              <a-row :gutter="[16, 0]">
                <a-col :span="12">
                  <a-form-item label="是否免税" name="taxExempt">
                    <VxSelect v-model="form.taxExempt" :options="taxExemptOptions" placeholder="请选择" />
                  </a-form-item>
                </a-col>
                <a-col :span="12">
                  <a-form-item label="Resale Certificate编号" name="resaleCertNo">
                    <a-input v-model:value="form.resaleCertNo" placeholder="请输入" />
                  </a-form-item>
                </a-col>
                <a-col :span="12">
                  <a-form-item label="生效日期" name="taxEffectiveDate">
                    <VxDatePicker v-model="form.taxEffectiveDate" placeholder="请选择" />
                  </a-form-item>
                </a-col>
                <a-col :span="12">
                  <a-form-item label="失效日期" name="taxExpireDate">
                    <VxDatePicker v-model="form.taxExpireDate" placeholder="请选择" />
                  </a-form-item>
                </a-col>
              </a-row>

              <div class="vx-panel-head" style="margin-top: 12px">
                <span class="vx-panel-bar" />
                <span>授权信息</span>
              </div>
              <a-row :gutter="[16, 0]">
                <a-col :span="12">
                  <a-form-item label="授权代表姓名" name="authRepName">
                    <a-input v-model:value="form.authRepName" placeholder="请输入" />
                  </a-form-item>
                </a-col>
                <a-col :span="12">
                  <a-form-item label="职位" name="authRepTitle">
                    <a-input v-model:value="form.authRepTitle" placeholder="请输入" />
                  </a-form-item>
                </a-col>
                <a-col :span="12">
                  <a-form-item label="电子签名" class="vx-contract-attach">
                    <kingcmaioa-upload-file
                      v-model:value="eSignatureList"
                      show-type="dragger"
                      :limit="1"
                      accept="image/*,.pdf"
                      tip-text="拖拽或点击上传电子签名"
                    />
                  </a-form-item>
                </a-col>
                <a-col :span="12">
                  <a-form-item label="签署日期" name="signDate">
                    <VxDatePicker v-model="form.signDate" placeholder="请选择" />
                  </a-form-item>
                </a-col>
              </a-row>

              <div class="vx-panel-head" style="margin-top: 12px">
                <span class="vx-panel-bar" />
                <span>个人担保</span>
              </div>
              <a-row :gutter="[16, 0]">
                <a-col :span="12">
                  <a-form-item label="是否需要个人担保">
                    <a-switch :checked="Number(form.needPersonalGuarantee) === 1" @change="(v: boolean) => (form.needPersonalGuarantee = v ? 1 : 0)" />
                  </a-form-item>
                </a-col>
                <a-col :span="12">
                  <a-form-item label="担保人姓名">
                    <a-input v-model:value="form.guarantorName" placeholder="请输入" :disabled="!Number(form.needPersonalGuarantee)" />
                  </a-form-item>
                </a-col>
                <a-col :span="12">
                  <a-form-item label="SSN">
                    <a-input
                      v-model:value="form.guarantorSsn"
                      :type="showSsn ? 'text' : 'password'"
                      placeholder="敏感信息"
                      :disabled="!Number(form.needPersonalGuarantee)"
                      autocomplete="new-password"
                    >
                      <template #suffix>
                        <a class="vx-link" @click="showSsn = !showSsn">{{ showSsn ? '隐藏' : '显示' }}</a>
                      </template>
                    </a-input>
                  </a-form-item>
                </a-col>
                <a-col :span="12">
                  <a-form-item label="个人担保文件" class="vx-contract-attach">
                    <kingcmaioa-upload-file
                      v-model:value="pgDocumentList"
                      show-type="dragger"
                      :limit="3"
                      accept="image/*,.pdf"
                      tip-text="拖拽或点击上传担保文件"
                      :disabled="!Number(form.needPersonalGuarantee)"
                    />
                  </a-form-item>
                </a-col>
              </a-row>

              <div class="vx-panel-head" style="margin-top: 12px">
                <span class="vx-panel-bar" />
                <span>附件上传</span>
              </div>
              <div class="vx-attach-grid">
                <div class="vx-attach-card">
                  <div class="vx-attach-label">营业执照</div>
                  <kingcmaioa-upload-file
                    v-model:value="attBusinessLicense"
                    show-type="dragger"
                    :limit="3"
                    accept="image/*,.pdf"
                    tip-text="拖拽或点击上传"
                  />
                </div>
                <div class="vx-attach-card">
                  <div class="vx-attach-label">Federal Tax ID证明</div>
                  <kingcmaioa-upload-file
                    v-model:value="attFederalTaxId"
                    show-type="dragger"
                    :limit="3"
                    accept="image/*,.pdf"
                    tip-text="拖拽或点击上传"
                  />
                </div>
                <div class="vx-attach-card">
                  <div class="vx-attach-label">Resale Certificate</div>
                  <kingcmaioa-upload-file
                    v-model:value="attResaleCert"
                    show-type="dragger"
                    :limit="3"
                    accept="image/*,.pdf"
                    tip-text="拖拽或点击上传"
                  />
                </div>
                <div class="vx-attach-card">
                  <div class="vx-attach-label">Tax Exemption</div>
                  <kingcmaioa-upload-file
                    v-model:value="attTaxExempt"
                    show-type="dragger"
                    :limit="3"
                    accept="image/*,.pdf"
                    tip-text="拖拽或点击上传"
                  />
                </div>
                <div class="vx-attach-card">
                  <div class="vx-attach-label">银行证明</div>
                  <kingcmaioa-upload-file
                    v-model:value="attBankCert"
                    show-type="dragger"
                    :limit="3"
                    accept="image/*,.pdf"
                    tip-text="拖拽或点击上传"
                  />
                </div>
                <div class="vx-attach-card">
                  <div class="vx-attach-label">其他附件</div>
                  <kingcmaioa-upload-file
                    v-model:value="attOther"
                    show-type="dragger"
                    :limit="5"
                    accept="image/*,.pdf"
                    tip-text="拖拽或点击上传"
                  />
                </div>
              </div>
              <div class="vx-attach-tip">支持 PDF / JPG / PNG，单文件不超过 10MB；敏感附件仅授权人员可见。</div>
            </div>
          </a-form>
        </div>
      </div>
    </div>
  </BasicPopup>
</template>

<style scoped lang="scss">
@import './helper/vx-select.scss';

.vx-form-shell {
  display: flex;
  flex-direction: column;
  height: 100%;
  background: #f3f2f7;
}
.vx-form-body {
  flex: 1;
  min-height: 0;
  display: flex;
  gap: 10px;
  padding: 8px 10px 10px;
}
.vx-form-nav {
  width: 148px;
  flex-shrink: 0;
  background: #fff;
  border-radius: 8px;
  padding: 8px 6px;
  border: 1px solid #ebe9f1;
  align-self: stretch;
  overflow-y: auto;
}
.vx-nav-title {
  padding: 2px 8px 8px;
  font-size: 11px;
  font-weight: 600;
  letter-spacing: 0.04em;
  color: #a5a3ae;
  text-transform: uppercase;
}
.vx-nav-item {
  display: flex;
  align-items: center;
  gap: 8px;
  width: 100%;
  border: 0;
  background: transparent;
  text-align: left;
  padding: 8px;
  border-radius: 6px;
  font-size: 13px;
  line-height: 1.3;
  color: #6f6b7d;
  cursor: pointer;
  margin-bottom: 4px;
}
.vx-nav-idx {
  display: inline-flex;
  align-items: center;
  justify-content: center;
  width: 18px;
  height: 18px;
  border-radius: 50%;
  font-size: 11px;
  font-weight: 600;
  flex-shrink: 0;
  background: #f0eef8;
  color: #7367f0;
}
.vx-nav-item:hover {
  background: rgba(115, 103, 240, 0.08);
  color: #7367f0;
}
.vx-nav-item.active {
  background: rgba(115, 103, 240, 0.12);
  color: #7367f0;
  font-weight: 600;
  box-shadow: inset 3px 0 0 #7367f0;
}
.vx-nav-item.active .vx-nav-idx {
  background: #7367f0;
  color: #fff;
}
.vx-form-panel {
  flex: 1;
  min-width: 0;
  background: #fff;
  border-radius: 8px;
  padding: 12px 14px 16px;
  overflow: auto;
  border: 1px solid #ebe9f1;
}
.vx-panel-head {
  display: flex;
  align-items: center;
  gap: 8px;
  margin-bottom: 14px;
  font-size: 14px;
  font-weight: 600;
  color: #2f2b3d;
}
.vx-panel-bar {
  width: 3px;
  height: 14px;
  border-radius: 2px;
  background: #7367f0;
  flex-shrink: 0;
}
.vx-panel-hint {
  margin-left: auto;
  font-size: 12px;
  font-weight: 400;
  color: #a5a3ae;
}
.vx-credit-tip {
  margin-top: 6px;
  font-size: 12px;
  color: #6f6b7d;
  line-height: 1.45;
}
.vx-sub-title {
  display: flex;
  align-items: center;
  gap: 12px;
  margin: 8px 0 12px;
  font-size: 13px;
  font-weight: 600;
  color: #5d596c;
}
.vx-inline-check {
  margin-left: 8px;
  font-weight: 400;
}
.vx-add-row {
  display: inline-block;
  margin-top: 8px;
  color: #7367f0;
  cursor: pointer;
  font-size: 13px;
}
.vx-link {
  color: #7367f0;
  cursor: pointer;
}
.vx-link.danger {
  color: #ea5455;
}
.vx-store-empty {
  padding: 18px 14px;
  margin-bottom: 12px;
  border: 1px dashed #d9d6e2;
  border-radius: 8px;
  background: #fbfbfd;
  color: #8a8699;
  font-size: 13px;
  text-align: center;
}
.vx-store-card {
  border: 1px solid #ebe9f1;
  border-radius: 8px;
  padding: 12px 12px 4px;
  margin-bottom: 12px;
  background: #fafafa;
}
.vx-store-card-head {
  display: flex;
  justify-content: space-between;
  margin-bottom: 8px;
  font-weight: 600;
  color: #2f2b3d;
}
.vx-attach-tip {
  margin-top: 8px;
  font-size: 12px;
  color: #a5a3ae;
}
.vx-attach-grid {
  display: grid;
  grid-template-columns: repeat(3, minmax(0, 1fr));
  gap: 12px;
}
.vx-attach-card {
  border: 1px solid #ebe9f1;
  border-radius: 8px;
  padding: 10px;
  background: #fafafa;
}
.vx-attach-label {
  margin-bottom: 8px;
  font-size: 13px;
  font-weight: 600;
  color: #5d596c;
}
:deep(.ant-form-item) {
  margin-bottom: 14px;
}
:deep(.ant-form-item-label > label) {
  color: #5d596c;
  white-space: nowrap;
}
.vx-contract-attach,
.vx-attach-card {
  :deep(.uploader-app),
  :deep(.flex.justify-between) {
    width: 100%;
  }
  :deep(.file-uploader-drop.uploader-drop),
  :deep(.file-upload-wrapper) {
    width: 100% !important;
    max-width: 100% !important;
  }
  :deep(.file-upload-drag) {
    min-height: 110px;
  }
}
</style>
