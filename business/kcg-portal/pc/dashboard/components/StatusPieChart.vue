<script lang="ts" setup>
import type { EchartsUIType } from '@vben/plugins/echarts';

import { computed, onMounted, ref, watch } from 'vue';

import { EchartsUI, useEcharts } from '@vben/plugins/echarts';

import type { PortalView } from '../helper/types';

const props = defineProps<{
  data: { name: string; value: number }[];
  view: PortalView;
}>();

const chartRef = ref<EchartsUIType>();
const { renderEcharts } = useEcharts(chartRef);

const title = computed(() => {
  if (props.view === 'purchase') return '采购状态分布（饼图）';
  if (props.view === 'warehouse') return '头程状态分布（饼图）';
  if (props.view === 'sales') return '销售状态分布（饼图）';
  return '供应商状态分布（饼图）';
});

function render() {
  const data = props.data?.length ? props.data : [{ name: '暂无数据', value: 0 }];
  renderEcharts({
    color: ['#267F88', '#3476AE', '#3F9B79', '#C68A3A', '#B96855', '#9AA9B1'],
    tooltip: { trigger: 'item', formatter: '{b}: {c} 项 ({d}%)' },
    legend: { type: 'scroll', bottom: 0 },
    series: [
      {
        type: 'pie',
        radius: ['40%', '65%'],
        center: ['50%', '46%'],
        itemStyle: { borderRadius: 6, borderColor: '#fff', borderWidth: 2 },
        label: { formatter: '{b}\n{d}%' },
        data,
      },
    ],
  });
}

onMounted(render);
watch(() => [props.data, props.view], render, { deep: true });
</script>

<template>
  <a-card class="portal-card" :bordered="false" :title="title">
    <EchartsUI ref="chartRef" height="300px" />
  </a-card>
</template>

<style scoped lang="scss">
.portal-card {
  border-radius: 10px;
  box-shadow: 0 2px 8px rgba(47, 43, 61, 0.05);
  height: 100%;
  :deep(.ant-card-head-title) {
    font-size: 15px;
    font-weight: 600;
    padding: 10px 0;
  }
}
</style>
