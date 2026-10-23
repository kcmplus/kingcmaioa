<script lang="ts" setup>
import { reactive, ref } from 'vue';
import { BasicModal, useModal } from '@kingcmaioa/ui/modal';
import { useMessage } from '@kingcmaioa/hooks';
import { markShip } from '#/api/kcg/purchaseCenter';

const emit = defineEmits(['done']);
const { createMessage } = useMessage();
const [registerShip, { openModal: openShip, closeModal: closeShip, setModalProps: setShipProps }] = useModal();

const currentId = ref('');
const shipForm = reactive({ trackingNo: '', carrier: '' });

function openShipModal(row: Recordable) {
  currentId.value = row?.id;
  shipForm.trackingNo = row?.domesticTrackingNo || row?.trackingNo || '';
  shipForm.carrier = row?.carrier || '';
  openShip(true);
}

async function confirmShip() {
  const trackingNo = (shipForm.trackingNo || '').trim();
  if (!trackingNo) {
    createMessage.warning('请填写发货单号');
    return;
  }
  setShipProps({ confirmLoading: true });
  try {
    await markShip(currentId.value, { trackingNo, carrier: (shipForm.carrier || '').trim() });
    createMessage.success('已确认发货');
    closeShip();
    emit('done');
  } catch (e: any) {
    createMessage.error(e?.message || '确认发货失败');
  } finally {
    setShipProps({ confirmLoading: false });
  }
}

defineExpose({ openShipModal });
</script>

<template>
  <BasicModal
    @register="registerShip"
    title="确认发货"
    :width="480"
    :centered="true"
    :mask-closable="false"
    :destroy-on-close="true"
    show-ok-btn
    ok-text="确认发货"
    @ok="confirmShip"
  >
    <a-form layout="vertical">
      <a-form-item label="发货单号" required>
        <a-input v-model:value="shipForm.trackingNo" placeholder="请输入供应商发货单号" allow-clear />
      </a-form-item>
      <a-form-item label="承运商">
        <a-input v-model:value="shipForm.carrier" placeholder="选填" allow-clear />
      </a-form-item>
    </a-form>
  </BasicModal>
</template>
