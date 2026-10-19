import { kingcmaioaConfigBpmnContextPad } from '../../../contextPad';
import { bpmnDecisionCondition, typeDecisionCondition } from '../../../variableName';
const { connect, copy, del, rating, crossTable, multiCompute, rules, decisionCondition, end, decisionEnd, assignment } = kingcmaioaConfigBpmnContextPad;
const kingcmaioaDecisionConditionConfig = {
    name: typeDecisionCondition,
    shapeType: bpmnDecisionCondition,
    element: {
        label: 'Task',
        actionName: 'replace-with-task',
        className: 'bpmn-icon-task',
        target: {
            type: bpmnDecisionCondition,
        },
    },
    renderer: {
        icon: 'icon-ym icon-ym-flow-node-condition1',
        iconColor: '#439815',
        titleColor: 'linear-gradient(90deg, #D6FABF 0%, #68C62C 100%',
        background: '#ffffff',
        attr: { x: 0, y: 0, width: 90, rx: 16, height: 32 },
        rendererName: '条件分支',
    },
    contextPad: {
        default: false,
        customization: { decisionCondition, rules, assignment, multiCompute, rating, crossTable, decisionEnd, connect, copy, del },
        decisionCustomization: { decisionCondition, rules, assignment, multiCompute, rating, crossTable, end, connect, copy, del },
    },
    properties: {},
};
export { kingcmaioaDecisionConditionConfig };
