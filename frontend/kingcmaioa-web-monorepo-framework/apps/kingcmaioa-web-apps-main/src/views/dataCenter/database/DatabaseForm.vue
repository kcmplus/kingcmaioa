<script lang="ts" setup>
import type { FormSchema } from '@kingcmaioa/ui/form';

import { computed, reactive, unref } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { BasicForm, useForm } from '@kingcmaioa/ui/form';
import { BasicModal, useModalInner } from '@kingcmaioa/ui/modal';

import { create, getInfo, update } from '#/api/systemData/database';
import { useBaseStore } from '#/store';

interface State {
  dataForm: any;
}

const emit = defineEmits(['register', 'reload']);
const state = reactive<State>({
  dataForm: {
    id: '',
  },
});
const baseStore = useBaseStore();
const schemas: FormSchema[] = [
  {
    field: 'fullName',
    label: '名称',
    component: 'Input',
    componentProps: { placeholder: '请输入' },
    rules: [{ required: true, trigger: 'blur', message: '必填' }],
  },
  {
    field: 'dbType',
    label: '类型',
    component: 'Select',
    componentProps: { placeholder: '请选择', showSearch: true },
    rules: [{ required: true, trigger: 'change', message: '必填' }],
  },
  {
    field: 'dbDrive',
    label: '驱动',
    component: 'Input',
    componentProps: { placeholder: '请输入' },
    rules: [{ required: true, trigger: 'blur', message: '必填' }],
  },
  {
    field: 'dbUrl',
    label: '连接',
    component: 'Input',
    componentProps: { placeholder: '请输入' },
    rules: [{ required: true, trigger: 'blur', message: '必填' }],
  },
  {
    field: 'icon',
    label: '图标',
    component: 'ImageSelect',
    componentProps: { type: 'DatabaseIcon' },
    rules: [{ required: true, trigger: 'change', message: '必填' }],
  },
];
const { createMessage } = useMessage();
const [registerForm, { setFieldsValue, validate, resetFields, updateSchema }] = useForm({ labelWidth: 80, schemas });
const [registerModal, { closeModal, changeLoading, changeOkLoading }] = useModalInner(init);

const getTitle = computed(() => (unref(state.dataForm.id) ? '编辑数据库' : '新建数据库'));

function init(data) {
  resetFields();
  getDictionaryData();
  state.dataForm.id = data.id;
  if (state.dataForm.id) {
    changeLoading(true);
    getInfo(state.dataForm.id).then((res) => {
      setFieldsValue(res.data);
      changeLoading(false);
    });
  }
}
function getDictionaryData() {
  baseStore.getDictionaryData('dbType').then((data: any) => {
    updateSchema({ field: 'dbType', componentProps: { options: data.map((o) => ({ fullName: o.fullName, id: o.enCode })) || [] } });
  });
}
async function handleSubmit() {
  const values = await validate();
  if (!values) return;
  changeOkLoading(true);
  const query = {
    ...values,
    id: state.dataForm.id,
  };
  const formMethod = state.dataForm.id ? update : create;
  formMethod(query)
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
