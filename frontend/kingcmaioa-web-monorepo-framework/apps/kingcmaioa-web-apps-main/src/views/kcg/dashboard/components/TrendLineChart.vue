<script lang="ts" setup>
import type { EchartsUIType } from '@vben/plugins/echarts';

import { onMounted, ref, watch } from 'vue';

import { EchartsUI, useEcharts } from '@vben/plugins/echarts';
import { i18n } from '@vben/locales';
import { kcgUi } from '#/locales/kcg-ui';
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
    color: ['#7367F0', '#00CFE8', '#28C76F'],
    tooltip: { trigger: 'axis' },
    legend: { data: [kcgUi('采购单'), kcgUi('国内入库'), kcgUi('销售单')], top: 0 },
    grid: { left: 12, right: 12, top: 40, bottom: 8, containLabel: true },
    xAxis: {
      type: 'category',
      boundaryGap: false,
      data: empty ? [kcgUi('暂无')] : props.dates,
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
watch(() => [props.dates, props.purchase, props.inbound, props.sales, i18n.global.locale.value], render, { deep: true });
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
