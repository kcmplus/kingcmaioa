<script lang="ts" setup>
import { computed, nextTick, reactive, toRefs } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { BasicModal, useModal, useModalInner } from '@kingcmaioa/ui/modal';
import { buildUUID } from '@kingcmaioa/utils';

import { cloneDeep } from 'lodash-es';
import Sortablejs from 'sortablejs';

import { getDatasetRes } from '#/api/systemData/dataset';
import { ExtraConfigModal } from '#/components/CommonModal';
import { useBaseStore } from '#/store';

const emit = defineEmits(['register', 'confirm']);

interface State {
  queryList: any[];
  list: any[];
  fieldOptions: any[];
  activeIndex: number;
  activeKey: String;
  sheetList: any[];
  sheetIndex: number;
}

const state = reactive<State>({
  queryList: [],
  list: [],
  fieldOptions: [],
  activeIndex: 0,
  activeKey: '',
  sheetList: [],
  sheetIndex: 0,
});

const { queryList, fieldOptions, activeKey } = toRefs(state);
const [registerModal, { closeModal }] = useModalInner(init);
const [registerExtraConfigModal, { openModal: openExtraConfigModal }] = useModal();
const { createMessage } = useMessage();
const baseStore = useBaseStore();

const canSetAttrs = ['select', 'date', 'time', 'organizeSelect', 'userSelect', 'posSelect'];
const multipleList = ['select', 'roleSelect', 'userSelect', 'usersSelect', 'organizeSelect', 'posSelect', 'groupSelect'];
const columns = [
  { title: '拖动', dataIndex: 'drag', key: 'drag', align: 'center', width: 50 },
  { title: '字段', dataIndex: 'vModel', key: 'vModel', width: 200 },
  { title: '列名', dataIndex: 'label', key: 'label', width: 200 },
  { title: '输入类型', dataIndex: 'type', key: 'type', width: 200 },
  { title: '条件类型', dataIndex: 'searchType', key: 'searchType', width: 200 },
  { title: '默认值类型', dataIndex: 'sourceType', key: 'sourceType', width: 100 },
  { title: '默认值', dataIndex: 'value', key: 'value', width: 200 },
  { title: '是否多选', dataIndex: 'searchMultiple', key: 'searchMultiple', width: 100, align: 'center' },
  { title: '操作', dataIndex: 'action', key: 'action', width: 50, align: 'center' },
];
const searchTypeOptions = [
  { id: 1, fullName: '等于查询' },
  { id: 2, fullName: '模糊查询' },
  { id: 3, fullName: '范围查询' },
];
const typeList = [
  { id: 'input', fullName: '单行输入' },
  { id: 'inputNumber', fullName: '数字输入' },
  { id: 'select', fullName: '下拉选择' },
  { id: 'date', fullName: '日期选择' },
  { id: 'time', fullName: '时间选择' },
  { id: 'organizeSelect', fullName: '组织选择' },
  { id: 'roleSelect', fullName: '角色选择' },
  { id: 'posSelect', fullName: '岗位选择' },
  { id: 'groupSelect', fullName: '分组选择' },
  { id: 'userSelect', fullName: '用户选择' },
];
const sourceTypeOptions = [
  { id: 2, fullName: '自定义' },
  { id: 4, fullName: '系统变量' },
];

const getSearchType = (type) => {
  // 等于-1  模糊-2  范围-3
  const fuzzyList = ['input'];
  const RangeList = ['time', 'date', 'inputNumber', 'calculate', 'rate', 'slider'];
  if (RangeList.includes(type)) return 3;
  if (fuzzyList.includes(type)) return 2;
  return 1;
};
const getSearchMultiple = (type) => {
  const searchMultipleList = ['select', 'roleSelect', 'userSelect', 'usersSelect', 'organizeSelect', 'posSelect', 'groupSelect'];
  return searchMultipleList.includes(type);
};
const getDefaultValue = (item) => {
  const type = item.type;
  const list = ['areaSelect', 'time', 'date', 'inputNumber', 'calculate'];
  return list.includes(type) || item.multiple ? [] : undefined;
};

const getParameterColumns = computed(() => columns.map((o) => ({ ...o, customCell: () => ({ class: 'align-top' }) })));

