<script lang="ts" setup>
import type { FormSchema } from '@kingcmaioa/ui/form';

import { computed, reactive, toRefs } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { BasicForm, useForm } from '@kingcmaioa/ui/form';
import { BasicModal, useModalInner } from '@kingcmaioa/ui/modal';

import { create, getInfo, update } from '#/api/msgCenter/accountConfig';
import { getSupplierSelector } from '#/api/msgCenter/supplier';
import { $t } from '#/locales';

const emit = defineEmits(['register', 'reload']);
const { createMessage } = useMessage();
const schemas: FormSchema[] = [
  {
    field: 'category',
    label: '',
    component: 'Input',
    show: false,
  },
  {
    field: 'enCode',
    label: '',
    component: 'Input',
    show: false,
  },
  {
    field: 'fullName',
    label: '',
    component: 'Input',
    show: false,
  },
  {
    field: 'supplierId',
    label: '供应商名称',
    component: 'Select',
    componentProps: {
      placeholder: '请选择',
      onChange: handleSupplierChange,
    },
    dynamicDisabled: () => !!state.currentId,
    rules: [{ required: true, message: '必填', trigger: 'blur' }],
  },
  {
    field: 'sdkAppId',
    label: 'SDK AppID',
    component: 'Input',
    ifShow: ({ values }) => values.category === 'TencentCloud' && state.messageType === 3,
    componentProps: { placeholder: '请输入' },
    helpMessage: `请在”腾讯云的应⽤管理-应⽤列表”⻚中获得`,
    dynamicDisabled: () => !state.isEditor && !!state.currentId,
    rules: [{ required: true, message: '必填', trigger: 'blur' }],
  },
  {
    ifShow: () => state.messageType === 7,
    field: 'token',
    label: 'Token',
    component: 'Input',
    componentProps: { placeholder: '请输入' },
    dynamicDisabled: () => !state.isEditor && !!state.currentId,
    rules: [{ required: true, trigger: 'blur', message: '必填' }],
  },
  {
    ifShow: () => state.messageType === 7,
    field: 'aesKey',
    label: 'EncodingAESKey',
    component: 'Input',
    componentProps: { placeholder: '请输入' },
    dynamicDisabled: () => !state.isEditor && !!state.currentId,
    rules: [{ required: true, trigger: 'blur', message: '必填' }],
  },
  {
    ifShow: () => [2, 3].includes(state.messageType),
    field: 'endPoint',
    label: '地域域名',
    component: 'Input',
    componentProps: { placeholder: '请输入' },
    helpMessage: `默认是国内地域域名,也⽀持指定其它地域域名`,
    dynamicDisabled: () => !state.isEditor && !!state.currentId,
    rules: [{ required: true, trigger: 'blur', message: '必填' }],
  },
  {
    ifShow: () => [2, 3].includes(state.messageType),
    field: 'region',
    label: '地域参数',
    component: 'Input',
    componentProps: { placeholder: '请输入' },
    helpMessage: `默认是国内地域参数,也⽀持指定其它地域参数`,
    rules: [{ required: true, trigger: 'blur', message: '必填' }],
  },
  {
    ifShow: ({ values }) => [3].includes(state.messageType) && values.category === 'TencentCloud',
    field: 'smsSignature',
    label: '短信签名',
    component: 'Input',
    componentProps: { placeholder: '请输入' },
    helpMessage: `选择国内消息或国际/港澳台消息，在“签名管理”⻚中获取`,
    rules: [{ required: true, trigger: 'blur', message: '必填' }],
  },
  {
    field: 'sortCode',
    label: '排序',
    component: 'InputNumber',
    defaultValue: 0,
  },
  {
    field: 'enabledMark',
    label: '状态',
    component: 'Switch',
    dynamicDisabled: () => !state.isEditor && !!state.currentId,
    defaultValue: 1,
  },
  {
    field: 'description',
    label: '说明',
    component: 'Textarea',
  },
];

interface State {
  currentId: any;
  supplierList: any[];
  messageType: any;
  isEditor: boolean;
}
const state = reactive<State>({
  currentId: '',
  supplierList: [],
  messageType: 0,
  isEditor: true,
});

const { supplierList } = toRefs(state);
const [registerForm, { setFieldsValue, validate, resetFields, clearValidate, updateSchema }] = useForm({
  labelWidth: 120,
  schemas,
});
const [registerModal, { closeModal, changeLoading, changeOkLoading }] = useModalInner(init);
const getTitle = computed(() => (state.currentId ? $t('common.editText') : $t('common.addText')));

function init(initData) {
  resetFields();
  state.currentId = initData?.id;
  state.messageType = initData.messageType;
  setFieldsValue({
    ...initData,
  });
  if (state.currentId) {
    changeLoading(true);
    getInfo(state.currentId).then((res) => {
      const data = res.data;
      updateSchema({
        field: 'supplierId',
        componentProps: {
          options: [{ id: data.supplierId, fullName: initData.supplierName }],
        },
      });
      state.isEditor = data.isEditor;
      setFieldsValue({
        category: data.category,
        supplierId: data.supplierId,
        sdkAppId: data.sdkAppId,
        endPoint: data.endPoint,
        region: data.region,
        sortCode: data.sortCode,
        enabledMark: data.enabledMark,
        description: data.description,
        token: data.token,
        aesKey: data.aesKey,
        smsSignature: data.smsSignature,
        enCode: data.enCode,
        fullName: data.fullName,
      });

      changeLoading(false);
    });
  } else {
    getSupplierList();
  }
}
function getSupplierList() {
  getSupplierSelector({ messageType: state.messageType }).then((res) => {
    supplierList.value = res.data?.list || [];
    updateSchema({
      field: 'supplierId',
      componentProps: {
        options: supplierList,
      },
    });
  });
}
function handleSupplierChange(id) {
  const item = supplierList.value.find((i) => i.id === id);
  if (!item) return;
  let endPoint: any, region: any;
  if (state.messageType == 3) {
    endPoint = item.category == 'TencentCloud' ? 'sms.tencentcloudapi.com' : 'dysmsapi.aliyuncs.com';
    region = item.category == 'TencentCloud' ? 'ap-beijing' : 'cn-hangzhou';
  } else {
    endPoint = item.category == 'TencentCloud' ? 'ses.tencentcloudapi.com' : 'dm.aliyuncs.com';
    region = item.category == 'TencentCloud' ? 'ap-beijing' : 'cn-hangzhou';
  }
  setFieldsValue({
    category: item.category,
    // 公众号回调 URL 使用账号 enCode，默认与供应商编码一致
    enCode: item.enCode,
    fullName: item.fullName,
    sdkAppId: '',
    endPoint,
    region,
  });
  clearValidate();
}
async function handleSubmit() {
  const values = await validate();
  if (!values) return;
  changeOkLoading(true);
  const params = {
    ...values,
    id: state.currentId,
    messageType: state.messageType,
  };
  const api = state.currentId ? update : create;
  api(params)
    .then((res) => {
      createMessage.success(res.msg);
      closeModal();
      emit('reload');
    })
    .finally(() => {
      changeOkLoading(false);
    });
}
</script>

<template>
  <BasicModal v-bind="$attrs" @register="registerModal" :title="getTitle" show-ok-btn @ok="handleSubmit">
    <BasicForm @register="registerForm" />
  </BasicModal>
</template>
