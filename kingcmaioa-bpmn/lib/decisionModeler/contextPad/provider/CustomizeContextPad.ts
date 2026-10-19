import { changeTypeByDecisionShape, changeTypeByTaskShape, changeTypeByTrigger, hasGatewayType, triggerTypeChange, typeConfig } from '../../../config';
import { kingcmaioaConfigBpmnContextPad } from '../../../config/contextPad';
import { kingcmaioaApproverConfig } from '../../../config/element/approver';
import { kingcmaioaEndConfig } from '../../../config/element/end';
import { kingcmaioaSubFlowConfig } from '../../../config/element/subFlow';
import { kingcmaioaTriggerConfig } from '../../../config/element/trigger';
import {
  bpmnEnd,
  bpmnSequenceFlow,
  bpmnStart,
  bpmnSubFlow,
  bpmnTask,
  bpmnTrigger,
  typeCopy,
  typeDecisionCondition,
  typeEnd,
  typeOutside,
  typeStart,
  typeSubFlow,
  typeTask,
  typeTrigger,
} from '../../../config/variableName';

const CustomizeContextPad = (contextPadProvider: any, element: any) => {
  let type = element.type;
  const wnType = element.wnType;
  const isAction = true;
  if (wnType === bpmnTrigger) type = bpmnTrigger;
  if (changeTypeByTrigger[element.wnType]) type = changeTypeByTrigger[wnType];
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
    const { connect, end, approver, subFlow, del, trigger } = kingcmaioaConfigBpmnContextPad;
    if (type === shapeType) {
      if (contextPad) {
        if (contextPad.default) {
          return defaultContextPad;
        } else if (contextPad.customization) {
          const customization: any = contextPad.decisionCustomization || contextPad.customization;
          if (changeTypeByTaskShape[type]) customization[end] = end;
          const result: any = {};
          for (const key of Object.keys(customization)) {
            const data = customization[key];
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
                  wnName: typeConfig[key]?.renderer.decisionRendererName || typeConfig[key]?.renderer.rendererName,
                };
                if (element.type === bpmnStart && hasGatewayType.has(key)) {
                  options = {
                    wnName: typeConfig[key]?.renderer.decisionRendererName || typeConfig[key]?.renderer.rendererName,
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
            if (changeTypeByDecisionShape[type]) type = bpmnTask;
            const businessObject = bpmnFactory.create(type);
            const shape = elementFactory.createShape(Object.assign({ type, name, wnType, ...options }, businessObject));
            create.start(event, shape, { source: element });
          }
        };
        const autoPlaceAppend = async (_event: any, element: any) => {
          if (
            [typeOutside, typeSubFlow, typeTrigger].includes(type) ||
            triggerTypeChange[type] ||
            changeTypeByTaskShape[wnType] ||
            changeTypeByDecisionShape[wnType]
          )
            type = bpmnTask;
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
            const shapeData = kingcmaioaData.getValue(shape.id);
            shape.nodeName = shapeData.nodeName;
            shape.elementBodyName = shapeData.content;
            modeling.updateProperties(shape, {});
            const selection: any = injector.get('selection');
            selection.select(shape);
          } else {
            const businessObject = bpmnFactory.create(type);
            // 任务流程只有一个触发节点
            const triggerShape = injector
              .get('elementRegistry')
              .getAll()
              .find((element: any) => changeTypeByTrigger[element.wnType]);
            if (triggerShape && changeTypeByTrigger[wnType]) {
              const { renderer } = typeConfig[changeTypeByTrigger[wnType]];
              triggerShape.wnType = wnType;
              triggerShape.elementBodyName = renderer?.bodyDefaultText;
              triggerShape.nodeName = renderer?.rendererName;
              injector.get('kingcmaioaData').setValue(element.id, {}, false);
              modeling.updateProperties(triggerShape, {});
            } else {
              const shape = elementFactory.createShape(Object.assign({ type, name, businessObject, wnType }, options));
              autoPlace.append(element, shape);
            }
          }
        };
        const append = autoPlace ? autoPlaceAppend : appendStart;
        let disable = isAction;

        const triggerShape = injector
          .get('elementRegistry')
          .getAll()
          .find((element: any) => changeTypeByTrigger[element.wnType]);
        if (triggerShape && changeTypeByTrigger[wnType]) disable = false;
        if (
          element.outgoing?.length >= 1 &&
          changeTypeByDecisionShape[wnType] &&
          (changeTypeByDecisionShape[element.wnType] || element.wnType === typeStart) &&
          element.wnType != typeDecisionCondition
        )
          disable = false;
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
          [subFlow.name]: appendAction(bpmnTask, bpmnSubFlow, subFlow.className, subFlow.title, typeSubFlow, {
            wnName: kingcmaioaSubFlowConfig.renderer.rendererName,
          }),
          [trigger.name]: appendAction(bpmnTrigger, bpmnTrigger, trigger.className, trigger.title, typeTrigger, {
            wnName: kingcmaioaTriggerConfig.renderer.rendererName,
          }),
          [end.name]: appendAction(bpmnEnd, typeEnd, end.className, end.title, typeEnd, { wnName: kingcmaioaEndConfig.renderer.decisionRendererName }),
          [connect.name]: {
            group: connect.group,
            className: connect.className,
            title: connect.title,
            action: {
              click: startConnect,
              dragstart: startConnect,
            },
          },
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
    }
    return undefined;
  }
  return undefined;
};
export default CustomizeContextPad;
