import { kingcmaioaConfigBpmnContextPad } from '../../../contextPad';
import { bpmnAssignment, typeAssignment } from '../../../variableName';
const { connect, copy, del, rating, crossTable, multiCompute, rules, decisionCondition, end, decisionEnd, assignment } = kingcmaioaConfigBpmnContextPad;
const kingcmaioaAssignmentConfig = {
    name: typeAssignment,
    shapeType: bpmnAssignment,
    element: {
        label: 'Task',
        actionName: 'replace-with-task',
        className: 'bpmn-icon-task',
        target: {
            type: bpmnAssignment,
        },
    },
    renderer: {
        icon: 'icon-ym icon-ym-flow-node-assignment',
        iconColor: '#4936DD',
        titleColor: 'linear-gradient(90deg, #C1C8FF 0%, #A481F2 100%)',
        background: '#ffffff',
        attr: { x: 0, y: 0, width: 90, rx: 16, height: 32 },
        rendererName: '赋值节点',
    },
    contextPad: {
        default: false,
        customization: { decisionCondition, rules, assignment, multiCompute, rating, crossTable, decisionEnd, connect, copy, del },
        decisionCustomization: { decisionCondition, rules, assignment, multiCompute, rating, crossTable, end, connect, copy, del },
    },
    properties: {},
};
export { kingcmaioaAssignmentConfig };
