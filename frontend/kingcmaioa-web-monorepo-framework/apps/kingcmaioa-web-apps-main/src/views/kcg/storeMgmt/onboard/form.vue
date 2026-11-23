<script lang="ts" setup>
import { onMounted, reactive, ref } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import { useMessage } from '@kingcmaioa/hooks';
import { useI18n } from '@vben/locales';
import { createOnboard, getOnboardInfo, getOnboardList, getStoreInfo, getStoreList, updateOnboard } from '#/api/kcg/storeMgmt';

defineOptions({ name: 'KcgOnboardForm' });

const route = useRoute();
const router = useRouter();
const { t } = useI18n();
const { createMessage } = useMessage();
const saving = ref(false);
const store = ref<any>({});
const storeOpts = ref<{ label: string; value: string }[]>([]);

const form = reactive<any>({
  id: '',
  storeId: (route.query.storeId as string) || undefined,
  companyId: (route.query.companyId as string) || undefined,
  legalName: '',
  dbaName: '',
  companyType: 'Corporation',
  ein: '',
  regAddress: '',
  billAddress: '',
  billSameAsReg: true,
  shipAddress: '',
  shipSameAsStore: true,
  apName: '',
  apEmail: '',
  attCompanyCert: '',
  attEinCert: '',
  attResaleCert: '',
});

function toAttJson(v: string) {
  if (!v) return '';
  if (v.trim().startsWith('[')) return v;
  return JSON.stringify([{ name: v.trim() }]);
}

function fromAttJson(v: any) {
  if (!v) return '';
  if (typeof v !== 'string') return String(v);
  try {
    const arr = JSON.parse(v);
    if (Array.isArray(arr) && arr[0]?.name) return arr[0].name;
  } catch { /* plain */ }
  return v;
}

async function loadStores() {
  const res: any = await getStoreList({ currentPage: 1, pageSize: 200 });
  const payload = res?.data || res || {};
  storeOpts.value = (payload.list || []).map((s: any) => ({
    value: s.id,
    label: `${s.storeName} (${s.storeNo})`,
  }));
}

async function loadStore(storeId?: string) {
  if (!storeId) {
    store.value = {};
    return;
  }
  const res: any = await getStoreInfo(storeId);
  store.value = res?.data || res || {};
  if (!form.companyId) form.companyId = store.value.companyId;
  if (!form.shipAddress && store.value.address) form.shipAddress = store.value.address;
  if (!form.apName && store.value.contactName) form.apName = store.value.contactName;
}

async function applyDetail(d: any) {
  Object.assign(form, {
    ...d,
    id: d.id || form.id,
    billSameAsReg: d.billSameAsReg === 1 || d.billSameAsReg === true,
    shipSameAsStore: d.shipSameAsStore === 1 || d.shipSameAsStore === true,
    attCompanyCert: fromAttJson(d.attCompanyCert),
    attEinCert: fromAttJson(d.attEinCert),
    attResaleCert: fromAttJson(d.attResaleCert),
  });
  await loadStore(form.storeId);
}

async function loadDetail() {
  const id = route.query.id as string;
  if (id) {
    const res: any = await getOnboardInfo(id);
    await applyDetail(res?.data || res || {});
    return;
  }
  // 从门店入口进入：优先续写该门店已有草稿（含拒绝/退回回退的草稿），避免空白新单
  const storeId = form.storeId || (route.query.storeId as string);
  if (!storeId) return;
  try {
    const res: any = await getOnboardList({ storeId, currentPage: 1, pageSize: 20 });
    const rows = (res?.data || res || {}).list || [];
    const draft = rows.find((r: any) => ['draft', 'returned', 'rejected'].includes(r.status)) || rows[0];
    if (draft?.id) {
      const info: any = await getOnboardInfo(draft.id);
      await applyDetail(info?.data || info || {});
    }
  } catch {
    /* ignore */
  }
}

