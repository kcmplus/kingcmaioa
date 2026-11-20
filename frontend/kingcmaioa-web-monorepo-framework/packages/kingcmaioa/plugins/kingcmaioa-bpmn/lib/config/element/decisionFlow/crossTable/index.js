import { kingcmaioaConfigBpmnContextPad } from '../../../contextPad';
import { bpmnCrossTable, typeCrossTable } from '../../../variableName';
const { connect, copy, del, rating, crossTable, multiCompute, rules, decisionCondition, end, decisionEnd, assignment } = kingcmaioaConfigBpmnContextPad;
const kingcmaioaCrossTableConfig = {
    name: typeCrossTable,
    shapeType: bpmnCrossTable,
    element: {
        label: 'Task',
        actionName: 'replace-with-task',
        className: 'bpmn-icon-task',
        target: {
            type: bpmnCrossTable,
        },
    },
    renderer: {
        icon: 'icon-ym icon-ym-flow-node-cross-decision-table',
        iconColor: '#F5CD61',
        titleColor: 'linear-gradient(90deg, #FCE6AB 0%, #F5CD61 100%)',
        background: '#ffffff',
        attr: { x: 0, y: 0, width: 90, rx: 16, height: 32 },
        rendererName: '交叉决策表',
    },
    contextPad: {
        default: false,
        customization: { decisionCondition, rules, assignment, multiCompute, rating, crossTable, decisionEnd, connect, copy, del },
        decisionCustomization: { decisionCondition, rules, assignment, multiCompute, rating, crossTable, end, connect, copy, del },
    },
    properties: {},
};
export { kingcmaioaCrossTableConfig };
