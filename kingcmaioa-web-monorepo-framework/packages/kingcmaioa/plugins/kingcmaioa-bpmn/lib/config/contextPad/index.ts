import {
  bpmnAssignment,
  bpmnChoose,
  bpmnComplexRating,
  bpmnCopy,
  bpmnCrossTable,
  bpmnDecision,
  bpmnDecisionCondition,
  bpmnDecisionEnd,
  bpmnDecisionStart,
  bpmnEnd,
  bpmnEvent,
  bpmnExclusive,
  bpmnExecute,
  bpmnFree,
  bpmnGroup,
  bpmnInclusive,
  bpmnMultiCompute,
  bpmnNotice,
  bpmnOutside,
  bpmnParallel,
  bpmnPaste,
  bpmnProcessing,
  bpmnRating,
  bpmnRules,
  bpmnStart,
  bpmnSubFlow,
  bpmnTask,
  bpmnTime,
  bpmnWebhook,
  typeAddData,
  typeAssignment,
  typeChoose,
  typeComplexRating,
  typeCopy,
  typeCrossTable,
  typeDecision,
  typeDecisionCondition,
  typeDecisionEnd,
  typeDecisionStart,
  typeDelData,
  typeEnd,
  typeEventTrigger,
  typeExclusive,
  typeFree,
  typeGetData,
  typeGroup,
  typeInclusion,
  typeInterface,
  typeLabel,
  typeLaunchFlow,
  typeMessage,
  typeMultiCompute,
  typeNoticeTrigger,
  typeOutside,
  typeParallel,
  typePaste,
  typeProcessing,
  typeRating,
  typeRules,
  typeSchedule,
  typeStart,
  typeSubFlow,
  typeTask,
  typeTimeTrigger,
  typeTrigger,
  typeUpdateData,
  typeWebhookTrigger,
} from '../variableName';

