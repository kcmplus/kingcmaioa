<script lang="ts" setup>
import { ref } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { BasicModal, useModal, useModalInner } from '@kingcmaioa/ui/modal';
import { buildUUID, cloneDeep } from '@kingcmaioa/utils';

import CommonVariableModal from './CommonVariableModal.vue';
import FormulaFlowModal from './FormulaFlowModal.vue';

const emit = defineEmits(['register', 'confirm', 'cancel']);
const globalParameterList = ref<any[]>([]);
const publicParameterList = ref<any[]>([]);
const approvalFieldList = ref<any[]>([]);
const startParameterList = ref<any[]>([]);
const isStartParameter = ref(false);
const flowType = ref(0);
const activeKey = ref<number>(0);
const formulaRef: any = ref(null);
const { createMessage } = useMessage();
const [registerModal, { closeModal }] = useModalInner(init);
const [registerFormulaModal, { openModal: openFormulaModal }] = useModal();
const [registerCommonModal, { openModal: openCommonModal }] = useModal();
const globalParameterColumns = [
  { title: '变量名称', dataIndex: 'field', key: 'field', width: 200 },
  { title: '变量说明', dataIndex: 'description', key: 'description' },
  { title: '操作', dataIndex: 'action', key: 'action', width: 100, align: 'center' },
];
const approvalFieldColumns = [
  { title: '字段名称', dataIndex: 'fieldName', key: 'fieldName' },
  { title: '控件类型', dataIndex: 'kingcmaioaKey', key: 'kingcmaioaKey', width: 200 },
  { title: '操作', dataIndex: 'action', key: 'action', width: 50, align: 'center' },
];
const kingcmaioaKeyOptions = [
  { fullName: '单行输入', id: 'input' },
  { fullName: '多行输入', id: 'textarea' },
  { fullName: '数字输入', id: 'inputNumber' },
];

