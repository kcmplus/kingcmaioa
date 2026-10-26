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
  overLimitHandle: '限制提交账期订单',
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
    form.overLimitHandle = info.value.overLimitHandle || '限制提交账期订单';
  } finally {
    loading.value = false;
  }
}

async function doAudit(action: 'approve' | 'reject' | 'return') {
  if (!info.value.id) return;
  if (action === 'approve' && (form.approvedLimit == null || !form.approvedTerm)) {
    createMessage.error('请填写批准额度与账期');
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
      ? '已批准授信'
      : action === 'reject'
        ? '已拒绝，申请已回退为草稿（数据保留）'
        : '已退回，申请已回退为草稿（数据保留）');
    router.push('/kcg/storeMgmt/credit/index');
  } catch (e: any) {
    createMessage.error(e?.message || '审核失败');
  } finally {
    submitting.value = false;
  }
}

/* ---------------- 展示辅助 ---------------- */

function tone(value?: string): { bg: string; fg: string } {
  if (value === 'approved') return { bg: '#e7f7ee', fg: '#1f9d57' };
  if (value === 'pending') return { bg: '#fff4e5', fg: '#d48806' };
  if (value === 'rejected') return { bg: '#ffecec', fg: '#cf1322' };
  if (value === 'returned') return { bg: '#fff1f0', fg: '#d46b08' };
  return { bg: '#f2f3f7', fg: '#6b7280' };
}

const statusTone = computed(() => tone(info.value.status));

const metrics = computed(() => [
  { l: '申请状态', v: lb(applyStatusMap, info.value.status), s: statusTone.value },
  { l: '适用门店', v: info.value.storeName || '—', s: { bg: '#ede9fe', fg: '#6d5ae6' } },
  { l: '客户公司', v: info.value.companyName || '—', s: { bg: '#ede9fe', fg: '#6d5ae6' } },
  { l: '申请额度', v: info.value.applyLimit != null ? `$${Number(info.value.applyLimit).toLocaleString()}` : '—', s: { bg: '#ede9fe', fg: '#6d5ae6' } },
  { l: '申请账期', v: info.value.applyTerm || '—', s: { bg: '#ede9fe', fg: '#6d5ae6' } },
]);

/** 资信核验：按门店实际开户状态判断，禁止默认“已开户”(BUG-04) */
const accountOpened = computed(() => {
  const s = String(info.value.accountStatus || info.value.storeAccountStatus || '').toLowerCase();
  return s === 'opened' || s === '已开户';
});
const checkRows = computed(() => [
  {
    item: '开户主体',
    material: accountOpened.value ? '已开户档案' : '开户档案',
    ok: accountOpened.value,
    tip: accountOpened.value ? '该门店已完成开户' : '门店尚未开户（仅建档/审核中），不可视为已核对',
  },
  { item: '贸易参考', material: `${(info.value.tradeRefs || []).length} 家公司`, ok: false, tip: '需人工核实贸易记录' },
  { item: '申请签署', material: '信用申请附件', ok: !!info.value.signedAuth, tip: info.value.signedAuth ? '已签署' : '申请人未签署' },
]);
const checkColumns = [
  { title: '核验项', dataIndex: 'item', width: 140 },
  { title: '提交资料', dataIndex: 'material' },
  { title: '核验结果', key: 'result', width: 200 },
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
        <span class="ca-back" @click="router.push('/kcg/storeMgmt/credit/index')">← 返回授信列表</span>
        <h1 class="ca-title">授信申请审核</h1>
        <div class="ca-sub">
          <span class="ca-chip" :style="{ background: statusTone.bg, color: statusTone.fg }">
            {{ lb(applyStatusMap, info.status) }}
          </span>
          <span class="ca-chip plain">{{ info.applyNo || '无申请编号' }}</span>
        </div>
      </div>
      <div v-if="info.status === 'pending'" class="ca-actions">
        <a-button :loading="submitting" @click="doAudit('return')">退回补充</a-button>
        <a-button danger :loading="submitting" @click="doAudit('reject')">拒绝</a-button>
        <a-button type="primary" class="ok" :loading="submitting" @click="doAudit('approve')">批准授信</a-button>
      </div>
      <div v-else class="ca-actions">
        <a-button @click="router.push(`/kcg/storeMgmt/credit/detail?id=${info.id}`)">详情</a-button>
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
        <div class="ca-card-title">资信核验</div>
        <div class="ca-card-sub">黄色标记项需人工核实后再做审批结论</div>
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
              {{ record.ok ? '已核对' : '待核实' }}
            </span>
            <span class="ca-check-tip">{{ record.tip }}</span>
          </template>
        </template>
      </a-table>
    </div>

    <div class="ca-card">
      <div class="ca-card-head">
        <div class="ca-card-title">申请信息</div>
      </div>
      <div class="ca-grid">
        <div class="ca-cell"><div class="k">客户公司</div><div class="v">{{ fmt(info.companyName) }}</div></div>
        <div class="ca-cell"><div class="k">适用门店</div><div class="v">{{ fmt(info.storeName) }}</div></div>
        <div class="ca-cell"><div class="k">申请额度 / USD</div><div class="v">{{ info.applyLimit != null ? `$${Number(info.applyLimit).toLocaleString()}` : '-' }}</div></div>
        <div class="ca-cell"><div class="k">申请账期</div><div class="v">{{ fmt(info.applyTerm) }}</div></div>
        <div class="ca-cell wide"><div class="k">申请说明</div><div class="v">{{ fmt(info.reason || info.remark) }}</div></div>
      </div>
    </div>

    <div class="ca-card">
      <div class="ca-card-head">
        <div class="ca-card-title">审批结果</div>
        <div class="ca-card-sub">批准后交易方式将变为额度账期</div>
      </div>
      <div class="ca-grid">
        <div class="ca-cell"><div class="k">批准额度 / USD</div><a-input-number v-model:value="form.approvedLimit" :min="0" style="width:100%" /></div>
        <div class="ca-cell"><div class="k">批准账期</div><a-input v-model:value="form.approvedTerm" /></div>
        <div class="ca-cell"><div class="k">生效日期</div><a-input v-model:value="form.effectiveDate" placeholder="YYYY-MM-DD" /></div>
        <div class="ca-cell"><div class="k">到期日期</div><a-input v-model:value="form.expireDate" placeholder="YYYY-MM-DD" /></div>
        <div class="ca-cell wide"><div class="k">超额处理</div><a-input v-model:value="form.overLimitHandle" /></div>
      </div>
      <div class="ca-field-label">审批意见</div>
      <a-textarea v-model:value="form.auditOpinion" :rows="4" placeholder="请填写审批意见，例如：额度与账期按申请批准 / 贸易记录不足，建议下调额度" />
      <div class="ca-tip">
        <b>批准后：</b>交易方式 = 额度账期，可在额度内提交账期订单。<b>拒绝后：</b>门店仍可使用预付款下单。
      </div>
    </div>
  </div>
</template>

<style scoped lang="scss">
.ca-page {
  --ca-primary: #8b7cf6;
  --ca-primary-dark: #6d5ae6;
  --ca-border: #e8e0ff;
  min-height: 100%;
  padding: 18px 20px 28px;
  background: linear-gradient(180deg, #f7f5ff 0%, #faf8ff 100%);
  color: #4b4664;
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