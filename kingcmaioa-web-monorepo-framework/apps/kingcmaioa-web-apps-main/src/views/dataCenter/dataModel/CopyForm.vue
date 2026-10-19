<script lang="ts" setup>
import type { FormSchema } from '@kingcmaioa/ui/form';

import { reactive } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { BasicForm, useForm } from '@kingcmaioa/ui/form';
import { BasicModal, useModalInner } from '@kingcmaioa/ui/modal';

import { copy } from '#/api/systemData/dataModel';

interface State {
  table: string;
  linkId: any;
}

const emit = defineEmits(['register', 'reload']);
const state = reactive<State>({
  table: '',
  linkId: '',
});

const schemas: FormSchema[] = [
  {
    field: 'type',
    label: '复制类型',
    component: 'Radio',
    defaultValue: 0,
    componentProps: {
      options: [
        { fullName: '仅结构', id: 0 },
        { fullName: '结构和数据', id: 1 },
      ],
    },
  },
  {
    field: 'table',
    label: '表名称',
    component: 'Input',
    componentProps: { placeholder: '请输入', maxLength: 50 },
    rules: [{ required: true, trigger: 'blur', message: '必填' }],
  },
  {
    field: 'tableName',
    label: '表说明',
    component: 'Input',
    componentProps: { placeholder: '请输入', maxLength: 50 },
    rules: [{ required: true, trigger: 'blur', message: '必填' }],
  },
];
const { createMessage } = useMessage();
const [registerForm, { validate, resetFields }] = useForm({ labelWidth: 100, schemas });
const [registerModal, { closeModal, changeOkLoading }] = useModalInner(init);

function init(data) {
  resetFields();
  state.table = data.table;
  state.linkId = data.linkId;
}
async function handleSubmit() {
  const values = await validate();
  if (!values) return;
  changeOkLoading(true);
  copy(state.linkId, state.table, values)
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
  <BasicModal v-bind="$attrs" @register="registerModal" title="复制" show-ok-btn @ok="handleSubmit">
    <BasicForm @register="registerForm" />
  </BasicModal>
</template>
