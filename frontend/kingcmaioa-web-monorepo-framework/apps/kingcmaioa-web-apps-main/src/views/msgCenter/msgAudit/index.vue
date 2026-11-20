<script lang="ts" setup>
import { computed, markRaw, onMounted, onUnmounted, reactive, ref, toRefs, watch } from 'vue';

import { useDebounceFn } from '@vueuse/core';
import * as echarts from 'echarts';

import { getMsgAuditList } from '#/api/msgCenter/msgMonitor';

interface State {
  startTime: number;
  pieChart: any;
  ringChart: any;
  barChart: any;
  statsData: any;
  pieChartOption: any;
  ringChartOption: any;
  barChartOption: any;
  loading: boolean;
}

defineOptions({ name: 'MsgCenterMsgAudit' });

const pieRef = ref<HTMLElement>();
const ringRef = ref<HTMLElement>();
const barRef = ref<HTMLElement>();

const colors = ['#5BA7FD', '#4676F8', '#C27FFC', '#6D67FC', '#FFA67C', '#68E26C', '#65CFFF', '#FD8CAE'];
const pieChartOptionDefault = {
  tooltip: {
    trigger: 'item',
    formatter: '{b}: {c} ({d}%)',
  },
  legend: {
    orient: 'horizontal',
    bottom: 10,
    left: 'center',
    itemWidth: 12,
    itemHeight: 12,
    textStyle: {
      fontSize: 12,
      color: '#666',
    },
  },
  series: [
    {
      name: '公告状态',
      type: 'pie',
      radius: [0, '70%'],
      center: ['50%', '45%'],
      avoidLabelOverlap: false,
      selectedMode: 'single',
      label: {
        show: true,
        normal: {
          formatter: '{d}%',
        },
      },
      emphasis: {
        label: {
          show: false,
        },
      },
      labelLine: {
        show: true,
      },
    },
  ],
};
const ringChartOptionDefault = {
  series: [
    {
      type: 'pie',
      radius: ['60%', '80%'],
      startAngle: 90,
      silent: true,
      itemStyle: {
        borderWidth: 0,
      },
      label: {
        show: true,
        position: 'center',
        rich: {
          a: {
            fontSize: 28,
            fontWeight: 'bold',
            color: '#333',
            lineHeight: 40,
          },
          b: {
            fontSize: 14,
            color: '#999',
            lineHeight: 20,
          },
        },
      },
    },
  ],
};
const barChartOptionDefault = {
  tooltip: {
    trigger: 'axis',
    axisPointer: {
      type: 'shadow',
    },
  },
  legend: {
    bottom: 0,
    itemWidth: 12,
    itemHeight: 12,
    textStyle: {
      fontSize: 11,
    },
  },
  grid: {
    left: '3%',
    right: '4%',
    bottom: '15%',
    top: '3%',
    containLabel: true,
  },
  xAxis: {
    type: 'category',
    axisLabel: {
      fontSize: 11,
      color: '#666',
    },
    axisLine: {
      lineStyle: {
        color: '#e8e8e8',
      },
    },
  },
  yAxis: {
    type: 'value',
    axisLabel: {
      fontSize: 11,
      color: '#666',
    },
    splitLine: {
      lineStyle: {
        color: '#f0f0f0',
      },
    },
  },
};
const state = reactive<State>({
  startTime: 7,
  pieChart: null,
  ringChart: null,
  barChart: null,
  statsData: {
    sendSuccess: 0,
    sendFail: 0,
    sending: 0,
    reachRate: 0,
  },
  pieChartOption: pieChartOptionDefault,
  ringChartOption: ringChartOptionDefault,
  barChartOption: barChartOptionDefault,
  loading: false,
});

const { startTime, loading } = toRefs(state);

const statusList = computed(() => [
  { id: 1, label: '已发送', count: state.statsData.sendSuccess },
  { id: 2, label: '发送失败', count: state.statsData.sendFail },
  { id: 3, label: '正在发送', count: state.statsData.sending },
]);
const handleResizeDebounce = useDebounceFn(() => {
  const charts = [state.pieChart, state.ringChart, state.barChart];
  charts.forEach((chart) => {
    if (chart && typeof chart.resize === 'function' && !chart.isDisposed()) chart.resize();
  });
}, 500);
const handleStartTimeDebounce = useDebounceFn(() => {
  initAllCharts();
}, 500);

watch(
  () => state.startTime,
  () => {
    handleStartTimeDebounce();
  },
);

function initCharts(chart: any, chartRef: any) {
  if (chart) chart.dispose();
  if (!chartRef.value) return;

  const existingInstance = echarts.getInstanceByDom(chartRef.value);
  if (existingInstance) existingInstance.dispose();

  return echarts.init(chartRef.value);
}
function initPieChart() {
  const chart: any = initCharts(state.pieChart, pieRef);
  if (!chart) return;
  chart.setOption(state.pieChartOption);
  state.pieChart = markRaw(chart);
}
function initRingChart() {
  const chart: any = initCharts(state.ringChart, ringRef);
  if (!chart) return;
  chart.setOption(state.ringChartOption);
  state.ringChart = markRaw(chart);
}

