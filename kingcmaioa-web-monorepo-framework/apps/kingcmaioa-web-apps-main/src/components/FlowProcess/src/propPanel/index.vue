<script lang="ts" setup>
import { computed, nextTick, onMounted, reactive, ref, toRaw, unref, watch } from 'vue';

import {
  bpmnSequenceFlow,
  changeTypeByDecisionShape,
  changeTypeByTaskShape,
  hasGatewayType,
  typeCondition,
  typeDecision,
  typeDecisionEnd,
  typeDecisionStart,
  typeStart,
  typeTask,
} from '@kingcmaioa/bpmn/config';
import { NodeUtils } from '@kingcmaioa/bpmn/utils';

import { useDebounceFn } from '@vueuse/core';
import { cloneDeep, omit } from 'lodash-es';

import { getConfigData } from '#/api/onlineDev/visualDev';
import { getPrintDevSelector } from '#/api/system/printDev';
import { getInfo, getWebhookUrl } from '#/api/workFlow/template';
import { dyOptionsList } from '#/components/FormGenerator/src/helper/config';
import { useBaseStore } from '#/store';
import { systemFieldOptions } from '#/utils/define';

import nodeConfig from '../helper/config';
import AddDataNode from './AddDataNode.vue';
import ApproverNode from './ApproverNode.vue';
import AssignmentNode from './AssignmentNode.vue';
import ComplexRatingNode from './ComplexRatingNode.vue';
import ConditionBranchNode from './ConditionBranchNode.vue';
import ConnectNode from './ConnectNode.vue';
import CrossTableNode from './CrossTableNode.vue';
import DataInterfaceNode from './DataInterfaceNode.vue';
import DecisionEndNode from './DecisionEndNode.vue';
import DecisionNode from './DecisionNode.vue';
import DecisionStartNode from './DecisionStartNode.vue';
import DeleteDataNode from './DeleteDataNode.vue';
import EndNode from './EndNode.vue';
import FreeNode from './FreeNode.vue';
import GetDataNode from './GetDataNode.vue';
import GlobalProperties from './GlobalProperties.vue';
import LaunchFlowNode from './LaunchFlowNode.vue';
import MessageNode from './MessageNode.vue';
import MultiComputeNode from './MultiComputeNode.vue';
import NoticeTriggerNode from './NoticeTriggerNode.vue';
import OutsideNode from './OutsideNode.vue';
import ProcessingNode from './ProcessingNode.vue';
import RatingNode from './RatingNode.vue';
import RulesNode from './RulesNode.vue';
import ScheduleNode from './ScheduleNode.vue';
import StartNode from './StartNode.vue';
import SubFlowNode from './SubFlowNode.vue';
import TimeTriggerNode from './TimeTriggerNode.vue';
import TriggerNode from './TriggerNode.vue';
import UpdateDataNode from './UpdateDataNode.vue';
import WebhookTriggerNode from './WebhookTriggerNode.vue';

interface State {
  activeKey: number;
  globalForm: any;
  startForm: any;
  approverForm: any;
  processingForm: any;
  subFlowForm: any;
  connectForm: any;
  triggerForm: any;
  eventTriggerForm: any;
  timeTriggerForm: any;
  noticeTriggerForm: any;
  webhookTriggerForm: any;
  getDataForm: any;
  addDataForm: any;
  updateDataForm: any;
  deleteDataForm: any;
  dataInterfaceForm: any;
  messageForm: any;
  launchFlowForm: any;
  scheduleForm: any;
  outsideForm: any;
  ratingForm: any;
  complexRatingForm: any;
  crossTableForm: any;
  formFieldList: any[];
  printTplOptions: any[];
  prevNodeList: any[];
  beforeNodeOptions: any[];
  oldFormId: string;
  sourceIsStart: boolean;
  dataSourceFormList: any[];
  freeForm: any;
  primaryKeyPolicy: number;
  variableOptions: any[];
  startOptions: any[];
  endForm: any[];
  decisionForm: any[];
  decisionStartForm: any[];
  decisionEndForm: any[];
  conditionBranForm: any[];
  rulesForm: any;
  assignmentForm: any[];
  multiComputeForm: any[];
}
interface ComType {
  getContent: () => any;
}
interface OperateNodeType extends ComType {
  updateCheckStatus: () => any;
  getSubFlowFormInfo: () => any;
  getFlowFormFieldList: () => any;
  initExceptionRule: () => any;
}
const props = defineProps(['element', 'bpmn', 'flowState', 'versionList', 'type', 'flowInfo', 'startParameterList', 'endParameterList']);

