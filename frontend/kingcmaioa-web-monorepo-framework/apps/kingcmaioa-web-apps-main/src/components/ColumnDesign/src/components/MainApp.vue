<script lang="ts" setup>
import type { BasicColumn } from '@kingcmaioa/ui/vxeTable';

import { computed, nextTick, onMounted, reactive, ref, toRefs, unref } from 'vue';

import { ScrollContainer } from '@kingcmaioa/ui';
import { useModal } from '@kingcmaioa/ui/modal';
import { buildBitUUID } from '@kingcmaioa/utils';

import { cloneDeep } from 'lodash-es';
import Sortablejs from 'sortablejs';
import draggable from 'vuedraggable';
import { Grid as VxeGrid } from 'vxe-table';

import { getDatasetRes } from '#/api/systemData/dataset';
import { getDictionaryDataSelector } from '#/api/systemData/dictionary';
import { dyOptionsList } from '#/components/FormGenerator/src/helper/config';
import { getParamList } from '#/utils/kingcmaioa';

import {
  defaultAppBtnsList,
  defaultAppColumnData,
  defaultBtnEnableFunc,
  defaultColumnBtnsList,
  defaultFuncsData,
  getDefaultValue,
  getSearchMultiple,
  getSearchType,
  getSysFieldList,
  noColumnShowList,
  noGroupList,
  noSearchList,
  sourceTypeOptions,
} from '../helper/config';
import BtnEvent from './BtnEvent.vue';
import ConditionModal from './ConditionModal.vue';
import DefaultSortConfigModal from './DefaultSortConfigModal.vue';
import ExtraConfigModal from './ExtraConfigModal.vue';
import FormScript from './FormScript.vue';

interface State {
  columnData: any;
  groupFieldOptions: any[];
  tabRelationFieldOptions: any[];
  columnOptions: any[];
  searchOptions: any[];
  defaultBtnsList: any[];
  defaultColumnBtnsList: any[];
  activeFunc: string;
  activeBtn: string;
  searchSelectedRowKeys: string[];
  columnSelectedRowKeys: string[];
  activeSearchRowIndex: number;
}

const props = defineProps(['conf', 'formInfo', 'viewFields', 'interfaceParam', 'interfaceHasPage']);
defineExpose({ getData });

const pageSizeOptions = [
  { id: 20, fullName: '20条' },
  { id: 50, fullName: '50条' },
  { id: 80, fullName: '80条' },
  { id: 100, fullName: '100条' },
];
const rightColumns = [{ title: '字段', dataIndex: 'fullName', key: 'fullName' }];
const columnColumns: BasicColumn[] = [
  { title: '拖动', field: 'drag', align: 'center', width: 50, slots: { default: 'drag' } },
  { title: '列名', field: 'label', minWidth: 200, slots: { default: 'label' } },
  { title: '字段', field: 'prop', minWidth: 200 },
  { title: '排序', field: 'sortable', width: 60, align: 'center', slots: { default: 'sortable' } },
];
const multipleList = ['select', 'roleSelect', 'userSelect', 'usersSelect', 'organizeSelect', 'posSelect', 'groupSelect'];
const canSetKeyword = ['input', 'textarea', 'autoComplete'];
const canSetAttrs = ['select', 'datePicker', 'timePicker', 'organizeSelect', 'userSelect', 'posSelect'];
const searchTypeOptions = [
  { id: 1, fullName: '等于查询' },
  { id: 2, fullName: '模糊查询' },
  { id: 3, fullName: '范围查询' },
];
const viewKingcmaioaKeyOptions = [
  { id: 'input', fullName: '单行输入' },
  { id: 'inputNumber', fullName: '数字输入' },
  { id: 'select', fullName: '下拉选择' },
  { id: 'datePicker', fullName: '日期选择' },
  { id: 'timePicker', fullName: '时间选择' },
  { id: 'organizeSelect', fullName: '组织选择' },
  { id: 'roleSelect', fullName: '角色选择' },
  { id: 'posSelect', fullName: '岗位选择' },
  { id: 'groupSelect', fullName: '分组选择' },
  { id: 'userSelect', fullName: '用户选择' },
];
const showInputList = ['input', 'billRule'];
const showSelectList = ['checkbox', 'radio', 'select'];

const activeKey = ref('column');
const state = reactive<State>({
  columnData: cloneDeep(defaultAppColumnData),
  groupFieldOptions: [],
  tabRelationFieldOptions: [],
  columnOptions: [],
  searchOptions: [],
  defaultBtnsList: [],
  defaultColumnBtnsList: [],
  activeFunc: '',
  activeBtn: '',
  searchSelectedRowKeys: [],
  columnSelectedRowKeys: [],
  activeSearchRowIndex: 0,
});
const { columnData, searchSelectedRowKeys, columnSelectedRowKeys } = toRefs(state);
const [registerScriptModal, { openModal: openScriptModal }] = useModal();
const [registerBtnEventModal, { openModal: openBtnEventModal }] = useModal();
const [registerConditionModal, { openModal: openConditionModal }] = useModal();
const [registerDefaultSortConfigModal, { openModal: openDefaultSortConfigModal }] = useModal();
const [registerExtraConfigModal, { openModal: openExtraConfigModal }] = useModal();

