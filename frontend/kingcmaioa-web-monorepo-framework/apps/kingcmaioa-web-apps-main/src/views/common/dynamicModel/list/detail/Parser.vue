<script lang="ts" setup>
import { computed } from 'vue';

import { buildUUID } from '@kingcmaioa/utils';

import Item from './Item.vue';

const props = defineProps({
  formConf: { type: Object, required: true },
  relationData: { type: Object, default: () => {} },
  formData: { type: Object },
  loading: { type: Boolean, default: false },
});
const emit = defineEmits(['toDetail']);

const getFormName = computed(() => `form-${buildUUID()}`);
const getLabelCol = computed(() => ({ style: { width: `${props.formConf.labelWidth}px` } }));
const getBindValue = computed(() => ({ ...props }));
/** 与编辑页一致：仅设计器配置了公文风格时才加表格边框 */
const getFormClass = computed(() => {
  const styleClass = props.formConf.formStyle ? `${props.formConf.formStyle} word-form-detail` : '';
  return [styleClass, 'form-detail-readonly'].filter(Boolean).join(' ');
});
const getGutter = computed(() => (props.formConf.formStyle ? 0 : props.formConf.gutter));

function toDetail(data) {
  emit('toDetail', data);
}
</script>

<template>
  <a-row :class="getFormClass">
    <a-form
      class="w-full"
      :name="getFormName"
      :colon="formConf.colon"
      :size="formConf.size"
      :disabled="true"
      :label-col="getLabelCol"
      :layout="formConf.labelPosition === 'top' ? 'vertical' : 'horizontal'"
      :label-align="formConf.labelPosition === 'right' ? 'right' : 'left'">
      <a-row :gutter="getGutter">
        <Item v-for="(item, index) in formConf.fields" :key="index" :item="item" v-bind="getBindValue" @to-detail="toDetail" />
      </a-row>
    </a-form>
  </a-row>
</template>
