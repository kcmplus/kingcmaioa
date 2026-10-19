<script lang="ts" setup>
import type { TreeActionType } from '@kingcmaioa/ui';

import { computed, markRaw, nextTick, onMounted, provide, reactive, ref, toRaw, toRefs, unref } from 'vue';
import { useRoute } from 'vue-router';

import { useMessage, usePermission } from '@kingcmaioa/hooks';
import { BasicLeftTree } from '@kingcmaioa/ui';
import { BasicForm, useForm } from '@kingcmaioa/ui/form';
import { useModal } from '@kingcmaioa/ui/modal';
import { usePopup } from '@kingcmaioa/ui/popup';
import { downloadByUrl, getDateTimeUnit, getScriptFunc, getTimeUnit } from '@kingcmaioa/utils';

import { useAccessStore, useUserStore } from '@vben/stores';

import dayjs from 'dayjs';
import { cloneDeep, omit } from 'lodash-es';

import { batchDelete, createModel, exportModel, getConfigData, getDataChange, getModelInfo, getViewList, launchFlow, updateModel } from '#/api/onlineDev/visualDev';
import { getOrganizeSelector, getOrgByOrganizeCondition } from '#/api/permission/organize';
import { getDataServiceRes } from '#/api/systemData/dataService';
import { getDatasetRes } from '#/api/systemData/dataset';
import { create as createFlowForm, getCandidates, update as updateFlowForm } from '#/api/workFlow/task';
import { ExportModal, ImportModal, SuperQueryModal } from '#/components/CommonModal';
import { dyOptionsList, overflowInvalidList, slotsList } from '#/components/FormGenerator/src/helper/config';
import { getFormFieldMap, mergeColumnFormProps } from '#/components/FormGenerator/src/helper/formFieldSync';
import { getSearchFormSchemas } from '#/components/FormGenerator/src/helper/transform';
import PrintBrowse from '#/components/PrintDesign/printBrowse/index.vue';
import PrintSelect from '#/components/PrintDesign/printSelect/index.vue';
import { $t } from '#/locales';
import { useBaseStore } from '#/store';
import { getLaunchFlowParamList, getParamList, onlineUtils } from '#/utils/kingcmaioa';
import FlowParser from '#/views/workFlow/components/FlowParser.vue';
import CandidateModal from '#/views/workFlow/components/modal/CandidateModal.vue';

import CardList from './components/CardList.vue';
import CustomForm from './components/CustomForm.vue';
import TableList from './components/TableList.vue';
import Detail from './detail/index.vue';
import Form from './Form.vue';

interface State {
  config: any;
  columnData: any;
  formConf: any;
  headerBtnsList: any[];
  columnBtnsList: any[];
  customHeaderBtnsList: any[];
  customColumnBtnsList: any[];
  columnOptions: any[];
  treeFieldNames: any;
  leftTreeData: any[];
  leftTreeLoading: boolean;
  isLeftTreeLazy: boolean;
  treeActiveId: string;
  treeActiveNodePath: any;
  columns: any[];
  allColumns: any[];
  complexColumns: any[];
  childColumnList: any[];
  mergeList: any[];
  exportList: any[];
  currRow: any;
  workFlowFormData: any;
  expandObj: any;
  columnSettingList: any[];
  searchSchemas: any[];
  treeRelationObj: any;
  treeQueryJson: any;
  leftTreeActiveInfo: any;
  tabActiveKey: any;
  tabList: any[];
  tabQueryJson: any;
  viewList: any[];
  currentView: any;
  componentView: any;
  showPage: boolean;
}

const props = defineProps(['config', 'modelId', 'isPreview', 'isDataManage']);
const route = useRoute();
const { hasBtnP } = usePermission();
const { createMessage, createConfirm } = useMessage();
const userStore = useUserStore();
const accessStore = useAccessStore();
const { permissionList } = accessStore;
const baseStore = useBaseStore();
const [registerFlowParser, { openPopup: openFlowParser }] = usePopup();
const [registerExportModal, { openModal: openExportModal, closeModal: closeExportModal, setModalProps: setExportModalProps }] = useModal();
const [registerImportModal, { openModal: openImportModal }] = useModal();
const [registerSuperQueryModal, { openModal: openSuperQuery }] = useModal();
const [registerCandidate, { openModal: openCandidateModal, closeModal: closeCandidateModal }] = useModal();
const [registerPrintSelect, { openModal: openPrintSelect }] = useModal();
const [registerPrintBrowse, { openModal: openPrintBrowse }] = useModal();
const leftTreeRef = ref<Nullable<TreeActionType>>(null);
const listRef = ref<any>(null);
const formRef = ref<any>(null);
const customFormRef = ref<any>(null);
const detailRef = ref<any>(null);
const searchInfo = reactive({
  modelId: '',
  menuId: '',
  queryJson: '',
  superQueryJson: '',
});
const state = reactive<State>({
  config: {},
  columnData: {},
  formConf: {},
  headerBtnsList: [],
  columnBtnsList: [],
  customHeaderBtnsList: [],
  customColumnBtnsList: [],
  columnOptions: [],
  treeFieldNames: {
    children: 'children',
    title: 'fullName',
    key: 'id',
    isLeaf: 'isLeaf',
  },
  leftTreeData: [],
  leftTreeLoading: false,
  isLeftTreeLazy: false,
  treeActiveId: '',
  treeActiveNodePath: [],
  columns: [],
  allColumns: [],
  complexColumns: [], // 复杂表头
  childColumnList: [],
  mergeList: [],
  exportList: [],
  currRow: {},
  workFlowFormData: {},
  expandObj: {},
  columnSettingList: [],
  searchSchemas: [],
  treeRelationObj: null,
  treeQueryJson: {},
  leftTreeActiveInfo: {},
  tabActiveKey: '',
  tabList: [],
  tabQueryJson: {},
  viewList: [],
  currentView: {},
  componentView: {},
  showPage: false,
});
const { columnData, tabActiveKey, tabList, componentView, showPage } = toRefs(state);
const [registerSearchForm, { updateSchema, resetFields, submit: searchFormSubmit }] = useForm({
  baseColProps: { span: 6 },
  showActionButtonGroup: true,
  showAdvancedButton: true,
  compact: true,
});

provide('getLeftTreeActiveInfo', () => state.leftTreeActiveInfo);

