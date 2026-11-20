<script lang="ts" setup>
import { computed, onMounted, ref } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import { useMessage } from '@kingcmaioa/hooks';
import { getCreditInfo } from '#/api/kcg/storeMgmt';
import { accountMap, applyStatusMap, lb } from '../helper/labels';

defineOptions({ name: 'KcgCreditDetail' });

const route = useRoute();
const router = useRouter();
const { createMessage } = useMessage();
const loading = ref(false);
const info = ref<any>({});

const id = computed(() => String(route.query.id || ''));
const status = computed(() => String(info.value.status || 'draft'));
const isPending = computed(() => status.value === 'pending');
const isEditable = computed(() => ['draft', 'returned', 'rejected'].includes(status.value));

function tone(value?: string): { bg: string; fg: string } {
  if (value === 'approved') return { bg: '#e7f7ee', fg: '#1f9d57' };
  if (value === 'pending') return { bg: '#fff4e5', fg: '#d48806' };
  if (value === 'rejected') return { bg: '#ffecec', fg: '#cf1322' };
  if (value === 'returned') return { bg: '#fff1f0', fg: '#d46b08' };
  return { bg: '#f2f3f7', fg: '#6b7280' };
}
const statusTone = computed(() => tone(status.value));

const stepCurrent = computed(() => {
  if (status.value === 'approved') return 2;
  if (status.value === 'pending') return 1;
  return 0;
});

const asked = computed(() => {
  const a = Number(info.value.applyLimit || 0);
  const t = info.value.applyTerm || '';
  return a > 0 || t ? `$${a.toLocaleString()}${t ? ` · ${t}` : ''}` : '—';
});

const got = computed(() => {
  if (status.value !== 'approved') return '—';
  const a = Number(info.value.approvedLimit || 0);
  const t = info.value.approvedTerm || '';
  return `$${a.toLocaleString()}${t ? ` · ${t}` : ''}`;
});

const metrics = computed(() => [
  { l: '申请状态', v: lb(applyStatusMap, status.value), s: statusTone.value },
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
  { item: '贸易参考', material: `${(info.value.tradeRefs || []).length} 家公司`, ok: (info.value.tradeRefs || []).length > 0, tip: (info.value.tradeRefs || []).length > 0 ? '已提供贸易参考' : '未提供贸易参考' },
  { item: '申请签署', material: '信用申请附件', ok: !!info.value.signedAuth, tip: info.value.signedAuth ? '已签署' : '申请人未签署' },
]);
const checkColumns = [
  { title: '核验项', dataIndex: 'item', width: 140 },
  { title: '提交资料', dataIndex: 'material' },
  { title: '核验结果', key: 'result', width: 220 },
];

const refColumns = [
  { title: '公司名称', dataIndex: 'companyName' },
  { title: '联系人', dataIndex: 'contactName', width: 130 },
  { title: '电话', dataIndex: 'phone', width: 150 },
  { title: '邮箱', dataIndex: 'email', width: 200 },
  { title: '合作年限', dataIndex: 'coopYears', width: 110 },
];

const hasAudit = computed(() => !!(info.value.auditUser || info.value.auditTime || info.value.auditOpinion));

function goStore() {
  if (info.value.storeId) router.push(`/kcg/storeMgmt/store/detail?id=${info.value.storeId}`);
}
function goCustomer() {
  if (info.value.customerId) router.push(`/kcg/customerCenter?openId=${info.value.customerId}`);
}

async function load() {
  if (!id.value) {
    createMessage.error('缺少申请ID');
    return;
  }
  loading.value = true;
  try {
    const res: any = await getCreditInfo(id.value);
    const row = res?.data?.info || res?.data || res || {};
    if (!row?.id && !row?.applyNo) {
      createMessage.error('加载信用申请失败');
      info.value = {};
      return;
    }
    info.value = row;
  } catch {
    createMessage.error('加载信用申请失败');
  } finally {
    loading.value = false;
  }
}

onMounted(load);
</script>

