import { kingcmaioaConfigBpmnContextPad } from '../../../contextPad';
import { bpmnComplexRating, typeComplexRating } from '../../../variableName';
const { connect, copy, del, rating, crossTable, multiCompute, rules, decisionCondition, end, decisionEnd, assignment } = kingcmaioaConfigBpmnContextPad;
const kingcmaioaComplexRatingConfig = {
    name: typeComplexRating,
    shapeType: bpmnComplexRating,
    element: {
        label: 'Task',
        actionName: 'replace-with-task',
        className: 'bpmn-icon-task',
        target: {
            type: bpmnComplexRating,
        },
    },
    renderer: {
        icon: 'icon-ym icon-ym-flow-node-rate',
        iconColor: '#1DACEB',
        titleColor: 'linear-gradient(90deg, #C0EDF8 0%, #B4DEF2 100%)',
        background: '#ffffff',
        attr: { x: 0, y: 0, width: 90, rx: 16, height: 32 },
        rendererName: '复杂评分表',
    },
    contextPad: {
        default: false,
        customization: { decisionCondition, rules, assignment, multiCompute, rating, crossTable, decisionEnd, connect, copy, del },
        decisionCustomization: { decisionCondition, rules, assignment, multiCompute, rating, crossTable, end, connect, copy, del },
    },
    properties: {},
};
export { kingcmaioaComplexRatingConfig };
