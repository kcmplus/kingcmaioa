import { kingcmaioaConfigBpmnContextPad } from '../../contextPad';
import { bpmnGroup } from '../../variableName';
const { approver, subFlow, inclusive, parallel, exclusive } = kingcmaioaConfigBpmnContextPad;
const kingcmaioaGroupConfig = {
    name: bpmnGroup,
    shapeType: bpmnGroup,
    element: {
        label: 'Group',
        actionName: 'replace-with-group',
        className: 'bpmn-icon-group',
        target: {
            type: bpmnGroup,
        },
    },
    palette: {
        name: 'create.kingcmaioa-group',
        group: 'model',
        className: 'icon-kingcmaioa-create icon-kingcmaioa-group',
        title: '修改为渲染按钮',
    },
    renderer: {
        background: '#ffffff',
        attr: { x: 0, y: 0, width: 28, height: 28 },
        rendererName: '分组123',
        fillColor: 'rgb(255,255,255)',
    },
    contextPad: {
        default: false,
        customization: { approver, subFlow, inclusive, parallel, exclusive },
    },
    properties: {},
};
export { kingcmaioaGroupConfig };