const webType = computed(() => props.formInfo?.webType);
const getDrawingList = computed(() => {
  if (!props.formInfo || !props.formInfo.formData) return [];
  const formData = props.formInfo?.formData && JSON.parse(props.formInfo.formData);
  return formData.fields || [];
});
const getRuleBtnText = computed(() => (state.columnData?.ruleListApp?.conditionList?.length ? '编辑过滤条件' : '添加过滤条件'));
const formFieldsOptions = computed(() => {
  const list: any[] = [];
  const loop = (data, parent?) => {
    if (!data) return;
    if (data.__config__ && data.__config__.children && Array.isArray(data.__config__.children)) {
      loop(data.__config__.children, data);
    }
    if (Array.isArray(data)) data.forEach((d) => loop(d, parent));
    if (data.__config__ && data.__config__.kingcmaioaKey) {
      const visibility = !data.__config__.visibility || (Array.isArray(data.__config__.visibility) && data.__config__.visibility.includes('app'));
      if (data.__config__.layout === 'colFormItem' && data.__vModel__ && visibility) {
        const isTableChild = parent && parent.__config__ && parent.__config__.kingcmaioaKey === 'table';
        list.push({
          id: isTableChild ? `${parent.__vModel__}-${data.__vModel__}` : data.__vModel__,
          fullName: isTableChild ? `${parent.__config__.label}-${data.__config__.label}` : data.__config__.label,
          fullNameI18nCode: isTableChild ? [parent.__config__.labelI18nCode || '', data.__config__.labelI18nCode || ''] : [data.__config__.labelI18nCode || ''],
          ...data,
        });
      }
    }
  };
  loop(unref(getDrawingList));
  return list;
});
const viewFieldOptions = computed(() => {
  if (!props.viewFields) return [];
  return props.viewFields.map((o) => ({ id: o.field, fullName: o.fieldName, __vModel__: o.field, __config__: { kingcmaioaKey: 'input' } }));
});
const searchColumns = computed(() => {
  let list: BasicColumn[] = [
    { title: '拖动', field: 'drag', align: 'center', width: 50, slots: { default: 'drag' } },
    { title: '列名', field: 'label', minWidth: 200, slots: { default: 'label' } },
    { title: '字段', field: 'prop', minWidth: 150 },
    { title: '输入类型', field: 'kingcmaioaKey', width: 180, slots: { default: 'kingcmaioaKey' } },
    { title: '条件类型', field: 'searchType', width: 120, slots: { default: 'searchType' } },
    { title: '默认值类型', field: 'sourceType', width: 120, slots: { default: 'sourceType' } },
    { title: '默认值', field: 'value', width: 200, slots: { default: 'value' } },
    { title: '关键词', field: 'isKeyword', width: 70, align: 'center', slots: { default: 'isKeyword' } },
    { title: '是否多选', field: 'searchMultiple', width: 80, align: 'center', slots: { default: 'searchMultiple' } },
    { title: '是否隐藏', field: 'noShow', width: 80, align: 'center', slots: { default: 'noShow' } },
  ];
  list = unref(webType) == 4 ? list.filter((o) => o.field != 'isKeyword') : list.filter((o) => o.field != 'kingcmaioaKey');
  return list;
});
const getSearchOptions = computed(() =>
  state.columnData.tabConfig.relationField && state.columnData.tabConfig.on
    ? state.searchOptions.filter((o) => o.id !== state.columnData.tabConfig.relationField)
    : state.searchOptions,
);
const getIsKeywordDisabled = computed(() => state.columnData.searchList.filter((o) => o.isKeyword).length >= 3);
const getTableBindValue: any = computed(() => ({
  rowConfig: { useKey: true, keyField: 'id' },
  showOverflow: false,
  border: 'inner',
  size: 'medium',
}));

