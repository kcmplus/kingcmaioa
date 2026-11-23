<script lang="ts" setup>
import { computed, onMounted, reactive, ref, watch } from 'vue';
import { ArrowLeftOutlined } from '@ant-design/icons-vue';
import { useMessage } from '@kingcmaioa/hooks';
import {
  confirmAlloc,
  getDetail,
  previewAlloc,
  saveAccept,
  submitAccept,
} from '#/api/kcg/overseasInbound';

defineOptions({ name: 'KcgOverseasInboundAlloc' });

const props = defineProps<{ id: string }>();
const emit = defineEmits<{ back: []; done: [] }>();
const { createMessage, createConfirm } = useMessage();

const loading = ref(false);
const saving = ref(false);
const inbound = reactive<Recordable>({});
const lines = ref<Recordable[]>([]);
const readonly = computed(() => inbound.status === 'inbounded');

const acceptColumns = [
  { title: '商品', dataIndex: 'productName', key: 'productName', width: 180 },
  { title: '应收', dataIndex: 'expectQty', key: 'expectQty', width: 80 },
  { title: '完好', key: 'intactQty', width: 100 },
  { title: '破损', key: 'damageQty', width: 90 },
  { title: '丢件', key: 'lostQty', width: 90 },
  { title: '批次', key: 'batchNo', width: 130 },
  { title: '单件毛重kg', key: 'unitGrossWeight', width: 110 },
  { title: '计费重(完好)', dataIndex: 'chargeableWeight', key: 'chargeableWeight', width: 110 },
  { title: '验收', dataIndex: 'acceptStatus', key: 'acceptStatus', width: 80 },
];

const allocColumns = [
  { title: '商品', dataIndex: 'productName', key: 'productName', width: 180 },
  { title: '采购单价CNY', dataIndex: 'originUnitPriceCny', key: 'originUnitPriceCny', width: 120 },
  { title: '折算USD/件', dataIndex: 'originUnitPriceUsd', key: 'originUnitPriceUsd', width: 110 },
  { title: '重量占比', key: 'weightRatio', width: 100 },
  { title: '分摊头程USD', dataIndex: 'allocAmountUsd', key: 'allocAmountUsd', width: 120 },
  { title: '单位头程USD', dataIndex: 'firstMileUnitUsd', key: 'firstMileUnitUsd', width: 120 },
  { title: '到岸USD/件', dataIndex: 'landedUnitUsd', key: 'landedUnitUsd', width: 120 },
];

const totalIntact = computed(() =>
  lines.value.reduce((s, r) => s + Number(r.intactQty ?? r.actualQty ?? 0), 0),
);
const totalDamage = computed(() =>
  lines.value.reduce((s, r) => s + Number(r.damageQty || 0), 0),
);
const totalLost = computed(() =>
  lines.value.reduce((s, r) => s + Number(r.lostQty || 0), 0),
);

const weightHint = computed(() => {
  const parts = lines.value
    .filter((r) => Number(r.intactQty ?? r.actualQty ?? 0) > 0)
    .map((r) => Number(r.chargeableWeight || 0).toFixed(0));
  return parts.length ? parts.join(' : ') : '—';
});

function normalizeLine(x: any) {
  const expect = Number(x.expectQty || 0);
  const intact = x.intactQty != null ? Number(x.intactQty) : Number(x.actualQty ?? expect);
  const damage = Number(x.damageQty || 0);
  const lost = x.lostQty != null ? Number(x.lostQty) : Math.max(0, expect - intact - damage);
  return { ...x, intactQty: intact, damageQty: damage, lostQty: lost, actualQty: intact };
}

function lineQtyOk(r: Recordable) {
  const expect = Number(r.expectQty || 0);
  return Number(r.intactQty || 0) + Number(r.damageQty || 0) + Number(r.lostQty || 0) === expect;
}

const STATUS_LABEL: Recordable = {
  pending_accept: '待验收',
  pending_alloc: '待分摊',
  inbounded: '已入库',
};

async function load() {
  if (!props.id) return;
  loading.value = true;
  try {
    const res: any = await getDetail(props.id);
    const data = res?.data || res || {};
    const ib = data.inbound || {};
    Object.keys(inbound).forEach((k) => delete inbound[k]);
    Object.assign(inbound, ib);
    lines.value = (data.lines || ib.lines || []).map((x: any) => normalizeLine(x));
    if (!readonly.value) {
      await refreshPreview();
    }
  } catch (e: any) {
    createMessage.error(e?.message || '加载失败');
  } finally {
    loading.value = false;
  }
}

function buildBody() {
  return {
    firstLegFeeUsd: inbound.firstLegFeeUsd,
    exchangeRate: inbound.exchangeRate,
    boxCount: inbound.boxCount,
    remark: inbound.remark,
    lines: lines.value.map((r) => ({
      id: r.id,
      intactQty: Number(r.intactQty || 0),
      damageQty: Number(r.damageQty || 0),
      lostQty: Number(r.lostQty || 0),
      actualQty: Number(r.intactQty || 0),
      batchNo: r.batchNo,
      unitGrossWeight: r.unitGrossWeight,
      originUnitPriceCny: r.originUnitPriceCny,
      acceptStatus: r.acceptStatus || '合格',
    })),
  };
}

