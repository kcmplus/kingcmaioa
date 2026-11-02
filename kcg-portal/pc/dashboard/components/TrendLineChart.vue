<script lang="ts" setup>
import type { EchartsUIType } from '@vben/plugins/echarts';

import { onMounted, ref, watch } from 'vue';

import { EchartsUI, useEcharts } from '@vben/plugins/echarts';
import * as echarts from 'echarts';

const props = defineProps<{
  dates: string[];
  purchase: number[];
  inbound: number[];
  sales: number[];
}>();

const chartRef = ref<EchartsUIType>();
const { renderEcharts } = useEcharts(chartRef);

function render() {
  const empty = !props.dates?.length;
  renderEcharts({
    color: ['#3476AE', '#3F9B79', '#B96855'],
    tooltip: { trigger: 'axis', axisPointer: { type: 'line', lineStyle: { color: '#9cb2ba' } } },
    legend: { data: ['采购新增', '国内入库新增', '销售新增'], top: 0, textStyle: { color: '#6e808c', fontSize: 11 } },
    grid: { left: 12, right: 12, top: 40, bottom: 8, containLabel: true },
    xAxis: {
      type: 'category',
      boundaryGap: false,
      data: empty ? ['暂无'] : props.dates,
      axisTick: { show: false },
    },
    yAxis: {
      type: 'value',
      minInterval: 1,
      splitLine: { lineStyle: { type: 'dashed', color: '#eee' } },
    },
    graphic: empty
      ? [{ type: 'text', left: 'center', top: 'middle', style: { text: '暂无趋势数据', fill: '#a8aaae', fontSize: 13 } }]
      : undefined,
    series: [
      {
        name: '采购单',
        type: 'line',
        smooth: true,
        data: empty ? [0] : props.purchase,
        areaStyle: {
          color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
            { offset: 0, color: 'rgba(115,103,240,0.28)' },
            { offset: 1, color: 'rgba(115,103,240,0.02)' },
          ]),
        },
      },
      {
        name: '国内入库',
        type: 'line',
        smooth: true,
        data: empty ? [0] : props.inbound,
      },
      {
        name: '销售单',
        type: 'line',
        smooth: true,
        data: empty ? [0] : props.sales,
        areaStyle: {
          color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
            { offset: 0, color: 'rgba(40,199,111,0.25)' },
            { offset: 1, color: 'rgba(40,199,111,0.02)' },
          ]),
        },
      },
    ],
  });
}

onMounted(render);
watch(() => [props.dates, props.purchase, props.inbound, props.sales], render, { deep: true });
</script>

<template>
  <a-card class="portal-card" :bordered="false" title="业务量趋势（折线图）">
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
