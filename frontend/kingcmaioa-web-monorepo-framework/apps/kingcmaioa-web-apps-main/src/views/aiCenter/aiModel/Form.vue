<script lang="ts" setup>
import type { FormSchema } from '@kingcmaioa/ui/form';

import { computed, reactive, toRefs } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { BasicForm, useForm } from '@kingcmaioa/ui/form';
import { useModal } from '@kingcmaioa/ui/modal';
import { BasicPopup, usePopupInner } from '@kingcmaioa/ui/popup';
import { formatToDateTime, formValidate } from '@kingcmaioa/utils';

import { Grid as VxeGrid } from 'vxe-table';

import { create, getInfo, update } from '#/api/aiCenter/aiModel';
import { getTagSelector } from '#/api/system/tag';
import { $t } from '#/locales';

import TemplateForm from './TemplateForm.vue';

interface State {
  id: any;
  modelList: any[];
  tagList: any[];
  refreshKey: number;
}

const emit = defineEmits(['register', 'reload']);

const state = reactive<State>({
  id: '',
  modelList: [],
  tagList: [],
  refreshKey: 0,
});

const { id, modelList, refreshKey } = toRefs(state);
const { createMessage, createConfirm } = useMessage();
const columns: any[] = [
  { title: $t('component.table.index'), width: 50, type: 'seq', align: 'center' },
  { title: '模型名称', field: 'fullName', minWidth: 150 },
  { title: '模型ID', field: 'model', minWidth: 150 },
  { title: '模型类型', field: 'type', minWidth: 150, slots: { default: 'type' } },
  { title: '状态', field: 'enabledMark', width: 70, align: 'center', slots: { default: 'enabledMark' } },
  { title: '操作', field: 'action', width: 110, slots: { default: 'action' } },
];
const schemas: FormSchema[] = [
  {
    field: 'groupTitleField',
    label: '',
    component: 'GroupTitle',
    componentProps: { content: '基础信息', bordered: false },
    colProps: { span: 24 },
  },
  {
    field: 'icon',
    label: '图标',
    component: 'ImageSelect',
    componentProps: { type: 'AiModelIcon' },
    rules: [{ required: true, trigger: 'blur', message: '必填' }],
    colProps: { span: 24 },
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
    label: '编码',
    component: 'Input',
    componentProps: { placeholder: '请输入', maxlength: 50 },
    rules: [
      { required: true, trigger: 'blur', message: '必填' },
      { validator: formValidate('enCode'), trigger: 'blur' },
    ],
  },
  {
    field: 'url',
    label: 'API 地址',
    component: 'Input',
    componentProps: { placeholder: '请输入', maxlength: 50 },
    rules: [{ required: true, trigger: 'blur', message: '必填' }],
  },
  {
    field: 'credential',
    label: 'API Key',
    component: 'Input',
    componentProps: { placeholder: '请输入' },
    rules: [{ required: true, trigger: 'blur', message: '必填' }],
  },
  {
    field: 'creatorUserId',
    label: '创建人',
    component: 'Input',
    slot: 'text',
    ifShow: ({ values }) => !!values.id,
  },
  {
    field: 'creatorTime',
    label: '创建时间',
    component: 'InputNumber',
    slot: 'creatorTime',
    ifShow: ({ values }) => !!values.id,
  },
  {
    field: 'enabledMark',
    label: '状态',
    component: 'Switch',
    defaultValue: 1,
    colProps: { span: 24 },
  },
  {
    field: 'id',
    label: 'id',
    component: 'Input',
    ifShow: false,
  },
  {
    field: 'groupTitleField2',
    label: '',
    component: 'GroupTitle',
    componentProps: { content: '模型', bordered: false },
    colProps: { span: 24 },
  },
];
const [registerForm, { resetFields, validate, clearValidate, setFieldsValue, getFieldsValue }] = useForm({
  baseColProps: { span: 12 },
  labelWidth: 100,
  schemas,
});
const [registerTemplateForm, { openModal: openTemplateFormModal }] = useModal();
const [registerPopup, { closePopup, changeLoading, changeOkLoading }] = usePopupInner(init);

const getTitle = computed(() => (id.value ? $t('common.editText') : $t('common.addText')));

function init(data) {
  state.id = data.id;
  state.modelList = [];
  getTagList();
  resetFields();
  clearValidate();
  if (state.id) {
    changeLoading(true);
    getInfo(state.id).then((res) => {
      setFieldsValue(res.data);
      state.modelList = res.data?.modelList ? JSON.parse(res.data.modelList) : [];
      changeLoading(false);
    });
  }
}
function getTagList() {
  getTagSelector('AIModelTags').then((res) => {
    state.tagList = res.data.list || [];
  });
}
async function handleSubmit() {
  const values = await validate();
  if (!values) return;
  changeOkLoading(true);
  const query = { ...values, modelList: state.modelList.length ? JSON.stringify(state.modelList) : null };
  const formMethod = state.id ? update : create;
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
function addTemplateData(record?: any, index?: any) {
  const { url, credential } = getFieldsValue();
  openTemplateFormModal(true, { row: record, index, url, credential, tagList: state.tagList, modelList: state.modelList });
}
function addEditTemplate(e, index) {
  if (!index && index !== 0) {
    state.modelList.push(e);
  } else {
    state.modelList[index] = e;
  }
  state.refreshKey = Date.now();
}
function handleDelete(index) {
  createConfirm({
    iconType: 'warning',
    title: $t('common.tipTitle'),
    content: '删除记录，不可恢复?',
    onOk: () => {
      state.modelList.splice(index, 1);
    },
  });
}
function getTagText(record) {
  if (!record.type || !record.type.length) return '';
  const list = state.tagList.filter((o) => record.type.includes(o.enCode)).map((o) => o.fullName);
  return list.join(',');
}
</script>
<template>
  <BasicPopup v-bind="$attrs" @register="registerPopup" :title="getTitle" show-ok-btn @ok="handleSubmit">
    <BasicForm @register="registerForm" class="!px-[30px]">
      <template #text="{ model, field }">{{ model[field] }}</template>
      <template #creatorTime="{ model, field }">{{ formatToDateTime(model[field]) }}</template>
    </BasicForm>
    <div class="mt-[-10px] px-[30px]">
      <VxeGrid :data="modelList" :columns size="small" border="inner" :key="refreshKey">
        <template #enabledMark="{ row }">
          <a-tag class="mr-0" :color="row.enabledMark == 1 ? 'success' : 'error'">{{ row.enabledMark == 1 ? '启用' : '禁用' }}</a-tag>
        </template>
        <template #type="{ row }">{{ getTagText(row) }}</template>
        <template #action="{ row, rowIndex }">
          <a-button size="small" type="link" @click="addTemplateData(row, rowIndex)">{{ $t('common.editText') }}</a-button>
          <a-button size="small" type="link" color="error" @click="handleDelete(rowIndex)">{{ $t('common.delText') }}</a-button>
        </template>
      </VxeGrid>
      <div class="table-add-action" @click="addTemplateData">
        <a-button type="link" pre-icon="icon-ym icon-ym-btn-add">{{ $t('common.addText') }}</a-button>
      </div>
    </div>
    <TemplateForm @register="registerTemplateForm" @reload="addEditTemplate" />
  </BasicPopup>
</template>