async function refreshPreview() {
  try {
    // 先本地粗算计费重，再调后端预览
    for (const r of lines.value) {
      const aq = Number(r.intactQty || 0);
      const uw = Number(r.unitGrossWeight || 0);
      r.actualQty = aq;
      r.chargeableWeight = Number((aq * uw).toFixed(4));
    }
    await saveAccept(props.id, buildBody());
    const res: any = await previewAlloc(props.id);
    const data = res?.data || res || {};
    const previewLines = data.lines || [];
    if (Array.isArray(previewLines) && previewLines.length) {
      const map = new Map(previewLines.map((x: any) => [x.id, x]));
      lines.value = lines.value.map((r) => {
        const p = map.get(r.id) || {};
        return {
          ...r,
          ...p,
          intactQty: r.intactQty,
          damageQty: r.damageQty,
          lostQty: r.lostQty,
          actualQty: r.intactQty,
          batchNo: r.batchNo,
          unitGrossWeight: r.unitGrossWeight,
        };
      });
    }
  } catch {
    /* ignore preview errors while editing */
  }
}

async function onSaveDraft() {
  saving.value = true;
  try {
    await saveAccept(props.id, buildBody());
    createMessage.success('验收草稿已保存');
    await load();
  } catch (e: any) {
    createMessage.error(e?.message || '保存失败');
  } finally {
    saving.value = false;
  }
}

function onConfirm() {
  for (const r of lines.value) {
    if (!lineQtyOk(r)) {
      createMessage.warning(`「${r.productName || r.skuCode}」完好+破损+丢件须等于应收`);
      return;
    }
  }
  const diff = totalDamage.value + totalLost.value;
  const tip =
    diff > 0
      ? `完好 ${totalIntact.value} 件入可售库存；破损 ${totalDamage.value}、丢件 ${totalLost.value} 将生成异常单。确定？`
      : `将按完好计费重分摊头程费用，并增加国外仓可用库存 ${totalIntact.value} 件，确定？`;
  createConfirm({
    iconType: 'warning',
    title: '确认分摊并入库',
    content: tip,
    onOk: async () => {
      saving.value = true;
      try {
        await saveAccept(props.id, buildBody());
        if (inbound.status === 'pending_accept') {
          await submitAccept(props.id);
        }
        await confirmAlloc(props.id);
        createMessage.success(diff > 0 ? '已入库，若有破损/丢件已生成异常单' : '已确认分摊并入库');
        emit('done');
      } catch (e: any) {
        createMessage.error(e?.message || '确认失败');
      } finally {
        saving.value = false;
      }
    },
  });
}

function fmtPct(v: any) {
  const n = Number(v || 0);
  return `${(n * 100).toFixed(1)}%`;
}

function fmtNum(v: any, dig = 4) {
  if (v == null || v === '') return '—';
  return Number(v).toFixed(dig);
}

watch(
  () => props.id,
  () => load(),
);

onMounted(load);
</script>

