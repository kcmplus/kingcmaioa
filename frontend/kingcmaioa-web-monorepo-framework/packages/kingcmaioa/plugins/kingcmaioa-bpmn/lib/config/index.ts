import { kingcmaioaApproverConfig } from './element/approver';
import { kingcmaioaDecisionConfig } from './element/decision';
import { kingcmaioaAssignmentConfig } from './element/decisionFlow/assignment';
import { kingcmaioaComplexRatingConfig } from './element/decisionFlow/complexRating';
import { kingcmaioaCrossTableConfig } from './element/decisionFlow/crossTable';
import { kingcmaioaDecisionConditionConfig } from './element/decisionFlow/decisionCondition';
import { kingcmaioaDecisionEndConfig } from './element/decisionFlow/decisionEnd';
import { kingcmaioaDecisionStartConfig } from './element/decisionFlow/decisionStart';
import { kingcmaioaMultiComputeConfig } from './element/decisionFlow/multiCompute';
import { kingcmaioaRatingConfig } from './element/decisionFlow/rating';
import { kingcmaioaRulesConfig } from './element/decisionFlow/rules';
import { kingcmaioaEndConfig } from './element/end';
import { kingcmaioaAddDataConfig } from './element/execute/addData';
import { kingcmaioaDelDataConfig } from './element/execute/delData';
import { kingcmaioaGetDataConfig } from './element/execute/getData';
import { kingcmaioaInterfaceConfig } from './element/execute/interface';
import { kingcmaioaLaunchConfig } from './element/execute/launch';
import { kingcmaioaMessageConfig } from './element/execute/message';
import { kingcmaioaScheduleConfig } from './element/execute/schedule';
import { kingcmaioaUpdateDataConfig } from './element/execute/updateData';
import { kingcmaioaFreeConfig } from './element/free';
import { kingcmaioaChooseConfig } from './element/gateway/choose';
import { kingcmaioaExclusiveConfig } from './element/gateway/exclusive';
import { kingcmaioaInclusiveConfig } from './element/gateway/inclusive';
import { kingcmaioaParallelConfig } from './element/gateway/parallel';
import { kingcmaioaGroupConfig } from './element/group';
import { kingcmaioaLabelConfig } from './element/label';
import { kingcmaioaOutsideConfig } from './element/outside';
import { kingcmaioaProcessingConfig } from './element/processing';
import { kingcmaioaSequenceFlow } from './element/sequenceFlow';
import { kingcmaioaStartConfig } from './element/start';
import { kingcmaioaSubFlowConfig } from './element/subFlow';
import { kingcmaioaTriggerConfig } from './element/trigger';
import { kingcmaioaEventConfig } from './element/trigger/event';
import { kingcmaioaNoticeConfig } from './element/trigger/notice';
import { kingcmaioaTimeConfig } from './element/trigger/time';
import { kingcmaioaWebhookConfig } from './element/trigger/webhook';
import {
  bpmnAddData,
  bpmnAssignment,
  bpmnChoose,
  bpmnComplexRating,
  bpmnCrossTable,
  bpmnDecision,
  bpmnDecisionCondition,
  bpmnDecisionEnd,
  bpmnDecisionStart,
  bpmnDelData,
  bpmnEnd,
  bpmnEvent,
  bpmnExclusive,
  bpmnFree,
  bpmnGetData,
  bpmnGroup,
  bpmnInclusive,
  bpmnInterface,
  bpmnLabel,
  bpmnLaunchFlow,
  bpmnMessage,
  bpmnMultiCompute,
  bpmnNotice,
  bpmnOutside,
  bpmnParallel,
  bpmnProcessing,
  bpmnRating,
  bpmnRules,
  bpmnSchedule,
  bpmnSequenceFlow,
  bpmnStart,
  bpmnSubFlow,
  bpmnTask,
  bpmnTime,
  bpmnTimer,
  bpmnTrigger,
  bpmnUpdateData,
  bpmnWebhook,
  typeAddData,
  typeAssignment,
  typeChoose,
  typeCrossTable,
  typeDecisionCondition,
  typeDecisionEnd,
  typeDelData,
  typeEnd,
  typeEventTrigger,
  typeExclusive,
  typeFree,
  typeGateway,
  typeGetData,
  typeGroup,
  typeInclusion,
  typeInterface,
  typeLabel,
  typeLaunchFlow,
  typeMessage,
  typeMultiCompute,
  typeNoticeTrigger,
  typeParallel,
  typeRating,
  typeRules,
  typeSchedule,
  typeStart,
  typeSubFlow,
  typeTask,
  typeTimer,
  typeTimeTrigger,
  typeTrigger,
  typeUpdateData,
  typeWebhookTrigger,
} from './variableName';