<template>
  <div class="cd-page" v-loading="loading">
    <div class="cd-head">
      <div class="cd-head-left">
        <span class="cd-back" @click="router.push('/kcg/storeMgmt/credit/index')">← 返回授信列表</span>
        <h1 class="cd-title">信用申请详情</h1>
        <div class="cd-sub">
          <span class="cd-chip" :style="{ background: statusTone.bg, color: statusTone.fg }">
            {{ lb(applyStatusMap, status) }}
          </span>
          <span class="cd-chip plain">{{ info.applyNo || '无申请编号' }}</span>
        </div>
      </div>
      <div class="cd-actions">
        <a-button v-if="info.storeId" @click="goStore">查看门店</a-button>
        <a-button v-if="info.customerId" @click="goCustomer">查看客户</a-button>
        <a-button v-if="isEditable" :type="isPending ? 'default' : 'primary'" @click="router.push(`/kcg/storeMgmt/credit/form?id=${id}`)">
          编辑
        </a-button>
        <a-button v-if="isPending" type="primary" class="ok" @click="router.push(`/kcg/storeMgmt/credit/audit?id=${id}`)">
          去审核
        </a-button>
      </div>
    </div>

    <div class="cd-card">
      <div class="cd-steps">
        <a-steps size="small" :current="stepCurrent" :status="status === 'rejected' ? 'error' : 'process'">
          <a-step title="提交申请" description="填写额度账期与贸易参考" />
          <a-step title="授信审核" description="核验贸易记录与签署文件" />
          <a-step
            :title="status === 'approved' ? '授信通过' : status === 'rejected' ? '授信拒绝' : '待审批结论'"
            :description="status === 'approved' ? '交易方式变为额度账期' : '批准后在额度内可下账期单'"
          />
        </a-steps>
      </div>
    </div>

    <div class="cd-cmp">
      <div class="cd-cmp-cell ask">
        <div class="l">申请</div>
        <div class="n">{{ asked }}</div>
      </div>
      <div class="cd-cmp-arrow">→</div>
      <div class="cd-cmp-cell got" :class="{ yes: status === 'approved' }">
        <div class="l">获批</div>
        <div class="n">{{ got }}</div>
      </div>
    </div>

    <div class="cd-metrics">
      <div v-for="m in metrics" :key="m.l" class="cd-metric">
        <div class="l">{{ m.l }}</div>
        <div class="n" :style="{ color: m.s.fg }">{{ m.v }}</div>
      </div>
    </div>

    <div class="cd-card">
      <div class="cd-card-head">
        <div class="cd-card-title">资信核验</div>
        <div class="cd-card-sub">黄色标记项需人工核实后再做审批结论</div>
      </div>
      <a-table :pagination="false" size="small" row-key="item" :data-source="checkRows" :columns="checkColumns">
        <template #bodyCell="{ column, record }">
          <template v-if="column.key === 'result'">
            <span
              class="cd-chip"
              :style="record.ok ? { background: '#e7f7ee', color: '#1f9d57' } : { background: '#fff4e5', color: '#d48806' }"
            >
              {{ record.ok ? '已核对' : '待核实' }}
            </span>
            <span class="cd-check-tip">{{ record.tip }}</span>
          </template>
        </template>
      </a-table>

      <div class="cd-card-head" style="padding-top: 18px">
        <div class="cd-card-title">贸易参考（{{ (info.tradeRefs || []).length }}）</div>
        <div class="cd-card-sub">申请人提供的上游合作公司，用于核验付款记录</div>
      </div>
      <a-empty v-if="!(info.tradeRefs || []).length" description="未提供贸易参考" />
      <a-table
        v-else
        :pagination="false"
        size="small"
        row-key="id"
        :data-source="info.tradeRefs"
        :columns="refColumns"
      />
    </div>

    <div class="cd-card">
      <div class="cd-card-head">
        <div class="cd-card-title">申请信息</div>
      </div>
      <div class="cd-grid">
        <div class="cd-cell"><div class="k">客户公司</div><div class="v">{{ info.companyName || '—' }}</div></div>
        <div class="cd-cell"><div class="k">适用门店</div><div class="v">{{ info.storeName || '—' }}</div></div>
        <div class="cd-cell">
          <div class="k">当前授信 / 开户</div>
          <div class="v">
            {{ lb(accountMap, info.accountStatus || 'profile') }}
            <template v-if="info.tradeMethod"> · {{ info.tradeMethod }}</template>
          </div>
        </div>
        <div class="cd-cell">
          <div class="k">申请人</div>
          <div class="v">{{ info.applicant || '—' }}<template v-if="info.applyTime"> · {{ info.applyTime }}</template></div>
        </div>
        <div class="cd-cell"><div class="k">预估月采购额 / USD</div><div class="v">{{ info.estMonthly != null ? `$${Number(info.estMonthly).toLocaleString()}` : '—' }}</div></div>
        <div class="cd-cell"><div class="k">银行信息</div><div class="v">{{ info.bankInfo || '—' }}</div></div>
        <div class="cd-cell"><div class="k">申请说明</div><div class="v">{{ info.reason || '—' }}</div></div>
        <div class="cd-cell"><div class="k">申请附件</div><div class="v">{{ info.attCreditForm || '—' }}</div></div>
        <div class="cd-cell">
          <div class="k">是否签署</div>
          <div class="v">
            <span class="cd-chip" :style="info.signedAuth ? { background: '#e7f7ee', color: '#1f9d57' } : { background: '#fff4e5', color: '#d48806' }">
              {{ info.signedAuth ? '已签署' : '未签署' }}
            </span>
          </div>
        </div>
      </div>
    </div>

    <div class="cd-card">
      <div class="cd-card-head">
        <div class="cd-card-title">审批结果 / 审核记录</div>
        <div class="cd-card-sub">批准后交易方式将变为额度账期</div>
      </div>
      <div class="cd-grid">
        <div class="cd-cell highlight">
          <div class="k">批准额度 / USD</div>
          <div class="v">{{ status === 'approved' && info.approvedLimit != null ? `$${Number(info.approvedLimit).toLocaleString()}` : '—' }}</div>
        </div>
        <div class="cd-cell highlight">
          <div class="k">批准账期</div>
          <div class="v">{{ status === 'approved' ? (info.approvedTerm || '—') : '—' }}</div>
        </div>
        <div class="cd-cell"><div class="k">生效日期</div><div class="v">{{ status === 'approved' ? (info.effectiveDate || '—') : '—' }}</div></div>
        <div class="cd-cell"><div class="k">到期日期</div><div class="v">{{ status === 'approved' ? (info.expireDate || '—') : '—' }}</div></div>
        <div class="cd-cell wide"><div class="k">超额处理</div><div class="v">{{ status === 'approved' ? (info.overLimitHandle || '—') : '—' }}</div></div>
        <div class="cd-cell"><div class="k">审核人</div><div class="v">{{ hasAudit ? (info.auditUser || '—') : '—' }}</div></div>
        <div class="cd-cell"><div class="k">审核时间</div><div class="v">{{ hasAudit ? (info.auditTime || '—') : '—' }}</div></div>
        <div class="cd-cell wide"><div class="k">审批意见</div><div class="v">{{ hasAudit ? (info.auditOpinion || '—') : '尚未审核' }}</div></div>
      </div>
      <div class="cd-tip">
        <b>批准后：</b>交易方式 = 额度账期，可在额度内提交账期订单。<b>拒绝后：</b>门店仍可使用预付款下单。
        <template v-if="isEditable"> 当前申请可修改后重新提交。</template>
      </div>
    </div>
  </div>
