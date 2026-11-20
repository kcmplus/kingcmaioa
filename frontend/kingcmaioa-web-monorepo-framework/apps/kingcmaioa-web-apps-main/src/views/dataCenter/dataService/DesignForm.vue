<script lang="ts" setup>
import { computed, reactive, ref, toRefs } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { ScrollContainer } from '@kingcmaioa/ui';
import { BasicPopup, usePopupInner } from '@kingcmaioa/ui/popup';
import { buildBitUUID } from '@kingcmaioa/utils';

import { cloneDeep } from '@vben/utils';

import { getDataServiceInfo, save } from '#/api/systemData/dataService';
import { getVariateSelector } from '#/api/systemData/variate';

import ApiBaseInfo from '../dataset/components/ApiBaseInfo.vue';
import InputParameter from '../dataset/components/InputParameter.vue';
import SqlBaseInfo from '../dataset/components/SqlBaseInfo.vue';
import SqlTable from '../dataset/components/SqlTable.vue';
import { defaultJson, sysVariableList } from '../dataset/helper';

interface State {
  dataConfigJson: any;
  parameterJson: any;
  dataForm: any;
  fieldTreeData: any[];
}

const emit = defineEmits(['register', 'reload']);
const state = reactive<State>({
  dataConfigJson: defaultJson,
  parameterJson: [],
  dataForm: {},
  fieldTreeData: [],
});
const { dataForm } = toRefs(state);
const { createMessage } = useMessage();
const [registerPopup, { closePopup, changeLoading, changeOkLoading }] = usePopupInner(init);
const sqlBaseInfoRef = ref(null);

const getTitle = computed(() => (state.dataForm.type == 1 ? 'SQL配置 ' : 'API配置'));
const getSqlTableBindValues = computed(() => ({
  sqlData: state.dataConfigJson.sqlData,
  onSelect: handleTableSelect,
}));
const getSqlBaseInfoBindValues = computed(() => ({
  sqlData: state.dataConfigJson.sqlData,
  sqlTitle: state.dataForm.action == 1 ? 'INSERT语句' : state.dataForm.action == 2 ? 'UPDATE语句' : 'DELETE语句',
  sysVariableList,
}));
const getSqlInputParameterBindValues = computed(() => ({
  list: state.parameterJson,
  addBtnContent: '获取参数',
  addBtnIcon: 'icon-ym icon-ym-Refresh',
  onAddParameter: handleSqlAddParameter,
}));
const getApiBaseInfoBindValues = computed(() => ({
  apiData: state.dataConfigJson.apiData,
  parameterJson: state.parameterJson,
  fieldTreeData: state.fieldTreeData,
}));
const getApiInputParameterBindValues = computed(() => ({
  list: state.parameterJson,
  addBtnContent: '新建参数',
  showDeleteBtn: true,
  onAddParameter: handleApiAddParameter,
}));

