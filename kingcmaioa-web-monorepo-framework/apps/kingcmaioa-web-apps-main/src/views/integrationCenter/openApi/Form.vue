<script lang="ts" setup>
import type { FormSchema } from '@kingcmaioa/ui/form';

import { computed, reactive, toRefs } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { BasicForm, useForm } from '@kingcmaioa/ui/form';
import { useModal } from '@kingcmaioa/ui/modal';
import { BasicPopup, usePopupInner } from '@kingcmaioa/ui/popup';

import { Grid as VxeGrid } from 'vxe-table';

import { create, getAppId, getInfo, getInterfaceList, update } from '#/api/systemData/openApi';
import { $t } from '#/locales';
import { dataTypeOptions } from '#/views/dataCenter/dataset/helper';

import Empower from './components/Empower.vue';

interface State {
  id: string;
  dataForm: any;
}

const emit = defineEmits(['register', 'reload']);
const state = reactive<State>({
  id: '',
  dataForm: {},
});
const { id } = toRefs(state);
const schemas: FormSchema[] = [
  {
    field: 'appName',
    label: '名称',
    component: 'Input',
    componentProps: { placeholder: '请输入' },
    colProps: { span: 13 },
    rules: [{ required: true, trigger: 'blur', message: '必填' }],
  },
  {
    field: 'appId',
    label: '开放路径',
    component: 'Input',
    colProps: { span: 13 },
    componentProps: { placeholder: '请输入', addonBefore: 'openapi/', readonly: true },
  },
  {
    field: 'verifySignature',
    label: '开放方式',
    component: 'Radio',
    defaultValue: 1,
    colProps: { span: 13 },
    slot: 'verifySignature',
  },
  {
    ifShow: ({ values }) => values.verifySignature == 1,
    field: 'userList',
    label: '指定成员',
    component: 'UserSelect',
    colProps: { span: 13 },
    componentProps: { buttonShowType: 'link', buttonType: 'button', modalTitle: '添加成员', multiple: true, class: 'kingcmaioa-open-api-user-select' },
    helpMessage: '为空时全部成员可通过App秘钥访问',
  },
  {
    field: 'usefulLife',
    label: '使用期限',
    component: 'DatePicker',
    colProps: { span: 13 },
    helpMessage: '未选择日期默认永久有效',
    componentProps: { placeholder: '请选择' },
  },
  {
    field: 'whiteList',
    label: '白名单',
    component: 'Textarea',
    helpMessage: '多个IP设置，用英文符号隔开，如192.168.0.1,192.168.0.2',
    componentProps: { rows: 3, placeholder: '请输入' },
  },
  {
    field: 'sortCode',
    label: '排序',
    component: 'InputNumber',
    defaultValue: 0,
    componentProps: { min: '0', max: '999999', placeholder: '请输入' },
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
    componentProps: { rows: 3, placeholder: '请输入' },
  },
  {
    field: 'list',
    label: '绑定接口',
    slot: 'table',
    component: 'Input',
  },
];
const { createMessage } = useMessage();
const [registerForm, { setFieldsValue, validate, resetFields }] = useForm({ labelWidth: 120, schemas });
const [registerPopup, { closePopup, changeLoading, changeOkLoading }] = usePopupInner(init);
const [registerEmpower, { openModal: openEmpowerModel }] = useModal();
const interfaceColumns: any = [
  { type: 'expand', width: 50, align: 'center', slots: { content: 'expandedRowRender' } },
  { type: 'seq', title: '序号', width: 50, align: 'center' },
  { title: '已绑定接口名称', field: 'fullName', width: 250 },
  { title: '接口分类', field: 'interfaceType', width: 100, slots: { default: 'interfaceType' } },
  { title: '接口路径', field: 'interfaceUrl', minWidth: 250 },
  { title: '操作', field: 'action', width: 50, slots: { default: 'action' } },
];
const paramColumns = [
  { title: '参数名称', field: 'field', minWidth: 150 },
  { title: '参数类型', field: 'dataType', width: 150, slots: { default: 'dataType' } },
  { title: '默认值', field: 'defaultValue', width: 150 },
];

