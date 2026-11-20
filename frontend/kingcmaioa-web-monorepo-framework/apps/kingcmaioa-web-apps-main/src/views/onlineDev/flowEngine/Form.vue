<script lang="ts" setup>
import { reactive } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { BasicForm, useForm } from '@kingcmaioa/ui/form';
import { BasicModal, useModalInner } from '@kingcmaioa/ui/modal';
import { formValidate } from '@kingcmaioa/utils';

import { create, getInfo, update } from '#/api/workFlow/template';
import { $t } from '#/locales';
import { colorPredefine } from '#/utils/constants';

interface State {
  iconBackground: string;
  dataForm: any;
  btnLoading: boolean;
  showType: number;
  type: number;
}

const emit = defineEmits(['register', 'reload', 'design']);
const state = reactive<State>({
  iconBackground: '#008cff',
  dataForm: {},
  btnLoading: false,
  showType: 0,
  type: 0,
});
const { createMessage } = useMessage();
const [registerModal, { closeModal, changeLoading, changeOkLoading }] = useModalInner(init);
const [registerForm, { setFieldsValue, validate, updateSchema }] = useForm({
  schemas: [
    {
      field: 'fullName',
      label: '流程名称',
      component: 'Input',
      componentProps: { placeholder: '请输入', maxlength: 50 },
      rules: [{ required: true, trigger: 'blur', message: '必填' }],
    },
    {
      field: 'enCode',
      label: '流程编码',
      component: 'Input',
      componentProps: { placeholder: '请输入', maxlength: 50 },
      rules: [{ validator: formValidate('enCode'), trigger: 'blur' }],
    },
    {
      field: 'enCode',
      label: '流程编码',
      component: 'Input',
      componentProps: { placeholder: '请输入', maxlength: 50 },
      rules: [{ validator: formValidate('enCode'), trigger: 'blur' }],
    },
    {
      field: 'decisionType',
      label: '决策类型',
      defaultValue: 0,
      ifShow: () => state.type === 4,
      component: 'Radio',
      slot: 'decisionType',
    },
    {
      field: 'category',
      label: '流程分类',
      component: 'Select',
      componentProps: { placeholder: '请选择', showSearch: true },
      rules: [{ required: true, trigger: 'change', message: '必填' }],
    },
    {
      field: 'icon',
      label: '流程图标',
      slot: 'icon',
      component: 'IconPicker',
      rules: [{ required: true, trigger: 'change', message: '必填' }],
    },
    {
      field: 'showType',
      label: '显示位置',
      defaultValue: 0,
      ifShow: () => state.type != 2 && state.type != 4,
      component: 'Radio',
      componentProps: {
        optionType: 'button',
        buttonStyle: 'solid',
        options: [
          { fullName: '都显示', id: 0 },
          { fullName: '仅发起流程显示', id: 1 },
          { fullName: '仅菜单显示', id: 2 },
        ],
      },
    },
    {
      field: 'sortCode',
      label: '流程排序',
      defaultValue: 0,
      component: 'InputNumber',
      componentProps: { min: 0, max: 999999 },
    },
    {
      field: 'description',
      label: '流程说明',
      component: 'Textarea',
      componentProps: { placeholder: '请输入' },
    },
  ],
});

function init(data) {
  state.type = data.type;
  state.iconBackground = '#008cff';
  updateSchema([{ field: 'category', componentProps: { options: data.categoryList || [] } }]);
  state.dataForm.id = data.id;
  if (state.dataForm.id) {
    getInfo(state.dataForm.id).then((res) => {
      state.dataForm = res.data;
      state.iconBackground = state.dataForm.iconBackground || '#008cff';
      setFieldsValue(state.dataForm);
      changeLoading(false);
    });
  } else {
    state.dataForm.type = data.type || 0;
    changeLoading(false);
  }
}
async function handleSubmit(type?) {
  const values = await validate();
  if (!values) return;
  changeOkLoading(true);
  state.btnLoading = true;
  const query = {
    ...values,
    iconBackground: state.iconBackground,
    id: state.dataForm.id,
    type: state.dataForm.type,
  };
  const formMethod = state.dataForm.id ? update : create;
  formMethod(query)
    .then((res) => {
      createMessage.success(res.msg);
      changeOkLoading(false);
      state.btnLoading = false;
      closeModal();
      emit('reload');
      if (type === 1) emit('design', { id: state.dataForm.id || res.data, fullName: state.dataForm.fullName, type: state.type });
    })
    .catch(() => {
      changeOkLoading(false);
      state.btnLoading = false;
    });
}
</script>
<template>
  <BasicModal
    v-bind="$attrs"
    @register="registerModal"
    :title="state.dataForm.id ? $t('common.editText') : $t('common.addText')"
    :width="600"
    @ok="handleSubmit"
    destroy-on-close>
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
      </template>
      <template #decisionType="{ model, field }">
        <a-radio-group v-model:value="model[field]" button-style="solid">
          <a-radio-button :value="0">漏斗型决策<BasicHelp text="该决策会按照规则顺序进行判断，一旦输出结果则结束" /></a-radio-button>
          <a-radio-button :value="1">覆盖型决策<BasicHelp text="该决策会进行所有判断，最后输出所有结果" /></a-radio-button>
        </a-radio-group>
      </template>
    </BasicForm>
    <template #appendFooter>
      <a-button type="primary" @click="handleSubmit(1)" :loading="state.btnLoading">确定并设计</a-button>
    </template>
  </BasicModal>
</template>