function init(data) {
  if (data.id) {
    changeLoading(true);
    getDataServiceInfo(data.id).then((res) => {
      state.dataForm = res.data;
      state.dataConfigJson = res?.data?.dataConfigJson ? JSON.parse(res.data.dataConfigJson) : cloneDeep(defaultJson);
      state.parameterJson = res.data.parameterJson ? JSON.parse(res.data.parameterJson) : [];
      if (state.dataConfigJson?.apiData?.bodyType == 1 || state.dataConfigJson?.apiData?.bodyType == 2) {
        state.dataConfigJson.apiData.body = state.dataConfigJson.apiData.body ? JSON.parse(state.dataConfigJson.apiData.body) : [];
      }
      state.dataForm.type == 2 && getVariateData();
      changeLoading(false);
    });
  } else {
    resetData();
  }
}
function getVariateData() {
  getVariateSelector().then((res) => (state.fieldTreeData = res.data));
}
function resetData() {
  state.dataForm = {};
  state.parameterJson = [];
  state.dataConfigJson = cloneDeep(defaultJson);
}
function handleTableSelect(data) {
  (sqlBaseInfoRef.value as any)?.handelInsertSql(data);
}
function handleSqlAddParameter() {
  const sql = state.dataConfigJson.sqlData.sql;
  if (!sql) return createMessage.warning('请先填写sql语句');
  const regex = /\$\{([a-z_]\w*)\}/gi;
  const seen = new Set();
  const results = [...sql.matchAll(regex)].map((match) => match[1]).filter((o) => !seen.has(o) && seen.add(o));
  state.parameterJson = state.parameterJson.filter((o) => results.includes(o.field));
  results.forEach((o) => {
    if (!state.parameterJson.some((item) => item.field === o)) {
      state.parameterJson.push({ id: buildBitUUID(), field: o, dataType: 'varchar', defaultValue: '', description: '', required: 0 });
    }
  });
}
function handleApiAddParameter() {
  state.parameterJson.push({ id: buildBitUUID(), field: '', dataType: 'varchar', defaultValue: '', description: '', required: 0 });
}
function handleSubmit() {
  if (state.dataForm.type == 1) handleSqlAddParameter();
  if (state.dataForm.type == 1 && !state.dataConfigJson?.sqlData?.sql) return createMessage.warning('请输入SQL查询语句');
  if (state.dataForm.type == 2 && !state.dataConfigJson?.apiData?.url) return createMessage.warning('接口地址不能为空');
  const apiData = state.dataConfigJson.apiData;
  const headerList = apiData.header || [];
  const queryList = apiData.query || [];
  for (const element of headerList) {
    if (!element.field) return createMessage.warning('参数名称不能为空');
  }
  for (const element of queryList) {
    if (!element.field) return createMessage.warning('参数名称不能为空');
  }
  if ((apiData.bodyType === 1 || apiData.bodyType === 2) && Array.isArray(apiData.body) && apiData.body?.length) {
    for (let i = 0; i < apiData.body.length; i++) {
      if (!apiData.body[i].field) return createMessage.warning('参数名称不能为空');
    }
  }
  for (let i = 0; i < state.parameterJson.length; i++) {
    const item = state.parameterJson[i];
    if (!item.field) return createMessage.warning('参数名称不能为空');
    if (item.required && !item.defaultValue) return createMessage.warning(`参数${item.field}的默认值不能为空`);
  }
  if (state.dataConfigJson?.apiData?.bodyType == 1 || state.dataConfigJson?.apiData?.bodyType == 2) {
    state.dataConfigJson.apiData.body = JSON.stringify(state.dataConfigJson.apiData.body);
  }
  const query = {
    ...state.dataForm,
    dataConfigJson: JSON.stringify(state.dataConfigJson),
    parameterJson: JSON.stringify(state.parameterJson),
  };
  changeOkLoading(true);
  save(query)
    .then((res) => {
      createMessage.success(res.msg);
      closePopup();
      changeOkLoading(false);
      emit('reload');
    })
    .catch(() => {
      changeOkLoading(false);
    });
}
</script>
<template>
  <BasicPopup
    class="full-popup kingcmaioa-data-service-popup"
    v-bind="$attrs"
    :title="getTitle"
    @register="registerPopup"
    @ok="handleSubmit"
    destroy-on-close
    show-ok-btn>
    <div class="sql-contain" v-if="dataForm.type == 1">
      <SqlTable v-bind="getSqlTableBindValues" />
      <div class="middle-contain">
        <SqlBaseInfo v-bind="getSqlBaseInfoBindValues" ref="sqlBaseInfoRef" />
        <InputParameter v-bind="getSqlInputParameterBindValues" />
      </div>
    </div>
    <ScrollContainer v-if="dataForm.type == 2">
      <div class="api-contain">
        <ApiBaseInfo v-bind="getApiBaseInfoBindValues" />
        <InputParameter v-bind="getApiInputParameterBindValues" />
      </div>
    </ScrollContainer>
  </BasicPopup>
</template>
<style lang="scss" scoped>
.kingcmaioa-data-service-popup {
  .sql-contain {
    display: flex;
    flex: 1;
    justify-content: space-between;
    height: 100%;
    padding: 10px;
    overflow: hidden;

    .middle-contain {
      display: flex;
      flex: 1;
      flex-direction: column;
      height: 100% !important;
      overflow: hidden;
      border: 1px solid var(--border-color-base);
      border-radius: 4px;

      :deep(.kingcmaioa-input-parameter-contain) {
        border-top: 1px solid var(--border-color-base);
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
}
</style>
