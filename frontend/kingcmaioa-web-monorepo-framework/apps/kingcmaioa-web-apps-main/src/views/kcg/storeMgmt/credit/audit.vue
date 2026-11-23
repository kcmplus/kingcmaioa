<script lang="ts" setup>
import { computed, onMounted, reactive, ref } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import { useMessage } from '@kingcmaioa/hooks';
import { auditCredit, getCreditInfo } from '#/api/kcg/storeMgmt';
import { applyStatusMap, lb } from '../helper/labels';

defineOptions({ name: 'KcgCreditAudit' });

const route = useRoute();
const router = useRouter();
const { createMessage } = useMessage();
const loading = ref(false);
const submitting = ref(false);
const info = ref<any>({});
const form = reactive({
  auditOpinion: '',
  approvedLimit: undefined as number | undefined,
  approvedTerm: 'Net 30',
  effectiveDate: '',
  expireDate: '',
  overLimitHandle: '?????????????',
});

async function load() {
  const id = route.query.id as string;
  if (!id) return;
  loading.value = true;
  try {
    const res: any = await getCreditInfo(id);
    info.value = res?.data?.info || res?.data || res || {};
    form.auditOpinion = info.value.auditOpinion || '';
    form.approvedLimit = info.value.approvedLimit ?? info.value.applyLimit;
    form.approvedTerm = info.value.approvedTerm || info.value.applyTerm || 'Net 30';
    form.effectiveDate = info.value.effectiveDate || '';
    form.expireDate = info.value.expireDate || '';
    form.overLimitHandle = info.value.overLimitHandle || '?????????????';
  } finally {
    loading.value = false;
  }
}

async function doAudit(action: 'approve' | 'reject' | 'return') {
  if (!info.value.id) return;
  if (action === 'approve' && (form.approvedLimit == null || !form.approvedTerm)) {
    createMessage.error('????��????????????');
    return;
  }
  submitting.value = true;
  try {
    await auditCredit({
      id: info.value.id,
      action,
      auditOpinion: form.auditOpinion,
      approvedLimit: form.approvedLimit,
      approvedTerm: form.approvedTerm,
      effectiveDate: form.effectiveDate || undefined,
      expireDate: form.expireDate || undefined,
      overLimitHandle: form.overLimitHandle,
    });
    createMessage.success(action === 'approve'
      ? '?????????'
      : action === 'reject'
        ? '??????????????????��????????'
        : '??????????????????��????????');
    router.push('/kcg/storeMgmt/credit/index');
  } catch (e: any) {
    createMessage.error(e?.message || '??????');
  } finally {
    submitting.value = false;
  }
}

/* ---------------- ?????? ---------------- */

function tone(value?: string): { bg: string; fg: string } {
  if (value === 'approved') return { bg: '#e7f7ee', fg: '#1f9d57' };
  if (value === 'pending') return { bg: '#fff4e5', fg: '#d48806' };
  if (value === 'rejected') return { bg: '#ffecec', fg: '#cf1322' };
  if (value === 'returned') return { bg: '#fff1f0', fg: '#d46b08' };
  return { bg: '#f2f3f7', fg: '#6b7280' };
}

const statusTone = computed(() => tone(info.value.status));

const metrics = computed(() => [
  { l: '??????', v: lb(applyStatusMap, info.value.status), s: statusTone.value },
  { l: '???????', v: info.value.storeName || '??', s: { bg: '#ede9fe', fg: '#6d5ae6' } },
  { l: '??????', v: info.value.companyName || '??', s: { bg: '#ede9fe', fg: '#6d5ae6' } },
  { l: '??????', v: info.value.applyLimit != null ? `$${Number(info.value.applyLimit).toLocaleString()}` : '??', s: { bg: '#ede9fe', fg: '#6d5ae6' } },
  { l: '????????', v: info.value.applyTerm || '??', s: { bg: '#ede9fe', fg: '#6d5ae6' } },
]);

/** ??????�??????????????��????????????????(BUG-04) */
const accountOpened = computed(() => {
  const s = String(info.value.accountStatus || info.value.storeAccountStatus || '').toLowerCase();
  return s === 'opened' || s === '?????';
});
const checkRows = computed(() => [
  {
    item: '????????',
    material: accountOpened.value ? '?????????' : '????????',
    ok: accountOpened.value,
    tip: accountOpened.value ? '?????????????' : '?????��????????????/????��??????????????',
  },
  { item: '��??��?', material: `${(info.value.tradeRefs || []).length} ????`, ok: false, tip: '????????��????' },
  { item: '???????', material: '??????????', ok: !!info.value.signedAuth, tip: info.value.signedAuth ? '?????' : '??????��???' },
]);
const checkColumns = [
  { title: '??????', dataIndex: 'item', width: 140 },
  { title: '??????', dataIndex: 'material' },
  { title: '??????', key: 'result', width: 200 },
];

