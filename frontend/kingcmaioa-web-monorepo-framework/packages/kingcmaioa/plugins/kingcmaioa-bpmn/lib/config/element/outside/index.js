import { kingcmaioaConfigBpmnContextPad } from '../../contextPad';
import { bpmnOutside, typeOutside } from '../../variableName';
const { approver, processing, connect, copy, del } = kingcmaioaConfigBpmnContextPad;
const kingcmaioaOutsideConfig = {
    name: typeOutside,
    shapeType: bpmnOutside,
    element: {
        label: 'Task',
        actionName: 'replace-with-task',
        className: 'bpmn-icon-task',
        target: {
            type: bpmnOutside,
        },
    },
    palette: {
        name: 'create.kingcmaioa-task',
        group: 'model',
        className: 'icon-kingcmaioa-create icon-ym icon-ym-flow-node-external',
        title: '创建一个类型为kingcmaioa-task的任务节点',
    },
    renderer: {
        icon: 'icon-ym icon-ym-flow-node-external',
        iconColor: '#FC821A',
        titleColor: 'linear-gradient(90deg, #FCEDE2 0%, #FFBB81 100%)',
        background: '#ffffff',
        attr: { x: 0, y: 0, rx: 8, width: 200, height: 88 },
        rendererName: '外部节点',
        bodyDefaultText: '请设置外部审批',
    },
    contextPad: {
        default: false,
        customization: { approver, processing, connect, copy, del },
    },
    properties: {},
};
export { kingcmaioaOutsideConfig };
