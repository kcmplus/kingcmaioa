import BpmnRenderer from 'bpmn-js/lib/draw/BpmnRenderer';
import { getRectPath } from 'bpmn-js/lib/draw/BpmnRenderUtil';

import { changeTypeByTaskShape, triggerTypeChange } from '../config';
import { typeTrigger } from '../config/variableName';
import createAddMarkerSelect from '../simpleModeler/renderer/connect/marker';
import CustomizeRenderer from './CustomizeRenderer';

let kingcmaioaCanvas: any;
let kingcmaioaFlowInfo: any;
class YmRenderer extends BpmnRenderer {
  _injector: any;
  constructor(config: any, injector: any, eventBus: any, styles: any, pathMap: any, canvas: any, textRenderer: any, flowInfo: any, priority: number) {
    super(
      (config = {
        defaultLabelColor: 'rgb(102,102,102)',
        defaultStrokeColor: '#A2B9D5',
        ...config,
      }),
      eventBus,
      styles,
      pathMap,
      canvas,
      textRenderer,
      priority,
    );
    kingcmaioaCanvas = canvas;
    kingcmaioaFlowInfo = flowInfo;
    this._injector = injector;
  }

  override canRender(element: any) {
    return super.canRender(element);
  }
  override drawConnection(parentGfx: any, element: any) {
    const source = element.source;
    const target = element.target;
    const nodeMap = kingcmaioaFlowInfo?.nodeList;
    const hasLineKey = kingcmaioaFlowInfo.lineKeyList.includes(element?.id);
    let stroke = '';
    // 过滤任务节点（source为触发节点及执行节点的元素）
    let isTaskNode = false;
    if (changeTypeByTaskShape[source?.wnType] || triggerTypeChange[source?.wnType] || source?.wnType === typeTrigger) isTaskNode = true;
    if (nodeMap.has(source?.id) && nodeMap.has(target?.id)) {
      const targetType = nodeMap.get(target.id)?.type;
      const sourceType = nodeMap.get(source.id)?.type;
      if (sourceType === '0' && (targetType === '0' || targetType === '3') && (hasLineKey || isTaskNode)) stroke = '#4ED587';
      if (sourceType === '0' && targetType === '1' && (hasLineKey || isTaskNode)) stroke = '#1eaceb';
    }
    const connect = super.drawConnection(parentGfx, element, { stroke });
    createAddMarkerSelect(element, kingcmaioaCanvas);
    return connect;
  }

  // 绘制画布上元素
  override drawShape(parentNode: any, element: any) {
    if (element) return CustomizeRenderer(parentNode, element, kingcmaioaFlowInfo, this._injector) || super.drawShape(parentNode, element);
    return super.drawShape(parentNode, element);
  }

  // 绘制
  override getShapePath(shape: any) {
    return getRectPath(shape);
  }
}

YmRenderer.$inject = ['config.bpmnRenderer', 'injector', 'eventBus', 'styles', 'pathMap', 'canvas', 'textRenderer', 'config.flowInfo'];

export default YmRenderer;