const state = reactive<State>({
  activeKey: 1,
  globalForm: cloneDeep([2, 4].includes(props.type) ? nodeConfig.defaultTaskGlobalForm : nodeConfig.defaultGlobalForm),
  startForm: cloneDeep(nodeConfig.defaultStartForm),
  approverForm: cloneDeep(nodeConfig.defaultApproverForm),
  processingForm: cloneDeep(nodeConfig.defaultProcessingForm),
  subFlowForm: cloneDeep(nodeConfig.defaultSubFlowForm),
  connectForm: cloneDeep(nodeConfig.defaultConnectForm),
  triggerForm: cloneDeep(nodeConfig.defaultTriggerForm),
  eventTriggerForm: cloneDeep(nodeConfig.defaultEventTriggerForm),
  timeTriggerForm: cloneDeep(nodeConfig.defaultTimeTriggerForm),
  noticeTriggerForm: cloneDeep(nodeConfig.defaultNoticeTriggerForm),
  webhookTriggerForm: cloneDeep(nodeConfig.defaultWebhookTriggerForm),
  getDataForm: cloneDeep(nodeConfig.defaultGetDataForm),
  addDataForm: cloneDeep(nodeConfig.defaultAddDataForm),
  updateDataForm: cloneDeep(nodeConfig.defaultUpdateDataForm),
  deleteDataForm: cloneDeep(nodeConfig.defaultDeleteDataForm),
  dataInterfaceForm: cloneDeep(nodeConfig.defaultDataInterfaceForm),
  messageForm: cloneDeep(nodeConfig.defaultMessageForm),
  launchFlowForm: cloneDeep(nodeConfig.defaultLaunchFlowForm),
  scheduleForm: cloneDeep(nodeConfig.defaultScheduleForm),
  outsideForm: cloneDeep(nodeConfig.defaultOutsideForm),
  freeForm: cloneDeep(nodeConfig.defaultFreeForm),
  ratingForm: cloneDeep(nodeConfig.defaultRatingForm),
  complexRatingForm: cloneDeep(nodeConfig.defaultComplexRatingForm),
  crossTableForm: cloneDeep(nodeConfig.defaultCrossTableForm),
  endForm: cloneDeep(nodeConfig.defaultEndForm),
  decisionForm: cloneDeep(nodeConfig.defaultDecisionForm),
  decisionStartForm: cloneDeep(nodeConfig.defaultDecisionStartForm),
  decisionEndForm: cloneDeep(nodeConfig.defaultDecisionEndForm),
  conditionBranForm: cloneDeep(nodeConfig.defaultConditionBranForm),
  rulesForm: cloneDeep(nodeConfig.defaultRulesForm),
  assignmentForm: cloneDeep(nodeConfig.defaultAssignmentForm),
  multiComputeForm: cloneDeep(nodeConfig.defaultMultiComputeForm),
  formFieldList: [] as any[],
  printTplOptions: [],
  prevNodeList: [] as any[],
  beforeNodeOptions: [] as any[],
  oldFormId: '',
  sourceIsStart: false,
  dataSourceFormList: [],
  primaryKeyPolicy: 0,
  variableOptions: [] as any[],
  startOptions: [] as any[],
});
const baseStore = useBaseStore();
const updateKingcmaioaData = useDebounceFn(handleSetKingcmaioaData, 200);
const startRef = ref<Nullable<OperateNodeType>>(null);
const approverRef = ref<Nullable<OperateNodeType>>(null);
const processingRef = ref<Nullable<OperateNodeType>>(null);
const subFlowRef = ref<Nullable<OperateNodeType>>(null);
const triggerRef = ref<Nullable<OperateNodeType>>(null);
const getDataRef = ref<Nullable<OperateNodeType>>(null);
const addDataRef = ref<Nullable<OperateNodeType>>(null);
const updateDataRef = ref<Nullable<OperateNodeType>>(null);
const deleteDataRef = ref<Nullable<OperateNodeType>>(null);
const launchDataRef = ref<Nullable<OperateNodeType>>(null);
const connectRef = ref<Nullable<OperateNodeType>>(null);
const freeRef = ref<Nullable<OperateNodeType>>(null);
const ratingRef = ref<Nullable<OperateNodeType>>(null);
const complexRatingRef = ref<Nullable<OperateNodeType>>(null);
const crossTableRef = ref<Nullable<OperateNodeType>>(null);
const decisionRef = ref<Nullable<OperateNodeType>>(null);
const decisionStartRef = ref<Nullable<OperateNodeType>>(null);
const decisionEndRef = ref<Nullable<OperateNodeType>>(null);
const conditionBranRef = ref<Nullable<OperateNodeType>>(null);
const rulesRef = ref<Nullable<OperateNodeType>>(null);
const assignmentRef = ref<Nullable<OperateNodeType>>(null);
const multiComputeRef = ref<Nullable<OperateNodeType>>(null);
const endRef = ref<Nullable<OperateNodeType>>(null);
const requiredDisabled = (kingcmaioaKey) => {
  return ['billRule', 'createTime', 'createUser', 'currOrganize', 'currPosition', 'modifyTime', 'modifyUser', 'table'].includes(kingcmaioaKey);
};
const getDataType = (data) => {
  if (!data.__config__ || !data.__config__.kingcmaioaKey) return '';
  const kingcmaioaKey = data.__config__.kingcmaioaKey;
  if (['datePicker', 'inputNumber', 'rate', 'slider'].includes(kingcmaioaKey)) {
    return 'number';
  } else if (['areaSelect', 'cascader', 'checkbox', 'uploadFile', 'uploadImg', 'usersSelect'].includes(kingcmaioaKey)) {
    return 'array';
  } else if (
    ['groupSelect', 'organizeSelect', 'popupSelect', 'popupTableSelect', 'posSelect', 'roleSelect', 'select', 'treeSelect', 'userSelect'].includes(kingcmaioaKey) &&
    data.multiple
  ) {
    return 'array';
  }
  return '';
};
// 所有表单字段
const formFieldsOptions = computed(() => state.formFieldList.filter((o: any) => o.__config__.kingcmaioaKey !== 'table').map((o: any) => ({ ...o, disabled: false })));
// 不包含子表的表单字段
const usedFormItems = computed(() => unref(formFieldsOptions).filter((o) => !o.id.includes('-')));
// 流程时间及通知等用到表单字段
const funcOptions = computed(() => unref(formFieldsOptions).map((o) => ({ ...o, label: o.fullName ? `${o.id}(${o.fullName})` : o.id })));
// 不包含子表的数据来源
const getDataSourceFormList = computed(() =>
  state.dataSourceFormList.map((o: any) => ({
    ...o,
    children: (o.children || []).filter((o: any) => o?.__config__?.kingcmaioaKey !== 'table' && !o?.__config__?.isSubTable),
  })),
);
const noticeOptions = computed(() => {
  const options = [...systemFieldOptions, ...unref(formFieldsOptions)];
  return options.map((o) => ({ ...o, label: o.fullName ? `${o.id}(${o.fullName})` : o.id }));
});
// 审批节点字段
const getApproverNodeOptions = computed(() => {
  if (!props.element) return [];
  const elementRegistry = props.bpmn.get('elementRegistry');
  const currentElement = elementRegistry.get(props.element?.id);
  return getAllPreviousElements(currentElement, typeTask);
});
// 决策流节点字段
const getDecisionNodeOptions = computed(() => {
  if (!props.element) return [];
  const elementRegistry = props.bpmn.get('elementRegistry');
  let currentElement = elementRegistry.get(props.element?.id);
  if (currentElement?.type === bpmnSequenceFlow) {
    currentElement = currentElement.source;
  }
  return getAllPreviousElements(currentElement, 'decision');
});
// 获取公有变量
const geCommonOptions = computed(() => {
  return state.globalForm.publicParameterList.map((item) => {
    return {
      field: `${item.field}`,
      id: `${item.field}`,
      fullName: item.fieldName || item.field,
    };
  });
});
// 获取全局变量
const getGlobalOptions = computed(() => {
  return state.globalForm.globalParameterList.map((item) => {
    return {
      field: `${item.field}`,
      id: `${item.field}`,
      fullName: item.fieldName,
    };
  });
});
const getBindValue = computed(() => ({
  ...props,
  key: props.element?.id ? props.element?.id : Date.now(),
  formConf: getFormConf(),
  printTplOptions: state.printTplOptions,
  prevNodeList: state.prevNodeList,
  beforeNodeOptions: state.beforeNodeOptions,
  sourceIsStart: state.sourceIsStart,
  dataSourceFormList: state.dataSourceFormList,
  formFieldsOptions: unref(formFieldsOptions),
  usedFormItems: unref(usedFormItems),
  funcOptions: unref(funcOptions),
  noticeOptions: unref(noticeOptions),
  nodeOptions: unref(getApproverNodeOptions),
  decisionNodeOptions: unref(getDecisionNodeOptions),
  dataSourceForm: unref(getDataSourceFormList),
  getFormFieldList,
  initFormOperates,
  updateKingcmaioaData,
  updateAllNodeFormOperates,
  transformFormJson,
  transformFieldList,
  updateTransferList,
  updateFormFieldList,
  updateBpmnProperties,
  onConnectNameChange,
  isFree: !!isFreeNode(),
  primaryKeyPolicy: state.primaryKeyPolicy,
  variableOptions: state.variableOptions,
  startOptions: state.startOptions,
  decisionFieldOptions: unref(decisionFieldOptions),
  globalOptions: unref(getGlobalOptions),
  commonOptions: unref(geCommonOptions),
  endOptions: props.endParameterList,
  updateAllDecisionMap,
  getDecisionMap,
}));

const decisionFieldOptions = computed(() => {
  const list: any[] = [];
  if (props.type === 0) {
    const elementRegistry: any = props.bpmn?.get('elementRegistry');
    const kingcmaioaData: any = props.bpmn?.get('kingcmaioaData');
    let element = props?.element;
    if (element?.type === bpmnSequenceFlow) element = props?.element.source;
    const decisionElement = elementRegistry
      ?.getAll()
      .filter((o) => o.wnType === typeDecisionStart && o.businessObject.$attrs?.customGroupId === element?.businessObject.$attrs?.customGroupId);
    if (decisionElement?.length) {
      const decisionStartNode = kingcmaioaData.getValue(decisionElement[0]?.id);
      const startList = decisionStartNode?.startParameterList;
      if (Array.isArray(startList) && startList.length > 0) {
        const startChildren = startList.map((item: any) => ({
          fieldType: null,
          fullName: item.fieldName,
          field: `${item.field}|1`,
          id: `${item.field}|1`,
        }));
        list.push({ fullName: '入参', type: 1, children: startChildren });
      }
    }
  } else if (Array.isArray(props.startParameterList) && props.startParameterList.length > 0) {
    const startChildren = props.startParameterList.map((item: any) => ({
      fieldType: null,
      fullName: item.fieldName,
      field: `${item.field}|1`,
      id: `${item.field}|1`,
    }));
    list.push({ fullName: '入参', type: 1, children: startChildren });
  }
  if (state.globalForm) {
    if (state.globalForm.globalParameterList?.length > 0) {
      list.push({
        type: 4,
        fullName: '全局变量',
        children: unref(
          state.globalForm.globalParameterList.map((item) => {
            return {
              field: `${item.field}|4`,
              id: `${item.field}|4`,
              fullName: item.fieldName,
            };
          }),
        ),
      });
    }
    if (state.globalForm.publicParameterList?.length > 0) {
      list.push({
        type: 5,
        fullName: '公有变量',
        children: unref(
          state.globalForm.publicParameterList.map((item) => {
            return {
              field: `${item.field}|5`,
              id: `${item.field}|5`,
              fullName: item.field,
            };
          }),
        ),
      });
    }
  }
  if (Array.isArray(unref(getDecisionNodeOptions)) && unref(getDecisionNodeOptions).length > 0) {
    list.push({
      type: 6,
      fullName: '节点',
      children: unref(
        getDecisionNodeOptions.value.map((item) => {
          return {
            ...item,
            id: `${item.id}|6`,
            field: `${item.id}|6`,
          };
        }),
      ),
    });
  }
  return list;
});