const title = computed(() => (state.id ? $t('common.editText') : $t('common.addText')));

function init(data) {
  resetFields();
  state.id = data.id;
  state.dataForm.list = [];
  if (state.id) {
    changeLoading(true);
    getInfo(state.id).then((res) => {
      const data = res.data;
      handletransformList(data.list);
      state.dataForm = data;
      setFieldsValue(data);
      changeLoading(false);
    });
  } else {
    handleGetAppId();
  }
}
function handletransformList(data) {
  if (!data?.length) return;
  return data.map((item) => {
    if (item.parameterJson) item.paramList = JSON.parse(item.parameterJson);
    return item;
  });
}
function handleOpenEmpowerModel() {
  openEmpowerModel(true, { list: state.dataForm.list.map((o) => ({ id: o.id, fullName: o.fullName })) });
}
function handleEmpowerConfirm(ids) {
  const query = {
    dataInterfaceIds: ids,
    appId: state.dataForm.appId,
  };
  getInterfaceList(query)
    .then((res) => {
      const data = res.data;
      handletransformList(data);
      state.dataForm.list = data;
    })
    .catch(() => {
      state.dataForm.list = [];
    });
}
function handleDel(index) {
  state.dataForm.list.splice(index, 1);
}
async function handleSubmit() {
  const values = await validate();
  if (!values) return;
  changeOkLoading(true);
  values.oracleExtend = !!values.oracleExtend;
  const query = {
    ...values,
    id: id.value,
    dataInterfaceIds: state.dataForm.list.map((o) => o.id).join(','),
  };
  const formMethod = id.value ? update : create;
  formMethod(query)
    .then((res) => {
      createMessage.success(res.msg);
      changeOkLoading(false);
      closePopup();
      emit('reload');
    })
    .catch(() => {
      changeOkLoading(false);
    });
}
function handleGetAppId() {
  getAppId().then((res) => {
    setFieldsValue({ appId: res.data });
  });
}
</script>
<template>
  <BasicPopup v-bind="$attrs" @register="registerPopup" :title="title" show-ok-btn @ok="handleSubmit" destroy-on-close>
    <BasicForm @register="registerForm" class="px-[10px] pt-[10px]">
      <template #verifySignature="{ model, field }">
        <a-radio-group v-model:value="model[field]">
          <a-radio :value="1">AppSecret<BasicHelp text="注册KINGCMAIOA用户，在用户个人中心中获取App秘钥" /></a-radio>
          <a-radio :value="0">公有</a-radio>
        </a-radio-group>
      </template>
      <template #table>
        <a-button pre-icon="icon-ym icon-ym-btn-add" type="link" @click="handleOpenEmpowerModel" class="!mb-[10px] !px-[0]">添加</a-button>
        <VxeGrid :data="state.dataForm.list" :columns="interfaceColumns" border="inner">
          <template #expandedRowRender="{ row }">
            <VxeGrid :columns="paramColumns" :data="row.paramList" border="inner" :min-height="0">
              <template #dataType="{ row: subRow }">
                {{ dataTypeOptions.find((o) => o.id == subRow?.dataType)?.fullName || '' }}
              </template>
            </VxeGrid>
          </template>
          <template #interfaceType="{ row }">
            {{ row.interfaceType == 1 ? '数据服务' : '数据集' }}
          </template>
          <template #action="{ rowIndex }">
            <a-button class="!px-[0]" type="link" danger @click="handleDel(rowIndex)">移除</a-button>
          </template>
        </VxeGrid>
      </template>
    </BasicForm>
  </BasicPopup>
  <Empower @register="registerEmpower" @confirm="handleEmpowerConfirm" />
</template>
<style lang="scss">
.kingcmaioa-open-api-user-select {
  .ant-btn {
    padding: 4px 0 !important;
  }
}
</style>
