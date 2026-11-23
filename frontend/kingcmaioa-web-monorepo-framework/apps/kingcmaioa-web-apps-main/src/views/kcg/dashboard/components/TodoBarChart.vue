<script lang="ts" setup>
import type { EchartsUIType } from '@vben/plugins/echarts';

import { onMounted, ref, watch } from 'vue';

import { EchartsUI, useEcharts } from '@vben/plugins/echarts';
import { i18n } from '@vben/locales';
import { kcgUi } from '#/locales/kcg-ui';
import { systemLabel } from '../helper/presentation';

const props = defineProps<{
  labels: string[];
  values: number[];
}>();

const chartRef = ref<EchartsUIType>();
const { renderEcharts } = useEcharts(chartRef);

function render() {
  renderEcharts({
    color: ['#7367F0'],
    tooltip: { trigger: 'axis', axisPointer: { type: 'shadow' } },
    grid: { left: 12, right: 12, top: 24, bottom: 8, containLabel: true },
    xAxis: {
      type: 'category',
      data: props.labels?.length ? props.labels.map(systemLabel) : [kcgUi('暂无')],
      axisLabel: { interval: 0, rotate: props.labels?.length > 5 ? 20 : 0, fontSize: 11 },
    },
    yAxis: {
      type: 'value',
      minInterval: 1,
      splitLine: { lineStyle: { type: 'dashed', color: '#eee' } },
    },
    series: [
      {
        type: 'bar',
        barMaxWidth: 36,
        data: props.values?.length ? props.values : [0],
        itemStyle: {
          borderRadius: [6, 6, 0, 0],
          color: {
            type: 'linear',
            x: 0,
            y: 0,
            x2: 0,
            y2: 1,
            colorStops: [
              { offset: 0, color: '#7367F0' },
              { offset: 1, color: '#9E95F5' },
            ],
          },
        },
      },
    ],
  });
}

onMounted(render);
watch(() => [props.labels, props.values, i18n.global.locale.value], render, { deep: true });
</script>

<template>
  <a-card class="portal-card" :bordered="false" title="各阶段待办对比（柱状图）">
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
