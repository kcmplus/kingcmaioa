<script lang="ts" setup>
import { computed, reactive } from 'vue';

import { BasicForm, useForm } from '@kingcmaioa/ui/form';
import { BasicModal, useModalInner } from '@kingcmaioa/ui/modal';
import { buildBitUUID } from '@kingcmaioa/utils';

import { $t } from '#/locales';

const emit = defineEmits(['register', 'reload']);

interface State {
  list: any[];
  type: string;
  dataForm: any;
}

const state = reactive<State>({
  list: [],
  type: 'add',
  dataForm: {
    id: '',
    field: '',
    fieldName: '',
  },
});
const checkDefaultValue = (_rule, value) => {
  let boo = true;
  for (let i = 0; i < state.list.length; i++) {
    if (value === state.list[i].defaultValue && state.dataForm.id !== state.list[i].id) {
      boo = false;
      break;
    }
  }
  if (boo) return Promise.resolve();
  return Promise.reject(new Error('映射字段重复'));
};
const checkField = (_rule, value) => {
  let boo = true;
  for (let i = 0; i < state.list.length; i++) {
    if (value === state.list[i].field && state.dataForm.id !== state.list[i].id) {
      boo = false;
      break;
    }
  }
  if (boo) return Promise.resolve();
  return Promise.reject(new Error('字段名称重复'));
};
const schemas: any[] = [
  {
    field: 'fieldName',
    label: '字段名称',
    component: 'Input',
    componentProps: { placeholder: '请输入' },
    rules: [
      { required: true, trigger: 'blur', message: '必填' },
      { validator: checkField, trigger: 'blur' },
    ],
  },
  {
    field: 'field',
    label: '映射字段',
    component: 'Input',
    componentProps: { placeholder: '请输入' },
    rules: [
      { required: true, trigger: 'blur', message: '必填' },
      { validator: checkDefaultValue, trigger: 'blur' },
    ],
  },
];
const [registerForm, { setFieldsValue, resetFields, clearValidate, validate }] = useForm({
  labelWidth: 80,
  schemas,
});
const [registerModal, { closeModal }] = useModalInner(init);

const getTitle = computed(() => (state.type === 'add' ? $t('common.addText') : $t('common.editText')));

function init(data) {
  resetFields();
  clearValidate();
  state.list = data.list;
  if (data.item) {
    state.dataForm = data.item;
    state.type = 'edit';
    setFieldsValue(data.item);
  } else {
    state.dataForm.id = buildBitUUID();
    state.type = 'add';
  }
}
async function handleSubmit() {
  const values = await validate();
  if (!values) return;
  emit('reload', state.type, { id: state.dataForm.id, ...values });
  closeModal();
}
</script>

<template>
  <BasicModal v-bind="$attrs" @register="registerModal" :title="getTitle" @ok="handleSubmit">
    <BasicForm @register="registerForm" />
  </BasicModal>
</template>
