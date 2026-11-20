import Modeler from 'bpmn-js/lib/Modeler';

import kingcmaioaBusinessData from '../business';
import kingcmaioaElementFactory from '../factory';
import kingcmaioaOutline from '../outline';
import kingcmaioaRenderer from './renderer';

let flowInfo: any;
const modeler: any = (options: any) => [
  {
    __init__: ['bpmnRenderer', 'elementFactory', 'kingcmaioaData', 'outlineProvider'],
    bpmnRenderer: ['type', kingcmaioaRenderer, { options }], // 画布渲染
    elementFactory: ['type', kingcmaioaElementFactory], // 元素工厂
    kingcmaioaData: ['type', kingcmaioaBusinessData], // 用于放置业务数据
    outlineProvider: ['type', kingcmaioaOutline, { options }], // 元素的外边框(用于修改边框颜色，注：线条颜色有svg获取标签再去修改颜色及箭头）
  },
];

class bpmnModeler extends Modeler {
  _modules: any[] = [];
  constructor(options: any) {
    flowInfo = options.flowInfo;
    super(options);
  }
}

bpmnModeler.prototype._modules = [...bpmnModeler.prototype._modules, ...modeler(flowInfo)];

export default bpmnModeler;
