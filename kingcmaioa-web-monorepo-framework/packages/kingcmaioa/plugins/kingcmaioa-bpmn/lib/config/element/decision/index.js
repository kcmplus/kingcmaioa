import { kingcmaioaConfigBpmnContextPad } from '../../contextPad';
import { bpmnDecision, typeDecision } from '../../variableName';
const { approver, processing, connect, del, subFlow, outside } = kingcmaioaConfigBpmnContextPad;
const kingcmaioaDecisionConfig = {
    name: typeDecision,
    shapeType: bpmnDecision,
    element: {
        label: 'Task',
        actionName: 'replace-with-task',
        className: 'bpmn-icon-task',
        target: {
            type: bpmnDecision,
        },
    },
    palette: {
        name: 'create.kingcmaioa-task',
        group: 'model',
        className: 'icon-kingcmaioa-create icon-kingcmaioa-task',
        title: '创建一个类型为kingcmaioa-task的任务节点',
    },
    renderer: {
        icon: 'icon-ym icon-ym-flow-node-approve',
        iconColor: '#ff1cd9',
        titleColor: 'linear-gradient(90deg, #F7C8EFFF 0%, #F78EE5FF 100%)',
        background: '#ffffff',
        attr: { x: 0, y: 0, rx: 8, width: 200, height: 88 },
        rendererName: '决策节点',
        bodyDefaultText: '请设置决策流',
    },
    contextPad: {
        default: false,
        customization: { approver, processing, subFlow, outside, connect, del },
    },
    properties: {},
};
export { kingcmaioaDecisionConfig };