watch(
  () => props.element,
  () => {
    init();
  },
);
function init() {
  handleNull();
  isStartNode() && initStartNodeData();
  isApproverNode() && initApproverNodeData();
  isProcessingNode() && initProcessingNodeData();
  isSubFlowNode() && initSubFlowNodeData();
  isConnectNode() && initConnectNodeData();
  isFreeNode() && initFreeNodeData();
  isRatingNode() && initRatingNodeData();
  isComplexRatingNode() && initComplexRatingNodeData();
  isCrossTableNode() && initCrossTableNodeData();
  isConditionBranchNode() && initConditionBranchNodeData();
  isEndNode() && initEndNodeData();
  isDecisionStartNode() && initDecisionStartNodeData();
  isDecisionEndNode() && initDecisionEndNodeData();
  isRulesNode() && initRulesNodeData();
  isMultiComputeNode() && initMultiComputeNodeData();
  isAssignmentNode() && initAssignmentNodeData();
  if (
    isTriggerNode() ||
    isEventTriggerNode() ||
    isTimeTriggerNode() ||
    isNoticeTriggerNode() ||
    isWebhookTriggerNode() ||
    isGetDataNode() ||
    isAddDataNode() ||
    isUpdateDataNode() ||
    isDeleteDataNode() ||
    isDataInterfaceNode() ||
    isMessageNode() ||
    isLaunchFlowNode() ||
    isScheduleNode() ||
    isOutsideNode() ||
    isDecisionNode()
  ) {
    initCommonTaskData();
  }
  !props.element && initGlobalNodeData();
}
function handleNull() {
  state.formFieldList = [];
  state.dataSourceFormList = [];
}
// 初始化全局属性
function initGlobalNodeData() {
  state.globalForm = cloneDeep([2, 4].includes(props.type) ? nodeConfig.defaultTaskGlobalForm : nodeConfig.defaultGlobalForm);
  const properties = cloneDeep(getKingcmaioaData('global') || {});
  Object.assign(state.globalForm, properties);
  if (!state.globalForm.formId) return;
  getFormByAllFormMap(state.globalForm.formId);
}
// 初始化发起人节点数据
function initStartNodeData() {
  state.startForm = cloneDeep(nodeConfig.defaultStartForm);
  if (props.type === 3) state.startForm.freeNode = true;
  const properties = cloneDeep(getKingcmaioaData(props.element.id) || {});
  Object.assign(state.startForm, properties);
  state.oldFormId = state.startForm.formId;
  if (!state.oldFormId) return;
  getFormByAllFormMap(state.oldFormId);
  nextTick(() => unref(startRef)?.updateCheckStatus());
  getFormFieldList(state.startForm.formId, 'startForm', true);
}
// 初始化自由节点数据
function initFreeNodeData() {
  state.freeForm = cloneDeep(nodeConfig.defaultFreeForm);
  const properties = cloneDeep(getKingcmaioaData(props.element.id) || {});
  const global = getKingcmaioaData('global');
  const formId = properties.formId || global.formId;
  state.oldFormId = formId;
  getFormByAllFormMap(formId);
  properties.formOperates = initFormOperates(properties);
  Object.assign(state.freeForm, properties);
  nextTick(() => unref(freeRef)?.updateCheckStatus());
  getBeforeNodeOptions();
  getPrevNodeOptions();
  if (global.hasAloneConfigureForms && state.freeForm.formId) getFormFieldList(state.freeForm.formId, 'freeForm', true);
}
// 初始化审批节点数据
function initApproverNodeData() {
  state.approverForm = cloneDeep(nodeConfig.defaultApproverForm);
  const properties = cloneDeep(getKingcmaioaData(props.element.id) || {});
  const global = getKingcmaioaData('global');
  const formId = properties.formId || global.formId;
  state.oldFormId = formId;
  getFormByAllFormMap(formId);
  properties.formOperates = initFormOperates(properties);
  Object.assign(state.approverForm, properties);
  nextTick(() => unref(approverRef)?.updateCheckStatus());
  getBeforeNodeOptions();
  getPrevNodeOptions();
  if (global.hasAloneConfigureForms && state.approverForm.formId) getFormFieldList(state.approverForm.formId, 'approverForm', true);
}
// 初始化办理节点数据
function initProcessingNodeData() {
  state.processingForm = cloneDeep(nodeConfig.defaultProcessingForm);
  const properties = cloneDeep(getKingcmaioaData(props.element.id) || {});
  const global = getKingcmaioaData('global');
  const formId = properties.formId || global.formId;
  state.oldFormId = formId;
  getFormByAllFormMap(formId);
  properties.formOperates = initFormOperates(properties);
  Object.assign(state.processingForm, properties);
  nextTick(() => unref(processingRef)?.updateCheckStatus());
  getBeforeNodeOptions();
  getPrevNodeOptions();
  if (global.hasAloneConfigureForms && state.processingForm.formId) getFormFieldList(state.processingForm.formId, 'processingForm', true);
}
// 初始化子流程
function initSubFlowNodeData() {
  state.subFlowForm = cloneDeep(nodeConfig.defaultSubFlowForm);
  const properties = cloneDeep(getKingcmaioaData(props.element.id) || {});
  Object.assign(state.subFlowForm, properties);
  getBeforeNodeOptions();
  getPrevNodeOptions();
  const global = getKingcmaioaData('global');
  const formId = properties.formId || global.formId;
  getFormByAllFormMap(formId);
  updateFlowInfo('subFlowForm');
}
// 初始化连接线
function initConnectNodeData() {
  getConnectNodeFieldList();
  state.connectForm = cloneDeep(nodeConfig.defaultConnectForm);
  const properties = cloneDeep(getKingcmaioaData(props.element.id) || { nodeId: props.element.id });
  Object.assign(state.connectForm, properties);
  // 初始化条件表单数据
  const nodeConditions = properties.conditions || [];
  for (let i = 0; i < nodeConditions.length; i++) {
    for (let j = 0; j < unref(usedFormItems).length; j++) {
      if (nodeConditions[i].id === unref(usedFormItems)[j].id) {
        nodeConditions[i] = { ...nodeConditions[i], ...unref(usedFormItems)[j] };
      }
    }
  }
  state.connectForm.conditions = cloneDeep(nodeConditions || []);
  state.connectForm.matchLogic = properties.matchLogic || 'and';
  // 连接线来源是否是开始节点
  const elementRegistry: any = props.bpmn.get('elementRegistry');
  const connectElement = elementRegistry.get(props.element.id);
  state.sourceIsStart = connectElement?.source?.wnType == 'start';
  nextTick(() => {
    getDataSourceForm(); // 数据来源
  });
  nextTick(() => unref(eval(`connectRef`))?.initCondition());
}
// 初始化任务流程节点
function initCommonTaskData() {
  let key = props.element.wnType;
  const type: any = props.element.wnType;
  const form = `${type}Form`;
  handleProperties(form);
  if (isTriggerNode()) {
    const preNode = NodeUtils.getPreNodeList(toRaw(props.element))[0];
    const preNodeForm = getKingcmaioaData(preNode?.id);
    const global = getKingcmaioaData('global');
    state.triggerForm.formId = preNodeForm?.formId || global.formId;
    state.triggerForm.formName = preNodeForm?.formName || global.formName;
    if (state.triggerForm.triggerEvent == 1) state.triggerForm.triggerEvent = 2;
  }
  state.oldFormId = state[form].formId;
  if (isTriggerNode() || isEventTriggerNode() || isAddDataNode() || isUpdateDataNode() || isDeleteDataNode()) {
    getFormByAllFormMap(state[form].formId);
  }
  if (isLaunchFlowNode()) {
    state.processingForm = cloneDeep(nodeConfig.defaultProcessingForm);
    const properties = cloneDeep(getKingcmaioaData(props.element.id) || {});
    const global = getKingcmaioaData('global');
    const formId = properties.formId || global.formId;
    state.oldFormId = formId;
    getFormByAllFormMap(formId);
  }
  if (isScheduleNode() && !state[form]?.duration) state[form].duration = baseStore.getSysConfig?.duration;
  if (isTriggerNode() || isEventTriggerNode() || isGetDataNode() || isAddDataNode() || isUpdateDataNode() || isDeleteDataNode()) {
    if (isEventTriggerNode()) key = 'trigger';
    nextTick(() => unref(eval(`${key}Ref`))?.initCondition());
  }
  if (isWebhookTriggerNode() || isOutsideNode()) initWebhookTriggerNodeData(form); // 初始化webhook
  if (isOutsideNode() || isDecisionNode()) {
    getPrevNodeOptions();
  }
  isTriggerNode() && getFormFieldList(state[form].formId, form); // 初始化表单信息
  isLaunchFlowNode() && updateFlowInfo('launchFlowForm'); // 更新流程信息
  // 标准、简单流程的分组id
  if (props?.element?.businessObject.$attrs?.customGroupId) {
    const nodeForm = getKingcmaioaData(props?.element.id);
    nodeForm.groupId = props.element.businessObject.$attrs.customGroupId;
  }
  nextTick(() => {
    getDataSourceForm(); // 数据来源
  });
}
// 初始化决策开始节点
function initDecisionStartNodeData() {
  state.decisionStartForm = cloneDeep(nodeConfig.defaultDecisionStartForm);
  const properties = cloneDeep(getKingcmaioaData(props.element.id) || {});
  getPrevNodeOptions();
  setGroupId();
  properties.formOperates = initFormOperates(properties);
  Object.assign(state.decisionStartForm, properties);
}
// 初始化决策结束节点
function initDecisionEndNodeData() {
  state.decisionEndForm = cloneDeep(nodeConfig.defaultDecisionEndForm);
  const properties = cloneDeep(getKingcmaioaData(props.element.id) || {});
  setGroupId();
  properties.formOperates = initFormOperates(properties);
  Object.assign(state.decisionEndForm, properties);
}
// 初始化简单评分
function initRatingNodeData() {
  state.ratingForm = cloneDeep(nodeConfig.defaultRatingForm);
  const properties = cloneDeep(getKingcmaioaData(props.element.id) || {});
  const global = getKingcmaioaData('global');
  const formId = properties.formId || global.formId;
  state.oldFormId = formId;
  getFormByAllFormMap(formId);
  properties.formOperates = initFormOperates(properties);
  Object.assign(state.ratingForm, properties);
  nextTick(() => unref(ratingRef)?.initExceptionRule());
  setGroupId();
  if (global.hasAloneConfigureForms && state.ratingForm.formId) getFormFieldList(state.ratingForm.formId, 'ratingForm', true);
}
// 初始化复杂评分
function initComplexRatingNodeData() {
  state.complexRatingForm = cloneDeep(nodeConfig.defaultComplexRatingForm);
  const properties = cloneDeep(getKingcmaioaData(props.element.id) || {});
  const global = getKingcmaioaData('global');
  const formId = properties.formId || global.formId;
  state.oldFormId = formId;
  getFormByAllFormMap(formId);
  setGroupId();
  properties.formOperates = initFormOperates(properties);
  Object.assign(state.complexRatingForm, properties);
  nextTick(() => unref(complexRatingRef)?.initExceptionRule());
  if (global.hasAloneConfigureForms && state.complexRatingForm.formId) getFormFieldList(state.complexRatingForm.formId, 'complexRatingForm', true);
}
// 初始化交叉表单
function initCrossTableNodeData() {
  state.crossTableForm = cloneDeep(nodeConfig.defaultCrossTableForm);
  const properties = cloneDeep(getKingcmaioaData(props.element.id) || {});
  properties.formOperates = initFormOperates(properties);
  Object.assign(state.crossTableForm, properties);
  setGroupId();
  nextTick(() => unref(crossTableRef)?.initExceptionRule());
}
// 初始化逻辑流-条件分支节点
function initConditionBranchNodeData() {
  state.conditionBranForm = cloneDeep(nodeConfig.defaultConditionBranForm);
  const properties = cloneDeep(getKingcmaioaData(props.element.id) || {});
  properties.formOperates = initFormOperates(properties);
  Object.assign(state.conditionBranForm, properties);
  setGroupId();
  nextTick(() => unref(conditionBranRef)?.initExceptionRule());
}
// 初始化结束节点数据
function initEndNodeData() {
  state.endForm = cloneDeep(nodeConfig.defaultEndForm);
  const properties = cloneDeep(getKingcmaioaData(props.element.id) || {});
  properties.formOperates = initFormOperates(properties);
  Object.assign(state.endForm, properties);
  nextTick(() => unref(endRef)?.initExceptionRule());
}
// 初始化逻辑流-规则集
function initRulesNodeData() {
  state.rulesForm = cloneDeep(nodeConfig.defaultRulesForm);
  const properties = cloneDeep(getKingcmaioaData(props.element.id) || {});
  // 初始化条件表单数据
  const nodeConditions = properties.rulesConfig?.conditions || [];
  for (let i = 0; i < nodeConditions.length; i++) {
    for (let j = 0; j < unref(usedFormItems).length; j++) {
      if (nodeConditions[i].id === unref(usedFormItems)[j].id) {
        nodeConditions[i] = { ...nodeConditions[i], ...unref(usedFormItems)[j] };
      }
    }
  }
  state.rulesForm.conditions = cloneDeep(nodeConditions || []);
  state.rulesForm.matchLogic = properties.matchLogic || 'and';
  properties.formOperates = initFormOperates(properties);
  Object.assign(state.rulesForm, properties);
  setGroupId();
  nextTick(() => unref(rulesRef)?.initExceptionRule());
}
// 初始化逻辑流-多元计算
function initMultiComputeNodeData() {
  state.multiComputeForm = cloneDeep(nodeConfig.defaultMultiComputeForm);
  const properties = cloneDeep(getKingcmaioaData(props.element.id) || {});
  properties.formOperates = initFormOperates(properties);
  Object.assign(state.multiComputeForm, properties);
  setGroupId();
  nextTick(() => unref(multiComputeRef)?.initExceptionRule());
}
// 初始化逻辑流-赋值节点
function initAssignmentNodeData() {
  state.assignmentForm = cloneDeep(nodeConfig.defaultAssignmentForm);
  const properties = cloneDeep(getKingcmaioaData(props.element.id) || {});
  state.rulesForm.assignmentConfig = cloneDeep(properties.assignmentConfig || []);
  properties.formOperates = initFormOperates(properties);
  Object.assign(state.assignmentForm, properties);
  setGroupId();
  nextTick(() => unref(assignmentRef)?.initExceptionRule());
}
// 初始化通用节点数据
async function initWebhookTriggerNodeData(form) {
  if (!state[form].webhookUrl) {
    const res = await getWebhookUrl(props.flowInfo.flowId);
    if (!res) return;
    state[form].webhookUrl = res.data.webhookUrl;
    state[form].webhookGetFieldsUrl = res.data.requestUrl;
    state[form].webhookRandomStr = res.data.randomStr;
  }
}
// 判断是否是发起节点
function isStartNode() {
  return props.element?.wnType ? NodeUtils.isStartNode({ type: props.element.wnType }) : false;
}
// 判断是否是审批节点
function isApproverNode() {
  return props.element?.wnType ? NodeUtils.isApproverNode({ type: props.element.wnType }) : false;
}
// 判断是否是办理节点
function isProcessingNode() {
  return props.element?.wnType ? NodeUtils.isProcessingNode({ type: props.element.wnType }) : false;
}
//  判断是否是子流程节点
function isSubFlowNode() {
  return props.element?.wnType ? NodeUtils.isSubFlowNode({ type: props.element.wnType }) : false;
}
//  判断是否是连接线
function isConnectNode() {
  return props.element?.type ? NodeUtils.isConnectNode({ type: props.element.type }) : false;
}
//  判断是否是触发节点
function isTriggerNode() {
  return props.element?.wnType ? NodeUtils.isTriggerNode({ type: props.element.wnType }) : false;
}
//  判断是否是事件触发节点
function isEventTriggerNode() {
  return props.element?.wnType ? NodeUtils.isEventTriggerNode({ type: props.element.wnType }) : false;
}
//  判断是否是定时触发节点
function isTimeTriggerNode() {
  return props.element?.wnType ? NodeUtils.isTimeTriggerNode({ type: props.element.wnType }) : false;
}
//  判断是否是通知触发节点
function isNoticeTriggerNode() {
  return props.element?.wnType ? NodeUtils.isNoticeTriggerNode({ type: props.element.wnType }) : false;
}
//  判断是否是Webhook触发节点
function isWebhookTriggerNode() {
  return props.element?.wnType ? NodeUtils.isWebhookTriggerNode({ type: props.element.wnType }) : false;
}
//  判断是否是获取数据节点
function isGetDataNode() {
  return props.element?.wnType ? NodeUtils.isGetDataNode({ type: props.element.wnType }) : false;
}
//  判断是否是新增数据节点
function isAddDataNode() {
  return props.element?.wnType ? NodeUtils.isAddDataNode({ type: props.element.wnType }) : false;
}
//  判断是否是更新数据节点
function isUpdateDataNode() {
  return props.element?.wnType ? NodeUtils.isUpdateDataNode({ type: props.element.wnType }) : false;
}
//  判断是否是删除数据节点
function isDeleteDataNode() {
  return props.element?.wnType ? NodeUtils.isDeleteDataNode({ type: props.element.wnType }) : false;
}
//  判断是否是数据接口节点
function isDataInterfaceNode() {
  return props.element?.wnType ? NodeUtils.isDataInterfaceNode({ type: props.element.wnType }) : false;
}
//  判断是否是消息通知节点
function isMessageNode() {
  return props.element?.wnType ? NodeUtils.isMessageNode({ type: props.element.wnType }) : false;
}
//  判断是否是发起审批节点
function isLaunchFlowNode() {
  return props.element?.wnType ? NodeUtils.isLaunchFlowNode({ type: props.element.wnType }) : false;
}
//  判断是否是日程节点
function isScheduleNode() {
  return props.element?.wnType ? NodeUtils.isScheduleNode({ type: props.element.wnType }) : false;
}
//  判断是否是外部节点
function isOutsideNode() {
  return props.element?.wnType ? NodeUtils.isOutsideNode({ type: props.element.wnType }) : false;
}
// 判断是否是自由节点
function isFreeNode() {
  return props.element?.wnType ? NodeUtils.isFreeNode({ type: props.element.wnType }) : false;
}
// 判断是否是简单评分
function isRatingNode() {
  return props.element?.wnType ? NodeUtils.isRatingNode({ type: props.element.wnType }) : false;
}
// 判断是否是复杂评分
function isComplexRatingNode() {
  return props.element?.wnType ? NodeUtils.isComplexRatingNode({ type: props.element.wnType }) : false;
}
// 判断是否是交叉表单
function isCrossTableNode() {
  return props.element?.wnType ? NodeUtils.isCrossTableNode({ type: props.element.wnType }) : false;
}
// 判断是否是决策节点
function isDecisionNode() {
  return props.element?.wnType ? NodeUtils.isDecisionNode({ type: props.element.wnType }) : false;
}
// 判断是否是内嵌决策流开始
function isDecisionStartNode() {
  return props.element?.wnType ? NodeUtils.isDecisionStartNode({ type: props.element.wnType }) : false;
}
// 判断是否是内嵌决策流结束
function isDecisionEndNode() {
  return props.element?.wnType ? NodeUtils.isDecisionEndNode({ type: props.element.wnType }) : false;
}
function isEndNode() {
  return props.element?.wnType ? NodeUtils.isEndNode({ type: props.element.wnType }) : false;
}
// 判断是条件分支节点
function isConditionBranchNode() {
  return props.element?.wnType ? NodeUtils.isConditionBranchNode({ type: props.element.wnType }) : false;
}
function isRulesNode() {
  return props.element?.wnType ? NodeUtils.isRules({ type: props.element.wnType }) : false;
}
function isMultiComputeNode() {
  return props.element?.wnType ? NodeUtils.isMultiCompute({ type: props.element.wnType }) : false;
}
function isAssignmentNode() {
  return props.element?.wnType ? NodeUtils.isAssignment({ type: props.element.wnType }) : false;
}
function getFormByAllFormMap(formId) {
  const global = getKingcmaioaData('global');
  state.formFieldList = [];
  if (formId && global.allFormMap && global.allFormMap[`form_${formId}`]) state.formFieldList = global.allFormMap[`form_${formId}`] || [];
}
function getDecisionMap(formId) {
  const global = getKingcmaioaData('global');
  if (formId && global.allDecisionMap && global.allDecisionMap[`form_${formId}`]) return global.allDecisionMap[`form_${formId}`] || [];
  return [];
}
function handleProperties(form) {
  state[form] = cloneDeep(nodeConfig[transformLetter(form)]);
  const properties = cloneDeep(getKingcmaioaData(props.element.id) || {});
  Object.assign(state[form], properties);
}
function transformLetter(str) {
  return `default${str[0].toUpperCase()}${str.slice(1)}`;
}
function getKingcmaioaData(key) {
  const kingcmaioaData: any = props.bpmn?.get('kingcmaioaData');
  return kingcmaioaData?.data[key];
}
function getFormConf() {
  if (isStartNode()) return state.startForm;
  if (isApproverNode()) return state.approverForm;
  if (isProcessingNode()) return state.processingForm;
  if (isSubFlowNode()) return state.subFlowForm;
  if (isConnectNode()) return state.connectForm;
  if (isTriggerNode()) return state.triggerForm;
  if (isNoticeTriggerNode()) return state.noticeTriggerForm;
  if (isEventTriggerNode()) return state.eventTriggerForm;
  if (isTimeTriggerNode()) return state.timeTriggerForm;
  if (isWebhookTriggerNode()) return state.webhookTriggerForm;
  if (isGetDataNode()) return state.getDataForm;
  if (isAddDataNode()) return state.addDataForm;
  if (isUpdateDataNode()) return state.updateDataForm;
  if (isDeleteDataNode()) return state.deleteDataForm;
  if (isDataInterfaceNode()) return state.dataInterfaceForm;
  if (isMessageNode()) return state.messageForm;
  if (isLaunchFlowNode()) return state.launchFlowForm;
  if (isScheduleNode()) return state.scheduleForm;
  if (isOutsideNode()) return state.outsideForm;
  if (isFreeNode()) return state.freeForm;
  if (isComplexRatingNode()) return state.complexRatingForm;
  if (isRatingNode()) return state.ratingForm;
  if (isCrossTableNode()) return state.crossTableForm;
  if (isDecisionNode()) return state.decisionForm;
  if (isDecisionStartNode()) return state.decisionStartForm;
  if (isDecisionEndNode()) return state.decisionEndForm;
  if (isConditionBranchNode()) return state.conditionBranForm;
  if (isRulesNode()) return state.rulesForm;
  if (isAssignmentNode()) return state.assignmentForm;
  if (isMultiComputeNode()) return state.multiComputeForm;
  if (isEndNode()) return state.endForm;
  return state.globalForm;
}
function getPrintTplList() {
  getPrintDevSelector().then((res) => {
    nextTick(() => {
      state.printTplOptions = res.data.list.filter((o) => o.children && o.children.length).map((o) => ({ ...o, hasChildren: true }));
    });
  });
}
/**
 * 获取连接线的表单字段
 */