async function save(submit: boolean) {
  if (!form.storeId) {
    createMessage.error(t('kcg.storeMgmt.onboard.selectStoreRequired'));
    return;
  }
  if (!form.legalName?.trim()) {
    createMessage.error(t('kcg.storeMgmt.onboard.legalNameRequired'));
    return;
  }
  saving.value = true;
  try {
    await loadStore(form.storeId);
    const payload = {
      ...form,
      companyId: form.companyId || store.value.companyId,
      billSameAsReg: form.billSameAsReg ? 1 : 0,
      shipSameAsStore: form.shipSameAsStore ? 1 : 0,
      billAddress: form.billSameAsReg ? form.regAddress : form.billAddress,
      shipAddress: form.shipSameAsStore ? (store.value.address || form.shipAddress) : form.shipAddress,
      attCompanyCert: toAttJson(form.attCompanyCert),
      attEinCert: toAttJson(form.attEinCert),
      attResaleCert: toAttJson(form.attResaleCert),
      submit,
    };
    if (form.id) await updateOnboard(payload);
    else await createOnboard(payload);
    createMessage.success(submit ? t('kcg.storeMgmt.onboard.submitted') : t('kcg.storeMgmt.credit.draftSaved'));
    router.push('/kcg/storeMgmt/onboard/index');
  } catch (e: any) {
    createMessage.error(e?.message || t('kcg.storeMgmt.credit.saveFailed'));
  } finally {
    saving.value = false;
  }
}

onMounted(async () => {
  try {
    await loadStores();
    if (form.storeId) await loadStore(form.storeId);
    await loadDetail();
  } catch {
    /* ignore */
  }
});
</script>

