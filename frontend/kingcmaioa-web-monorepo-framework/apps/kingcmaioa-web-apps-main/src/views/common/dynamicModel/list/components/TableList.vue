<script lang="ts" setup>
import type { ActionItem, SorterResult, TableActionType } from '@kingcmaioa/ui/vxeTable';

import { computed, nextTick, onMounted, reactive, ref, toRaw, unref } from 'vue';
import { useRoute } from 'vue-router';

import { BasicVxeTable, TableAction, useVxeTable } from '@kingcmaioa/ui/vxeTable';
import { getScriptFunc, thousandsFormat } from '@kingcmaioa/utils';

import { FilterOutlined } from '@ant-design/icons-vue';
import { cloneDeep, omit } from 'lodash-es';
import { Grid as VxeGrid } from 'vxe-table';

import { getModelList } from '#/api/onlineDev/visualDev';
import { getDatasetRes } from '#/api/systemData/dataset';
import SelectOptionTags from '#/components/FormGenerator/src/components/SelectOptionTags.vue';
import UserSelectTags from '#/components/FormGenerator/src/components/UserSelectTags.vue';
import { dyOptionsList, ocrList, systemComponentsList } from '#/components/FormGenerator/src/helper/config';
import { useFlowState } from '#/hooks/flow/useFlowStatus';
import { $t } from '#/locales';
import { useBaseStore } from '#/store';
import { onlineUtils } from '#/utils/kingcmaioa';

import { getBtnDisabled } from '../../helpers/utils';
import ChildTableColumn from './ChildTableColumn.vue';
import ViewList from './ViewList.vue';
import ViewSetting from './ViewSetting.vue';

const route = useRoute();

function resolveBizTodoDataId() {
  const q = route.query.bizTodoDataId || route.query.dataId;
  if (q != null && q !== '') return Array.isArray(q) ? String(q[0]) : String(q);
  try {
    const hash = window.location.hash || '';
    const qs = hash.includes('?') ? hash.slice(hash.indexOf('?') + 1) : window.location.search.replace(/^\?/, '');
    const params = new URLSearchParams(qs);
    return params.get('bizTodoDataId') || params.get('dataId') || '';
  } catch {
    return '';
  }
}

interface State {
  cacheList: any[];
  expandObj: any;
  columnSettingList: any[];
  rowStyle: any;
  cellStyle: any;
}

const props = defineProps([
  'config',
  'modelId',
  'searchInfo',
  'columnData',
  'allColumns',
  'childColumnList',
  'mergeList',
  'headerBtnsList',
  'columnBtnsList',
  'customHeaderBtnsList',
  'customColumnBtnsList',
  'columns',
  'pagination',
  'isPreview',
  'isDataManage',
  'viewList',
  'currentView',
  'hasBatchBtn',
]);
const emit = defineEmits([
  'headBtnsHandle',
  'columnBtnsHandle',
  'customBtnsHandle',
  'headCustomBtnsHandle',
  'toDetail',
  'superQueryHandle',
  'saveForRowEdit',
  'submitForRowEdit',
  'openForm',
  'handleViewClick',
  'initViewList',
]);
const tableRef = ref<Nullable<TableActionType>>(null);
const baseStore = useBaseStore();
const { getFlowStatusContent, getFlowStatusColor } = useFlowState();
const state = reactive<State>({
  cacheList: [],
  expandObj: {},
  columnSettingList: [],
  rowStyle: null,
  cellStyle: null,
});
const [
  registerTable,
  {
    reload,
    setLoading,
    setTableData,
    setPagination,
    insertTableDataRecord,
    updateTableDataRecord,
    deleteTableDataRecord,
    getFetchParams,
    getSelectRowKeys,
    getSelectRows,
    clearSelectedRowKeys,
    redoHeight,
  },
] = useVxeTable({
  api: getModelList,
  clickToRowSelect: false,
  immediate: false,
  tableSetting: { setting: false, redo: !props.isPreview },
  afterFetch: (data) => {
    const bizTodoDataId = resolveBizTodoDataId();
    let source = data || [];
    if (bizTodoDataId) {
      source = source.filter(
        (o) => String(o?.id) === String(bizTodoDataId) || String(o?.f_id) === String(bizTodoDataId),
      );
    }
    // 行内编辑
    if (props.columnData.type === 4) {
      const list = source.map((o) => ({ ...o, rowEdit: false }));
      state.cacheList = cloneDeep(list);
      nextTick(() => {
        if (props.columnData.funcs?.afterOnload) setTableLoadFunc();
      });
      return list;
    }
    let list = source.map((o) => ({ ...o, ...state.expandObj }));
    state.cacheList = cloneDeep(list);
    // 分组表格
    if (props.columnData.type === 3) {
      list = list.map((o) => {
        if (o.children?.length) {
          o.children = o.children.map((e) => ({ ...e, ...state.expandObj }));
        }
        return o;
      });
    }
    nextTick(() => {
      if (props.columnData.funcs?.afterOnload) setTableLoadFunc();
    });
    return list;
  },
});
defineExpose({
  reload,
  setLoading,
  setTableData,
  setPagination,
  insertTableDataRecord,
  updateTableDataRecord,
  deleteTableDataRecord,
  getFetchParams,
  clearSelectedRowKeys,
  redoHeight,
  getSelectRowKeys,
  getSelectRows,
});

