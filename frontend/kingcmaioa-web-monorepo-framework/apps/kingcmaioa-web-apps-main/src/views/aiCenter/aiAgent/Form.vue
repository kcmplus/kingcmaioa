<script lang="ts" setup>
import type { FormSchema } from '@kingcmaioa/ui/form';

import { computed, reactive, toRefs } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { BasicForm, useForm } from '@kingcmaioa/ui/form';
import { BasicModal, useModalInner } from '@kingcmaioa/ui/modal';

import { create, getInfo, update } from '#/api/aiCenter/aiAgent';
import { $t } from '#/locales';
import { colorPredefine } from '#/utils/constants';

interface State {
  dataForm: any;
  iconBackground: string;
  btnLoading: boolean;
}

const emit = defineEmits(['register', 'reload', 'design']);
const state = reactive<State>({
  dataForm: {},
  iconBackground: '',
  btnLoading: false,
});
const { iconBackground, btnLoading } = toRefs(state);
const schemas: FormSchema[] = [
  {
    field: 'fullName',
    label: '名称',
    component: 'Input',
    componentProps: { placeholder: '请输入', maxlength: 50 },
    rules: [{ required: true, trigger: 'blur', message: '必填' }],
  },
  {
    field: 'description',
    label: '描述',
    component: 'Textarea',
    componentProps: { placeholder: '请输入', maxlength: 300 },
  },
  {
    field: 'icon',
    label: '图标',
    slot: 'icon',
    component: 'IconPicker',
    rules: [{ required: true, trigger: 'change', message: '必填' }],
  },
];
const { createMessage } = useMessage();
const [registerForm, { setFieldsValue, validate, resetFields }] = useForm({ layout: 'vertical', schemas });
const [registerModal, { closeModal, changeLoading, changeOkLoading }] = useModalInner(init);

const getTitle = computed(() => (state.dataForm?.id ? $t('common.editText') : $t('common.addText')));

function init(data) {
  resetFields();
  state.dataForm.id = data.id || '';
  state.iconBackground = '';
  if (state.dataForm.id) {
    changeLoading(true);
    getInfo(state.dataForm.id).then((res) => {
      state.dataForm = res.data;
      state.iconBackground = res.data.iconBackground || '';
      setFieldsValue(res.data);
      changeLoading(false);
    });
  }
}
async function handleSubmit(type = 0) {
  const values = await validate();
  if (!values) return;
  type === 1 ? (state.btnLoading = true) : changeOkLoading(true);
  const formMethod = state.dataForm?.id ? update : create;
  const query = { ...state.dataForm, ...values, iconBackground: state.iconBackground };
  formMethod(query)
    .then((res) => {
      createMessage.success(res.msg);
      type === 1 ? (state.btnLoading = false) : changeOkLoading(false);
      closeModal();
      emit('reload');
      if (!state.dataForm.id) state.dataForm.id = res.data;
      if (type == 1) emit('design', { ...values, id: state.dataForm.id });
    })
    .catch(() => {
      type === 1 ? (state.btnLoading = false) : changeOkLoading(false);
    });
}
</script>
<template>
  <BasicModal v-bind="$attrs" @register="registerModal" :title="getTitle" show-ok-btn @ok="handleSubmit()" destroy-on-close>
    <BasicForm @register="registerForm">
      <template #icon="{ model, field }">
        <div class="flex">
          <div class="mr-[10px] flex-1">
            <kingcmaioa-icon-picker v-model:value="model[field]" placeholder="请选择" />
          </div>
          <a-form-item-rest>
            <kingcmaioa-color-picker v-model:value="iconBackground" size="small" :predefine="colorPredefine" />
          </a-form-item-rest>
        </div>
        <div class="app-icon-preview" :style="{ backgroundColor: iconBackground || '#008cff' }" v-if="model[field]">
          <i :class="model[field]"></i>
        </div>
      </template>
    </BasicForm>
    <template #appendFooter>
      <a-button type="primary" :loading="btnLoading" @click="handleSubmit(1)">确定并设计</a-button>
    </template>
  </BasicModal>
</template>
