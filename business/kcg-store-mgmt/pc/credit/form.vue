<script lang="ts" setup>
import { onMounted, reactive, ref } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import { useMessage } from '@kingcmaioa/hooks';
import { createCredit, getCreditInfo, getCreditList, getStoreInfo, getStoreList, updateCredit } from '#/api/kcg/storeMgmt';
import { accountMap, lb, tradeMap } from '../helper/labels';

defineOptions({ name: 'KcgCreditForm' });

const route = useRoute();
const router = useRouter();
const { createMessage } = useMessage();
const saving = ref(false);
const store = ref<any>({});
const storeOpts = ref<{ label: string; value: string }[]>([]);
const tradeRefs = ref<any[]>([{ companyName: '', contactName: '', phone: '', email: '', coopYears: '' }]);

const form = reactive<any>({
  id: '',
  storeId: (route.query.storeId as string) || undefined,
  companyId: undefined,
  applyLimit: 50000,
  applyTerm: 'Net 30',
  estMonthly: 15000,
  reason: '',
  attCreditForm: '',
  bankInfo: '可后补',
  signedAuth: true,
});

async function loadStores() {
  const res: any = await getStoreList({ accountStatus: 'opened', currentPage: 1, pageSize: 200 });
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
  form.companyId = store.value.companyId;
}

async function applyDetail(d: any) {
  Object.assign(form, {
    ...d,
    id: d.id || form.id,
    signedAuth: d.signedAuth === 1 || d.signedAuth === true,
  });
  if (Array.isArray(d.tradeRefs) && d.tradeRefs.length) {
    tradeRefs.value = d.tradeRefs.map((r: any) => ({
      companyName: r.companyName || '',
      contactName: r.contactName || '',
      phone: r.phone || '',
      email: r.email || '',
      coopYears: r.coopYears || '',
    }));
  }
  await loadStore(form.storeId);
}

async function loadDetail() {
  const id = route.query.id as string;
  if (id) {
    const res: any = await getCreditInfo(id);
    await applyDetail(res?.data || res || {});
    return;
  }
  const storeId = form.storeId || (route.query.storeId as string);
  if (!storeId) return;
  try {
    const res: any = await getCreditList({ storeId, currentPage: 1, pageSize: 20 });
    const rows = (res?.data || res || {}).list || [];
    const draft = rows.find((r: any) => ['draft', 'returned', 'rejected'].includes(r.status)) || rows[0];
    if (draft?.id) {
      const info: any = await getCreditInfo(draft.id);
      await applyDetail(info?.data || info || {});
    }
  } catch {
    /* ignore */
  }
}

function addRef() {
  tradeRefs.value.push({ companyName: '', contactName: '', phone: '', email: '', coopYears: '' });
}

function removeRef(i: number) {
  tradeRefs.value.splice(i, 1);
}

async function save(submit: boolean) {
  if (!form.storeId) {
    createMessage.error('请选择适用门店');
    return;
  }
  await loadStore(form.storeId);
  if (submit && store.value.accountStatus !== 'opened') {
    createMessage.error('仅已开户门店可提交授信申请');
    return;
  }
  if (!form.applyLimit) {
    createMessage.error('请填写申请额度');
    return;
  }
  saving.value = true;
  try {
    const payload = {
      ...form,
      companyId: form.companyId || store.value.companyId,
      signedAuth: form.signedAuth ? 1 : 0,
      attCreditForm: form.attCreditForm
        ? (String(form.attCreditForm).startsWith('[')
          ? form.attCreditForm
          : JSON.stringify([{ name: form.attCreditForm }]))
        : '',
      tradeRefs: tradeRefs.value.filter((r) => r.companyName),
      submit,
    };
    if (form.id) await updateCredit(payload);
    else await createCredit(payload);
    createMessage.success(submit ? '已提交授信审核' : '草稿已保存');
    router.push('/kcg/storeMgmt/credit/index');
  } catch (e: any) {
    createMessage.error(e?.message || '保存失败');
  } finally {
    saving.value = false;
  }
}

onMounted(async () => {
  await loadStores();
  if (form.storeId) await loadStore(form.storeId);
  await loadDetail();
});
</script>