// 表格子表类型
const getChildTableStyle = computed(() => (props.columnData.type == 3 || props.columnData.type == 5 ? 1 : props.columnData.childTableStyle));
// 表格rowKey
const getRowKey = computed(() => (props.config.webType == 4 && props.columnData.viewKey ? props.columnData.viewKey : 'id'));
// 表格绑定数据
const getTableBindValue = computed(() => {
  // type,format 跟vxe-table 有冲突
  const columns = unref(props.columns).map((o) => {
    const obj = { ...omit(o, ['type', 'format']) };
    if (obj?.children?.length) {
      obj.children = obj.children.map((e) => ({ ...omit(e, ['type', 'format']) }));
    }
    return obj;
  });
  if (props.config.enableFlow) {
    const boo = columns.some((o) => o.dataIndex === 'flowState');
    if (!boo)
      columns.push({
        title: $t('component.table.status'),
        dataIndex: 'flowState',
        width: 100,
        align: 'center',
        fixed: columns.some((o) => o.fixed == 'right') ? 'right' : '',
        slots: { default: 'flowState' },
      });
  }
  const defaultSortConfig = (props.columnData.defaultSortConfig || []).map((o) => (o.sort === 'desc' ? '-' : '') + o.field);
  const data: any = {
    pagination: unref(props.pagination),
    searchInfo: unref(props.searchInfo),
    defSort: { sidx: defaultSortConfig.join(',') },
    sortConfig: { multiple: true },
    sortFn: (sortInfo: SorterResult | SorterResult[]) => {
      if (Array.isArray(sortInfo)) {
        const sortList = sortInfo.map((o) => (o.order === 'desc' ? '-' : '') + o.field);
        return { sidx: sortList.join(',') };
      } else {
        const { field, order } = sortInfo;
        return field && order ? { sidx: (order === 'desc' ? '-' : '') + field } : {};
      }
    },
    columns,
    // 有子表且子表折叠展示
    showExpandColumn: unref(getChildTableStyle) == 2 && [1, 2].includes(props.columnData.type) && !!props.childColumnList.length,
    clearSelectOnPageChange: true,
    showOverflow: false,
    isTreeTable: [3, 5].includes(props.columnData.type),
    border: (unref(getChildTableStyle) != 2 && !!props.childColumnList?.length) || !!props.columnData.complexHeaderList?.length,
    showFooter: props.columnData.showSummary && [1, 2, 4].includes(props.columnData.type),
    columnConfig: {
      resizable: !!props.columnData.resizable,
    },
    rowKey: unref(getRowKey),
  };
  // 行内编辑且不带流程序号加插槽
  if (props.columnData.type === 4 && !props.config.enableFlow) data.indexColumnProps = { slots: { default: 'editIndex' } };
  // 有子表且子表分组展示
  if (unref(getChildTableStyle) === 1 && props.childColumnList.length) data.spanMethod = spanMethod;
  // 列表合计
  if (props.columnData.showSummary) data.footerMethod = footerMethod;
  // 批量
  if (unref(props.hasBatchBtn)) data.rowSelection = { type: 'checkbox' };
  // 计算按钮长度
  if (props.columnBtnsList.length || props.customColumnBtnsList.length) {
    let customWidth = props.customColumnBtnsList.length ? 50 : 0;
    if (props.columnData.type == 4 && props.config.enableFlow) customWidth += 50;
    const columnBtnsLen = props.columnBtnsList.length;
    const actionWidth = columnBtnsLen ? columnBtnsLen * 50 + customWidth : customWidth + 20;
    data.actionColumn = {
      width: actionWidth,
      title: $t('component.table.action'),
      dataIndex: 'action',
      fixed: 'right',
    };
  }
  // 行样式
  if (state.rowStyle) data.rowStyle = state.rowStyle;
  // 单元格样式
  if (state.cellStyle) data.cellStyle = state.cellStyle;
  return data;
});
// 表格合计列数据
const getSummaryColumn = computed(() => {
  let defaultColumns = unref(props.columns);
  // 处理列固定
  if (state.columnSettingList?.length) {
    for (const defaultColumn of defaultColumns) {
      inner: for (let j = 0; j < state.columnSettingList.length; j++) {
        if (defaultColumn.dataIndex === state.columnSettingList[j].dataIndex) {
          defaultColumn.fixed = state.columnSettingList[j].fixed;
          defaultColumn.visible = state.columnSettingList[j].visible;
          break inner;
        }
      }
    }
    defaultColumns = defaultColumns.filter((o) => o.visible);
  }
  const columns: any[] = [];
  for (const e of defaultColumns) {
    if (e.kingcmaioaKey === 'table' || e.kingcmaioaKey === 'complexHeader') {
      if (e.children?.length) columns.push(...e.children);
    } else {
      columns.push(e);
    }
    if (e.fixed && e.children?.length) {
      for (let j = 0; j < e.children.length; j++) {
        e.children[j].fixed = e.fixed;
      }
    }
  }
  const leftFixedList = columns.filter((o) => o.fixed === 'left');
  const rightFixedList = columns.filter((o) => o.fixed === 'right');
  const noFixedList = columns.filter((o) => o.fixed !== 'left' && o.fixed !== 'right');
  return [...leftFixedList, ...noFixedList, ...rightFixedList];
});
// 表格合并
function spanMethod({ column }) {
  for (let i = 0; i < props.mergeList.length; i++) {
    if (column.property == props.mergeList[i].prop) {
      return { rowspan: props.mergeList[i].rowspan, colspan: props.mergeList[i].colspan };
    }
  }
}
// 列表合计
function footerMethod({ columns, data }) {
  const isSummary = (key) => props.columnData.summaryField.includes(key);
  const useThousands = (key) => unref(getSummaryColumn).some((o) => o.__vModel__ === key && o.thousands);
  return [
    columns.map((column, columnIndex) => {
      if (columnIndex === 0) return '合计';
      if (!data.length) return '';
      let sumVal = data.reduce((sum, d) => sum + getCmpValOfRow(d, column.property), 0);
      if (!isSummary(column.property)) sumVal = '';
      sumVal = Number.isNaN(sumVal) ? '' : sumVal;
      const realVal = sumVal && !Number.isInteger(sumVal) ? Number(sumVal).toFixed(2) : sumVal;
      sumVal = useThousands(column.property) ? thousandsFormat(realVal) : realVal;
      return sumVal;
    }),
  ];
}
function getCmpValOfRow(row, key) {
  const isSummary = (key) => props.columnData.summaryField.includes(key);
  if (!props.columnData.summaryField.length || !isSummary(key)) return 0;
  const target = row[key];
  if (!target) return 0;
  const data = Number.isNaN(target) ? 0 : Number(target);
  return data;
}
// 行内编辑打开行表单
function handleRowForm(record) {
  let fields: any[] = [];
  for (let i = 0; i < unref(props.columns).length; i++) {
    const e = unref(props.columns)[i];
    if (e.children?.length) {
      for (let j = 0; j < e.children.length; j++) {
        const o = e.children[j];
        o.__config__.span = 24;
        o.__config__.label = o.label;
        fields.push(toRaw(o));
      }
    } else {
      e.__config__.span = 24;
      e.__config__.label = e.label;
      fields.push(toRaw(e));
    }
  }
  fields = fields.map((o) => {
    if (o.__config__?.templateJson && o.__config__?.templateJson.length) {
      o.__config__.templateJson = o.__config__.templateJson.map((o) => ({ ...o, relationField: o.sourceType == 1 ? '' : o.relationField }));
    }
    if (o.templateJson && o.templateJson.length) {
      o.templateJson = o.templateJson.map((o) => ({ ...o, relationField: o.sourceType == 1 ? '' : o.relationField }));
    }
    return o;
  });
  const data = {
    id: record.id,
    formConf: { fields, popupType: 'general' },
    modelId: props.modelId,
    isPreview: props.isPreview,
    isDataManage: props.isDataManage,
    useFormPermission: props.columnData.useFormPermission,
    showMoreBtn: false,
    menuId: props.searchInfo.menuId,
    allList: state.cacheList,
    formData: record,
  };
  emit('openForm', data);
}
// 列表按钮
function getTableActions(record, index): ActionItem[] {
  const list = props.columnBtnsList.map((o) => {
    const item: ActionItem = {
      label: o.labelI18nCode ? $t(o.labelI18nCode, o.label) : o.label,
      onClick: columnBtnsHandle.bind(null, o.value, record),
    };
    if (o.value === 'remove') item.color = 'error';
    if (props.config.enableFlow) {
      if (o.value === 'edit') item.disabled = ![0, 8, 9].includes(record.flowState);
      if (o.value === 'remove') item.disabled = ![0, 9].includes(record.flowState);
      if (o.value === 'detail') item.disabled = !record.flowState;
    } else {
      item.disabled = getBtnDisabled({ row: record, rowIndex: index, onlineUtils }, o);
    }
    return item;
  });
  if (record.rowEdit) {
    const editBtnList: ActionItem[] = [
      { label: $t('common.saveText'), onClick: saveForRowEdit.bind(null, record, 0) },
      { label: $t('common.cancelText'), color: 'error', onClick: cancelRowEdit.bind(null, record, index) },
    ];
    if (props.config.enableFlow) {
      editBtnList.push({ label: $t('common.submitText'), onClick: submitForRowEdit.bind(null, record) });
    }
    return editBtnList;
  }
  return list;
}
// 列表更多按钮
function getDropDownActions(record, index): ActionItem[] {
  const list = props.customColumnBtnsList.map((o) => {
    const item: ActionItem = {
      label: o.labelI18nCode ? $t(o.labelI18nCode, o.label) : o.label,
      onClick: customBtnsHandle.bind(null, o, record, index),
    };
    item.disabled = getBtnDisabled({ row: record, rowIndex: index, onlineUtils }, o);
    return item;
  });
  return list;
}
// 执行表格加载完成脚本
function setTableLoadFunc() {
  const parameter = { data: state.cacheList, tableRef: tableRef.value, onlineUtils };
  const func: any = getScriptFunc(props.columnData.funcs.afterOnload);
  if (!func) return;
  func(parameter);
}
// 顶部按钮点击事件
function headBtnsHandle(key) {
  emit('headBtnsHandle', key, state.cacheList);
}
// 行按钮点击事件
function columnBtnsHandle(key, record) {
  emit('columnBtnsHandle', key, record, state.cacheList);
}
// 行自定义按钮点击事件
function customBtnsHandle(item, record, index) {
  emit('customBtnsHandle', item, record, index);
}
// 顶部自定义按钮点击事件
function headCustomBtnsHandle(item) {
  emit('headCustomBtnsHandle', item);
}
// 高级查询
function superQueryHandle() {
  emit('superQueryHandle');
}
// 关联表单跳转详情
function toDetail(modelId, id, propsValue) {
  emit('toDetail', modelId, id, propsValue);
}
// 行内编辑保存
function saveForRowEdit(record, status = 0, candidateData: any = null) {
  emit('saveForRowEdit', record, status, candidateData);
}
// 行内编辑提交
function submitForRowEdit(record) {
  emit('submitForRowEdit', record);
}
// 视图选择
function handleViewClick(item) {
  emit('handleViewClick', item);
}
// 初始化视图列表
function initViewList() {
  emit('initViewList');
}
// 行内编辑取消
function cancelRowEdit(record, index) {
  const id = !record.id || record.id === 'kingcmaioaAdd' ? '' : record.id;
  if (!id) return deleteTableDataRecord('kingcmaioaAdd');
  record.rowEdit = false;
  const item = cloneDeep(state.cacheList[index]);
  updateTableDataRecord(item.id, item);
}
// 子表展开
function toggleExpand(row, field) {
  row[field] = !row[field];
}
// 列设置
function handleColumnChange(data) {
  state.columnSettingList = data;
}
// 列宽拖拽
function handleColumnResizableChange({ resizeColumn, resizeWidth }) {
  if (!resizeColumn.field || !resizeColumn.field.includes('-')) return;
  const tableVModel = resizeColumn.field.split('-')[0];
  setTimeout(() => {
    for (let i = 0; i < props.childColumnList.length; i++) {
      const element = props.childColumnList[i];
      if (element.prop == tableVModel) {
        for (let j = 0; j < element.children.length; j++) {
          const item = element.children[j];
          if (item.prop == resizeColumn.field) {
            item.width = resizeWidth;
            return;
          }
        }
      }
    }
  }, 0);
}
// 行内编辑获取选项
function buildOptions() {
  const loop = (list) => {
    for (const cur of list) {
      if (cur.children?.length) loop(cur.children);
      const config = cur.__config__;
      if (!config) continue;
      if (dyOptionsList.includes(config.kingcmaioaKey)) {
        const index = props.allColumns.findIndex((o) => o.id === cur.id);
        if (config.dataType === 'dictionary' && config.dictionaryType) {
          cur.options = [];
          if (index !== -1) props.allColumns[index].options = [];
          baseStore.getDicDataSelector(config.dictionaryType).then((res) => {
            cur.options = res;
            if (index !== -1) props.allColumns[index].options = res;
          });
        }
        if (config.dataType === 'dynamic' && config.propsUrl) {
          cur.options = [];
          if (index !== -1) props.allColumns[index].options = [];
          const query = { paramList: config.templateJson || [] };
          getDatasetRes(config.propsUrl, query).then((res) => {
            cur.options = Array.isArray(res.data?.list) ? res.data.list : [];
            if (index !== -1) props.allColumns[index].options = cur.options;
          });
        }
      }
    }
  };
  loop(props.columns);
}
function init() {
  if (props.columnData.funcs.rowStyle) state.rowStyle = getScriptFunc(props.columnData.funcs.rowStyle) || null;
  if (props.columnData.funcs.cellStyle) state.cellStyle = getScriptFunc(props.columnData.funcs.cellStyle) || null;
  if (props.columnData.type == 4) buildOptions();
}

