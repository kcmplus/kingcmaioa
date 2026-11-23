<script lang="ts" setup>
import { computed, ref } from 'vue';
import dayjs from 'dayjs';
import { useRouter } from 'vue-router';
import { useMessage } from '@kingcmaioa/hooks';
import { useI18n } from '@vben/locales';
import { BasicPopup, usePopupInner } from '@kingcmaioa/ui/popup';
import { getInfo } from '#/api/kcg/customerCenter';
import {
  ACCOUNT_TYPE_OPTIONS,
  BIZ_REGION_OPTIONS,
  BUSINESS_TYPE_OPTIONS,
  COOP_YEARS_OPTIONS,
  CREDIT_PER_STORE_USD,
  CUSTOMER_SOURCE_OPTIONS,
  CUSTOMER_STATUS_OPTIONS,
  EMPLOYEE_OPTIONS,
  DETAIL_TABS,
  KCG_DICT_CODES,
  OWNER_TYPE_OPTIONS,
  OWNERSHIP_TYPE_OPTIONS,
  PAYMENT_TERM_OPTIONS,
  RECV_METHOD_OPTIONS,
  SETTLE_METHOD_OPTIONS,
  TAX_EXEMPT_OPTIONS,
  US_STATE_OPTIONS,
  YEARS_OPTIONS,
  labelOf,
  loadDictOptions,
  withStyleFallback,
  type DictOption,
} from './helper/options';

const emit = defineEmits(['register', 'openChange']);
function onPopupOpenChange(open: boolean) {
  emit('openChange', open);
}

const router = useRouter();
const { createMessage } = useMessage();
const { t } = useI18n();

const info = ref<Recordable>({});
const activeTab = ref('business');
const tableOwner = ref<any[]>([]);
const tableTradeRef = ref<any[]>([]);
const tableStore = ref<any[]>([]);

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

const title = computed(() =>
  info.value.legalName
    ? t('kcg.customerCenter.detail.titleNamed', { name: info.value.legalName })
    : t('kcg.customerCenter.detail.title'),
);
const detailTabs = computed(() =>
  DETAIL_TABS.map((tab) => ({
    ...tab,
    label: t(`kcg.customerCenter.form.tabs.${tab.key}`),
  })),
);
function field(key: string) {
  return t(`kcg.customerCenter.form.fields.${key}`);
}

/** 公司授信建议额度：门店数 × $5,000 */
const storeCountForCredit = computed(() => Math.max(tableStore.value?.length || 0, 0));
const suggestedCredit = computed(() => storeCountForCredit.value * CREDIT_PER_STORE_USD);

/** 客户状态胶囊配色，按状态文案语义着色（字典值不固定，用关键词兜底） */
const statusChip = computed(() => {
  const label = labelOf(customerStatusOptions.value, info.value.customerStatus) || '';
  if (/合作|正常|活跃|通过|active|approved/i.test(label)) return { bg: '#e7f7ee', fg: '#1f9d57' };
  if (/审核|待|申请|pending/i.test(label)) return { bg: '#fff4e5', fg: '#d48806' };
  if (/停|关闭|拒绝|注销|冻结/i.test(label)) return { bg: '#ffecec', fg: '#cf1322' };
  return { bg: '#ede9fe', fg: '#6d5ae6' };
});

function goStores() {
  if (!info.value.id) return;
  const companyId = info.value.smCompanyId;
  const q = companyId ? `customerId=${info.value.id}&companyId=${companyId}` : `customerId=${info.value.id}`;
  router.push(`/kcg/storeMgmt/store/index?${q}`);
}

/** 在该客户下新建门店（门店表单必选客户） */
function goAddStore() {
  if (!info.value.id) return;
  router.push(`/kcg/storeMgmt/store/form?customerId=${info.value.id}`);
}

function goStoreDetail(row: Recordable) {
  const storeId = row?.smStoreId || row?.id;
  if (!storeId) {
    createMessage.warning(t('kcg.customerCenter.detail.storeNotLinked'));
    return;
  }
  router.push(`/kcg/storeMgmt/store/detail?id=${storeId}`);
}

function fmt(val: any) {
  if (val == null || val === '') return '-';
  const d = dayjs(val);
  if (d.isValid() && (/^\d{4}-\d{2}-\d{2}/.test(String(val)) || typeof val === 'number')) {
    return String(val).length > 10 || typeof val === 'number' ? d.format('YYYY-MM-DD HH:mm') : d.format('YYYY-MM-DD');
  }
  return String(val);
}

