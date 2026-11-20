import { getExternalLabelMid } from 'bpmn-js/lib/util/LabelUtil';
import { is } from 'bpmn-js/lib/util/ModelUtil';

import { changeTypeByDecisionShape, hasGatewayType, typeConfig } from '../config';
import {
  bpmnInclusive,
  bpmnIncoming,
  bpmnOutgoing,
  bpmnSequenceFlow,
  typeAddData,
  typeAssignment,
  typeComplexRating,
  typeCrossTable,
  typeDecision,
  typeDecisionCondition,
  typeDecisionEnd,
  typeDecisionStart,
  typeDelData,
  typeEnd,
  typeEventTrigger,
  typeFree,
  typeGetData,
  typeInclusion,
  typeInterface,
  typeLaunchFlow,
  typeMessage,
  typeMultiCompute,
  typeNoticeTrigger,
  typeOutside,
  typeProcessing,
  typeRating,
  typeRules,
  typeSchedule,
  typeStart,
  typeSubFlow,
  typeTask,
  typeTimeTrigger,
  typeTrigger,
  typeUpdateData,
  typeWebhookTrigger,
} from '../config/variableName';
import { buildBitUUID } from '../utils/uuidUtil';

const symbolOptions = [
  { id: '>=', fullName: '大于等于' },
  { id: '>', fullName: '大于' },
  { id: '==', fullName: '等于' },
  { id: '<=', fullName: '小于等于' },
  { id: '<', fullName: '小于' },
  { id: '<>', fullName: '不等于' },
  { id: 'like', fullName: '包含' },
  { id: 'notLike', fullName: '不包含' },
  { id: 'in', fullName: '包含任意一个' },
  { id: 'notIn', fullName: '不包含任意一个' },
  { id: 'between', fullName: '介于' },
  { id: 'null', fullName: '为空' },
  { id: 'notNull', fullName: '不为空' },
];