onMounted(() => {
  init();
});
</script>

<template>
  <BasicVxeTable
    @register="registerTable"
    v-bind="getTableBindValue"
    ref="tableRef"
    @columns-change="handleColumnChange"
    @column-resizable-change="handleColumnResizableChange">
    <template #tableTitle>
      <a-button
        v-for="item in headerBtnsList"
        :key="item.value"
        :type="item.value === 'add' ? 'primary' : 'link'"
        :pre-icon="item.icon"
        @click="headBtnsHandle(item.value)">
        {{ item.labelI18nCode ? $t(item.labelI18nCode, item.label) : item.label }}
      </a-button>
      <a-button v-for="item in customHeaderBtnsList" :key="item.value" type="link" :pre-icon="item.event?.btnIcon" @click="headCustomBtnsHandle(item)">
        {{ item.labelI18nCode ? $t(item.labelI18nCode, item.label) : item.label }}
      </a-button>
    </template>
    <template #toolbar v-if="columnData.hasSuperQuery && config.webType != '4'">
      <a-tooltip placement="top">
        <template #title>
          <span>{{ $t('common.superQuery') }}</span>
        </template>
        <FilterOutlined @click="superQueryHandle" />
      </a-tooltip>
    </template>
    <template #toolbarAfter v-if="!isDataManage && !isPreview">
      <ViewList :menu-id="searchInfo.menuId" :view-list="viewList" @item-click="handleViewClick" @reload="initViewList" />
      <ViewSetting :menu-id="searchInfo.menuId" :view-list="viewList" :current-view="currentView" @reload="initViewList" />
    </template>
    <template #expandedRowRender="{ record }" v-if="[1, 2].includes(columnData.type) && getChildTableStyle === 2 && childColumnList.length">
      <a-tabs size="small">
        <a-tab-pane v-for="(child, cIndex) in childColumnList" :tab="child.label" :label="child.label" :key="cIndex">
          <VxeGrid size="small" :data="record[child.prop]" :columns="child.children" :show-overflow="!!columnData.showOverflow" :min-height="0">
            <template #[column.dataIndex]="{ row: childRecord }" v-for="column in child.children" :key="column.dataIndex">
              <template v-if="column.kingcmaioaKey === 'relationForm'">
                <p class="link-text" @click="toDetail(column.modelId, childRecord[`${column.dataIndex}_kingcmaioaId`], column.propsValue)">
                  {{ childRecord[column.dataIndex] }}
                </p>
              </template>
              <template v-if="column.kingcmaioaKey === 'inputNumber'">
                <kingcmaioa-input-number
                  v-model:value="childRecord[column.dataIndex]"
                  :precision="column.precision"
                  :thousands="column.thousands"
                  disabled
                  detailed />
              </template>
              <template v-if="column.kingcmaioaKey === 'calculate'">
                <kingcmaioa-calculate
                  v-model:value="childRecord[column.dataIndex]"
                  :is-storage="column.isStorage"
                  :precision="column.precision"
                  :thousands="column.thousands"
                  :round-type="column.roundType"
                  :type="column.type"
                  :date-cal-config="column.dateCalConfig"
                  detailed />
              </template>
              <template v-if="column.kingcmaioaKey === 'sign'">
                <kingcmaioa-sign v-model:value="childRecord[column.dataIndex]" detailed />
              </template>
              <template v-if="column.kingcmaioaKey === 'signature'">
                <kingcmaioa-signature v-model:value="childRecord[column.dataIndex]" detailed />
              </template>
              <template v-if="column.kingcmaioaKey === 'rate'">
                <kingcmaioa-rate v-model:value="childRecord[column.dataIndex]" :count="column.count" :allow-half="column.allowHalf" disabled />
              </template>
              <template v-if="column.kingcmaioaKey === 'slider'">
                <kingcmaioa-slider
                v-model:value="childRecord[column.dataIndex]"
                :min="column.min"
                :max="column.max"
                :step="column.step"
                :active-color="column.activeColor"
                :track-color="column.trackColor"
                :text-color="column.textColor"
                :show-percent="column.showPercent !== false"
                :bar-height="column.barHeight"
                disabled />
              </template>
              <template v-if="column.kingcmaioaKey === 'uploadImg'">
                <kingcmaioa-upload-img v-model:value="childRecord[column.dataIndex]" disabled detailed simple v-if="childRecord[column.dataIndex]?.length" />
              </template>
              <template v-if="column.kingcmaioaKey === 'uploadFile'">
                <kingcmaioa-upload-file v-model:value="childRecord[column.dataIndex]" disabled detailed simple v-if="childRecord[column.dataIndex]?.length" />
              </template>
              <template v-if="column.kingcmaioaKey === 'input'">
                <kingcmaioa-input
                  v-model:value="childRecord[column.dataIndex]"
                  :use-mask="column.useMask"
                  :mask-config="column.maskConfig"
                  :show-overflow="columnData.showOverflow"
                  detailed />
              </template>
            </template>
          </VxeGrid>
        </a-tab-pane>
      </a-tabs>
    </template>
    <!-- 行内编辑且不带流程序号加插槽 -->
    <template #editIndex="{ record, index }">
      <div class="edit-row-action">
        <span class="edit-row-index">{{ index + 1 }}</span>
        <i class="ym-custom ym-custom-arrow-expand" @click="handleRowForm(record)"></i>
      </div>
    </template>
    <template #[column.prop]="{ record }" v-for="column in allColumns" :key="column.prop">
      <template v-if="columnData.type === 4">
        <template v-if="record.rowEdit">
          <template v-if="column.kingcmaioaKey === 'inputNumber'">
            <kingcmaioa-input-number
              v-model:value="record[column.prop]"
              :placeholder="column.placeholder"
              :min="column.min"
              :max="column.max"
              :step="column.step"
              :controls="column.controls"
              :addon-before="column.addonBefore"
              :addon-after="column.addonAfter"
              :precision="column.precision"
              :thousands="column.thousands"
              :disabled="column.disabled"
              :key="`editInputNumber${column.prop}`" />
          </template>
          <template v-else-if="column.kingcmaioaKey === 'calculate'">
            <kingcmaioa-calculate
              v-model:value="record[column.prop]"
              :is-storage="column.isStorage"
              :precision="column.precision"
              :thousands="column.thousands"
              :round-type="column.roundType"
              :type="column.type"
              :date-cal-config="column.dateCalConfig"
              detailed />
          </template>
          <template v-else-if="column.kingcmaioaKey === 'rate'">
            <kingcmaioa-rate v-model:value="record[column.prop]" :count="column.count" :allow-half="column.allowHalf" :disabled="column.disabled" />
          </template>
          <template v-else-if="column.kingcmaioaKey === 'slider'">
            <kingcmaioa-slider
            v-model:value="record[column.prop]"
            :min="column.min"
            :max="column.max"
            :step="column.step"
            :active-color="column.activeColor"
            :track-color="column.trackColor"
            :text-color="column.textColor"
            :show-percent="column.showPercent !== false"
            :bar-height="column.barHeight"
            :disabled="column.disabled" />
          </template>
          <template v-else-if="column.kingcmaioaKey === 'uploadImg'">
            <kingcmaioa-upload-img
              v-model:value="record[column.prop]"
              :file-size="column.fileSize"
              :size-unit="column.sizeUnit"
              :button-text="column.buttonText"
              :limit="column.limit"
              :path-type="column.pathType"
              :sort-rule="column.sortRule"
              :time-format="column.timeFormat"
              :folder="column.folder"
              :tip-text="column.tipText"
              :show-type="column.showType"
              :disabled="column.disabled" />
          </template>
          <template v-else-if="column.kingcmaioaKey === 'uploadFile'">
            <kingcmaioa-upload-file
              v-model:value="record[column.prop]"
              :accept="column.accept"
              :file-size="column.fileSize"
              :size-unit="column.sizeUnit"
              :button-text="column.buttonText"
              :limit="column.limit"
              :path-type="column.pathType"
              :sort-rule="column.sortRule"
              :time-format="column.timeFormat"
              :folder="column.folder"
              :tip-text="column.tipText"
              :show-type="column.showType"
              :disabled="column.disabled" />
          </template>
          <template v-else-if="column.kingcmaioaKey === 'switch'">
            <kingcmaioa-switch v-model:value="record[column.prop]" :disabled="column.disabled" />
          </template>
          <template v-else-if="column.kingcmaioaKey === 'timePicker'">
            <kingcmaioa-time-picker
              v-model:value="record[column.prop]"
              :format="column.format"
              :start-time="column.startTime"
              :end-time="column.endTime"
              :placeholder="column.placeholder"
              :allow-clear="column.clearable"
              :disabled="column.disabled" />
          </template>
          <template v-else-if="column.kingcmaioaKey === 'datePicker'">
            <kingcmaioa-date-picker
              v-model:value="record[column.prop]"
              :format="column.format"
              :start-time="column.startTime"
              :end-time="column.endTime"
              :allow-clear="column.clearable"
              :placeholder="column.placeholder"
              :disabled="column.disabled" />
          </template>
          <template v-else-if="column.kingcmaioaKey === 'organizeSelect'">
            <kingcmaioa-organize-select
              v-model:value="record[column.prop]"
              :placeholder="column.placeholder"
              :multiple="column.multiple"
              :allow-clear="column.clearable"
              :disabled="column.disabled"
              :select-type="column.selectType"
              :able-ids="column.ableIds" />
          </template>
          <template v-else-if="column.kingcmaioaKey === 'roleSelect'">
            <kingcmaioa-role-select
              v-model:value="record[column.prop]"
              :placeholder="column.placeholder"
              :multiple="column.multiple"
              :allow-clear="column.clearable"
              :disabled="column.disabled"
              :select-type="column.selectType"
              :able-ids="column.ableIds" />
          </template>
          <template v-else-if="column.kingcmaioaKey === 'groupSelect'">
            <kingcmaioa-group-select
              v-model:value="record[column.prop]"
              :placeholder="column.placeholder"
              :multiple="column.multiple"
              :allow-clear="column.clearable"
              :disabled="column.disabled"
              :select-type="column.selectType"
              :able-ids="column.ableIds" />
          </template>
          <template v-else-if="column.kingcmaioaKey === 'posSelect'">
            <kingcmaioa-pos-select
              v-model:value="record[column.prop]"
              :placeholder="column.placeholder"
              :multiple="column.multiple"
              :allow-clear="column.clearable"
              :disabled="column.disabled"
              :select-type="column.selectType"
              :able-ids="column.ableIds" />
          </template>
          <template v-else-if="column.kingcmaioaKey === 'userSelect'">
            <kingcmaioa-user-select
              v-model:value="record[column.prop]"
              :placeholder="column.placeholder"
              :multiple="column.multiple"
              :allow-clear="column.clearable"
              :disabled="column.disabled"
              :select-type="['all', 'custom'].includes(column.selectType) ? column.selectType : 'all'"
              :able-ids="column.ableIds" />
          </template>
          <template v-else-if="column.kingcmaioaKey === 'usersSelect'">
            <kingcmaioa-users-select
              v-model:value="record[column.prop]"
              :placeholder="column.placeholder"
              :allow-clear="column.clearable"
              :disabled="column.disabled" />
          </template>
          <template v-else-if="column.kingcmaioaKey === 'areaSelect'">
            <kingcmaioa-area-select
              v-model:value="record[column.prop]"
              :level="column.level"
              :placeholder="column.placeholder"
              :multiple="column.multiple"
              :allow-clear="column.clearable"
              :disabled="column.disabled" />
          </template>
          <template v-else-if="['select', 'radio', 'checkbox'].includes(column.kingcmaioaKey)">
            <kingcmaioa-select
              v-model:value="record[column.prop]"
              :placeholder="column.placeholder"
              :multiple="column.multiple || column.kingcmaioaKey === 'checkbox'"
              :allow-clear="column.clearable || ['radio', 'checkbox'].includes(column.kingcmaioaKey)"
              :show-search="column.filterable"
              :disabled="column.disabled"
              :options="column.options"
              :field-names="column.props" />
          </template>
          <template v-else-if="column.kingcmaioaKey === 'cascader'">
            <kingcmaioa-cascader
              v-model:value="record[column.prop]"
              :placeholder="column.placeholder"
              :multiple="column.multiple"
              :allow-clear="column.clearable"
              :show-search="column.filterable"
              :disabled="column.disabled"
              :options="column.options"
              :field-names="column.props"
              :show-all-levels="column.showAllLevels" />
          </template>
          <template v-else-if="column.kingcmaioaKey === 'treeSelect'">
            <kingcmaioa-tree-select
              v-model:value="record[column.prop]"
              :placeholder="column.placeholder"
              :multiple="column.multiple"
              :allow-clear="column.clearable"
              :show-search="column.filterable"
              :disabled="column.disabled"
              :options="column.options"
              :field-names="column.props" />
          </template>
          <template v-else-if="column.kingcmaioaKey === 'relationForm'">
            <KingcmaioaRelationForm
              v-model:value="record[column.prop]"
              :placeholder="column.placeholder"
              :allow-clear="column.clearable"
              :disabled="column.disabled"
              :model-id="column.modelId"
              :column-options="column.columnOptions"
              :relation-field="column.relationField"
              :has-page="column.hasPage"
              :page-size="column.pageSize"
              :popup-type="column.popupType"
              :popup-title="column.popupTitle"
              :popup-width="column.popupWidth"
              :props-value="column.propsValue"
              :query-type="column.queryType" />
          </template>
          <template v-else-if="column.kingcmaioaKey === 'popupSelect' || column.kingcmaioaKey === 'popupTableSelect'">
            <kingcmaioa-popup-select
              v-model:value="record[column.prop]"
              :placeholder="column.placeholder"
              :multiple="column.multiple"
              :allow-clear="column.clearable"
              :disabled="column.disabled"
              :interface-id="column.interfaceId"
              :template-json="column.templateJson"
              :column-options="column.columnOptions"
              :props-value="column.propsValue"
              :relation-field="column.relationField"
              :has-page="column.hasPage"
              :page-size="column.pageSize"
              :popup-type="column.popupType"
              :popup-title="column.popupTitle"
              :popup-width="column.popupWidth" />
          </template>
          <template v-else-if="column.kingcmaioaKey === 'autoComplete'">
            <kingcmaioa-auto-complete
              v-model:value="record[column.prop]"
              :placeholder="column.placeholder"
              :allow-clear="column.clearable"
              :disabled="column.disabled"
              :interface-id="column.interfaceId"
              :relation-field="column.relationField"
              :template-json="column.templateJson"
              :total="column.total" />
          </template>
          <template v-else-if="['input', 'textarea'].includes(column.kingcmaioaKey)">
            <kingcmaioa-input
              v-model:value="record[column.prop]"
              :placeholder="column.placeholder"
              :allow-clear="column.clearable"
              :disabled="column.disabled"
              :readonly="column.readonly"
              :prefix-icon="column.prefixIcon"
              :suffix-icon="column.suffixIcon"
              :addon-before="column.addonBefore"
              :addon-after="column.addonAfter"
              :maxlength="column.maxlength"
              :show-count="column.showCount"
              :show-password="column.showPassword" />
          </template>
          <template v-else-if="column.kingcmaioaKey === 'location'">
            <kingcmaioa-location
              v-model:value="record[column.prop]"
              :auto-location="column.autoLocation"
              :enable-location-scope="column.enableLocationScope"
              :adjustment-scope="column.adjustmentScope"
              :enable-desktop-location="column.enableDesktopLocation"
              :location-scope="column.locationScope"
              :clearable="column.clearable"
              :disabled="column.disabled" />
          </template>
          <template v-else-if="column.kingcmaioaKey === 'sign'">
            <kingcmaioa-sign v-model:value="record[column.prop]" :is-invoke="column.isInvoke" :disabled="column.disabled" />
          </template>
          <template v-else-if="column.kingcmaioaKey === 'signature'">
            <kingcmaioa-signature v-model:value="record[column.prop]" :able-ids="column.ableIds" :disabled="column.disabled" />
          </template>
          <template v-else-if="systemComponentsList.includes(column.kingcmaioaKey)">
            {{ record[`${column.prop}_name`] || record[column.prop] }}
          </template>
          <template v-else-if="ocrList.includes(column.kingcmaioaKey)">
            <kingcmaioa-ocr v-model:value="record[column.prop]" :disabled="column.disabled" />
          </template>
          <template v-else>
            {{ record[column.prop] }}
          </template>
        </template>
        <template v-else>
          <template v-if="column.kingcmaioaKey === 'inputNumber'">
            <kingcmaioa-input-number v-model:value="record[`${column.prop}_name`]" :precision="column.precision" :thousands="column.thousands" disabled detailed />
          </template>
          <template v-else-if="column.kingcmaioaKey === 'calculate'">
            <kingcmaioa-calculate
              v-model:value="record[`${column.prop}_name`]"
              :is-storage="column.isStorage"
              :precision="column.precision"
              :thousands="column.thousands"
              :round-type="column.roundType"
              :type="column.type"
              :date-cal-config="column.dateCalConfig"
              detailed />
          </template>
          <template v-else-if="column.kingcmaioaKey === 'sign'">
            <kingcmaioa-sign v-model:value="record[`${column.prop}_name`]" detailed />
          </template>
          <template v-else-if="column.kingcmaioaKey === 'signature'">
            <kingcmaioa-signature v-model:value="record[`${column.prop}_name`]" detailed />
          </template>
          <template v-else-if="column.kingcmaioaKey === 'rate'">
            <kingcmaioa-rate v-model:value="record[`${column.prop}_name`]" :count="column.count" :allow-half="column.allowHalf" disabled />
          </template>
          <template v-else-if="column.kingcmaioaKey === 'slider'">
            <kingcmaioa-slider
            v-model:value="record[`${column.prop}_name`]"
            :min="column.min"
            :max="column.max"
            :step="column.step"
            :active-color="column.activeColor"
            :track-color="column.trackColor"
            :text-color="column.textColor"
            :show-percent="column.showPercent !== false"
            :bar-height="column.barHeight"
            disabled />
          </template>
          <template v-else-if="column.kingcmaioaKey === 'uploadImg'">
            <kingcmaioa-upload-img v-model:value="record[`${column.prop}_name`]" disabled detailed simple v-if="record[column.prop]?.length" />
          </template>
          <template v-else-if="column.kingcmaioaKey === 'uploadFile'">
            <kingcmaioa-upload-file v-model:value="record[`${column.prop}_name`]" disabled detailed simple v-if="record[column.prop]?.length" />
          </template>
          <template v-else-if="ocrList.includes(column.kingcmaioaKey)">
            <kingcmaioa-ocr v-model:value="record[column.prop]" disabled v-if="record[column.prop]" />
          </template>
          <template v-else-if="column.kingcmaioaKey === 'input'">
            <kingcmaioa-input
              v-model:value="record[`${column.prop}_name`]"
              :use-mask="column.useMask"
              :mask-config="column.maskConfig"
              :show-overflow="columnData.showOverflow"
              detailed />
          </template>
          <template v-else-if="column.kingcmaioaKey === 'relationForm'">
            <p class="link-text" @click="toDetail(column.modelId, record[`${column.prop}_kingcmaioaId`], column.propsValue)">
              {{ record[`${column.prop}_name`] || record[column.prop] }}
            </p>
          </template>
          <template v-else-if="['select', 'radio', 'checkbox'].includes(column.kingcmaioaKey)">
            <SelectOptionTags
              :value="record[`${column.prop}_name`] || record[column.prop]"
              :raw-value="record[column.prop]"
              :options="column.options"
              :field-names="column.props" />
          </template>
          <template v-else-if="['userSelect', 'createUser', 'modifyUser'].includes(column.kingcmaioaKey)">
            <UserSelectTags
              :value="record[`${column.prop}_name`] || record[column.prop]"
              :ids="record[`${column.prop}_kingcmaioaId`] ?? record[column.prop]" />
          </template>
          <template v-else>
            {{ record[`${column.prop}_name`] || record[column.prop] }}
          </template>
        </template>
      </template>
      <template v-else>
        <template v-if="!record.top">
          <template v-if="column.kingcmaioaKey === 'inputNumber'">
            <kingcmaioa-input-number v-model:value="record[column.prop]" :precision="column.precision" :thousands="column.thousands" disabled detailed />
          </template>
          <template v-else-if="column.kingcmaioaKey === 'calculate'">
            <kingcmaioa-calculate
              v-model:value="record[column.prop]"
              :is-storage="column.isStorage"
              :precision="column.precision"
              :thousands="column.thousands"
              :type="column.type"
              :date-cal-config="column.dateCalConfig"
              :round-type="column.roundType"
              detailed />
          </template>
          <template v-else-if="column.kingcmaioaKey === 'sign'">
            <kingcmaioa-sign v-model:value="record[column.prop]" detailed />
          </template>
          <template v-else-if="column.kingcmaioaKey === 'signature'">
            <kingcmaioa-signature v-model:value="record[column.prop]" detailed />
          </template>
          <template v-else-if="column.kingcmaioaKey === 'rate'">
            <kingcmaioa-rate v-model:value="record[column.prop]" :count="column.count" :allow-half="column.allowHalf" disabled />
          </template>
          <template v-else-if="column.kingcmaioaKey === 'slider'">
            <kingcmaioa-slider
            v-model:value="record[column.prop]"
            :min="column.min"
            :max="column.max"
            :step="column.step"
            :active-color="column.activeColor"
            :track-color="column.trackColor"
            :text-color="column.textColor"
            :show-percent="column.showPercent !== false"
            :bar-height="column.barHeight"
            disabled />
          </template>
          <template v-else-if="column.kingcmaioaKey === 'uploadImg'">
            <kingcmaioa-upload-img v-model:value="record[column.prop]" disabled detailed simple v-if="record[column.prop]?.length" />
          </template>
          <template v-else-if="column.kingcmaioaKey === 'uploadFile'">
            <kingcmaioa-upload-file v-model:value="record[column.prop]" disabled detailed simple v-if="record[column.prop]?.length" />
          </template>
          <template v-else-if="ocrList.includes(column.kingcmaioaKey)">
            <kingcmaioa-ocr v-model:value="record[column.prop]" disabled v-if="record[column.prop]" />
          </template>
          <template v-else-if="column.kingcmaioaKey === 'input'">
            <kingcmaioa-input
              v-model:value="record[column.prop]"
              :use-mask="column.useMask"
              :mask-config="column.maskConfig"
              :show-overflow="columnData.showOverflow"
              detailed />
          </template>
          <template v-else-if="column.kingcmaioaKey === 'relationForm'">
            <p class="link-text" @click="toDetail(column.modelId, record[`${column.prop}_kingcmaioaId`], column.propsValue)">
              {{ record[column.prop] || record[column.prop] }}
            </p>
          </template>
          <template v-else-if="['select', 'radio', 'checkbox'].includes(column.kingcmaioaKey)">
            <SelectOptionTags :value="record[column.prop]" :options="column.options" :field-names="column.props" />
          </template>
          <template v-else-if="['userSelect', 'createUser', 'modifyUser'].includes(column.kingcmaioaKey)">
            <UserSelectTags
              :value="record[`${column.prop}_name`] || record[column.prop]"
              :ids="record[`${column.prop}_kingcmaioaId`]" />
          </template>
          <template v-else-if="systemComponentsList.includes(column.kingcmaioaKey)">
            {{ record[`${column.prop}_name`] || record[column.prop] }}
          </template>
          <template v-else>
            {{ record[column.prop] }}
          </template>
        </template>
        <template v-else>{{ record[column.prop] }}</template>
      </template>
    </template>
    <template #[item.dataIndex]="{ record }" v-for="(item, index) in childColumnList" :key="item.dataIndex">
      <ChildTableColumn
        :data="record[item.prop]"
        :head="item.children"
        @toggle-expand="toggleExpand(record, `${item.prop}Expand`)"
        @to-detail="toDetail"
        :expand="record[`${item.prop}Expand`]"
        :show-overflow="columnData.showOverflow"
        :key="index" />
    </template>
    <template #flowState="{ record }">
      <KingcmaioaTextTag
        :content="getFlowStatusContent(record.flowState)"
        :color="getFlowStatusColor(record.flowState)"
        v-if="config.enableFlow == 1 && (!record.top || columnData.type == 5)" />
    </template>
    <template #action="{ record, index }">
      <TableAction
        :actions="getTableActions(record, index)"
        :drop-down-actions="getDropDownActions(record, index)"
        v-if="!record.top || columnData.type == 5" />
    </template>
  </BasicVxeTable>
</template>
