<script lang="ts" setup>
import type { FormSchema } from '@kingcmaioa/ui/form';

import { reactive } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { BasicForm, useForm } from '@kingcmaioa/ui/form';
import { BasicModal, useModalInner } from '@kingcmaioa/ui/modal';

import { cloneDeep } from 'lodash-es';

interface State {
  cardListConfig: any;
}

const emit = defineEmits(['register', 'confirm']);
const { createMessage } = useMessage();
const state = reactive<State>({
  cardListConfig: {},
});
const displayPositionOptions = [
  { fullName: '顶部', id: 'top' },
  { fullName: '左侧', id: 'left' },
  { fullName: '右侧', id: 'right' },
];
const schemas: FormSchema[] = [
  {
    field: 'cardLayout',
    label: '卡片形式',
    component: 'Radio',
    componentProps: {
      optionType: 'button',
      buttonStyle: 'solid',
      options: [
        { fullName: '横向网格', id: 'horizontal' },
        { fullName: '纵向单列', id: 'vertical' },
      ],
      onChange: onCardLayoutChange,
    },
  },
  {
    field: 'titleField',
    label: '标题字段',
    component: 'Select',
    rules: [{ required: true, trigger: 'change', message: '必填' }],
  },
  {
    field: 'subTitleField',
    label: '副标题字段',
    component: 'Select',
  },
  {
    field: 'displayFields',
    label: '显示字段',
    component: 'Select',
    componentProps: { multiple: true, onChange: onDisplayFieldsChange },
    rules: [{ required: true, trigger: 'change', message: '必填', type: 'array' }],
  },
  {
    ifShow: ({ values }) => values.cardLayout == 'vertical',
    field: 'columnCount',
    label: '分列展示',
    component: 'Radio',
    componentProps: {
      optionType: 'button',
      buttonStyle: 'solid',
      options: [
        { fullName: '1列', id: 1 },
        { fullName: '2列', id: 2 },
        { fullName: '3列', id: 3 },
        { fullName: '4列', id: 4 },
      ],
    },
  },
  {
    field: 'enableImage',
    label: '是否支持图片',
    component: 'Switch',
  },
  {
    ifShow: ({ values }) => !!values.enableImage,
    field: 'imageSource',
    label: '图片来源',
    component: 'Select',
    rules: [{ required: true, trigger: 'change', message: '必填' }],
  },
  {
    ifShow: ({ values }) => !!values.enableImage,
    field: 'displayPosition',
    label: '显示位置',
    component: 'Radio',
    componentProps: {
      optionType: 'button',
      buttonStyle: 'solid',
    },
  },
  {
    ifShow: ({ values }) => !!values.enableImage,
    field: 'fillMode',
    label: '填充方式',
    component: 'Radio',
    componentProps: {
      optionType: 'button',
      buttonStyle: 'solid',
      options: [
        { fullName: '适应', id: 'contain' },
        { fullName: '填充', id: 'cover' },
        { fullName: '拉伸', id: 'fill' },
      ],
    },
  },
];
const [registerModal, { closeModal }] = useModalInner(init);
const [registerForm, { setFieldsValue, getFieldsValue, validate, clearValidate, updateSchema }] = useForm({ labelWidth: 100, schemas, layout: 'vertical' });

function init(data) {
  state.cardListConfig = cloneDeep(data.cardListConfig) || {};
  setFieldsValue(state.cardListConfig);
  updateSchema([
    { field: 'titleField', componentProps: { options: data.columnOptions } },
    { field: 'subTitleField', componentProps: { options: [...data.columnOptions] } },
    { field: 'displayFields', componentProps: { options: data.columnOptions } },
    { field: 'imageSource', componentProps: { options: data.imageColumnOptions } },
  ]);
  onCardLayoutChange(state.cardListConfig.cardLayout);
  clearValidate();
}
async function handleSubmit() {
  const values = await validate();
  if (!values) return;
  closeModal();
  emit('confirm', values);
}
function onCardLayoutChange(value) {
  const options = value == 'horizontal' ? cloneDeep(displayPositionOptions) : cloneDeep(displayPositionOptions).filter((o) => o.id !== 'top');
  updateSchema([{ field: 'displayPosition', componentProps: { options } }]);
  if (getFieldsValue()?.displayPosition == 'top' && value == 'vertical') setFieldsValue({ displayPosition: 'left' });
}
function onDisplayFieldsChange(value) {
  const maxCount = 5;
  if (value.length > maxCount) {
    createMessage.warning(`卡片最多展示${maxCount}个字段`);
    setFieldsValue({ displayFields: value.slice(0, maxCount) });
  }
}
</script>
<template>
  <BasicModal v-bind="$attrs" @register="registerModal" title="设置卡片视图" @ok="handleSubmit" destroy-on-close>
    <BasicForm @register="registerForm" />
  </BasicModal>
</template>
