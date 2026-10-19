<script lang="ts" setup>
import { computed, nextTick, reactive, toRefs, unref } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { BasicModal, useModalInner } from '@kingcmaioa/ui/modal';
import { buildBitUUID } from '@kingcmaioa/utils';

import { getKeyList } from '#/api/systemData/dataTypeMapping';
import { noTableAllowList, vModelIgnoreList } from '#/components/FormGenerator/src/helper/config';
import { buildFields } from '#/components/FormGenerator/src/helper/formUtils';
import { useGeneratorStore } from '#/store';

import { inputComponents, ocrComponents, selectComponents, systemComponents } from '../helper/componentMap';

interface State {
  list: any[];
  mappingList: any;
  expandedRowKeys: string[];
}

const emit = defineEmits(['register', 'reload']);
const state = reactive<State>({
  list: [],
  mappingList: {},
  expandedRowKeys: [],
});
const { list, expandedRowKeys } = toRefs(state);
const generatorStore = useGeneratorStore();
const { createMessage } = useMessage();
const [registerModal, { closeModal, changeLoading }] = useModalInner(init);
const kingcmaioaKeyOptions = [...inputComponents, ...selectComponents, ...systemComponents, ...ocrComponents];
const ignoreList = new Set(['popupAttr', 'relationFormAttr', 'table', ...vModelIgnoreList]);
const columns = [
  { title: '类别', dataIndex: 'typeId', key: 'typeId', width: 65 },
  { title: '表名', dataIndex: 'table', key: 'table' },
  { title: '表说明', dataIndex: 'tableName', key: 'tableName' },
];
const childColumns = [
  { title: '', dataIndex: 'checkbox', key: 'checkbox', width: 50, align: 'center' },
  { title: '字段', dataIndex: 'fieldName', key: 'fieldName', width: 200 },
  { title: '字段名称', dataIndex: 'fieldTitle', key: 'fieldTitle', width: 200 },
  { title: '字段类型', dataIndex: 'kingcmaioaKey', key: 'kingcmaioaKey', width: 200 },
];
const sysKeyword = new Set([
  'delete_mark',
  'delete_time',
  'delete_user_id',
  'deletemark',
  'deletetime',
  'deleteuserid',
  'f_delete_mark',
  'f_delete_time',
  'f_delete_user_id',
  'f_flow_id',
  'f_flow_state',
  'f_flow_task_id',
  'f_foreign_id',
  'f_id',
  'f_tenant_id',
  'f_version',
  'flow_id',
  'flow_task_id',
  'flowid',
  'flowState',
  'flowtaskid',
  'foreign_id',
  'foreignid',
  'id',
  'tenant_id',
  'tenantid',
  'version',
]);

const getKingcmaioaKeyOptions = computed(() =>
  kingcmaioaKeyOptions.filter((o) => !ignoreList.has(o.__config__.kingcmaioaKey)).map((o) => ({ id: o.__config__.kingcmaioaKey, fullName: o.__config__.label })),
);
const getTableBindValues = computed(() => ({ columns, pagination: false, size: 'small', rowKey: 'table' }));
const getChildTableBindValues = computed(() => ({ columns: childColumns, pagination: false, size: 'small', rowKey: 'fieldName' }));