const START = {
  name: 'append.kingcmaioa-start',
  group: 'model',
  className: 'context-pad-start icon-ym icon-ym-flow-node-start',
  icon: 'icon-ym icon-ym-flow-node-start',
  title: '流程发起',
  ymName: 'kingcmaioa-startEvent',
  type: bpmnStart,
  elementName: typeStart,
  wnType: typeStart,
};
const APPROVER = {
  name: 'append.kingcmaioa-task',
  group: 'model',
  className: 'context-pad-approver icon-ym icon-ym-flow-node-approve',
  title: '审批节点',
  type: bpmnTask,
  elementName: typeTask,
  wnType: typeTask,
};
const PROCESSING = {
  name: 'append.kingcmaioa-processing',
  group: 'model',
  className: 'context-pad-processing icon-ym icon-ym-generator-todo',
  title: '办理节点',
  type: bpmnProcessing,
  elementName: typeProcessing,
  wnType: typeProcessing,
};
const SUBFLOW = {
  name: 'append.kingcmaioa-subFlow',
  group: 'model',
  className: 'context-pad-sub-flow icon-ym icon-ym-flow-node-subFlow',
  title: '子流程',
  type: bpmnSubFlow,
  elementName: typeSubFlow,
  wnType: typeSubFlow,
};
const TRIGGER = {
  name: 'append.kingcmaioa-trigger',
  group: 'model',
  className: 'context-pad-trigger icon-ym icon-ym-flow-trigger-event',
  title: '触发节点',
  type: bpmnTask,
  elementName: typeTrigger,
  wnType: typeTrigger,
};
const OUTSIDE = {
  name: 'append.kingcmaioa-outside',
  group: 'model',
  className: 'context-pad-outside icon-ym icon-ym-flow-node-external',
  title: '外部节点',
  type: bpmnOutside,
  elementName: typeOutside,
  wnType: typeOutside,
};
const GROUP = {
  name: 'append.kingcmaioa-group',
  group: 'model',
  className: 'context-pad-sub-flow icon-ym icon-ym-flow-node-subFlow',
  title: '分组',
  type: bpmnGroup,
  elementName: typeGroup,
  wnType: typeGroup,
};
const END = {
  name: 'append.kingcmaioa-end',
  group: 'model',
  className: 'context-pad-end icon-ym icon-ym-flow-node-end',
  title: '结束',
  type: bpmnEnd,
  elementName: typeEnd,
  wnType: typeEnd,
};
const CONNECT = {
  name: 'append.kingcmaioa-connect',
  group: 'connect',
  className: 'context-pad-connect icon-ym icon-ym-flow-line',
  title: '连线',
  type: 'connect',
  wnType: typeLabel,
};
const DELETE = {
  name: 'delete',
  group: 'edit',
  className: 'context-pad-delete icon-ym icon-ym-app-delete',
  title: '删除',
  ymName: 'kingcmaioa-delete',
  type: 'delete',
};
const INCLUSIVE = {
  name: 'append.kingcmaioa-inclusive',
  group: 'model',
  className: 'context-pad-condition icon-ym icon-ym-flow-node-condition-multiple',
  title: '包容分支 ',
  type: bpmnInclusive,
  elementName: typeInclusion,
  wnType: typeInclusion,
};
const PARALLEL = {
  name: 'append.kingcmaioa-parallel',
  group: 'model',
  className: 'context-pad-interflow icon-ym icon-ym-flow-node-parallel',
  title: '并行分支',
  type: bpmnParallel,
  elementName: typeParallel,
  wnType: typeParallel,
};
const EXCLUSIVE = {
  name: 'append.kingcmaioa-exclusive',
  group: 'model',
  className: 'context-pad-branch icon-ym icon-ym-flow-node-condition-single',
  title: '排它分支',
  type: bpmnExclusive,
  elementName: typeExclusive,
  wnType: typeExclusive,
};
const GETDATA = {
  name: 'append.kingcmaioa-getData',
  group: 'model',
  className: 'context-pad-getData icon-ym icon-ym-header-search',
  title: '获取数据',
  type: bpmnExecute,
  elementName: typeGetData,
  wnType: typeGetData,
};
const ADDDATA = {
  name: 'append.kingcmaioa-addData',
  group: 'model',
  className: 'context-pad-addData icon-ym icon-ym-btn-add',
  title: '新增数据',
  type: bpmnExecute,
  elementName: typeAddData,
  wnType: typeAddData,
};
const UPDATEDATA = {
  name: 'append.kingcmaioa-updateData',
  group: 'model',
  className: 'context-pad-updateData icon-ym icon-ym-generator-annular',
  title: '更新数据',
  type: bpmnExecute,
  elementName: typeUpdateData,
  wnType: typeUpdateData,
};
const DELDATA = {
  name: 'append.kingcmaioa-delData',
  group: 'model',
  className: 'context-pad-delData icon-ym icon-ym-btn-clearn',
  title: '删除数据',
  type: bpmnExecute,
  elementName: typeDelData,
  wnType: typeDelData,
};
const INTERFACE = {
  name: 'append.kingcmaioa-interface',
  group: 'model',
  className: 'context-pad-interface icon-ym icon-ym-options',
  title: '数据接口',
  type: bpmnExecute,
  elementName: typeInterface,
  wnType: typeInterface,
};
const LAUNCH = {
  name: 'append.kingcmaioa-launch',
  group: 'model',
  className: 'context-pad-launch icon-ym icon-ym-flow-node-branch',
  title: '发起审批',
  type: bpmnExecute,
  elementName: typeLaunchFlow,
  wnType: typeLaunchFlow,
};
const MESSAGE = {
  name: 'append.kingcmaioa-message',
  group: 'model',
  className: 'context-pad-message icon-ym icon-ym-header-message',
  title: '消息通知',
  type: bpmnExecute,
  elementName: typeMessage,
  wnType: typeMessage,
};
const SCHEDULE = {
  name: 'append.kingcmaioa-schedule',
  group: 'model',
  className: 'context-pad-schedule icon-ym icon-ym-xingcheng',
  title: '创建日程',
  type: bpmnExecute,
  elementName: typeSchedule,
  wnType: typeSchedule,
};
const EVENTTRIGGER = {
  name: 'append.kingcmaioa-event-trigger',
  group: 'model',
  className: 'context-pad-event-trigger icon-ym icon-ym-flow-trigger-event',
  title: '事件触发',
  type: bpmnEvent,
  elementName: typeEventTrigger,
  wnType: typeEventTrigger,
};

