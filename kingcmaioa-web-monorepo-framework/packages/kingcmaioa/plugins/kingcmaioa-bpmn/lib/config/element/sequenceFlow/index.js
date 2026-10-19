import { kingcmaioaConfigBpmnContextPad } from '../../contextPad';
import { bpmnSequenceFlow } from '../../variableName';
const { del } = kingcmaioaConfigBpmnContextPad;
const kingcmaioaSequenceFlow = {
    name: bpmnSequenceFlow,
    shapeType: bpmnSequenceFlow,
    contextPad: {
        default: false,
        customization: { del },
    },
    properties: {},
};
export { kingcmaioaSequenceFlow };
