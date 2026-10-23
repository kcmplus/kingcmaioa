<script lang="ts" setup>
/**
 * 商品中心级联选择：挂 body，避免被 BasicPopup overflow 裁切。
 */
import { computed } from 'vue';
import { Cascader } from 'ant-design-vue';
import type { DictOption } from './helper/options';

defineOptions({ name: 'VxCascader', inheritAttrs: false });

const props = withDefaults(
  defineProps<{
    options?: DictOption[];
    placeholder?: string;
    allowClear?: boolean;
    changeOnSelect?: boolean;
    disabled?: boolean;
  }>(),
  {
    options: () => [],
    placeholder: '请选择',
    allowClear: true,
    changeOnSelect: false,
    disabled: false,
  },
);

/** [一级 value, 二级 value] */
const model = defineModel<(string | number)[] | undefined>({ default: undefined });

const cascaderOptions = computed(() =>
  (props.options || []).map((o) => ({
    label: o.label,
    value: o.value,
    children: (o.children || []).map((c) => ({
      label: c.label,
      value: c.value,
    })),
  })),
);

function getPopupContainer() {
  if (typeof document !== 'undefined' && document.body) return document.body;
  return undefined as any;
}
</script>

<template>
  <Cascader
    v-model:value="model"
    :options="cascaderOptions"
    :placeholder="placeholder"
    :allow-clear="allowClear"
    :change-on-select="changeOnSelect"
    :disabled="disabled"
    :show-search="true"
    :get-popup-container="getPopupContainer"
    style="width: 100%"
    expand-trigger="hover"
  />
</template>
