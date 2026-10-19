<script lang="ts" setup>
import { ref } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { BasicModal, useModal, useModalInner } from '@kingcmaioa/ui/modal';

import { DownOutlined } from '@ant-design/icons-vue';
import { cloneDeep } from 'lodash-es';

import FormulaModal from './FormulaFlowModal.vue';

const emit = defineEmits(['register', 'confirm']);
const globalParameterList = ref<any[]>([]);
const approvalFieldList = ref<any[]>([]);
const activeKey = ref<number>(0);
const { createMessage } = useMessage();
const [registerModal, { closeModal }] = useModalInner(init);
const [registerFormulaModal, { openModal: openFormulaModal }] = useModal();
const globalParameterColumns = [
  { title: '序号', dataIndex: 'index', key: 'index', width: 20 },
  { title: '变量名称', dataIndex: 'code', key: 'code', width: 100 },
  { title: '变量说明', dataIndex: 'name', key: 'name', width: 100 },
  { title: '变量类型', dataIndex: 'type', key: 'type', width: 100 },
  { title: '操作', dataIndex: 'action', key: 'action', width: 50, align: 'center' },
];
const dataTypeOptions = [
  { fullName: '字符串', id: 'varchar' },
  { fullName: '整型', id: 'int' },
  { fullName: '日期时间', id: 'datetime' },
  { fullName: '浮点', id: 'decimal' },
];

function init(data) {
  globalParameterList.value = cloneDeep(data.globalParameterList) || [];
  approvalFieldList.value = cloneDeep(data.approvalFieldList) || [];
}
function editFormula() {
  openFormulaModal(true, { value: '', fieldsOptions: '', isSystemParameter: true });
}
function handleAdd() {
  if (activeKey.value == 0) {
    // 弹窗公式
    editFormula();
  }
}
function handleDel(index) {
  const list = activeKey.value == 0 ? globalParameterList.value : approvalFieldList.value;
  list.splice(index, 1);
}
async function handleSubmit() {
  for (let i = 0; i < globalParameterList.value.length; i++) {
    if (!globalParameterList.value[i].fieldName) return createMessage.warning('变量名称不能为空');
    if (globalParameterList.value.some((o, index) => o?.fieldName == globalParameterList.value[i]?.fieldName && index != i))
      return createMessage.warning('变量名称不能重复');
  }
  for (let i = 0; i < approvalFieldList.value.length; i++) {
    if (!approvalFieldList.value[i]?.fieldName) return createMessage.warning('字段名称不能为空');
    if (approvalFieldList.value.some((o, index) => o?.fieldName == approvalFieldList.value[i]?.fieldName && index != i))
      return createMessage.warning('字段名称不能重复');
  }
  emit('confirm', { globalParameterList: globalParameterList.value, approvalFieldList: approvalFieldList.value });
  closeModal();
}
</script>
<template>
  <BasicModal v-bind="$attrs" width="800px" class="kingcmaioa-global-setting-modal" @register="registerModal" title="私有变量" @ok="handleSubmit" destroy-on-close>
    <div class="global-setting">
      <div class="table-box">
        <template v-if="activeKey == 0">
          <div class="table-box-variable">
            <a-dropdown>
              <template #overlay>
                <a-menu @click="handleAdd">
                  <a-menu-item :key="0"><i class="icon-ym icon-ym-btn-add mr-[4px] text-[14px]"></i>新建变量</a-menu-item>
                  <a-menu-item :key="1"><i class="icon-ym icon-ym-extend-share mr-[4px] text-[14px]"></i>引入变量</a-menu-item>
                </a-menu>
              </template>
              <a-button pre-icon="icon-ym icon-ym-btn-add" type="link">新增变量<DownOutlined /></a-button>
            </a-dropdown>
          </div>
          <a-table :data-source="globalParameterList" :columns="globalParameterColumns" size="small" :pagination="false" class="mt-[10px]">
            <template #bodyCell="{ column, record, index }">
              <template v-if="column.key === 'dataType'">
                <kingcmaioa-select v-model:value="record.dataType" :options="dataTypeOptions" />
              </template>
              <template v-if="column.key === 'fieldName'">
                <a-input v-model:value="record.fieldName" placeholder="请输入" :maxlength="50" />
              </template>
              <template v-if="column.key === 'defaultValue'">
                <kingcmaioa-input-number v-if="['int', 'decimal'].includes(record.dataType)" v-model:value="record.defaultValue" placeholder="请输入" />
                <kingcmaioa-date-picker v-else-if="record.dataType === 'datetime'" v-model:value="record.defaultValue" class="w-full" placeholder="请选择" />
                <kingcmaioa-input v-else v-model:value="record.defaultValue" placeholder="请输入" />
              </template>
              <template v-if="column.key === 'action'">
                <a-button type="link" danger @click="handleDel(index)"><i class="icon-ym icon-ym-app-delete"></i></a-button>
              </template>
            </template>
          </a-table>
        </template>
      </div>
    </div>
  </BasicModal>
  <FormulaModal @register="registerFormulaModal" />
</template>
<style lang="scss">
.kingcmaioa-global-setting-modal {
  .ant-modal-body > .scrollbar {
    height: 60vh;
    padding: 0;

    .global-setting {
      display: flex;
      height: 60vh;

      .table-box {
        flex: 1;
        padding: 20px 20px 20px 10px;
        overflow: auto;

        .table-box-variable {
          display: flex;
          justify-content: space-between;

          .table-box-variable-search {
            display: flex;
            align-items: center;
            justify-content: center;
          }
        }
      }
    }
  }
}
</style>