function getConnectNodeFieldList() {
  // 获取当前选中节点的来源节点（上一节点）
  let prevNodeId = toRaw(props.element).source.id;
  if (hasGatewayType.has(toRaw(props.element).source.wnType)) {
    prevNodeId = toRaw(props.element).source.incoming[0]?.source.id;
  }
  if (prevNodeId) {
    const kingcmaioaData: any = props.bpmn.get('kingcmaioaData');
    const global = kingcmaioaData.getValue('global');
    const formId = kingcmaioaData.getValue(prevNodeId, 'formId') || global.formId;
    if (props.element?.source?.wnType === typeDecision) {
      getDecisionMap(prevNodeId);
      return;
    }
    getFormByAllFormMap(formId);
    state.formFieldList = state.formFieldList.filter((o: any) => o.__config__.kingcmaioaKey !== 'table');
  } else {
    state.formFieldList = [];
  }
}
/**
 * 更新bpmn中属性和展示
 * @param key  更新的key
 * @param value  更新的value
 */
function updateBpmnProperties(key, value) {
  if (!props.element) return;
  const modeling: any = props.bpmn.get('modeling');
  const element = props.bpmn.get('elementRegistry').get(props.element.id);
  element[key] = value;
  modeling.updateProperties(element, {});
}
/**
 * 往global节点设置发起节点的表单id（方便allFormMap）
 */
