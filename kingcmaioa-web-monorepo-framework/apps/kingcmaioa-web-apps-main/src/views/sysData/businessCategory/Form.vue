<script lang="ts" setup>
import { computed, ref, unref } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { BasicForm, useForm } from '@kingcmaioa/ui/form';
import { BasicModal, useModalInner } from '@kingcmaioa/ui/modal';
import { formValidate } from '@kingcmaioa/utils';

import { create, getCategoryInfo, getCategoryTree, update } from '#/api/system/businessCategory';
import { $t } from '#/locales';

const emit = defineEmits(['register', 'reload']);

const [registerForm, { setFieldsValue, resetFields, validate, updateSchema }] = useForm({
  schemas: [
    {
      field: 'parentId',
      label: '上级',
      component: 'TreeSelect',
      componentProps: {
        placeholder: '请选择',
        checkStrictly: true,
        filterTreeNode: (node) => {
          return !node.disabled;
        },
      },
      rules: [{ required: true, trigger: 'blur', message: '必填' }],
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
      label: '业务编码',
      component: 'Input',
      componentProps: { placeholder: '请输入', maxlength: 50 },
      rules: [{ required: true, trigger: 'blur', message: '必填' }, { validator: formValidate('enCode', '只能输入英文、数字和小数点且小数点不能放在首尾') }],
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
const treeData = ref([]);
const { createMessage } = useMessage();

const getTitle = computed(() => (unref(id) ? $t('common.editText') : $t('common.addText')));

function init(data) {
  changeLoading(true);
  resetFields();
  id.value = data.id;
  getCategoryTree(2).then((res) => {
    treeData.value = res.data.list.map((item) => ({ ...item, disabled: item.enCode != 'other' }));
    updateSchema([{ field: 'parentId', componentProps: { options: treeData.value } }]);
    if (id.value) {
      getCategoryInfo(id.value).then((res) => {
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
    <BasicForm @register="registerForm" />
  </BasicModal>
</template>