function fmt(v: any) {
  if (v === undefined || v === null || v === '') return '-';
  return v;
}

onMounted(load);
</script>

<template>
  <div class="ca-page" v-loading="loading">
    <div class="ca-head">
      <div class="ca-head-left">
        <span class="ca-back" @click="router.push('/kcg/storeMgmt/credit/index')">?? ?????????��?</span>
        <h1 class="ca-title">???????????</h1>
        <div class="ca-sub">
          <span class="ca-chip" :style="{ background: statusTone.bg, color: statusTone.fg }">
            {{ lb(applyStatusMap, info.status) }}
          </span>
          <span class="ca-chip plain">{{ info.applyNo || '????????' }}</span>
        </div>
      </div>
      <div v-if="info.status === 'pending'" class="ca-actions">
        <a-button :loading="submitting" @click="doAudit('return')">??????</a-button>
        <a-button danger :loading="submitting" @click="doAudit('reject')">???</a-button>
        <a-button type="primary" class="ok" :loading="submitting" @click="doAudit('approve')">???????</a-button>
      </div>
      <div v-else class="ca-actions">
        <a-button @click="router.push(`/kcg/storeMgmt/credit/detail?id=${info.id}`)">????</a-button>
      </div>
    </div>

    <div class="ca-metrics">
      <div v-for="m in metrics" :key="m.l" class="ca-metric">
        <div class="l">{{ m.l }}</div>
        <div class="n" :style="{ color: m.s.fg }">{{ m.v }}</div>
      </div>
    </div>

    <div class="ca-card">
      <div class="ca-card-head">
        <div class="ca-card-title">???????</div>
        <div class="ca-card-sub">??????????????????????????????</div>
      </div>
      <a-table
        :pagination="false"
        size="small"
        row-key="item"
        :data-source="checkRows"
        :columns="checkColumns"
      >
        <template #bodyCell="{ column, record }">
          <template v-if="column.key === 'result'">
            <span class="ca-chip" :style="record.ok
              ? { background: '#e7f7ee', color: '#1f9d57' }
              : { background: '#fff4e5', color: '#d48806' }">
              {{ record.ok ? '????' : '?????' }}
            </span>
            <span class="ca-check-tip">{{ record.tip }}</span>
          </template>
        </template>
      </a-table>
    </div>

    <div class="ca-card">
      <div class="ca-card-head">
        <div class="ca-card-title">???????</div>
      </div>
      <div class="ca-grid">
        <div class="ca-cell"><div class="k">??????</div><div class="v">{{ fmt(info.companyName) }}</div></div>
        <div class="ca-cell"><div class="k">???????</div><div class="v">{{ fmt(info.storeName) }}</div></div>
        <div class="ca-cell"><div class="k">?????? / USD</div><div class="v">{{ info.applyLimit != null ? `$${Number(info.applyLimit).toLocaleString()}` : '-' }}</div></div>
        <div class="ca-cell"><div class="k">????????</div><div class="v">{{ fmt(info.applyTerm) }}</div></div>
        <div class="ca-cell wide"><div class="k">???????</div><div class="v">{{ fmt(info.reason || info.remark) }}</div></div>
      </div>
    </div>

    <div class="ca-card">
      <div class="ca-card-head">
        <div class="ca-card-title">???????</div>
        <div class="ca-card-sub">?????????????????????</div>
      </div>
      <div class="ca-grid">
        <div class="ca-cell"><div class="k">?????? / USD</div><a-input-number v-model:value="form.approvedLimit" :min="0" style="width:100%" /></div>
        <div class="ca-cell"><div class="k">???????</div><a-input v-model:value="form.approvedTerm" /></div>
        <div class="ca-cell"><div class="k">??��????</div><a-input v-model:value="form.effectiveDate" placeholder="YYYY-MM-DD" /></div>
        <div class="ca-cell"><div class="k">????????</div><a-input v-model:value="form.expireDate" placeholder="YYYY-MM-DD" /></div>
        <div class="ca-cell wide"><div class="k">??????</div><a-input v-model:value="form.overLimitHandle" /></div>
      </div>
      <div class="ca-field-label">???????</div>
      <a-textarea v-model:value="form.auditOpinion" :rows="4" placeholder="????��????????????��????????????????? / ��?????????????��????" />
      <div class="ca-tip">
        <b>?????</b>?????? = ???????????????????????????<b>?????</b>???????????????��???
      </div>
    </div>
  </div>