function init() {
  state.mappingList = [];
  state.list = [];
  state.expandedRowKeys = [];
  changeLoading(true);
  getKeyList().then((res) => {
    const list = res.data?.list || [];
    state.mappingList = list.reduce((acc, o) => {
      acc[o.dataType] = o.kingcmaioaKeyList;
      return acc;
    }, {});
    buildList();
    changeLoading(false);
  });
}
function buildList() {
  const allTable = unref(generatorStore.allTable) || [];
  state.list = allTable.map((o) => ({
    ...o,
    indeterminate: false,
    checkAll: true,
    fields: o.fields
      .filter((e) => !sysKeyword.has(e.field.toLowerCase()))
      .map((e) => ({
        fieldComponent: getItemKingcmaioaKeyOptions(e.dataType, o.typeId)[0]?.id || undefined,
        fieldDbType: e.dataType,
        fieldName: e.field,
        fieldTitle: e.fieldName,
        checked: true,
      })),
  }));
  state.expandedRowKeys = state.list.map((o) => o.table);
}
function getItemKingcmaioaKeyOptions(dataType, typeId) {
  return unref(getKingcmaioaKeyOptions)
    .filter((o) => (state.mappingList[dataType] || []).includes(o?.id))
    .filter((o) => typeId === '1' || !noTableAllowList.includes(o?.id));
}
function onCheckAllChange(record) {
  record.fields.forEach((o) => (o.checked = !!record.checkAll));
  record.indeterminate = false;
}
function onCheckedChange(record) {
  const hasChecked = record.fields.some((o) => o.checked);
  const allChecked = record.fields.every((o) => o.checked);
  record.indeterminate = hasChecked && !allChecked;
  record.checkAll = allChecked;
}
function handleSubmit() {
  const allFields: any[] = [];
  for (const o of state.list) {
    const fields: any[] = o.fields
      .filter((e) => e.checked)
      .map((e) => ({
        ...e,
        formId: `formItemTem${buildBitUUID()}`,
        ...(['calculate', 'dateCalculate'].includes(e.fieldComponent) ? { customAttr: { isStorage: 1 } } : {}),
      }));
    const hasInvalidField = fields.some((e) => {
      if (!e.fieldComponent) {
        createMessage.warning(`${e.fieldName}字段类型不能为空`);
        return true;
      }
      return false;
    });
    if (hasInvalidField) return;
    if (fields?.length) {
      allFields.push(...buildFields([{ fields, isMain: o.typeId == 1, tableTitle: o.tableName, tableName: o.table }]));
    }
  }
  if (!allFields?.length) return createMessage.warning('请选择要生成的字段');
  emit('reload', allFields);
  nextTick(() => closeModal());
}
</script>
<template>
  <BasicModal v-bind="$attrs" width="800px" class="kingcmaioa-tem-transform-Modal" @register="registerModal" title="生成字段" @ok="handleSubmit" destroy-on-close>
    <template #insertFooter>
      <a-alert class="float-left mt-[-5px]" message="确定后会清空原字段" type="warning" show-icon />
    </template>
    <a-table class="tem-table-list" v-bind="getTableBindValues" :data-source="list" v-model:expanded-row-keys="expandedRowKeys">
      <template #expandedRowRender="{ record }">
        <a-table :data-source="record.fields" v-bind="getChildTableBindValues">
          <template #headerCell="{ column }">
            <template v-if="column.key == 'checkbox'">
              <a-checkbox v-model:checked="record.checkAll" :indeterminate="record.indeterminate" @change="onCheckAllChange(record)" />
            </template>
          </template>
          <template #bodyCell="{ column, record: childRecord }">
            <template v-if="column.key == 'checkbox'">
              <a-checkbox v-model:checked="childRecord.checked" @change="onCheckedChange(record)" />
            </template>
            <template v-if="column.key === 'fieldTitle'">
              <kingcmaioa-input v-model:value="childRecord.fieldTitle" placeholder="请输入" allow-clear :maxlength="100" />
            </template>
            <template v-if="column.key === 'kingcmaioaKey'">
              <kingcmaioa-select
                v-model:value="childRecord.fieldComponent"
                :options="getItemKingcmaioaKeyOptions(childRecord.fieldDbType, record.typeId)"
                show-search
                allow-clear />
            </template>
          </template>
        </a-table>
      </template>
      <template #bodyCell="{ column, record }">
        <template v-if="column.key === 'typeId'">
          <a-tag :color="record.typeId == '1' ? 'processing' : 'warning'">{{ record.typeId == '1' ? '主表' : '从表' }}</a-tag>
        </template>
      </template>
    </a-table>
  </BasicModal>
</template>
<style lang="scss">
.kingcmaioa-tem-transform-Modal {
  .scrollbar {
    padding: 0 !important;
  }

  .tem-table-list {
    min-height: 400px;
  }
}
</style>