<template>
  <a-spin :spinning="loading">
  <div class="alloc-page">
    <div class="alloc-head">
      <div class="left">
        <a-button type="text" @click="emit('back')">
          <template #icon><ArrowLeftOutlined /></template>
          返回
        </a-button>
        <div>
          <h2>
            美国仓入库 · 成本分摊
            <a-tag :color="inbound.status === 'inbounded' ? 'green' : 'orange'" class="ml-2">
              {{ STATUS_LABEL[inbound.status] || inbound.status || '—' }}
            </a-tag>
          </h2>
        </div>
      </div>
      <a-space v-if="!readonly">
        <a-button :loading="saving" @click="onSaveDraft">保存验收草稿</a-button>
        <a-button type="primary" class="btn-ok" :loading="saving" @click="onConfirm">
          确认分摊并入库
        </a-button>
      </a-space>
    </div>

    <div class="card">
      <h3>入库基础</h3>
      <a-row :gutter="16">
        <a-col :span="6"><div class="field"><label>来源头程</label><div>{{ inbound.shipNo || '—' }}</div></div></a-col>
        <a-col :span="6"><div class="field"><label>美国仓</label><div>{{ inbound.warehouseName || inbound.warehouseCode || '—' }}</div></div></a-col>
        <a-col :span="6">
          <div class="field">
            <label>头程实际费用 USD</label>
            <a-input-number
              v-model:value="inbound.firstLegFeeUsd"
              :disabled="readonly"
              :min="0"
              :precision="2"
              style="width: 100%"
              @change="refreshPreview"
            />
          </div>
        </a-col>
        <a-col :span="6">
          <div class="field">
            <label>采购汇率 1USD=CNY</label>
            <a-input-number
              v-model:value="inbound.exchangeRate"
              :disabled="readonly"
              :min="0.0001"
              :precision="4"
              style="width: 100%"
              @change="refreshPreview"
            />
          </div>
        </a-col>
      </a-row>
    </div>

    <div class="card">
      <h3>实际验收</h3>
      <a-table
        :columns="acceptColumns"
        :data-source="lines"
        :pagination="false"
        row-key="id"
        size="small"
        :scroll="{ x: 1200 }"
      >
        <template #bodyCell="{ column, record }">
          <template v-if="column.key === 'intactQty'">
            <a-input-number
              v-model:value="record.intactQty"
              :disabled="readonly"
              :min="0"
              :precision="0"
              style="width: 100%"
              @change="refreshPreview"
            />
          </template>
          <template v-else-if="column.key === 'damageQty'">
            <a-input-number
              v-model:value="record.damageQty"
              :disabled="readonly"
              :min="0"
              :precision="0"
              style="width: 100%"
              @change="refreshPreview"
            />
          </template>
          <template v-else-if="column.key === 'lostQty'">
            <a-input-number
              v-model:value="record.lostQty"
              :disabled="readonly"
              :min="0"
              :precision="0"
              style="width: 100%"
              @change="refreshPreview"
            />
          </template>
          <template v-else-if="column.key === 'batchNo'">
            <a-input v-model:value="record.batchNo" :disabled="readonly" />
          </template>
          <template v-else-if="column.key === 'unitGrossWeight'">
            <a-input-number
              v-model:value="record.unitGrossWeight"
              :disabled="readonly"
              :min="0"
              :precision="3"
              style="width: 100%"
              @change="refreshPreview"
            />
          </template>
          <template v-else-if="column.key === 'acceptStatus'">
            <a-tag :color="lineQtyOk(record) && Number(record.damageQty || 0) + Number(record.lostQty || 0) === 0 ? 'green' : 'orange'">
              {{ Number(record.damageQty || 0) + Number(record.lostQty || 0) > 0 ? '异常' : (record.acceptStatus || '合格') }}
            </a-tag>
          </template>
        </template>
      </a-table>
      <div class="qty-sum">
        完好入账 <b>{{ totalIntact }}</b>
        · 破损 <b>{{ totalDamage }}</b>
        · 丢件 <b>{{ totalLost }}</b>
        （完好+破损+丢件须等于应收）
      </div>
    </div>

    <div class="card">
      <h3>头程费用分摊与单位到岸成本</h3>
      <p class="hint">按计费重比例分摊 USD {{ fmtNum(inbound.firstLegFeeUsd, 2) }}（重量比 {{ weightHint }}）</p>
      <a-table
        :columns="allocColumns"
        :data-source="lines"
        :pagination="false"
        row-key="id"
        size="small"
        :scroll="{ x: 980 }"
      >
        <template #bodyCell="{ column, record }">
          <template v-if="column.key === 'weightRatio'">{{ fmtPct(record.weightRatio) }}</template>
          <template v-else-if="column.key === 'originUnitPriceUsd'">{{ fmtNum(record.originUnitPriceUsd, 4) }}</template>
          <template v-else-if="column.key === 'allocAmountUsd'">{{ fmtNum(record.allocAmountUsd, 2) }}</template>
          <template v-else-if="column.key === 'firstMileUnitUsd'">{{ fmtNum(record.firstMileUnitUsd, 4) }}</template>
          <template v-else-if="column.key === 'landedUnitUsd'">
            <strong>{{ fmtNum(record.landedUnitUsd, 4) }}</strong>
          </template>
        </template>
      </a-table>
      <div class="result">
        到岸单价 = 采购价按锁定汇率折算 USD +（该品分摊头程费用 / 完好件数）。确认后将生成
        <b>{{ totalIntact }}</b> 件美国仓可售库存；破损/丢件不入账。
      </div>
    </div>
  </div>
  </a-spin>
</template>

<style scoped>
.alloc-page {
  box-sizing: border-box;
  min-height: 100%;
  height: auto;
  overflow: visible;
  padding: 16px 20px 28px;
  background: #f3f4f8;
  -webkit-overflow-scrolling: touch;
}
.alloc-head { display: flex; justify-content: space-between; gap: 12px; align-items: flex-start; margin-bottom: 14px; }
.alloc-head .left { display: flex; gap: 4px; align-items: flex-start; }
.alloc-head h2 { margin: 0; font-size: 18px; font-weight: 600; color: #1f2a37; display: flex; align-items: center; gap: 8px; }
.btn-ok { background: #16a34a !important; border-color: #16a34a !important; }
.card {
  background: #fff; border: 1px solid #ececf2; border-radius: 12px; padding: 16px 18px; margin-bottom: 12px;
}
.card h3 { margin: 0 0 12px; font-size: 15px; font-weight: 600; color: #111827; }
.field label { display: block; color: #6b7280; font-size: 12px; margin-bottom: 4px; }
.field div { color: #111827; font-weight: 500; min-height: 32px; line-height: 32px; }
.hint { color: #6b7280; font-size: 13px; margin: -4px 0 10px; }
.result {
  margin-top: 12px; padding: 12px 14px; background: #ecfdf5; border: 1px solid #a7f3d0;
  border-radius: 8px; color: #065f46; font-size: 13px;
}
.ml-2 { margin-left: 8px; }
.qty-sum { margin-top: 10px; color: #374151; font-size: 13px; }
</style>
