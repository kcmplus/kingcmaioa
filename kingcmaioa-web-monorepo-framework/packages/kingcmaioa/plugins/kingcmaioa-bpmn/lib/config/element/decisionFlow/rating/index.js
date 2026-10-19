import { kingcmaioaConfigBpmnContextPad } from '../../../contextPad';
import { bpmnRating, typeRating } from '../../../variableName';
const { connect, copy, del, rating, crossTable, multiCompute, rules, decisionCondition, end, decisionEnd, assignment } = kingcmaioaConfigBpmnContextPad;
const kingcmaioaRatingConfig = {
    name: typeRating,
    shapeType: bpmnRating,
    element: {
        label: 'Task',
        actionName: 'replace-with-task',
        className: 'bpmn-icon-task',
        target: {
            type: bpmnRating,
        },
    },
    renderer: {
        icon: 'icon-ym icon-ym-flow-node-rate',
        iconColor: '#5ED87F',
        titleColor: 'linear-gradient(90deg, #B6F7BB 0%, #5ED87F 100%)',
        background: '#ffffff',
        attr: { x: 0, y: 0, width: 90, rx: 16, height: 32 },
        rendererName: '简单评分卡',
    },
    contextPad: {
        default: false,
        customization: { decisionCondition, assignment, rules, multiCompute, rating, crossTable, decisionEnd, connect, copy, del },
        decisionCustomization: { decisionCondition, assignment, rules, multiCompute, rating, crossTable, end, connect, copy, del },
    },
    properties: {},
};
export { kingcmaioaRatingConfig };
