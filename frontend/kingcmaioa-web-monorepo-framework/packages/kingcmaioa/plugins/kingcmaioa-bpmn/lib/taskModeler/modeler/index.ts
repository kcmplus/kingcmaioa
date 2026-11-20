import Modeler from 'bpmn-js/lib/Modeler';
import kingcmaioaPaletteProvider from '../../palette';
import kingcmaioaRenderer from '../../taskModeler/renderer';
import kingcmaioaElementFactory from '../../factory';
import kingcmaioaOutline from '../../outline';
import kingcmaioaBusinessData from '../../business';
import kingcmaioaGridSnappingAutoPlaceBehavior from '../../gridSnapping';
import kingcmaioaAlignElementsContextPadProvider from '../../alignElements';
import kingcmaioaContextPad from '../../taskModeler/contextPad';
import kingcmaioaContextPadProvider from '../../taskModeler/contextPad/provider';
import kingcmaioaCustomBpmnRules from '../../rule';
import kingcmaioaCommandStack from '../../commandStack';
import kingcmaioaCustomBpmnCopyPaste from '../../copyPaste';
import GridSnappingLayoutConnectionBehavior from '../../gridSnapping/connect';
let flowInfo: any;
let flowType: any;
// 任务流程
const modeler: any = options => [
  {
    __init__: [
      'paletteProvider',
      'bpmnRenderer',
      'contextPadProvider',
      'replaceMenuProvider',
      'elementFactory',
      'kingcmaioaData',
      'gridSnappingAutoPlaceBehavior',
      'alignElementsContextPadProvider',
      'alignElementsMenuProvider',
      'bpmnAlignElements',
      'outlineProvider',
      'contextPad',
      'bpmnRules',
      'bpmnCopyPaste',
    ],
    paletteProvider: ['type', kingcmaioaPaletteProvider], // 左侧的元素 目前不用该方法
    bpmnRenderer: ['type', kingcmaioaRenderer, { options }], // 画布渲染
    elementFactory: ['type', kingcmaioaElementFactory], // 元素工厂
    kingcmaioaData: ['type', kingcmaioaBusinessData], // 用于放置业务数据
    gridSnappingAutoPlaceBehavior: ['type', kingcmaioaGridSnappingAutoPlaceBehavior], // 自动生成元素位置 在点击coontext-pad时计算元素生成位置
    alignElementsContextPadProvider: ['type', kingcmaioaAlignElementsContextPadProvider], // 元素的排序等
    outlineProvider: ['type', kingcmaioaOutline], // 元素的外边框(用于修改边框颜色，注：线条颜色有svg获取标签再去修改颜色及箭头）
    contextPad: ['type', kingcmaioaContextPad], // 点击元素后的元素右侧弹窗框（显示开始节点 结束节点等）
    contextPadProvider: ['type', kingcmaioaContextPadProvider], // context-pad 属性
    bpmnRules: ['type', kingcmaioaCustomBpmnRules, flowType], // 自定义规则
    commandStack: ['type', kingcmaioaCommandStack], // 自定义CommandStack
    gridSnappingLayoutConnectionBehavior: ['type', GridSnappingLayoutConnectionBehavior], // 修改连线的排序
    bpmnCopyPaste: ['type', kingcmaioaCustomBpmnCopyPaste], // 复制元素
  },
];

class bpmnModeler extends Modeler {
  constructor(options: any) {
    flowInfo = options.flowInfo;
    flowType = options.type;
    super(options);
  }
}

bpmnModeler.prototype['_modules'] = []
  .concat(bpmnModeler.prototype['_modules'], modeler(flowInfo))
  .concat(bpmnModeler.prototype['_modules'], modeler(flowType));

export default bpmnModeler;