function money(val: any) {
  if (val == null || val === '') return '-';
  return `$${Number(val).toLocaleString()}`;
}

function yesNo(val: any) {
  return Number(val) === 1
    ? t('kcg.customerCenter.form.fields.yes')
    : t('kcg.customerCenter.form.fields.no');
}

function addr(prefix: 'reg' | 'ship') {
  if (prefix === 'reg') {
    return [info.value.regStreet, info.value.regCity, info.value.regStateAddr, info.value.regZip].filter(Boolean).join(', ') || '-';
  }
  return [info.value.shipStreet, info.value.shipCity, info.value.shipState, info.value.shipZip].filter(Boolean).join(', ') || '-';
}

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

const [registerPopup] = usePopupInner(async (data) => {
  activeTab.value = 'business';
  info.value = {};
  tableOwner.value = [];
  tableTradeRef.value = [];
  tableStore.value = [];
  if (!data?.id) {
    createMessage.error(t('kcg.customerCenter.detail.missingCustomerId'));
    return;
  }
  try {
    await loadDicts();
    const res = await getInfo(data.id);
    const row = res?.data || res || {};
    if (!row?.id && !row?.legalName && !row?.applyNo) {
      createMessage.error(t('kcg.customerCenter.detail.loadFailed'));
      return;
    }
    info.value = row;
    tableOwner.value = Array.isArray(row.tableOwner) ? row.tableOwner : [];
    tableTradeRef.value = Array.isArray(row.tableTradeRef) ? row.tableTradeRef : [];
    tableStore.value = Array.isArray(row.tableStore) ? row.tableStore : [];
  } catch {
    createMessage.error(t('kcg.customerCenter.detail.loadFailed'));
  }
});
</script>

<template>
  <BasicPopup class="full-popup vx-product-popup" v-bind="$attrs" @register="registerPopup" @open-change="onPopupOpenChange" :title="title" destroy-on-close>
    <div class="vx-form-shell">
      <div class="vx-form-body">
        <aside class="vx-form-nav">
          <div class="vx-nav-title">{{ t('kcg.customerCenter.detail.navTitle') }}</div>
          <button
            v-for="(tab, idx) in detailTabs"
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
        <div class="vx-form-panel">
