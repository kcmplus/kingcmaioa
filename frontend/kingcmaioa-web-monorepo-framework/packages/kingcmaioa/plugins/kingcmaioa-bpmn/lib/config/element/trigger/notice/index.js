import { kingcmaioaConfigBpmnContextPad } from '../../../contextPad';
import { bpmnNotice, bpmnTask, typeNoticeTrigger } from '../../../variableName';
const { getData, addData, updateData, delData, interfaceData, message, launch, schedule, connect, del } = kingcmaioaConfigBpmnContextPad;
const kingcmaioaNoticeConfig = {
    name: typeNoticeTrigger,
    shapeType: bpmnNotice,
    element: {
        label: 'Task',
        actionName: 'replace-with-task',
        className: 'bpmn-icon-task',
        target: {
            type: bpmnTask,
        },
    },
    renderer: {
        icon: 'icon-ym icon-ym-flow-trigger-notice',
        iconColor: '#4DCE62',
        titleColor: 'linear-gradient(90deg, #BFEBC6 0%, #A4EBAF 100%)',
        background: '#ffffff',
        attr: { x: 0, y: 0, rx: 8, width: 200, height: 88 },
        rendererName: '通知触发',
        bodyDefaultText: '请设置触发事件',
    },
    contextPad: {
        default: false,
        customization: { getData, addData, updateData, delData, interfaceData, message, launch, schedule, connect, del },
    },
    properties: {},
};
export { kingcmaioaNoticeConfig };
