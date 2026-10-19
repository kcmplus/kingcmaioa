<script lang="ts" setup>
import { h, reactive, ref, toRefs } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { BasicPopup, usePopup, usePopupInner } from '@kingcmaioa/ui/popup';
import { formValidate } from '@kingcmaioa/utils';

import { Grid as VxeGrid } from 'vxe-table';

import { create, getInfo, update } from '#/api/msgCenter/sendConfig';
import { getCategoryTree } from '#/api/system/businessCategory';
import { $t } from '#/locales';
import { useBaseStore } from '#/store';

import Detail from '../msgTemplate/Detail.vue';
import TemplateModal from './components/TemplateModal.vue';

const emit = defineEmits(['register', 'reload']);

interface State {
  title: string;
  dataForm: any;
  dataRule: any;
  messageTypeList: any[];
  messageSourceList: any[];
  refreshKey: number;
}

const state = reactive<State>({
  title: '',
  dataForm: {
    id: '',
    fullName: '',
    enCode: '',
    description: '',
    enabledMark: 1,
    sortCode: 0,
    category: [],
    templateType: 0,
    sendConfigTemplateList: [],
    sendType: 0,
  },
  dataRule: {
    fullName: [{ required: true, message: '必填', trigger: 'blur' }],
    enCode: [
      { required: true, message: '必填', trigger: 'blur' },
      { validator: formValidate('enCode'), trigger: 'blur' },
    ],
    category: [{ required: true, message: '必填', trigger: 'change' }],
    messageType: [{ required: true, message: '必填', trigger: 'change' }],
  },
  messageTypeList: [],
  messageSourceList: [],
  refreshKey: 0,
});
const { dataForm, dataRule, title, messageSourceList } = toRefs(state);
const formElRef = ref();
const baseStore = useBaseStore();
const { createMessage, createConfirm } = useMessage();
const [registerPopup, { changeLoading, changeOkLoading, closePopup }] = usePopupInner(init);
const [registerDetail, { openPopup: openDetailPopup }] = usePopup();
const columns: any[] = [
  { title: $t('component.table.index'), width: 50, type: 'seq', align: 'center' },
  {
    title: '接收渠道',
    field: 'messageType',
    width: 300,
    slots: {
      default: 'messageType',
      header: () => h('span', [h('span', { class: 'required-sign' }, '*'), '接收渠道']),
    },
  },
  {
    title: '消息模板',
    field: 'templateCode',
    minWidth: 300,
    slots: { default: 'templateCode', header: () => h('span', [h('span', { class: 'required-sign' }, '*'), '消息模板']) },
  },
  { title: '操作', field: 'action', width: 120, slots: { default: 'action' } },
];