<div class="vx-summary">
          <div class="vx-summary-main">
            <div class="vx-summary-name">{{ info.legalName || '—' }}</div>
            <div class="vx-summary-sub">
              <span>{{ field('applicationNo') }}: <b>{{ info.applyNo || '—' }}</b></span>
              <span>{{ field('applicationDate') }}: <b>{{ fmt(info.applyDate) }}</b></span>
              <span>{{ field('salesOwner') }}: <b>{{ info.salesOwnerName || '—' }}</b></span>
            </div>
          </div>
          <div class="vx-summary-side">
            <span class="vx-summary-chip" :style="{ background: statusChip.bg, color: statusChip.fg }">
              {{ labelOf(customerStatusOptions, info.customerStatus) }}
            </span>
            <a-button size="small" @click="goStores">{{ t('kcg.customerCenter.detail.storeList', { count: tableStore.length }) }}</a-button>
            <a-button size="small" type="primary" @click="goAddStore">{{ t('kcg.customerCenter.detail.addStore') }}</a-button>
          </div>
        </div>

        <div class="kcg-dv-stats">
          <div class="kcg-dv-stat">
            <div class="l">{{ field('region') }}</div>
            <div class="n" style="font-size: 15px">{{ labelOf(bizRegionOptions, info.bizRegion) }}</div>
          </div>
          <div class="kcg-dv-stat">
            <div class="l">{{ field('source') }}</div>
            <div class="n" style="font-size: 15px">{{ labelOf(customerSourceOptions, info.customerSource) }}</div>
          </div>
          <div class="kcg-dv-stat">
            <div class="l">{{ field('storeCountLabel') }}</div>
            <div class="n">{{ tableStore.length }}</div>
          </div>
          <div class="kcg-dv-stat">
            <div class="l">{{ field('creditLimit') }}</div>
            <div class="n money">{{ money(info.applyCreditLimit) }}</div>
            <div v-if="storeCountForCredit" class="vx-stat-sub">{{ t('kcg.customerCenter.detail.creditTip', { amount: suggestedCredit.toLocaleString(), count: storeCountForCredit }) }}</div>
          </div>
          <div class="kcg-dv-stat">
            <div class="l">{{ field('estimatedMonthlyPurchase') }}</div>
            <div class="n money">{{ money(info.estMonthlyPurchase) }}</div>
          </div>
        </div>
          <div v-show="activeTab === 'apply'" class="vx-panel-block">
            <div class="vx-panel-head"><span class="vx-panel-bar" /><span>{{ t('kcg.customerCenter.form.sections.apply') }}</span></div>
            <div class="kcg-dv-grid">
              <div class="kcg-dv-cell"><div class="k">{{ field('applicationNo') }}</div><div class="v mono">{{ info.applyNo || '-' }}</div></div>
              <div class="kcg-dv-cell"><div class="k">{{ field('applicationDate') }}</div><div class="v">{{ fmt(info.applyDate) }}</div></div>
              <div class="kcg-dv-cell"><div class="k">{{ field('status') }}</div><div class="v">{{ labelOf(customerStatusOptions, info.customerStatus) }}</div></div>
              <div class="kcg-dv-cell"><div class="k">{{ field('source') }}</div><div class="v">{{ labelOf(customerSourceOptions, info.customerSource) }}</div></div>
              <div class="kcg-dv-cell"><div class="k">{{ field('region') }}</div><div class="v">{{ labelOf(bizRegionOptions, info.bizRegion) }}</div></div>
              <div class="kcg-dv-cell"><div class="k">{{ field('salesOwner') }}</div><div class="v">{{ info.salesOwnerName || '-' }}</div></div>
            </div>
          </div>

          <div v-show="activeTab === 'business'" class="vx-panel-block">
            <div class="vx-panel-head"><span class="vx-panel-bar" /><span>{{ t('kcg.customerCenter.form.tabs.business') }}</span></div>
            <div class="kcg-dv-grid">
              <div class="kcg-dv-cell"><div class="k">{{ field('legalName') }}</div><div class="v">{{ info.legalName || '-' }}</div></div>
              <div class="kcg-dv-cell"><div class="k">DBA</div><div class="v">{{ info.dbaName || '-' }}</div></div>
              <div class="kcg-dv-cell"><div class="k">EIN</div><div class="v mono">{{ info.federalTaxId || '-' }}</div></div>
              <div class="kcg-dv-cell"><div class="k">{{ field('businessType') }}</div><div class="v">{{ labelOf(businessTypeOptions, info.businessType) }}</div></div>
              <div class="kcg-dv-cell"><div class="k">{{ field('ownershipType') }}</div><div class="v">{{ labelOf(ownershipTypeOptions, info.ownershipType) }}</div></div>
              <div class="kcg-dv-cell"><div class="k">{{ field('registeredState') }}</div><div class="v">{{ labelOf(usStateOptions, info.regState) }}</div></div>
              <div class="kcg-dv-cell"><div class="k">{{ field('foundDate') }}</div><div class="v">{{ fmt(info.foundDate) }}</div></div>
              <div class="kcg-dv-cell"><div class="k">{{ field('companyPhone') }}</div><div class="v">{{ info.companyPhone || '-' }}</div></div>
              <div class="kcg-dv-cell"><div class="k">{{ field('companyEmail') }}</div><div class="v">{{ info.companyEmail || '-' }}</div></div>
              <div class="kcg-dv-cell"><div class="k">{{ field('yearsInBusiness') }}</div><div class="v">{{ labelOf(yearsOptions, info.yearsInBusiness) }}</div></div>
              <div class="kcg-dv-cell"><div class="k">{{ field('employeeCount') }}</div><div class="v">{{ labelOf(employeeOptions, info.employeeCount) }}</div></div>
              <div class="kcg-dv-cell"><div class="k">{{ field('leasedPremises') }} / {{ field('monthlyRent') }}</div><div class="v">{{ yesNo(info.leasedPremises) }} / {{ money(info.monthlyRent) }}</div></div>
              <div class="kcg-dv-cell span3"><div class="k">{{ field('registeredAddress') }}</div><div class="v">{{ addr('reg') }}</div></div>
              <div class="kcg-dv-cell span3"><div class="k">{{ t('kcg.customerCenter.form.sections.shippingAddress') }}</div><div class="v">{{ addr('ship') }}</div></div>
            </div>
          </div>

          <div v-show="activeTab === 'ap'" class="vx-panel-block">
            <div class="vx-panel-head"><span class="vx-panel-bar" /><span>{{ t('kcg.customerCenter.form.sections.ap') }}</span></div>
            <div class="kcg-dv-grid">
              <div class="kcg-dv-cell"><div class="k">{{ field('apName') }}</div><div class="v">{{ info.apName || '-' }}</div></div>
              <div class="kcg-dv-cell"><div class="k">{{ field('departmentTitle') }}</div><div class="v">{{ info.apTitle || '-' }}</div></div>
              <div class="kcg-dv-cell"><div class="k">{{ field('phone') }}</div><div class="v">{{ info.apPhone || '-' }}</div></div>
              <div class="kcg-dv-cell"><div class="k">{{ field('email') }}</div><div class="v">{{ info.apEmail || '-' }}</div></div>
              <div class="kcg-dv-cell"><div class="k">{{ field('invoiceMethod') }}</div><div class="v">{{ labelOf(invoiceRecvOptions, info.invoiceRecvMethod) }}</div></div>
              <div class="kcg-dv-cell"><div class="k">{{ field('statementMethod') }}</div><div class="v">{{ labelOf(statementRecvOptions, info.statementRecvMethod) }}</div></div>
            </div>
          </div>

          <div v-show="activeTab === 'owner'" class="vx-panel-block">
            <div class="vx-panel-head"><span class="vx-panel-bar" /><span>{{ t('kcg.customerCenter.form.sections.owners') }}</span></div>
            <a-table :data-source="tableOwner" :pagination="false" size="small" row-key="id">
              <a-table-column :title="field('type')">
                <template #default="{ record }">{{ labelOf(ownerTypeOptions, record.ownerType) }}</template>
              </a-table-column>
              <a-table-column :title="field('name')" data-index="name" />
              <a-table-column :title="field('position')" data-index="title" />
              <a-table-column :title="field('phone')" data-index="phone" />
              <a-table-column :title="field('email')" data-index="email" />
              <a-table-column :title="field('address')" data-index="address" />
            </a-table>
            <div class="vx-panel-head" style="margin-top: 16px"><span class="vx-panel-bar" /><span>{{ t('kcg.customerCenter.form.sections.tradeReferences') }}</span></div>
            <a-table :data-source="tableTradeRef" :pagination="false" size="small" row-key="id">
              <a-table-column :title="field('companyName')" data-index="companyName" />
              <a-table-column :title="field('contactName')" data-index="contactName" />
              <a-table-column :title="field('phone')" data-index="phone" />
              <a-table-column :title="field('email')" data-index="email" />
              <a-table-column :title="field('cooperationYears')">
                <template #default="{ record }">{{ labelOf(coopYearsOptions, record.coopYears) }}</template>
              </a-table-column>
            </a-table>
          </div>

          <div v-show="activeTab === 'bank'" class="vx-panel-block">
            <div class="vx-panel-head">
              <span class="vx-panel-bar" />
              <span>{{ t('kcg.customerCenter.form.tabs.bank') }}</span>
              <span class="vx-panel-hint">{{ t('kcg.customerCenter.form.hints.bank') }}</span>
            </div>
            <div class="kcg-dv-grid">
              <div class="kcg-dv-cell"><div class="k">{{ field('bankName') }}</div><div class="v">{{ info.bankName || '-' }}</div></div>
              <div class="kcg-dv-cell"><div class="k">{{ field('bankBranch') }}</div><div class="v">{{ info.bankBranch || '-' }}</div></div>
              <div class="kcg-dv-cell"><div class="k">{{ field('bankContact') }}</div><div class="v">{{ info.bankContact || '-' }}</div></div>
              <div class="kcg-dv-cell"><div class="k">{{ field('bankPhone') }}</div><div class="v">{{ info.bankPhone || '-' }}</div></div>
              <div class="kcg-dv-cell"><div class="k">{{ field('accountType') }}</div><div class="v">{{ labelOf(accountTypeOptions, info.accountType) }}</div></div>
              <div class="kcg-dv-cell"><div class="k">{{ field('bankAccount') }}</div><div class="v mono">{{ info.bankAccountNo ? '******' : '-' }}</div></div>
              <div class="kcg-dv-cell"><div class="k">{{ field('settlementMethod') }}</div><div class="v">{{ labelOf(settleMethodOptions, info.settleMethod) }}</div></div>
              <div class="kcg-dv-cell">
                <div class="k">{{ field('creditLimit') }}</div>
                <div class="v money">{{ money(info.applyCreditLimit) }}</div>
                <div v-if="storeCountForCredit" class="vx-stat-sub">{{ t('kcg.customerCenter.detail.creditTip', { amount: suggestedCredit.toLocaleString(), count: storeCountForCredit }) }}</div>
              </div>
              <div class="kcg-dv-cell"><div class="k">{{ field('paymentTerm') }}</div><div class="v">{{ labelOf(paymentTermOptions, info.applyPaymentTerm) }}</div></div>
              <div class="kcg-dv-cell"><div class="k">{{ field('estimatedMonthlyPurchase') }}</div><div class="v money">{{ money(info.estMonthlyPurchase) }}</div></div>
              <div class="kcg-dv-cell span2"><div class="k">{{ field('notes') }}</div><div class="v">{{ info.creditRemark || '-' }}</div></div>
            </div>
          </div>

          <div v-show="activeTab === 'store'" class="vx-panel-block">
            <div class="vx-panel-head">
              <span class="vx-panel-bar" />
              <span>{{ t('kcg.customerCenter.form.sections.store') }}</span>
              <span class="vx-panel-hint">{{ t('kcg.customerCenter.detail.storeCountHint', { count: tableStore.length }) }}</span>
              <a-button size="small" type="primary" style="margin-left: auto" @click="goAddStore">+ {{ t('kcg.customerCenter.detail.addStore') }}</a-button>
            </div>
            <div v-for="(row, idx) in tableStore" :key="row.id || idx" class="vx-store-card">
              <div class="vx-store-card-head">
                <span>{{ t('kcg.customerCenter.detail.storeTitle', { index: idx + 1, name: row.storeName || '-' }) }}</span>
                <a class="vx-store-link" @click="goStoreDetail(row)">{{ t('kcg.customerCenter.detail.viewStore') }}</a>
              </div>
              <div class="kcg-dv-grid">
                <div class="kcg-dv-cell"><div class="k">{{ field('storeCode') }}</div><div class="v mono">{{ row.storeNo || row.storeCode || t('kcg.customerCenter.detail.storeCodePending') }}</div></div>
                <div class="kcg-dv-cell"><div class="k">{{ field('storePhone') }}</div><div class="v">{{ row.storePhone || '-' }}</div></div>
                <div class="kcg-dv-cell"><div class="k">{{ field('shipContactPhone') }}</div><div class="v">{{ row.shipContact || '-' }} / {{ row.shipPhone || '-' }}</div></div>
                <div class="kcg-dv-cell span2"><div class="k">Bill To</div><div class="v">{{ row.billToName || '-' }} / {{ row.billToAddress || '-' }}</div></div>
                <div class="kcg-dv-cell span3"><div class="k">Ship To</div><div class="v">{{ row.shipToName || '-' }} / {{ row.shipToAddress || '-' }}</div></div>
              </div>
            </div>
            <a-empty v-if="!tableStore.length" :description="t('kcg.customerCenter.detail.storeEmpty')" />
          </div>

          <div v-show="activeTab === 'tax'" class="vx-panel-block">
            <div class="vx-panel-head"><span class="vx-panel-bar" /><span>{{ t('kcg.customerCenter.form.tabs.tax') }}</span></div>
            <div class="kcg-dv-grid">
              <div class="kcg-dv-cell"><div class="k">{{ field('taxExempt') }}</div><div class="v">{{ labelOf(taxExemptOptions, info.taxExempt) }}</div></div>
              <div class="kcg-dv-cell"><div class="k">Resale Cert</div><div class="v mono">{{ info.resaleCertNo || '-' }}</div></div>
              <div class="kcg-dv-cell"><div class="k">{{ field('effectiveDate') }} / {{ field('expirationDate') }}</div><div class="v">{{ fmt(info.taxEffectiveDate) }} ~ {{ fmt(info.taxExpireDate) }}</div></div>
              <div class="kcg-dv-cell"><div class="k">{{ field('authorizedRep') }}</div><div class="v">{{ info.authRepName || '-' }} / {{ info.authRepTitle || '-' }}</div></div>
              <div class="kcg-dv-cell"><div class="k">{{ field('signDate') }}</div><div class="v">{{ fmt(info.signDate) }}</div></div>
              <div class="kcg-dv-cell"><div class="k">{{ field('personalGuarantee') }}</div><div class="v">{{ yesNo(info.needPersonalGuarantee) }} / {{ info.guarantorName || '-' }}</div></div>
            </div>
          </div>
        </div>
      </div>
    </div>
  </BasicPopup>
