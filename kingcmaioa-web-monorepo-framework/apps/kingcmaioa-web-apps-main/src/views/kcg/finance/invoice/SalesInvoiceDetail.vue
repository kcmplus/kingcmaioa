<script lang="ts" setup>
import { computed } from 'vue';
import dayjs from 'dayjs';

defineOptions({ name: 'KcgSalesInvoiceDetail' });

const props = withDefaults(
  defineProps<{
    invoice?: Recordable;
    lines?: Recordable[];
    company?: Recordable;
    store?: Recordable;
    payAmount?: number;
    payDate?: string;
    payLoading?: boolean;
    showPay?: boolean;
  }>(),
  {
    invoice: () => ({}),
    lines: () => [],
    company: () => ({}),
    store: () => ({}),
    payAmount: 0,
    payDate: '',
    payLoading: false,
    showPay: true,
  },
);

const emit = defineEmits<{
  (e: 'update:payAmount', v: number): void;
  (e: 'update:payDate', v: string): void;
  (e: 'submit-pay'): void;
  (e: 'print'): void;
  (e: 'export-pdf'): void;
  (e: 'open-so', invoice: Recordable): void;
  (e: 'open-delivery', invoice: Recordable): void;
}>();

const payMap: Recordable = {
  open: '待收款',
  not_due: '未到期',
  pending_clear: '待核销',
  cleared: '已核销',
};
const tradeMap: Recordable = {
  cash: '现结',
  credit: '赊销',
  cod: '货到付款',
  prepay: '预付',
};

const status = computed(() => String(props.invoice?.paymentStatus || 'open'));
const isCleared = computed(() => status.value === 'cleared');
const currency = computed(() => props.invoice?.currency || 'USD');

const stepCurrent = computed(() => {
  if (isCleared.value) return 2;
  if (status.value === 'pending_clear') return 1;
  return 0;
});

const totalQty = computed(() => (props.lines || []).reduce((s, l) => s + Number(l.qty || 0), 0));
const totalAmount = computed(() => Number(props.invoice?.totalAmount ?? 0));

function isOverdue() {
  if (isCleared.value || !props.invoice?.dueDate) return false;
  const d = new Date(props.invoice.dueDate);
  if (Number.isNaN(d.getTime())) return false;
  const today = new Date();
  today.setHours(0, 0, 0, 0);
  return d.getTime() < today.getTime();
}

const payAmountProxy = computed({
  get: () => props.payAmount,
  set: (v: number) => emit('update:payAmount', v),
});

const payDateTs = computed(() => {
  if (!props.payDate) return undefined;
  const d = dayjs(props.payDate);
  return d.isValid() ? d.valueOf() : undefined;
});

function onPayDateChange(ts: number | null) {
  emit('update:payDate', ts != null ? dayjs(ts).format('YYYY-MM-DD') : '');
}

const storeAddress = computed(() => {
  const s = props.store || {};
  return [s.address, s.city, s.state].filter(Boolean).join(', ') || '—';
});

const storePhone = computed(() => props.store?.storePhone || props.store?.phone || '—');

const columns = [
  { title: 'SKU', dataIndex: 'skuCode', key: 'skuCode', width: 150 },
  { title: '商品', dataIndex: 'productName', key: 'productName' },
  { title: '数量', dataIndex: 'qty', key: 'qty', width: 90, align: 'right' as const },
  { title: '单价', dataIndex: 'unitPrice', key: 'unitPrice', width: 110, align: 'right' as const },
  { title: '金额', dataIndex: 'amount', key: 'amount', width: 120, align: 'right' as const },
  { title: '税', dataIndex: 'taxRemark', key: 'taxRemark', width: 130 },
];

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
</script>