// 左侧树绑定数值
const getLeftTreeBindValue = computed(() => {
  const key = Date.now();
  const data: any = {
    title: state.columnData.treeTitleI18nCode ? $t(state.columnData.treeTitleI18nCode, state.columnData.treeTitle) : state.columnData.treeTitle,
    showSearch: state.columnData.hasTreeQuery && state.columnData.treeSyncType == 0 && !state.isLeftTreeLazy,
    fieldNames: state.treeFieldNames,
    defaultExpandAll: state.columnData.treeSyncType == 0 && !state.isLeftTreeLazy,
    treeData: state.leftTreeData,
    loading: state.leftTreeLoading,
    key,
  };
  if (state.columnData.treeSyncType == 1 || state.isLeftTreeLazy) data.loadData = onLoadData;
  return data;
});
// 分页信息
const getPagination = computed(() => {
  if ([3, 5].includes(state.columnData.type) || !state.columnData.hasPage) return false;
  return { pageSize: state.columnData.pageSize };
});
// 子表风格样式
const getChildTableStyle = computed(() => (state.columnData.type == 3 || state.columnData.type == 5 ? 1 : state.columnData.childTableStyle));
// 列表columns
const getColumns = computed(() => {
  const columns = unref(getChildTableStyle) == 2 || state.columnData.type == 4 ? state.columns : state.complexColumns;
  return props.isDataManage || props.isPreview || state.columnData.type == 6 ? columns : setListValue(state.currentView?.columnList, columns, 'prop');
});
// 查询条件list
const getSearchList = computed(() => {
  const searchSchemas = cloneDeep(state.searchSchemas).map((o) => ({ ...o, show: true }));
  const schemas =
    props.isDataManage || props.isPreview || state.columnData.type == 6 ? searchSchemas : setListValue(state.currentView?.searchList, searchSchemas, 'field');
  buildSearchOptions(schemas);
  return schemas;
});
// 列表rowkey
const getRowKey = computed(() => (state.config.webType == 4 && state.columnData.viewKey ? state.columnData.viewKey : 'id'));
// 是否存在批量操作按钮
const getHasBatchBtn = computed(
  () =>
    state.columnData.type != 5 &&
    (state.headerBtnsList.some((o) => ['batchPrint', 'batchRemove', 'download'].includes(o.value)) || state.customHeaderBtnsList.length),
);
// 列表组件绑定值
const getComponentBindValue = computed(() => {
  const data = {
    ...props,
    config: state.config,
    searchInfo,
    columnData: state.columnData,
    headerBtnsList: state.headerBtnsList,
    columnBtnsList: state.columnBtnsList,
    customHeaderBtnsList: state.customHeaderBtnsList,
    customColumnBtnsList: state.customColumnBtnsList,
    columns: unref(getColumns),
    hasBatchBtn: unref(getHasBatchBtn),
  };
  return state.columnData.type == 6
    ? data
    : {
        ...data,
        allColumns: state.allColumns,
        childColumnList: state.childColumnList,
        mergeList: state.mergeList,
        viewList: state.viewList,
        currentView: state.currentView,
        pagination: unref(getPagination),
      };
});

