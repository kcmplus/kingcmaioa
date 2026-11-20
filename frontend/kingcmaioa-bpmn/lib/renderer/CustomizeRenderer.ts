import { append as svgAppend, create as svgCreate } from 'tiny-svg';

import { changeTypeByDecisionShape, changeTypeByTaskShape, typeConfig } from '../config';
import {
  bpmnDecision,
  bpmnDecisionCondition,
  bpmnDecisionEnd,
  bpmnDecisionStart,
  bpmnEnd,
  bpmnExecute,
  bpmnFree,
  bpmnGroup,
  bpmnLabel,
  bpmnOutside,
  bpmnProcessing,
  bpmnStart,
  bpmnSubFlow,
  bpmnTask,
  bpmnTrigger,
  typeDecision,
  typeDecisionCondition,
  typeDecisionEnd,
  typeDecisionStart,
  typeExecute,
  typeFree,
  typeOutside,
  typeProcessing,
  typeSubFlow,
  typeTask,
  typeTrigger,
} from '../config/variableName';

/**
 * svg重画bpmn节点
 */
const customizeRenderer = (parentNode: any, element: any, kingcmaioaFlowInfo: any, injector: any) => {
  const data = kingcmaioaFlowInfo?.flowNodes[element.id];
  const nodeMap = kingcmaioaFlowInfo?.nodeList;
  const isPreview = kingcmaioaFlowInfo?.isPreview;
  let type = element.type; // 获取到类型
  if (typeConfig && typeConfig[type]) {
    if (type === bpmnGroup) return null;
    const typeMap: any = {
      [typeSubFlow]: bpmnSubFlow,
      [typeProcessing]: bpmnProcessing,
      [typeTrigger]: bpmnTrigger,
      [typeExecute]: bpmnExecute,
      [typeOutside]: bpmnOutside,
      [typeDecision]: bpmnDecision,
      [typeFree]: bpmnFree,
      [typeDecisionStart]: bpmnDecisionStart,
      [typeDecisionEnd]: bpmnDecisionEnd,
      [typeDecisionCondition]: bpmnDecisionCondition,
    };
    const matchedType = typeMap[data?.type] || typeMap[element.wnType];
    if (matchedType) type = matchedType;
    if (changeTypeByTaskShape[data?.type] || changeTypeByTaskShape[element?.wnType]) type = changeTypeByTaskShape[element?.wnType || data?.type];
    if (changeTypeByDecisionShape[data?.type] || changeTypeByDecisionShape[element?.wnType]) type = changeTypeByDecisionShape[element?.wnType || data?.type];
    const { renderer } = typeConfig[type];
    let { icon, iconColor, rendererName, background, titleColor, attr, bodyDefaultText } = renderer;
    //  直接修改元素的宽高
    element.width = type === bpmnLabel ? 128 : attr.width;
    element.height = type === bpmnLabel ? 28 : attr.height;
    const nodeName = element.nodeName == null ? (data?.nodeName == null ? rendererName : data.nodeName) : element.nodeName;
    let name: any;
    if (kingcmaioaFlowInfo.flowType === 3 && data?.type === typeTask && typeof data?.oneSelfEndApproval === 'boolean') {
      name = data.oneSelfEndApproval ? '审批人员自行结束' : `审批节点流转${data.approvalNumber}次结束`;
    }
    if (data?.type === typeDecision) name = `执行[${data.flowName}]`;
    const nodeContent = element.elementBodyName || nodeMap.get(element.id)?.userName || name || data?.content || bodyDefaultText;
    if (isPreview) {
      if (nodeMap.get(element.id)?.type) {
        if (nodeMap.get(element.id)?.type === '0') {
          titleColor = 'linear-gradient(90deg, #AEEFC2 0%, #4ED587 100%)';
          iconColor = '#25a210';
        }
        if (nodeMap.get(element.id)?.type === '1') {
          titleColor = 'linear-gradient(90deg, #C0EDF8 0%, #A6DEF8 100%)';
          iconColor = '#1eaceb';
        }
        if (nodeMap.get(element.id)?.type === '3') {
          titleColor = 'linear-gradient(90deg, #FDC9D1 0%,#E03845 100%)';
          iconColor = '#E03845';
        }
      } else {
        titleColor = 'linear-gradient(90deg, #CED1D5 0%, #CBCBCC 100%);';
        iconColor = '#4c4c58';
      }
    }
    const foreignObject: any = svgCreate('foreignObject', {
      width: type === bpmnLabel ? 128 : attr.width,
      height: type === bpmnLabel ? 28 : attr.height,
      class: changeTypeByDecisionShape[type] || [bpmnDecisionStart, bpmnEnd, bpmnStart].includes(type) ? 'begin-or-end-node' : 'task-node',
    });
    // 开始节点
    if (type === bpmnStart || type === bpmnDecisionStart) {
      foreignObject.innerHTML = `
      <div class="node-container start-node-container" style="background:${background}" >
        <div class='node-top-container'>
          <i class="${icon}" style="color:${iconColor}"></i>
          <span>${nodeName}</span>
        </div>
      </div>`;
      svgAppend(parentNode, foreignObject);
      return parentNode;
    }
    // 审批节点
    if (type === bpmnTask) {
      foreignObject.innerHTML = `
      <div class="node-container" style="background:${background}" >
        <div class='node-top-container' style="background:${titleColor};">
          <i class="${icon}" style="color:${iconColor}"></i>
          <span>${nodeName}</span>
        </div>
        <div class='node-bottom-container'>
          <span>${nodeContent}</span>
        </div>
      </div>`;
      svgAppend(parentNode, foreignObject);
      return parentNode;
    }
    // 结束节点
    if ([bpmnDecisionEnd, bpmnEnd].includes(type) || changeTypeByDecisionShape[element?.wnType || data?.type]) {
      foreignObject.innerHTML = `
      <div class="node-container end-node-container" style="background:${background}" >
        <div class='node-top-container'>
          <i class="${icon}" style="color:${iconColor}"></i>
          <span>${nodeName}</span>
        </div>
      </div>`;
      svgAppend(parentNode, foreignObject);
      return parentNode;
    } else if (
      [bpmnDecision, bpmnFree, bpmnOutside, bpmnProcessing, bpmnSubFlow, bpmnTrigger].includes(type) ||
      changeTypeByTaskShape[element?.wnType || data?.type]
    ) {
      foreignObject.innerHTML = `
      <div class="node-container" style="background:${background}" >
        <div class='node-top-container' style="background:${titleColor}">
          <i class="${icon}" style="color:${iconColor}"></i>
          <span>${nodeName}</span>
        </div>
        <div class='node-bottom-container'>
          <span>${nodeContent}</span>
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
    }
  }
};
export default customizeRenderer;