// eslint-disable-next-line unicorn/no-static-only-class, @typescript-eslint/no-extraneous-class
export class NodeUtils {
  /**
   * 自动生成网关
   * @param xml  xml
   * @param elementRegistry  节点元素
   */
  static autoCreateGateWay(xml, elementRegistry, kingcmaioaData) {
    const parser = new DOMParser();
    const xmlDoc = parser.parseFromString(xml, 'text/xml');
    const process: any = xmlDoc.querySelector('#Process_1');
    const plane: any = xmlDoc.querySelector('#BPMNPlane_1');
    const divideList: any[] = [];
    const confluenceList: any = [];
    const allList: any[] = elementRegistry.getAll() || [];
    allList.map((item: any) => {
      // 过滤任务节点的网关
      const groupId = item?.businessObject?.$attrs?.customGroupId;
      if (item.incoming?.length > 1 && (!groupId || item.wnType === typeDecisionStart || changeTypeByDecisionShape[item.wnType]))
        confluenceList.push({ key: item.id, gatewayType: 'inclusion' });
      if (item.outgoing && item.outgoing.length > 1 && (!groupId || changeTypeByDecisionShape[item.wnType])) {
        divideList.push({
          key: item.id,
          gatewayType: kingcmaioaData.data[item.id]?.divideRule || 'inclusion',
        });
      }
      return item;
    });

    // 新增分流xml标签
    if (divideList?.length) {
      divideList.map((item: any) => {
        const targetElement = xmlDoc.querySelector(`#${item.key}`);
        if (targetElement) {
          const targeChildren: any = targetElement.children;
          const outgoingList: any = [];
          const incomingList: any = [];
          for (const targeChild of targeChildren) {
            if (targeChild.nodeName === bpmnOutgoing) {
              // 将该值赋值给新生成的分流元素上 删除原来元素上的outgoing 并且生成一条新的outgoing连接到该线条上。
              outgoingList.push(targeChild);
            } else {
              incomingList.push(targeChild);
            }
          }
          // 新增一个分流节点 并且连接线到目前的元素上
          const gatewayElement = NodeUtils.createGateway(xmlDoc, item.gatewayType);
          const gatewayId = `Gateway_${buildBitUUID()}`;
          const flowId = `flow_${buildBitUUID()}`;
          gatewayElement.setAttribute('id', gatewayId);
          const flowElement = xmlDoc.createElement('bpmn2:sequenceFlow');
          flowElement.setAttribute('id', flowId);
          flowElement.setAttribute('sourceRef', item.key);
          flowElement.setAttribute('targetRef', gatewayId);
          const conditionExpression = xmlDoc.createElement('bpmn2:conditionExpression');
          conditionExpression.setAttribute('xsi:type', 'bpmn2:tFormalExpression');
          const testText = xmlDoc.createTextNode('${' + `${flowId}` + '}');
          conditionExpression.append(testText);
          const childElement = xmlDoc.createElement(bpmnIncoming); // 替换为您想要创建的子标签的名称
          const textNode = xmlDoc.createTextNode(flowId);
          childElement.append(textNode);
          gatewayElement.append(childElement);
          if (outgoingList?.length) {
            const set: any = new Set();
            outgoingList.map((item: any) => {
              const outgoingId = item.textContent;
              const outgoingItemElementId = `#${outgoingId}`; // 替换成您要操作的元素的 ID
              const outgoingItemElement: any = xmlDoc.querySelector(outgoingItemElementId);
              outgoingItemElement.setAttribute('sourceRef', gatewayId);
              allList.map((itemElement: any) => {
                if (itemElement.id === outgoingId) set.add(itemElement.source?.id);
                return item;
              });
              gatewayElement.append(item);
              return item;
            });
            set.forEach((item: any) => {
              const element: any = xmlDoc.getElementById(item);
              const childElement = xmlDoc.createElement(bpmnOutgoing);
              element.append(childElement);
              const textNode = xmlDoc.createTextNode(flowId);
              childElement.append(textNode);
            });
          }
          flowElement.append(conditionExpression);
          process.append(gatewayElement);
          process.append(flowElement);
          this.handleCreateGatewayBounds(xmlDoc, gatewayId, plane);
        }
        return item;
      });
    }
    if (confluenceList?.length) {
      confluenceList.forEach((item: any) => {
        const targetElement = xmlDoc.querySelector(`#${item.key}`);
        if (targetElement) {
          const targeChildren: any = targetElement.children;
          const outgoingList: any = [];
          const incomingList: any = [];
          for (const targeChild of targeChildren) {
            if (targeChild.nodeName === bpmnOutgoing) {
              // 将该值赋值给新生成的分流元素上 删除原来元素上的outgoing 并且生成一条新的outgoing连接到该线条上。
              outgoingList.push(targeChild);
            } else {
              incomingList.push(targeChild);
            }
          }
          // 新增一个分流节点 并且连接线到目前的元素上
          const gatewayElement = NodeUtils.createGateway(xmlDoc, item.gatewayType);
          const gatewayId = `Gateway_${buildBitUUID()}`;
          const flowId = `Flow_${buildBitUUID()}`;
          gatewayElement.setAttribute('id', gatewayId);
          const flowElement = xmlDoc.createElement('bpmn2:sequenceFlow');
          const conditionExpression = xmlDoc.createElement('bpmn2:conditionExpression');
          conditionExpression.setAttribute('xsi:type', 'bpmn2:tFormalExpression');
          const testText = xmlDoc.createTextNode('${' + `${flowId}` + '}');
          conditionExpression.append(testText);
          flowElement.setAttribute('id', flowId);
          flowElement.setAttribute('sourceRef', gatewayId);
          flowElement.setAttribute('targetRef', item.key);
          const childElement = xmlDoc.createElement(bpmnOutgoing); // 替换为您想要创建的子标签的名称
          const textNode = xmlDoc.createTextNode(flowId);
          childElement.append(textNode);
          gatewayElement.append(childElement);
          if (incomingList && incomingList.length) {
            const set: any = new Set();
            incomingList.forEach((item: any) => {
              const incomingId = item.textContent;
              const incomingItemElementId = `#${incomingId}`; // 替换成您要操作的元素的 ID
              const incomingItemElement: any = xmlDoc.querySelector(incomingItemElementId);
              incomingItemElement.setAttribute('targetRef', gatewayId);
              allList.forEach((itemElement: any) => {
                if (itemElement.id === incomingId) set.add(itemElement.target?.id);
              });
              gatewayElement.append(item);
            });
            set.forEach((item: any) => {
              const element: any = xmlDoc.getElementById(item);
              const childElement = xmlDoc.createElement(bpmnIncoming);
              // 新增新的出线线条在元素上
              element.append(childElement);
              const textNode = xmlDoc.createTextNode(flowId);
              childElement.append(textNode);
            });
          }
          flowElement.append(conditionExpression);
          process.append(gatewayElement);
          process.append(flowElement);
          this.handleCreateGatewayBounds(xmlDoc, gatewayId, plane);
        }
      });
    }
    const newXml = new XMLSerializer().serializeToString(xmlDoc);
    return encodeURIComponent(newXml);
  }
  /**
   * 自动删除网关
   * @param flowXml
   * @returns
   */
  static autoDelGateWay(flowXml: string, type: number, nodeMap: any, isPreview: boolean) {
    const parser = new DOMParser();
    const xmlDoc = parser.parseFromString(decodeURIComponent(flowXml), 'text/xml');
    const oldXmlDoc = parser.parseFromString(decodeURIComponent(flowXml), 'text/xml');
    if (type != 1) {
      const process: any = xmlDoc.querySelector('#Process_1');
      const plane: any = xmlDoc.querySelector('#BPMNPlane_1');
      const gatewayList = NodeUtils.getAllGateway(xmlDoc);
      gatewayList.forEach((item: any) => {
        const incoming = item.getElementsByTagName(bpmnIncoming) || []; // 对于网关的进线线条
        const outgoing = item.getElementsByTagName(bpmnOutgoing) || []; // 对于网关的出线线条
        const sourceElement: any = []; // 当前网关的进线元素
        const targetElement: any = []; // 当前网关的出线元素
        for (const element of incoming) {
          // 获取进线元素的id
          const flowId = `#${element.innerText || element.textContent}`;
          // 然后在全局内找到该线条
          const connectElement: any = xmlDoc.querySelector(flowId);
          // 获取到该线条的进线元素
          const sourceElementId = connectElement.getAttribute('sourceRef');
          sourceElement.push(xmlDoc.querySelector(`#${sourceElementId}`));
        }
        for (const element of outgoing) {
          const flowId = `#${element.innerText || element.textContent}`;
          const connectElement: any = xmlDoc.querySelector(flowId);
          const targetElementId = connectElement.getAttribute('targetRef');
          targetElement.push(xmlDoc.querySelector(`#${targetElementId}`));
        }
        // 合流网关(网关有多条进线 一条出线)
        if (sourceElement.length > 1 && targetElement.length === 1) {
          // 获取当前的出线元素
          const targetElementId = targetElement[0]?.id;
          // 删除targetElement旧的进线元素
          const incomingList = NodeUtils.getIncomingConnectByElement(targetElement[0]) || [];
          incomingList.forEach((targetComingChildren: any) => {
            targetComingChildren.remove();
          });
          // 遍历网关进线线条
          const list: any = [];
          // 迭代器
          for (const element of incoming) {
            const flowId = element.innerText || element.textContent;
            const connectElement: any = xmlDoc.querySelector(`#${flowId}`);
            const connectElementDi: any = xmlDoc.querySelector(`#${flowId}_di`);
            const connectWaypoint = connectElementDi?.getElementsByTagName('di:waypoint');
            connectElement.setAttribute('targetRef', targetElementId);
            list.push(element);
            const id = item.getAttribute('id');
            if (id.includes('_isSimple')) {
              const outGoingId = outgoing[0].innerText || outgoing[0].textContent;
              const outGoingDi: any = xmlDoc.querySelector(`#${outGoingId}_di`);
              const test: any = new Set();
              const newWayList = this.getGatewayWaypoints(test, outGoingDi, outgoing, oldXmlDoc, connectWaypoint);
              for (let i = 0; i < newWayList?.length; i++) {
                if (!connectWaypoint[i]) {
                  const newWaypoint = xmlDoc.createElementNS('http://www.omg.org/spec/DD/20100524/DI', 'di:waypoint');
                  newWaypoint.setAttribute('x', newWayList[i].x);
                  newWaypoint.setAttribute('y', newWayList[i].y);
                  connectElementDi.append(newWaypoint);
                }
              }
            }
          }
          // 给targetElement设置新的进线元素
          list.forEach((item: any) => {
            targetElement[0]?.append(item);
          });
          // 删除该网关及网关对应的出线元素
          item.remove();
          const flowId = outgoing[0].innerText || outgoing[0].textContent;
          const connectElement: any = xmlDoc.querySelector(`#${flowId}`);
          const connectElementDi: any = xmlDoc.querySelector(`#${flowId}_di`);
          const itemDi: any = xmlDoc.querySelector(`#${item.getAttribute('id')}_di`);
          connectElement.remove();
          // eslint-disable-next-line unicorn/prefer-dom-node-remove
          connectElementDi && plane.removeChild(connectElementDi);
          // eslint-disable-next-line unicorn/prefer-dom-node-remove
          itemDi && plane.removeChild(itemDi);
        }
        // 分流网关(网关有一条进线 多条出线)
        if (sourceElement.length === 1 && targetElement.length > 1) {
          // 获取当前的进元素
          const sourceElementId = sourceElement[0].id;
          // 删除sourceElement旧的出线元素
          const outgoingList = NodeUtils.getOutgoingConnectByElement(sourceElement[0]) || [];
          outgoingList.forEach((sourceElementChildren: any) => {
            sourceElementChildren.remove();
          });
          // 遍历网关出线线条
          const list: any = [];
          for (const element of outgoing) {
            // 获取进线元素的id
            const flowId = element.innerText || element.textContent;
            const incomingId = incoming[0].innerText || incoming[0].textContent;
            // 然后在全局内找到该线条 并且设置该线条的出线元素为targetElementId
            const connectElement: any = xmlDoc.querySelector(`#${flowId}`);
            connectElement.setAttribute('sourceRef', sourceElementId);
            // 给sourceElement设置新的出线信息
            list.push(element);
            const id = item.getAttribute('id');
            if (id.includes('_isSimple')) {
              const itemDi: any = xmlDoc.querySelector(`#${flowId}_di`);
              const itemDiWaypoint = itemDi.getElementsByTagName('di:waypoint');
              const incomingDi: any = xmlDoc.querySelector(`#${incomingId}_di`);
              const waypoint: any = incomingDi.getElementsByTagName('di:waypoint');
              const newWayList: any = [];
              for (let i = 0; i < waypoint.length; i++) {
                newWayList.push({
                  x: waypoint[i].getAttribute('x'),
                  y:
                    i === waypoint.length - 1
                      ? String(Number(waypoint[i].getAttribute('y')) + typeConfig[bpmnInclusive].renderer.attr.height / 2)
                      : waypoint[i].getAttribute('y'),
                });
              }
              // eslint-disable-next-line unicorn/no-for-loop
              for (let i = 0; i < itemDiWaypoint.length; i++) {
                i != 0 && newWayList.push({ x: itemDiWaypoint[i].getAttribute('x'), y: itemDiWaypoint[i].getAttribute('y') });
              }
              // eslint-disable-next-line unicorn/no-for-loop
              for (let i = 0; i < newWayList.length; i++) {
                if (itemDiWaypoint[i]) {
                  itemDiWaypoint[i].setAttribute('x', newWayList[i].x);
                  itemDiWaypoint[i].setAttribute('y', newWayList[i].y);
                } else {
                  const newWaypoint = xmlDoc.createElementNS('http://www.omg.org/spec/DD/20100524/DI', 'di:waypoint');
                  newWaypoint.setAttribute('x', newWayList[i].x);
                  newWaypoint.setAttribute('y', newWayList[i].y);
                  itemDi.append(newWaypoint);
                }
              }
            }
          }
          list.forEach((item: any) => {
            sourceElement[0].append(item);
          });

          // 删除该网关及网关对应的出线元素
          item.remove();
          const flowId = incoming[0].innerText || incoming[0].textContent;
          const connectElement: any = xmlDoc.querySelector(`#${flowId}`);
          const connectElementDi: any = xmlDoc.querySelector(`#${flowId}_di`);
          const itemDi: any = xmlDoc.querySelector(`#${item.getAttribute('id')}_di`);
          connectElement.remove();
          // eslint-disable-next-line unicorn/prefer-dom-node-remove
          connectElementDi && plane.removeChild(connectElementDi);
          // eslint-disable-next-line unicorn/prefer-dom-node-remove
          itemDi && plane.removeChild(itemDi);
        }
      });
      // 有颜色的线条颜色标签重新生成
      if (isPreview) {
        const list = process.getElementsByTagName('bpmn2:sequenceFlow');
        const newList: any = [];
        for (const element of list) {
          const sourceRef = element.getAttribute('sourceRef');
          const targetRef = element.getAttribute('targetRef');
          if (
            nodeMap &&
            nodeMap.has(sourceRef) &&
            nodeMap.has(targetRef) &&
            nodeMap.get(sourceRef)?.type === '0' &&
            (nodeMap.get(targetRef)?.type === '0' || nodeMap.get(targetRef)?.type === '1')
          ) {
            newList.push(element);
          }
        }
        newList.forEach((node: any) => {
          node.remove();
          process.append(node);
        });
      }
    }
    return xmlDoc;
  }
  static createGateway(xmlDoc: any, type: 'choose' | 'exclusive' | 'inclusion' | 'parallel') {
    if (type === 'inclusion' || type === 'choose') return xmlDoc.createElement('bpmn2:inclusiveGateway');
    if (type === 'parallel') return xmlDoc.createElement('bpmn2:parallelGateway');
    if (type === 'exclusive') return xmlDoc.createElement('bpmn2:exclusiveGateway');
  }
  static gatewayTypeSettings = (bpmn: any, node: any) => {
    const elementRegistry: any = bpmn.get('elementRegistry');
    const allElement = elementRegistry.getAll();
    const kingcmaioaData = bpmn.get('kingcmaioaData');
    allElement.forEach((element: any) => {
      if (hasGatewayType.has(element.wnType)) {
        const sourceElement = element.incoming[0]?.source;
        kingcmaioaData.setValue(sourceElement.id, { divideRule: element.wnType });
        if (sourceElement.wmType != typeOutside && node[sourceElement.id]) node[sourceElement.id].divideRule = element.wnType;
      } else if (element.wnType != typeTrigger) {
        const sourceElement = element.incoming[0]?.source;
        if (sourceElement?.id && !hasGatewayType.has(sourceElement.wnType) && node[sourceElement.id]) {
          kingcmaioaData.setValue(sourceElement.id, { divideRule: typeInclusion });
          node[sourceElement.id].divideRule = typeInclusion;
        }
      }
    });
    return node;
  };
  static getAllGateway(xmlDoc: any) {
    const gateWayList: any = [];
    const parallelGateways = xmlDoc.getElementsByTagName('bpmn2:parallelGateway');
    const inclusiveGateways = xmlDoc.getElementsByTagName('bpmn2:inclusiveGateway');
    const exclusiveGateways = xmlDoc.getElementsByTagName('bpmn2:exclusiveGateway');
    for (const parallelGateway of parallelGateways) {
      gateWayList.push(parallelGateway);
    }
    for (const inclusiveGateway of inclusiveGateways) {
      gateWayList.push(inclusiveGateway);
    }
    for (const exclusiveGateway of exclusiveGateways) {
      gateWayList.push(exclusiveGateway);
    }
    return gateWayList;
  }
  /**
   * 生成条件组名称
   * @param conditions  条件组
   * @param matchLogic  and / or
   */
  static getConditionsContent(conditions, matchLogic) {
    let content = '';
    for (let i = 0; i < conditions.length; i++) {
      const e = conditions[i];
      content += conditions.length == 1 ? '' : `${i == 0 ? '' : ` ${matchLogic === 'and' ? '并且' : '或者'} `}( `;
      for (let j = 0; j < e.groups.length; j++) {
        const groups = e.groups[j];
        const logic = j == 0 ? '' : ` ${e.logic === 'and' ? '并且' : '或者'} `;
        const text = ` ${groups.fullName || ''} ${symbolOptions.find(o => o.id === groups.symbol)?.fullName || ''}${
          groups.fieldLabel ? groups.fieldLabel : groups.fieldValue || groups.fieldValue === 0 ? groups.fieldValue : ''
        } `;
        content += logic + text;
      }
      content += conditions.length == 1 ? '' : ' )';
    }
    return content;
  }

