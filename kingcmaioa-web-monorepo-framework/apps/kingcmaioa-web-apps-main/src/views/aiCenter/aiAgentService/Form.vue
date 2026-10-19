<script lang="ts" setup>
import type { FormSchema } from '@kingcmaioa/ui/form';

import { computed, reactive } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { BasicForm, useForm } from '@kingcmaioa/ui/form';
import { BasicModal, useModalInner } from '@kingcmaioa/ui/modal';
import { formValidate } from '@kingcmaioa/utils';

import { getAgentSelector } from '#/api/aiCenter/aiAgent';
import { create, getInfo, update } from '#/api/aiCenter/aiAgentService';
import { $t } from '#/locales';

interface State {
  dataForm: any;
}

const emit = defineEmits(['register', 'reload', 'design']);
const state = reactive<State>({
  dataForm: {},
});
const schemas: FormSchema[] = [
  {
    field: 'fullName',
    label: '场景',
    component: 'Input',
    componentProps: { placeholder: '请输入', maxlength: 50 },
    rules: [
      { required: true, trigger: 'blur', message: '必填' },
      { validator: formValidate('fullName'), trigger: 'blur' },
    ],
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
    field: 'agentId',
    label: '智能体',
    component: 'Select',
    componentProps: { placeholder: '请选择', showSearch: true },
    rules: [{ required: true, trigger: 'blur', message: '必填' }],
  },
  {
    field: 'description',
    label: '描述',
    component: 'Textarea',
    componentProps: { placeholder: '请输入', maxlength: 300 },
  },
];
const { createMessage } = useMessage();
const [registerForm, { setFieldsValue, validate, resetFields, updateSchema }] = useForm({ schemas });
const [registerModal, { closeModal, changeLoading, changeOkLoading }] = useModalInner(init);

const getTitle = computed(() => (state.dataForm?.id ? $t('common.editText') : $t('common.addText')));

function init(data) {
  resetFields();
  getAgentOptions();
  state.dataForm.id = data.id || '';
  if (state.dataForm.id) {
    changeLoading(true);
    getInfo(state.dataForm.id).then((res) => {
      state.dataForm = res.data;
      updateSchema([
        { field: 'fullName', componentProps: { disabled: !res.data.type } },
        { field: 'enCode', componentProps: { disabled: !res.data.type } },
        { field: 'description', componentProps: { disabled: !res.data.type } },
      ]);
      setFieldsValue(res.data);
      changeLoading(false);
    });
  }
}
function getAgentOptions() {
  getAgentSelector().then((res) => {
    updateSchema([{ field: 'agentId', componentProps: { options: res.data.list || [] } }]);
  });
}
async function handleSubmit() {
  const values = await validate();
  if (!values) return;
  changeOkLoading(true);
  const formMethod = state.dataForm?.id ? update : create;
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
  <BasicModal v-bind="$attrs" @register="registerModal" :title="getTitle" show-ok-btn @ok="handleSubmit()" destroy-on-close>
    <BasicForm @register="registerForm" />
  </BasicModal>
</template>
