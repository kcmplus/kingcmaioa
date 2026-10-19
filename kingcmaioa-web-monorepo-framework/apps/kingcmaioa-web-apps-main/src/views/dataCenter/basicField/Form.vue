<script lang="ts" setup>
import { computed, ref, unref } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { BasicForm, useForm } from '@kingcmaioa/ui/form';
import { BasicModal, useModalInner } from '@kingcmaioa/ui/modal';
import { formValidate } from '@kingcmaioa/utils';

import { getBasicDataTypeList } from '#/api/systemData/basicDataType';
import { createCommonFields as create, getCommonFieldsInfo as getInfo, updateCommonFields as update } from '#/api/systemData/commonFields';
import { $t } from '#/locales';

const emit = defineEmits(['register', 'reload']);
const [registerForm, { setFieldsValue, resetFields, validate, updateSchema }] = useForm({
  labelWidth: 80,
  schemas: [
    {
      field: 'field',
      label: '列名',
      component: 'Input',
      componentProps: { placeholder: '请输入', maxlength: 50 },
      rules: [
        { required: true, trigger: 'blur', message: '必填' },
        { pattern: /(^_([a-z0-9]_?)*$)|(^[a-z](_?[a-z0-9])*_?$)/i, message: '请输入正确的列名', trigger: 'blur' },
      ],
    },
    {
      field: 'fieldName',
      label: '说明',
      component: 'Input',
      componentProps: { placeholder: '请输入', maxlength: 50 },
      rules: [
        { required: true, trigger: 'blur', message: '必填' },
        { validator: formValidate('fullName', '不能含有特殊符号'), trigger: 'blur' },
      ],
    },
    {
      field: 'dataType',
      label: '类型',
      component: 'Select',
      componentProps: { placeholder: '请选择', showSearch: true },
      rules: [{ required: true, trigger: 'change', message: '必填' }],
    },
    {
      field: 'dataLength',
      label: '长度',
      defaultValue: 50,
      component: 'InputNumber',
      componentProps: { min: 1, max: 999999 },
      rules: [{ required: true, trigger: 'blur', message: '必填', type: 'number' }],
    },
    {
      field: 'allowNull',
      label: '允许空',
      defaultValue: 1,
      component: 'Switch',
      rules: [{ required: true, trigger: 'change', message: '必填' }],
    },
    {
      ifShow: () => category.value == 1,
      field: 'allowDelete',
      label: '允许删除',
      defaultValue: 1,
      component: 'Switch',
      rules: [{ required: true, trigger: 'change', message: '必填' }],
    },
  ],
});
const [registerModal, { closeModal, changeLoading, changeOkLoading }] = useModalInner(init);
const id = ref('');
const category = ref();
const { createMessage } = useMessage();

const getTitle = computed(() => (unref(id) ? $t('common.editText') : $t('common.addText')));

function init(data) {
  changeLoading(true);
  resetFields();
  id.value = data.id;
  category.value = data.category || 1;
  initBasicDataTypeList();
  if (id.value) {
    getInfo(id.value).then((res) => {
      res.data.dataLength = Number(res.data.dataLength);
      setFieldsValue(res.data);
      changeLoading(false);
    });
  } else {
    changeLoading(false);
  }
}
function initBasicDataTypeList() {
  getBasicDataTypeList().then((res) => {
    const options = (res?.data?.list || []).map((o) => ({ fullName: o.fullName, id: o.enCode }));
    updateSchema([{ field: 'dataType', componentProps: { options } }]);
  });
}

async function handleSubmit() {
  const values = await validate();
  if (!values) return;
  changeOkLoading(true);
  const query = {
    ...values,
    id: id.value,
    category: category.value,
  };
  const formMethod = id.value ? update : create;
  formMethod(query)
    .then((res) => {
      createMessage.success(res.msg);
      changeOkLoading(false);
      closeModal();
      setTimeout(() => {
        emit('reload');
      }, 200);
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
