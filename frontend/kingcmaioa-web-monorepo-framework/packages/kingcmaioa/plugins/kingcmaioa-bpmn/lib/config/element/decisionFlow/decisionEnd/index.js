import { kingcmaioaConfigBpmnContextPad } from '../../../contextPad';
import { bpmnDecisionEnd, bpmnTask, typeDecisionEnd } from '../../../variableName';
const { approver, processing, subFlow, outside, connect, del } = kingcmaioaConfigBpmnContextPad;
const kingcmaioaDecisionEndConfig = {
    name: typeDecisionEnd,
    shapeType: bpmnDecisionEnd,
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
        icon: 'icon-ym icon-ym-flow-node-end',
        iconColor: '#8B8BA0',
        titleColor: '#EDF3F8',
        attr: { x: 0, y: 0, width: 90, rx: 16, height: 32 },
        rendererName: '结束节点',
    },
    contextPad: {
        default: false,
        customization: { approver, processing, subFlow, outside, connect, del },
    },
    properties: {},
};
export { kingcmaioaDecisionEndConfig };