const TIMETRIGGER = {
  name: 'append.kingcmaioa-timeout-trigger',
  group: 'model',
  className: 'context-pad-timeout-trigger icon-ym icon-ym-flow-trigger-timer',
  title: '定时触发',
  type: bpmnTime,
  elementName: typeTimeTrigger,
  wnType: typeTimeTrigger,
};
const NOTICETRIGGER = {
  name: 'append.kingcmaioa-notice-trigger',
  group: 'model',
  className: 'context-pad-notice-trigger icon-ym icon-ym-flow-trigger-notice',
  title: '通知触发',
  type: bpmnNotice,
  elementName: typeNoticeTrigger,
  wnType: typeNoticeTrigger,
};
const WEBHOOKTRIGGER = {
  name: 'append.kingcmaioa-webhook-trigger',
  group: 'model',
  className: 'context-pad-webhook-trigger icon-ym icon-ym-flow-trigger-webhook',
  title: 'webhook',
  type: bpmnWebhook,
  elementName: typeWebhookTrigger,
  wnType: typeWebhookTrigger,
};
const COPY = {
  name: 'append.kingcmaioa-copy',
  group: 'model',
  className: 'context-pad-copy ym-custom ym-custom-content-copy',
  title: '复制',
  type: bpmnCopy,
  elementName: null,
  wnType: typeCopy,
};
const PASTE = {
  name: 'append.kingcmaioa-paste',
  group: 'model',
  className: 'context-pad-paste ym-custom ym-custom-content-paste',
  title: '粘贴',
  type: bpmnPaste,
  elementName: null,
  wnType: typePaste,
};
const CHOOSE = {
  name: 'append.kingcmaioa-choose',
  group: 'model',
  className: 'context-pad-condition icon-ym icon-ym-flow-node-branch',
  title: '选择分支',
  type: bpmnChoose,
  elementName: typeChoose,
  wnType: typeChoose,
};
const FREE = {
  name: 'append.kingcmaioa-free',
  group: 'model',
  className: 'context-pad-condition icon-ym icon-ym-flow-node-branch',
  title: '自由节点',
  type: bpmnFree,
  elementName: typeFree,
  wnType: typeFree,
};
const RATING = {
  name: 'append.kingcmaioa-rating',
  group: 'model',
  className: 'context-pad-launch icon-ym icon-ym-flow-node-rate',
  title: '简单评分卡',
  type: bpmnRating,
  elementName: typeRating,
  wnType: typeRating,
};
const CROSSTABLE = {
  name: 'append.kingcmaioa-crossTable',
  group: 'model',
  className: 'context-pad-message icon-ym icon-ym-flow-node-cross-decision-table',
  title: '交叉决策表',
  type: bpmnCrossTable,
  elementName: typeCrossTable,
  wnType: typeCrossTable,
};
const COMPLEXRATING = {
  name: 'append.kingcmaioa-complexRating',
  group: 'model',
  className: 'context-pad-condition icon-ym icon-ym-flow-node-complexRating',
  title: '复杂评分',
  type: bpmnComplexRating,
  elementName: typeComplexRating,
  wnType: typeComplexRating,
};
const DECISION = {
  name: 'append.kingcmaioa-decision',
  group: 'model',
  className: 'context-pad-decision icon-ym icon-ym-flow-node-decision',
  title: '决策节点',
  type: bpmnDecision,
  elementName: typeDecision,
  wnType: typeDecision,
};
const RULES = {
  name: 'append.kingcmaioa-ruleset',
  group: 'model',
  className: 'context-pad-updateData icon-ym icon-ym-flow-node-ruleset',
  title: '规则集',
  type: bpmnRules,
  elementName: typeRules,
  wnType: typeRules,
};
const DECISIONCONDITION = {
  name: 'append.kingcmaioa-rules',
  group: 'model',
  className: 'context-pad-addData  icon-ym icon-ym-flow-node-condition1',
  title: '条件分支',
  type: bpmnDecisionCondition,
  elementName: typeDecisionCondition,
  wnType: typeDecisionCondition,
};
const MULTICOMPUTE = {
  name: 'append.kingcmaioa-multiCompute',
  group: 'model',
  className: 'context-pad-schedule icon-ym icon-ym-flow-node-calculate',
  title: '多元计算',
  type: bpmnMultiCompute,
  elementName: typeMultiCompute,
  wnType: typeMultiCompute,
};
const DECISIONSTART = {
  name: 'append.kingcmaioa-decisionStart',
  group: 'model',
  className: 'context-pad-start icon-ym icon-ym-flow-node-decision-flow',
  title: '决策流程',
  type: bpmnDecisionStart,
  elementName: typeDecisionStart,
  wnType: typeDecisionStart,
};
const ASSIGNMENT = {
  name: 'append.kingcmaioa-decisionStart',
  group: 'model',
  className: 'context-pad-getData icon-ym icon-ym-flow-node-decision-flow',
  title: '赋值节点',
  type: bpmnAssignment,
  elementName: typeAssignment,
  wnType: typeAssignment,
};
const DECISIONEND = {
  name: 'append.kingcmaioa-decisionEnd',
  group: 'model',
  className: 'context-pad-end icon-ym icon-ym-flow-node-end',
  title: '结束节点',
  type: bpmnDecisionEnd,
  elementName: typeDecisionEnd,
  wnType: typeDecisionEnd,
};