// 左侧树选中进行查询
function handleLeftTreeSelect(id, _node, nodePath) {
  if (props.isPreview) return;
  if (state.treeActiveId == id) return;
  state.treeActiveId = id;
  state.treeActiveNodePath = nodePath;
  let queryJson: any = {};
  let leftTreeActiveInfo: any = {};
  const isMultiple = state.treeRelationObj ? state.treeRelationObj.searchMultiple : false;
  if (state.treeRelationObj?.kingcmaioaKey && ['areaSelect', 'cascader'].includes(state.treeRelationObj.kingcmaioaKey)) {
    let currValue = [];
    currValue = state.treeActiveNodePath.map((o) => o[state.treeFieldNames.key]);
    queryJson = { [state.columnData.treeRelation]: isMultiple ? [currValue] : currValue };
    leftTreeActiveInfo = { [state.columnData.treeRelation]: state.treeRelationObj.multiple ? [currValue] : currValue };
  } else {
    queryJson = { [state.columnData.treeRelation]: isMultiple ? [state.treeActiveId] : state.treeActiveId };
    leftTreeActiveInfo = { [state.columnData.treeRelation]: state.treeRelationObj.multiple ? [state.treeActiveId] : state.treeActiveId };
  }
  state.treeQueryJson = queryJson;
  state.leftTreeActiveInfo = leftTreeActiveInfo;
  unref(getSearchList)?.length ? resetFields() : handleSearchSubmit({});
}
// 行内编辑新增
function addHandleForRowEdit() {
  const item = { rowEdit: true, id: 'kingcmaioaAdd' };
  const userInfo = userStore.getUserInfo;
  const currDate = new Date();
  for (let i = 0; i < state.columnData.columnList.length; i++) {
    const e = state.columnData.columnList[i];
    const config = e.__config__;
    if (config.defaultCurrent) {
      if (config.kingcmaioaKey === 'datePicker') {
        config.defaultValue = dayjs(currDate).startOf(getDateTimeUnit(e.format)).valueOf();
      }
      if (config.kingcmaioaKey === 'timePicker') {
        config.defaultValue = dayjs(currDate).format(e.format || 'HH:mm:ss');
      }
      if (config.kingcmaioaKey === 'organizeSelect' && userInfo?.organizeIds?.length) {
        config.defaultValue = e.multiple ? userInfo.organizeIds : userInfo.organizeId;
      }
      if (config.kingcmaioaKey === 'userSelect' && userInfo?.userId) {
        config.defaultValue = e.multiple ? [userInfo.userId] : userInfo.userId;
      }
      if (config.kingcmaioaKey === 'usersSelect' && userInfo?.userId) {
        config.defaultValue = [`${userInfo.userId}--user`];
      }
      if (config.kingcmaioaKey === 'posSelect' && userInfo?.positionIds?.length) {
        config.defaultValue = e.multiple ? userInfo.positionIds : userInfo.positionId;
      }
      if (config.kingcmaioaKey === 'sign' && userInfo?.signImg) {
        config.defaultValue = userInfo.signImg;
      }
    }
    if (!config.isSubTable) item[e.__vModel__] = config.defaultValue;
  }
  listRef.value?.insertTableDataRecord(cloneDeep(item), 0);
}
// 打开表单
function openForm(data) {
  formRef.value?.init({ ...data, formConf: { ...state.formConf, ...data.formConf } });
}
// 打开流程
function openFlowPopup() {
  const data = { id: '', flowId: state.config.flowId, opType: '-1' };
  openFlowParser(true, data);
}
// 新增
function addHandle(allList) {
  // 行内编辑新增
  if (state.columnData.type === 4) return addHandleForRowEdit();
  // 带流程新增
  if (state.config.enableFlow == 1) return openFlowPopup();
  const data = {
    id: '',
    formConf: state.formConf,
    modelId: props.modelId,
    isPreview: props.isPreview,
    isDataManage: props.isDataManage,
    useFormPermission: state.columnData.useFormPermission,
    showMoreBtn: ![3, 5].includes(state.columnData.type),
    menuId: searchInfo.menuId,
    allList,
  };
  formRef.value?.init(data);
}
// 顶部按钮点击事件
function headBtnsHandle(key, allList) {
  // 新建
  if (key === 'add') return addHandle(allList);
  // 导出
  if (key == 'download')
    return openExportModal(true, {
      columnList: state.exportList,
      selectIds: getSelectRowKeys(),
      showExportSelected: state.config.webType != 4 || state.columnData.viewKey,
    });
  // 导入
  if (key == 'upload') return openImportModal(true, { modelId: props.modelId, menuId: searchInfo.menuId, flowId: state.config.flowId });
  if (props.isPreview) return;
  // 批量删除
  if (key === 'batchRemove') handleBatchRemove();
  // 批量打印
  if (key === 'batchPrint') handleBatchPrint();
}
// 顶部自定义按钮点击事件
function headCustomBtnsHandle(item) {
  if (props.isPreview) return;
  const selectRows: any[] = getSelectRows();
  if (!selectRows.length && item.event.dataRequired) return createMessage.error($t('common.selectDataTip'));
  if (item.event.btnType == 2) handleScriptFunc(item.event, selectRows, 0);
  if (item.event.btnType == 3) handleBatchInterface(item.event, selectRows);
  if (item.event.btnType == 4) handleBatchLaunchFlow(item, selectRows);
}
// 导出
function handleDownload(data) {
  if (props.isPreview) {
    setExportModalProps({ confirmLoading: false });
    createMessage.warning('功能预览不支持数据导出');
    return;
  }
  const query = { ...listRef.value?.getFetchParams(), ...data };
  exportModel(props.modelId, query)
    .then((res) => {
      setExportModalProps({ confirmLoading: false });
      if (!res.data.url) return;
      downloadByUrl({ url: res.data.url });
      closeExportModal();
    })
    .catch(() => {
      setExportModalProps({ confirmLoading: false });
    });
}
// 批量删除
function handleBatchRemove() {
  const ids = getSelectRowKeys();
  if (!ids.length) return createMessage.error($t('common.selectDataTip'));
  const query = { ids, flowId: state.config.flowId || '' };
  createConfirm({
    iconType: 'warning',
    title: $t('common.tipTitle'),
    content: $t('common.batchDelTip'),
    onOk: () => {
      batchDelete(props.modelId, query).then((res) => {
        createMessage.success(res.msg);
        clearSelectedRowKeys();
        reload();
      });
    },
  });
}
// 批量打印
function handleBatchPrint() {
  if (state.config.isPreview) return createMessage.warning('功能预览不支持打印');
  if (!state.columnData.printIds?.length) return createMessage.error('未配置打印模板');
  const ids = getSelectRowKeys();
  if (!ids.length) return createMessage.error($t('common.selectDataTip'));
  if (state.columnData.printIds?.length === 1) return handleShowBrowse(state.columnData.printIds[0]);
  openPrintSelect(true, state.columnData.printIds);
}
// 打印
function handleShowBrowse(id) {
  const formInfo: any[] = (getSelectRows() || []).map((o) => {
    const item: any = { formId: o.id };
    if (state.config.enableFlow) item.flowTaskId = o.flowTaskId || o.id;
    return item;
  });
  openPrintBrowse(true, { id, formInfo });
}
// 行按钮点击事件
function columnBtnsHandle(key, record, allList) {
  if (key === 'edit') return updateHandle(record, allList);
  if (key === 'detail') return goDetail(record);
  if (key == 'remove') handleDelete(record.id);
}
// 编辑事件
function updateHandle(record, allList) {
  // 行内编辑
  if (state.columnData.type === 4) return editForRowEdit(record);
  // 流程
  if (state.config.enableFlow == 1) {
    const data = {
      id: record.flowTaskId || record.id,
      flowId: state.config.flowId,
      opType: '-1',
    };
    openFlowParser(true, data);
  } else {
    const data = {
      id: record.id,
      formConf: state.formConf,
      modelId: props.modelId,
      isPreview: props.isPreview,
      isDataManage: props.isDataManage,
      useFormPermission: state.columnData.useFormPermission,
      showMoreBtn: ![3, 5].includes(state.columnData.type),
      menuId: searchInfo.menuId,
      allList,
    };
    if (formRef.value?.init) {
      formRef.value.init(data);
      return;
    }
    // Form 尚未挂载时下一帧重试，避免点击编辑无反应
    nextTick(() => formRef.value?.init?.(data));
  }
}
// 行内编辑
function editForRowEdit(record) {
  record.rowEdit = true;
}
// 行内编辑保存
function saveForRowEdit(record, status = 0, candidateData: any = null) {
  if (props.isPreview) return createMessage.warning('功能预览不支持数据保存');
  const id = !record.id || record.id === 'kingcmaioaAdd' ? '' : record.id;
  if (state.config.enableFlow == 1) {
    let query = {
      id: record.flowTaskId || id,
      status: status || 0,
      formData: record,
      flowId: state.config.flowId,
      flowUrgent: 1,
    };
    if (candidateData) query = { ...query, ...candidateData };
    const formMethod = id ? updateFlowForm : createFlowForm;
    formMethod(query).then((res) => {
      createMessage.success(res.msg);
      closeCandidateModal();
      reload();
    });
  } else {
    const query = { id, data: JSON.stringify(record), menuId: searchInfo.menuId };
    const formMethod = id ? updateModel : createModel;
    formMethod(props.modelId, query).then((res) => {
      createMessage.success(res.msg);
      reload();
    });
  }
}
// 行内编辑提交审核
function submitForRowEdit(record) {
  if (props.isPreview) return createMessage.warning('功能预览不支持数据保存');
  state.currRow = record;
  const id = !record.id || record.id === 'kingcmaioaAdd' ? '' : record.id;
  state.workFlowFormData = {
    id: record.flowTaskId || id,
    formData: record,
    flowId: state.config.flowId,
  };
  getCandidates(0, state.workFlowFormData).then((res) => {
    const candidateList = res?.data?.list.filter((o) => !o.isBranchFlow && o.isCandidates);
    const branchList = res.data.list.filter((o) => o.isBranchFlow);
    if (!candidateList.length && res.data.type == 3 && !res.data.isFreeCode) {
      createConfirm({
        iconType: 'warning',
        title: '提示',
        content: '您确定要提交当前流程吗, 是否继续?',
        onOk: () => {
          saveForRowEdit(record, 1);
        },
      });
      return;
    }
    openCandidateModal(true, {
      branchList,
      candidateList,
      formData: state.workFlowFormData,
      oneSelfEndApproval: res.data.oneSelfEndApproval,
      isFreeCode: res.data.isFreeCode,
    });
  });
}
// 选择候选人/自由流提交
function submitCandidateOrFree(data) {
  saveForRowEdit(state.currRow, 1, data);
}
// 查看详情
function goDetail(record) {
  if (state.config.enableFlow == 1) {
    const data = {
      id: record.flowTaskId || record.id,
      flowId: state.config.flowId,
      opType: 0,
    };
    openFlowParser(true, data);
  } else {
    const data = {
      id: record.id,
      formConf: state.formConf,
      modelId: props.modelId,
      menuId: searchInfo.menuId,
      useFormPermission: state.columnData.useFormPermission,
      title: state.config.fullName,
      isDataManage: props.isDataManage,
      hideExtra: props.isDataManage,
    };
    detailRef.value?.init(data);
  }
}
// 删除
function handleDelete(id) {
  createConfirm({
    iconType: 'warning',
    title: $t('common.tipTitle'),
    content: $t('common.delTip'),
    onOk: () => {
      const query = { ids: [id], flowId: state.config.flowId || '' };
      batchDelete(props.modelId, query).then((res) => {
        createMessage.success(res.msg);
        reload();
      });
    },
  });
}
// 行自定义按钮点击事件
function customBtnsHandle(item, record, index) {
  if (item.event.btnType == 1) handlePopup(item.event, record);
  if (item.event.btnType == 2) handleScriptFunc(item.event, record, index);
  if (item.event.btnType == 3) handleInterface(item.event, record);
  if (item.event.btnType == 4) handleLaunchFlow(item, record);
}
// 行自定义按钮打开表单弹窗
function handlePopup(item, record) {
  const data = {
    ...item,
    recordModelId: props.modelId,
    menuId: item.modelId,
    record: toRaw(record),
    isPreview: props.isPreview,
    webType: state.config.webType,
    rowKey: unref(getRowKey),
  };
  customFormRef.value?.init(data);
}
// 行自定义按钮执行脚本
function handleScriptFunc(item, record, index) {
  const parameter = { data: record, index, refresh: reload, onlineUtils };
  const func: any = getScriptFunc(item.func);
  if (!func) return;
  func(parameter);
}
// 行自定义按钮执行接口
function handleInterface(item, record) {
  const handlerInterface = (data) => {
    const query = { paramList: getParamList(item.templateJson, { ...data, id: record[unref(getRowKey)] }, unref(getRowKey)) || [] };
    getDataServiceRes(item.interfaceId, query).then((res) => {
      createMessage.success(res.msg);
      if (item.isRefresh) reload();
    });
  };
  const handlerData = () => {
    getModelInfo(props.modelId, record[unref(getRowKey)]).then((res) => {
      const dataForm = res.data || {};
      if (!dataForm.data) return;
      const data = { ...JSON.parse(dataForm.data), id: record[unref(getRowKey)] };
      handlerInterface(data);
    });
  };
  const handleFun = () => {
    state.config.webType == '4' ? handlerInterface(record) : handlerData();
  };
  if (!item.useConfirm) return handleFun();
  createConfirm({
    iconType: 'warning',
    title: $t('common.tipTitle'),
    content: item.confirmTitle || '确认执行此操作?',
    onOk: () => {
      handleFun();
    },
  });
}
// 顶部自定义按钮执行接口
function handleBatchInterface(item, records) {
  const getBatchParamList = (templateJson, data?) => {
    if (!templateJson?.length) return [];
    for (const e of templateJson) {
      if (e.sourceType == 1 && data?.length) {
        e.defaultValue = data.map((o) => (state.config.webType == '4' ? o[e.relationField] : o[`${e.relationField}_kingcmaioaId`]));
      }
      if (e.sourceType == 4 && e.relationField == '@formId') e.defaultValue = data.map((o) => o.id);
    }
    return templateJson;
  };
  const handlerInterface = (data) => {
    const query = { paramList: getBatchParamList(item.templateJson, data) || [] };
    getDataServiceRes(item.interfaceId, query).then((res) => {
      createMessage.success(res.msg);
      if (item.isRefresh) reload();
    });
  };
  if (!item.useConfirm) return handlerInterface(records);
  createConfirm({
    iconType: 'warning',
    title: $t('common.tipTitle'),
    content: item.confirmTitle || '确认执行此操作?',
    onOk: () => {
      handlerInterface(records);
    },
  });
}
// 行自定义按钮发起流程
function handleLaunchFlow(item, record) {
  handleBatchLaunchFlow(item, [record]);
}
// 顶部自定义按钮发起流程
function handleBatchLaunchFlow(item, records) {
  const launchFlowCfg = cloneDeep(item.event.launchFlow);
  const dataList: any[] = [];
  for (const record of records) {
    dataList.push(getLaunchFlowParamList(launchFlowCfg.transferList, record, unref(getRowKey)));
  }
  const query = {
    template: launchFlowCfg.flowId,
    btnCode: item.value,
    currentUser: launchFlowCfg.currentUser,
    customUser: launchFlowCfg.customUser,
    initiator: launchFlowCfg.initiator,
    hasPermission: launchFlowCfg.hasPermission,
    dataList,
  };
  launchFlow(props.modelId, query).then((res) => {
    createMessage.success(res.msg);
  });
}
// 获取左侧树节点数据
async function getTreeView() {
  state.isLeftTreeLazy = false;
  state.leftTreeLoading = true;
  state.leftTreeActiveInfo = {};
  state.treeQueryJson = {};
  state.leftTreeData = [];
  state.treeActiveId = '';
  state.treeActiveNodePath = [];
  let leftTreeData: any[] = [];
  if (state.columnData.treeDataSource === 'dictionary') {
    if (!state.columnData.treeDictionary) return (state.leftTreeLoading = false);
    leftTreeData = await baseStore.getDicDataSelector(state.columnData.treeDictionary);
  }
  if (state.columnData.treeDataSource === 'organize') {
    state.isLeftTreeLazy = true;
    const res = await getOrganizeSelector();
    leftTreeData = res.data.list;
  }
  if (state.columnData.treeDataSource === 'api') {
    if (!state.columnData.treePropsUrl) return (state.leftTreeLoading = false);
    const query = { paramList: getParamList(state.columnData.treeTemplateJson) || [] };
    const res = await getDatasetRes(state.columnData.treePropsUrl, query);
    leftTreeData = Array.isArray(res?.data?.list) ? res.data.list : [];
  }
  if (state.columnData.treeDataSource === 'formField') {
    const treeRelationObj: any = state.treeRelationObj;
    const kingcmaioaKey = treeRelationObj?.__config__?.kingcmaioaKey || '';
    if (state.columnData.treeRelation && kingcmaioaKey === 'organizeSelect') {
      if (treeRelationObj.selectType === 'all') {
        state.isLeftTreeLazy = true;
        const res = await getOrganizeSelector();
        leftTreeData = res.data.list;
      }
      if (treeRelationObj.selectType === 'custom' && treeRelationObj.ableIds?.length) {
        const res = await getOrgByOrganizeCondition(treeRelationObj.ableIds);
        leftTreeData = res.data.list;
      }
    }
  }
  state.leftTreeData = leftTreeData;
  state.leftTreeLoading = false;
  nextTick(async () => {
    if (state.leftTreeData.length) leftTreeRef.value?.setExpandedKeys([state.leftTreeData[0].id]);
    if (await tryApplyBizTodoDataFilter()) return;
    unref(getSearchList)?.length ? searchFormSubmit() : reload();
  });
}
// 获取标签面板数据、设置标签面板默认值
async function getTabList() {
  state.tabList = [];
  if (!state.columnData.tabConfig || !state.columnData.tabConfig.on || !state.columnData.tabConfig.relationField) return;
  state.columnData.tabConfig?.hasAllTab && state.tabList.push({ fullName: '全部', id: '' });
  const list: any[] = state.columnData.columnOptions.filter((o) => o.__vModel__ == state.columnData.tabConfig.relationField) || [];
  if (list?.length) {
    if (list[0].__config__.dataType == 'dictionary' && list[0].__config__.dictionaryType) {
      const data = (await baseStore.getDicDataSelector(list[0].__config__.dictionaryType)) || [];
      const options = list[0].props.value == 'enCode' ? data.map((o) => ({ ...o, id: o.enCode })) : data;
      state.tabList = [...state.tabList, ...options];
    } else {
      state.tabList = [...state.tabList, ...(list[0].options || [])];
    }
  }
  if (state.tabList?.length) {
    state.tabActiveKey = state.tabList[0].id || '';
    state.tabQueryJson = { [state.columnData.tabConfig.relationField]: state.tabList[0].id };
  }
}
// 标签面板切换
function onTabChange(val) {
  if (props.isPreview) return;
  state.tabQueryJson = { [state.columnData.tabConfig.relationField]: val };
  unref(getSearchList)?.length ? resetFields() : handleSearchSubmit({});
}
// 获取表头按钮
function getHeaderBtnsList(btnsList) {
  btnsList = btnsList.filter((o) => o.show || !Reflect.has(o, 'show'));
  if (props.isPreview || props.isDataManage || !state.columnData.useBtnPermission) return (state.headerBtnsList = btnsList);
  // 过滤权限
  const btns: any[] = [];
  for (const element of btnsList) {
    if (hasBtnP(`btn_${element.value}`)) btns.push(element);
  }
  state.headerBtnsList = btns;
}
// 获取列按钮
function getColumnBtnsList(columnBtnsList = [], customBtnsList = []) {
  columnBtnsList = columnBtnsList.filter((o: any) => o.show || !Reflect.has(o, 'show'));
  let btns: any[] = [];
  let customBtns: any[] = [];
  if (props.isPreview || props.isDataManage || !state.columnData.useBtnPermission) {
    btns = columnBtnsList;
    customBtns = customBtnsList;
  } else {
    // 过滤权限
    const list = permissionList.find((o) => o.modelId === searchInfo.menuId);
    const perBtnList = list && list.button ? list.button : [];
    for (const element of columnBtnsList as any) {
      inner: for (const element_ of perBtnList as any) {
        if (`btn_${element?.value}` === element_?.enCode) {
          btns.push(element);
          break inner;
        }
      }
    }
    for (const element of customBtnsList as any) {
      inner: for (const element_ of perBtnList as any) {
        if (element?.value === element_?.enCode) {
          customBtns.push(element);
          break inner;
        }
      }
    }
  }
  state.columnBtnsList = btns;
  state.customHeaderBtnsList = customBtns.filter((o) => o.event?.position === 2);
  state.customColumnBtnsList = customBtns.filter((o) => o.event?.position !== 2);
  if (state.columnData.type == 5) state.customHeaderBtnsList = [];
}
// 获取查询表单数据
function getSearchSchemas() {
  if (state.columnData.treeRelation) {
    for (let i = 0; i < state.columnData.columnOptions.length; i++) {
      const e = state.columnData.columnOptions[i];
      if (e.id === state.columnData.treeRelation) {
        state.treeRelationObj = { ...e, searchMultiple: false, kingcmaioaKey: e.__config__.kingcmaioaKey };
        break;
      }
    }
  }
  const schemas = getSearchFormSchemas(state.columnData.searchList, state.config.enableFlow);
  state.searchSchemas = schemas;
}
// 获取查询动态options
function buildSearchOptions(schemas) {
  schemas.forEach((cur) => {
    const config = cur.__config__;
    if (dyOptionsList.includes(config.kingcmaioaKey)) {
      if (config.dataType === 'dictionary' && config.dictionaryType) {
        baseStore.getDicDataSelector(config.dictionaryType).then((res) => {
          updateSchema([{ field: cur.field, componentProps: { options: res } }]);
        });
      }
      if (config.dataType === 'dynamic' && config.propsUrl) {
        const query = { paramList: config.templateJson || [] };
        getDatasetRes(config.propsUrl, query).then((res) => {
          const data = Array.isArray(res?.data?.list) ? res.data.list : [];
          updateSchema([{ field: cur.field, componentProps: { options: data } }]);
        });
      }
    }
    if ((Array.isArray(cur.value) && cur.value.length) || cur.value || cur.value === 0 || cur.value === false) cur.defaultValue = cur.value;
  });
}

