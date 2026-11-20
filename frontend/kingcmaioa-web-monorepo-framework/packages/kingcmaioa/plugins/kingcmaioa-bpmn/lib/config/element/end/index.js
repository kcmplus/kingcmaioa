import { kingcmaioaConfigBpmnContextPad } from '../../contextPad';
import { bpmnEnd, typeEnd } from '../../variableName';
const { del } = kingcmaioaConfigBpmnContextPad;
const kingcmaioaEndConfig = {
    name: typeEnd,
    shapeType: bpmnEnd,
    palette: {
        name: 'create.kingcmaioa-task',
        group: 'model',
        className: 'icon-kingcmaioa-create icon-kingcmaioa-task',
        title: '创建一个类型为kingcmaioa-task的任务节点',
    },
    renderer: {
        icon: 'icon-ym icon-ym-flow-node-end',
        iconColor: '#8B8BA0',
        titleColor: '#EDF3F8',
        attr: { x: 0, y: 0, width: 90, rx: 16, height: 32 },
        rendererName: '流程结束',
        decisionRendererName: '结束节点',
    },
    contextPad: {
        default: false,
        customization: { del },
        freeCustomization: {},
    },
    properties: {},
};
export { kingcmaioaEndConfig };
