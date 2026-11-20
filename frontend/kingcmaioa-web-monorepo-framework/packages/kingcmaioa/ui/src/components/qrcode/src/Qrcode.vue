<script lang="ts" setup>
import { computed, ref, watch } from 'vue';

import { isNullOrUnDef } from '@kingcmaioa/utils';

import { globalShareState } from '@vben-core/shared/global-state';

import { QrCode } from '../../../core';
import { qrcodeProps } from './props';

defineOptions({ inheritAttrs: false, name: 'KingcmaioaQrcode' });
const props = defineProps(qrcodeProps);
const { useGeneratorStore } = globalShareState.getStores();
const generatorStore = useGeneratorStore();
const relationText = ref('');

const options = computed(() => ({
  color: { dark: props.colorDark, light: props.colorLight },
  margin: 1,
}));
const qrcode = computed(() => {
  const dynamicModelExtra = generatorStore.getDynamicModelExtra;
  if (props.dataType === 'static') {
    return props.staticText;
  } else if (props.dataType === 'relation') {
    return relationText.value;
  } else {
    if (props.formData && dynamicModelExtra && dynamicModelExtra.id && dynamicModelExtra.modelId) {
      const json = {
        fid: dynamicModelExtra.flowId || '',
        ftid: dynamicModelExtra.taskId || '',
        id: dynamicModelExtra.id,
        mid: dynamicModelExtra.modelId,
        mt: dynamicModelExtra.type,
        opt: dynamicModelExtra.opType,
        pid: dynamicModelExtra.processId || '',
        t: 'DFD',
      };
      return JSON.stringify(json);
    }
    return '';
  }
});

watch(
  () => props.formData,
  (val) => {
    if (!val || props.dataType !== 'relation' || !props.relationField) return;
    const list = props.relationField.split(',');
    const joint = props.joint || '';
    let text = '';
    for (const [i, e] of list.entries()) {
      text += (i ? joint : '') + (isNullOrUnDef(val[e]) ? '' : val[e]);
    }
    relationText.value = text;
  },
  { deep: true, immediate: true },
);
</script>

<template>
  <div class="kingcmaioa-qrcode">
    <QrCode :options="options" :value="qrcode" :width="width" tag="img" />
  </div>
</template>
<style lang="scss" scoped>
.kingcmaioa-qrcode {
  width: 100%;
  max-width: 100% !important;
  min-height: 40px;
  padding: 0;
}
</style>