// 获取列数据
function getColumnList() {
  let columnList: any[] = [];
  if (props.isPreview || props.isDataManage || !state.columnData.useColumnPermission) {
    columnList = state.columnData.columnList;
  } else {
    // 过滤权限
    const list = permissionList.find((o) => o.modelId === searchInfo.menuId);
    const perColumnList = list && list.column ? list.column : [];
    for (let i = 0; i < state.columnData.columnList.length; i++) {
      inner: for (const element of perColumnList) {
        if (state.columnData.columnList[i].prop === element.enCode) {
          columnList.push(state.columnData.columnList[i]);
          break inner;
        }
      }
    }
  }
  const formFieldMap = getFormFieldMap(state.formConf?.fields);
  let columns = columnList.map((o) => {
    const item: any = {
      ...o,
      placeholder: state.columnData.type == 4 && o.placeholderI18nCode ? $t(o.placeholderI18nCode, o.placeholder) : o.placeholder,
      dataIndex: o.prop,
      title: o.labelI18nCode ? $t(o.labelI18nCode, o.label) : o.label,
      align: o.align,
      fixed: o.fixed == 'none' ? '' : o.fixed,
      sortable: o.sortable,
      width: o.width || '',
      minWidth: o.width || 100,
    };
    mergeColumnFormProps(item, formFieldMap);
    // 行内编辑和部分控件加插槽
    if ((state.columnData.type === 4 || slotsList.includes(item.kingcmaioaKey)) && !item.dataIndex.includes('-')) {
      item.slots = { default: item.prop };
    }
    item.showOverflow = !!(state.columnData.showOverflow && !overflowInvalidList.includes(item.kingcmaioaKey) && state.columnData.type !== 4);
    return item;
  });
  state.allColumns = columns;
  // 分组表格、树形表格、卡片表格不支持复杂表头
  if (![3, 5, 6].includes(state.columnData.type)) columns = getComplexColumns(columns);
  state.columns = columns.filter((o) => !o.prop.includes('-'));
  if (state.columnData.type == 4) buildRowRelation();
  getChildComplexColumns(columns);
}
// 表头合并
function getComplexColumns(columns) {
  let complexHeaderList: any[] = state.columnData.complexHeaderList || [];
  if (!complexHeaderList.length) return columns;
  const childColumns: any[] = [];
  const firstChildColumns: string[] = [];
  for (const e of complexHeaderList) {
    e.label = e.fullName;
    e.labelI18nCode = e.fullNameI18nCode;
    e.title = e.fullNameI18nCode ? $t(e.fullNameI18nCode, e.fullName) : e.fullName;
    e.dataIndex = e.id;
    e.prop = e.id;
    e.children = [];
    e.kingcmaioaKey = 'complexHeader';
    if (e.childColumns?.length) {
      childColumns.push(...e.childColumns);
      for (let k = 0; k < e.childColumns.length; k++) {
        const item = e.childColumns[k];
        for (const o of columns) {
          if (o.prop == item && o.fixed !== 'left' && o.fixed !== 'right') e.children.push({ ...omit(o, ['fixed']) });
        }
      }
    }
    if (e.children.length) firstChildColumns.push(e.children[0].prop);
  }
  complexHeaderList = complexHeaderList.filter((o) => o.children.length);
  const list: any[] = [];
  for (const e of columns) {
    if (!childColumns.includes(e.prop) || e.fixed === 'left' || e.fixed === 'right') {
      list.push(e);
    } else {
      if (firstChildColumns.includes(e.prop)) {
        const item = complexHeaderList.find((o) => o.childColumns.includes(e.prop));
        list.push(item);
      }
    }
  }
  return list;
}
// 子表合并
function getChildComplexColumns(columnList) {
  const list: any[] = [];
  for (const e of columnList) {
    if (e.prop.includes('-')) {
      const prop = e.prop.split('-')[0];
      let label = e.label.split('-')[0];
      const childLabel = e.label.replace(`${label}-`, '');
      if (e.fullNameI18nCode && Array.isArray(e.fullNameI18nCode) && e.fullNameI18nCode[0]) label = $t(e.fullNameI18nCode[0], label);
      const newItem = {
        align: 'center',
        kingcmaioaKey: 'table',
        prop,
        label,
        title: label,
        dataIndex: prop,
        children: [],
      };
      e.dataIndex = e.prop;
      e.title = e.labelI18nCode ? $t(e.labelI18nCode, childLabel) : childLabel;
      if (!Object.prototype.hasOwnProperty.call(state.expandObj, `${prop}Expand`)) state.expandObj[`${prop}Expand`] = false;
      if (!list.some((o) => o.prop === prop)) list.push(newItem);
      for (const element of list) {
        if (element.prop === prop) {
          const childItem =
            !element.children.length && unref(getChildTableStyle) == 1
              ? { ...e, slots: { default: element.dataIndex }, showOverflow: false, className: 'child-table-box' }
              : e;
          element.children.push({ ...omit(childItem, ['fixed']) });
          break;
        }
      }
    } else {
      list.push(e);
    }
  }
  if (unref(getChildTableStyle) != 2) getMergeList(list);
  getExportList(list);
  state.complexColumns = list;
  state.childColumnList = list.filter((o) => o.kingcmaioaKey === 'table');
  // 子表分组展示若没设置宽度，默认取100
  for (let i = 0; i < state.childColumnList.length; i++) {
    const e = state.childColumnList[i];
    if (e.children?.length) {
      e.children = e.children.map((o) => {
        const item = { ...o };
        if (unref(getChildTableStyle) == 2) {
          item.field = o.__vModel__;
          item.dataIndex = o.__vModel__;
          if (state.columnData.type === 4 || slotsList.includes(item.kingcmaioaKey)) {
            item.slots = { default: item.dataIndex };
          }
          item.width = o.width || '';
          item.minWidth = o.width || 100;
        } else {
          item.width = o.width || '';
          item.minWidth = o.width || 100;
        }
        return item;
      });
    }
  }
}
// 合并表头
function getMergeList(list) {
  list.forEach((item) => {
    if (item.kingcmaioaKey === 'table' && item.children?.length) {
      item.children.forEach((child, index) => {
        state.mergeList.push({
          prop: child.prop,
          rowspan: index == 0 ? 1 : 0,
          colspan: index == 0 ? item.children.length : 0,
        });
      });
    }
  });
}
// 导出列
function getExportList(list) {
  const exportList: any[] = [];
  for (const element of list) {
    if (element.kingcmaioaKey === 'table') {
      if (state.columnData.type != 4) exportList.push(...element.children);
    } else if (element.kingcmaioaKey === 'complexHeader') {
      exportList.push(...element.children);
    } else {
      exportList.push(element);
    }
  }
  state.exportList = exportList;
}

