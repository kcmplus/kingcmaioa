import { kingcmaioaConfigBpmnContextPad } from '../../../contextPad';
import { bpmnRules, typeRules } from '../../../variableName';

const { connect, copy, del, rating, crossTable, multiCompute, rules, decisionCondition, end, decisionEnd, assignment } = kingcmaioaConfigBpmnContextPad;

const kingcmaioaRulesConfig: any = {
  name: typeRules,
  shapeType: bpmnRules,
  element: {
    label: 'Task',
    actionName: 'replace-with-task',
    className: 'bpmn-icon-task',
    target: {
      type: bpmnRules,
    },
  },
  renderer: {
    icon: 'icon-ym icon-ym-flow-node-ruleset',
    iconColor: '#24BEC4',
    titleColor: 'linear-gradient(90deg, #CDFAF3 0%, #55E2CC 100%)',
    background: '#ffffff',
    attr: { x: 0, y: 0, width: 90, rx: 16, height: 32 },
    rendererName: '规则集',
  },
  contextPad: {
    default: false, // contextPad 中的元素使用默认 否则遵循自定义
    customization: { decisionCondition, assignment, rules, multiCompute, rating, crossTable, decisionEnd, connect, copy, del },
    decisionCustomization: { decisionCondition, assignment, rules, multiCompute, rating, crossTable, end, connect, copy, del },
  },
  properties: {},
};

export { kingcmaioaRulesConfig };
