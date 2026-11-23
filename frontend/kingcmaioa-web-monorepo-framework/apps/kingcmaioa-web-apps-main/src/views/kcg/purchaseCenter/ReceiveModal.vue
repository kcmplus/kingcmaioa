<script lang="ts" setup>
import { computed, ref } from 'vue';
import { BasicModal, useModal } from '@kingcmaioa/ui/modal';
import { useMessage } from '@kingcmaioa/hooks';
import { useI18n } from '@vben/locales';
import { getInfo, markReceive } from '#/api/kcg/purchaseCenter';

defineOptions({ name: 'KcgPurchaseReceiveModal' });

const emit = defineEmits<{ done: [result?: Recordable] }>();
const { createMessage } = useMessage();
const { t } = useI18n();
const [registerModal, { openModal, closeModal, setModalProps }] = useModal();

const loading = ref(false);
const poId = ref('');
const poNo = ref('');
const lines = ref<Recordable[]>([]);

const columns = computed(() => [
  { title: t('kcg.purchaseCenter.dialogs.receive.product'), dataIndex: 'productName', key: 'productName', width: 180 },
  { title: t('kcg.purchaseCenter.dialogs.receive.sku'), dataIndex: 'skuCode', key: 'skuCode', width: 120 },
  { title: t('kcg.purchaseCenter.dialogs.receive.expected'), dataIndex: 'qty', key: 'qty', width: 80 },
  { title: t('kcg.purchaseCenter.dialogs.receive.intact'), key: 'intactQty', width: 100 },
  { title: t('kcg.purchaseCenter.dialogs.receive.damaged'), key: 'damageQty', width: 100 },
  { title: t('kcg.purchaseCenter.dialogs.receive.lost'), key: 'lostQty', width: 100 },
  { title: t('kcg.purchaseCenter.dialogs.receive.sumCheck'), key: 'sumCheck', width: 90 },
]);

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
    createMessage.warning(t('kcg.purchaseCenter.dialogs.receive.invalidOrder'));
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
    createMessage.error(e?.message || t('kcg.purchaseCenter.dialogs.receive.loadFailed'));
  } finally {
    loading.value = false;
  }
}

async function onOk() {
  if (!poId.value) return;
  for (const r of lines.value) {
    if (!lineOk(r)) {
      createMessage.warning(t('kcg.purchaseCenter.dialogs.receive.quantityMismatch', {
        product: r.productName || r.skuCode,
      }));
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
      createMessage.success(t('kcg.purchaseCenter.dialogs.receive.completedWithException', {
        exceptionNo: data.exceptionNo,
      }));
    } else {
      createMessage.success(t('kcg.purchaseCenter.dialogs.receive.completed'));
    }
    closeModal();
    emit('done', data);
  } catch (e: any) {
    createMessage.error(e?.message || t('kcg.purchaseCenter.dialogs.receive.failed'));
  } finally {
    setModalProps({ confirmLoading: false });
  }
}

defineExpose({ openReceiveModal });
</script>

<template>
  <BasicModal
    @register="registerModal"
    :title="t('kcg.purchaseCenter.dialogs.receive.title')"
    :width="900"
    :centered="true"
    :mask-closable="false"
    :destroy-on-close="true"
    show-ok-btn
    :ok-text="t('kcg.purchaseCenter.dialogs.receive.confirm')"
    @ok="onOk"
  >
    <a-spin :spinning="loading">
      <p class="hint">
        {{ t('kcg.purchaseCenter.dialogs.receive.receiptRule', { poNo: poNo || poId }) }}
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
              {{ lineOk(record) ? t('kcg.purchaseCenter.dialogs.receive.valid') : t('kcg.purchaseCenter.dialogs.receive.mismatch') }}
            </a-tag>
          </template>
        </template>
      </a-table>
      <div class="sum">
        {{ t('kcg.purchaseCenter.dialogs.receive.intactTotal') }} <b>{{ totals.intact }}</b>
        · {{ t('kcg.purchaseCenter.dialogs.receive.damagedTotal') }} <b>{{ totals.damage }}</b>
        · {{ t('kcg.purchaseCenter.dialogs.receive.lostTotal') }} <b>{{ totals.lost }}</b>
        · {{ t('kcg.purchaseCenter.dialogs.receive.difference') }} <b>{{ totals.diff }}</b>
      </div>
    </a-spin>
  </BasicModal>
</template>

<style scoped>
.hint { color: #4b5563; font-size: 13px; margin: 0 0 12px; line-height: 1.5; }
.sum { margin-top: 12px; color: #111827; font-size: 13px; }
</style>