function updateGlobalFormId(formId, formName) {
  const kingcmaioaData: any = props.bpmn.get('kingcmaioaData');
  kingcmaioaData.setValue('global', { formId, formName });
}
function getFormFieldList(id, form, isSameForm = false, updateFormOperates = true) {
  if (!id) return;
  return new Promise((resolve, reject) => {
    getConfigData(id)
      .then((res) => {
        const { type = 1, formData } = res.data;
        let fieldList: any = [];
        let formJson: any = {};
        if (formData) formJson = JSON.parse(formData);
        if (formJson.primaryKeyPolicy) state[form].primaryKeyPolicy = formJson.primaryKeyPolicy;
        fieldList = type == 2 ? transformFormJson(formJson) : formJson.fields;
        const list: any[] = transformFieldList(fieldList);
        state.formFieldList = list;
        if (updateFormOperates) state[form].formOperates = initFormOperates(state[form], true, isSameForm);
        updateAllFormMap(id, list);
        // 更新所有没设置表单的节点的表单权限
        if (form === 'startForm') updateAllNodeFormOperates(isSameForm);
        // 任务流程更新条件组
        if (['deleteDataForm', 'getDataForm'].includes(form)) handleGetDataForm(form, list);
        if (form === 'addDataForm') updateTransferList(form);
        if (['addDataForm', 'deleteDataForm', 'eventTriggerForm', 'getDataForm', 'updateDataForm'].includes(form)) {
          if (form == 'eventTriggerForm') form = 'triggerForm';
          unref(eval(`${state[form].type}Ref`))?.initCondition();
        }
        resolve({ primaryKeyPolicy: formJson.primaryKeyPolicy });
      })
      .catch((error) => {
        reject(error);
      });
  });
}
/**
 * 更新全局属性中的allFormMap
 * @param id  id
 * @param list 数据
 */