</template>

<style scoped lang="scss">
.ca-page {
  --ca-primary: #8b7cf6;
  --ca-primary-dark: #6d5ae6;
  --ca-border: #e8e0ff;
  box-sizing: border-box;
  min-height: 100%;
  height: auto;
  overflow: visible;
  padding: 18px 20px 28px;
  background: linear-gradient(180deg, #f7f5ff 0%, #faf8ff 100%);
  color: #4b4664;
  -webkit-overflow-scrolling: touch;
}

.ca-head {
  display: flex;
  align-items: flex-start;
  justify-content: space-between;
  gap: 12px;
  background: #fff;
  border: 1px solid var(--ca-border);
  border-radius: 14px;
  padding: 16px 20px;
  margin-bottom: 12px;
  box-shadow: 0 4px 18px rgba(109, 90, 230, 0.06);
}
.ca-back { font-size: 13px; color: #6b6588; cursor: pointer; }
.ca-back:hover { color: var(--ca-primary-dark); }
.ca-title { margin: 6px 0 10px; font-size: 22px; font-weight: 800; color: #3d3960; }
.ca-sub { display: flex; gap: 8px; flex-wrap: wrap; }
.ca-chip {
  display: inline-flex;
  align-items: center;
  height: 24px;
  padding: 0 10px;
  border-radius: 999px;
  font-size: 12px;
  font-weight: 700;
  margin-right: 8px;
}
.ca-chip.plain { background: #f5f2ff; color: var(--ca-primary-dark); }
.ca-check-tip { font-size: 12px; color: #9a95b0; }
.ca-actions { display: flex; gap: 8px; flex-shrink: 0; }
.ok { background: #1f9d57 !important; border-color: #1f9d57 !important; }

.ca-metrics {
  display: grid;
  grid-template-columns: repeat(5, 1fr);
  gap: 12px;
  margin-bottom: 12px;
}
.ca-metric {
  background: #fff;
  border: 1px solid var(--ca-border);
  border-left: 3px solid var(--ca-primary);
  border-radius: 12px;
  padding: 14px 16px;
  min-width: 0;
}
.ca-metric .l { font-size: 12px; color: #8b86a5; }
.ca-metric .n {
  font-size: 16px;
  font-weight: 800;
  margin-top: 6px;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.ca-card {
  background: #fff;
  border: 1px solid var(--ca-border);
  border-radius: 14px;
  padding: 4px 20px 20px;
  margin-bottom: 12px;
}
.ca-card-head {
  display: flex;
  align-items: baseline;
  gap: 10px;
  padding: 16px 0 12px;
}
.ca-card-title { font-size: 15px; font-weight: 700; color: #3d3960; }
.ca-card-sub { font-size: 12px; color: #9a95b0; }

.ca-grid { display: grid; grid-template-columns: repeat(4, 1fr); gap: 12px; }
.ca-cell {
  background: #fbfaff;
  border: 1px solid #f0ecfb;
  border-radius: 10px;
  padding: 10px 12px;
  min-width: 0;
}
.ca-cell.wide { grid-column: span 2; }
.ca-cell .k { font-size: 12px; color: #9a95b0; margin-bottom: 5px; }
.ca-cell .v { font-size: 13px; font-weight: 600; color: #3d3960; word-break: break-all; line-height: 1.6; }

.ca-field-label { font-size: 12px; color: #9a95b0; margin: 14px 0 6px; }

.ca-tip {
  margin-top: 10px;
  background: #f5f2ff;
  border: 1px dashed var(--ca-primary);
  border-radius: 10px;
  padding: 10px 14px;
  font-size: 12px;
  color: #5a5480;
  line-height: 1.7;
}

@media (max-width: 1400px) {
  .ca-metrics { grid-template-columns: repeat(3, 1fr); }
  .ca-grid { grid-template-columns: repeat(2, 1fr); }
}
@media (max-width: 900px) {
  .ca-head { flex-direction: column; }
}
</style>

<style lang="scss">
.ca-card :deep(.ant-table-thead > tr > th) { background: #faf9ff; font-weight: 600; color: #5a5480; }
.ca-card :deep(.ant-table-tbody > tr > td) { font-size: 13px; }
</style>