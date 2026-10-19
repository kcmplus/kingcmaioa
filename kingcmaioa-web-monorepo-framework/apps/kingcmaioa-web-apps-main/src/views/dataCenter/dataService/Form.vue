<script lang="ts" setup>
import type { FormSchema } from '@kingcmaioa/ui/form';

import { computed, reactive, unref } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { BasicForm, useForm } from '@kingcmaioa/ui/form';
import { BasicModal, useModalInner } from '@kingcmaioa/ui/modal';
import { formValidate } from '@kingcmaioa/utils';

import { create, getInfo, update } from '#/api/systemData/dataService';
import { $t } from '#/locales';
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
    field: 'category',
    label: '分类',
    component: 'TreeSelect',
    componentProps: { placeholder: '请选择' },
    rules: [{ required: true, trigger: 'blur', message: '必填' }],
  },
  {
    ifShow: () => state.dataForm.type === 1,
    field: 'action',
    label: '动作',
    component: 'Radio',
    defaultValue: 1,
    componentProps: {
      options: [
        { fullName: '增加', id: 1 },
        { fullName: '修改', id: 2 },
        { fullName: '删除', id: 4 },
      ],
    },
  },
  {
    field: 'sortCode',
    label: '排序',
    component: 'InputNumber',
    defaultValue: 0,
    componentProps: { min: 0, max: 999999 },
  },
  {
    field: 'enabledMark',
    label: '状态',
    component: 'Switch',
    defaultValue: 1,
  },
];
const { createMessage } = useMessage();
const [registerForm, { setFieldsValue, validate, resetFields, updateSchema }] = useForm({ labelWidth: 80, schemas });
const [registerModal, { closeModal, changeLoading, changeOkLoading }] = useModalInner(init);

const getTitle = computed(() => (unref(state.dataForm.id) ? $t('common.editText') : $t('common.addText')));

function init(data) {
  resetFields();
  state.dataForm.id = data.id;
  state.dataForm.type = data.type;
  initCategoryOptions();
  if (state.dataForm.id) {
    changeLoading(true);
    getInfo(state.dataForm.id).then((res) => {
      state.dataForm = res.data;
      setFieldsValue(res.data);
      changeLoading(false);
    });
  }
}
function initCategoryOptions() {
  baseStore.getDictionaryData('DataInterfaceType').then((data) => {
    updateSchema([{ field: 'category', componentProps: { options: data || [] } }]);
  });
}
async function handleSubmit() {
  const values = await validate();
  if (!values) return;
  changeOkLoading(true);
  const query = {
    ...values,
    id: state.dataForm.id,
    type: state.dataForm.type,
  };
  const formMethod = state.dataForm.id ? update : create;
  formMethod(query)
    .then((res) => {
      createMessage.success(res.msg);
      changeOkLoading(false);
      closeModal();
      emit('reload', state.dataForm.id ? state.dataForm.id : res.data, !state.dataForm.id);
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