function updateAllFormMap(id, list) {
  const kingcmaioaData: any = props.bpmn.get('kingcmaioaData');
  const global = kingcmaioaData.getValue('global');
  if (state.oldFormId && !getHasSameFormId(state.oldFormId)) delete global.allFormMap[`form_${state.oldFormId}`];
  if (id) global.allFormMap[`form_${id}`] = list.map((o) => ({ ...o, disabled: false }));
  kingcmaioaData.setValue('global', global);
  state.oldFormId = id;
}
function updateAllDecisionMap(id, list) {
  const kingcmaioaData: any = props.bpmn.get('kingcmaioaData');
  const global = kingcmaioaData.getValue('global');
  if (id) global.allDecisionMap[`form_${id}`] = list.map((o) => ({ ...o, disabled: false }));
  kingcmaioaData.setValue('global', global);
}
/**
 * 判断其他节点是否跟当前节点旧表单同一表单
 * @param formId  表单id
 */
function getHasSameFormId(formId) {
  if (!formId) return false;
  let hasSameFormId = false;
  const kingcmaioaData: any = props.bpmn.get('kingcmaioaData');
  for (const key in kingcmaioaData.data) {
    const data = kingcmaioaData.data[key];
    if (data?.nodeId !== props.element?.id && data?.formId === formId) {
      hasSameFormId = true;
      break;
    }
  }
  return hasSameFormId;
}
function transformFormJson(list) {
  const fieldList = list.map((o) => ({
    __config__: {
      label: o.fieldName,
      kingcmaioaKey: o.kingcmaioaKey || '',
      required: o.required || false,
    },
    __vModel__: o.fieldId,
    multiple: o.multiple || false,
  }));
  return fieldList;
}
function transformFieldList(formFieldList) {
  const list: any[] = [];
  const loop = (data, parent?) => {
    if (!data) return;
    if (data.__vModel__) {
      const isTableChild = parent && parent.__config__ && parent.__config__.kingcmaioaKey === 'table';
      const item: any = {
        id: isTableChild ? `${parent.__vModel__}-${data.__vModel__}` : data.__vModel__,
        fullName: isTableChild ? `${parent.__config__.label}-${data.__config__.label}` : data.__config__.label,
        ...omit(data, ['__config__', 'on', 'style', 'templateJson', 'addTableConf', 'tableConf']),
        __vModel__: isTableChild ? `${parent.__vModel__}-${data.__vModel__}` : data.__vModel__,
        __config__: {
          label: isTableChild ? `${parent.__config__.label}-${data.__config__.label}` : data.__config__.label,
          ...data.__config__,
        },
      };
      const config = item.__config__;
      if (dyOptionsList.includes(config.kingcmaioaKey) && config.dataType !== 'static') delete item.options;
      list.push(item);
    }
    if (Array.isArray(data)) data.forEach((d) => loop(d, parent));
    if (data.__config__ && data.__config__.children && Array.isArray(data.__config__.children)) {
      loop(data.__config__.children, data);
    }
  };
  loop(formFieldList);
  return list;
}
function updateFormFieldList(data) {
  state.formFieldList = data || [];
  updateAllFormMap('', data);
}
function initFormOperates(form, isUpdate = false, isSameForm = false) {
  const formOperates = form.formOperates || [];
  let res: any[] = [];
  const getWriteById = (id) => {
    const arr = formOperates.filter((o) => o.id === id);
    return arr.length ? arr[0].write : NodeUtils.isStartNode(form);
  };
  const getReadById = (id) => {
    const arr = formOperates.filter((o) => o.id === id);
    return arr.length ? arr[0].read : true;
  };
  const getRequiredById = (id) => {
    const arr = formOperates.filter((o) => o.id === id);
    return arr.length ? arr[0].required : false;
  };
  if (!formOperates.length || isUpdate) {
    for (let i = 0; i < state.formFieldList.length; i++) {
      const data: any = state.formFieldList[i];
      res.push({
        id: data.id,
        name: data.fullName,
        required: isSameForm ? data.__config__.required || getRequiredById(data.id) : data.__config__.required,
        requiredDisabled: requiredDisabled(data.__config__.kingcmaioaKey) || data.__config__.required,
        kingcmaioaKey: data.__config__.kingcmaioaKey,
        dataType: getDataType(data),
        read: isSameForm ? getReadById(data.id) : true,
        write: isSameForm ? getWriteById(data.id) : NodeUtils.isStartNode(form),
      });
    }
  } else {
    res = formOperates;
  }
  return res;
}
// 更新所有节点表单权限
function updateAllNodeFormOperates(isSameForm = false, clearAll = false) {
  const kingcmaioaData: any = props.bpmn.get('kingcmaioaData');
  for (const key in kingcmaioaData.data) {
    const data = kingcmaioaData.data[key];
    if (['approver', 'processing'].includes(data.type) && !data.formId) {
      kingcmaioaData.setValue(key, { formOperates: initFormOperates(data, true, isSameForm) });
    }
    // 取消勾选允许审批节点独立配置表单对每个审批节点的表单数据做清空处理
    if (['approver', 'processing'].includes(data.type) && clearAll) {
      let formFieldList = [];
      const global = kingcmaioaData.getValue('global');
      const formId = global.formId;
      state.oldFormId = data.formId;
      if (formId && global.allFormMap && global.allFormMap[`form_${formId}`]) {
        formFieldList = global.allFormMap[`form_${formId}`] || [];
      }
      updateFormFieldList(formFieldList);
      kingcmaioaData.setValue(key, { formOperates: initFormOperates(data, true, isSameForm), formId: '', formName: '', assignList: [] });
    }
  }
}
function handleSetKingcmaioaData() {
  const formConf = getFormConf();
  const kingcmaioaData: any = props.bpmn?.get('kingcmaioaData');
  if (formConf.nodeId) kingcmaioaData?.setValue(formConf.nodeId, formConf);
}
function getPrevNodeOptions() {
  const kingcmaioaData: any = props.bpmn.get('kingcmaioaData');
  const elementRegistry = props.bpmn.get('elementRegistry');
  state.prevNodeList = [];
  const getPrevNodeList = (list) => {
    for (const element of list) {
      const id = element.businessObject.sourceRef.id;
      const fullName = kingcmaioaData.getValue(id, 'nodeName');
      let formId = kingcmaioaData.getValue(id, 'formId');
      const type = kingcmaioaData.getValue(id, 'type');
      if (
        ['confluence', 'gateway', 'subFlow', typeDecision, typeDecisionEnd, typeDecisionStart].includes(type) ||
        hasGatewayType.has(type) ||
        changeTypeByDecisionShape[type]
      ) {
        const subFlowElement = elementRegistry.get(id);
        getPrevNodeList(subFlowElement?.incoming || []);
      } else {
        if (type === 'outside' || type === typeDecision) formId = kingcmaioaData.getValue(id, 'nodeId');
        if (!state.prevNodeList.some((o) => o.id === id)) state.prevNodeList.push({ fullName, id, type, formId: formId || id });
      }
    }
  };
  getPrevNodeList(toRaw(props.element)?.incoming || []);
}
function getBeforeNodeOptions() {
  const kingcmaioaData: any = props.bpmn.get('kingcmaioaData');
  const elementRegistry = props.bpmn.get('elementRegistry');
  const list: any[] = toRaw(props.element)?.incoming || [];
  const newList: any[] = [];
  const newLineList: any[] = [];
  const loop = (data) => {
    for (const datum of data) {
      const id = datum.businessObject.sourceRef.id;
      const fullName = kingcmaioaData.getValue(id, 'nodeName');
      const formId = kingcmaioaData.getValue(id, 'formId');
      const type = kingcmaioaData.getValue(id, 'type');
      if (NodeUtils.isApproverNode({ type }) || NodeUtils.isProcessingNode({ type })) {
        newList.push({ fullName, id, type, formId });
        newLineList.push(datum.id);
      }
      const element = elementRegistry.get(id);
      if (element?.incoming?.length) {
        for (let j = 0; j < element?.incoming.length; j++) {
          const item = element?.incoming[j];
          if (!newLineList.includes(item.id)) loop([item]);
        }
      }
    }
  };
  loop(list);
  const beforeNodeList: any[] = [];
  for (const element of newList) {
    if (element.id !== props.element.id && !beforeNodeList.some((o) => o.id === element.id)) {
      beforeNodeList.push(element);
    }
  }
  state.beforeNodeOptions = beforeNodeList;
}
function updateFlowInfo(form) {
  if (!state[form].flowId) return;
  getInfo(state[form].flowId).then((res) => {
    const visibleType = res.data.visibleType || 1;
    const launchPermission = form == 'subFlowForm' ? 'subFlowLaunchPermission' : 'launchPermission';
    const approvers = form == 'subFlowForm' ? 'approvers' : 'initiator';
    form == 'subFlowForm' && unref(subFlowRef)?.getSubFlowFormInfo();
    if (visibleType != state[form][launchPermission]) {
      state[form][approvers] = [];
      state[form][launchPermission] = visibleType;
      form == 'launchFlowForm' && unref(launchDataRef)?.getFlowFormFieldList();
    }
  });
}
/**
 * 获取数据源表单（往上递归找获取数据节点和触发节点）
 */
