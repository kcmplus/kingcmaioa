import { cloneDeep } from 'lodash-es';

import { changeTypeByTaskShape, hasGatewayType, typeConfig } from '../../../config';
import { kingcmaioaConfigBpmnContextPad } from '../../../config/contextPad';
import { kingcmaioaEndConfig } from '../../../config/element/end';
import {
  bpmnEnd,
  bpmnFree,
  bpmnOutside,
  bpmnSequenceFlow,
  bpmnStart,
  bpmnTask,
  bpmnTrigger,
  typeCopy,
  typeEnd,
  typeFree,
  typeOutside,
  typeProcessing,
  typeSubFlow,
  typeTrigger,
} from '../../../config/variableName';

const CustomizeContextPad = (contextPadProvider: any, element: any) => {
  let type = element.type;
  const wnType = element.wnType;
  if (wnType === bpmnTrigger) type = bpmnTrigger;
  if (wnType === bpmnOutside) type = bpmnOutside;
  if (wnType === bpmnFree) type = bpmnFree;
  if (changeTypeByTaskShape[wnType]) type = changeTypeByTaskShape[wnType];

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
    const { connect, end, del } = kingcmaioaConfigBpmnContextPad;
    // 根据类型 判断contextPad
    if (type === shapeType) {
      if (contextPad) {
        if (contextPad.default) {
          return defaultContextPad;
        } else if (contextPad.customization) {
          const customization: any = cloneDeep([bpmnEnd, bpmnStart].includes(type) ? contextPad.freeCustomization : contextPad.customization);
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
                  wnName: typeConfig[key]?.renderer.rendererName,
                };
                if (element.type === bpmnStart && hasGatewayType.has(key)) {
                  // 开始节点只有分类节点 因为网关的分流节点和合流节点类型一致 多增加一个字段来表示
                  options = {
                    wnName: typeConfig[key]?.renderer.rendererName,
                    // wnGatewayType: typeGateway,
                    wnType: key,
                    icon: data.icon,
                  };
                }
                result[data.name] = appendAction(data.type, data.elementName, data.className, data.title, data.wnType, options);

                break;
              }
              // No default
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
            const hasTaskSet = new Set([typeFree, typeOutside, typeProcessing, typeSubFlow]);
            if (hasTaskSet.has(type)) type = bpmnTask;
            const businessObject = bpmnFactory.create(type);
            const shape = elementFactory.createShape(Object.assign({ type, name, businessObject, wnType }, options));
            create.start(event, shape, { source: element });
          }
        };
        const autoPlaceAppend = async (_event: any, element: any) => {
          const hasTaskSet = new Set([typeFree, typeOutside, typeProcessing, typeSubFlow, typeTrigger]);
          if (hasTaskSet.has(type) || changeTypeByTaskShape[wnType]) type = bpmnTask;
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
            if (changeTypeByTaskShape[shape.wnType]) resizeShape(shape, element);
            if (shape.wnType === typeTrigger) {
              const groupShape = modeling.createShape(
                {
                  type: 'bpmn:Group',
                },
                { x: shape.x - 25, y: shape.y - 15, width: 250, height: 118 },
                shape.parent,
              );
              modeling.updateProperties(shape, {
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
            if (wnType === typeTrigger) {
              const groupShape = modeling.createShape(
                {
                  type: 'bpmn:Group',
                },
                { x: shape.x - 25, y: shape.y - 15, width: 250, height: 118 },
                shape.parent,
              );
              modeling.updateProperties(shape, {
                customGroupId: groupShape.id,
              });
            }
            // 执行节点
            if (changeTypeByTaskShape[wnType]) resizeShape(shape, element);
          }
        };
        const append = autoPlace ? autoPlaceAppend : appendStart;
        return {
          group: 'model',
          className,
          title,
          action: { dragstart: appendStart, click: append },
        };
      }
      // 默认contextPad
      function defaultContextPad() {
        return Object.assign({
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
      function resizeShape(shape, element) {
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
