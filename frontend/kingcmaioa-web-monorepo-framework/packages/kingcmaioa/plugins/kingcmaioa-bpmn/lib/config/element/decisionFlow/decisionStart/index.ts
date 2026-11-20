import { kingcmaioaConfigBpmnContextPad } from '../../../contextPad';
import { bpmnDecisionStart, bpmnTask, typeDecisionStart } from '../../../variableName';

const { rating, multiCompute, crossTable, rules, decisionCondition, connect, assignment } = kingcmaioaConfigBpmnContextPad;
const kingcmaioaDecisionStartConfig: any = {
  name: typeDecisionStart,
  shapeType: bpmnDecisionStart,
  palette: {
    name: 'create.kingcmaioa-task',
    group: 'model',
    className: 'icon-kingcmaioa-create icon-kingcmaioa-task',
    title: '创建一个类型为kingcmaioa-task的任务节点',
  },
  element: {
    label: 'Task',
    actionName: 'replace-with-task',
    className: 'bpmn-icon-task',
    target: {
      type: bpmnTask,
    },
  },
  renderer: {
    icon: 'icon-ym icon-ym-flow-node-start',
    iconColor: '#4cd823',
    titleColor: '#f0f5ff',
    background: '#ffffff',
    attr: { x: 0, y: 0, width: 90, rx: 16, height: 32 },
    rendererName: '开始节点',
  },
  contextPad: {
    default: false, // contextPad 中的元素使用默认 否则遵循自定义
    customization: { decisionCondition, rules, assignment, multiCompute, rating, crossTable, connect },
  },
  properties: {},
};

export { kingcmaioaDecisionStartConfig };
