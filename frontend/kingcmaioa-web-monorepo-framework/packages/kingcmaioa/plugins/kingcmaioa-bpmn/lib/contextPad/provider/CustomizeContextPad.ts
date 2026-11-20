import { changeTypeByDecisionShape, changeTypeByTaskShape, hasGatewayType, typeConfig } from '../../config';
import { kingcmaioaConfigBpmnContextPad } from '../../config/contextPad';
import { kingcmaioaApproverConfig } from '../../config/element/approver';
import { kingcmaioaDecisionConfig } from '../../config/element/decision';
import { kingcmaioaDecisionStartConfig } from '../../config/element/decisionFlow/decisionStart';
import { kingcmaioaEndConfig } from '../../config/element/end';
import { kingcmaioaOutsideConfig } from '../../config/element/outside';
import { kingcmaioaProcessingConfig } from '../../config/element/processing';
import { kingcmaioaSubFlowConfig } from '../../config/element/subFlow';
import { kingcmaioaTriggerConfig } from '../../config/element/trigger';
import {
  bpmnCopy,
  bpmnDecision,
  bpmnDecisionStart,
  bpmnEnd,
  bpmnOutside,
  bpmnProcessing,
  bpmnSequenceFlow,
  bpmnStart,
  bpmnSubFlow,
  bpmnTask,
  bpmnTrigger,
  typeCopy,
  typeDecision,
  typeDecisionCondition,
  typeDecisionEnd,
  typeDecisionStart,
  typeEnd,
  typeFree,
  typeOutside,
  typeProcessing,
  typeSubFlow,
  typeTask,
  typeTrigger,
} from '../../config/variableName';