// 关联表单查看详情
function toDetail(modelId, id, propsValue) {
  if (!id) return;
  getConfigData(modelId).then((res) => {
    if (!res.data || !res.data.formData) return;
    const formConf = JSON.parse(res.data.formData);
    formConf.popupType = 'general';
    formConf.customBtns = [];
    formConf.hasPrintBtn = false;
    const data = { id, formConf, modelId, propsValue };
    detailRef.value?.init(data);
  });
}
// 高级查询
function superQueryHandle() {
  openSuperQuery(true, { columnOptions: state.columnOptions, showPlan: !props.isDataManage });
}
// 左侧树异步加载
function onLoadData(node) {
  return new Promise((resolve: (value?: unknown) => void) => {
    if (state.columnData.treeDataSource === 'api') {
      if (!state.columnData.treeSyncInterfaceId) return resolve();
      if (state.columnData.treeSyncTemplateJson?.length) {
        for (let i = 0; i < state.columnData.treeSyncTemplateJson.length; i++) {
          const e = state.columnData.treeSyncTemplateJson[i];
          e.defaultValue = node[e.relationField] || '';
        }
      }
      const query = { paramList: getParamList(state.columnData.treeSyncTemplateJson) || [] };
      getDatasetRes(state.columnData.treeSyncInterfaceId, query).then((res) => {
        const data = Array.isArray(res?.data?.list) ? res.data.list : [];
        leftTreeRef.value?.updateNodeByKey(node.eventKey, { children: data, isLeaf: !data.length });
        resolve();
      });
    } else {
      getOrganizeSelector({ parentId: node.id }).then((res) => {
        const list = res.data.list;
        leftTreeRef.value?.updateNodeByKey(node.eventKey, { children: list, isLeaf: !list.length });
        resolve();
      });
    }
  });
}
// 高级查询
function handleSuperQuery(superQueryJson) {
  if (props.isPreview) return;
  searchInfo.superQueryJson = superQueryJson;
  reload();
}
// 查询
function handleSearchSubmit(data) {
  if (props.isPreview) return;
  clearSelectedRowKeys();
  // 用户主动查询时清除业务待办主键条件
  searchInfo.superQueryJson = '';
  let obj = {};
  for (const [key, value] of Object.entries(data)) {
    if (value || value === 0 || value === false) {
      if (Array.isArray(value)) {
        if (value.length) obj[key] = value;
      } else {
        obj[key] = value;
      }
    }
  }
  obj = { ...obj, ...state.treeQueryJson, ...state.tabQueryJson };
  searchInfo.queryJson = JSON.stringify(obj) === '{}' ? '' : JSON.stringify(obj);
  reload();
}

