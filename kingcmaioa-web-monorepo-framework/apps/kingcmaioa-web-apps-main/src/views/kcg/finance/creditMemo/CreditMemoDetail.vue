<script lang="ts" setup>
import { computed } from 'vue';

defineOptions({ name: 'KcgCreditMemoDetail' });

const props = withDefaults(
  defineProps<{
    cm?: Recordable;
    lines?: Recordable[];
    confirming?: boolean;
    showConfirm?: boolean;
  }>(),
  {
    cm: () => ({}),
    lines: () => [],
    confirming: false,
    showConfirm: true,
  },
);

const emit = defineEmits<{ (e: 'confirm'): void }>();

const statusMap: Recordable = { pending_audit: '待确认', confirmed: '已确认' };
const sourceMap: Recordable = { return: '退货', adj: '货损差价' };

const status = computed(() => String(props.cm?.status || 'pending_audit'));
const isConfirmed = computed(() => status.value === 'confirmed');
const currency = computed(() => props.cm?.currency || 'USD');

const stepCurrent = computed(() => (isConfirmed.value ? 2 : 1));

const totalCreditQty = computed(() =>
  (props.lines || []).reduce((s, l) => s + Number(l.creditQty || 0), 0),
);
const totalAmount = computed(() => {
  if (props.cm?.totalAmount !== undefined && props.cm?.totalAmount !== null) {
    return Number(props.cm.totalAmount || 0);
  }
  return (props.lines || []).reduce((s, l) => s + Number(l.amount || 0), 0);
});

const reasonText = computed(() => {
  const reasons = (props.lines || [])
    .map((l) => l.reason)
    .filter((r) => r && String(r).trim())
    .map((r) => String(r).trim());
  return [...new Set(reasons)].join('、');
});

const columns = [
  { title: 'SKU', dataIndex: 'skuCode', key: 'skuCode', width: 150 },
  { title: '商品', dataIndex: 'productName', key: 'productName' },
  { title: '原发数量', dataIndex: 'shippedQty', key: 'shippedQty', width: 100, align: 'right' as const },
  { title: '贷项数量', dataIndex: 'creditQty', key: 'creditQty', width: 100, align: 'right' as const },
  { title: '单价', dataIndex: 'unitPrice', key: 'unitPrice', width: 110, align: 'right' as const },
  { title: '金额', dataIndex: 'amount', key: 'amount', width: 120, align: 'right' as const },
  { title: '原因', dataIndex: 'reason', key: 'reason', width: 140 },
];

function money(v: any) {
  return Number(v || 0).toFixed(2);
}

function price(v: any) {
  return Number(v || 0).toFixed(2);
}

function fmtTime(v: any) {
  if (!v) return '—';
  const d = new Date(v);
  if (Number.isNaN(d.getTime())) return String(v);
  const p = (n: number) => String(n).padStart(2, '0');
  return `${d.getFullYear()}-${p(d.getMonth() + 1)}-${p(d.getDate())} ${p(d.getHours())}:${p(d.getMinutes())}`;
}
</script>