interface kingcmaioaConfigBpmnContextPadProp {
  addData: any;
  approver: any;
  assignment: any;
  choose: any;
  complexRating: any;
  connect: any;
  copy: any;
  crossTable: any;
  decision: any;
  decisionCondition: any;
  decisionEnd: any;
  decisionStart: any;
  del: any;
  delData: any;
  end: any;
  event: any;
  exclusive: any;
  free: any;
  getData: any;
  group: any;
  inclusive: any;
  interfaceData: any;
  launch: any;
  message: any;
  multiCompute: any;
  notice: any;
  outside: any;
  parallel: any;
  paste: any;
  processing: any;
  rating: any;
  rules: any;
  schedule: any;
  start: any;
  subFlow: any;
  timeout: any;
  trigger: any;
  updateData: any;
  webhook: any;
}

const kingcmaioaConfigBpmnContextPad: kingcmaioaConfigBpmnContextPadProp = {
  start: START,
  approver: APPROVER,
  subFlow: SUBFLOW,
  end: END,
  connect: CONNECT,
  del: DELETE,
  inclusive: INCLUSIVE,
  parallel: PARALLEL,
  exclusive: EXCLUSIVE,
  group: GROUP,
  trigger: TRIGGER,
  getData: GETDATA,
  addData: ADDDATA,
  updateData: UPDATEDATA,
  delData: DELDATA,
  interfaceData: INTERFACE,
  launch: LAUNCH,
  message: MESSAGE,
  schedule: SCHEDULE,
  event: EVENTTRIGGER,
  timeout: TIMETRIGGER,
  notice: NOTICETRIGGER,
  webhook: WEBHOOKTRIGGER,
  copy: COPY,
  paste: PASTE,
  processing: PROCESSING,
  choose: CHOOSE,
  outside: OUTSIDE,
  free: FREE,
  rating: RATING,
  complexRating: COMPLEXRATING,
  crossTable: CROSSTABLE,
  decision: DECISION,
  rules: RULES,
  decisionCondition: DECISIONCONDITION,
  multiCompute: MULTICOMPUTE,
  decisionStart: DECISIONSTART,
  decisionEnd: DECISIONEND,
  assignment: ASSIGNMENT,
};

export { kingcmaioaConfigBpmnContextPad, kingcmaioaConfigBpmnContextPadProp };
