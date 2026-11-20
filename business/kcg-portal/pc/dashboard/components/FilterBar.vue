<script lang="ts" setup>
import { computed } from 'vue';
import dayjs, { type Dayjs } from 'dayjs';
import type { PortalView, RangePreset } from '../helper/types';

const props = defineProps<{ preset: RangePreset; view: PortalView; customRange: [number, number] | null; loading?: boolean; lastRefresh?: string }>();
const emit = defineEmits<{
  (e: 'update:preset', v: RangePreset): void;
  (e: 'update:view', v: PortalView): void;
  (e: 'update:customRange', v: [number, number] | null): void;
  (e: 'refresh'): void;
}>();

const presetOptions = [
  { label: '今天', value: 'today' },
  { label: '近 7 天', value: '7d' },
  { label: '近 30 天', value: '30d' },
  { label: '本月', value: 'month' },
  { label: '本季度', value: 'quarter' },
];
const viewOptions = [
  { label: '全链路', value: 'all' },
  { label: '采购', value: 'purchase' },
  { label: '仓储物流', value: 'warehouse' },
  { label: '销售', value: 'sales' },
];
const pickerValue = computed<Dayjs[] | undefined>({
  get: () => props.customRange ? [dayjs(props.customRange[0]), dayjs(props.customRange[1])] : undefined,
  set: (v) => {
    if (!v || v.length < 2) return emit('update:customRange', null);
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
  <div class="range-control">
    <div class="range-control__copy"><span class="range-control__label">数据范围</span><span class="range-control__hint">期间新增 · 当前存量分开统计</span></div>
    <a-radio-group :value="preset === 'custom' ? undefined : preset" option-type="button" button-style="solid" size="small" :options="presetOptions" @update:value="onPreset" />
    <a-range-picker v-model:value="pickerValue" size="small" :placeholder="['开始日期', '结束日期']" />
    <span class="range-control__refresh">{{ lastRefresh || '尚未刷新' }}</span>
    <a-button size="small" type="text" :loading="loading" @click="emit('refresh')">刷新数据</a-button>
  </div>
  <div class="view-switch"><span>观察视角</span><a-radio-group :value="view" option-type="button" button-style="solid" size="small" :options="viewOptions" @update:value="(v: PortalView) => emit('update:view', v)" /></div>
</template>

<style scoped lang="scss">
.range-control { display:flex; align-items:center; justify-content:flex-end; gap:10px; flex-wrap:wrap; }
.range-control__copy { display:flex; flex-direction:column; align-items:flex-end; margin-right:4px; }
.range-control__label { color:#19324d; font-size:13px; font-weight:700; }
.range-control__hint,.range-control__refresh { color:#8290a1; font-size:11px; }
.view-switch { display:flex; align-items:center; justify-content:flex-end; gap:9px; margin-top:10px; color:#8290a1; font-size:12px; }
:deep(.ant-radio-button-wrapper) { border-color:#d9e3ea; color:#607487; background:#fff; }
:deep(.ant-radio-button-wrapper-checked) { color:#fff; background:#167c80; border-color:#167c80; }
@media (max-width:900px) { .range-control { justify-content:flex-start; } .range-control__copy { align-items:flex-start; width:100%; } .view-switch { justify-content:flex-start; } }
</style>