</template>

<style scoped lang="scss">
@import '../_shared/kcg-detail.scss';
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
  overflow-y: auto;
}
.vx-nav-title {
  padding: 2px 8px 8px;
  font-size: 11px;
  font-weight: 600;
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
  background: #f0eef8;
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
  min-height: 0;
  background: #fff;
  border-radius: 8px;
  padding: 12px 14px 16px;
  overflow-x: hidden;
  overflow-y: auto;
  -webkit-overflow-scrolling: touch;
  border: 1px solid #ebe9f1;
}
.vx-stat-sub {
  margin-top: 4px;
  font-size: 11px;
  font-weight: 400;
  color: #a5a3ae;
  line-height: 1.35;
}
.vx-panel-head {
  display: flex;
  align-items: center;
  gap: 8px;
  margin-bottom: 14px;
  font-size: 14px;
  font-weight: 600;
}
.vx-panel-bar {
  width: 3px;
  height: 14px;
  border-radius: 2px;
  background: #7367f0;
}
.vx-panel-hint {
  margin-left: auto;
  font-size: 12px;
  font-weight: 400;
  color: #a5a3ae;
}
.vx-store-card {
  border: 1px solid #ebe9f1;
  border-radius: 8px;
  padding: 12px;
  margin-bottom: 12px;
  background: #fafafa;
}
.vx-store-card-head {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 12px;
  font-weight: 600;
  margin-bottom: 8px;
}
.vx-store-link {
  font-size: 12px;
  font-weight: 500;
  color: #6d5ae6;
  cursor: pointer;
}
.vx-store-link:hover {
  text-decoration: underline;
}