function initBarChart() {
  const chart: any = initCharts(state.barChart, barRef);
  if (!chart) return;
  chart.setOption(state.barChartOption);
  state.barChart = markRaw(chart);
}
function initAllCharts() {
  state.loading = true;
  getMsgAuditList(state.startTime).then((res) => {
    state.loading = false;
    state.statsData = res.data;
    state.statsData.reachRate = res.data.msgSuccessRate || 0;
    const noticeInfo = res.data.noticeInfo || {};
    const msgTypeInfo = res.data.msgTypeInfo || [];

    const legendData = msgTypeInfo.msgTypeList.map((item) => item.name);
    state.pieChartOption = {
      ...state.pieChartOption,
      series: [
        {
          ...state.pieChartOption.series[0],
          data: [
            { value: noticeInfo.sendSuccess, name: '发送成功', itemStyle: { color: '#2FC663' }, selected: true, selectedOffset: 10 },
            { value: noticeInfo.sending, name: '发送中', itemStyle: { color: '#58CCFF' } },
            { value: noticeInfo.sendFail, name: '发送失败', itemStyle: { color: '#FFD034' } },
          ],
        },
      ],
    };
    state.ringChartOption = {
      series: [
        {
          ...state.ringChartOption.series[0],
          label: {
            ...state.ringChartOption.series[0].label,
            formatter: () => {
              const reachRate = Number(res.data.msgSuccessRate).toFixed(2) || 0;
              return `{a|${reachRate}%}\n{b|触达率}`;
            },
          },
          data: [
            {
              value: state.statsData.reachRate,
              itemStyle: { color: '#52c41a' },
            },
            {
              value: 100 - state.statsData.reachRate,
              itemStyle: { color: '#f0f0f0' },
            },
          ],
        },
      ],
    };
    state.barChartOption = {
      ...state.barChartOption,
      legend: {
        ...state.barChartOption.legend,
        data: legendData,
      },
      xAxis: {
        ...state.barChartOption.xAxis,
        data: msgTypeInfo.dateList,
      },
      series: msgTypeInfo.msgTypeList.map((item, index) => {
        return {
          ...item,
          type: 'bar',
          itemStyle: { color: colors[index] },
        };
      }),
    };

    setTimeout(() => {
      initPieChart();
      initRingChart();
      initBarChart();
    }, 300);
  });
}
function handleStartTime(val) {
  state.startTime = val || 1;
}

onMounted(() => {
  initAllCharts();
  window.addEventListener('resize', handleResizeDebounce);
});

onUnmounted(() => {
  window.removeEventListener('resize', handleResizeDebounce);

  const disposeChart = (chart: any) => {
    if (chart && typeof chart.dispose === 'function') chart.dispose();
  };

  disposeChart(state.pieChart);
  disposeChart(state.ringChart);
  disposeChart(state.barChart);

  state.pieChart = null;
  state.ringChart = null;
  state.barChart = null;
});
</script>

<template>
  <div class="audit-container" :loader="loading">
    <div class="pd-[0 10px] mt-[20px]">
      <a-form :colon="false" label-align="left">
        <a-row>
          <a-col :span="8">
            <a-form-item label="审计时间范围">
              <a-input-number v-model:value="startTime" :min="1" :precision="0" addon-after="天" @change="handleStartTime" />
            </a-form-item>
          </a-col>
        </a-row>
      </a-form>
    </div>
    <a-row :gutter="16">
      <a-col :span="8" v-for="item in statusList" :key="item.id">
        <div class="status-card">
          <div class="status-card-title">{{ item.label }}</div>
          <div class="status-card-count">{{ item.count }}</div>
        </div>
      </a-col>
      <a-col :span="12">
        <div class="chart-card mt-[16px]">
          <div class="chart-title">公告</div>
          <div ref="pieRef" class="chart-box"></div>
        </div>
      </a-col>
      <a-col :span="12">
        <div class="chart-card mt-[16px]">
          <div class="chart-title">消息触达率</div>
          <div ref="ringRef" class="chart-box"></div>
        </div>
      </a-col>
      <a-col :span="24">
        <div class="chart-card mt-[16px]">
          <div class="chart-title">渠道消息数</div>
          <div ref="barRef" class="chart-box bar-chart"></div>
        </div>
      </a-col>
    </a-row>
  </div>
</template>

<style lang="scss" scoped>
.audit-container {
  position: relative;
  display: flex;
  flex-direction: column;
  height: 100%;
  padding: 10px 20px;
  overflow: auto;
  background: var(--component-background);
  border-radius: 8px;

  .status-card {
    position: relative;
    display: flex;
    flex-direction: column;
    align-items: flex-start;
    justify-content: center;
    width: 100%;
    height: 170px;
    padding: 16px 20px;
    background: linear-gradient(180deg, #eff3ff 0%, #fff 100%);
    border: 1px solid var(--border-color-base1);
    border-radius: 8px;
    box-shadow: 0 6px 16px rgb(15 23 42 / 6%);

    .status-card-title {
      z-index: 2;
      margin-bottom: 120px;
      margin-left: 10px;
      font-size: 18px;
      font-weight: 600;
      color: #0f172a;
    }

    .status-card-count {
      position: absolute;
      top: 50%;
      right: 0;
      left: 0;
      z-index: 1;
      font-size: 72px;
      font-weight: 600;
      line-height: 1;
      color: #0f172a;
      text-align: center;
      transform: translateY(-50%);
    }
  }

  .charts-row {
    display: flex;
    gap: 18px;
    padding: 10px 0;
  }

  .chart-card {
    flex: 1;
    padding: 16px 18px;
    background: #fff;
    border: 1px solid var(--border-color-base1);
    border-radius: 8px;
    box-shadow: 0 6px 16px rgb(15 23 42 / 6%);

    .chart-title {
      padding: 8px;
      margin-bottom: 4px;
      font-size: 18px;
      font-weight: 500;
      color: #333;
    }

    .chart-box {
      width: 100%;
      height: 320px;
    }

    .chart-box.bar-chart {
      height: 380px;
    }
  }
}
</style>
