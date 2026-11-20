<script lang="ts" setup>
import type { BasicColumn } from '@kingcmaioa/ui/vxeTable';

import { computed, reactive, ref, toRefs, unref } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { MonacoEditor } from '@kingcmaioa/ui';
import { useModal } from '@kingcmaioa/ui/modal';
import { BasicPopup, usePopupInner } from '@kingcmaioa/ui/popup';
import { BasicVxeTable, useVxeTable } from '@kingcmaioa/ui/vxeTable';
import { buildBitUUID } from '@kingcmaioa/utils';

import { cloneDeep, omit } from 'lodash-es';

import { getDatasetInfo, getPreviewRes, save } from '#/api/systemData/dataset';
import { getVariateSelector } from '#/api/systemData/variate';
import { $t } from '#/locales';

import ApiBaseInfo from './components/ApiBaseInfo.vue';
import DataEchoModal from './components/DataEchoModal.vue';
import FieldTable from './components/Field/Field.vue';
import FieldsConfigModal from './components/FieldsConfigModal.vue';
import InputParameter from './components/InputParameter.vue';
import InputParameterModal from './components/InputParameterModal.vue';
import MockJsModal from './components/MockJsModal.vue';
import SqlBaseInfo from './components/SqlBaseInfo.vue';
import SqlConfig from './components/SqlConfig.vue';
import SqlTable from './components/SqlTable.vue';
import { defaultDataExceptionJson, defaultDataJsJson, defaultFieldJson, defaultJson, handleValidateApiInfo, sysVariableList } from './helper';

interface State {
  activeStep: number;
  dbOptions: any[];
  dataForm: any;
  dataConfigJson: any;
  dataEchoJson: any;
  dataJsJson: any;
  dataExceptionJson: any;
  fieldJson: any;
  parameterJson: any[];
  variateJson: any[];
  fieldJsonTableKey: number;
  fieldTreeData: any[];
}

const emit = defineEmits(['register', 'reload']);
const state = reactive<State>({
  activeStep: 0,
  dbOptions: [],
  dataForm: {
    fullName: '',
    enCode: '',
    category: '',
    type: null,
    hasPage: 0,
    sortCode: 0,
    enabledMark: 1,
    description: '',
  },
  dataConfigJson: defaultJson,
  dataEchoJson: defaultJson,
  dataJsJson: '',
  dataExceptionJson: '',
  fieldJson: defaultFieldJson,
  variateJson: [],
  parameterJson: [],
  fieldJsonTableKey: 0,
  fieldTreeData: [],
});
const { activeStep, dataForm, dataConfigJson, dataJsJson, dataExceptionJson, fieldJson, fieldJsonTableKey, variateJson } = toRefs(state);
const { createMessage } = useMessage();
const [registerPopup, { closePopup, changeLoading, changeOkLoading }] = usePopupInner(init);
const [registerMockJs, { openModal: openMockJsModal }] = useModal();
const [registerInputParameter, { openModal: openInputParameterModal }] = useModal();
const [registerFieldsConfig, { openModal: openFieldsConfigModal }] = useModal();
const [registerDataEcho, { openModal: openDataEchoModal }] = useModal();
const sqlBaseInfoRef = ref(null);
const [registerFieldJsonTable] = useVxeTable({
  pagination: false,
  showTableSetting: false,
  immediate: false,
  showIndexColumn: false,
  isTreeTable: true,
});
const [registerVariateJsonTable] = useVxeTable({
  pagination: false,
  showTableSetting: false,
  immediate: false,
  showIndexColumn: false,
});
const defaultPageParams = [
  { id: 'currentPage', field: 'currentPage', dataType: 'int', defaultValue: '1', description: '分页-页码', required: 1, isSystem: 1 },
  { id: 'pageSize', field: 'pageSize', dataType: 'int', defaultValue: '20', description: '分页-每页条数', required: 1, isSystem: 1 },
];
const columns: BasicColumn[] = [
  { title: '变量名', dataIndex: 'field', key: 'field', minWidth: 150 },
  { title: '描述', dataIndex: 'fieldName', key: 'fieldName', minWidth: 150 },
];
const dataMark: BasicColumn = { title: '设为返回字段', dataIndex: 'dataMark', key: 'dataMark', width: 100, slots: { default: 'dataMark' } };
const totalMark: BasicColumn = { title: '设为总数字段', dataIndex: 'totalMark', key: 'totalMark', width: 100, slots: { default: 'totalMark' } };
const action: BasicColumn = { title: '', dataIndex: 'action', key: 'action', width: 50, slots: { default: 'action' } };
const variateJsonColumns: BasicColumn[] = [
  { title: '变量名', dataIndex: 'fullName', minWidth: 200, slots: { default: 'fullName' } },
  { title: '参数值', dataIndex: 'value', minWidth: 260 },
  { title: '映射字段', dataIndex: 'field', minWidth: 200, slots: { default: 'field' } },
  action,
];

