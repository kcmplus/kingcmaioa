<script lang="ts" setup>
import { computed } from 'vue';

defineOptions({ inheritAttrs: false });
const props = defineProps(['activeData', 'drawingOptions', 'formInfo']);

const dataTypeOptions = [
  { id: 'static', fullName: '固定值' },
  { id: 'relation', fullName: '组件联动' },
  { id: 'form', fullName: '当前表单路径' },
];

const getRelationField = computed({
  get() {
    if (!props.activeData.relationField) return [];
    const list = props.activeData.relationField.split(',');
    return list;
  },
  set(val) {
    props.activeData.relationField = val.join(',');
  },
});
</script>
<template>
  <a-form-item label="实点颜色">
    <kingcmaioa-color-picker v-model:value="activeData.colorDark" size="small" />
  </a-form-item>
  <a-form-item label="尺寸">
    <a-input-number v-model:value="activeData.width" placeholder="请输入" :min="0" :precision="0" />
  </a-form-item>
  <a-form-item label="默认值">
    <a-select v-model:value="activeData.dataType">
      <a-select-option v-for="item in dataTypeOptions" :key="item.id" :value="item.id">
        {{ item.fullName }}<BasicHelp text="不支持代码生成" v-if="item.id === 'form'" />
      </a-select-option>
    </a-select>
  </a-form-item>
  <a-form-item label="固定值" v-if="activeData.dataType === 'static'">
    <a-input v-model:value="activeData.staticText" placeholder="请输入" allow-clear />
  </a-form-item>
  <template v-if="activeData.dataType === 'relation'">
    <a-form-item label="选择组件">
      <kingcmaioa-select v-model:value="getRelationField" :options="drawingOptions" allow-clear show-search multiple />
    </a-form-item>
    <a-form-item label="拼接符">
      <a-input v-model:value="activeData.joint" placeholder="请输入" allow-clear />
    </a-form-item>
  </template>
</template>
