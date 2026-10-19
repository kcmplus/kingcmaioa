<script lang="ts" setup>
import type { FormSchema } from '@kingcmaioa/ui/form';

import { computed, reactive } from 'vue';

import { BasicForm, useForm } from '@kingcmaioa/ui/form';
import { BasicModal, useModalInner } from '@kingcmaioa/ui/modal';

interface State {
  index: null | number;
}

const emit = defineEmits(['register', 'confirm']);
const state = reactive<State>({
  index: null,
});
const schemas: FormSchema[] = [
  {
    field: 'content',
    label: '分段内容',
    component: 'Textarea',
    componentProps: { rows: 20, placeholder: '请输入' },
    rules: [{ required: true, trigger: 'blur', message: '必填' }],
  },
];
const [registerForm, { setFieldsValue, validate, resetFields }] = useForm({ layout: 'vertical', schemas });
const [registerModal, { closeModal }] = useModalInner(init);

const getTitle = computed(() => (state.index || state.index === 0 ? '编辑分段' : '新建分段'));

function init(data) {
  resetFields();
  state.index = data.index;
  if (data.content) setFieldsValue({ content: data.content });
}
async function handleSubmit() {
  const values = await validate();
  if (!values) return;
  closeModal();
  emit('confirm', values.content, state.index);
}
</script>
<template>
  <BasicModal v-bind="$attrs" @register="registerModal" :title="getTitle" :width="1000" show-ok-btn @ok="handleSubmit" destroy-on-close>
    <BasicForm @register="registerForm" />
  </BasicModal>
</template>
