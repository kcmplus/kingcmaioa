<script lang="ts" setup>
import { computed } from 'vue';

defineOptions({ name: 'KcgCustStatementDetail' });

const props = withDefaults(
  defineProps<{
    statement?: Recordable;
    lines?: Recordable[];
    invoiceSoMap?: Recordable;
  }>(),
  {
    statement: () => ({}),
    lines: () => [],
    invoiceSoMap: () => ({}),
  },
);

const emit = defineEmits<{
  (e: 'mark-sent'): void;
  (e: 'confirm'): void;
  (e: 'recall'): void;
  (e: 'open-invoice', id: string): void;
  (e: 'open-credit-memo', id: string): void;
  (e: 'open-so', ref: Recordable): void;
  (e: 'print'): void;
  (e: 'export-pdf'): void;
}>();

const statusMap: Recordable = {
  pending_send: '待发送',
  pending_confirm: '待确认',
  confirmed: '已确认',
};
const docTypeMap: Recordable = {
  invoice: 'Invoice',
  credit_memo: 'Credit Memo',
  payment: 'Payment',
};

const status = computed(() => String(props.statement?.status || 'pending_send'));
const stepCurrent = computed(() => {
  if (status.value === 'confirmed') return 3;
  if (status.value === 'pending_confirm') return 2;
  return 1;
});

const invoiceAmount = computed(() => Number(props.statement?.invoiceAmount ?? 0));
const cmAmount = computed(() => Number(props.statement?.cmAmount ?? 0));
const paymentAmount = computed(() => Number(props.statement?.paymentAmount ?? 0));
const openingBalance = computed(() => Number(props.statement?.openingBalance ?? 0));
const closingBalance = computed(() => Number(props.statement?.closingBalance ?? 0));

function money(v: any) {
  return Number(v || 0).toFixed(2);
}

function fmtDate(v: any) {
  if (!v) return '—';
  const d = new Date(v);
  if (Number.isNaN(d.getTime())) return String(v).slice(0, 10);
  const p = (n: number) => String(n).padStart(2, '0');
  return `${d.getFullYear()}-${p(d.getMonth() + 1)}-${p(d.getDate())}`;
}

function docChipClass(docType?: string) {
  if (docType === 'credit_memo') return 'orange';
  if (docType === 'payment') return 'green';
  return 'blue';
}

function docClickable(record: Recordable) {
  return ['invoice', 'credit_memo'].includes(record?.docType) && !!record?.docId;
}

function openDoc(record: Recordable) {
  if (record?.docType === 'invoice' && record?.docId) emit('open-invoice', record.docId);
  else if (record?.docType === 'credit_memo' && record?.docId) emit('open-credit-memo', record.docId);
}

function soRef(record: Recordable) {
  if (record?.docType !== 'invoice' || !record?.docId) return null;
  return (props.invoiceSoMap || {})[record.docId] || null;
}

const columns = [
  { title: '日期', key: 'lineDate', width: 105 },
  { title: '单据类型', key: 'docType', width: 125 },
  { title: '单据编号', key: 'docNo' },
  { title: '来源门店订单', key: 'soNo', width: 150 },
  { title: '门店', dataIndex: 'storeName', key: 'storeName', width: 130 },
  { title: '借方应收', key: 'debitAmount', width: 105, align: 'right' as const },
  { title: '贷方抵扣', key: 'creditAmount', width: 105, align: 'right' as const },
  { title: '余额', key: 'balance', width: 105, align: 'right' as const },
];
</script>