<template>
  <div class="vx-page">
    <div class="vx-head">
      <div class="vx-actions">
        <a-button :loading="saving" @click="save(false)">保存草稿</a-button>
        <a-button type="primary" class="vx-primary" :loading="saving" @click="save(true)">提交授信审核</a-button>
      </div>
    </div>

    <div v-if="form.auditOpinion" class="vx-tip">审核意见：{{ form.auditOpinion }}（当前为草稿，可修改后重新提交）</div>

    <div class="vx-card">
      <div class="vx-section-title">申请对象</div>
      <a-form-item v-if="!route.query.id" label="适用门店" required>
        <a-select v-model:value="form.storeId" show-search option-filter-prop="label" :options="storeOpts" style="width: 420px" @change="(v: string) => loadStore(v)" />
      </a-form-item>
      <div v-if="store.id" class="readonly">
        <div><label>客户公司</label><b>{{ store.companyName || '-' }}</b></div>
        <div><label>适用门店</label><b>{{ store.storeName }}</b></div>
        <div><label>开户状态</label><span>{{ lb(accountMap, store.accountStatus) }}</span></div>
        <div><label>当前交易方式</label><span>{{ lb(tradeMap, store.tradeMethod) }}</span></div>
      </div>
    </div>

    <div class="vx-card">
      <div class="vx-section-title">申请额度与账期</div>
      <a-row :gutter="16">
        <a-col :span="6"><a-form-item label="申请额度 / USD"><a-input-number v-model:value="form.applyLimit" :min="0" style="width: 100%" /></a-form-item></a-col>
        <a-col :span="6"><a-form-item label="申请账期"><a-input v-model:value="form.applyTerm" placeholder="Net 30" /></a-form-item></a-col>
        <a-col :span="6"><a-form-item label="预计月采购额"><a-input-number v-model:value="form.estMonthly" :min="0" style="width: 100%" /></a-form-item></a-col>
        <a-col :span="24"><a-form-item label="申请原因"><a-textarea v-model:value="form.reason" :rows="3" /></a-form-item></a-col>
      </a-row>
    </div>

    <div class="vx-card">
      <div class="vx-section-title">
        资信参考
        <a class="vx-link" style="margin-left: 12px" @click="addRef">+ 添加</a>
      </div>
      <div v-for="(r, i) in tradeRefs" :key="i" class="ref-row">
        <a-input v-model:value="r.companyName" placeholder="公司" />
        <a-input v-model:value="r.contactName" placeholder="联系人" />
        <a-input v-model:value="r.phone" placeholder="电话" />
        <a-input v-model:value="r.email" placeholder="邮箱" />
        <a-input v-model:value="r.coopYears" placeholder="合作年限" />
        <a class="vx-link" @click="removeRef(i)">删除</a>
      </div>
    </div>

    <div class="vx-card">
      <div class="vx-section-title">补充资料与授权</div>
      <a-row :gutter="16">
        <a-col :span="8"><a-form-item label="信用申请表附件"><a-input v-model:value="form.attCreditForm" placeholder="CreditApplication.pdf" /></a-form-item></a-col>
        <a-col :span="8"><a-form-item label="银行资料"><a-input v-model:value="form.bankInfo" /></a-form-item></a-col>
        <a-col :span="8"><a-form-item label="签署授权"><a-checkbox v-model:checked="form.signedAuth">确认信用销售条款</a-checkbox></a-form-item></a-col>
      </a-row>
      <div class="vx-tip">未提交或未通过授信不影响门店以预付款方式交易。</div>
    </div>
  </div>
</template>

<style scoped>
.vx-page{--vx-primary:#8b7cf6;--vx-primary-soft:#ede9fe;--vx-border:#e8e0ff;min-height:100%;padding:16px 20px 28px;background:linear-gradient(180deg,#f7f5ff,#faf8ff);color:#4b4664}
.vx-head{display:flex;justify-content:flex-end;gap:12px;margin-bottom:14px}
.vx-actions{display:flex;gap:8px}.vx-card{background:#fff;border:1px solid var(--vx-border);border-radius:12px;padding:16px 18px;margin-bottom:12px}
.vx-section-title{font-weight:600;margin-bottom:12px}.vx-primary{background:var(--vx-primary)!important;border-color:var(--vx-primary)!important}
.readonly{display:grid;grid-template-columns:repeat(4,1fr);gap:12px}.readonly label{display:block;font-size:12px;color:#8b86a5}
.ref-row{display:grid;grid-template-columns:1.2fr 1fr 1fr 1.2fr .8fr auto;gap:8px;margin-bottom:8px;align-items:center}
.vx-link{color:#6d5ae6;cursor:pointer}
.vx-tip{background:var(--vx-primary-soft);border:1px dashed var(--vx-primary);border-radius:8px;padding:10px 14px;font-size:12px}
</style>