const hasLabelElements: any = ['bpmn:StartEvent', 'bpmn:EndEvent', 'bpmn:InclusiveGateway']; // 一开始就有label标签的元素类型
const BpmnBusinessObjectKey = {
  id: 'wnId',
};
const typeConfig: any = {
  [bpmnAddData]: kingcmaioaAddDataConfig,
  [bpmnChoose]: kingcmaioaChooseConfig,
  [bpmnDelData]: kingcmaioaDelDataConfig,
  [bpmnEnd]: kingcmaioaEndConfig,
  [bpmnEvent]: kingcmaioaEventConfig,
  [bpmnExclusive]: kingcmaioaExclusiveConfig,
  [bpmnGetData]: kingcmaioaGetDataConfig,
  [bpmnGroup]: kingcmaioaGroupConfig,
  [bpmnInclusive]: kingcmaioaInclusiveConfig,
  [bpmnInterface]: kingcmaioaInterfaceConfig,
  [bpmnLabel]: kingcmaioaLabelConfig,
  [bpmnLaunchFlow]: kingcmaioaLaunchConfig,
  [bpmnMessage]: kingcmaioaMessageConfig,
  [bpmnNotice]: kingcmaioaNoticeConfig,
  [bpmnParallel]: kingcmaioaParallelConfig,
  [bpmnProcessing]: kingcmaioaProcessingConfig,
  [bpmnSchedule]: kingcmaioaScheduleConfig,
  [bpmnSequenceFlow]: kingcmaioaSequenceFlow,
  [bpmnStart]: kingcmaioaStartConfig,
  [bpmnSubFlow]: kingcmaioaSubFlowConfig,
  [bpmnTask]: kingcmaioaApproverConfig,
  [typeTask]: kingcmaioaApproverConfig,
  [bpmnTime]: kingcmaioaTimeConfig,
  [bpmnTrigger]: kingcmaioaTriggerConfig,
  [bpmnUpdateData]: kingcmaioaUpdateDataConfig,
  [bpmnWebhook]: kingcmaioaWebhookConfig,
  [bpmnOutside]: kingcmaioaOutsideConfig,
  [bpmnFree]: kingcmaioaFreeConfig,
  [bpmnRating]: kingcmaioaRatingConfig,
  [bpmnComplexRating]: kingcmaioaComplexRatingConfig,
  [bpmnCrossTable]: kingcmaioaCrossTableConfig,
  [bpmnDecision]: kingcmaioaDecisionConfig,
  [bpmnDecisionCondition]: kingcmaioaDecisionConditionConfig,
  [bpmnRules]: kingcmaioaRulesConfig,
  [bpmnMultiCompute]: kingcmaioaMultiComputeConfig,
  [bpmnDecisionStart]: kingcmaioaDecisionStartConfig,
  [bpmnDecisionEnd]: kingcmaioaDecisionEndConfig,
  [bpmnAssignment]: kingcmaioaAssignmentConfig,
};
// 默认wnType值
const conversionWnType: any = {
  [bpmnEnd]: typeEnd,
  [bpmnExclusive]: typeExclusive,
  [bpmnGroup]: typeGroup,
  [bpmnInclusive]: typeInclusion,
  [bpmnLabel]: typeLabel,
  [bpmnParallel]: typeParallel,
  [bpmnStart]: typeStart,
  [bpmnSubFlow]: typeSubFlow,
  [bpmnTask]: typeTask,
  [bpmnTimer]: typeTimer,
  [bpmnFree]: typeFree,
};
// 任务节点类型
const changeTypeByTaskShape: any = {
  [typeAddData]: bpmnAddData,
  [typeDelData]: bpmnDelData,
  [typeGetData]: bpmnGetData,
  [typeInterface]: bpmnInterface,
  [typeLaunchFlow]: bpmnLaunchFlow,
  [typeMessage]: bpmnMessage,
  [typeSchedule]: bpmnSchedule,
  [typeUpdateData]: bpmnUpdateData,
};
// 决策节点类型
const changeTypeByDecisionShape: any = {
  [typeRating]: bpmnRating,
  [typeCrossTable]: bpmnCrossTable,
  [typeMultiCompute]: bpmnMultiCompute,
  [typeRules]: bpmnRules,
  [typeDecisionCondition]: bpmnDecisionCondition,
  [typeDecisionEnd]: bpmnDecisionEnd,
  [typeAssignment]: bpmnAssignment,
};
// 判断是否为触发节点
const triggerTypeChange: any = {
  [bpmnEvent]: typeTrigger,
  [bpmnNotice]: typeTrigger,
  [bpmnTime]: typeTrigger,
  [bpmnTrigger]: typeTrigger,
  [bpmnWebhook]: typeTrigger,
};
const changeTypeByTrigger: any = {
  [typeEventTrigger]: bpmnEvent,
  [typeNoticeTrigger]: bpmnNotice,
  [typeTimeTrigger]: bpmnTime,
  [typeWebhookTrigger]: bpmnWebhook,
};
const hasGatewayType = new Set([typeChoose, typeExclusive, typeGateway, typeInclusion, typeParallel]);

export {
  BpmnBusinessObjectKey,
  changeTypeByDecisionShape,
  changeTypeByTaskShape,
  changeTypeByTrigger,
  conversionWnType,
  hasGatewayType,
  hasLabelElements,
  triggerTypeChange,
  typeConfig,
};

export * from './constants';
export * from './contextPad';
export * from './variableName';