<template>
  <div class="vx-page">
    <div class="vx-head">
      <div class="vx-actions">
        <a-button :loading="saving" @click="save(false)">{{ t('kcg.storeMgmt.credit.saveDraft') }}</a-button>
        <a-button type="primary" class="vx-primary" :loading="saving" @click="save(true)">{{ t('kcg.storeMgmt.onboard.submitReview') }}</a-button>
      </div>
    </div>

    <div v-if="form.auditOpinion" class="vx-tip">
      {{ t('kcg.storeMgmt.onboard.auditOpinionPrefix') }} {{ form.auditOpinion }} ({{ t('kcg.storeMgmt.onboard.draftEditable') }})
    </div>

    <div class="vx-card">
      <div class="vx-section-title">{{ t('kcg.storeMgmt.onboard.existingStore') }}</div>
      <a-form-item v-if="!route.query.id" :label="t('kcg.storeMgmt.onboard.selectStore')" required>
        <a-select v-model:value="form.storeId" show-search option-filter-prop="label" :options="storeOpts" style="width:420px" @change="(v:string)=>loadStore(v)" />
      </a-form-item>
      <div v-if="store.id" class="readonly">
        <div><label>{{ t('kcg.storeMgmt.onboard.store') }}</label><b>{{ store.storeName }}</b></div>
        <div><label>{{ t('kcg.storeMgmt.onboard.address') }}</label><span>{{ store.address || '-' }}</span></div>
        <div><label>{{ t('kcg.storeMgmt.onboard.contact') }}</label><span>{{ store.contactName || '-' }}</span></div>
        <div><label>{{ t('kcg.storeMgmt.onboard.storePhotos') }}</label><span>{{ t('kcg.storeMgmt.onboard.photoCount', { count: store.photoCount || 0 }) }}</span></div>
      </div>
    </div>

    <div class="vx-card">
      <div class="vx-section-title">{{ t('kcg.storeMgmt.onboard.companyBilling') }}</div>
      <a-row :gutter="16">
        <a-col :span="8"><a-form-item :label="t('kcg.storeMgmt.onboard.legalName')" required><a-input v-model:value="form.legalName" /></a-form-item></a-col>
        <a-col :span="8"><a-form-item :label="t('kcg.storeMgmt.onboard.dbaName')"><a-input v-model:value="form.dbaName" /></a-form-item></a-col>
        <a-col :span="8"><a-form-item :label="t('kcg.storeMgmt.onboard.companyType')"><a-input v-model:value="form.companyType" /></a-form-item></a-col>
        <a-col :span="8"><a-form-item :label="t('kcg.storeMgmt.onboard.ein')"><a-input v-model:value="form.ein" /></a-form-item></a-col>
        <a-col :span="16"><a-form-item :label="t('kcg.storeMgmt.onboard.registeredAddress')"><a-input v-model:value="form.regAddress" /></a-form-item></a-col>
        <a-col :span="16"><a-form-item :label="t('kcg.storeMgmt.onboard.billTo')"><a-input v-model:value="form.billAddress" :disabled="form.billSameAsReg" /></a-form-item></a-col>
        <a-col :span="8"><a-form-item label=" "><a-checkbox v-model:checked="form.billSameAsReg">{{ t('kcg.storeMgmt.onboard.sameAsRegistered') }}</a-checkbox></a-form-item></a-col>
      </a-row>
    </div>

    <div class="vx-card">
      <div class="vx-section-title">{{ t('kcg.storeMgmt.onboard.deliveryDocuments') }}</div>
      <a-row :gutter="16">
        <a-col :span="16"><a-form-item :label="t('kcg.storeMgmt.onboard.shipTo')"><a-input v-model:value="form.shipAddress" :disabled="form.shipSameAsStore" /></a-form-item></a-col>
        <a-col :span="8"><a-form-item label=" "><a-checkbox v-model:checked="form.shipSameAsStore">{{ t('kcg.storeMgmt.onboard.sameAsStore') }}</a-checkbox></a-form-item></a-col>
        <a-col :span="8"><a-form-item :label="t('kcg.storeMgmt.onboard.apContact')"><a-input v-model:value="form.apName" /></a-form-item></a-col>
        <a-col :span="8"><a-form-item :label="t('kcg.storeMgmt.onboard.apEmail')"><a-input v-model:value="form.apEmail" /></a-form-item></a-col>
        <a-col :span="8"><a-form-item :label="t('kcg.storeMgmt.onboard.companyCertificate')"><a-input v-model:value="form.attCompanyCert" placeholder="Certificate.pdf" /></a-form-item></a-col>
        <a-col :span="8"><a-form-item :label="t('kcg.storeMgmt.onboard.einCertificate')"><a-input v-model:value="form.attEinCert" placeholder="EIN.pdf" /></a-form-item></a-col>
        <a-col :span="8"><a-form-item :label="t('kcg.storeMgmt.onboard.resaleCertificate')"><a-input v-model:value="form.attResaleCert" :placeholder="t('kcg.storeMgmt.onboard.optional')" /></a-form-item></a-col>
      </a-row>
      <div class="vx-tip">{{ t('kcg.storeMgmt.onboard.onboardNotice') }}</div>
    </div>
  </div>
</template>

<style scoped>
.vx-page{--vx-primary:#8b7cf6;--vx-primary-soft:#ede9fe;--vx-border:#e8e0ff;box-sizing:border-box;min-height:100%;height:auto;overflow:visible;padding:16px 20px 28px;background:linear-gradient(180deg,#f7f5ff,#faf8ff);color:#4b4664;-webkit-overflow-scrolling:touch}
.vx-head{display:flex;justify-content:flex-end;gap:12px;margin-bottom:14px}
.vx-actions{display:flex;gap:8px}.vx-card{background:#fff;border:1px solid var(--vx-border);border-radius:12px;padding:16px 18px;margin-bottom:12px}
.vx-section-title{font-weight:600;margin-bottom:12px}.vx-primary{background:var(--vx-primary)!important;border-color:var(--vx-primary)!important}
.readonly{display:grid;grid-template-columns:repeat(4,1fr);gap:12px}.readonly label{display:block;font-size:12px;color:#8b86a5}
.vx-tip{margin-top:8px;background:var(--vx-primary-soft);border:1px dashed var(--vx-primary);border-radius:8px;padding:10px 14px;font-size:12px}
</style>