const getStepList = computed(() => {
  if (state.dataForm.type == 1) return ['基础配置', '返回结果', '数据处理'];
  if (state.dataForm.type == 2) return ['基础配置', '返回结果', '异常验证', '数据处理'];
  return [];
});
const getSqlTableBindValues = computed(() => ({
  sqlData: state.dataConfigJson.sqlData,
  onSelect: handleTableSelect,
}));
const getSqlBaseInfoBindValues = computed(() => ({
  sqlData: state.dataConfigJson.sqlData,
  showSqlTitleTip: true,
  sysVariableList: [...sysVariableList, ...(state.dataForm.hasPage ? [{ id: '@keyword', fullName: '关键词搜索' }] : [])],
}));
const getSqlInputParameterBindValues = computed(() => ({
  list: state.parameterJson,
  addBtnContent: '获取参数',
  addBtnIcon: 'icon-ym icon-ym-Refresh',
  dataForm: state.dataForm,
  showHasPage: state.dataForm.returnType == 1,
  onAddParameter: handleSqlAddParameter,
  onHasPageChange: handleHasPageChange,
  onOpenDataEcho: handleOpenDataEcho,
}));
const getSqlConfigBindValues = computed(() => ({
  sqlData: state.dataConfigJson.sqlData,
  parameterJson: state.parameterJson,
  dataForm: state.dataForm,
  showHasPage: state.dataForm.returnType == 1,
  onHasPageChange: handleHasPageChange,
  onAddParameter: handleSqlAddParameter,
  onOpenDataEcho: handleOpenDataEcho,
}));
const getApiBaseInfoBindValues = computed(() => ({
  apiData: state.dataConfigJson.apiData,
  parameterJson: state.parameterJson,
  showVariateOut: !!state.dataForm.variateOut,
  fieldTreeData: state.fieldTreeData,
  showPageParameter: !!state.dataForm.hasPage,
}));
const getApiInputParameterBindValues = computed(() => ({
  list: state.parameterJson,
  addBtnContent: '新建参数',
  showDeleteBtn: true,
  dataForm: state.dataForm,
  showHasPage: state.dataForm.returnType == 1,
  onAddParameter: handleApiAddParameter,
  onHasPageChange: handleHasPageChange,
  onOpenDataEcho: handleOpenDataEcho,
}));
const getFieldJsonColumns = computed(() =>
  state.dataForm.type === 1 ? [...columns, action] : [...columns, dataMark, ...(state.dataForm.returnType === 1 ? [totalMark] : []), action],
);

