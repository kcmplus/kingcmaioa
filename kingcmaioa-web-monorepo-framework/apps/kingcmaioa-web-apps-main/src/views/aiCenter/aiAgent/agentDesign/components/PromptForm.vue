<script lang="ts" setup>
import type { FormSchema } from '@kingcmaioa/ui/form';

import { computed, reactive } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { BasicForm, useForm } from '@kingcmaioa/ui/form';
import { BasicModal, useModalInner } from '@kingcmaioa/ui/modal';

import { create, getInfo, update } from '#/api/aiCenter/aiPrompt';

interface State {
  id: string;
}

const emit = defineEmits(['register', 'reload']);
const state = reactive<State>({
  id: '',
});
const schemas: FormSchema[] = [
  {
    field: 'fullName',
    label: '提示词名称',
    component: 'Input',
    componentProps: { placeholder: '请输入', maxlength: 20, showCount: true },
    rules: [{ required: true, trigger: 'change', message: '必填' }],
  },
  {
    field: 'description',
    label: '提示词描述',
    component: 'Input',
    componentProps: { placeholder: '请输入', maxlength: 50, showCount: true },
    rules: [{ required: true, trigger: 'change', message: '必填' }],
  },
  {
    field: 'callWord',
    label: '提示词内容',
    component: 'Textarea',
    componentProps: { placeholder: '请输入', rows: 15 },
    rules: [{ required: true, trigger: 'change', message: '必填' }],
  },
];
const { createMessage } = useMessage();
const [registerForm, { setFieldsValue, validate, clearValidate, resetFields }] = useForm({ layout: 'vertical', schemas });
const [registerModal, { closeModal, changeLoading, changeOkLoading }] = useModalInner(init);

const getTitle = computed(() => (state.id ? '编辑提示词' : '新建提示词'));

function init(data) {
  resetFields();
  clearValidate();
  state.id = data.id;
  if (!data.id && data.callWord) return setFieldsValue({ callWord: data.callWord });
  if (data.id) {
    changeLoading(true);
    getInfo(data.id).then((res) => {
      setFieldsValue(res.data);
      changeLoading(false);
    });
  }
}
async function handleSubmit() {
  const values = await validate();
  if (!values) return;
  changeOkLoading(true);
  const formMethod = state?.id ? update : create;
  formMethod(values)
    .then((res) => {
      createMessage.success(res.msg);
      changeOkLoading(false);
      closeModal();
      emit('reload');
    })
    .catch(() => {
      changeOkLoading(false);
    });
}
</script>
<template>
  <BasicModal v-bind="$attrs" @register="registerModal" :title="getTitle" show-ok-btn @ok="handleSubmit">
    <BasicForm @register="registerForm" />
  </BasicModal>
</template>
