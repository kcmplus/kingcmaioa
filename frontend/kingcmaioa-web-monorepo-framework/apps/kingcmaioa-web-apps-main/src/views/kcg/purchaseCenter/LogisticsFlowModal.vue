<script lang="ts" setup>
import { reactive, ref } from 'vue';
import { BasicModal, useModal } from '@kingcmaioa/ui/modal';
import { useMessage } from '@kingcmaioa/hooks';
import { useI18n } from '@vben/locales';
import { markShip } from '#/api/kcg/purchaseCenter';

const emit = defineEmits(['done']);
const { createMessage } = useMessage();
const { t } = useI18n();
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
    createMessage.warning(t('kcg.purchaseCenter.dialogs.ship.missingTracking'));
    return;
  }
  setShipProps({ confirmLoading: true });
  try {
    await markShip(currentId.value, { trackingNo, carrier: (shipForm.carrier || '').trim() });
    createMessage.success(t('kcg.purchaseCenter.dialogs.ship.confirmed'));
    closeShip();
    emit('done');
  } catch (e: any) {
    createMessage.error(e?.message || t('kcg.purchaseCenter.dialogs.ship.failed'));
  } finally {
    setShipProps({ confirmLoading: false });
  }
}

defineExpose({ openShipModal });
</script>

<template>
  <BasicModal
    @register="registerShip"
    :title="t('kcg.purchaseCenter.dialogs.ship.title')"
    :width="480"
    :centered="true"
    :mask-closable="false"
    :destroy-on-close="true"
    show-ok-btn
    :ok-text="t('kcg.purchaseCenter.dialogs.ship.title')"
    @ok="confirmShip"
  >
    <a-form layout="vertical">
      <a-form-item :label="t('kcg.purchaseCenter.dialogs.ship.trackingNo')" required>
        <a-input v-model:value="shipForm.trackingNo" :placeholder="t('kcg.purchaseCenter.dialogs.ship.trackingPlaceholder')" allow-clear />
      </a-form-item>
      <a-form-item :label="t('kcg.purchaseCenter.dialogs.ship.carrier')">
        <a-input v-model:value="shipForm.carrier" :placeholder="t('kcg.purchaseCenter.dialogs.ship.optional')" allow-clear />
      </a-form-item>
    </a-form>
  </BasicModal>
</template>
