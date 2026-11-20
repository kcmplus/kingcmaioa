<script lang="ts" setup>
import { computed, reactive, ref, unref } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { BasicForm, useForm } from '@kingcmaioa/ui/form';
import { BasicModal, useModalInner } from '@kingcmaioa/ui/modal';
import { formValidate } from '@kingcmaioa/utils';

import { create, getTagInfo, getTagSelector, update } from '#/api/system/tag';
import { $t } from '#/locales';
import { colorPredefine } from '#/utils/constants';

interface State {
  backgroundColor: string;
  dataForm: any;
  btnLoading: boolean;
  showType: number;
  type: number;
}
const emit = defineEmits(['register', 'reload']);
const state = reactive<State>({
  backgroundColor: '#008cff',
  dataForm: {},
  btnLoading: false,
  showType: 0,
  type: 0,
});
const [registerForm, { setFieldsValue, resetFields, validate, updateSchema }] = useForm({
  schemas: [
    {
      field: 'parentId',
      label: '上级菜单',
      defaultValue: '-1',
      component: 'Select',
      componentProps: { placeholder: '请选择', disabled: false },
      rules: [{ required: true, trigger: 'blur', message: '必填' }],
    },
    {
      field: 'fullName',
      label: '标签名称',
      component: 'Input',
      componentProps: { placeholder: '请输入', maxlength: 50 },
      rules: [
        { required: true, trigger: 'blur', message: '必填' },
        { validator: formValidate('fullName', '不能含有特殊符号'), trigger: 'blur' },
      ],
    },
    {
      field: 'enCode',
      label: '标签编码',
      component: 'Input',
      componentProps: { placeholder: '请输入', maxlength: 50 },
      rules: [{ validator: formValidate('enCode', '只能输入英文、数字和小数点且小数点不能放在首尾'), trigger: 'blur' }],
    },
    {
      field: 'icon',
      label: '标签图标',
      slot: 'icon',
      component: 'IconPicker',
      rules: [{ required: true, trigger: 'change', message: '必填' }],
    },
    {
      field: 'sortCode',
      label: '排序',
      defaultValue: 0,
      component: 'InputNumber',
      componentProps: { min: 0, max: 999999 },
    },
    {
      field: 'enabledMark',
      label: '状态',
      defaultValue: 1,
      component: 'Switch',
    },
    {
      field: 'description',
      label: '说明',
      component: 'Textarea',
      componentProps: { placeholder: '请输入' },
    },
  ],
});
const [registerModal, { closeModal, changeLoading, changeOkLoading }] = useModalInner(init);
const id = ref('');
const { createMessage } = useMessage();

const getTitle = computed(() => (unref(id) ? $t('common.editText') : $t('common.addText')));

function init(data) {
  changeLoading(true);
  resetFields();
  id.value = data.id;
  state.backgroundColor = '#008cff';
  state.dataForm.icon = undefined;
  getTagSelector('-1').then((res) => {
    const topItem = { fullName: '顶级节点', id: '-1' };
    const list = res.data.list.filter((item) => item.enCode !== 'SysTags');
    updateSchema([{ field: 'parentId', componentProps: { options: [topItem, ...list], disabled: data.parentId == '-1' } }]);
    if (id.value) {
      getTagInfo(id.value).then((res) => {
        state.dataForm = res.data;
        state.backgroundColor = res.data.backgroundColor;
        setFieldsValue(res.data);
        changeLoading(false);
      });
    } else {
      changeLoading(false);
    }
  });
}
async function handleSubmit() {
  const values = await validate();
  if (!values) return;
  changeOkLoading(true);
  const query = {
    ...values,
    id: id.value,
    backgroundColor: state.backgroundColor,
  };
  const formMethod = id.value ? update : create;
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
  <BasicModal v-bind="$attrs" @register="registerModal" :title="getTitle" @ok="handleSubmit">
    <BasicForm @register="registerForm">
      <template #icon="{ model, field }">
        <div class="flex">
          <div class="mr-[10px] flex-1">
            <kingcmaioa-icon-picker v-model:value="model[field]" placeholder="请选择" />
          </div>
          <a-form-item-rest>
            <kingcmaioa-color-picker v-model:value="state.backgroundColor" size="small" :predefine="colorPredefine" />
          </a-form-item-rest>
        </div>
      </template>
    </BasicForm>
  </BasicModal>
</template>
