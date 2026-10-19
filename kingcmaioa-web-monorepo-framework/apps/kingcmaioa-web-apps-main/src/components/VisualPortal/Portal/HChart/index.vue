<script lang="ts" setup>
import type { EchartsUIType } from '@vben/plugins/echarts';

import { inject, onMounted, ref } from 'vue';

import { EchartsUI } from '@vben/plugins/echarts';

import { useEChart } from '../../Design/hooks/useEChart';

const props = defineProps(['activeData', 'portalId']);
const chartRef = ref<EchartsUIType>();
const { CardHeader, init, initDynamicData } = useEChart(props.activeData, chartRef);
const emitter: any = inject('emitter');

onMounted(() => {
  init();
  emitter.off(`portal${props.portalId}${props.activeData.i}`);
  emitter.on(`portal${props.portalId}${props.activeData.i}`, initDynamicData);
});
</script>
<template>
  <a-card class="portal-card-box">
    <template #title v-if="activeData.title">
      <CardHeader :title="activeData.title" :card="activeData.card" />
    </template>
    <div class="portal-card-body h-full">
      <EchartsUI ref="chartRef" class="box-inherit !h-full w-full p-[10px]" />
    </div>
  </a-card>
</template>