// 供父组件使用 获取表单JSON
function getData() {
  state.columnData.defaultColumnList = state.columnOptions.map((o) => ({
    ...o,
    checked: state.columnData.columnList.some((i) => i.prop === o.prop),
  }));
  return state.columnData;
}
function getBtnText(key) {
  let text = '';
  switch (key) {
    case 'batchRemove': {
      text = '批量删除';
      break;
    }
    case 'detail': {
      text = '详情';
      break;
    }
    case 'download': {
      text = '导出';
      break;
    }
    case 'edit': {
      text = '编辑';
      break;
    }
    case 'remove': {
      text = '删除';
      break;
    }
    case 'upload': {
      text = '导入';
      break;
    }
    default: {
      text = '新增';
      break;
    }
  }
  return text;
}
function getFuncText(key) {
  let text = '';
  switch (key) {
    case 'afterOnload': {
      text = '表格事件';
      break;
    }
    case 'cellStyle': {
      text = '单元格样式';
      break;
    }
    case 'rowStyle': {
      text = '表格行样式';
      break;
    }
    default: {
      text = '';
      break;
    }
  }
  return text;
}
function addCustomBtn() {
  const id = buildBitUUID();
  state.columnData.customBtnsList.push({
    show: true,
    value: `btn_${id}`,
    label: `按钮${id}`,
    labelI18nCode: '',
    event: {},
  });
}
function editBtnEvent(item, index) {
  state.activeBtn = index;
  openBtnEventModal(true, {
    showType: 'app',
    formFieldsOptions: unref(webType) == 4 ? state.columnOptions : unref(formFieldsOptions),
    dataForm: item.event,
  });
}
function updateBtnEvent(data) {
  state.columnData.customBtnsList[state.activeBtn].event = data;
}
function editRuleList() {
  if (!state.columnData.ruleListApp || !state.columnData.ruleListApp.matchLogic) state.columnData.ruleListApp = { matchLogic: 'and', conditionList: [] };
  openConditionModal(true, {
    ...state.columnData.ruleListApp,
    fieldOptions: unref(webType) == 4 ? state.columnOptions : unref(formFieldsOptions),
  });
}
function updateRuleList(data) {
  state.columnData.ruleListApp = data;
}
function editFunc(funcName) {
  state.activeFunc = funcName;
  if (!state.columnData.funcs[state.activeFunc]) state.columnData.funcs[state.activeFunc] = defaultFuncsData[state.activeFunc];
  openScriptModal(true, { text: state.columnData.funcs[state.activeFunc], funcName });
}
function handleEnableRule(item, index) {
  state.activeBtn = index;
  if (!item?.event?.enableFunc) item.event = { enableFunc: defaultBtnEnableFunc };
  openScriptModal(true, { text: item.event.enableFunc, funcName: 'btnEnableRule' });
}
function updateScript(data, funcName) {
  if (funcName == 'btnEnableRule') {
    state.columnData.columnBtnsList[state.activeBtn].event.enableFunc = data;
  } else {
    state.columnData.funcs[state.activeFunc] = data;
  }
}
function editDefaultSortConfig() {
  openDefaultSortConfigModal(true, {
    list: state.columnData.defaultSortConfig,
    columnOptions: state.groupFieldOptions.filter((o) => !o.id.includes('_kingcmaioa_')),
  });
}
function updateDefaultSortConfig(data) {
  state.columnData.defaultSortConfig = data;
}
function openExtraConfig(index) {
  state.activeSearchRowIndex = index;
  openExtraConfigModal(true, { ...state.columnData.searchList[index] });
}
function updateSearchRow(data) {
  state.columnData.searchList[state.activeSearchRowIndex] = data;
}
function onKingcmaioaKeyChange(val, record, i) {
  record.__config__.kingcmaioaKey = val;
  const defaultItem: any = {
    id: record.id,
    fullName: record.fullName,
    label: record.label,
    prop: record.prop,
    kingcmaioaKey: record.kingcmaioaKey,
    sourceType: 2,
    value: getDefaultValue(record),
    searchType: getSearchType(record),
    __vModel__: record.__vModel__,
    searchMultiple: getSearchMultiple(val),
    isKeyword: false,
    __config__: {
      label: record.label,
      kingcmaioaKey: val,
    },
  };
  if (val === 'datePicker') defaultItem.format = 'yyyy-MM-dd';
  if (val === 'timePicker') defaultItem.format = 'HH:mm:ss';
  if (val === 'select') {
    defaultItem.options = [];
    defaultItem.props = { label: 'fullName', value: 'id' };
    defaultItem.__config__ = {
      ...defaultItem.__config__,
      dataType: 'static',
      propsUrl: '',
      propsName: '',
      templateJson: [],
      dictionaryType: '',
    };
  }
  if (['organizeSelect', 'posSelect', 'userSelect'].includes(val)) {
    defaultItem.selectRange = '1';
  }
  state.columnData.searchList[i] = cloneDeep(defaultItem);
}
function onSourceTypeChange(record) {
  record.value = record.sourceType == 4 ? getSysFieldList(record.kingcmaioaKey, record.__config__.isFromParam)[0]?.id : getDefaultValue(record);
}
function getSourceTypeOptions(kingcmaioaKey) {
  return ['datePicker', 'organizeSelect', 'posSelect', 'userSelect'].includes(kingcmaioaKey) ? sourceTypeOptions : sourceTypeOptions.filter((o) => o.id != 4);
}
function setBtnValue(data, defaultData) {
  for (let i = 0; i < defaultData.length; i++) {
    inter: for (const datum of data) {
      if (defaultData[i].value === datum.value) {
        defaultData[i] = datum;
        if (!Reflect.has(defaultData[i], 'show')) defaultData[i].show = true;
        break inter;
      }
    }
  }
  return defaultData;
}
function setListValue(data, defaultData, type) {
  data = data.filter((o) => defaultData.some((e) => o.prop == e.prop));
  for (let i = 0; i < data.length; i++) {
    inter: for (let ii = 0; ii < defaultData.length; ii++) {
      if (data[i].prop === defaultData[ii].prop) {
        defaultData[ii].label = data[i].label;
        defaultData[ii].labelI18nCode = data[i].labelI18nCode;
        if (type === 'column') {
          defaultData[ii].fixed = data[i].fixed;
          defaultData[ii].align = data[i].align;
          defaultData[ii].width = data[i].width;
          defaultData[ii].sortable = data[i].sortable;
        }
        if (type === 'search') {
          if (data[i].kingcmaioaKey === defaultData[ii].kingcmaioaKey) {
            defaultData[ii].searchType = data[i].searchType;
            defaultData[ii].searchMultiple = data[i].searchMultiple;
            defaultData[ii].noShow = data[i].noShow;
            defaultData[ii].sourceType = data[i].sourceType;
            defaultData[ii].value = data[i].value;
          }
          defaultData[ii].isKeyword = data[i].isKeyword;
          if (unref(webType) == 4) defaultData[ii] = data[i];
        }
        data[i] = defaultData[ii];
        break inter;
      }
    }
  }
  state[`${type}SelectedRowKeys`] = data.map((o) => o.prop);
  return data;
}
function updateListValue(selectedRowKeys, selectedRows, type) {
  state[`${type}SelectedRowKeys`] = selectedRowKeys;
  if (!selectedRowKeys.length) return (state.columnData[`${type}List`] = []);
  state.columnData[`${type}List`] = state.columnData[`${type}List`].filter((o) => selectedRowKeys.some((e) => o.prop == e));
  for (const selectedRow of selectedRows) {
    if (!state.columnData[`${type}List`].some((o) => o.prop === selectedRow.prop)) {
      state.columnData[`${type}List`].push(cloneDeep(selectedRow));
    }
  }
  if (type == 'search') buildOptions(state.columnData.searchList);
}
function onSearchSelectChange(selectedRowKeys, selectedRows) {
  updateListValue(selectedRowKeys, selectedRows, 'search');
}
function onColumnSelectChange(selectedRowKeys, selectedRows) {
  updateListValue(selectedRowKeys, selectedRows, 'column');
}
function initSort() {
  const searchTable: any = document.querySelector(`.search-table-app tbody`);
  Sortablejs.create(searchTable, {
    handle: '.drag-handler',
    animation: 150,
    easing: 'cubic-bezier(1, 0, 0, 1)',
    onStart: () => {},
    onEnd: ({ newIndex, oldIndex }: any) => {
      const currRow = state.columnData.searchList.splice(oldIndex, 1)[0];
      state.columnData.searchList.splice(newIndex, 0, currRow);
    },
  });
  const columnTable: any = document.querySelector(`.column-table-app tbody`);
  Sortablejs.create(columnTable, {
    handle: '.drag-handler',
    animation: 150,
    easing: 'cubic-bezier(1, 0, 0, 1)',
    onStart: () => {},
    onEnd: ({ newIndex, oldIndex }: any) => {
      const currRow = state.columnData.columnList.splice(oldIndex, 1)[0];
      state.columnData.columnList.splice(newIndex, 0, currRow);
    },
  });
}
function init(list) {
  list = list.map((o) => {
    if (o.__config__ && dyOptionsList.includes(o.__config__.kingcmaioaKey) && o.__config__.dataType !== 'static') o.options = [];
    return o;
  });
  const columnOptions = list.filter((o) => !noColumnShowList.includes(o.__config__.kingcmaioaKey) || o.isStorage);
  let searchOptions = list.filter((o) => !noSearchList.includes(o.__config__.kingcmaioaKey));
  if (unref(webType) == 4) {
    const interfaceParam = (props.interfaceParam || [])
      .filter((o) => o.useSearch)
      .map((o) => {
        let kingcmaioaKey = 'input';
        if (o.dataType === 'int' || o.dataType === 'decimal') kingcmaioaKey = 'inputNumber';
        if (o.dataType === 'datetime') kingcmaioaKey = 'datePicker';
        return {
          id: o.field,
          fullName: o.fieldName || o.field,
          __vModel__: o.field,
          __config__: { isFromParam: true, kingcmaioaKey },
        };
      });
    if (props.interfaceHasPage) {
      searchOptions = interfaceParam;
    } else {
      searchOptions = searchOptions.filter((o) => !interfaceParam.some((e) => e.id === o.id));
      searchOptions = [...interfaceParam, ...searchOptions];
    }
  }
  state.groupFieldOptions = list.filter((o) => !o.id.includes('-') && !noGroupList.includes(o.__config__.kingcmaioaKey)).map((o) => ({ ...o, disabled: false }));
  state.tabRelationFieldOptions = list.filter(
    (o) => !o.id.includes('-') && ['radio', 'select'].includes(o.__config__.kingcmaioaKey) && o.__config__.dataType != 'dynamic' && !o.multiple,
  );
  state.columnOptions = columnOptions.map((o) => ({
    label: o.fullName,
    labelI18nCode: o.__config__.labelI18nCode || '',
    prop: o.id,
    fixed: 'none',
    align: 'left',
    kingcmaioaKey: o.__config__.kingcmaioaKey,
    sortable: false,
    width: null,
    ...o,
  }));
  state.searchOptions = searchOptions.map((o) => ({
    label: o.fullName,
    labelI18nCode: o.__config__.labelI18nCode || '',
    prop: o.id,
    kingcmaioaKey: o.__config__.kingcmaioaKey,
    sourceType: 2,
    value: getDefaultValue(o),
    searchType: getSearchType(o),
    searchMultiple: getSearchMultiple(o.__config__.kingcmaioaKey),
    isKeyword: false,
    ...o,
  }));
  state.columnData.columnOptions = columnOptions;
  if (!state.columnOptions.length) state.columnData.columnList = [];
  if (!state.searchOptions.length) state.columnData.searchList = [];
  // 处理旧数据兼容问题
  state.columnData.btnsList = setBtnValue(state.columnData.btnsList, cloneDeep(state.defaultBtnsList));
  state.columnData.columnBtnsList = setBtnValue(state.columnData.columnBtnsList, cloneDeep(state.defaultColumnBtnsList));
  nextTick(() => {
    state.columnData.searchList = setListValue(state.columnData.searchList, cloneDeep(state.searchOptions), 'search');
    state.columnData.columnList = setListValue(state.columnData.columnList, cloneDeep(state.columnOptions), 'column');
    initSort();
    buildOptions(state.columnData.searchList);
  });
}
function onSearchMultipleChange(record, index) {
  if (record.sourceType === 4) return;
  state.columnData.searchList[index].value = getDefaultValue(record);
}
function buildOptions(componentList) {
  if (unref(webType) == 4) return;
  componentList.forEach((cur) => {
    const config = cur.__config__;
    if (dyOptionsList.includes(config.kingcmaioaKey)) {
      if (config.dataType === 'dictionary' && config.dictionaryType) {
        cur.options = [];
        getDictionaryDataSelector(config.dictionaryType).then((res) => {
          cur.options = res.data.list;
        });
      }
      if (config.dataType === 'dynamic' && config.propsUrl) {
        cur.options = [];
        const query = { paramList: getParamList(config.templateJson) };
        getDatasetRes(config.propsUrl, query).then((res) => {
          cur.options = Array.isArray(res.data?.list) ? res.data.list : [];
        });
      }
    }
  });
}
function onRelationChange(val) {
  if (!val) return;
  state.columnData.searchList = state.columnData.searchList.filter((o) => o.id !== val);
  state.columnData.searchList = setListValue(state.columnData.searchList, cloneDeep(state.searchOptions), 'search');
}
function onTabOnChange(val) {
  if (!val) state.columnData.tabConfig.relationField = '';
}