async function init(data) {
  state.activeStep = 0;
  if (data.id) {
    state.dataForm.id = data.id;
    changeLoading(true);
    getDatasetInfo(state.dataForm.id).then((res) => {
      state.dataForm = res.data;
      state.dataConfigJson = res.data.dataConfigJson ? JSON.parse(res.data.dataConfigJson) : cloneDeep(defaultJson);
      state.dataEchoJson = res.data.dataEchoJson ? JSON.parse(res.data.dataEchoJson) : cloneDeep(defaultJson);
      state.fieldJson = res.data.fieldJson ? JSON.parse(res.data.fieldJson) : cloneDeep(defaultFieldJson);
      state.variateJson = res.data.variateJson ? JSON.parse(res.data.variateJson) : [];
      state.parameterJson = res.data.parameterJson ? JSON.parse(res.data.parameterJson) : [];
      state.dataJsJson = res.data.dataJsJson;
      state.dataExceptionJson = res.data.dataExceptionJson;
      if (!state.dataConfigJson.sqlData.dbLinkId) state.dataConfigJson.sqlData.dbLinkId = '0';
      state.dataExceptionJson = res.data.dataExceptionJson;
      if (state.dataConfigJson.apiData.bodyType == 1 || state.dataConfigJson.apiData.bodyType == 2) {
        state.dataConfigJson.apiData.body = state.dataConfigJson.apiData.body ? JSON.parse(state.dataConfigJson.apiData.body) : [];
      }
      state.dataForm.type == 2 && getVariateData();
      changeLoading(false);
    });
  } else {
    resetData();
  }
}
function getQuery() {
  return {
    ...omit(state.dataForm, ['fields']),
    id: state.dataForm.id,
    dataConfigJson: JSON.stringify(state.dataConfigJson),
    dataEchoJson: JSON.stringify(state.dataEchoJson),
    dataJsJson: state.dataJsJson,
    dataExceptionJson: state.dataExceptionJson,
    fieldJson: JSON.stringify(state.fieldJson),
    variateJson: JSON.stringify(state.variateJson),
    parameterJson: JSON.stringify(state.parameterJson),
  };
}
async function handleSubmit() {
  // 静态数据校验
  if (!state.dataConfigJson.staticData && state.dataForm.type == 3) return createMessage.error('请输入静态数据');
  changeOkLoading(true);
  if (state.dataConfigJson.apiData.bodyType == 1 || state.dataConfigJson.apiData.bodyType == 2) {
    state.dataConfigJson.apiData.body = JSON.stringify(state.dataConfigJson.apiData.body);
  }
  save(getQuery())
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
function handlePrev() {
  state.activeStep -= 1;
}
async function handleNext() {
  const type = state.dataForm.type;
  // SQL语句
  if (type === 1) {
    if (state.activeStep === 0) {
      if (state.dataConfigJson.sqlData.sqlType == 1 && !state.dataConfigJson?.sqlData.sql) return createMessage.warning('请输入SQL查询语句');
      if (state.dataConfigJson.sqlData.sqlType == 2 && !state.dataConfigJson?.sqlData?.configSql?.length) return createMessage.error('请配置数据库表');
      handleNextFun();
    } else if (state.activeStep === 1) {
      handleValidatevariateJson();
    } else {
      handleNextFun();
    }
  }
  // API操作
  if (type === 2) {
    if (state.activeStep === 0) {
      handleValidate();
    } else if (state.activeStep === 1) {
      handleValidatevariateJson();
    } else {
      handleNextFun();
    }
  }
  if (type === 3) handleNextFun();
}
function handleNextFun() {
  state.activeStep += 1;
  const type = state.dataForm.type;
  // SQL语句
  if (type === 1) {
    if (state.activeStep == 1 && state.dataConfigJson.sqlData.sqlType == 1) handleSqlAddParameter();
    if (getIsLastStep()) setDataJsJson();
  }
  // API操作
  if (type === 2) {
    if (getIsLastStep()) setDataJsJson();
    if (state.activeStep === unref(getStepList).length - 2) setDataExceptionJson();
  }
}
function setDataJsJson() {
  if (!state.dataJsJson) state.dataJsJson = defaultDataJsJson;
}
function setDataExceptionJson() {
  if (!state.dataExceptionJson) state.dataExceptionJson = defaultDataExceptionJson;
}
function handleValidatevariateJson() {
  const fullNameSet = new Set();
  for (const element of state.variateJson) {
    if (!element.fullName) return createMessage.warning('变量名不能为空');
    if (!element.field) return createMessage.warning('请选择映射字段');
    if (fullNameSet.has(element.fullName)) return createMessage.warning('变量名不可重复');
    fullNameSet.add(element.fullName);
  }
  handleNextFun();
}
function handleSqlAddParameter() {
  let text = state.dataConfigJson?.sqlData?.sql;
  if (state.dataConfigJson.sqlData.sqlType == 1 && !text) return createMessage.warning('请先填写sql语句');
  if (state.dataConfigJson.sqlData.sqlType == 2) {
    if (!state.dataConfigJson?.sqlData?.configSql?.length) return createMessage.error('请配置数据库表');
    text = JSON.stringify(state.dataConfigJson.sqlData.configSql);
  }
  const regex = /\$\{([a-z_]\w*)\}/gi;
  const seen = new Set();
  const results = [...text.matchAll(regex)].map((match) => match[1]).filter((o) => !seen.has(o) && seen.add(o));
  state.parameterJson = state.parameterJson.filter((o) => results.includes(o.field) || o.isSystem);
  results.forEach((o) => {
    if (!state.parameterJson.some((item) => item.field === o)) {
      state.parameterJson.push({ id: buildBitUUID(), field: o, dataType: 'varchar', defaultValue: '', description: '', required: 0 });
    }
  });
}
function handleApiAddParameter() {
  state.parameterJson.push({ id: buildBitUUID(), field: '', dataType: 'varchar', defaultValue: '', description: '', required: 0 });
}
function handleValidate() {
  try {
    if (!state.dataConfigJson.apiData.url) return createMessage.warning('请输入接口路径');
    handleValidateApiInfo(state.dataConfigJson.apiData);
    handleNextFun();
  } catch (error: any) {
    createMessage.warning(error?.message);
  }
}
function resetData() {
  state.activeStep = 0;
  state.dataForm = {
    fullName: '',
    enCode: '',
    category: '',
    type: null,
    hasPage: 0,
    action: '1',
    sortCode: 0,
    enabledMark: 1,
    description: '',
  };
  state.fieldJson = cloneDeep(defaultFieldJson);
  state.variateJson = [];
  state.parameterJson = [];
  state.dataConfigJson = cloneDeep(defaultJson);
  state.dataEchoJson = cloneDeep(defaultJson);
  state.dataConfigJson.sqlData.dbLinkId = '0';
  state.dataJsJson = cloneDeep(defaultDataJsJson);
  state.dataExceptionJson = cloneDeep(defaultDataExceptionJson);
}
function getShowCodeBox() {
  if (state.dataForm.type == 1 && state.activeStep == 2) return true;
  if (state.dataForm.type == 2 && [2, 3].includes(state.activeStep)) return true;
  return false;
}
function getIsLastStep() {
  return !!(state.activeStep === unref(getStepList).length - 1);
}
function handleTableSelect(data) {
  (sqlBaseInfoRef.value as any)?.handelInsertSql(data);
}
function handleHasPageChange(val) {
  if (val) {
    state.parameterJson.unshift(...defaultPageParams);
  } else {
    state.parameterJson = state.parameterJson.filter((o) => !o.isSystem);
  }
}
function handleOpenParamer() {
  if (state.parameterJson?.length) {
    openInputParameterModal(true, { list: state.parameterJson });
  } else {
    handleInputParameterConfirm();
  }
}
function handleInputParameterConfirm(data = []) {
  const query = {
    ...getQuery(),
    parameterJson: JSON.stringify(data),
  };
  getPreviewRes(query)
    .then((res) => {
      state.fieldJson = res.data || cloneDeep(defaultFieldJson);
    })
    .catch(() => {
      state.fieldJson = cloneDeep(defaultFieldJson);
    })
    .finally(() => {
      state.fieldJsonTableKey = Date.now();
    });
}
function handleOpenFieldsConfig() {
  openFieldsConfigModal(true, { list: state.fieldJson.fields });
}
function onDataMarkChange(record) {
  if (record.dataMark) updateFormatFields(record.id, 'dataMark');
  state.fieldJson.dataKey = record.dataMark ? getParentKeys(state.fieldJson.formatFields, record.id) : '';
  state.fieldJson.fields = record.dataMark ? record.children || [] : [];
}
function onTotalMarkChange(record) {
  updateFormatFields(record.id, 'totalMark');
  state.fieldJson.totalKey = record.totalMark ? getParentKeys(state.fieldJson.formatFields, record.id) : '';
}
function updateFormatFields(id, key) {
  const loop = (list) => {
    for (const e of list) {
      if (e.id != id) e[key] = false;
      if (e.children && Array.isArray(e.children)) loop(e.children);
    }
  };
  loop(state.fieldJson.formatFields);
}
function getParentKeys(list, targetId) {
  const loop = (node, path) => {
    const currentPath = [...path, node.field];
    if (node.id === targetId) return currentPath.join(',');
    if (node.children) {
      for (const child of node.children) {
        const result = loop(child, currentPath);
        if (result) return result;
      }
    }
    return null;
  };
  for (const root of list) {
    const result = loop(root, []);
    if (result) return result;
  }
  return null;
}
function handleFieldsConfigConfirm(data) {
  state.fieldJson.fields = data;
}
function handleOpenDataEcho() {
  openDataEchoModal(true, {
    dataEchoJson: state.dataEchoJson,
    type: state.dataForm.type,
    parameterJson: state.parameterJson,
    fieldTreeData: state.fieldTreeData,
  });
}
function handleDataEchoConfirm(data) {
  state.dataEchoJson = data;
}
function handleVariateJson() {
  state.variateJson.push({ id: buildBitUUID(), fullName: '', value: '', field: '' });
}
function handleDelVariateJson(index) {
  state.variateJson.splice(index, 1);
}
function handleOpenMockJsModal() {
  openMockJsModal(true, {});
}
function handleMockJsConfirm(data) {
  state.dataConfigJson.staticData = JSON.stringify(data, null, 4);
}
function getVariateData() {
  getVariateSelector().then((res) => (state.fieldTreeData = res.data));
}
</script>
<template>
  <BasicPopup
    class="full-popup kingcmaioa-data-set-popup"
    v-bind="$attrs"
    :continue-loading="activeStep < getStepList.length - 1"
    @register="registerPopup"
    @ok="handleSubmit"
    title="静态配置"
    destroy-on-close
    show-ok-btn>
    <template #title v-if="dataForm.type != 3">
      <div class="steps ml-[10px]">
        <a-steps v-model:current="activeStep" type="navigation" size="small">
          <a-step v-for="item in getStepList" :key="item" :title="item" disabled />
        </a-steps>
      </div>
    </template>
    <template #insertToolbar v-if="dataForm.type != 3">
      <a-space :size="10">
        <a-button @click="handlePrev" :disabled="activeStep <= 0">{{ $t('common.prev') }}</a-button>
        <a-button @click="handleNext" :disabled="activeStep >= getStepList.length - 1">{{ $t('common.next') }} </a-button>
      </a-space>
    </template>
    <!-- SQL语句基础信息 -->
    <div class="kingcmaioa-data-set-contain sql-contain" v-if="dataForm.type === 1 && activeStep === 0">
      <a-radio-group v-model:value="dataConfigJson.sqlData.sqlType">
        <a-radio-button :value="1">SQL语句</a-radio-button>
        <a-radio-button :value="2">配置式</a-radio-button>
      </a-radio-group>
      <div class="sql-contain-info">
        <!-- SQL -->
        <div class="sql-contain" v-if="dataConfigJson.sqlData.sqlType == 1">
          <SqlTable v-bind="getSqlTableBindValues" />
          <div class="middle-contain">
            <SqlBaseInfo v-bind="getSqlBaseInfoBindValues" ref="sqlBaseInfoRef" />
            <InputParameter v-bind="getSqlInputParameterBindValues" />
          </div>
        </div>
        <!-- 配置式 -->
        <SqlConfig v-bind="getSqlConfigBindValues" v-if="dataConfigJson.sqlData.sqlType == 2" />
      </div>
    </div>
    <!-- api操作基础信息 -->
    <div class="kingcmaioa-data-set-contain api-contain" v-if="dataForm.type === 2 && activeStep === 0">
      <ApiBaseInfo v-bind="getApiBaseInfoBindValues" />
      <InputParameter v-bind="getApiInputParameterBindValues" />
    </div>
    <!-- SQL/API 返回结果 -->
    <div class="kingcmaioa-data-set-contain" v-if="[1, 2].includes(dataForm.type) && activeStep === 1">
      <div class="field-json-header">
        <span>返回结果</span>
        <a-button type="link" pre-icon="icon-ym icon-ym-Refresh" @click="handleOpenParamer"> 获取返回结果 </a-button>
      </div>
      <BasicVxeTable
        @register="registerFieldJsonTable"
        empty-description="请“获取返回结果”，对结果配置"
        :data-source="fieldJson.formatFields"
        :columns="getFieldJsonColumns"
        :key="fieldJsonTableKey">
        <template #dataMark="{ record }">
          <a-checkbox v-model:checked="record.dataMark" :disabled="!!record.totalMark" @change="onDataMarkChange(record)" />
        </template>
        <template #totalMark="{ record }">
          <a-checkbox v-model:checked="record.totalMark" :disabled="!!record.dataMark" @change="onTotalMarkChange(record)" />
        </template>
        <template #action="{ record }">
          <a-button v-if="record.dataMark" class="action-btn" size="small" type="link" @click="handleOpenFieldsConfig()">配置</a-button>
        </template>
      </BasicVxeTable>
      <template v-if="dataForm.returnType == 2 && !!dataForm.variateOut">
        <div class="field-json-header pt-[10px]">
          <span>服务出参</span>
          <a-button type="link" pre-icon="icon-ym icon-ym-btn-add" @click="handleVariateJson"> 新建出参 </a-button>
        </div>
        <BasicVxeTable @register="registerVariateJsonTable" :data-source="variateJson" :columns="variateJsonColumns">
          <template #fullName="{ record }">
            <kingcmaioa-input v-model:value="record.fullName" placeholder="请输入" />
          </template>
          <template #field="{ record }">
            <kingcmaioa-select v-model:value="record.field" placeholder="请选择" :options="fieldJson.fields" :field-names="{ label: 'field', value: 'field' }" />
          </template>
          <template #action="{ index }">
            <a-button class="action-btn" type="link" color="error" @click="handleDelVariateJson(index)" size="small">删除</a-button>
          </template>
        </BasicVxeTable>
      </template>
    </div>
    <!-- api\sql数据处理 -->
    <div class="code-contain" v-if="getShowCodeBox()">
      <div class="code-box">
        <MonacoEditor class="h-full" v-model="dataJsJson" language="javascript" v-if="getIsLastStep()" />
        <MonacoEditor class="h-full" v-model="dataExceptionJson" language="javascript" v-else />
      </div>
      <div class="jsTips">
        <p>1、支持JavaScript的脚本</p>
        <p>2、小程序不支持在线JS脚本</p>
      </div>
    </div>
    <!-- 静态数据数据处理 -->
    <div class="kingcmaioa-data-set-contain static-contain" v-if="dataForm.type == 3 && activeStep === 0">
      <a-button type="link" pre-icon="icon-ym icon-ym-btn-add" class="w-[150px]" @click="handleOpenMockJsModal">通过Mock.js生成</a-button>
      <div class="static-contain-bottom">
        <MonacoEditor class="middle-contain" v-model="dataConfigJson.staticData" language="json" />
        <FieldTable class="static-contain-right" :list="fieldJson.fields" />
      </div>
    </div>
    <MockJsModal @register="registerMockJs" @confirm="handleMockJsConfirm" />
    <InputParameterModal @register="registerInputParameter" @confirm="handleInputParameterConfirm" />
    <FieldsConfigModal @register="registerFieldsConfig" @confirm="handleFieldsConfigConfirm" />
    <DataEchoModal @register="registerDataEcho" @confirm="handleDataEchoConfirm" />
  </BasicPopup>
</template>
<style lang="scss" scoped>
.kingcmaioa-data-set-popup {
  .steps {
    overflow: auto;

    .ant-steps-item {
      width: 150px;
    }
  }

  .kingcmaioa-data-set-contain {
    display: flex;
    flex-direction: column;
    height: 100%;
    padding: 10px;
    overflow: hidden;
  }

  .sql-contain {
    .sql-contain-info {
      flex: 1;
      margin-top: 10px;
      overflow: hidden;
      border: 1px solid var(--border-color-base);
      border-radius: 4px;

      .sql-contain {
        display: flex;
        justify-content: space-between;
        width: 100%;
        height: 100%;
        padding: 10px;
      }

      .middle-contain {
        display: flex;
        flex: 1;
        flex-direction: column;
        height: 100% !important;
        overflow: hidden;
        border: 1px solid var(--border-color-base);
        border-radius: 4px;
      }
    }
  }

  .api-contain {
    padding: 10px;

    :deep(.kingcmaioa-api-base-info-contain .tabs-contain) {
      border-radius: 5px 5px 0 0;
    }

    :deep(.kingcmaioa-input-parameter-contain) {
      border: 1px solid var(--border-color-base);
      border-top: unset;
      border-radius: 0 0 5px 5px;
    }
  }

  .static-contain {
    .static-contain-bottom {
      display: flex;
      height: 100%;
      overflow: hidden;

      .middle-contain {
        flex: 1;
        height: 100% !important;
        overflow: hidden;
        border: 1px solid var(--border-color-base);
        border-radius: 4px;
      }

      .static-contain-right {
        width: 350px;
        margin-bottom: 0;
        margin-left: 10px;
      }
    }
  }

  .code-contain {
    display: flex;
    flex: 1;
    flex-direction: column;
    height: 100%;
    padding: 10px;
    overflow: hidden;

    .code-box {
      flex: 1;
    }

    .jsTips {
      flex-shrink: 0;
      padding: 8px 16px;
      margin-top: 10px;
      background-color: hsl(var(--primary-100));
      border-left: 5px solid var(--primary-color);
      border-radius: 4px;

      p {
        line-height: 24px;
        color: var(--text-color-help-dark);
      }
    }
  }

  .field-json-header {
    display: flex;
    justify-content: space-between;

    span {
      font-weight: bold;
    }
  }
}
</style>
