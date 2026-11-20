import { kingcmaioaConfigBpmnContextPad } from '../../contextPad';
import { bpmnSequenceFlow } from '../../variableName';

const { del } = kingcmaioaConfigBpmnContextPad;
const kingcmaioaSequenceFlow: any = {
  name: bpmnSequenceFlow,
  shapeType: bpmnSequenceFlow,
  contextPad: {
    default: false,
    customization: { del }, // 自定义 只有default = false 开启
  },
  properties: {},
};
export { kingcmaioaSequenceFlow };
