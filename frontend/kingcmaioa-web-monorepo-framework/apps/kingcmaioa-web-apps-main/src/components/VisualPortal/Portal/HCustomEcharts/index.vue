<script lang="ts" setup>
import type { EchartsUIType } from '@vben/plugins/echarts';

import { inject, nextTick, onMounted, reactive, ref, toRefs } from 'vue';

import { EchartsUI, useEcharts } from '@vben/plugins/echarts';

import { getDatasetRes } from '#/api/systemData/dataset';
import CardHeader from '#/components/VisualPortal/Portal/CardHeader/index.vue';
import { getParamList } from '#/utils/kingcmaioa';

interface State {
  chart: any;
  currOption: any;
  chartData: any;
}

const props = defineProps(['activeData', 'portalId']);
const state = reactive<State>({
  chart: null,
  currOption: {},
  chartData: {},
});
const { chartData } = toRefs(state);
const emitter: any = inject('emitter');
const chartRef = ref<EchartsUIType>();
const { renderEcharts, resize } = useEcharts(chartRef);

function init() {
  if (props.activeData.dataType === 'dynamic') {
    initDynamicData();
  } else {
    state.chartData = props.activeData.option;
    renderEcharts(state.chartData);
  }
  emitter.off(`eChart${props.activeData.i}`);
  emitter.on(`eChart${props.activeData.i}`, () => {
    nextTick(() => resize());
  });
}
function initDynamicData(searchInfo?) {
  if (props.activeData.dataType !== 'dynamic' || !props.activeData.propsApi) return;
  let paramList: any[] = getParamList(props.activeData.templateJson);
  if (searchInfo && paramList.length) {
    paramList = paramList.map((o) => {
      Object.keys(searchInfo).forEach((key) => {
        if (o.field == key) o.relationField = searchInfo[key];
      });
      return o;
    });
  }
  getDatasetRes(props.activeData.propsApi, { paramList }).then((res) => {
    state.chartData = res.data || {};
    renderEcharts(state.chartData);
  });
}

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
      <template v-if="chartData">
        <EchartsUI ref="chartRef" class="box-inherit !h-full w-full p-[10px]" />
      </template>
      <div class="portal-common-noData" v-else>
        <kingcmaioa-empty />
      </div>
    </div>
  </a-card>
</template>
