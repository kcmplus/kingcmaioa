<script lang="ts" setup>
defineOptions({ inheritAttrs: false });
defineProps(['activeData']);
</script>
<template>
  <a-form-item label="默认值">
    <a-input-number
      v-model:value="activeData.__config__.defaultValue"
      placeholder="请输入"
      :min="activeData.min"
      :max="activeData.max"
      :step="activeData.step" />
  </a-form-item>
  <a-form-item label="最小值">
    <a-input-number v-model:value="activeData.min" placeholder="请输入" />
  </a-form-item>
  <a-form-item label="最大值">
    <a-input-number v-model:value="activeData.max" placeholder="请输入" />
  </a-form-item>
  <a-form-item label="步数">
    <a-input-number v-model:value="activeData.step" placeholder="请输入" :min="0" />
  </a-form-item>
  <a-form-item label="进度条颜色">
    <kingcmaioa-color-picker v-model:value="activeData.activeColor" />
  </a-form-item>
  <a-form-item label="轨道颜色">
    <kingcmaioa-color-picker v-model:value="activeData.trackColor" />
  </a-form-item>
  <a-form-item label="文字颜色">
    <kingcmaioa-color-picker v-model:value="activeData.textColor" />
  </a-form-item>
  <a-form-item label="显示百分比">
    <a-switch v-model:checked="activeData.showPercent" />
  </a-form-item>
  <a-form-item label="进度条高度">
    <a-input-number v-model:value="activeData.barHeight" placeholder="请输入" :min="4" :max="24" />
  </a-form-item>
</template>
