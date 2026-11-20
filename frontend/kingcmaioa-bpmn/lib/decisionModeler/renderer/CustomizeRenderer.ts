import { append as svgAppend, create as svgCreate } from 'tiny-svg';

import { changeTypeByDecisionShape, typeConfig } from '../../config';
import {
  bpmnAssignment,
  bpmnComplexRating,
  bpmnCrossTable,
  bpmnDecisionCondition,
  bpmnEnd,
  bpmnGroup,
  bpmnLabel,
  bpmnMultiCompute,
  bpmnRating,
  bpmnRules,
  bpmnStart,
  typeAssignment,
  typeComplexRating,
  typeCrossTable,
  typeDecisionCondition,
  typeMultiCompute,
  typeRating,
  typeRules,
} from '../../config/variableName';

/**
 * svg重画bpmn节点
 */
const customizeRenderer = (parentNode: any, element: any, kingcmaioaFlowInfo: any, injector: any) => {
  const data = kingcmaioaFlowInfo?.flowNodes[element.id];
  let type = element.type; // 获取到类型;
  if (typeConfig && typeConfig[type]) {
    if (type === bpmnGroup) return null;
    const typeMap: any = {
      [typeDecisionCondition]: bpmnDecisionCondition,
      [typeRating]: bpmnRating,
      [typeComplexRating]: bpmnComplexRating,
      [typeCrossTable]: bpmnCrossTable,
      [typeRules]: bpmnRules,
      [typeMultiCompute]: bpmnMultiCompute,
      [typeAssignment]: bpmnAssignment,
    };
    const matchedType = typeMap[data?.type] || typeMap[element.wnType];
    if (matchedType) type = matchedType;
    const { renderer } = typeConfig[type];
    let { icon, iconColor, rendererName, decisionRendererName, background, attr } = renderer;
    element.width = attr.width;
    element.height = attr.height;
    if (type === bpmnStart) rendererName = decisionRendererName;
    if (type === bpmnEnd) rendererName = decisionRendererName;
    const nodeName = element.nodeName == null ? (data?.nodeName == null ? rendererName : data.nodeName) : element.nodeName;
    const foreignObject: any = svgCreate('foreignObject', {
      width: attr.width,
      height: attr.height,
      class: type === bpmnStart || type === bpmnEnd || changeTypeByDecisionShape[type] ? 'begin-or-end-node' : 'task-node',
    });
    // 开始节点
    if (type === bpmnStart) {
      foreignObject.innerHTML = `
      <div class="node-container start-node-container" style="background:${background}" >
        <div class='node-top-container'>
          <i class="${icon}" style="color:${iconColor}"></i>
          <span title=${nodeName}>${nodeName}</span>
        </div>
      </div>`;
      svgAppend(parentNode, foreignObject);
      return parentNode;
    }
    // 结束节点
    if (type === bpmnEnd) {
      foreignObject.innerHTML = `
      <div class="node-container end-node-container" style="background:${background}" >
        <div class='node-top-container'>
          <i class="${icon}" style="color:${iconColor}"></i>
          <span>${nodeName}</span>
        </div>
      </div>`;
      svgAppend(parentNode, foreignObject);
      return parentNode;
    }
    // label渲染
    if (type === bpmnLabel) {
      const kingcmaioaData = injector?.get('kingcmaioaData');
      const data = kingcmaioaData.getValue('global');
      const connectName = kingcmaioaData.data[element.id.replace('_condition', '')]?.nodeName || '连接线';
      if (data.isShowConditions) {
        const foreignObject: any = svgCreate('foreignObject', {
          width: 128,
          height: 28,
          class: 'label-node',
        });
        foreignObject.innerHTML = `
          <div class="node-container-label" >
            <div class='node-top-container'>
              <span> ${data.showNameType === 1 ? element.text : connectName}</span>
            </div>
          </div>`;
        element.text && svgAppend(parentNode, foreignObject);
        return parentNode;
      }
      return null;
    } else {
      foreignObject.innerHTML = `
      <div class="node-container start-node-container" style="background:${background}" >
        <div class='node-top-container'>
          <i class="${icon}" style="color:${iconColor}"></i>
          <span title=${nodeName}>${nodeName}</span>
        </div>
      </div>`;
      svgAppend(parentNode, foreignObject);
      return parentNode;
    }
  }
};
export default customizeRenderer;
