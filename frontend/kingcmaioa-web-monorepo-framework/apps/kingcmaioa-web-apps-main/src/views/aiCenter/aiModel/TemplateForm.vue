<script lang="ts" setup>
import type { FormSchema } from '@kingcmaioa/ui/form';

import { computed, reactive } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { BasicForm, useForm } from '@kingcmaioa/ui/form';
import { BasicModal, useModalInner } from '@kingcmaioa/ui/modal';

import { checkAi } from '#/api/aiCenter/aiModel';
import { $t } from '#/locales';

interface State {
  dataForm: any;
  index: number;
  btnLoading: boolean;
  url: string;
  credential: string;
  modelList: any[];
}

const emit = defineEmits(['register', 'reload']);
const state = reactive<State>({
  dataForm: {},
  index: 0,
  btnLoading: false,
  url: '',
  credential: '',
  modelList: [],
});
const schemas: FormSchema[] = [
  {
    field: 'fullName',
    label: '模型名称',
    component: 'Input',
    rules: [{ required: true, trigger: 'change', message: '必填' }],
  },
  {
    field: 'model',
    label: '模型ID',
    component: 'Input',
    componentProps: { placeholder: '请输入' },
    rules: [{ required: true, trigger: 'change', message: '必填' }],
  },
  {
    field: 'type',
    label: '模型类型',
    component: 'Select',
    componentProps: { placeholder: '请选择', multiple: true, fieldNames: { value: 'enCode' } },
    rules: [{ required: true, trigger: 'blur', message: '必填', type: 'array' }],
  },
  {
    field: 'enabledMark',
    label: '状态',
    component: 'Switch',
    defaultValue: 1,
  },
];
const { createMessage } = useMessage();
const [registerForm, { setFieldsValue, validate, clearValidate, resetFields, getFieldsValue, updateSchema }] = useForm({ labelWidth: 80, schemas });
const [registerModal, { closeModal }] = useModalInner(init);

const getTitle = computed(() => (state.dataForm.id ? $t('common.editText') : $t('common.addText')));

function init(data) {
  resetFields();
  clearValidate();
  state.btnLoading = false;
  state.index = data.index;
  state.dataForm = data.row;
  state.url = data.url;
  state.credential = data.credential;
  state.modelList = data.modelList || [];
  updateSchema([{ field: 'type', componentProps: { options: data.tagList || [] } }]);
  setFieldsValue(data.row);
}
async function handleSubmit() {
  const values = await validate();
  if (!values) return;
  if (!exist(values)) return;
  closeModal();
  const query = { ...values };
  emit('reload', query, state.index);
}
function exist(data) {
  let isOk = true;
  for (let i = 0; i < state.modelList.length; i++) {
    const e = state.modelList[i];
    if ((state.index || state.index === 0) && state.index === i) continue;
    if (data.fullName === e.fullName) {
      createMessage.warning('模型名称不能重复');
      isOk = false;
      return;
    }
    if (data.model === e.model) {
      createMessage.warning('模型ID不能重复');
      isOk = false;
      return;
    }
  }
  return isOk;
}
function handleTest() {
  state.btnLoading = true;
  const { model, type } = getFieldsValue();
  const query = { url: state.url, credential: state.credential, model, type };
  checkAi(query)
    .then((res) => {
      createMessage.success(res.msg);
      state.btnLoading = false;
    })
    .catch(() => {
      state.btnLoading = false;
    });
}
</script>
<template>
  <BasicModal v-bind="$attrs" @register="registerModal" :title="getTitle" show-ok-btn @ok="handleSubmit">
    <template #insertFooter>
      <a-button type="primary" :loading="state.btnLoading" @click="handleTest()">测试模型</a-button>
    </template>
    <BasicForm @register="registerForm" />
  </BasicModal>
</template>
