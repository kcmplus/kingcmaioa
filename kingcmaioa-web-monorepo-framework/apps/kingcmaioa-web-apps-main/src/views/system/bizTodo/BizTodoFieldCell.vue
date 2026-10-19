<script lang="ts" setup>
/**
 * 与在线表单列表 TableList 展示逻辑对齐：
 * - select/radio/checkbox → SelectOptionTags
 * - userSelect/createUser/modifyUser → UserSelectTags
 * - slider → kingcmaioa-slider（胶囊进度条）
 * - 其它 → 纯文本
 */
import { computed } from 'vue';

import SelectOptionTags from '#/components/FormGenerator/src/components/SelectOptionTags.vue';
import UserSelectTags from '#/components/FormGenerator/src/components/UserSelectTags.vue';

const props = defineProps<{
  row?: Record<string, any> | null;
  column?: {
    vModel?: string;
    prop?: string;
    kingcmaioaKey?: string;
    options?: any[];
    props?: Record<string, string>;
    min?: number;
    max?: number;
    step?: number;
    activeColor?: string;
    trackColor?: string;
    textColor?: string;
    showPercent?: boolean;
    barHeight?: number;
  } | null;
}>();

const fieldProp = computed(() => props.column?.vModel || props.column?.prop || '');
const kingcmaioaKey = computed(() => String(props.column?.kingcmaioaKey || ''));

const isUser = computed(() => ['userSelect', 'createUser', 'modifyUser', 'usersSelect'].includes(kingcmaioaKey.value));
const isSelect = computed(() => ['select', 'radio', 'checkbox'].includes(kingcmaioaKey.value));
const isSlider = computed(() => kingcmaioaKey.value === 'slider');

/** 与表单列表一致：优先 _name，否则原值 */
const displayValue = computed(() => {
  const p = fieldProp.value;
  const row = props.row;
  if (!row || !p) return '';
  const named = row[`${p}_name`];
  if (named != null && named !== '') return named;
  return row[p] ?? '';
});

const rawValue = computed(() => {
  const p = fieldProp.value;
  const row = props.row;
  if (!row || !p) return undefined;
  return row[p];
});

/** 进度数值：优先 _name，再原值 */
const sliderValue = computed(() => {
  const v = displayValue.value;
  const n = Number(v);
  return Number.isFinite(n) ? n : 0;
});

/** 用户 id：与 TableList 一致，优先 *_kingcmaioaId */
const userIds = computed(() => {
  const p = fieldProp.value;
  const row = props.row;
  if (!row || !p) return undefined;
  return row[`${p}_kingcmaioaId`] ?? row[p];
});

const plainText = computed(() => {
  const v = displayValue.value;
  if (v == null) return '';
  if (typeof v === 'object') {
    try {
      return JSON.stringify(v);
    } catch {
      return '';
    }
  }
  return String(v);
});
</script>

<template>
  <div class="biz-todo-field-cell" :class="{ 'is-slider': isSlider }">
    <SelectOptionTags
      v-if="isSelect && fieldProp"
      :value="displayValue"
      :raw-value="rawValue"
      :options="column?.options || []"
      :field-names="column?.props || { label: 'fullName', value: 'id' }" />
    <UserSelectTags
      v-else-if="isUser && fieldProp"
      :value="displayValue"
      :ids="userIds" />
    <kingcmaioa-slider
      v-else-if="isSlider && fieldProp"
      :value="sliderValue"
      :min="column?.min ?? 0"
      :max="column?.max ?? 100"
      :step="column?.step ?? 1"
      :active-color="column?.activeColor || '#4A6FA5'"
      :track-color="column?.trackColor || '#EBEFF5'"
      :text-color="column?.textColor || '#8C9BAB'"
      :show-percent="column?.showPercent !== false"
      :bar-height="column?.barHeight ?? 8"
      disabled />
    <span v-else class="biz-todo-field-text">{{ plainText }}</span>
  </div>
</template>

<style scoped lang="scss">
.biz-todo-field-cell {
  display: block;
  max-width: 100%;
  overflow: hidden;

  &.is-slider {
    overflow: visible;
    min-width: 96px;
  }
}

.biz-todo-field-text {
  display: block;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}
</style>