/* ---------- 详情概览 ---------- */
.vx-summary {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 16px;
  padding: 14px 18px;
  margin-bottom: 14px;
  background: linear-gradient(135deg, #f5f2ff 0%, #fbfaff 100%);
  border: 1px solid #ebe9f1;
  border-radius: 12px;
}
.vx-summary-name {
  font-size: 18px;
  font-weight: 800;
  color: #111827;
  line-height: 1.3;
  word-break: break-all;
}
.vx-summary-sub {
  margin-top: 6px;
  display: flex;
  flex-wrap: wrap;
  gap: 6px 16px;
  font-size: 13px;
  color: #6b7280;
}
.vx-summary-sub b { color: #374151; font-weight: 600; }
.vx-summary-chip {
  flex-shrink: 0;
  height: 26px;
  padding: 0 12px;
  border-radius: 999px;
  background: #ede9fe;
  color: #6d5ae6;
  font-size: 12px;
  font-weight: 700;
  display: inline-flex;
  align-items: center;
}
.vx-summary-side {
  flex-shrink: 0;
  display: flex;
  align-items: center;
  gap: 8px;
}
.vx-form-panel .mono {
  font-family: 'SFMono-Regular', Consolas, monospace;
  font-size: 12.5px;
}

/* ---------- 描述列表：去掉生硬的表格边框，改成卡片网格的观感 ---------- */
.vx-form-panel :deep(.ant-descriptions) {
  border-radius: 10px;
  overflow: hidden;
}
.vx-form-panel :deep(.ant-descriptions-view) {
  border: 1px solid #f0eef8 !important;
  border-radius: 10px;
  overflow: hidden;
}
.vx-form-panel :deep(.ant-descriptions-item-label) {
  background: #f8f7fc !important;
  color: #8b86a5 !important;
  font-weight: 500;
  border-bottom: 1px solid #f3f1fa !important;
}
.vx-form-panel :deep(.ant-descriptions-item-content) {
  border-bottom: 1px solid #f3f1fa !important;
  font-weight: 600;
  color: #374151;
}
</style>