function init(data) {
  globalParameterList.value = cloneDeep(data.globalParameterList) || [];
  approvalFieldList.value = cloneDeep(data.approvalFieldList) || [];
  startParameterList.value = cloneDeep(data.startParameterList) || [];
  publicParameterList.value = cloneDeep(data.publicParameterList) || [];
  isStartParameter.value = data.isStartParameter;
  flowType.value = data.type;
}
function handleAdd() {
  if (activeKey.value == 0) {
    isStartParameter.value
      ? openFormulaModal(true, { startParameterList, isStartParameter, isSystemParameter: true })
      : openFormulaModal(true, { isSystemParameter: true });
  } else if (activeKey.value === 1) {
    approvalFieldList.value.push({ kingcmaioaKey: 'input', fieldName: '', id: buildUUID() });
  } else {
    openCommonModal(true, publicParameterList.value);
  }
}
function handleDel(index) {
  const list = activeKey.value == 0 ? globalParameterList.value : activeKey.value == 1 ? approvalFieldList.value : publicParameterList.value;
  list.splice(index, 1);
}
function handleEdit(data) {
  isStartParameter.value
    ? openFormulaModal(true, { ...data, id: data.id, value: '', fieldsOptions: '', startParameterList, isStartParameter, isSystemParameter: true })
    : openFormulaModal(true, { ...data, id: data.id, value: '', fieldsOptions: '', isSystemParameter: true });
}
function handleView(e) {
  openFormulaModal(true, { ...e, isPreview: true, isSystemParameter: true, startParameterList, isStartParameter });
}
async function handleSubmit() {
  for (let i = 0; i < approvalFieldList.value.length; i++) {
    if (!approvalFieldList.value[i]?.fieldName) return createMessage.warning('字段名称不能为空');
    if (approvalFieldList.value.some((o, index) => o?.fieldName == approvalFieldList.value[i]?.fieldName && index != i))
      return createMessage.warning('字段名称不能重复');
  }
  emit('confirm', {
    globalParameterList: globalParameterList.value,
    publicParameterList: publicParameterList.value,
    approvalFieldList: approvalFieldList.value,
  });
  closeModal();
}
function submitFormula(e) {
  if (e.id) {
    if (globalParameterList.value.some((o) => o?.field == e.field && o.id != e.id)) return createMessage.warning('变量名已存在');
    globalParameterList.value = globalParameterList.value.map((item) => {
      if (item.id === e.id) return { ...e, fieldName: e.field };
      return item;
    });
    formulaRef.value?.closeModal();
  } else {
    if (globalParameterList.value.some((o) => o?.field == e.field)) return createMessage.warning('变量名已存在');
    globalParameterList.value.push({ ...e, fieldName: e.field, id: buildUUID() });
    formulaRef.value?.closeModal();
  }
}
function submitCommon(selectRows) {
  publicParameterList.value = selectRows;
}
function handleCancel() {
  emit('cancel');
}
</script>
<template>
  <BasicModal
    v-bind="$attrs"
    width="1000px"
    class="kingcmaioa-global-setting-modal"
    @register="registerModal"
    title="全局设置"
    @cancel="handleCancel"
    @ok="handleSubmit"
    destroy-on-close>
    <div class="global-setting">
      <a-tabs v-model:active-key="activeKey" tab-position="left" class="common-left-tabs flow-left-tabs">
        <a-tab-pane :key="0" tab="全局变量" />
        <a-tab-pane :key="2" tab="公有变量" />
        <a-tab-pane v-if="flowType != 4" :key="1" tab="审批字段" />
      </a-tabs>
      <div class="table-box">
        <template v-if="activeKey == 0">
          <span class="link-text mt-[10px] inline-block" @click="handleAdd()"><i class="icon-ym icon-ym-btn-add mr-[4px] text-[14px]"></i>新增变量</span>
          <a-table :data-source="globalParameterList" :columns="globalParameterColumns" size="small" :pagination="false" class="mt-[10px]">
            <template #bodyCell="{ column, record, index }">
              <template v-if="column.key === 'field'">
                <span>{{ record.field }}</span>
              </template>
              <template v-if="column.key === 'description'">
                <span>{{ record.description }}</span>
              </template>
              <template v-if="column.key === 'action'">
                <a-button class="px-[5px]" type="link" @click="handleEdit(record)"><i class="icon-ym icon-ym-edit"></i></a-button>
                <a-button class="px-[5px]" type="link" @click="handleView(record)"><i class="icon-ym icon-ym-report-icon-preview"></i></a-button>
                <a-button class="px-[5px]" type="link" danger @click="handleDel(index)"><i class="icon-ym icon-ym-app-delete"></i></a-button>
              </template>
            </template>
          </a-table>
        </template>
        <template v-else-if="activeKey == 1">
          <span class="link-text mt-[10px] inline-block" @click="handleAdd()"><i class="icon-ym icon-ym-btn-add mr-[4px] text-[14px]"></i>新增字段</span>
          <a-table :data-source="approvalFieldList" :columns="approvalFieldColumns" size="small" :pagination="false" class="mt-[10px]">
            <template #bodyCell="{ column, record, index }">
              <template v-if="column.key === 'kingcmaioaKey'">
                <kingcmaioa-select v-model:value="record.kingcmaioaKey" :options="kingcmaioaKeyOptions" />
              </template>
              <template v-if="column.key === 'fieldName'">
                <a-input v-model:value="record.fieldName" placeholder="请输入" :maxlength="50" />
              </template>
              <template v-if="column.key === 'action'">
                <a-button class="px-[5px]" type="link" danger @click="handleDel(index)"><i class="icon-ym icon-ym-app-delete"></i></a-button>
              </template>
            </template>
          </a-table>
        </template>
        <template v-else>
          <span class="link-text mt-[10px] inline-block" @click="handleAdd()"><i class="icon-ym icon-ym-btn-add mr-[4px] text-[14px]"></i>引入变量</span>
          <a-table :data-source="publicParameterList" :columns="globalParameterColumns" size="small" :pagination="false" class="mt-[10px]">
            <template #bodyCell="{ column, record, index }">
              <template v-if="column.key === 'field'">
                <span>{{ record.field }}</span>
              </template>
              <template v-if="column.key === 'description'">
                <span>{{ record.description }}</span>
              </template>
              <template v-if="column.key === 'action'">
                <a-button class="px-[5px]" type="link" @click="handleView(record)"><i class="icon-ym icon-ym-report-icon-preview"></i></a-button>
                <a-button class="px-[5px]" type="link" danger @click="handleDel(index)"><i class="icon-ym icon-ym-app-delete"></i></a-button>
              </template>
            </template>
          </a-table>
        </template>
      </div>
    </div>
  </BasicModal>
  <FormulaFlowModal ref="formulaRef" @register="registerFormulaModal" @confirm="submitFormula" />
  <CommonVariableModal @register="registerCommonModal" @confirm="submitCommon" />
</template>
<style lang="scss">
.kingcmaioa-global-setting-modal {
  .ant-modal-body > .scrollbar {
    height: 60vh;
    padding: 0;

    .ant-tabs.common-left-tabs {
      display: flex;
      height: 60vh;
    }

    .global-setting {
      display: flex;
      height: 60vh;

      .table-box {
        flex: 1;
        padding: 0 20px 20px 10px;
        overflow: auto;
      }
    }
  }
}
</style>
