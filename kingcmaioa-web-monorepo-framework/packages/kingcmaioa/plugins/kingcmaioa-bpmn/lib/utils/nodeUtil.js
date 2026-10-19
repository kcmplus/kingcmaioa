import { getExternalLabelMid } from 'bpmn-js/lib/util/LabelUtil';
import { is } from 'bpmn-js/lib/util/ModelUtil';
import { changeTypeByDecisionShape, hasGatewayType, typeConfig } from '../config';
import { bpmnInclusive, bpmnIncoming, bpmnOutgoing, bpmnSequenceFlow, typeAddData, typeAssignment, typeComplexRating, typeCrossTable, typeDecision, typeDecisionCondition, typeDecisionEnd, typeDecisionStart, typeDelData, typeEnd, typeEventTrigger, typeFree, typeGetData, typeInclusion, typeInterface, typeLaunchFlow, typeMessage, typeMultiCompute, typeNoticeTrigger, typeOutside, typeProcessing, typeRating, typeRules, typeSchedule, typeStart, typeSubFlow, typeTask, typeTimeTrigger, typeTrigger, typeUpdateData, typeWebhookTrigger, } from '../config/variableName';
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
export class NodeUtils {
    static autoCreateGateWay(xml, elementRegistry, kingcmaioaData) {
        const parser = new DOMParser();
        const xmlDoc = parser.parseFromString(xml, 'text/xml');
        const process = xmlDoc.querySelector('#Process_1');
        const plane = xmlDoc.querySelector('#BPMNPlane_1');
        const divideList = [];
        const confluenceList = [];
        const allList = elementRegistry.getAll() || [];
        allList.map((item) => {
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
        if (divideList?.length) {
            divideList.map((item) => {
                const targetElement = xmlDoc.querySelector(`#${item.key}`);
                if (targetElement) {
                    const targeChildren = targetElement.children;
                    const outgoingList = [];
                    const incomingList = [];
                    for (const targeChild of targeChildren) {
                        if (targeChild.nodeName === bpmnOutgoing) {
                            outgoingList.push(targeChild);
                        }
                        else {
                            incomingList.push(targeChild);
                        }
                    }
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
                    const childElement = xmlDoc.createElement(bpmnIncoming);
                    const textNode = xmlDoc.createTextNode(flowId);
                    childElement.append(textNode);
                    gatewayElement.append(childElement);
                    if (outgoingList?.length) {
                        const set = new Set();
                        outgoingList.map((item) => {
                            const outgoingId = item.textContent;
                            const outgoingItemElementId = `#${outgoingId}`;
                            const outgoingItemElement = xmlDoc.querySelector(outgoingItemElementId);
                            outgoingItemElement.setAttribute('sourceRef', gatewayId);
                            allList.map((itemElement) => {
                                if (itemElement.id === outgoingId)
                                    set.add(itemElement.source?.id);
                                return item;
                            });
                            gatewayElement.append(item);
                            return item;
                        });
                        set.forEach((item) => {
                            const element = xmlDoc.getElementById(item);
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
            confluenceList.forEach((item) => {
                const targetElement = xmlDoc.querySelector(`#${item.key}`);
                if (targetElement) {
                    const targeChildren = targetElement.children;
                    const outgoingList = [];
                    const incomingList = [];
                    for (const targeChild of targeChildren) {
                        if (targeChild.nodeName === bpmnOutgoing) {
                            outgoingList.push(targeChild);
                        }
                        else {
                            incomingList.push(targeChild);
                        }
                    }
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
                    const childElement = xmlDoc.createElement(bpmnOutgoing);
                    const textNode = xmlDoc.createTextNode(flowId);
                    childElement.append(textNode);
                    gatewayElement.append(childElement);
                    if (incomingList && incomingList.length) {
                        const set = new Set();
                        incomingList.forEach((item) => {
                            const incomingId = item.textContent;
                            const incomingItemElementId = `#${incomingId}`;
                            const incomingItemElement = xmlDoc.querySelector(incomingItemElementId);
                            incomingItemElement.setAttribute('targetRef', gatewayId);
                            allList.forEach((itemElement) => {
                                if (itemElement.id === incomingId)
                                    set.add(itemElement.target?.id);
                            });
                            gatewayElement.append(item);
                        });
                        set.forEach((item) => {
                            const element = xmlDoc.getElementById(item);
                            const childElement = xmlDoc.createElement(bpmnIncoming);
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
    static autoDelGateWay(flowXml, type, nodeMap, isPreview) {
        const parser = new DOMParser();
        const xmlDoc = parser.parseFromString(decodeURIComponent(flowXml), 'text/xml');
        const oldXmlDoc = parser.parseFromString(decodeURIComponent(flowXml), 'text/xml');
        if (type != 1) {
            const process = xmlDoc.querySelector('#Process_1');
            const plane = xmlDoc.querySelector('#BPMNPlane_1');
            const gatewayList = NodeUtils.getAllGateway(xmlDoc);
            gatewayList.forEach((item) => {
                const incoming = item.getElementsByTagName(bpmnIncoming) || [];
                const outgoing = item.getElementsByTagName(bpmnOutgoing) || [];
                const sourceElement = [];
                const targetElement = [];
                for (const element of incoming) {
                    const flowId = `#${element.innerText || element.textContent}`;
                    const connectElement = xmlDoc.querySelector(flowId);
                    const sourceElementId = connectElement.getAttribute('sourceRef');
                    sourceElement.push(xmlDoc.querySelector(`#${sourceElementId}`));
                }
                for (const element of outgoing) {
                    const flowId = `#${element.innerText || element.textContent}`;
                    const connectElement = xmlDoc.querySelector(flowId);
                    const targetElementId = connectElement.getAttribute('targetRef');
                    targetElement.push(xmlDoc.querySelector(`#${targetElementId}`));
                }
                if (sourceElement.length > 1 && targetElement.length === 1) {
                    const targetElementId = targetElement[0]?.id;
                    const incomingList = NodeUtils.getIncomingConnectByElement(targetElement[0]) || [];
                    incomingList.forEach((targetComingChildren) => {
                        targetComingChildren.remove();
                    });
                    const list = [];
                    for (const element of incoming) {
                        const flowId = element.innerText || element.textContent;
                        const connectElement = xmlDoc.querySelector(`#${flowId}`);
                        const connectElementDi = xmlDoc.querySelector(`#${flowId}_di`);
                        const connectWaypoint = connectElementDi?.getElementsByTagName('di:waypoint');
                        connectElement.setAttribute('targetRef', targetElementId);
                        list.push(element);
                        const id = item.getAttribute('id');
                        if (id.includes('_isSimple')) {
                            const outGoingId = outgoing[0].innerText || outgoing[0].textContent;
                            const outGoingDi = xmlDoc.querySelector(`#${outGoingId}_di`);
                            const test = new Set();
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
                    list.forEach((item) => {
                        targetElement[0]?.append(item);
                    });
                    item.remove();
                    const flowId = outgoing[0].innerText || outgoing[0].textContent;
                    const connectElement = xmlDoc.querySelector(`#${flowId}`);
                    const connectElementDi = xmlDoc.querySelector(`#${flowId}_di`);
                    const itemDi = xmlDoc.querySelector(`#${item.getAttribute('id')}_di`);
                    connectElement.remove();
                    connectElementDi && plane.removeChild(connectElementDi);
                    itemDi && plane.removeChild(itemDi);
                }
                if (sourceElement.length === 1 && targetElement.length > 1) {
                    const sourceElementId = sourceElement[0].id;
                    const outgoingList = NodeUtils.getOutgoingConnectByElement(sourceElement[0]) || [];
                    outgoingList.forEach((sourceElementChildren) => {
                        sourceElementChildren.remove();
                    });
                    const list = [];
                    for (const element of outgoing) {
                        const flowId = element.innerText || element.textContent;
                        const incomingId = incoming[0].innerText || incoming[0].textContent;
                        const connectElement = xmlDoc.querySelector(`#${flowId}`);
                        connectElement.setAttribute('sourceRef', sourceElementId);
                        list.push(element);
                        const id = item.getAttribute('id');
                        if (id.includes('_isSimple')) {
                            const itemDi = xmlDoc.querySelector(`#${flowId}_di`);
                            const itemDiWaypoint = itemDi.getElementsByTagName('di:waypoint');
                            const incomingDi = xmlDoc.querySelector(`#${incomingId}_di`);
                            const waypoint = incomingDi.getElementsByTagName('di:waypoint');
                            const newWayList = [];
                            for (let i = 0; i < waypoint.length; i++) {
                                newWayList.push({
                                    x: waypoint[i].getAttribute('x'),
                                    y: i === waypoint.length - 1
                                        ? String(Number(waypoint[i].getAttribute('y')) + typeConfig[bpmnInclusive].renderer.attr.height / 2)
                                        : waypoint[i].getAttribute('y'),
                                });
                            }
                            for (let i = 0; i < itemDiWaypoint.length; i++) {
                                i != 0 && newWayList.push({ x: itemDiWaypoint[i].getAttribute('x'), y: itemDiWaypoint[i].getAttribute('y') });
                            }
                            for (let i = 0; i < newWayList.length; i++) {
                                if (itemDiWaypoint[i]) {
                                    itemDiWaypoint[i].setAttribute('x', newWayList[i].x);
                                    itemDiWaypoint[i].setAttribute('y', newWayList[i].y);
                                }
                                else {
                                    const newWaypoint = xmlDoc.createElementNS('http://www.omg.org/spec/DD/20100524/DI', 'di:waypoint');
                                    newWaypoint.setAttribute('x', newWayList[i].x);
                                    newWaypoint.setAttribute('y', newWayList[i].y);
                                    itemDi.append(newWaypoint);
                                }
                            }
                        }
                    }
                    list.forEach((item) => {
                        sourceElement[0].append(item);
                    });
                    item.remove();
                    const flowId = incoming[0].innerText || incoming[0].textContent;
                    const connectElement = xmlDoc.querySelector(`#${flowId}`);
                    const connectElementDi = xmlDoc.querySelector(`#${flowId}_di`);
                    const itemDi = xmlDoc.querySelector(`#${item.getAttribute('id')}_di`);
                    connectElement.remove();
                    connectElementDi && plane.removeChild(connectElementDi);
                    itemDi && plane.removeChild(itemDi);
                }
            });
            if (isPreview) {
                const list = process.getElementsByTagName('bpmn2:sequenceFlow');
                const newList = [];
                for (const element of list) {
                    const sourceRef = element.getAttribute('sourceRef');
                    const targetRef = element.getAttribute('targetRef');
                    if (nodeMap &&
                        nodeMap.has(sourceRef) &&
                        nodeMap.has(targetRef) &&
                        nodeMap.get(sourceRef)?.type === '0' &&
                        (nodeMap.get(targetRef)?.type === '0' || nodeMap.get(targetRef)?.type === '1')) {
                        newList.push(element);
                    }
                }
                newList.forEach((node) => {
                    node.remove();
                    process.append(node);
                });
            }
        }
        return xmlDoc;
    }
    static createGateway(xmlDoc, type) {
        if (type === 'inclusion' || type === 'choose')
            return xmlDoc.createElement('bpmn2:inclusiveGateway');
        if (type === 'parallel')
            return xmlDoc.createElement('bpmn2:parallelGateway');
        if (type === 'exclusive')
            return xmlDoc.createElement('bpmn2:exclusiveGateway');
    }
    static gatewayTypeSettings = (bpmn, node) => {
        const elementRegistry = bpmn.get('elementRegistry');
        const allElement = elementRegistry.getAll();
        const kingcmaioaData = bpmn.get('kingcmaioaData');
        allElement.forEach((element) => {
            if (hasGatewayType.has(element.wnType)) {
                const sourceElement = element.incoming[0]?.source;
                kingcmaioaData.setValue(sourceElement.id, { divideRule: element.wnType });
                if (sourceElement.wmType != typeOutside && node[sourceElement.id])
                    node[sourceElement.id].divideRule = element.wnType;
            }
            else if (element.wnType != typeTrigger) {
                const sourceElement = element.incoming[0]?.source;
                if (sourceElement?.id && !hasGatewayType.has(sourceElement.wnType) && node[sourceElement.id]) {
                    kingcmaioaData.setValue(sourceElement.id, { divideRule: typeInclusion });
                    node[sourceElement.id].divideRule = typeInclusion;
                }
            }
        });
        return node;
    };
    static getAllGateway(xmlDoc) {
        const gateWayList = [];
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
    static getConditionsContent(conditions, matchLogic) {
        let content = '';
        for (let i = 0; i < conditions.length; i++) {
            const e = conditions[i];
            content += conditions.length == 1 ? '' : `${i == 0 ? '' : ` ${matchLogic === 'and' ? '并且' : '或者'} `}( `;
            for (let j = 0; j < e.groups.length; j++) {
                const groups = e.groups[j];
                const logic = j == 0 ? '' : ` ${e.logic === 'and' ? '并且' : '或者'} `;
                const text = ` ${groups.fullName || ''} ${symbolOptions.find(o => o.id === groups.symbol)?.fullName || ''}${groups.fieldLabel ? groups.fieldLabel : groups.fieldValue || groups.fieldValue === 0 ? groups.fieldValue : ''} `;
                content += logic + text;
            }
            content += conditions.length == 1 ? '' : ' )';
        }
        return content;
    }
    static getEndlessLoop = (bpmn) => {
        const elementRegistry = bpmn.get('elementRegistry');
        const elements = elementRegistry.getAll();
        const graph = {};
        const edgeMap = {};
        elements.forEach(element => {
            if (element.type === 'bpmn:SequenceFlow') {
                const sourceId = element.source.id;
                const targetId = element.target.id;
                const edgeId = element.id;
                if (!graph[sourceId])
                    graph[sourceId] = [];
                graph[sourceId].push(targetId);
                if (!edgeMap[sourceId])
                    edgeMap[sourceId] = [];
                edgeMap[sourceId].push({ targetId, edgeId });
            }
        });
        function findAllCycles(graph, edgeMap) {
            const visited = new Set();
            const stack = [];
            const stackSet = new Set();
            const cycles = [];
            function visit(node, startNode) {
                if (stackSet.has(node)) {
                    const pathEdges = [];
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
                    if (isCycle)
                        cycles.push(pathEdges[pathEdges.length - 1]);
                    return;
                }
                if (visited.has(node))
                    return;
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
    static getGatewayWaypoints = (test, outGoingDi, outgoing, xmlDoc, connectWaypoint) => {
        let newList = [];
        const id = outGoingDi.getAttribute('bpmnElement');
        const gateway = xmlDoc.querySelector(`#${id}`);
        const itemDi = xmlDoc.querySelector(`#${id}_di`);
        const itemDiWaypoint = itemDi.getElementsByTagName('di:waypoint');
        for (const element of itemDiWaypoint) {
            newList.push({
                x: element.getAttribute('x'),
                y: element.getAttribute('y'),
            });
        }
        const childrenElementId = gateway.getAttribute('targetRef');
        const childrenElement = xmlDoc.querySelector(`#${childrenElementId}`);
        if (childrenElementId.includes('Gateway_')) {
            const childrenOutGoingList = childrenElement.getElementsByTagName(bpmnOutgoing);
            const childrenOutGoingId = outgoing[0].innerText || outgoing[0].textContent;
            const childrenOutGoingDi = xmlDoc.querySelector(`#${childrenOutGoingId}_di`);
            const childrenList = this.getGatewayWaypoints(test, childrenOutGoingDi, childrenOutGoingList, xmlDoc);
            if (test.has(id)) {
                newList.pop();
            }
            else {
                test.add(id);
            }
            newList = [...newList, ...childrenList];
        }
        else if (connectWaypoint?.length > 0) {
            for (let i = 0; i < connectWaypoint.length - 1; i++) {
                newList.unshift({
                    x: connectWaypoint[i].getAttribute('x'),
                    y: connectWaypoint[i].getAttribute('y'),
                });
            }
        }
        return newList;
    };
    static getIncomingConnectByElement(element) {
        const list = [];
        const incomingElements = element?.getElementsByTagName(bpmnIncoming);
        for (let i = 0; i < incomingElements?.length; i++) {
            list.push(incomingElements[i]);
        }
        return list;
    }
    static getLastElementList(element, allElements) {
        const lastList = [];
        if (element && element.incoming && element.incoming.length) {
            element.incoming.forEach((item) => {
                return allElements.forEach((last) => {
                    if (last.outgoing && last.outgoing.length) {
                        const nextElement = last.outgoing.find((outgoing) => {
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
    static getNewLabelWaypoints = (connection, elementRegistry, kingcmaioaData, type = 0) => {
        const targetElement = elementRegistry.get(connection.target.id);
        const sourceElement = elementRegistry.get(connection.source.id);
        let labelCenter = getExternalLabelMid(connection);
        labelCenter = this.updateLabelCenter(targetElement, sourceElement, labelCenter, connection, kingcmaioaData.data?.layout?.value, type);
        return labelCenter;
    };
    static getNextElementList = (element, allElements) => {
        const lastList = [];
        if (element && element.outgoing && element.outgoing.length) {
            element.outgoing.forEach((item) => {
                const list = allElements.forEach((last) => {
                    if (last.incoming && last.incoming.length) {
                        const nextElement = last.incoming.find((incoming) => {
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
    static getOutgoingConnectByElement(element) {
        const list = [];
        const outgoingElements = element?.getElementsByTagName(bpmnOutgoing);
        for (let i = 0; i < outgoingElements?.length; i++) {
            list.push(outgoingElements[i]);
        }
        return list;
    }
    static getPreNodeList(element) {
        const preList = [];
        if (!element || !element.incoming || !element.incoming.length)
            return preList;
        for (let i = 0; i < element.incoming.length; i++) {
            const item = element.incoming[i];
            preList.push(item.source);
        }
        return preList;
    }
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
            }
            else {
                labelCenter = {
                    x: targetElement.x - 140,
                    y: targetElement.y + targetElement.height / 2 - 35,
                };
                if (connectWaypointsEnd?.y === targetElement.y)
                    labelCenter = {
                        x: connectWaypointsEnd?.x - 70,
                        y: connectWaypointsEnd?.y - 35,
                    };
                if (connectWaypointsEnd?.y === targetElement.y + targetElement.height)
                    labelCenter = {
                        x: connectWaypointsEnd?.x - 70,
                        y: connectWaypointsEnd?.y + 10,
                    };
                if (connectWaypointsEnd?.x === targetElement.x + targetElement.width) {
                    labelCenter = {
                        x: connectWaypointsEnd?.x + 10,
                        y: connectWaypointsEnd?.y - 35,
                    };
                }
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
                if (connectWaypointsStart?.x === sourceElement.x || connectWaypointsStart?.x === sourceElement.x + sourceElement.width) {
                    labelCenter = {
                        x: connection.waypoints[1].x - 70,
                        y: connection.waypoints[2]?.y > connection.waypoints[1]?.y ? connection.waypoints[1].y + 35 : connection.waypoints[1].y - 35,
                    };
                }
                if (connectWaypointsStart?.y === sourceElement.y) {
                    labelCenter = {
                        x: connectWaypointsStart.x - 70,
                        y: sourceElement.y - 35,
                    };
                }
                if (sourceElement.outgoing.length > 1) {
                    labelCenter = defaultLabelCenter;
                }
            }
            else {
                labelCenter = {
                    x: targetElement.x + targetElement.width / 2 - 20,
                    y: targetElement.y - 60,
                };
                if (connectWaypointsEnd?.y === targetElement.y)
                    labelCenter = {
                        x: connectWaypointsEnd?.x - 70,
                        y: connectWaypointsEnd?.y - 35,
                    };
                if (connectWaypointsEnd?.y === targetElement.y + targetElement.height)
                    labelCenter = {
                        x: connectWaypointsEnd?.x - 70,
                        y: connectWaypointsEnd?.y + 10,
                    };
                if (connectWaypointsEnd?.x === targetElement.x)
                    labelCenter = {
                        x: targetElement.x - 140,
                        y: connectWaypointsEnd?.y - 35,
                    };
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
    static updateLabelWaypoints = (connection, elementRegistry, kingcmaioaData, type = 0) => {
        const targetElement = elementRegistry.get(connection.target?.id);
        const sourceElement = elementRegistry.get(connection.source?.id);
        let labelCenter = getExternalLabelMid(connection);
        if (connection?.label && targetElement && sourceElement)
            labelCenter = this.updateLabelCenter(targetElement, sourceElement, labelCenter, connection, kingcmaioaData.data?.layout?.value, type);
        return labelCenter;
    };
    static verificationConnect = bpmn => {
        const elementRegistry = bpmn.get('elementRegistry');
        const modeling = bpmn.get('modeling');
        const moddle = bpmn.get('moddle');
        const connect = elementRegistry.getAll().filter((element) => {
            if (is(element, 'bpmn:SequenceFlow') && !element?.businessObject?.conditionExpression && element.type != 'label')
                return element;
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