<template>
  <div class="kcg-dv inv-detail">
    <div class="kcg-dv-head">
      <div style="min-width: 0">
        <div class="kcg-dv-no">{{ invoice.invoiceNo || '—' }}</div>
        <div class="kcg-dv-sub">
          <span>Bill To：<b>{{ invoice.companyName || company.companyName || '—' }}</b></span>
          <span>Ship To：<b>{{ invoice.storeName || store.storeName || '—' }}</b></span>
          <span>开票日期：<b>{{ fmtDate(invoice.invoiceDate) }}</b></span>
        </div>
      </div>
      <span class="kcg-dv-chip" :class="isCleared ? 'green' : 'blue'">
        {{ payMap[status] || status }}
      </span>
    </div>

    <div class="inv-steps">
      <a-steps size="small" :current="stepCurrent">
        <a-step title="已开票" description="按实发送货单开票" />
        <a-step :title="isCleared ? '已收款' : '待收款'" description="出纳登记客户回款" />
        <a-step title="核销结清" description="金额足额即自动核销" />
      </a-steps>
    </div>

    <div v-if="isOverdue()" class="kcg-dv-note warn" style="margin: 0 0 14px">
      该发票已超过到期日（{{ fmtDate(invoice.dueDate) }}）且尚未核销，请及时跟进客户回款。
    </div>

    <div class="kcg-dv-stats">
      <div class="kcg-dv-stat">
        <div class="l">发票金额</div>
        <div class="n money">{{ currency }} {{ money(totalAmount) }}</div>
      </div>
      <div class="kcg-dv-stat">
        <div class="l">开票数量</div>
        <div class="n">{{ totalQty }}</div>
      </div>
      <div class="kcg-dv-stat">
        <div class="l">到期日</div>
        <div class="n" style="font-size: 14px">{{ fmtDate(invoice.dueDate) }}</div>
      </div>
      <div class="kcg-dv-stat">
        <div class="l">关联收款</div>
        <div class="n" style="font-size: 14px">{{ invoice.paymentNo || '—' }}</div>
      </div>
    </div>

    <div class="kcg-dv-section">
      <div class="kcg-dv-title">单据信息</div>
      <div class="kcg-dv-grid cols-3">
        <div class="kcg-dv-cell">
          <div class="k">销售订单</div>
          <div class="v mono">
            <a v-if="invoice.soNo" class="kcg-link" @click.prevent="emit('open-so', invoice)">{{ invoice.soNo }}</a>
            <span v-else>—</span>
          </div>
        </div>
        <div class="kcg-dv-cell">
          <div class="k">送货单</div>
          <div class="v mono">
            <a v-if="invoice.deliveryNo" class="kcg-link" @click.prevent="emit('open-delivery', invoice)">{{ invoice.deliveryNo }}</a>
            <span v-else>—</span>
          </div>
        </div>
        <div class="kcg-dv-cell">
          <div class="k">交易方式 / 账期</div>
          <div class="v">
            {{ tradeMap[invoice.tradeMethod] || invoice.tradeMethod || '—' }}
            <template v-if="invoice.paymentTerm"> / {{ invoice.paymentTerm }}</template>
          </div>
        </div>
        <div class="kcg-dv-cell">
          <div class="k">法律主体</div>
          <div class="v">{{ company.legalName || invoice.companyName || '—' }}</div>
        </div>
        <div class="kcg-dv-cell">
          <div class="k">税号 EIN</div>
          <div class="v mono">{{ company.ein || '—' }}</div>
        </div>
        <div class="kcg-dv-cell">
          <div class="k">联系方式</div>
          <div class="v">{{ company.contactName || '' }} {{ company.contactPhone || storePhone }}</div>
        </div>
        <div class="kcg-dv-cell span2">
          <div class="k">账单地址</div>
          <div class="v">{{ company.billAddress || '—' }}</div>
        </div>
        <div class="kcg-dv-cell">
          <div class="k">单据模板</div>
          <div class="v">{{ invoice.templateCode || 'KCG-01' }}</div>
        </div>
        <div class="kcg-dv-cell span3">
          <div class="k">Ship To</div>
          <div class="v">{{ storeAddress }}</div>
        </div>
      </div>
    </div>

    <div class="kcg-dv-section">
      <div class="kcg-dv-title">
        开票明细
        <span class="hint">共 {{ (lines || []).length }} 行</span>
      </div>
      <a-table
        class="kcg-dv-table"
        size="small"
        row-key="id"
        :pagination="false"
        :data-source="lines"
        :columns="columns"
        :scroll="{ x: 720 }"
      >
        <template #bodyCell="{ column, record }">
          <template v-if="column.key === 'skuCode'">
            <span class="mono">{{ record.skuCode || '—' }}</span>
          </template>
          <template v-else-if="column.key === 'qty'">{{ Number(record.qty || 0) }}</template>
          <template v-else-if="column.key === 'unitPrice'">{{ money(record.unitPrice) }}</template>
          <template v-else-if="column.key === 'amount'">
            <b class="inv-amount">{{ money(record.amount) }}</b>
          </template>
          <template v-else-if="column.key === 'taxRemark'">{{ record.taxRemark || '—' }}</template>
        </template>
        <template #summary>
          <a-table-summary fixed>
            <a-table-summary-row v-if="(lines || []).length">
              <a-table-summary-cell :index="0" :col-span="2" align="right">
                <b>合计</b>
              </a-table-summary-cell>
              <a-table-summary-cell :index="2" align="right">
                <b>{{ totalQty }}</b>
              </a-table-summary-cell>
              <a-table-summary-cell :index="3" align="right">—</a-table-summary-cell>
              <a-table-summary-cell :index="4" align="right">
                <b class="inv-amount">{{ currency }} {{ money(totalAmount) }}</b>
              </a-table-summary-cell>
              <a-table-summary-cell :index="5" />
            </a-table-summary-row>
          </a-table-summary>
        </template>
      </a-table>
    </div>

    <div class="kcg-dv-note">
      退货差额由 <b>Credit Memo</b> 单独抵扣，<b>不修改本发票金额</b>；收款登记后金额不足显示「待核销」，金额足额自动「核销」。
    </div>

    <div class="kcg-dv-actions">
      <span class="lead">
        <template v-if="!isCleared">支持部分收款登记；本次收款金额 ≥ 发票金额时自动核销。</template>
        <template v-else>该发票已核销结清。</template>
      </span>
      <a-button @click="emit('print')">打印发票</a-button>
      <a-button @click="emit('export-pdf')">导出 PDF</a-button>
      <kingcmaioa-date-picker
        v-if="showPay && !isCleared"
        :value="payDateTs"
        format="YYYY-MM-DD"
        placeholder="到账日期"
        allow-clear
        style="width: 150px"
        @update:value="onPayDateChange"
        @change="onPayDateChange"
      />
      <a-input-number
        v-if="showPay && !isCleared"
        v-model:value="payAmountProxy"
        :min="0.01"
        :precision="2"
        placeholder="本次收款金额"
        style="width: 160px"
      />
      <a-button
        v-if="showPay && !isCleared"
        type="primary"
        class="kcg-btn-primary"
        :loading="payLoading"
        @click="emit('submit-pay')"
      >
        登记收款
      </a-button>
    </div>
  </div>
</template>

<style scoped lang="scss">
@import '../../_shared/kcg-detail.scss';

.inv-detail {
  --dv-primary: #7c6bf0;
}

.inv-steps {
  margin: -4px 0 14px;
  padding: 14px 16px 6px;
  background: #fff;
  border: 1px solid #ebe9f1;
  border-radius: 12px;
}

.inv-amount {
  color: var(--dv-primary);
  font-variant-numeric: tabular-nums;
}

.mono {
  font-family: 'SFMono-Regular', Consolas, monospace;
}
</style>
