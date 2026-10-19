<script lang="ts" setup>
import type { FormSchema } from '@kingcmaioa/ui/form';

import { computed, reactive } from 'vue';

import { BasicForm, useForm } from '@kingcmaioa/ui/form';
import { BasicModal, useModalInner } from '@kingcmaioa/ui/modal';

import { $t } from '#/locales';

interface State {
  dataForm: any;
  index: number;
  btnLoading: boolean;
  url: string;
  credential: string;
}

const emit = defineEmits(['register', 'reload']);
const state = reactive<State>({
  dataForm: {},
  index: 0,
  btnLoading: false,
  url: '',
  credential: '',
});
const schemas: FormSchema[] = [
  {
    field: 'icon',
    label: '指令图标',
    component: 'IconPicker',
  },
  {
    field: 'fullName',
    label: '指令名称',
    component: 'Input',
    componentProps: { placeholder: '请输入', maxlength: 6, showCount: true },
    rules: [{ required: true, trigger: 'change', message: '必填' }],
  },
  {
    field: 'content',
    label: '指令内容',
    component: 'Textarea',
    componentProps: { placeholder: '请输入', maxlength: 200, showCount: true },
    rules: [{ required: true, trigger: 'change', message: '必填' }],
  },
];
const [registerForm, { setFieldsValue, validate, clearValidate, resetFields }] = useForm({ layout: 'vertical', schemas });
const [registerModal, { closeModal }] = useModalInner(init);

const getTitle = computed(() => (state.index || state.index === 0 ? $t('common.editText') : $t('common.addText')));

function init(data) {
  resetFields();
  clearValidate();
  state.btnLoading = false;
  state.index = data.index;
  state.dataForm = data.row || {};
  setFieldsValue(state.dataForm);
}

async function handleSubmit() {
  const values = await validate();
  if (!values) return;
  closeModal();
  const query = { icon: values.icon, fullName: values.fullName, content: values.content };
  emit('reload', query, state.index);
}
</script>
<template>
  <BasicModal v-bind="$attrs" @register="registerModal" :title="getTitle" show-ok-btn @ok="handleSubmit">
    <BasicForm @register="registerForm" />
  </BasicModal>
</template>
