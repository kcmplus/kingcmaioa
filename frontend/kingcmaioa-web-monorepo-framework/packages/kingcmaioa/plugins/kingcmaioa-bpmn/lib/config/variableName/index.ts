const bpmnTask = 'bpmn:UserTask';
const bpmnStart = 'bpmn:StartEvent';
const bpmnEnd = 'bpmn:EndEvent';
const bpmnGateway = 'bpmn:InclusiveGateway';
const bpmnSequenceFlow = 'bpmn:SequenceFlow';
const bpmnTimer = 'bpmn:IntermediateCatchEvent';
const bpmnSubFlow = 'subFlow';
const bpmnInclusive = 'bpmn:InclusiveGateway';
const bpmnParallel = 'bpmn:ParallelGateway';
const bpmnExclusive = 'bpmn:ExclusiveGateway';
const bpmnChoose = 'choose';
const bpmnGroup = 'bpmn:Group';
const bpmnLabel = 'label';
const bpmnIncoming = 'bpmn2:incoming';
const bpmnTrigger = 'trigger';
const bpmnExecute = 'execute';
const bpmnOutgoing = 'bpmn2:outgoing';
const bpmnAddData = 'addData';
const bpmnGetData = 'getData';
const bpmnUpdateData = 'updateData';
const bpmnDelData = 'deleteData';
const bpmnInterface = 'dataInterface';
const bpmnLaunchFlow = 'launchFlow';
const bpmnMessage = 'message';
const bpmnSchedule = 'schedule';
const bpmnEvent = 'event';
const bpmnTime = 'timeout';
const bpmnNotice = 'notice';
const bpmnWebhook = 'webhook';
const bpmnCopy = 'copy';
const bpmnPaste = 'paste';
const bpmnProcessing = 'processing';
const bpmnOutside = 'outside';
const bpmnFree = 'free';
const bpmnRating = 'rating';
const bpmnComplexRating = 'complexRating';
const bpmnCrossTable = 'crossTable';
const bpmnDecision = 'decision';
const bpmnRules = 'rules';
const bpmnDecisionCondition = 'decisionCondition';
const bpmnMultiCompute = 'multiCompute';
const bpmnDecisionStart = 'decisionStart';
const bpmnDecisionEnd = 'decisionEnd';
const bpmnAssignment = 'assignment';

const typeStart = 'start';
const typeGateway = 'gateway';
const typeEnd = 'end';
const typeTask = 'approver';
const typeLabel = 'label';
const typeTimer = 'timer';
const typeSubFlow = 'subFlow';
const typeConfluence = 'confluence';
const typeGroup = 'group';
const typeTrigger = 'trigger';
const typeExecute = 'execute';
const typeAddData = 'addData';
const typeGetData = 'getData';
const typeUpdateData = 'updateData';
const typeDelData = 'deleteData';
const typeInterface = 'dataInterface';
const typeLaunchFlow = 'launchFlow';
const typeMessage = 'message';
const typeSchedule = 'schedule';
const typeEventTrigger = 'eventTrigger';
const typeTimeTrigger = 'timeTrigger';
const typeNoticeTrigger = 'noticeTrigger';
const typeWebhookTrigger = 'webhookTrigger';
const typeConnect = 'connect';
const typeCondition = 'condition';
const typeCopy = 'copy';
const typePaste = 'paste';
const typeProcessing = 'processing';
const typeInclusion = 'inclusion';
const typeParallel = 'parallel';
const typeExclusive = 'exclusive';
const typeChoose = 'choose';
const typeOutside = 'outside';
const typeFree = 'free';
const typeRating = 'rating';
const typeComplexRating = 'complexRating';
const typeCrossTable = 'crossTable';
const typeDecision = 'decision';
const typeRules = 'rules';
const typeDecisionCondition = 'decisionCondition';
const typeMultiCompute = 'multiCompute';
const typeDecisionStart = 'decisionStart';
const typeDecisionEnd = 'decisionEnd';
const typeAssignment = 'assignment';

export {
  bpmnAddData,
  bpmnAssignment,
  bpmnChoose,
  bpmnComplexRating,
  bpmnCopy,
  bpmnCrossTable,
  bpmnDecision,
  bpmnDecisionCondition,
  bpmnDecisionEnd,
  bpmnDecisionStart,
  bpmnDelData,
  bpmnEnd,
  bpmnEvent,
  bpmnExclusive,
  bpmnExecute,
  bpmnFree,
  bpmnGateway,
  bpmnGetData,
  bpmnGroup,
  bpmnInclusive,
  bpmnIncoming,
  bpmnInterface,
  bpmnLabel,
  bpmnLaunchFlow,
  bpmnMessage,
  bpmnMultiCompute,
  bpmnNotice,
  bpmnOutgoing,
  bpmnOutside,
  bpmnParallel,
  bpmnPaste,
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
  typeComplexRating,
  typeCondition,
  typeConfluence,
  typeConnect,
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
  typeExecute,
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
  typeTimer,
  typeTimeTrigger,
  typeTrigger,
  typeUpdateData,
  typeWebhookTrigger,
};
