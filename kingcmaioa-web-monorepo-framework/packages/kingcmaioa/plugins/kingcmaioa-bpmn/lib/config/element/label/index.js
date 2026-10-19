import { kingcmaioaConfigBpmnContextPad } from '../../contextPad';
import { bpmnLabel } from '../../variableName';
const { approver, subFlow, inclusive, parallel, exclusive, trigger, getData, addData, updateData, delData, interfaceData, message, launch, schedule, choose, processing, outside, } = kingcmaioaConfigBpmnContextPad;
const kingcmaioaLabelConfig = {
    name: bpmnLabel,
    shapeType: bpmnLabel,
    element: {
        label: 'Timer',
        actionName: 'replace-with-timer',
        className: 'bpmn-icon-timer',
        target: {
            type: bpmnLabel,
        },
    },
    palette: {
        name: 'create.kingcmaioa-timer',
        group: 'model',
        className: 'icon-kingcmaioa-create icon-kingcmaioa-timer',
        title: '修改为渲染按钮',
    },
    renderer: {
        background: '#ffffff',
        attr: { x: 0, y: 0, width: 28, height: 28 },
        rendererName: 'label按钮',
        fillColor: 'rgb(255,255,255)',
    },
    contextPad: {
        default: false,
        customization: { approver, subFlow, processing, outside, exclusive, inclusive, parallel, choose, trigger },
        groupCustomization: { getData, addData, updateData, delData, interfaceData, message, launch, schedule },
    },
    properties: {},
};
export { kingcmaioaLabelConfig };
