<script lang="ts" setup>
import type { FormSchema } from '@kingcmaioa/ui/form';

import { computed, reactive } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { BasicForm, useForm } from '@kingcmaioa/ui/form';
import { BasicModal, useModalInner } from '@kingcmaioa/ui/modal';

import { create, getInfo, update } from '#/api/aiCenter/aiKnowledge';
import { getAiSupplierSelector } from '#/api/aiCenter/aiModel';
import { getInfo as getModelConfig } from '#/api/aiCenter/aiModelConfig';
import { $t } from '#/locales';
import { colorPredefine } from '#/utils/constants';

interface State {
  dataForm: any;
  iconBackground: string;
}

const emit = defineEmits(['register', 'reload', 'design']);
const state = reactive<State>({
  dataForm: {},
  iconBackground: '',
});
const schemas: FormSchema[] = [
  {
    field: 'fullName',
    label: '名称',
    component: 'Input',
    componentProps: { placeholder: '请输入', maxlength: 50 },
    rules: [{ required: true, trigger: 'blur', message: '必填' }],
  },
  {
    field: 'modelId',
    label: '嵌入模型',
    component: 'Select',
    helpMessage: ['向量模型可以将分段数据转化为向量形式，存储到向量数据库中，', '便于后续根据用户问题查询匹配。'],
    componentProps: { placeholder: '请选择', fieldNames: { options: 'children' } },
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
const [registerForm, { setFieldsValue, validate, resetFields, updateSchema }] = useForm({ layout: 'vertical', schemas });
const [registerModal, { closeModal, changeLoading, changeOkLoading }] = useModalInner(init);

const getTitle = computed(() => (state.dataForm?.id ? $t('common.editText') : $t('common.addText')));

function init(data) {
  resetFields();
  getAiSupplierList();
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
  } else {
    getDefaultModel();
  }
}
function getDefaultModel() {
  getModelConfig('embed').then((res) => {
    setFieldsValue({ modelId: res.data.modelId || '' });
  });
}
function getAiSupplierList() {
  getAiSupplierSelector('Embed').then((res) => {
    const options = res.data.list || [];
    updateSchema({ field: 'modelId', componentProps: { options } });
  });
}
async function handleSubmit() {
  const values = await validate();
  if (!values) return;
  changeOkLoading(true);
  const formMethod = state.dataForm?.id ? update : create;
  const query = { ...state.dataForm, ...values, iconBackground: state.iconBackground };
  formMethod(query)
    .then((res) => {
      createMessage.success(res.msg);
      changeOkLoading(false);
      closeModal();
      if (!state.dataForm.id) state.dataForm.id = res.data;
      emit('design', { ...values, id: state.dataForm.id });
      emit('reload');
    })
    .catch(() => {
      changeOkLoading(false);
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
            <kingcmaioa-color-picker v-model:value="state.iconBackground" size="small" :predefine="colorPredefine" />
          </a-form-item-rest>
        </div>
        <div class="app-icon-preview" :style="{ backgroundColor: state.iconBackground || '#008cff' }" v-if="model[field]">
          <i :class="model[field]"></i>
        </div>
      </template>
    </BasicForm>
  </BasicModal>
</template>