function getDataSourceForm() {
  const global = getKingcmaioaData('global');
  const dataSourceFormList: any = [];
  const loop = (data) => {
    const node = getKingcmaioaData(data?.id);
    if (node.type == 'approver') return;
    const preNodeList = NodeUtils.getPreNodeList(data);
    if (preNodeList?.length) preNodeList.map((o) => loop(o));
    if (
      ['eventTrigger', 'getData', 'trigger', 'webhookTrigger'].includes(node.type) &&
      data.id !== props.element.id &&
      !dataSourceFormList.some((o) => o.id == data.id)
    ) {
      let formFieldList: any[] = [];
      if (node.type == 'getData' || node.type == 'webhookTrigger') {
        formFieldList = cloneDeep(node.formFieldList) || [];
      } else {
        formFieldList = node.formId && global.allFormMap[`form_${node.formId}`] ? cloneDeep(global.allFormMap[`form_${node.formId}`]) : [];
      }
      const boo = formFieldList.some((o) => o.id === '@formId');
      if (!boo) formFieldList.unshift({ fullName: '@表单ID', id: '@formId', label: '@formId(@表单ID)', __config__: { kingcmaioaKey: 'input' } });
      formFieldList = formFieldList
        .filter((o) => o?.__config__?.kingcmaioaKey !== 'table')
        .map((o) => ({
          ...omit(o, ['disabled']),
          label: o.fullName,
          id: `${o.id}|${node.nodeId}`,
          __config__: {
            ...o.__config__,
            isSubTable: node?.formType === 4 ? false : o?.__config__?.isSubTable || o.id.includes('-'),
          },
        }));
      formFieldList?.length &&
        dataSourceFormList.push({ id: data.id, fullName: node.nodeName, label: node.nodeName, children: formFieldList, formType: node.formType });
    }
  };

  if (props?.element) {
    if (props?.element?.type === bpmnSequenceFlow) {
      changeTypeByTaskShape[props.element.target?.wnType] && loop(toRaw(props.element.source));
    } else {
      loop(toRaw(props.element));
    }
  }
  state.dataSourceFormList = dataSourceFormList;
}
function updateTransferList(form) {
  const global = getKingcmaioaData('global');
  const formFieldList = form == 'addDataForm' ? global.allFormMap[`form_${state[form]?.formId}`] || [] : state[form].formFieldList || [];
  const list: any = [];
  for (const element of formFieldList) {
    if (element.__config__?.required) {
      list.push({ targetField: element.id, targetFieldLabel: element.fullName, sourceType: 1, sourceValue: '', required: true });
    }
  }
  state[form].transferList = list;
}
function handleGetDataForm(form, list) {
  if (state[form].formType == 4 || (form == 'deleteDataForm' && state[form].tableType == 1)) {
    state[form].subTableList = cloneDeep(list)
      .filter((o) => o.__config__.kingcmaioaKey == 'table')
      .map((o) => ({ id: o.id, fullName: o.fullName }));
    state[form].cacheFormFieldList = list;
  } else if (form == 'deleteDataForm' && state[form].deleteType == 0 && state[form].tableType == 0) {
    state[form].formFieldList = list.filter((o) => !o?.__config__?.isSubTable);
  } else {
    state[form].formFieldList = list;
  }
}
function updateConnectNameType(data) {
  const elementRegistry: any = props.bpmn.get('elementRegistry');
  const modeling: any = props.bpmn.get('modeling');
  const kingcmaioaData: any = props.bpmn.get('kingcmaioaData');
  const labelElements = elementRegistry.getAll().filter((element) => element.wnType === typeCondition);
  kingcmaioaData.setValue('global', { isShowConditions: data.isShowConditions, showNameType: data.showNameType });
  labelElements.map((label) => {
    modeling.updateProperties(label, {});
    return label;
  });
}
function onConnectNameChange(key, value) {
  if (!props.element) return;
  const modeling: any = props.bpmn.get('modeling');
  const element = props.bpmn.get('elementRegistry').get(`${props.element.id}_condition`);
  if (element) {
    element[key] = value;
    modeling.updateProperties(element, {});
  }
}
function updateDivideRule(type) {
  const element = props.bpmn.get('elementRegistry').get(props.element.id);
  const kingcmaioaData = props.bpmn.get('kingcmaioaData');
  const modeling: any = props.bpmn.get('modeling');
  if (type === 'parallel' || type === 'choose') {
    element?.outgoing.forEach((connect) => {
      const label = props.bpmn.get('elementRegistry').get(`${connect.id}_condition`);
      label && modeling.removeShape(label, { nested: true });
      const data = kingcmaioaData.getValue(connect.id);
      data && kingcmaioaData.setValue(connect.id, { ...data, conditions: [] });
    });
  }
}
function getAllPreviousElements(element, type, visitedIds = new Set(), results: any = []) {
  const kingcmaioaData = props.bpmn.get('kingcmaioaData');
  const data = kingcmaioaData.getValue(element?.id);
  if (!element || visitedIds.has(element.id)) return results;
  visitedIds.add(element.id);
  // 决策流程
  let id = props.element?.id;
  if (props.element?.type === bpmnSequenceFlow && changeTypeByDecisionShape[props.element?.source.wnType]) {
    id = props.element?.source?.id;
  }
  if (type === 'decision' && element.id !== id && element.wnType != typeStart && changeTypeByDecisionShape[element.wnType]) {
    results.push({
      fullName: `${data.nodeName || element.wnName || '节点'}(${element.id})`,
      id: element.id,
    });
  } else if (type === typeTask && element.wnType === typeTask && element.id !== id) {
    results.push({
      fullName: `${element.wnName || data.nodeName || '审批节点'}(${element.id})`,
      id: element.id,
    });
  }
  if (element?.incoming) {
    element.incoming.forEach((connection) => {
      connection?.source && getAllPreviousElements(connection.source, type, visitedIds, results);
    });
  }
  return results;
}
function setGroupId() {
  if (props?.element?.businessObject.$attrs?.customGroupId) {
    const nodeForm = getKingcmaioaData(props?.element.id);
    nodeForm.groupId = props.element.businessObject.$attrs.customGroupId;
  }
}