<template>
  <div class="kcg-dv cm-detail">
    <div class="kcg-dv-head">
      <div style="min-width: 0">
        <div class="kcg-dv-no">{{ cm.cmNo || '—' }}</div>
        <div class="kcg-dv-sub">
          <span>客户公司：<b>{{ cm.companyName || '—' }}</b></span>
          <span>门店：<b>{{ cm.storeName || '—' }}</b></span>
          <span>来源：<b>{{ sourceMap[cm.sourceType] || cm.sourceType || '—' }}</b></span>
        </div>
      </div>
      <span class="kcg-dv-chip" :class="isConfirmed ? 'green' : 'orange'">
        {{ statusMap[status] || status }}
      </span>
    </div>

    <div class="cm-steps">
      <a-steps size="small" :current="stepCurrent">
        <a-step title="售后验收" description="退货单仓库验收通过" />
        <a-step title="生成贷项单" :description="isConfirmed ? '已生成' : '待确认'" />
        <a-step title="确认抵扣" description="抵扣客户下期应收" />
      </a-steps>
    </div>

    <div class="kcg-dv-stats">
      <div class="kcg-dv-stat">
        <div class="l">贷项金额</div>
        <div class="n money">{{ currency }} {{ money(totalAmount) }}</div>
      </div>
      <div class="kcg-dv-stat">
        <div class="l">贷项数量</div>
        <div class="n">{{ totalCreditQty }}</div>
      </div>
      <div class="kcg-dv-stat">
        <div class="l">明细行数</div>
        <div class="n">{{ (lines || []).length }}</div>
      </div>
      <div class="kcg-dv-stat">
        <div class="l">库存处理</div>
        <div class="n" style="font-size: 14px">{{ cm.inventoryHandle || '—' }}</div>
      </div>
    </div>

    <div class="kcg-dv-section">
      <div class="kcg-dv-title">单据信息</div>
      <div class="kcg-dv-grid cols-3">
        <div class="kcg-dv-cell">
          <div class="k">来源退货单</div>
          <div class="v mono">{{ cm.sourceNo || '—' }}</div>
        </div>
        <div class="kcg-dv-cell">
          <div class="k">原销售发票</div>
          <div class="v mono">{{ cm.invoiceNo || '—' }}</div>
        </div>
        <div class="kcg-dv-cell">
          <div class="k">账务处理</div>
          <div class="v">{{ cm.accountingHandle || '—' }}</div>
        </div>
        <div class="kcg-dv-cell">
          <div class="k">币种</div>
          <div class="v">{{ currency }}</div>
        </div>
        <div class="kcg-dv-cell">
          <div class="k">单据模板</div>
          <div class="v">{{ cm.templateCode || 'KCG-05' }}</div>
        </div>
        <div class="kcg-dv-cell">
          <div class="k">贷项原因</div>
          <div class="v">{{ reasonText || '—' }}</div>
        </div>
        <div class="kcg-dv-cell">
          <div class="k">生成时间</div>
          <div class="v">{{ fmtTime(cm.creatorTime) }}</div>
        </div>
        <div class="kcg-dv-cell">
          <div class="k">确认时间</div>
          <div class="v">{{ isConfirmed ? fmtTime(cm.confirmTime) : '—' }}</div>
        </div>
        <div class="kcg-dv-cell">
          <div class="k">备注</div>
          <div class="v">{{ cm.remark || '—' }}</div>
        </div>
      </div>
    </div>

    <div class="kcg-dv-section">
      <div class="kcg-dv-title">
        贷项明细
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
          <template v-else-if="column.key === 'shippedQty'">{{ Number(record.shippedQty || 0) }}</template>
          <template v-else-if="column.key === 'creditQty'">
            <b class="cm-qty">{{ Number(record.creditQty || 0) }}</b>
          </template>
          <template v-else-if="column.key === 'unitPrice'">{{ price(record.unitPrice) }}</template>
          <template v-else-if="column.key === 'amount'">
            <b class="cm-amount">{{ money(record.amount) }}</b>
          </template>
          <template v-else-if="column.key === 'reason'">
            <span class="cm-reason">{{ record.reason || reasonText || '—' }}</span>
          </template>
        </template>
        <template #summary>
          <a-table-summary fixed>
            <a-table-summary-row v-if="(lines || []).length">
              <a-table-summary-cell :index="0" :col-span="3" align="right">
                <b>合计</b>
              </a-table-summary-cell>
              <a-table-summary-cell :index="3" align="right">
                <b>{{ totalCreditQty }}</b>
              </a-table-summary-cell>
              <a-table-summary-cell :index="4" align="right">—</a-table-summary-cell>
              <a-table-summary-cell :index="5" align="right">
                <b class="cm-amount">{{ currency }} {{ money(totalAmount) }}</b>
              </a-table-summary-cell>
              <a-table-summary-cell :index="6" />
            </a-table-summary-row>
          </a-table-summary>
        </template>
      </a-table>
    </div>

    <div class="kcg-dv-note">
      Credit Memo 为独立贷项单据，<b>不覆盖原发票金额</b>；确认后贷项金额将抵扣客户下期应收。
      <template v-if="!isConfirmed">当前为<b>待确认</b>状态，确认后生效。</template>
    </div>

    <div v-if="showConfirm && !isConfirmed" class="kcg-dv-actions">
      <span class="lead">确认后该贷项单不可再修改，用于冲减客户应收。</span>
      <a-button type="primary" class="kcg-btn-primary" :loading="confirming" @click="emit('confirm')">
        确认贷项
      </a-button>
    </div>
  </div>
</template>

<style scoped lang="scss">
@import '../../_shared/kcg-detail.scss';

.cm-detail {
  --dv-primary: #7c6bf0;
}

.cm-steps {
  margin: -4px 0 14px;
  padding: 14px 16px 6px;
  background: #fff;
  border: 1px solid #ebe9f1;
  border-radius: 12px;
}

.cm-qty {
  color: #374151;
  font-variant-numeric: tabular-nums;
}

.cm-amount {
  color: var(--dv-primary);
  font-variant-numeric: tabular-nums;
}

.cm-reason {
  display: inline-block;
  max-width: 100%;
  padding: 1px 8px;
  border-radius: 999px;
  font-size: 12px;
  color: #8a5a00;
  background: #fff7e6;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.mono {
  font-family: 'SFMono-Regular', Consolas, monospace;
}
</style>
