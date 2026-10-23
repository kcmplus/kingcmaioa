<script lang="ts" setup>
import { computed } from 'vue';
import dayjs, { type Dayjs } from 'dayjs';

import type { PortalView, RangePreset } from '../helper/types';

const props = defineProps<{
  preset: RangePreset;
  view: PortalView;
  customRange: [number, number] | null;
}>();

const emit = defineEmits<{
  (e: 'update:preset', v: RangePreset): void;
  (e: 'update:view', v: PortalView): void;
  (e: 'update:customRange', v: [number, number] | null): void;
  (e: 'refresh'): void;
}>();

const presetOptions = [
  { label: '近 7 天', value: '7d' },
  { label: '近 30 天', value: '30d' },
  { label: '本月', value: 'month' },
  { label: '本季', value: 'quarter' },
];

const viewOptions = [
  { label: '全链路', value: 'all' },
  { label: '采购', value: 'purchase' },
  { label: '仓储', value: 'warehouse' },
  { label: '销售', value: 'sales' },
];

const pickerValue = computed<Dayjs[] | undefined>({
  get() {
    if (!props.customRange) return undefined;
    return [dayjs(props.customRange[0]), dayjs(props.customRange[1])];
  },
  set(v) {
    if (!v || v.length < 2) {
      emit('update:customRange', null);
      return;
    }
    emit('update:customRange', [v[0].startOf('day').valueOf(), v[1].endOf('day').valueOf()]);
    emit('update:preset', 'custom');
  },
});

function onPreset(v: RangePreset) {
  emit('update:preset', v);
  if (v !== 'custom') emit('update:customRange', null);
}
</script>

<template>
  <div class="filter-bar">
    <div class="filter-bar__left">
      <a-radio-group
        :value="preset === 'custom' ? undefined : preset"
        option-type="button"
        button-style="solid"
        size="small"
        :options="presetOptions"
        @update:value="onPreset" />
      <a-range-picker
        v-model:value="pickerValue"
        size="small"
        value-format=""
        :placeholder="['开始日期', '结束日期']"
        style="width: 240px" />
      <a-radio-group
        :value="view"
        option-type="button"
        size="small"
        :options="viewOptions"
        @update:value="(v: PortalView) => emit('update:view', v)" />
    </div>
    <a-button size="small" type="primary" ghost @click="emit('refresh')">刷新</a-button>
  </div>
</template>

<style scoped lang="scss">
.filter-bar {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 12px;
  flex-wrap: wrap;
  padding: 12px 14px;
  background: #fff;
  border-radius: 10px;
  box-shadow: 0 2px 8px rgba(47, 43, 61, 0.05);
  margin-bottom: 12px;
}

.filter-bar__left {
  display: flex;
  align-items: center;
  gap: 10px;
  flex-wrap: wrap;
}
</style>