onMounted(() => {
  getPrintTplList();
  nextTick(() => initGlobalNodeData());
});
</script>
<template>
  <section class="common-pane">
    <template v-if="element">
      <StartNode ref="startRef" v-bind="getBindValue" v-if="isStartNode()" @update-global-form-id="updateGlobalFormId" @update-divide-rule="updateDivideRule" />
      <ApproverNode ref="approverRef" v-bind="getBindValue" v-else-if="isApproverNode()" @update-divide-rule="updateDivideRule" />
      <ProcessingNode ref="processingRef" v-bind="getBindValue" v-else-if="isProcessingNode()" @update-divide-rule="updateDivideRule" />
      <SubFlowNode ref="subFlowRef" v-bind="getBindValue" v-else-if="isSubFlowNode()" @update-divide-rule="updateDivideRule" />
      <ConnectNode ref="connectRef" v-bind="getBindValue" v-else-if="isConnectNode()" />
      <TriggerNode ref="triggerRef" v-bind="getBindValue" v-else-if="isTriggerNode() || isEventTriggerNode()" />
      <TimeTriggerNode v-bind="getBindValue" v-else-if="isTimeTriggerNode()" />
      <NoticeTriggerNode v-bind="getBindValue" v-else-if="isNoticeTriggerNode()" />
      <WebhookTriggerNode v-bind="getBindValue" v-else-if="isWebhookTriggerNode()" />
      <GetDataNode ref="getDataRef" v-bind="getBindValue" v-else-if="isGetDataNode()" />
      <AddDataNode ref="addDataRef" v-bind="getBindValue" v-else-if="isAddDataNode()" />
      <UpdateDataNode ref="updateDataRef" v-bind="getBindValue" v-else-if="isUpdateDataNode()" />
      <DeleteDataNode ref="deleteDataRef" v-bind="getBindValue" v-else-if="isDeleteDataNode()" />
      <DataInterfaceNode v-bind="getBindValue" v-else-if="isDataInterfaceNode()" />
      <MessageNode v-bind="getBindValue" v-else-if="isMessageNode()" />
      <LaunchFlowNode ref="launchDataRef" v-bind="getBindValue" v-else-if="isLaunchFlowNode()" />
      <ScheduleNode v-bind="getBindValue" v-else-if="isScheduleNode()" />
      <OutsideNode v-bind="getBindValue" v-else-if="isOutsideNode()" />
      <FreeNode ref="freeRef" v-bind="getBindValue" v-else-if="isFreeNode()" />
      <RatingNode ref="ratingRef" v-bind="getBindValue" v-else-if="isRatingNode()" />
      <ComplexRatingNode ref="complexRatingRef" v-bind="getBindValue" v-else-if="isComplexRatingNode()" />
      <CrossTableNode ref="crossTableRef" v-bind="getBindValue" v-else-if="isCrossTableNode()" />
      <DecisionNode ref="decisionRef" v-bind="getBindValue" v-else-if="isDecisionNode()" @update-divide-rule="updateDivideRule" />
      <DecisionStartNode ref="decisionStartRef" v-bind="getBindValue" v-else-if="isDecisionStartNode()" />
      <DecisionEndNode ref="decisionEndRef" v-bind="getBindValue" v-else-if="isDecisionEndNode()" @update-divide-rule="updateDivideRule" />
      <ConditionBranchNode ref="conditionBranRef" v-bind="getBindValue" v-else-if="isConditionBranchNode()" />
      <RulesNode ref="rulesRef" v-bind="getBindValue" v-else-if="isRulesNode()" />
      <AssignmentNode ref="assignmentRef" v-bind="getBindValue" v-else-if="isAssignmentNode()" />
      <MultiComputeNode ref="multiComputeRef" v-bind="getBindValue" v-else-if="isMultiComputeNode()" />
      <EndNode ref="endRef" v-bind="getBindValue" v-else />
    </template>
    <GlobalProperties v-bind="getBindValue" @update-connect-name-type="updateConnectNameType" v-else />
  </section>
</template>