</template>

<style scoped lang="scss">
.cd-page {
  --cd-primary: #8b7cf6;
  --cd-primary-dark: #6d5ae6;
  --cd-border: #e8e0ff;
  min-height: 100%;
  padding: 18px 20px 28px;
  background: linear-gradient(180deg, #f7f5ff 0%, #faf8ff 100%);
  color: #4b4664;
}

.cd-head {
  display: flex;
  align-items: flex-start;
  justify-content: space-between;
  gap: 12px;
  background: #fff;
  border: 1px solid var(--cd-border);
  border-radius: 14px;
  padding: 16px 20px;
  margin-bottom: 12px;
  box-shadow: 0 4px 18px rgba(109, 90, 230, 0.06);
}
.cd-back { font-size: 13px; color: #6b6588; cursor: pointer; }
.cd-back:hover { color: var(--cd-primary-dark); }
.cd-title { margin: 6px 0 10px; font-size: 22px; font-weight: 800; color: #3d3960; }
.cd-sub { display: flex; gap: 8px; flex-wrap: wrap; }
.cd-chip {
  display: inline-flex;
  align-items: center;
  height: 24px;
  padding: 0 10px;
  border-radius: 999px;
  font-size: 12px;
  font-weight: 700;
  white-space: nowrap;
}
.cd-chip.plain { background: #f5f2ff; color: var(--cd-primary-dark); }
.cd-check-tip { font-size: 12px; color: #9a95b0; }
.cd-actions { display: flex; gap: 8px; flex-shrink: 0; flex-wrap: wrap; }
.ok { background: #1f9d57 !important; border-color: #1f9d57 !important; }

.cd-card {
  background: #fff;
  border: 1px solid var(--cd-border);
  border-radius: 14px;
  padding: 4px 20px 20px;
  margin-bottom: 12px;
}
.cd-card-head { display: flex; align-items: baseline; gap: 10px; padding: 16px 0 12px; }
.cd-card-title { font-size: 15px; font-weight: 700; color: #3d3960; }
.cd-card-sub { font-size: 12px; color: #9a95b0; }

.cd-steps { padding: 16px 8px 8px; }

/* 申请 vs 获批 对比条 */
.cd-cmp {
  display: flex;
  align-items: stretch;
  gap: 10px;
  margin-bottom: 12px;
}
.cd-cmp-cell {
  flex: 1;
  padding: 12px 16px;
  border-radius: 12px;
  border: 1px solid var(--cd-border);
  background: #fff;
  min-width: 0;
}
.cd-cmp-cell .l { font-size: 12px; color: #8b86a5; }
.cd-cmp-cell .n { font-size: 18px; font-weight: 800; margin-top: 4px; white-space: nowrap; overflow: hidden; text-overflow: ellipsis; }
.cd-cmp-cell.ask .n { color: var(--cd-primary-dark); }
.cd-cmp-cell.got .n { color: #9a95b0; }
.cd-cmp-cell.got.yes { background: #f4fcf7; border-color: #d6f0e2; }
.cd-cmp-cell.got.yes .n { color: #1f9d57; }
.cd-cmp-arrow {
  display: flex;
  align-items: center;
  font-size: 20px;
  color: #b7aef0;
  padding: 0 2px;
}

.cd-metrics {
  display: grid;
  grid-template-columns: repeat(5, 1fr);
  gap: 12px;
  margin-bottom: 12px;
}
.cd-metric {
  background: #fff;
  border: 1px solid var(--cd-border);
  border-left: 3px solid var(--cd-primary);
  border-radius: 12px;
  padding: 14px 16px;
  min-width: 0;
}
.cd-metric .l { font-size: 12px; color: #8b86a5; }
.cd-metric .n {
  font-size: 16px;
  font-weight: 800;
  margin-top: 6px;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.cd-grid { display: grid; grid-template-columns: repeat(4, 1fr); gap: 12px; }
.cd-cell {
  background: #fbfaff;
  border: 1px solid #f0ecfb;
  border-radius: 10px;
  padding: 10px 12px;
  min-width: 0;
}
.cd-cell.wide { grid-column: span 2; }
.cd-cell.highlight { background: #f4fcf7; border-color: #d6f0e2; }
.cd-cell .k { font-size: 12px; color: #9a95b0; margin-bottom: 5px; }
.cd-cell .v { font-size: 13px; font-weight: 600; color: #3d3960; word-break: break-all; line-height: 1.6; }

.cd-tip {
  margin-top: 12px;
  background: #f5f2ff;
  border: 1px dashed var(--cd-primary);
  border-radius: 10px;
  padding: 10px 14px;
  font-size: 12px;
  color: #5a5480;
  line-height: 1.7;
}

@media (max-width: 1400px) {
  .cd-metrics { grid-template-columns: repeat(3, 1fr); }
  .cd-grid { grid-template-columns: repeat(2, 1fr); }
}
@media (max-width: 900px) {
  .cd-head { flex-direction: column; }
  .cd-cmp { flex-direction: column; }
  .cd-cmp-arrow { transform: rotate(90deg); justify-content: center; }
}
</style>

<style lang="scss">
.cd-card :deep(.ant-table-thead > tr > th) { background: #faf9ff; font-weight: 600; color: #5a5480; }
.cd-card :deep(.ant-table-tbody > tr > td) { font-size: 13px; }
</style>