function init(data: any) {
  state.queryList = getQueryList(data);
  state.activeKey = state.queryList[0].sheet;
  state.fieldOptions = cloneDeep(data.dataSetList ?? []);
  state.sheetIndex = 0;
  nextTick(() => {
    initSortable();
  });
}
function onChange(id) {
  state.sheetIndex = state.queryList.findIndex((item) => item.sheet === id);
  nextTick(() => {
    initSortable();
  });
}
function getOptions(record: any) {
  const config = record.config || {};
  if (config.dataType === 'static') {
    return config.options || [];
  }
  if (config.dataType === 'dictionary' && config.dictionaryType) {
    baseStore.getDicDataSelector(config.dictionaryType).then((res) => {
      config.options = res;
    });
  } else if (config.dataType === 'dynamic' && config.propsUrl) {
    const query = { paramList: config.templateJson || [] };
    getDatasetRes(config.propsUrl, query).then((res) => {
      config.options = Array.isArray(res.data?.list) ? res.data.list : [];
    });
  }
  return config.options;
}
function getSysFieldList(kingcmaioaKey) {
  if (['date'].includes(kingcmaioaKey)) {
    return [
      { id: '@currentTime', fullName: '当前时间' },
      { id: '@pastThreeDays', fullName: '近三天' },
      { id: '@pastWeek', fullName: '近七天' },
      { id: '@pastMonth', fullName: '近一个月' },
      { id: '@pastThreeMonths', fullName: '近三个月' },
      { id: '@pastSixMonths', fullName: '近半年' },
      { id: '@pastYear', fullName: '近一年' },
    ];
  }
  if (['organizeSelect'].includes(kingcmaioaKey)) return [{ id: '@currOrganize', fullName: '当前组织' }];
  if (['posSelect'].includes(kingcmaioaKey)) return [{ id: '@currPosition', fullName: '当前岗位' }];
  if (['userSelect'].includes(kingcmaioaKey)) return [{ id: '@currUser', fullName: '当前用户' }];
  return [];
}
function initSortable() {
  const columnTable: any = document.querySelector(`.columnTable${state.activeKey} .ant-table-tbody`);
  Sortablejs.create(columnTable, {
    handle: '.drag-handler',
    animation: 150,
    easing: 'cubic-bezier(1, 0, 0, 1)',
    onStart: () => {},
    onEnd: ({ newIndex, oldIndex }: any) => {
      const currRow = state.queryList[state.sheetIndex].queryList.splice(oldIndex, 1)[0];
      state.queryList[state.sheetIndex].queryList.splice(newIndex, 0, currRow);
    },
  });
}
function getQueryList(data) {
  const sheetList = data.sheetList.map((item) => ({ sheet: item.id, sheetName: item.fullName, queryList: [] }));
  if (!data.queryList?.length) return sheetList;
  for (const element of sheetList) {
    for (let i = 0; i < data.queryList.length; i++) {
      const el = data.queryList[i];
      if (element.sheet == el.sheet) element.queryList = el.queryList || [];
    }
  }
  return sheetList;
}
function handleAdd() {
  state.queryList[state.sheetIndex].queryList.push({
    id: buildUUID(),
    vModel: '',
    label: '',
    type: 'input',
    searchType: 2,
    sourceType: 2,
    config: {
      dataType: 'static',
      options: [],
      dictionaryType: '',
      propsValue: 'id',
      propsLabel: 'fullName',
      format: 'yyyy-MM-dd',
      precision: 0,
      thousands: false,
    },
  });
}
function onSearchMultipleChange(record, index) {
  if (record.sourceType === 4) return;
  state.queryList[state.sheetIndex].queryList[index].value = getDefaultValue(record);
}
function onTypeChange(val, record, i) {
  const defaultItem: any = {
    id: record.id,
    vModel: record.vModel,
    fullName: record.fullName,
    label: record.label,
    prop: record.prop,
    type: val,
    searchType: getSearchType(val),
    sourceType: 2,
    searchMultiple: getSearchMultiple(val),
    config: {},
  };
  if (val === 'date') defaultItem.config.format = 'yyyy-MM-dd';
  if (val === 'time') defaultItem.config.format = 'HH:mm:ss';
  if (val === 'select') {
    defaultItem.options = [];
    defaultItem.props = { label: 'fullName', value: 'id' };
    defaultItem.config = {
      dataType: 'static',
      propsUrl: '',
      propsName: '',
      dictionaryType: '',
      options: [],
      propsValue: 'id',
      propsLabel: 'fullName',
    };
  }
  if (['organizeSelect', 'posSelect', 'userSelect'].includes(val)) {
    defaultItem.selectRange = '1';
  }
  state.queryList[state.sheetIndex].queryList[i] = cloneDeep(defaultItem);
}
function onSourceTypeChange(record) {
  record.value = record.sourceType == 4 ? getSysFieldList(record.type)[0]?.id : getDefaultValue(record);
}
function getSourceTypeOptions(type) {
  return ['date', 'organizeSelect', 'posSelect', 'userSelect'].includes(type) ? sourceTypeOptions : sourceTypeOptions.filter((o) => o.id != 4);
}
function handleDel(index: number) {
  state.queryList[state.sheetIndex].queryList.splice(index, 1);
}
function openExtraConfig(record: any, index: number) {
  state.activeIndex = index;
  openExtraConfigModal(true, { ...record });
}
function updateRow(data: any) {
  state.queryList[state.sheetIndex].queryList[state.activeIndex] = data;
  if (data.type === 'select') getOptions(data);
}
function handleChangeField(_: any, option: any, record: any, index: number) {
  const { label } = record;
  if (label !== '') {
    return;
  }
  const newRecord = {
    ...record,
    label: option?.fullName ?? '',
  };
  state.queryList[state.sheetIndex].queryList[index] = { ...newRecord };
}
function handleSubmit() {
  const fileNames: any = [];

  for (let index = 0; index < state.queryList.length; index++) {
    const element = state.queryList[index];

    for (let i = 0; i < element.queryList.length; i++) {
      const item = element.queryList[i];
      if (!item.vModel) {
        createMessage.warning(`${element.sheetName}第${i + 1}项的字段不能为空`);
        return;
      }
      if (!item.label) {
        createMessage.warning(`${element.sheetName}第${i + 1}项的列名不能为空`);
        return;
      }

      fileNames.push({ vModel: item.vModel, id: element.sheet });

      const num = fileNames.filter((o) => o.vModel == item.vModel && element.sheet == o.id);

      if (num.length > 1) {
        createMessage.warning(`${element.sheetName}第${i + 1}项的字段重复`);
        return;
      }
    }
  }
  emit('confirm', state.queryList);
  nextTick(() => closeModal());
}
</script>
<template>
  <BasicModal v-bind="$attrs" width="1200px" class="kingcmaioa-parameter-modal" @register="registerModal" title="查询配置" @ok="handleSubmit" destroy-on-close>
    <a-tabs v-model:active-key="activeKey" @change="onChange">
      <a-tab-pane v-for="item in queryList" :key="item.sheet" :tab="item.sheetName">
        <a-table
          :data-source="item.queryList"
          row-key="id"
          :columns="getParameterColumns"
          size="small"
          :pagination="false"
          :class="`columnTable${activeKey}`"
          v-if="item.sheet == activeKey">
          <template #bodyCell="{ column, record, index }">
            <template v-if="column.key === 'drag'">
              <i class="drag-handler icon-ym icon-ym-darg" title="点击拖动"></i>
            </template>
            <template v-if="column.key === 'vModel'">
              <KingcmaioaTreeSelect
                v-model:value="record.vModel"
                placeholder="请选择"
                allow-clear
                last-level
                last-level-key="children"
                :options="fieldOptions"
                :field-names="{ value: 'kingcmaioaId' }"
                class="!w-[200px]"
                @change="(value: any, option: any) => handleChangeField(value, option, record, index)" />
            </template>
            <template v-if="column.key === 'label'">
              <a-input v-model:value="record.label" placeholder="请输入" allow-clear :maxlength="50" />
            </template>
            <template v-if="column.key === 'type'">
              <KingcmaioaSelect
                v-model:value="record.type"
                placeholder="请选择"
                :options="typeList"
                class="!w-[140px]"
                @change="onTypeChange($event, record, index)" />
              <template v-if="canSetAttrs.includes(record.type)">
                <i class="icon-ym icon-ym-shezhi ml-[8px] cursor-pointer leading-[30px]" title="配置" @click="openExtraConfig(record, index)"></i>
              </template>
            </template>
            <template v-if="column.key === 'searchType'">
              <KingcmaioaSelect v-model:value="record.searchType" :options="searchTypeOptions" :disabled="!['input'].includes(record.type)" />
            </template>
            <template v-if="column.key === 'sourceType'">
              <KingcmaioaSelect
                v-model:value="record.sourceType"
                :options="getSourceTypeOptions(record.type)"
                class="!w-[100px]"
                @change="onSourceTypeChange(record)" />
            </template>
            <template v-if="column.key === 'value'">
              <template v-if="record.sourceType === 2">
                <!-- 数字 -->
                <template v-if="record.type === 'inputNumber'">
                  <kingcmaioa-number-range v-model:value="record.value" class="!w-[180px]" />
                </template>
                <!-- 日期 -->
                <template v-else-if="record.type === 'date'">
                  <kingcmaioa-date-range v-model:value="record.value" :format="record.config.format || 'YYYY-MM-DD HH:mm:ss'" class="!w-[180px]" />
                </template>
                <!-- 时间 -->
                <template v-else-if="record.type === 'time'">
                  <kingcmaioa-time-range v-model:value="record.value" class="!w-[180px]" :format="record.config.format || 'HH:mm:ss'" />
                </template>
                <!-- 下拉 -->
                <template v-else-if="record.type === 'select'">
                  <KingcmaioaSelect
                    v-model:value="record.value"
                    :options="record.config.options || []"
                    :field-names="{ value: record.config.propsValue, label: record.config.propsLabel }"
                    :multiple="record.searchMultiple"
                    class="!w-[180px]"
                    placeholder="请选择" />
                </template>
                <template v-else-if="record.type === 'organizeSelect'">
                  <kingcmaioa-organize-select
                    v-model:value="record.value"
                    :select-type="record.selectType"
                    :able-ids="record.ableIds"
                    :multiple="record.searchMultiple"
                    allow-clear />
                </template>
                <template v-else-if="record.type === 'roleSelect'">
                  <kingcmaioa-role-select
                    v-model:value="record.value"
                    :select-type="record.selectType"
                    :able-ids="record.ableIds"
                    :multiple="record.searchMultiple"
                    allow-clear />
                </template>
                <template v-else-if="record.type === 'groupSelect'">
                  <kingcmaioa-group-select
                    v-model:value="record.value"
                    :select-type="record.selectType"
                    :able-ids="record.ableIds"
                    :multiple="record.searchMultiple"
                    allow-clear />
                </template>
                <template v-else-if="record.type === 'posSelect'">
                  <kingcmaioa-pos-select
                    v-model:value="record.value"
                    :select-type="record.selectType"
                    :able-ids="record.ableIds"
                    :multiple="record.searchMultiple"
                    allow-clear />
                </template>
                <template v-else-if="record.type === 'userSelect'">
                  <kingcmaioa-user-select
                    v-model:value="record.value"
                    :select-type="record.selectType != 'all' && record.selectType != 'custom' ? 'all' : record.selectType"
                    :able-ids="record.ableIds"
                    :multiple="record.searchMultiple"
                    allow-clear />
                </template>
                <a-input v-else v-model:value="record.value" placeholder="请输入默认值" allow-clear />
              </template>
              <template v-if="record.sourceType === 4">
                <kingcmaioa-select v-model:value="record.value" placeholder="请选择" :options="getSysFieldList(record.type)" />
              </template>
            </template>
            <template v-if="column.key === 'searchMultiple'">
              <a-checkbox
                class="leading-[32px]"
                v-model:checked="record.searchMultiple"
                :disabled="!multipleList.includes(record.type)"
                @change="onSearchMultipleChange(record, index)" />
            </template>
            <template v-if="column.key === 'action'">
              <a-button type="link" danger @click="handleDel(index)"><i class="icon-ym icon-ym-app-delete"></i></a-button>
            </template>
          </template>
        </a-table>
        <div class="table-add-action" @click="handleAdd()">
          <a-button type="link" pre-icon="icon-ym icon-ym-btn-add">新增</a-button>
        </div>
      </a-tab-pane>
    </a-tabs>
    <ExtraConfigModal @register="registerExtraConfigModal" @confirm="updateRow" />
  </BasicModal>
</template>
