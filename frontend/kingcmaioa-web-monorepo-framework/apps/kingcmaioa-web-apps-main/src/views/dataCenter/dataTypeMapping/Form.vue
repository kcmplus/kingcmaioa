<script lang="ts" setup>
import type { FormSchema } from '@kingcmaioa/ui/form';

import { computed, reactive, unref } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { BasicForm, useForm } from '@kingcmaioa/ui/form';
import { BasicModal, useModalInner } from '@kingcmaioa/ui/modal';

import { getBasicDataTypeList } from '#/api/systemData/basicDataType';
import { create, getInfo, update } from '#/api/systemData/dataTypeMapping';
import { $t } from '#/locales';

interface State {
  dataForm: any;
}

const emit = defineEmits(['register', 'reload']);
const state = reactive<State>({
  dataForm: {
    id: '',
  },
});
const schemas: FormSchema[] = [
  {
    field: 'typeId',
    label: '映射类型',
    component: 'Select',
    componentProps: { placeholder: '请选择', showSearch: true },
    rules: [{ required: true, trigger: 'change', message: '必填' }],
  },
  {
    field: 'sortCode',
    label: '排序',
    component: 'InputNumber',
    defaultValue: 0,
    componentProps: { min: '0', max: '999999', placeholder: '请输入' },
  },
];
const { createMessage } = useMessage();
const [registerForm, { setFieldsValue, validate, resetFields, updateSchema }] = useForm({ labelWidth: 80, schemas });
const [registerModal, { closeModal, changeLoading, changeOkLoading }] = useModalInner(init);

const getTitle = computed(() => (unref(state.dataForm.id) ? $t('common.editText') : $t('common.addText')));

function init(data) {
  resetFields();
  state.dataForm.id = data.id;
  state.dataForm.kingcmaioaKey = data.kingcmaioaKey;
  initBasicDataTypeList();
  if (state.dataForm.id) {
    changeLoading(true);
    getInfo(state.dataForm.id).then((res) => {
      setFieldsValue(res.data);
      changeLoading(false);
    });
  }
}
function initBasicDataTypeList() {
  getBasicDataTypeList().then((res) => {
    updateSchema([{ field: 'typeId', componentProps: { options: res?.data?.list || [] } }]);
  });
}
async function handleSubmit() {
  const values = await validate();
  if (!values) return;
  changeOkLoading(true);
  const query = {
    ...values,
    id: state.dataForm.id,
    kingcmaioaKey: state.dataForm.kingcmaioaKey,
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