/** 从路由或地址栏解析业务待办跳转的数据主键 */
function getBizTodoDataIdFromRoute(): string {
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

function parseModelDataRow(payload: any, dataId: string) {
  const info = payload?.data ?? payload ?? {};
  let row: Record<string, any> = {};
  if (typeof info.data === 'string') {
    try {
      row = JSON.parse(info.data || '{}') || {};
    } catch {
      row = {};
    }
  } else if (info.data && typeof info.data === 'object') {
    row = { ...info.data };
  } else if (info && typeof info === 'object' && !Array.isArray(info)) {
    row = { ...info };
  }
  if (!row.id) row.id = info.id || dataId;
  return row;
}

/**
 * 业务待办跳转：直接拉取对应主键数据写入表格（不依赖高级查询，避免筛不中）。
 */
async function applyBizTodoDataFilter(dataId: string) {
  if (!dataId || props.isPreview) return false;
  clearSelectedRowKeys();
  searchInfo.queryJson = '';
  searchInfo.superQueryJson = '';

  const applyRows = (rows: any[]) => {
    listRef.value?.setTableData?.(rows);
    listRef.value?.setPagination?.({ total: rows.length, current: 1 });
    listRef.value?.setLoading?.(false);
  };

  listRef.value?.setLoading?.(true);
  try {
    try {
      const res = await getDataChange(props.modelId, { id: dataId, menuId: searchInfo.menuId });
      applyRows([parseModelDataRow(res, dataId)]);
      return true;
    } catch {
      // fall through
    }
    const res = await getModelInfo(props.modelId, dataId, searchInfo.menuId);
    applyRows([parseModelDataRow(res, dataId)]);
    return true;
  } catch {
    // 接口失败时退回列表加载，由 TableList afterFetch 按 id 过滤
    listRef.value?.setLoading?.(false);
    reload();
    return true;
  }
}

async function tryApplyBizTodoDataFilter() {
  const bizTodoDataId = getBizTodoDataIdFromRoute();
  if (!bizTodoDataId) return false;
  for (let i = 0; i < 8; i++) {
    if (listRef.value?.setTableData || listRef.value?.reload) break;
    await nextTick();
  }
  await applyBizTodoDataFilter(String(bizTodoDataId));
  return true;
}
// 查询重置
function handleSearchReset() {
  searchInfo.superQueryJson = '';
  searchFormSubmit();
}
// 重载
function reload() {
  listRef.value?.reload({ page: 1 });
}
// 清除表格选中rowkeys
function clearSelectedRowKeys() {
  listRef.value?.clearSelectedRowKeys();
}
// 获取表格选中rowkeys
function getSelectRowKeys() {
  return listRef.value?.getSelectRowKeys();
}
// 获取表格选中rows
function getSelectRows() {
  return listRef.value?.getSelectRows();
}
// 重载表格高度
function redoHeight() {
  state.columnData.type != 6 && listRef.value?.redoHeight();
}
// 生成行内编辑表格行联动数据
function buildRowRelation() {
  const loop = (list) => {
    for (const cur of list) {
      if (cur.children?.length) loop(cur.children);
      const config = cur?.__config__;
      if (!config) continue;
      if (config.kingcmaioaKey === 'datePicker') {
        if (config.startTimeRule) {
          if (config.startTimeType == 1) cur.startTime = config.startTimeValue;
          if (config.startTimeType == 3) cur.startTime = Date.now();
          if (config.startTimeType == 4 || config.startTimeType == 5) {
            const type = getTimeUnit(config.startTimeTarget);
            const method = config.startTimeType == 4 ? 'subtract' : 'add';
            const startTime = dayjs()[method](config.startTimeValue, type);
            let realStartTime = startTime.startOf('day').valueOf();
            if (config.startTimeTarget == 4) realStartTime = startTime.startOf('minute').valueOf();
            if (config.startTimeTarget == 5) realStartTime = startTime.startOf('second').valueOf();
            if (config.startTimeTarget == 6) realStartTime = startTime.valueOf();
            cur.startTime = realStartTime;
          }
        }
        if (config.endTimeRule) {
          if (config.endTimeType == 1) cur.endTime = config.endTimeValue;
          if (config.endTimeType == 3) cur.endTime = Date.now();
          if (config.endTimeType == 4 || config.endTimeType == 5) {
            const type = getTimeUnit(config.endTimeTarget);
            const method = config.endTimeType == 4 ? 'subtract' : 'add';
            const endTime = dayjs()[method](config.endTimeValue, type);
            let realEndTime = endTime.endOf('day').valueOf();
            if (config.endTimeTarget == 4) realEndTime = endTime.endOf('minute').valueOf();
            if (config.endTimeTarget == 5) realEndTime = endTime.endOf('second').valueOf();
            if (config.endTimeTarget == 6) realEndTime = endTime.valueOf();
            cur.endTime = realEndTime;
          }
        }
      }
      if (config.kingcmaioaKey === 'timePicker') {
        if (config.startTimeRule) {
          if (config.startTimeType == 1) cur.startTime = config.startTimeValue || null;
          if (config.startTimeType == 3) cur.startTime = dayjs().format(cur.format);
          if (config.startTimeType == 4 || config.startTimeType == 5) {
            const type = getTimeUnit(config.startTimeTarget + 3);
            const method = config.startTimeType == 4 ? 'subtract' : 'add';
            const startTime = dayjs()[method](config.startTimeValue, type).format(cur.format);
            cur.startTime = startTime;
          }
        }
        if (config.endTimeRule) {
          if (config.endTimeType == 1) cur.endTime = config.endTimeValue || null;
          if (config.endTimeType == 3) cur.endTime = dayjs().format(cur.format);
          if (config.endTimeType == 4 || config.endTimeType == 5) {
            const type = getTimeUnit(config.endTimeTarget + 3);
            const method = config.endTimeType == 4 ? 'subtract' : 'add';
            const endTime = dayjs()[method](config.endTimeValue, type).format(cur.format);
            cur.endTime = endTime;
          }
        }
      }
    }
  };
  loop(state.columns);
}
// 初始化视图
async function initViewList(currentId = '') {
  const query = {
    menuId: searchInfo.menuId,
  };
  await getViewList(query).then((res) => {
    const columns: any[] = unref(getChildTableStyle) == 2 || state.columnData.type == 4 ? state.columns : state.complexColumns;
    const searchList: any[] = state.searchSchemas.map((o) => ({ label: o.label, id: o.field, show: o.show }));
    const columnList: any[] = columns.map((o) => ({ label: o.label, id: o.prop, show: true, fixed: o.fixed || 'none', labelI18nCode: o.labelI18nCode }));
    state.viewList = (res.data || []).map((o) => {
      if (o.type == 0) return { ...o, searchList, columnList };
      return { ...o, searchList: o.searchList ? JSON.parse(o.searchList) : [], columnList: o.columnList ? JSON.parse(o.columnList) : [] };
    });
    state.currentView = currentId
      ? state.viewList.find((o) => o.id === currentId) || state.viewList[0]
      : state.viewList.find((o) => o.status === 1) || state.viewList[0];
  });
}
// 视图点击切换
function handleViewClick(item) {
  state.currentView = item;
}
// 视图过滤数据
function setListValue(data: any[] = [], defaultData: any[] = [], key) {
  const list: any[] = [];
  for (const datum of data) {
    for (const defaultDatum of defaultData) {
      if (datum.show && datum.id == defaultDatum[key]) list.push(defaultDatum);
    }
  }
  return list;
}
async function init() {
  state.config = {
    modelId: props.modelId,
    isPreview: props.isPreview,
    ...props.config,
  };
  searchInfo.modelId = props.modelId;
  searchInfo.menuId = route.meta.modelId as string;
  if (props.isPreview) searchInfo.menuId = '270579315303777093';
  if (!state.config.columnData || (state.config.webType != '4' && !state.config.formData)) return;
  state.columnData = JSON.parse(state.config.columnData);
  state.componentView = state.columnData.type == 6 ? markRaw(CardList) : markRaw(TableList);
  if (state.columnData.type === 3) {
    state.columnData.columnList = state.columnData.columnList.filter((o) => o.prop != state.columnData.groupField);
  }
  state.formConf = state.config.formData ? JSON.parse(state.config.formData) : {};
  getHeaderBtnsList(state.columnData.btnsList || []);
  getColumnBtnsList(state.columnData.columnBtnsList, state.columnData.customBtnsList);
  state.columnOptions = state.columnData.columnOptions || [];
  if (!unref(getPagination)) (searchInfo as any).pageSize = 1000000;
  listRef.value?.setLoading(true);
  getSearchSchemas();
  getColumnList();
  !props.isDataManage && !props.isPreview && state.columnData.type != 6 && (await initViewList());
  state.showPage = true;
  if ([1, 4, 6].includes(state.columnData.type)) getTabList();
  if (props.isPreview) return listRef.value?.setLoading(false);
  if (state.columnData.type === 2) {
    state.treeFieldNames.key = state.columnData.treePropsValue || 'id';
    state.treeFieldNames.title = state.columnData.treePropsLabel || 'fullName';
    state.treeFieldNames.children = state.columnData.treePropsChildren || 'children';
    getTreeView();
  } else {
    nextTick(async () => {
      // 业务待办「打开」：仅在表格列表展示对应那一条数据
      if (await tryApplyBizTodoDataFilter()) return;
      unref(getSearchList)?.length ? searchFormSubmit() : handleSearchSubmit({});
    });
  }
}

onMounted(() => {
  init();
});
</script>

<template>
  <div class="kingcmaioa-content-wrapper">
    <div class="kingcmaioa-content-wrapper-left" v-if="columnData.type === 2">
      <BasicLeftTree v-bind="getLeftTreeBindValue" ref="leftTreeRef" @reload="getTreeView()" @select="handleLeftTreeSelect" />
    </div>
    <div class="kingcmaioa-content-wrapper-center">
      <div class="kingcmaioa-content-wrapper-search-box" v-if="getSearchList?.length">
        <BasicForm
          @register="registerSearchForm"
          :schemas="getSearchList"
          @advanced-change="redoHeight"
          @submit="handleSearchSubmit"
          @reset="handleSearchReset"
          class="search-form" />
      </div>
      <div class="kingcmaioa-content-wrapper-content kingcmaioa-content-wrapper-list">
        <a-tabs
          v-model:active-key="tabActiveKey"
          class="kingcmaioa-content-wrapper-tabs"
          destroy-inactive-tab-pane
          @change="onTabChange"
          v-if="[1, 4, 6].includes(columnData.type) && tabList.length">
          <a-tab-pane v-for="item in tabList" :key="item.id" :tab="item.fullName" />
        </a-tabs>
        <component
          :is="componentView"
          v-bind="getComponentBindValue"
          ref="listRef"
          @column-btns-handle="columnBtnsHandle"
          @head-btns-handle="headBtnsHandle"
          @custom-btns-handle="customBtnsHandle"
          @head-custom-btns-handle="headCustomBtnsHandle"
          @to-detail="toDetail"
          @super-query-handle="superQueryHandle"
          @save-for-row-edit="saveForRowEdit"
          @submit-for-row-edit="submitForRowEdit"
          @open-form="openForm"
          @init-view-list="initViewList"
          @handle-view-click="handleViewClick"
          v-if="showPage" />
      </div>
    </div>
    <Form ref="formRef" @reload="reload" />
    <Detail ref="detailRef" />
    <CandidateModal @register="registerCandidate" @confirm="submitCandidateOrFree" />
    <FlowParser @register="registerFlowParser" @reload="reload" />
    <ExportModal @register="registerExportModal" @download="handleDownload" />
    <ImportModal @register="registerImportModal" @reload="reload" />
    <SuperQueryModal @register="registerSuperQueryModal" @super-query="handleSuperQuery" />
    <CustomForm ref="customFormRef" @reload="reload" />
    <PrintSelect @register="registerPrintSelect" @change="handleShowBrowse" />
    <PrintBrowse @register="registerPrintBrowse" />
  </div>
</template>
