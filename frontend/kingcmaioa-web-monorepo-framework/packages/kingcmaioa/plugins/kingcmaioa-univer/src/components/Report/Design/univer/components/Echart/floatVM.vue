<script lang="ts" setup>
  import * as echarts from 'echarts';

  defineOptions({ name: 'KingcmaioaUniverFloatEchartVM' });

  const props = defineProps<PropsType>();
  interface PropsType {
    univerCreateMode: 'design' | 'preview' | 'print';
  }
  // 渲染
  function render(domId: string, option: echarts.EChartsOption, width: number, height: number) {
    // 创建一个临时容器
    const tempContainer = document.createElement('div');
    tempContainer.style.width = `${width}px`;
    tempContainer.style.height = `${height}px`;
    tempContainer.style.position = 'absolute';
    tempContainer.style.visibility = 'hidden'; // 避免影响页面视觉
    document.body.append(tempContainer);

    let chartToImageUrl: null | string = null;

    if (props.univerCreateMode === 'preview') {
      try {
        // 初始化 ECharts 实例
        const tempChartInstance = echarts.init(tempContainer);

        // 配置图表选项
        const updateOption = {
          ...option,
          animation: false, // 禁用动画以提高生成效率
        };

        const { color, ...restOption } = updateOption;

        // 设置图表选项
        tempChartInstance.setOption(restOption);

        // 获取图表的 Base64 图片 URL
        chartToImageUrl = tempChartInstance.getDataURL({
          backgroundColor: '#f9f9f9',
          type: 'jpeg',
        });

        // 销毁图表实例
        tempChartInstance.dispose();
      } catch (error) {
        console.error('图表生成失败:', error);
      } finally {
        // 移除临时容器
        tempContainer.remove();
      }

      return {
        domId,
        source: chartToImageUrl,
      };
    }
  }

  defineExpose({
    render,
  });
</script>

<template>
  <div style="display: none; width: 0; height: 0"></div>
</template>
