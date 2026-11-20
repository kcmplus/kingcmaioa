import { kingcmaioaConfigBpmnContextPad } from '../../../contextPad';
import { bpmnMultiCompute, typeMultiCompute } from '../../../variableName';
const { connect, copy, del, rating, crossTable, multiCompute, rules, decisionCondition, end, decisionEnd, assignment } = kingcmaioaConfigBpmnContextPad;
const kingcmaioaMultiComputeConfig = {
    name: typeMultiCompute,
    shapeType: bpmnMultiCompute,
    element: {
        label: 'Task',
        actionName: 'replace-with-task',
        className: 'bpmn-icon-task',
        target: {
            type: bpmnMultiCompute,
        },
    },
    renderer: {
        icon: 'icon-ym icon-ym-flow-node-calculate',
        iconColor: '#7DB2F0',
        titleColor: 'linear-gradient(90deg, #ABE6FC 0%, #7DB2F0 100%)',
        background: '#ffffff',
        attr: { x: 0, y: 0, width: 90, rx: 16, height: 32 },
        rendererName: '多元计算',
    },
    contextPad: {
        default: false,
        customization: { decisionCondition, rules, assignment, multiCompute, rating, crossTable, decisionEnd, connect, copy, del },
        decisionCustomization: { decisionCondition, rules, assignment, multiCompute, rating, crossTable, end, connect, copy, del },
    },
    properties: {},
};
export { kingcmaioaMultiComputeConfig };