  static getEndlessLoop = (bpmn: any) => {
    // 获取 BPMN 图中的所有元素
    const elementRegistry = bpmn.get('elementRegistry');
    const elements = elementRegistry.getAll();
    // 构建图数据结构
    const graph = {};
    const edgeMap = {}; // 用于存储边信息，key 是源节点，value 是目标节点和连线 id
    elements.forEach(element => {
      if (element.type === 'bpmn:SequenceFlow') {
        const sourceId = element.source.id;
        const targetId = element.target.id;
        const edgeId = element.id;
        if (!graph[sourceId]) graph[sourceId] = [];
        graph[sourceId].push(targetId);
        if (!edgeMap[sourceId]) edgeMap[sourceId] = [];
        edgeMap[sourceId].push({ targetId, edgeId });
      }
    });
    // 使用修改后的 DFS 检测所有环路并找出每个环路的最后一个进入环路的连线
    function findAllCycles(graph, edgeMap) {
      const visited = new Set();
      const stack: any = [];
      const stackSet: any = new Set();
      const cycles: any = [];
      function visit(node, startNode) {
        if (stackSet.has(node)) {
          // 找到环，记录从开始节点到环路的路径上的连线，并选择路径上的最后一条连线作为最后一个进入环路的连线
          const pathEdges: any = [];
          let isCycle = false;
          for (let i = stack.indexOf(startNode); i < stack.length - 1; i++) {
            const source = stack[i];
            const target = stack[i + 1];
            const edge = edgeMap[source].find(edge => edge.targetId === target);
            if (edge) {
              pathEdges.push(edge.edgeId);
              if (source === node) {
                isCycle = true;
                break;
              }
            }
          }
          if (isCycle) cycles.push(pathEdges[pathEdges.length - 1]);
          return;
        }
        if (visited.has(node)) return; // 已访问过，且无环
        visited.add(node);
        stack.push(node);
        stackSet.add(node);
        const neighbors = graph[node] || [];
        for (const neighbor of neighbors) {
          visit(neighbor, startNode);
        }
        stack.pop();
        stackSet.delete(node);
      }
      for (const node in graph) {
        visit(node, node);
      }
      return cycles;
    }
    return findAllCycles(graph, edgeMap);
  };
  // 网关坐标
  static getGatewayWaypoints = (test: any, outGoingDi: any, outgoing: any, xmlDoc: any, connectWaypoint?: any) => {
    let newList: any = [];
    const id = outGoingDi.getAttribute('bpmnElement');
    const gateway = xmlDoc.querySelector(`#${id}`);
    const itemDi: any = xmlDoc.querySelector(`#${id}_di`);
    const itemDiWaypoint = itemDi.getElementsByTagName('di:waypoint');
    for (const element of itemDiWaypoint) {
      newList.push({
        x: element.getAttribute('x'),
        y: element.getAttribute('y'),
      });
    }
    // 获取网关子坐标 如果子元素还是网关则继续查找后代元素
    const childrenElementId = gateway.getAttribute('targetRef');
    const childrenElement = xmlDoc.querySelector(`#${childrenElementId}`);
    if (childrenElementId.includes('Gateway_')) {
      const childrenOutGoingList = childrenElement.getElementsByTagName(bpmnOutgoing);
      const childrenOutGoingId = outgoing[0].innerText || outgoing[0].textContent;
      const childrenOutGoingDi: any = xmlDoc.querySelector(`#${childrenOutGoingId}_di`);
      const childrenList: any = this.getGatewayWaypoints(test, childrenOutGoingDi, childrenOutGoingList, xmlDoc);
      if (test.has(id)) {
        newList.pop();
      } else {
        test.add(id);
      }
      newList = [...newList, ...childrenList];
    } else if (connectWaypoint?.length > 0) {
      // 如果是其它节点
      for (let i = 0; i < connectWaypoint.length - 1; i++) {
        newList.unshift({
          x: connectWaypoint[i].getAttribute('x'),
          y: connectWaypoint[i].getAttribute('y'),
        });
      }
    }
    return newList;
  };
  /**
   * 获取element下的进线元素
   * @param element 元素
   * @returns {Array} 进线元素数组
   */
  static getIncomingConnectByElement(element: any) {
    const list: any = [];
    const incomingElements = element?.getElementsByTagName(bpmnIncoming);
    for (let i = 0; i < incomingElements?.length; i++) {
      list.push(incomingElements[i]);
    }
    return list;
  }
  static getLastElementList(element: any, allElements: any[]) {
    const lastList: any = [];
    if (element && element.incoming && element.incoming.length) {
      element.incoming.forEach((item: any) => {
        return allElements.forEach((last: any) => {
          // last中的出线若和 item的id相同 则获取到上一个节点的信息
          if (last.outgoing && last.outgoing.length) {
            const nextElement = last.outgoing.find((outgoing: any) => {
              return outgoing.id === item.id;
            });
            if (nextElement) {
              lastList.push(last);
              return element;
            }
          }
        });
      });
    }
    return lastList;
  }
  static getNewLabelWaypoints: any = (connection, elementRegistry, kingcmaioaData, type = 0) => {
    const targetElement = elementRegistry.get(connection.target.id);
    const sourceElement = elementRegistry.get(connection.source.id);
    let labelCenter = getExternalLabelMid(connection);
    labelCenter = this.updateLabelCenter(targetElement, sourceElement, labelCenter, connection, kingcmaioaData.data?.layout?.value, type);
    return labelCenter;
  };
  static getNextElementList = (element: any, allElements: any[]) => {
    const lastList: any = [];
    if (element && element.outgoing && element.outgoing.length) {
      element.outgoing.forEach((item: any) => {
        const list = allElements.forEach((last: any) => {
          // last中的出线若和 item的id相同 则获取到上一个节点的信息
          if (last.incoming && last.incoming.length) {
            const nextElement = last.incoming.find((incoming: any) => {
              return incoming.id === item.id;
            });
            if (nextElement) {
              lastList.push(last);
              return element;
            }
          }
        });
        return list;
      });
    }
    return lastList;
  };
  /**
   * 获取element下的出线元素
   * @param element 元素
   * @returns {Array} 出线元素数组
   */
  static getOutgoingConnectByElement(element: any) {
    const list: any = [];
    const outgoingElements = element?.getElementsByTagName(bpmnOutgoing);
    for (let i = 0; i < outgoingElements?.length; i++) {
      list.push(outgoingElements[i]);
    }
    return list;
  }
  /**
   * 获取上节点元素
   * @param element  当前元素
   */
  static getPreNodeList(element) {
    const preList: any[] = [];
    if (!element || !element.incoming || !element.incoming.length) return preList;
    for (let i = 0; i < element.incoming.length; i++) {
      const item = element.incoming[i];
      preList.push(item.source);
    }
    return preList;
  }
  // 自动生成网关位置
  static handleCreateGatewayBounds = (xmlDoc, gatewayId, plane) => {
    const gatewayBpmnEdge = xmlDoc.createElement('bpmndi:BPMNShape');
    const waypoint = xmlDoc.createElement('dc:Bounds');
    gatewayBpmnEdge.setAttribute('id', `${gatewayId}_di`);
    gatewayBpmnEdge.setAttribute('bpmnElement', gatewayId);
    waypoint.setAttribute('x', '1');
    waypoint.setAttribute('y', '1');
    waypoint.setAttribute('width', '1');
    waypoint.setAttribute('height', '1');
    gatewayBpmnEdge.append(waypoint);
    plane.append(gatewayBpmnEdge);
  };
  static isAddDataNode(node) {
    return node && node?.type === typeAddData;
  }
  static isApproverNode(node) {
    return node && node?.type === typeTask;
  }
  static isAssignment(node) {
    return node && node?.type === typeAssignment;
  }
  static isComplexRatingNode(node) {
    return node && node?.type === typeComplexRating;
  }
  static isConditionBranchNode(node) {
    return node && node?.type === typeDecisionCondition;
  }
  static isConnectNode(node) {
    return node && node?.type === bpmnSequenceFlow;
  }
  static isCrossTableNode(node) {
    return node && node?.type === typeCrossTable;
  }
  static isDataInterfaceNode(node) {
    return node && node?.type === typeInterface;
  }
  static isDecisionEndNode(node) {
    return node && node?.type === typeDecisionEnd;
  }
  static isDecisionNode(node) {
    return node && node?.type === typeDecision;
  }
  static isDecisionStartNode(node) {
    return node && node?.type === typeDecisionStart;
  }
  static isDeleteDataNode(node) {
    return node && node?.type === typeDelData;
  }
  static isEndNode(node) {
    return node && node?.type === typeEnd;
  }
  static isEventTriggerNode(node) {
    return node && node?.type === typeEventTrigger;
  }
  static isFreeNode(node) {
    return node && node?.type === typeFree;
  }
  static isGetDataNode(node) {
    return node && node?.type === typeGetData;
  }
  static isInterflowNode(node) {
    return node && node?.type === typeTask && node?.isInterflow;
  }
  static isLaunchFlowNode(node) {
    return node && node?.type === typeLaunchFlow;
  }
  static isMessageNode(node) {
    return node && node?.type === typeMessage;
  }
  static isMultiCompute(node) {
    return node && node?.type === typeMultiCompute;
  }
  static isNoticeTriggerNode(node) {
    return node && node?.type === typeNoticeTrigger;
  }
  static isOutsideNode(node) {
    return node && node?.type === typeOutside;
  }
  static isProcessingNode(node) {
    return node && node?.type === typeProcessing;
  }
  static isRatingNode(node) {
    return node && node?.type === typeRating;
  }
  static isRules(node) {
    return node && node?.type === typeRules;
  }
  static isScheduleNode(node) {
    return node && node?.type === typeSchedule;
  }
  /**
   * 判断节点类型
   * @param {Node} node - 节点数据
   * @returns Boolean
   */
  static isStartNode(node) {
    return node && node?.type === typeStart;
  }
  static isSubFlowNode(node) {
    return node && node?.type === typeSubFlow;
  }
  static isTimeTriggerNode(node) {
    return node && node?.type === typeTimeTrigger;
  }
  static isTriggerNode(node) {
    return node && node?.type === typeTrigger;
  }
  static isUpdateDataNode(node) {
    return node && node?.type === typeUpdateData;
  }
  static isWebhookTriggerNode(node) {
    return node && node?.type === typeWebhookTrigger;
  }
  static updateLabelCenter = (targetElement, sourceElement, labelCenter, connection, layoutType, type) => {
    const connectWaypointsStart = connection.waypoints[0];
    const connectWaypointsEnd = connection.waypoints[connection.waypoints.length - 1];
    const defaultLabelCenter = labelCenter;
    if (layoutType === 'horizontal' && type != 1) {
      if (targetElement?.incoming?.length > 1) {
        labelCenter = {
          x: sourceElement.x + sourceElement.width + 16,
          y: sourceElement.y + sourceElement.height / 2 - 35,
        };
        // 如果线条箭头y坐标在targetElement 顶部或者底部 取线条的顶部或者底部位置
        if (connectWaypointsEnd?.y === targetElement.y || connectWaypointsEnd?.y === targetElement.y + targetElement.height) {
          labelCenter.y = connection.waypoints[1]?.y - 35;
        }
        if (connectWaypointsStart?.y === sourceElement.y) {
          labelCenter = {
            x: connectWaypointsStart.x - 70,
            y: connectWaypointsStart.y - 35,
          };
        }
        if (connectWaypointsStart.y === sourceElement.y + sourceElement.height) {
          labelCenter = {
            x: connectWaypointsStart.x - 70,
            y: connectWaypointsStart.y + 10,
          };
        }
        if (connectWaypointsStart.x === sourceElement.x) {
          labelCenter = {
            x: connectWaypointsStart.x - 140,
            y: connectWaypointsStart.y - 35,
          };
        }
        if (sourceElement.outgoing.length > 1) {
          labelCenter = defaultLabelCenter;
        }
      } else {
        // 根据箭头坐标位置不同显示不同的坐标
        labelCenter = {
          x: targetElement.x - 140,
          y: targetElement.y + targetElement.height / 2 - 35,
        };
        // 上方
        if (connectWaypointsEnd?.y === targetElement.y)
          labelCenter = {
            x: connectWaypointsEnd?.x - 70,
            y: connectWaypointsEnd?.y - 35,
          };
        // 下方
        if (connectWaypointsEnd?.y === targetElement.y + targetElement.height)
          labelCenter = {
            x: connectWaypointsEnd?.x - 70,
            y: connectWaypointsEnd?.y + 10,
          };
        // 右方
        if (connectWaypointsEnd?.x === targetElement.x + targetElement.width) {
          labelCenter = {
            x: connectWaypointsEnd?.x + 10,
            y: connectWaypointsEnd?.y - 35,
          };
        }
        // 左方
        if (connectWaypointsEnd?.x === targetElement.x) {
          labelCenter = {
            x: connectWaypointsEnd?.x - 140,
            y: connectWaypointsEnd?.y - 35,
          };
        }
      }
    }
    if ((layoutType === 'vertical' && type != 1) || type === 1) {
      if (targetElement?.incoming?.length > 1) {
        labelCenter = {
          x: connectWaypointsStart.x - 70,
          y: sourceElement.y + sourceElement.height + 10,
        };
        // 左右
        if (connectWaypointsStart?.x === sourceElement.x || connectWaypointsStart?.x === sourceElement.x + sourceElement.width) {
          labelCenter = {
            x: connection.waypoints[1].x - 70,
            y: connection.waypoints[2]?.y > connection.waypoints[1]?.y ? connection.waypoints[1].y + 35 : connection.waypoints[1].y - 35,
          };
        }
        // 上方
        if (connectWaypointsStart?.y === sourceElement.y) {
          labelCenter = {
            x: connectWaypointsStart.x - 70,
            y: sourceElement.y - 35,
          };
        }
        if (sourceElement.outgoing.length > 1) {
          labelCenter = defaultLabelCenter;
        }
      } else {
        labelCenter = {
          x: targetElement.x + targetElement.width / 2 - 20,
          y: targetElement.y - 60,
        };
        // 上方
        if (connectWaypointsEnd?.y === targetElement.y)
          labelCenter = {
            x: connectWaypointsEnd?.x - 70,
            y: connectWaypointsEnd?.y - 35,
          };
        // 下方
        if (connectWaypointsEnd?.y === targetElement.y + targetElement.height)
          labelCenter = {
            x: connectWaypointsEnd?.x - 70,
            y: connectWaypointsEnd?.y + 10,
          };
        // 左方
        if (connectWaypointsEnd?.x === targetElement.x)
          labelCenter = {
            x: targetElement.x - 140,
            y: connectWaypointsEnd?.y - 35,
          };
        // 右方
        if (connectWaypointsEnd.x === targetElement?.x + targetElement.width) {
          labelCenter = {
            x: connectWaypointsEnd?.x + 10,
            y: connectWaypointsEnd?.y - 35,
          };
        }
      }
    }
    return labelCenter;
  };
  // label生成位置
  static updateLabelWaypoints: any = (connection, elementRegistry, kingcmaioaData, type = 0) => {
    const targetElement = elementRegistry.get(connection.target?.id);
    const sourceElement = elementRegistry.get(connection.source?.id);
    let labelCenter = getExternalLabelMid(connection);
    if (connection?.label && targetElement && sourceElement)
      labelCenter = this.updateLabelCenter(targetElement, sourceElement, labelCenter, connection, kingcmaioaData.data?.layout?.value, type);
    return labelCenter;
  };
  // 校验连线是否存在条件标签 不存则需要手动添加。
  static verificationConnect = bpmn => {
    const elementRegistry: any = bpmn.get('elementRegistry');
    const modeling = bpmn.get('modeling');
    const moddle = bpmn.get('moddle');
    const connect = elementRegistry.getAll().filter((element: any) => {
      if (is(element, 'bpmn:SequenceFlow') && !element?.businessObject?.conditionExpression && element.type != 'label') return element;
      return false;
    });
    if (connect?.length > 0) {
      connect.forEach(sequenceFlow => {
        const conditionExpression = moddle.create('bpmn:FormalExpression', {
          body: '${' + `${sequenceFlow.id}` + '}',
        });
        modeling.updateProperties(sequenceFlow, {
          conditionExpression,
        });
        if (sequenceFlow.label?.x) {
          const label = elementRegistry.get(sequenceFlow.label.id);
          label.x = sequenceFlow.label.x;
          label.y = sequenceFlow.label.y;
          modeling.updateProperties(label, {});
        }
      });
    }
  };
}
