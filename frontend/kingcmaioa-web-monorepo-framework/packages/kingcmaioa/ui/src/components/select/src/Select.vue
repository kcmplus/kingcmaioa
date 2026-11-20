<script lang="ts" setup>
import type { FieldNames } from './props';

import { computed, ref, unref, watch } from 'vue';

import { useAttrs } from '@kingcmaioa/hooks';

import { selectProps } from './props';

defineOptions({ inheritAttrs: false, name: 'KingcmaioaSelect' });
const props = defineProps(selectProps);
const emit = defineEmits(['update:value', 'change']);
defineExpose({ getSelectRef });
const attrs = useAttrs({ excludeDefaultKeys: false });
const innerValue = ref('');
const selectRef = ref(null);

const getFieldNames = computed((): Required<FieldNames> => {
  const { fieldNames } = props;
  return {
    disabled: 'disabled',
    label: 'fullName',
    options: '',
    value: 'id',
    ...fieldNames,
  };
});
const getOptionFilterProp = computed(() => props.optionFilterProp || unref(getFieldNames).label);
const getBindValue = computed(() => ({
  ...unref(attrs),
  ...props,
  fieldNames: unref(getFieldNames),
  getPopupContainer: () => document.body,
  mode: props.multiple ? 'multiple' : '',
  optionFilterProp: unref(getOptionFilterProp),
  showArrow: Reflect.has(unref(attrs), 'showArrow') ? (unref(attrs) as { showArrow: boolean }).showArrow : true,
}));

/** 选项是否配置了标签色 */
const hasOptionColors = computed(() =>
  (props.options || []).some((o: any) => o && (o.bgColor || o.color)),
);

watch(
  () => unref(props.value),
  (val) => {
    setValue(val);
  },
  { immediate: true },
);

function setValue(value) {
  innerValue.value = value || value === 0 ? value : undefined;
}
function onChange(val, option) {
  emit('update:value', val);
  emit('change', val, option);
}
function getSelectRef() {
  const select = unref(selectRef);
  if (!select) {
    throw new Error('select is null!');
  }
  return select;
}

function findOption(value: any) {
  const valueKey = unref(getFieldNames).value || 'id';
  return (props.options || []).find((o: any) => o?.[valueKey] === value || String(o?.[valueKey]) === String(value));
}

function resolveOptionRecord(option: any) {
  if (!option || typeof option !== 'object') return option;
  // ant-design-vue option 插槽可能包一层，颜色字段在原始 option 上
  if (option.bgColor || option.color) return option;
  if (option.option && typeof option.option === 'object') return { ...option, ...option.option };
  return option;
}

function getOptionTagStyle(option: any) {
  const o = resolveOptionRecord(option);
  if (!o) return undefined;
  const bg = o.bgColor;
  const color = o.color;
  if (!bg && !color) return undefined;
  return {
    background: bg || '#f5f5f5',
    color: color || 'rgba(0,0,0,0.88)',
  };
}

function getOptionLabel(option: any) {
  const o = resolveOptionRecord(option);
  if (!o) return '';
  if (typeof o === 'string' || typeof o === 'number') return String(o);
  const labelKey = unref(getFieldNames).label || 'fullName';
  return o[labelKey] ?? o.fullName ?? o.label ?? '';
}
</script>

<template>
  <a-select
    v-bind="getBindValue"
    ref="selectRef"
    v-model:value="innerValue"
    :class="{ 'kingcmaioa-select--colored': hasOptionColors }"
    @change="onChange">
    <template v-for="item in Object.keys($slots)" #[item]="data">
      <slot :name="item" v-bind="data || {}"></slot>
    </template>
    <!-- 下拉项：彩色标签 -->
    <template v-if="hasOptionColors && !$slots.option" #option="item">
      <span
        v-if="getOptionTagStyle(item)"
        class="kingcmaioa-select-option-tag"
        :style="getOptionTagStyle(item)">
        {{ getOptionLabel(item) }}
      </span>
      <span v-else>{{ getOptionLabel(item) }}</span>
    </template>
    <!-- 单选选中回显 -->
    <template v-if="hasOptionColors && !$slots.optionLabel" #optionLabel="item">
      <span
        v-if="getOptionTagStyle(item)"
        class="kingcmaioa-select-option-tag"
        :style="getOptionTagStyle(item)">
        {{ getOptionLabel(item) }}
      </span>
      <span v-else>{{ getOptionLabel(item) }}</span>
    </template>
    <!-- 多选 tag -->
    <template v-if="hasOptionColors && !$slots.tagRender" #tagRender="{ label, value, closable, onClose }">
      <span
        class="kingcmaioa-select-option-tag kingcmaioa-select-option-tag--multi"
        :style="getOptionTagStyle(findOption(value)) || { background: '#f5f5f5', color: 'rgba(0,0,0,0.88)' }">
        {{ label }}
        <span v-if="closable" class="kingcmaioa-select-option-tag__close" @click.stop="onClose">×</span>
      </span>
    </template>
  </a-select>
</template>

<style lang="scss">
.kingcmaioa-select-option-tag {
  display: inline-block;
  max-width: 100%;
  padding: 0 10px;
  overflow: hidden;
  font-size: 12px;
  line-height: 22px;
  vertical-align: middle;
  text-overflow: ellipsis;
  white-space: nowrap;
  border-radius: 11px;
}

.kingcmaioa-select-option-tag--multi {
  margin-right: 4px;
  margin-bottom: 2px;
}

.kingcmaioa-select-option-tag__close {
  margin-left: 4px;
  font-size: 12px;
  line-height: 1;
  cursor: pointer;
  opacity: 0.75;

  &:hover {
    opacity: 1;
  }
}

.kingcmaioa-select--colored {
  .ant-select-selection-item {
    display: flex;
    align-items: center;
  }
}
</style>
