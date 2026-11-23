<script lang="ts" setup>
import type { EchartsUIType } from '@vben/plugins/echarts';

import { computed, onMounted, ref, watch } from 'vue';

import { EchartsUI, useEcharts } from '@vben/plugins/echarts';
import { i18n } from '@vben/locales';
import { PO_STATUS_OPTIONS } from '../../purchaseCenter/helper/options';
import { STATUS_OPTIONS as FIRST_MILE_STATUS_OPTIONS } from '../../firstMile/helper/options';
import { SUPPLIER_STATUS_OPTIONS } from '../../supplierCenter/helper/options';
const salesStatusMap: Record<string, string> = {
  pending_audit: '待审核', pending_ship: '待发货', shipped: '已发货',
  completed: '已完成', cancelled: '已取消',
};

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
  const options = props.view === 'purchase' ? PO_STATUS_OPTIONS
    : props.view === 'warehouse' ? FIRST_MILE_STATUS_OPTIONS
      : SUPPLIER_STATUS_OPTIONS;
  const data = props.data?.length
    ? props.data.map((item) => ({
        ...item,
        name: props.view === 'sales'
          ? salesStatusMap[item.name] || item.name
          : options.find((option) => option.value === item.name)?.label || item.name,
      }))
    : [{ name: '暂无数据', value: 0 }];
  renderEcharts({
    color: ['#7367F0', '#28C76F', '#FF9F43', '#00CFE8', '#EA5455', '#A8AAAE'],
    tooltip: { trigger: 'item', formatter: '{b}: {c} ({d}%)' },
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
watch(() => [props.data, props.view, i18n.global.locale.value], render, { deep: true });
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