<template>
  <div class="kcg-dv st-detail">
    <div class="kcg-dv-head">
      <div style="min-width: 0">
        <div class="kcg-dv-no">{{ statement.statementNo || '—' }}</div>
        <div class="kcg-dv-sub">
          <span>客户公司：<b>{{ statement.companyName || '—' }}</b></span>
          <span>账期：<b>{{ statement.billPeriod || '—' }}</b></span>
          <span>对账日期：<b>{{ fmtDate(statement.statementDate) }}</b></span>
        </div>
      </div>
      <div style="display: flex; align-items: center; gap: 8px; flex-shrink: 0">
        <a-button size="small" @click="emit('print')">打印结算单</a-button>
        <a-button size="small" @click="emit('export-pdf')">导出 PDF</a-button>
        <span
          class="kcg-dv-chip"
          :class="status === 'confirmed' ? 'green' : status === 'pending_confirm' ? 'blue' : 'orange'"
        >
          {{ statusMap[status] || status }}
        </span>
      </div>
    </div>

    <div class="st-steps">
      <a-steps size="small" :current="stepCurrent">
        <a-step title="生成对账" description="按账期自动汇总" />
        <a-step title="已发送" description="发送客户对账" />
        <a-step title="待确认" description="等待客户确认" />
        <a-step title="已确认" description="本期对账完成" />
      </a-steps>
    </div>

    <div class="kcg-dv-stats cols-5">
      <div class="kcg-dv-stat">
        <div class="l">期初余额</div>
        <div class="n money">USD {{ money(openingBalance) }}</div>
      </div>
      <div class="kcg-dv-stat">
        <div class="l">本期发票（借）</div>
        <div class="n money">USD {{ money(invoiceAmount) }}</div>
      </div>
      <div class="kcg-dv-stat">
        <div class="l">贷项抵扣（贷）</div>
        <div class="n money">USD {{ money(cmAmount) }}</div>
      </div>
      <div class="kcg-dv-stat">
        <div class="l">本期收款（贷）</div>
        <div class="n money">USD {{ money(paymentAmount) }}</div>
      </div>
      <div class="kcg-dv-stat total">
        <div class="l">期末应收余额</div>
        <div class="n money">USD {{ money(closingBalance) }}</div>
      </div>
    </div>

    <div class="kcg-dv-section">
      <div class="kcg-dv-title">结算信息</div>
      <div class="kcg-dv-grid cols-3">
        <div class="kcg-dv-cell">
          <div class="k">客户公司</div>
          <div class="v">{{ statement.companyName || '—' }}</div>
        </div>
        <div class="kcg-dv-cell">
          <div class="k">账期</div>
          <div class="v mono">{{ statement.billPeriod || '—' }}</div>
        </div>
        <div class="kcg-dv-cell">
          <div class="k">单据模板</div>
          <div class="v">{{ statement.templateCode || 'KCG-03' }}</div>
        </div>
        <div class="kcg-dv-cell span3">
          <div class="k">关联门店（交易来源）</div>
          <div class="v">{{ statement.storeNames || '—' }}</div>
        </div>
        <div class="kcg-dv-cell">
          <div class="k">发票数</div>
          <div class="v">{{ statement.invoiceCount ?? (lines || []).filter((l) => l.docType === 'invoice').length }}</div>
        </div>
        <div class="kcg-dv-cell">
          <div class="k">Credit Memo 数</div>
          <div class="v">{{ statement.cmCount ?? (lines || []).filter((l) => l.docType === 'credit_memo').length }}</div>
        </div>
        <div class="kcg-dv-cell">
          <div class="k">生成时间</div>
          <div class="v">{{ fmtDate(statement.creatorTime) }}</div>
        </div>
      </div>
    </div>

    <div class="kcg-dv-section">
      <div class="kcg-dv-title">
        对账事件
        <span class="hint">按时间顺序逐笔滚动余额 · 点击单据编号可穿透查看</span>
      </div>
      <a-table
        class="kcg-dv-table"
        size="small"
        row-key="id"
        :pagination="false"
        :data-source="lines"
        :columns="columns"
        :scroll="{ x: 760 }"
      >
        <template #bodyCell="{ column, record }">
          <template v-if="column.key === 'lineDate'">{{ String(record.lineDate || '').slice(0, 10) }}</template>
          <template v-else-if="column.key === 'docType'">
            <span class="kcg-dv-chip small" :class="docChipClass(record.docType)">
              {{ docTypeMap[record.docType] || record.docType || '—' }}
            </span>
          </template>
          <template v-else-if="column.key === 'docNo'">
            <a v-if="docClickable(record)" class="mono-link" @click.prevent="openDoc(record)">
              {{ record.docNo || '—' }}
            </a>
            <span v-else class="mono">{{ record.docNo || '—' }}</span>
          </template>
          <template v-else-if="column.key === 'soNo'">
            <a v-if="soRef(record)?.soNo" class="mono-link" @click.prevent="emit('open-so', soRef(record))">
              {{ soRef(record)?.soNo }}
            </a>
            <span v-else class="st-zero">—</span>
          </template>
          <template v-else-if="column.key === 'debitAmount'">
            <span v-if="Number(record.debitAmount || 0) > 0" class="st-debit">
              +{{ money(record.debitAmount) }}
            </span>
            <span v-else class="st-zero">—</span>
          </template>
          <template v-else-if="column.key === 'creditAmount'">
            <span v-if="Number(record.creditAmount || 0) > 0" class="st-credit">
              −{{ money(record.creditAmount) }}
            </span>
            <span v-else class="st-zero">—</span>
          </template>
          <template v-else-if="column.key === 'balance'">
            <b class="st-balance">{{ money(record.balance) }}</b>
          </template>
        </template>
      </a-table>
    </div>

    <div class="kcg-dv-note">
      对账公式：<b>期末余额 = 期初 + 本期发票 − 贷项抵扣 − 本期收款</b>；
      其中贷项仅统计<b>已确认</b>的 Credit Memo，收款仅统计已登记的回款。
      <template v-if="status !== 'confirmed'">
        当前为「{{ statusMap[status] || status }}」，确认后本期对账锁定。
      </template>
    </div>

    <div class="kcg-dv-actions">
      <span class="lead">
        <template v-if="status === 'pending_send'">可发送给客户进行对账。</template>
        <template v-else-if="status === 'pending_confirm'">等待客户确认；如信息有误可撤回重发。</template>
        <template v-else>本期对账已锁定。</template>
      </span>
      <a-button v-if="status === 'pending_confirm'" @click="emit('recall')">撤回重发</a-button>
      <a-button
        v-if="status === 'pending_send'"
        type="primary"
        class="kcg-btn-primary"
        @click="emit('mark-sent')"
      >
        标记已发送
      </a-button>
      <a-button
        v-if="status === 'pending_confirm'"
        type="primary"
        class="kcg-btn-primary"
        @click="emit('confirm')"
      >
        客户确认
      </a-button>
    </div>
  </div>
