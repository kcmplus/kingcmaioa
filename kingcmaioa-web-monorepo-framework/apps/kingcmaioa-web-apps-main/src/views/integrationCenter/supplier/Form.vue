<script lang="ts" setup>
import type { FormSchema } from '@kingcmaioa/ui/form';

import { computed, reactive } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { BasicForm, useForm } from '@kingcmaioa/ui/form';
import { BasicModal, useModalInner } from '@kingcmaioa/ui/modal';
import { formValidate } from '@kingcmaioa/utils';

import { create, update } from '#/api/msgCenter/supplier';
import { $t } from '#/locales';

import ChannelSelect from './ChannelSelect.vue';

interface State {
  dataForm: any;
}

const emit = defineEmits(['register', 'reload']);
const state = reactive<State>({
  dataForm: {},
});

const schemas: FormSchema[] = [
  {
    field: 'category',
    component: 'Select',
    label: '',
    colProps: { span: 24 },
    defaultValue: 'TencentCloud',
    slot: 'category',
  },
  {
    field: 'fullName',
    label: '名称',
    component: 'Input',
    componentProps: { placeholder: '请输入', maxlength: 50 },
    rules: [{ required: true, trigger: 'blur', message: '必填' }],
  },
  {
    field: 'enCode',
    label: '编码',
    component: 'Input',
    componentProps: { placeholder: '请输入', maxlength: 50 },
    rules: [
      { required: true, trigger: 'blur', message: '必填' },
      { validator: formValidate('enCode'), trigger: 'blur' },
    ],
  },
  {
    ifShow: ({ values }) => values.category === 'TencentCloud',
    field: 'secretId',
    label: 'SecretId',
    component: 'Input',
    componentProps: { placeholder: '请输入' },
    dynamicDisabled: () => !state.dataForm.isEditor && !!state.dataForm.id,
    rules: [{ required: true, trigger: 'blur', message: '必填' }],
  },
  {
    ifShow: ({ values }) => values.category === 'TencentCloud',
    field: 'secretKey',
    label: 'SecretKey',
    component: 'Input',
    componentProps: { placeholder: '请输入' },
    dynamicDisabled: () => !state.dataForm.isEditor && !!state.dataForm.id,
    rules: [{ required: true, trigger: 'blur', message: '必填' }],
  },
  {
    ifShow: ({ values }) => values.category === 'AlibabaCloud',
    field: 'secretId',
    label: 'AccessKey ID',
    component: 'Input',
    componentProps: { placeholder: '请输入' },
    dynamicDisabled: () => !state.dataForm.isEditor && !!state.dataForm.id,
    rules: [{ required: true, trigger: 'blur', message: '必填' }],
  },
  {
    ifShow: ({ values }) => values.category === 'AlibabaCloud',
    field: 'secretKey',
    label: 'AccessKey Secret',
    component: 'Input',
    componentProps: { placeholder: '请输入' },
    dynamicDisabled: () => !state.dataForm.isEditor && !!state.dataForm.id,
    rules: [{ required: true, trigger: 'blur', message: '必填' }],
  },
  {
    ifShow: ({ values }) => values.category === 'DingTalk',
    field: 'secretId',
    label: 'AppKey',
    component: 'Input',
    componentProps: { placeholder: '请输入' },
    dynamicDisabled: () => !state.dataForm.isEditor && !!state.dataForm.id,
    rules: [{ required: true, trigger: 'blur', message: '必填' }],
  },
  {
    ifShow: ({ values }) => values.category === 'DingTalk',
    field: 'secretKey',
    label: 'AppSecret',
    component: 'Input',
    componentProps: { placeholder: '请输入' },
    dynamicDisabled: () => !state.dataForm.isEditor && !!state.dataForm.id,
    rules: [{ required: true, trigger: 'blur', message: '必填' }],
  },
  {
    ifShow: ({ values }) => values.category === 'Feishu',
    field: 'secretId',
    label: 'APP ID',
    component: 'Input',
    componentProps: { placeholder: '请输入' },
    dynamicDisabled: () => !state.dataForm.isEditor && !!state.dataForm.id,
    rules: [{ required: true, trigger: 'blur', message: '必填' }],
  },
  {
    ifShow: ({ values }) => values.category === 'Feishu',
    field: 'secretKey',
    label: 'App Secret',
    component: 'Input',
    componentProps: { placeholder: '请输入' },
    dynamicDisabled: () => !state.dataForm.isEditor && !!state.dataForm.id,
    rules: [{ required: true, trigger: 'blur', message: '必填' }],
  },
  {
    ifShow: ({ values }) => values.category === 'WeWork',
    field: 'secretId',
    label: '企业Id',
    component: 'Input',
    componentProps: { placeholder: '请输入' },
    dynamicDisabled: () => !state.dataForm.isEditor && !!state.dataForm.id,
    rules: [{ required: true, trigger: 'blur', message: '必填' }],
  },
  {
    ifShow: ({ values }) => values.category === 'WeWork',
    field: 'secretKey',
    label: 'Secret',
    component: 'Input',
    componentProps: { placeholder: '请输入' },
    dynamicDisabled: () => !state.dataForm.isEditor && !!state.dataForm.id,
    rules: [{ required: true, trigger: 'blur', message: '必填' }],
  },
  {
    ifShow: ({ values }) => values.category === 'WeMP',
    field: 'secretId',
    label: 'CorpId',
    component: 'Input',
    componentProps: { placeholder: '请输入' },
    dynamicDisabled: () => !state.dataForm.isEditor && !!state.dataForm.id,
    rules: [{ required: true, trigger: 'blur', message: '必填' }],
  },
  {
    ifShow: ({ values }) => values.category === 'WeMP',
    field: 'secretKey',
    label: 'CorpSecret',
    component: 'Input',
    componentProps: { placeholder: '请输入' },
    dynamicDisabled: () => !state.dataForm.isEditor && !!state.dataForm.id,
    rules: [{ required: true, trigger: 'blur', message: '必填' }],
  },
  {
    field: 'sortCode',
    label: '排序',
    component: 'InputNumber',
    defaultValue: 0,
    componentProps: { min: '0', max: '999999', placeholder: '请输入' },
  },
  {
    field: 'enabledMark',
    label: '状态',
    component: 'Switch',
    dynamicDisabled: () => !state.dataForm.isEditor && !!state.dataForm.id,
    defaultValue: 1,
  },
  {
    field: 'description',
    label: '说明',
    component: 'Textarea',
    componentProps: { rows: 3, placeholder: '请输入' },
  },
];
const getTitle = computed(() => (state.dataForm.id ? $t('common.editText') : $t('common.addText')));
const { createMessage } = useMessage();
const [registerForm, { setFieldsValue, validate, resetFields, clearValidate }] = useForm({ labelWidth: 120, schemas });
const [registerModal, { closeModal, changeLoading, changeOkLoading }] = useModalInner(init);

function init(data) {
  resetFields();
  clearValidate();
  state.dataForm.id = data.id;
  state.dataForm.isEditor = data.isEditor;
  if (state.dataForm.id) {
    changeLoading(true);
    setFieldsValue(data);
    changeLoading(false);
  }
}
async function handleSubmit() {
  const values = await validate();
  if (!values) return;
  changeOkLoading(true);
  const query = {
    ...values,
    id: state.dataForm.id,
    type: 3,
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
function onChannelChange() {
  setFieldsValue({
    appId: '',
    appSecret: '',
    secretId: '',
    secretKey: '',
  });
  clearValidate();
}
</script>
<template>
  <BasicModal v-bind="$attrs" @register="registerModal" :title="getTitle" show-ok-btn @ok="handleSubmit">
    <BasicForm @register="registerForm">
      <template #category="{ model, field }">
        <ChannelSelect v-model:value="model[field]" :disabled="!!state.dataForm?.id" @change="onChannelChange" />
      </template>
    </BasicForm>
  </BasicModal>
</template>
