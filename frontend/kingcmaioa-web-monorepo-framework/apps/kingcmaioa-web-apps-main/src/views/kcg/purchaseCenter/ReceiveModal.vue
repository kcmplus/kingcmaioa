<script lang="ts" setup>
import { computed, ref } from 'vue';
import { BasicModal, useModal } from '@kingcmaioa/ui/modal';
import { useMessage } from '@kingcmaioa/hooks';
import { getInfo, markReceive } from '#/api/kcg/purchaseCenter';

defineOptions({ name: 'KcgPurchaseReceiveModal' });

const emit = defineEmits<{ done: [result?: Recordable] }>();
const { createMessage } = useMessage();
const [registerModal, { openModal, closeModal, setModalProps }] = useModal();

const loading = ref(false);
const poId = ref('');
const poNo = ref('');
const lines = ref<Recordable[]>([]);
const canConfirm = computed(() => !!poId.value && !loading.value && lines.value.length > 0);

const columns = [
  { title: '商品', dataIndex: 'productName', key: 'productName', width: 180 },
  { title: 'SKU', dataIndex: 'skuCode', key: 'skuCode', width: 120 },
  { title: '应收', dataIndex: 'qty', key: 'qty', width: 80 },
  { title: '完好', key: 'intactQty', width: 100 },
  { title: '破损', key: 'damageQty', width: 100 },
  { title: '丢件', key: 'lostQty', width: 100 },
  { title: '合计校验', key: 'sumCheck', width: 90 },
];

const totals = computed(() => {
  let intact = 0;
  let damage = 0;
  let lost = 0;
  for (const r of lines.value) {
    intact += Number(r.intactQty || 0);
    damage += Number(r.damageQty || 0);
    lost += Number(r.lostQty || 0);
  }
  return { intact, damage, lost, diff: damage + lost };
});

function lineOk(r: Recordable) {
  const expect = Number(r.qty || 0);
  const sum = Number(r.intactQty || 0) + Number(r.damageQty || 0) + Number(r.lostQty || 0);
  return sum === expect;
}

async function openReceiveModal(row: Recordable) {
  poId.value = String(row?.id || '').trim();
  poNo.value = String(row?.poNo || '').trim();
  lines.value = [];
  if (!poId.value) {
    createMessage.warning('采购单ID无效');
    return;
  }
  openModal(true);
  loading.value = true;
  try {
    const res: any = await getInfo(poId.value);
    const detail = res?.data || res || {};
    poNo.value = detail.poNo || poNo.value;
    lines.value = (detail.tableItem || []).map((x: any) => {
      const qty = Number(x.qty || 0);
      return {
        ...x,
        intactQty: x.intactQty != null ? Number(x.intactQty) : qty,
        damageQty: Number(x.damageQty || 0),
        lostQty: Number(x.lostQty || 0),
      };
    });
  } catch (e: any) {
    createMessage.error(e?.message || '加载明细失败');
  } finally {
    loading.value = false;
  }
}

async function onOk() {
  if (!canConfirm.value) return;
  for (const r of lines.value) {
    if (!lineOk(r)) {
      createMessage.warning(`「${r.productName || r.skuCode}」完好+破损+丢件须等于应收`);
      return;
    }
  }
  setModalProps({ confirmLoading: true });
  try {
    const res: any = await markReceive(poId.value, {
      lines: lines.value.map((r) => ({
        id: r.id,
        intactQty: Number(r.intactQty || 0),
        damageQty: Number(r.damageQty || 0),
        lostQty: Number(r.lostQty || 0),
      })),
    });
    const data = res?.data || res || {};
    if (data.exceptionNo) {
      createMessage.success(`收货完成，已生成异常单 ${data.exceptionNo}`);
    } else {
      createMessage.success('收货完成');
    }
    closeModal();
    emit('done', data);
  } catch (e: any) {
    createMessage.error(e?.message || '收货失败');
  } finally {
    setModalProps({ confirmLoading: false });
  }
}

defineExpose({ openReceiveModal });
</script>

<template>
  <BasicModal
    @register="registerModal"
    title="确认收货 · 完好/破损/丢件"
    :width="900"
    :centered="true"
    :mask-closable="false"
    :destroy-on-close="true"
    show-ok-btn
    :ok-button-props="{ disabled: !canConfirm }"
    ok-text="确认收货入库"
    @ok="onOk"
  >
    <a-spin :spinning="loading">
      <p class="hint">
        采购单 {{ poNo || poId }}：仅<strong>完好</strong>写入可售库存；破损/丢件不入账并自动生成异常单。
        完好 + 破损 + 丢件 = 应收。
      </p>
      <a-table
        :columns="columns"
        :data-source="lines"
        :pagination="false"
        row-key="id"
        size="small"
        :scroll="{ x: 820, y: 360 }"
      >
        <template #bodyCell="{ column, record }">
          <template v-if="column.key === 'intactQty'">
            <a-input-number v-model:value="record.intactQty" :min="0" :precision="0" style="width: 100%" />
          </template>
          <template v-else-if="column.key === 'damageQty'">
            <a-input-number v-model:value="record.damageQty" :min="0" :precision="0" style="width: 100%" />
          </template>
          <template v-else-if="column.key === 'lostQty'">
            <a-input-number v-model:value="record.lostQty" :min="0" :precision="0" style="width: 100%" />
          </template>
          <template v-else-if="column.key === 'sumCheck'">
            <a-tag :color="lineOk(record) ? 'green' : 'red'">
              {{ lineOk(record) ? 'OK' : '≠应收' }}
            </a-tag>
          </template>
        </template>
      </a-table>
      <div class="sum">
        完好合计 <b>{{ totals.intact }}</b>
        · 破损 <b>{{ totals.damage }}</b>
        · 丢件 <b>{{ totals.lost }}</b>
        · 差异 <b>{{ totals.diff }}</b>
      </div>
    </a-spin>
  </BasicModal>
</template>

<style scoped>
.hint { color: #4b5563; font-size: 13px; margin: 0 0 12px; line-height: 1.5; }
.sum { margin-top: 12px; color: #111827; font-size: 13px; }
</style>