function init(data) {
  formElRef.value?.resetFields();
  resetForm();
  state.dataForm.id = data.id || '';
  state.title = state.dataForm.id ? $t('common.editText') : $t('common.addText');
  initData();
  if (state.dataForm.id) {
    changeLoading(true);
    getInfo(state.dataForm.id)
      .then((res) => {
        changeLoading(false);
        res.data.enabledMark = Number(res.data.enabledMark);
        state.dataForm = res.data;
      })
      .catch(() => {
        changeLoading(false);
      });
  }
}
async function initData() {
  state.messageTypeList = (await baseStore.getDictionaryData('msgSendType')) as any[];
  state.messageTypeList.map((o) => (o.id = o.enCode));
  getCategoryTree().then((res) => {
    state.messageSourceList = res.data.list.map((o) => ({ ...o, disabled: o.enCode == 'other' && !o.hasChildren })) || [];
  });
}
function addTemplateData() {
  if (!state.dataForm.category.length) return createMessage.warning('请选择业务类别');
  const item = { messageType: '', templateId: '', templateName: '', templateCode: '' };
  state.dataForm.sendConfigTemplateList.push(item);
}
function handleDelete(index) {
  createConfirm({
    iconType: 'warning',
    title: $t('common.tipTitle'),
    content: '删除记录，不可恢复?',
    onOk: () => {
      state.dataForm.sendConfigTemplateList.splice(index, 1);
    },
  });
}
function handleDetail(id) {
  openDetailPopup(true, { id, msgTypeList: state.messageTypeList });
}
function resetForm() {
  state.dataForm = {
    id: '',
    fullName: '',
    enCode: '',
    description: '',
    enabledMark: 1,
    sortCode: 0,
    category: [],
    templateType: 0,
    sendConfigTemplateList: [],
    sendType: 0,
  };
}
async function handleSubmit() {
  try {
    const values = await formElRef.value?.validate();
    if (!values) return;
    if (!state.dataForm.sendConfigTemplateList.length) return createMessage.warning('请选择消息模版');
    if (!exist()) return false;
    changeOkLoading(true);
    const formMethod = state.dataForm.id ? update : create;
    formMethod(state.dataForm)
      .then((res) => {
        createMessage.success(res.msg);
        closePopup();
        changeOkLoading(false);
        emit('reload');
      })
      .catch(() => {
        changeOkLoading(false);
      });
  } catch {}
}
function onMessageSourceChange() {
  state.dataForm.sendConfigTemplateList = [];
}
function handleTypeChange(rowIndex) {
  const templateItem = state.dataForm.sendConfigTemplateList[rowIndex];
  templateItem.templateId = '';
  templateItem.templateName = '';
}
function onTemplateIdChange(val, item, rowIndex) {
  const templateItem = state.dataForm.sendConfigTemplateList[rowIndex];
  templateItem.templateId = val;
  templateItem.templateName = item?.fullName || '';
}
function exist() {
  let isOk = true;
  const list = state.dataForm.sendConfigTemplateList || [];

  for (const [index, e] of list.entries()) {
    if (!e.messageType) {
      createMessage.warning(`接收渠道第${index + 1}行不能为空`);
      isOk = false;
      return;
    }
    if (!e.templateId) {
      createMessage.warning(`模板编码第${index + 1}行不能为空`);
      isOk = false;
      return;
    }
  }
  return isOk;
}
</script>
<template>
  <BasicPopup v-bind="$attrs" @register="registerPopup" show-ok-btn :title="title" @ok="handleSubmit" destroy-on-close>
    <a-form class="!mx-[20px]" :colon="false" :model="dataForm" :rules="dataRule" ref="formElRef" :label-col="{ style: { width: '100px' } }">
      <a-row :gutter="20">
        <a-col :span="12">
          <a-form-item label="名称" name="fullName">
            <a-input v-model:value="dataForm.fullName" placeholder="请输入" allow-clear />
          </a-form-item>
        </a-col>
        <a-col :span="12">
          <a-form-item label="编码" name="enCode">
            <a-input v-model:value="dataForm.enCode" placeholder="请输入" allow-clear />
          </a-form-item>
        </a-col>
        <a-col :span="12">
          <a-form-item label="模板类型">
            <a-input value="自定义模板" disabled allow-clear />
          </a-form-item>
        </a-col>
        <a-col :span="12">
          <a-form-item label="业务类别" name="category">
            <kingcmaioa-cascader v-model:value="dataForm.category" placeholder="请选择" :options="messageSourceList" @change="onMessageSourceChange" />
          </a-form-item>
        </a-col>
        <a-col :span="24">
          <a-form-item label="发送方式" name="sendType">
            <a-radio-group v-model:value="dataForm.sendType" button-style="solid">
              <a-radio-button :value="0">同步发送</a-radio-button>
              <a-radio-button :value="1">异步发送</a-radio-button>
            </a-radio-group>
          </a-form-item>
        </a-col>
        <a-col :span="12">
          <a-form-item label="排序" name="sortCode">
            <a-input-number :min="0" :max="999999" v-model:value="dataForm.sortCode" placeholder="请输入" />
          </a-form-item>
        </a-col>
        <a-col :span="12">
          <a-form-item label="状态" name="enabledMark">
            <a-switch v-model:checked="dataForm.enabledMark" :checked-value="1" :un-checked-value="0" />
          </a-form-item>
        </a-col>
        <a-col :span="24">
          <a-form-item label="说明" name="description">
            <a-textarea v-model:value="dataForm.description" placeholder="请输入" type="textarea" :rows="3" />
          </a-form-item>
        </a-col>
        <a-col :span="24">
          <VxeGrid :data="dataForm.sendConfigTemplateList" :columns size="small" border="inner">
            <template #messageType="{ row, rowIndex }">
              <kingcmaioa-select v-model:value="row.messageType" placeholder="请选择" :options="state.messageTypeList" @change="handleTypeChange(rowIndex)" />
            </template>
            <template #templateCode="{ row, rowIndex }">
              <TemplateModal
                :value="row.templateId"
                :title="row.templateName"
                :message-type="row.messageType"
                :category="dataForm.category"
                :row-index="rowIndex"
                @change="onTemplateIdChange" />
            </template>
            <template #action="{ row, rowIndex }">
              <a-button size="small" type="link" color="error" @click="handleDelete(rowIndex)">{{ $t('common.delText') }}</a-button>
              <a-button size="small" type="link" @click="handleDetail(row.templateId)">{{ $t('common.detailText') }}</a-button>
            </template>
          </VxeGrid>
          <div class="table-add-action" @click="addTemplateData">
            <a-button type="link" pre-icon="icon-ym icon-ym-btn-add">{{ $t('common.addText') }}</a-button>
          </div>
        </a-col>
      </a-row>
    </a-form>
  </BasicPopup>
  <Detail @register="registerDetail" />
</template>