</template>

<style scoped lang="scss">
@import '../../_shared/kcg-detail.scss';

.st-detail {
  --dv-primary: #7c6bf0;
}

.st-steps {
  margin: -4px 0 14px;
  padding: 14px 16px 6px;
  background: #fff;
  border: 1px solid #ebe9f1;
  border-radius: 12px;
}

.kcg-dv-stats.cols-5 {
  grid-template-columns: repeat(5, minmax(0, 1fr));
}
@media (max-width: 1100px) {
  .kcg-dv-stats.cols-5 {
    grid-template-columns: repeat(auto-fit, minmax(150px, 1fr));
  }
}

.kcg-dv-stat.total {
  background: linear-gradient(135deg, #f3efff 0%, #faf8ff 100%);
  border-left-color: var(--dv-primary);
}

.kcg-dv-chip.small {
  height: 22px;
  padding: 0 8px;
  font-size: 12px;
}

.mono,
.mono-link {
  font-family: 'SFMono-Regular', Consolas, monospace;
}
.mono-link {
  color: var(--dv-primary, #7c6bf0);
  font-weight: 600;
  cursor: pointer;
}
.mono-link:hover {
  text-decoration: underline;
}

.st-debit {
  color: #cf1322;
  font-variant-numeric: tabular-nums;
}
.st-credit {
  color: #1f9d57;
  font-variant-numeric: tabular-nums;
}
.st-zero {
  color: #c4c2cd;
}
.st-balance {
  color: #374151;
  font-variant-numeric: tabular-nums;
}
</style>