onMounted(() => {
  if (typeof props.conf === 'object' && props.conf !== null) {
    state.columnData = cloneDeep(Object.assign({}, defaultAppColumnData, props.conf));
  }
  state.defaultBtnsList = defaultAppBtnsList;
  state.defaultColumnBtnsList = defaultColumnBtnsList;
  if (unref(webType) == 4) {
    init(unref(viewFieldOptions));
  } else {
    init(unref(formFieldsOptions));
  }
});
</script>
<template>
  <div class="column-design-container">
    <div class="main-board">
      <kingcmaioa-group-title content="查询字段" :bordered="false" />
      <VxeGrid v-bind="getTableBindValue" :data="columnData.searchList" :columns="searchColumns" class="search-table-app">
        <template #drag>
          <i class="drag-handler icon-ym icon-ym-darg" title="点击拖动"></i>
        </template>
        <template #label="{ row: record }">
          <kingcmaioa-i18n-input v-model:value="record.label" v-model:i18n="record.labelI18nCode" placeholder="请输入" allow-clear />
        </template>
        <template #kingcmaioaKey="{ row: record, rowIndex: index }">
          <kingcmaioa-select
            v-model:value="record.kingcmaioaKey"
            :options="viewKingcmaioaKeyOptions"
            :disabled="record.__config__.isFromParam"
            class="!w-[136px]"
            @change="onKingcmaioaKeyChange($event, record, index)" />
          <template v-if="canSetAttrs.includes(record.kingcmaioaKey) && !record.__config__.isFromParam">
            <i class="icon-ym icon-ym-shezhi ml-[8px] cursor-pointer leading-[30px]" title="组件属性设置" @click="openExtraConfig(index)"></i>
          </template>
        </template>
        <template #searchType="{ row: record }">
          <kingcmaioa-select
            v-model:value="record.searchType"
            :options="searchTypeOptions"
            :disabled="!['input', 'textarea'].includes(record.kingcmaioaKey)"
            v-if="!record.__config__.isFromParam" />
          <span v-else></span>
        </template>
        <template #sourceType="{ row: record }">
          <kingcmaioa-select
            v-model:value="record.sourceType"
            placeholder="请选择"
            :options="getSourceTypeOptions(record.kingcmaioaKey)"
            class="!w-100px"
            @change="onSourceTypeChange(record)" />
        </template>
        <template #value="{ row: record }">
          <template v-if="record.sourceType === 2">
            <template v-if="showInputList.includes(record.kingcmaioaKey)">
              <a-input v-model:value="record.value" placeholder="请输入" allow-clear />
            </template>
            <template v-if="record.kingcmaioaKey === 'inputNumber'">
              <kingcmaioa-number-range v-model:value="record.value" :precision="record.precision" :disabled="record.disabled" />
            </template>
            <template v-if="['rate', 'slider'].includes(record.kingcmaioaKey)">
              <kingcmaioa-number-range v-model:value="record.value" :precision="record.allowHalf ? 1 : 0" :disabled="record.disabled" />
            </template>
            <template v-if="showSelectList.includes(record.kingcmaioaKey)">
              <kingcmaioa-select
                v-model:value="record.value"
                :options="record.options"
                :field-names="record.props"
                :multiple="record.searchMultiple"
                show-search
                allow-clear />
            </template>
            <template v-if="record.kingcmaioaKey === 'datePicker'">
              <kingcmaioa-date-range v-model:value="record.value" :format="record.format" allow-clear v-if="!record.__config__.isFromParam" />
              <kingcmaioa-date-picker v-model:value="record.value" :format="record.format" allow-clear v-else class="!w-full" />
            </template>
            <template v-if="record.kingcmaioaKey === 'timePicker'">
              <kingcmaioa-time-range v-model:value="record.value" :format="record.format" allow-clear />
            </template>
            <template v-if="record.kingcmaioaKey === 'roleSelect'">
              <kingcmaioa-role-select
                v-model:value="record.value"
                :select-type="record.selectType"
                :able-ids="record.ableIds"
                :multiple="record.searchMultiple"
                allow-clear />
            </template>
            <template v-if="record.kingcmaioaKey === 'groupSelect'">
              <kingcmaioa-group-select
                v-model:value="record.value"
                :select-type="record.selectType"
                :able-ids="record.ableIds"
                :multiple="record.searchMultiple"
                allow-clear />
            </template>
            <template v-if="record.kingcmaioaKey === 'areaSelect'">
              <kingcmaioa-area-select v-model:value="record.value" :level="record.level" :multiple="record.searchMultiple" :key="record.cellKey" allow-clear />
            </template>
            <template v-if="record.kingcmaioaKey === 'organizeSelect'">
              <kingcmaioa-organize-select
                v-model:value="record.value"
                :select-type="record.selectType"
                :able-ids="record.ableIds"
                :multiple="record.searchMultiple"
                allow-clear />
            </template>
            <template v-if="record.kingcmaioaKey === 'cascader'">
              <kingcmaioa-cascader
                v-model:value="record.value"
                placeholder="请选择"
                :options="record.options"
                :field-names="record.props"
                :show-all-levels="record.showAllLevels"
                :multiple="record.searchMultiple"
                show-search
                allow-clear />
            </template>
            <template v-if="record.kingcmaioaKey === 'posSelect'">
              <kingcmaioa-pos-select
                v-model:value="record.value"
                :select-type="record.selectType"
                :able-ids="record.ableIds"
                :multiple="record.searchMultiple"
                allow-clear />
            </template>
            <template v-if="record.kingcmaioaKey === 'userSelect'">
              <kingcmaioa-user-select
                v-model:value="record.value"
                :select-type="record.selectType != 'all' && record.selectType != 'custom' ? 'all' : record.selectType"
                :able-ids="record.ableIds"
                :multiple="record.searchMultiple"
                allow-clear />
            </template>
            <template v-if="record.kingcmaioaKey === 'usersSelect'">
              <kingcmaioa-users-select v-model:value="record.value" allow-clear />
            </template>
            <template v-if="record.kingcmaioaKey === 'autoComplete'">
              <kingcmaioa-auto-complete
                v-model:value="record.value"
                :placeholder="record.placeholder"
                :allow-clear="record.clearable"
                :disabled="record.disabled"
                :interface-id="record.interfaceId"
                :relation-field="record.relationField"
                :template-json="record.templateJson"
                :total="record.total" />
            </template>
          </template>
          <template v-if="record.sourceType === 4">
            <kingcmaioa-select v-model:value="record.value" placeholder="请选择" :options="getSysFieldList(record.kingcmaioaKey, record.__config__.isFromParam)" />
          </template>
        </template>
        <template #isKeyword="{ row: record }">
          <a-checkbox v-model:checked="record.isKeyword" :disabled="!canSetKeyword.includes(record.kingcmaioaKey) || (getIsKeywordDisabled && !record.isKeyword)" />
        </template>
        <template #searchMultiple="{ row: record, rowIndex: index }">
          <a-checkbox
            v-model:checked="record.searchMultiple"
            :disabled="!multipleList.includes(record.kingcmaioaKey)"
            @change="onSearchMultipleChange(record, index)" />
        </template>
        <template #noShow="{ row: record }">
          <a-checkbox v-model:checked="record.noShow" />
        </template>
        <template #empty>
          <kingcmaioa-empty />
        </template>
      </VxeGrid>
      <kingcmaioa-group-title content="列表字段" :bordered="false" class="mt-[20px]" />
      <VxeGrid v-bind="getTableBindValue" :data="columnData.columnList" :columns="columnColumns" class="column-table-app">
        <template #drag>
          <i class="drag-handler icon-ym icon-ym-darg" title="点击拖动"></i>
        </template>
        <template #label="{ row: record }">
          <kingcmaioa-i18n-input v-model:value="record.label" v-model:i18n="record.labelI18nCode" placeholder="请输入" allow-clear />
        </template>
        <template #sortable="{ row: record }">
          <a-checkbox
            v-model:checked="record.sortable"
            :disabled="
              record.id.indexOf('_kingcmaioa_') > 0 || (record.__config__ && record.__config__.isSubTable) || noGroupList.includes(record.__config__.kingcmaioaKey)
            " />
        </template>
      </VxeGrid>
    </div>
    <div class="right-board">
      <a-tabs v-model:active-key="activeKey" :tab-bar-gutter="11" class="average-tabs">
        <a-tab-pane key="search" tab="查询字段" />
        <a-tab-pane key="field" tab="列表字段" />
        <a-tab-pane key="column" tab="列表属性" />
      </a-tabs>
      <div class="right-main">
        <div class="h-full" v-show="activeKey === 'search'">
          <a-table
            :data-source="getSearchOptions"
            :columns="rightColumns"
            size="small"
            :pagination="false"
            :scroll="{ y: 'calc(100vh - 161px)' }"
            row-key="id"
            :row-selection="{ columnWidth: 50, selectedRowKeys: searchSelectedRowKeys, onChange: onSearchSelectChange }">
            <template #headerCell>查询字段</template>
          </a-table>
        </div>
        <div class="h-full" v-show="activeKey === 'field'">
          <a-table
            :data-source="state.columnOptions"
            :columns="rightColumns"
            size="small"
            :pagination="false"
            :scroll="{ y: 'calc(100vh - 161px)' }"
            row-key="id"
            :row-selection="{ columnWidth: 50, selectedRowKeys: columnSelectedRowKeys, onChange: onColumnSelectChange }">
            <template #headerCell>列表字段</template>
          </a-table>
        </div>
        <ScrollContainer v-show="activeKey === 'column'">
          <a-form :colon="false" layout="vertical" class="right-board-form !-mt-[10px]">
            <a-divider>表格配置</a-divider>
            <a-form-item label="数据过滤" v-if="webType != 4">
              <a-button block @click="editRuleList">{{ getRuleBtnText }}</a-button>
            </a-form-item>
            <a-form-item label="默认排序">
              <a-button block @click="editDefaultSortConfig">默认排序配置</a-button>
            </a-form-item>
            <a-form-item v-if="webType == 4">
              <template #label>视图主键<BasicHelp text="视图主键用于当前选中的数据导出，设置的主键必须是唯一值才能确保数据正常导出" /></template>
              <kingcmaioa-select v-model:value="columnData.viewKey" :options="state.columnOptions" />
            </a-form-item>
            <a-form-item label="分页设置">
              <a-switch v-model:checked="columnData.hasPage" :disabled="!!interfaceHasPage" />
            </a-form-item>
            <a-form-item label="分页条数" v-if="columnData.hasPage">
              <kingcmaioa-radio v-model:value="columnData.pageSize" :options="pageSizeOptions" option-type="button" button-style="solid" class="right-radio" />
            </a-form-item>
            <template v-if="webType != 4 && [1, 4].includes(columnData.type)">
              <a-form-item label="标签面板">
                <a-switch v-model:checked="columnData.tabConfig.on" @change="onTabOnChange" />
              </a-form-item>
              <template v-if="columnData?.tabConfig?.on">
                <a-form-item label="筛选字段">
                  <kingcmaioa-select
                    v-model:value="columnData.tabConfig.relationField"
                    :options="state.tabRelationFieldOptions"
                    :field-names="{ options: 'options1' }"
                    show-search
                    @change="onRelationChange" />
                </a-form-item>
                <a-form-item label="全部标签">
                  <a-switch v-model:checked="columnData.tabConfig.hasAllTab" />
                </a-form-item>
              </template>
            </template>
            <a-divider>按钮配置</a-divider>
            <div class="btnsList" v-if="webType != 4">
              <div v-for="item in columnData.btnsList" :key="item.value" class="btnsList-cell">
                <a-checkbox v-model:checked="item.show">{{ getBtnText(item.value) }}</a-checkbox>
                <kingcmaioa-i18n-input v-model:value="item.label" v-model:i18n="item.labelI18nCode" placeholder="按钮名称" />
              </div>
            </div>
            <div class="btnsList" v-if="webType != 4">
              <div v-for="(item, index) in columnData.columnBtnsList" :key="item.value" class="btnsList-cell">
                <a-checkbox v-model:checked="item.show">{{ getBtnText(item.value) }}</a-checkbox>
                <kingcmaioa-i18n-input v-model:value="item.label" v-model:i18n="item.labelI18nCode" placeholder="按钮名称">
                  <template #addonBefore>
                    <span class="cursor-pointer px-[10px]" @click="handleEnableRule(item, index)">启用规则<BasicHelp text="不支持代码生成" /></span>
                  </template>
                </kingcmaioa-i18n-input>
              </div>
            </div>
            <div>
              <p class="btn-cap">自定义按钮区<BasicHelp text="不支持代码生成" /></p>
              <div class="custom-btns-list">
                <draggable v-model="columnData.customBtnsList" :animation="300" group="selectItem" handle=".option-drag" item-key="value">
                  <template #item="{ element, index }">
                    <div class="custom-item">
                      <div class="custom-line-icon option-drag">
                        <i class="icon-ym icon-ym-darg"></i>
                      </div>
                      <p class="custom-line-value">{{ element.value }}</p>
                      <kingcmaioa-i18n-input v-model:value="element.label" v-model:i18n="element.labelI18nCode" placeholder="按钮名称">
                        <template #addonBefore>
                          <span class="cursor-pointer" @click="editBtnEvent(element, index)">事件</span>
                        </template>
                      </kingcmaioa-i18n-input>
                      <div class="close-btn custom-line-icon" @click="columnData.customBtnsList.splice(index, 1)">
                        <i class="icon-ym icon-ym-btn-clearn"></i>
                      </div>
                    </div>
                  </template>
                </draggable>
                <div class="add-btn">
                  <a-button type="link" pre-icon="icon-ym icon-ym-btn-add" @click="addCustomBtn">添加按钮</a-button>
                </div>
              </div>
            </div>
            <div v-if="webType != 4">
              <a-divider>权限设置</a-divider>
              <a-form-item label="按钮权限">
                <a-switch v-model:checked="columnData.useBtnPermission" />
              </a-form-item>
              <a-form-item label="列表权限">
                <a-switch v-model:checked="columnData.useColumnPermission" />
              </a-form-item>
              <a-form-item label="表单权限">
                <a-switch v-model:checked="columnData.useFormPermission" />
              </a-form-item>
              <a-form-item label="数据权限">
                <a-switch v-model:checked="columnData.useDataPermission" />
              </a-form-item>
            </div>
            <a-divider>脚本事件<BasicHelp text="不支持代码生成" /></a-divider>
            <a-form-item :label="getFuncText(key)" v-for="(_value, key) in columnData.funcs" :key="key">
              <a-button block @click="editFunc(key)">脚本编写</a-button>
            </a-form-item>
          </a-form>
        </ScrollContainer>
      </div>
    </div>
    <FormScript @register="registerScriptModal" @confirm="updateScript" />
    <BtnEvent @register="registerBtnEventModal" @confirm="updateBtnEvent" />
    <ConditionModal @register="registerConditionModal" @confirm="updateRuleList" />
    <DefaultSortConfigModal @register="registerDefaultSortConfigModal" @confirm="updateDefaultSortConfig" />
    <ExtraConfigModal @register="registerExtraConfigModal" @confirm="updateSearchRow" />
  </div>
</template>