const CustomizeContextPad = (contextPadProvider: any, element: any) => {
  let type = element.type;
  const isAction = true;
  const wnType = element.wnType;
  if (wnType === bpmnTrigger) type = bpmnTrigger;
  if (wnType === bpmnOutside) type = bpmnOutside;
  if (wnType === bpmnDecision) type = bpmnDecision;
  if (wnType === bpmnDecisionStart) type = bpmnDecisionStart;
  if (changeTypeByTaskShape[wnType]) type = changeTypeByTaskShape[wnType];
  if (changeTypeByDecisionShape[wnType]) type = changeTypeByDecisionShape[wnType];

  if (typeConfig[type]) {
    const {
      _autoPlace: autoPlace,
      _create: create,
      _elementFactory: elementFactory,
      _modeling: modeling,
      _connect: connects,
      _injector: injector,
      _eventBus: eventBus,
    } = contextPadProvider;
    const { contextPad, shapeType } = typeConfig[type];
    const { connect, end, approver, processing, subFlow, del, trigger, copy, outside, decision, decisionStart } = kingcmaioaConfigBpmnContextPad;
    // 根据类型 判断contextPad
    if (type === shapeType) {
      if (contextPad) {
        if (contextPad.default) {
          return defaultContextPad;
        } else if (contextPad.customization) {
          const result: any = {};
          for (const key of Object.keys(contextPad.customization)) {
            const data = contextPad.customization[key];
            switch (data.group) {
              case 'connect': {
                result[data.name] = {
                  group: data.group,
                  className: data.className,
                  title: data.title,
                  action: {
                    click: startConnect,
                    dragstart: startConnect,
                  },
                };

                break;
              }
              case 'edit': {
                result[data.name] = {
                  group: data.group,
                  className: data.className,
                  title: data.title,
                  action: {
                    click: removeElement,
                  },
                };

                break;
              }
              case 'model': {
                let options: any = {
                  wnName: typeConfig[key]?.renderer.rendererName,
                  width: typeConfig[key]?.renderer?.attr?.width || 0,
                  height: typeConfig[key]?.renderer?.attr?.height || 0,
                };
                if (element.type === bpmnStart && hasGatewayType.has(key)) {
                  // 开始节点只有分类节点 因为网关的分流节点和合流节点类型一致 多增加一个字段来表示
                  options = {
                    wnName: typeConfig[key]?.renderer.rendererName,
                    wnType: key,
                    icon: data.icon,
                  };
                }
                result[data.name] = appendAction(data.type, data.elementName, data.className, data.title, data.wnType, options);
                break;
              }
            }
          }
          return Object.assign(result);
        } else return defaultContextPad();
      }
      // 单个节点删除功能
      function removeElement() {
        if (element.type === bpmnSequenceFlow) {
          modeling.removeElements([element]);
        } else {
          eventBus.fire('commandStack.canExecute', {
            command: 'shape.delete',
            context: {
              shape: element,
            },
          });
        }
      }
      // 开始连线（拖拽）
      function startConnect(event: any, element: any) {
        connects.start(event, element);
      }
      // 添加事件
      function appendAction(type: any, name: any, className: any, title: any, wnType: any, options?: any) {
        const appendStart = (event: any, element: any) => {
          const bpmnFactory = elementFactory._bpmnFactory;
          if (type === typeCopy) {
            const businessObject = bpmnFactory.create(element.type);
            const shape = elementFactory.createShape(
              Object.assign({ type: element.type, name: element.name, wnType: element.name, ...options }, businessObject),
            );
            create.start(event, shape, { source: element });
            // 复制属性
            const kingcmaioaData = injector.get('kingcmaioaData');
            const data = kingcmaioaData.getValue(element.id);
            kingcmaioaData.setValue(shape.id, { ...data, nodeId: shape.id });
          } else {
            const hasTaskSet = new Set([typeDecision, typeDecisionEnd, typeDecisionStart, typeFree, typeOutside, typeProcessing, typeSubFlow]);
            if (hasTaskSet.has(type)) type = bpmnTask;
            const businessObject = bpmnFactory.create(type);
            const shape = elementFactory.createShape(Object.assign({ type, name, businessObject, wnType }, options));
            create.start(event, shape, { source: element });
          }
        };
        const autoPlaceAppend = async (_event: any, element: any) => {
          const hasTaskSet = new Set([typeDecision, typeDecisionStart, typeFree, typeOutside, typeProcessing, typeSubFlow, typeTrigger]);
          if (hasTaskSet.has(type) || changeTypeByTaskShape[wnType] || changeTypeByDecisionShape[wnType]) type = bpmnTask;
          const bpmnFactory = elementFactory._bpmnFactory;
          // 复制元素
          if (wnType === typeCopy) {
            const businessObject = bpmnFactory.create(element.type);
            const canvas = injector.get('canvas');
            const rootElement = canvas.getRootElement();
            const position = { x: element.x + 100, y: element.y + 200 };
            const shape = elementFactory.createShape(Object.assign({ type: element.type, name, businessObject, wnType: element.wnType }, options));
            modeling.createShape(shape, position, rootElement);
            // 复制属性
            const kingcmaioaData = injector.get('kingcmaioaData');
            const data = kingcmaioaData.getValue(element.id);
            kingcmaioaData.setValue(shape.id, { ...data, nodeId: shape.id });
            // 复制执行元素
            if (changeTypeByTaskShape[shape.wnType] || changeTypeByDecisionShape[shape.wnType]) resizeShape(shape, element);
            if ([typeTrigger].includes(wnType)) {
              // eslint-disable-next-line vars-on-top, no-var, block-scoped-var
              var groupShape = modeling.createShape(
                {
                  type: 'bpmn:Group',
                },
                { x: shape.x - 25, y: shape.y - 15, width: 250, height: 118 },

                shape.parent,
              );
              modeling.updateProperties(shape, {
                // eslint-disable-next-line block-scoped-var
                customGroupId: groupShape.id,
              });
            } else {
              const shapeData = kingcmaioaData.getValue(shape.id);
              shape.elementBodyName = shapeData.content;
              shape.nodeName = shapeData.nodeName;
              modeling.updateProperties(shape, {});
            }
            const selection: any = injector.get('selection');
            selection.select(shape);
          } else {
            const businessObject = bpmnFactory.create(type);
            const shape = elementFactory.createShape(Object.assign({ type, name, businessObject, wnType }, options));
            autoPlace.append(element, shape);
            // 触发节点
            if ([typeDecisionStart, typeTrigger].includes(wnType)) {
              // eslint-disable-next-line vars-on-top, no-var, block-scoped-var
              var groupShape = modeling.createShape(
                { type: 'bpmn:Group' },
                { x: shape.x - 25, y: shape.y - 15, width: shape.width + 50, height: shape.height + 30 },
                shape.parent,
              );
              // eslint-disable-next-line block-scoped-var
              modeling.updateProperties(shape, { customGroupId: groupShape.id });
            }
            // 执行节点
            if (changeTypeByTaskShape[wnType] || changeTypeByDecisionShape[wnType]) resizeShape(shape, element);
          }
        };
        const append = autoPlace ? autoPlaceAppend : appendStart;
        let disable = isAction;
        // 内嵌决策流只有条件分支存在多个输出线
        if (
          (changeTypeByDecisionShape[element.wnType] || element.wnType === typeDecisionStart) &&
          element.outgoing?.length >= 1 &&
          (changeTypeByDecisionShape[wnType] || wnType === typeDecisionStart) &&
          element.wnType != typeDecisionCondition
        ) {
          disable = false;
        }
        // 审批节点及办理节点
        if (wnType === typeDecisionEnd) {
          const customGroupId = element.businessObject.$attrs?.customGroupId;
          const hasDecisionEnd = injector
            .get('elementRegistry')
            .getAll()
            ?.some((item: any) => item.businessObject.$attrs?.customGroupId === customGroupId && item?.wnType === typeDecisionEnd);
          if (hasDecisionEnd) disable = false;
        }
        return {
          group: 'model',
          className,
          title,
          disable,
          action: { dragstart: disable && appendStart, click: disable && append },
        };
      }
      // 默认contextPad
      function defaultContextPad() {
        return Object.assign({
          [approver.name]: appendAction(bpmnTask, typeTask, approver.className, approver.title, typeTask, { wnName: kingcmaioaApproverConfig.renderer.rendererName }),
          [processing.name]: appendAction(bpmnProcessing, typeProcessing, processing.className, processing.title, typeProcessing, {
            wnName: kingcmaioaProcessingConfig.renderer.rendererName,
          }),
          ...(element.wnType == typeOutside
            ? {}
            : {
                [subFlow.name]: appendAction(bpmnTask, bpmnSubFlow, subFlow.className, subFlow.title, typeSubFlow, {
                  wnName: kingcmaioaSubFlowConfig.renderer.rendererName,
                }),
              }),
          ...(element.wnType == typeSubFlow
            ? {}
            : {
                [trigger.name]: appendAction(bpmnTrigger, bpmnTrigger, trigger.className, trigger.title, typeTrigger, {
                  wnName: kingcmaioaTriggerConfig.renderer.rendererName,
                }),
              }),
          ...([typeProcessing, typeSubFlow, typeTask].includes(element.wnType)
            ? {
                [outside.name]: appendAction(bpmnOutside, bpmnOutside, outside.className, outside.title, typeOutside, {
                  wnName: kingcmaioaOutsideConfig.renderer.rendererName,
                }),
                [decision.name]: appendAction(bpmnDecision, bpmnDecision, decision.className, decision.title, typeDecision, {
                  wnName: kingcmaioaDecisionConfig.renderer.rendererName,
                }),
                [decisionStart.name]: appendAction(bpmnDecisionStart, bpmnDecisionStart, decisionStart.className, decisionStart.title, typeDecisionStart, {
                  wnName: kingcmaioaDecisionStartConfig.renderer.rendererName,
                  width: typeConfig[bpmnDecisionStart]?.renderer?.attr?.width,
                  height: typeConfig[bpmnDecisionStart]?.renderer?.attr?.height,
                }),
              }
            : {}),
          [end.name]: appendAction(bpmnEnd, typeEnd, end.className, end.title, typeEnd, { wnName: kingcmaioaEndConfig.renderer.rendererName }),
          [connect.name]: {
            group: connect.group,
            className: connect.className,
            title: connect.title,
            action: {
              click: startConnect,
              dragstart: startConnect,
            },
          },
          [copy.name]: appendAction(bpmnCopy, typeCopy, copy.className, copy.title, typeCopy, { wnName: null }),
          [del.name]: {
            group: del.group,
            className: del.className,
            title: del.title,
            action: {
              click: removeElement,
            },
          },
        });
      }
      function resizeShape(shape: any, element: any) {
        modeling.updateProperties(shape, {
          customGroupId: element.businessObject.$attrs.customGroupId,
        });
        const groupShape = injector.get('elementRegistry').get(element.businessObject.$attrs.customGroupId);
        const shapeRight = shape.x + shape.width;
        const shapeBottom = shape.y + shape.height;
        const groupRight = groupShape.x + groupShape.width;
        const groupBottom = groupShape.y + groupShape.height;

        const newBounds: any = {
          x: groupShape.x, // 保持 x 位置不变
          y: groupShape.y, // 保持 y 位置不变
          width: groupShape.width,
          height: groupShape.height,
        };
        if (shapeRight >= groupRight) {
          newBounds.width = shapeRight + 25 - groupShape.x;
        }
        if (shapeBottom >= groupBottom) {
          newBounds.height = shapeBottom + 15 - groupShape.y;
        }
        modeling.resizeShape(groupShape, newBounds);
      }
    }
    return undefined;
  }
  return undefined;
};
export default CustomizeContextPad;
