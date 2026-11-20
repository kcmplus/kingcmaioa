import { changeTypeByDecisionShape, changeTypeByTaskShape, hasGatewayType, typeConfig } from '../config';
import { DEFAULT_CONNECT, DEFAULT_DISTANCE } from '../config/constants';
import { bpmnStart, bpmnTask, typeConfluence, typeDecisionStart, typeTrigger } from '../config/variableName';
import { NodeUtils } from './nodeUtil';
export class BPMNTreeBuilder {
    _allElement;
    _connectMap;
    constructor(allElement) {
        this._allElement = allElement;
        this._connectMap = new Map();
    }
    bpmnTraverseTreeBFS(root, callback, type) {
        const queue = [root];
        const AUTO_HEIGHT = 150;
        while (queue.length > 0) {
            const current = queue.shift();
            if (current) {
                if (current.id != root.id) {
                    const parentData = current.parentData;
                    let n = 0;
                    if (parentData) {
                        for (let i = 0; i < parentData.children.length; i++) {
                            if (parentData.children[i].id === current.id)
                                break;
                            type === 'horizontal' ? (n += parentData.children[i].virtualHeight || 208) : (n += parentData.children[i].virtualWidth || 320);
                        }
                    }
                    const parentX = parentData.offset ? parentData.offset.x : parentData.x;
                    const parentY = parentData.offset ? parentData.offset.y : parentData.y;
                    if (type === 'horizontal') {
                        const minY = parentY - parentData.virtualHeight / 2;
                        let currentVirtualHeight = current.virtualHeight / 2;
                        if (parentData.virtualHeight > current.virtualHeight && parentData.children?.length === 1)
                            currentVirtualHeight = parentData.virtualHeight / 2;
                        const offset = {
                            x: parentX + AUTO_HEIGHT + current.width,
                            y: minY + n + currentVirtualHeight + (parentData.height - current.height) / 2,
                        };
                        const level = current.level;
                        current.offset = offset;
                        current.level = level;
                    }
                    else {
                        const minX = parentX - parentData.virtualWidth / 2;
                        let currentVirtualWidth = current.virtualWidth / 2;
                        if (parentData.virtualWidth > current.virtualWidth && parentData.children?.length === 1)
                            currentVirtualWidth = parentData.virtualWidth / 2;
                        const offset = {
                            x: minX + n + currentVirtualWidth + (parentData.width - current.width) / 2,
                            y: parentY + AUTO_HEIGHT + current.height,
                        };
                        const level = current.level;
                        current.offset = offset;
                        current.level = level;
                    }
                }
                callback(current);
                const level = current?.level ?? 0;
                current.children = current.children.map((children) => {
                    return { ...children, parentData: { ...current }, level: level + 1 };
                });
                queue.push(...current.children);
            }
        }
    }
    calculateVirtualHeight(root, elementRegistry) {
        const stack = [];
        stack.push({ node: root, totalHeight: 0 });
        const parentChildMapping = new Map();
        while (stack.length > 0) {
            const current = stack[stack.length - 1];
            const { node, totalHeight } = current;
            if (node.children.length === 0) {
                node.virtualHeight = 118;
                stack.pop();
                this.updateParent(stack, node.virtualHeight, 'vertical');
                continue;
            }
            const children = node.children;
            let unprocessedChildren = parentChildMapping.get(node);
            if (!unprocessedChildren) {
                unprocessedChildren = [...children];
                parentChildMapping.set(node, unprocessedChildren);
            }
            if (unprocessedChildren.length > 0) {
                const child = unprocessedChildren.pop();
                stack.push({ node: child, totalHeight: 0 });
            }
            else {
                let finalHeight = totalHeight;
                const hasMergeChild = children.some(child => child.wnType === typeConfluence);
                finalHeight = hasMergeChild
                    ? 208
                    : children.reduce((sum, child) => {
                        let virtualHeight = child.virtualHeight ?? 0;
                        if (child.isGateway)
                            virtualHeight = 208;
                        return sum + virtualHeight;
                    }, 0);
                if (hasGatewayType.has(node.parentData?.wnType)) {
                    const elements = new Map();
                    let number = 0;
                    function getChildrenMaxHeight(targetElement) {
                        elements.set(targetElement.id, targetElement.virtualHeight);
                        if (number < targetElement.virtualHeight && targetElement.wnType != typeConfluence)
                            number = targetElement.virtualHeight;
                        if (targetElement.id !== `${node.parentData?.id}_confluence`)
                            findPath(targetElement, false);
                    }
                    function findPath(currentElement, isRoot, id) {
                        currentElement?.children.forEach(targetElement => {
                            if (isRoot) {
                                if (targetElement.id === id)
                                    getChildrenMaxHeight(targetElement);
                            }
                            else
                                getChildrenMaxHeight(targetElement);
                        });
                    }
                    findPath(node.parentData, true, node.id);
                    finalHeight = number;
                }
                if (elementRegistry) {
                    const currentElement = elementRegistry.get(node.id);
                    if (currentElement.incoming?.length > 1)
                        node.isGateway = true;
                }
                node.virtualHeight = finalHeight;
                stack.pop();
                this.updateParent(stack, finalHeight, 'vertical');
            }
        }
        return root.virtualHeight;
    }
    calculateVirtualWidth(root, elementRegistry) {
        const stack = [];
        stack.push({ node: root, totalWidth: 0 });
        const parentChildMapping = new Map();
        while (stack.length > 0) {
            const current = stack[stack.length - 1];
            const { node, totalWidth } = current;
            if (node.children.length === 0) {
                node.virtualWidth = 320;
                stack.pop();
                this.updateParent(stack, node.virtualWidth, 'horizontal');
                continue;
            }
            const children = node.children;
            let unprocessedChildren = parentChildMapping.get(node);
            if (!unprocessedChildren) {
                unprocessedChildren = [...children];
                parentChildMapping.set(node, unprocessedChildren);
            }
            if (unprocessedChildren.length > 0) {
                const child = unprocessedChildren.pop();
                stack.push({ node: child, totalWidth: 0 });
            }
            else {
                let finalWidth = totalWidth;
                const hasMergeChild = children.some(child => child.wnType === typeConfluence);
                const hasTrigger = children.some(child => child.wnType === typeTrigger);
                if (hasMergeChild && !hasTrigger)
                    finalWidth = 320;
                else {
                    const newElement = elementRegistry?.get(node.id);
                    finalWidth = children.reduce((sum, child) => {
                        let virtualWidth = child.virtualWidth ?? 0;
                        if (child.isGateway)
                            virtualWidth = 320;
                        return sum + virtualWidth;
                    }, 0);
                    const hasTrigger = newElement.outgoing?.some(o => o.target.wnType === typeTrigger);
                    const isNotTriggerChildren = children?.some(o => o.wnType != typeTrigger);
                    if (hasTrigger && !isNotTriggerChildren)
                        finalWidth += 320;
                }
                if (hasGatewayType.has(node.parentData?.wnType) && !hasTrigger) {
                    const elements = new Map();
                    let number = 0;
                    function getChildrenMaxWidth(targetElement) {
                        elements.set(targetElement.id, targetElement.virtualWidth);
                        if (number < targetElement.virtualWidth && targetElement.wnType != typeConfluence)
                            number = targetElement.virtualWidth;
                        if (targetElement.id !== `${node.parentData?.id}_confluence`)
                            findPath(targetElement, false);
                    }
                    function findPath(currentElement, isRoot, id) {
                        currentElement?.children.forEach(targetElement => {
                            if (isRoot) {
                                if (targetElement.id === id)
                                    getChildrenMaxWidth(targetElement);
                            }
                            else
                                getChildrenMaxWidth(targetElement);
                        });
                    }
                    findPath(node.parentData, true, node.id);
                    finalWidth = number;
                }
                if (elementRegistry) {
                    const currentElement = elementRegistry.get(node.id);
                    if (currentElement.incoming?.length > 1)
                        node.isGateway = true;
                }
                node.virtualWidth = finalWidth;
                stack.pop();
                this.updateParent(stack, finalWidth, 'horizontal');
            }
        }
        return root.virtualWidth;
    }
    constructTree(treeType) {
        const startNode = this.findStartElement(this._allElement);
        if (!startNode)
            throw new Error('开始节点未找到');
        const rootNode = {
            id: startNode.id,
            name: startNode.businessObject.name,
            type: startNode.type,
            wnType: startNode.wnType,
            children: [],
            virtualWidth: 320,
            virtualHeight: DEFAULT_DISTANCE,
            level: 0,
            x: startNode.x,
            y: startNode.y,
            width: startNode.width,
            height: startNode.height,
        };
        const connections = {};
        const newConnectsMap = new Map();
        for (const key in this._allElement) {
            const element = this._allElement[key];
            if (element.incoming?.length > 1) {
                const connectMap = new Map();
                element.incoming.forEach((item) => {
                    if (!connectMap.has(item.id)) {
                        const connectId = item.id;
                        const parentELement = item.source;
                        if (parentELement.outgoing?.length > 1) {
                            parentELement.outgoing.forEach((connect) => {
                                if (!connectMap.has(connect.id)) {
                                    connectMap.set(connectId, parentELement.outgoing.length || 0);
                                }
                            });
                        }
                    }
                });
                if (treeType != 1) {
                    if (connectMap.size > 0 && connectMap.size === element.incoming?.length) {
                        let minKey = null;
                        let minValue = Infinity;
                        for (const [key, value] of connectMap) {
                            if (value < minValue) {
                                minValue = value;
                                minKey = key;
                            }
                        }
                        if (minKey !== null) {
                            connectMap.delete(minKey);
                        }
                    }
                    connectMap.forEach((value, key) => {
                        newConnectsMap.set(key, value);
                    });
                }
            }
        }
        for (const key in this._allElement) {
            const element = this._allElement[key];
            if (element.type === 'bpmn:SequenceFlow' && !newConnectsMap.has(element.id)) {
                const sourceId = element.source.id;
                const targetId = element.target.id;
                if (!connections[sourceId])
                    connections[sourceId] = [];
                const targetElement = element.target;
                const childNode = {
                    id: targetId,
                    name: targetElement.name,
                    type: targetElement.type,
                    wnType: targetElement.wnType,
                    children: [],
                    virtualWidth: 320,
                    virtualHeight: DEFAULT_DISTANCE,
                    x: targetElement.x,
                    y: targetElement.y,
                    width: targetElement.width,
                    height: targetElement.height,
                };
                if (!connections[sourceId].some(child => child.id === childNode.id))
                    connections[sourceId].push(childNode);
            }
        }
        const queue = [rootNode];
        const processedNodes = new Map();
        while (queue.length > 0) {
            const current = queue.shift();
            if (current && connections[current.id]) {
                connections[current.id].forEach(child => {
                    child.parentData = current;
                    if (processedNodes.has(child.id)) {
                        this.addUniqueChild(current, processedNodes.get(child.id));
                    }
                    else {
                        this.addUniqueChild(current, child);
                        queue.push(child);
                        processedNodes.set(child.id, child);
                    }
                });
            }
        }
        this._connectMap = newConnectsMap;
        return rootNode;
    }
    findNodeById(root, id) {
        if (root.id === id)
            return root;
        for (const child of root.children) {
            const foundNode = this.findNodeById(child, id);
            if (foundNode)
                return foundNode;
        }
        return undefined;
    }
    findStartElement(obj) {
        for (const key in obj) {
            if (Object.hasOwn(obj, key)) {
                const item = obj[key];
                if (item.type === bpmnStart)
                    return item;
            }
        }
        return null;
    }
    findUniqueElementsBetween(currentElement, targetElement, visitedElements = new Set()) {
        visitedElements.add(currentElement);
        if (currentElement === targetElement) {
            return visitedElements;
        }
        const outgoingConnections = this.getOutgoingConnections(currentElement);
        outgoingConnections.forEach(connection => {
            const nextElement = connection.target;
            if (!visitedElements.has(nextElement)) {
                this.findUniqueElementsBetween(nextElement, targetElement, visitedElements);
            }
        });
        return visitedElements;
    }
    formatCanvas(visited, modeling, elementRegistry) {
        const obj = visited.reduce((acc, item) => {
            const x = item.offset?.x - item.x || 0;
            if (!acc[x])
                acc[x] = [];
            acc[x].push(elementRegistry.get(item.id));
            return acc;
        }, {});
        for (const key in obj) {
            if (Object.hasOwn(obj, key)) {
                const list = obj[key];
                modeling.moveElements(list, { x: Number(key), y: 0 });
            }
        }
    }
    formatCanvasHorizontal(visited, modeling, elementRegistry) {
        const obj = visited.reduce((acc, item) => {
            const y = item.offset?.y - item.y || 0;
            if (!acc[y])
                acc[y] = [];
            acc[y].push(elementRegistry.get(item.id));
            return acc;
        }, {});
        for (const key in obj)
            Object.hasOwn(obj, key) && modeling.moveElements(obj[key], { x: 0, y: Number(key) });
    }
    getElementsByGateway(gateway) {
        const elementsMap = new Map();
        const allElements = this._allElement;
        function getList(list) {
            list.forEach((element) => {
                if (element.id === `${gateway.id}_confluence`)
                    return;
                if (!elementsMap.has(element.id)) {
                    elementsMap.set(element.id, element);
                    const childrenList = NodeUtils.getNextElementList(element, allElements);
                    getList(childrenList);
                }
            });
        }
        const list = NodeUtils.getNextElementList(gateway, allElements);
        getList(list);
        return [...elementsMap.values()];
    }
    getGroupElementById(groupId, bpmn) {
        const groupList = [];
        const groupShape = bpmn.get('elementRegistry').get(groupId);
        if (groupShape) {
            bpmn.get('elementRegistry').forEach(element => {
                if (element.businessObject.$attrs?.customGroupId === groupId || element.id === groupId)
                    groupList.push(element);
            });
        }
        return groupList;
    }
    getOutgoingConnections(element) {
        return element.outgoing || [];
    }
    getParentOffsetById(data, id) {
        if (data.parentData) {
            if (data.parentData.id === id) {
                const offset = {
                    x: data.parentData.offset.x + data.parentData.width / 2,
                    y: data.parentData.offset.y,
                };
                return offset;
            }
            return this.getParentOffsetById(data.parentData, id);
        }
    }
    handleCollisionsByLevel(list, type) {
        const MIN_SPACE_X = 120;
        const MIN_SPACE_Y = 30;
        const grouped = groupByLevel(list);
        grouped.forEach(group => {
            collisionFun(group);
        });
        function collisionFun(elements) {
            let y = elements[elements.length - 1].offset ? elements[elements.length - 1].offset.y : elements[elements.length - 1].y;
            let x = elements[elements.length - 1].offset ? elements[elements.length - 1].offset.x : elements[elements.length - 1].x;
            for (let i = 0; i < elements.length; i++) {
                for (let j = i + 1; j < elements.length; j++) {
                    const rect1 = elements[i];
                    const rect2 = elements[j];
                    if (isColliding(rect1, rect2, type)) {
                        if (type === 'horizontal') {
                            y = y + rect2.height + MIN_SPACE_Y;
                            rect2.offset.y = y;
                        }
                        else {
                            x = x + rect2.width + MIN_SPACE_X;
                            rect2.offset.x = x;
                        }
                    }
                }
            }
        }
        function groupByLevel(list) {
            list.sort((a, b) => a.level - b.level);
            const grouped = [];
            let currentLevel = null;
            let currentGroup = [];
            list.forEach(item => {
                if (item.level === currentLevel) {
                    currentGroup.push(item);
                }
                else {
                    if (currentGroup.length > 0) {
                        grouped.push(currentGroup);
                    }
                    currentGroup = [item];
                    currentLevel = item.level;
                }
            });
            if (currentGroup.length > 0) {
                currentGroup.sort((a, b) => {
                    if (type === 'horizontal') {
                        const aY = a.offset ? a.offset.y : a.y;
                        const bY = b.offset ? b.offset.y : b.y;
                        return aY - bY;
                    }
                    else {
                        const aX = a.offset ? a.offset.x : a.x;
                        const bX = b.offset ? b.offset.x : b.x;
                        return aX - bX;
                    }
                });
                grouped.push(currentGroup);
            }
            return grouped;
        }
        function isColliding(element1, element2, type) {
            if (type === 'horizontal') {
                const element1Y = element1.offset ? element1.offset.y : element1.y;
                const element2Y = element2.offset ? element2.offset.y : element2.y;
                return element1Y < element2Y + element2.height + MIN_SPACE_Y && element1Y + element1.height + MIN_SPACE_Y > element2Y;
            }
            if (type === 'vertical') {
                const element1X = element1.offset ? element1.offset.x : element1.x;
                const element2X = element2.offset ? element2.offset.x : element2.x;
                return element1X < element2X + element2.width + MIN_SPACE_X && element1X + element1.width + MIN_SPACE_X > element2X;
            }
        }
    }
    isGateway(element) {
        const gatewayTypes = ['bpmn:ExclusiveGateway', 'bpmn:ParallelGateway', 'bpmn:InclusiveGateway', 'bpmn:EventBasedGateway'];
        if (element.wnType === typeConfluence)
            return false;
        return gatewayTypes.includes(element.type);
    }
    isWithinThresholdDel(target, source, threshold) {
        const gatewayY = target.y;
        const sourceElementY = source.y;
        if (target.wnType === typeConfluence && target.incoming?.length > 1) {
            let y = -Infinity;
            target.incoming.forEach((item) => {
                if (item?.source?.y > y)
                    y = item.source.y;
            });
            return gatewayY - y <= threshold;
        }
        return gatewayY - sourceElementY < threshold && gatewayY > sourceElementY;
    }
    moveConnectedElements(connection, height) {
        const stack = [];
        const processedElements = new Set();
        stack.push(connection);
        while (stack.length > 0) {
            const currentConnection = stack.pop();
            const target = currentConnection.target;
            if (!target)
                continue;
            if (processedElements.has(target))
                continue;
            if (this.isWithinThresholdDel(target, currentConnection.source, height))
                continue;
            processedElements.add(target);
            const outgoingConnections = target.outgoing || [];
            for (const outgoingConnection of outgoingConnections) {
                stack.push(outgoingConnection);
            }
        }
        return [...processedElements];
    }
    onComputerMaxElementH(bpmn, current, gatewayElement, groupList, _delElement, _isGateway, processedElements, threshold) {
        const elementRegistry = bpmn.get('elementRegistry');
        const confluenceElement = elementRegistry.get(current.id);
        const treeBuilder = new BPMNTreeBuilder(elementRegistry.getAll());
        const list = [];
        let groupH = 0;
        const uniqueElementsSet = treeBuilder.findUniqueElementsBetween(gatewayElement, confluenceElement);
        let maxElement = null;
        let maxValue = -Infinity;
        uniqueElementsSet.forEach((element) => {
            let y = element?.y;
            if (processedElements?.has(element.id))
                y += threshold;
            if (element?.wnType === typeConfluence && maxElement?.wnType != typeConfluence)
                y = y + 220;
            if (y > maxValue && current.id != element.id) {
                maxValue = y;
                maxElement = element;
            }
        });
        if (maxValue <= current.y - 220) {
            list.push(current);
            const taskHeight = typeConfig?.[bpmnTask]?.renderer?.attr?.height;
            groupH = current.y - (maxValue + DEFAULT_DISTANCE + taskHeight);
        }
        else if (maxElement.wnType === current.wnType && current.wnType === typeConfluence) {
            list.push(current);
        }
        if (groupList?.length && current.y > maxValue) {
            list.push(current);
        }
        return { list, h: groupH };
    }
    resizeGroupShape(shapes, bpmn) {
        const elementRegistry = bpmn.get('elementRegistry');
        const modeling = bpmn.get('modeling');
        const groupSet = new Set();
        shapes.length > 0 &&
            shapes.forEach((shape) => {
                if (changeTypeByTaskShape[shape.wnType] || [typeDecisionStart, typeTrigger].includes(shape.wnType) || changeTypeByDecisionShape[shape.wnType]) {
                    groupSet.add(shape.businessObject.$attrs.customGroupId);
                }
            });
        for (const groupId of groupSet) {
            let maxX = -Infinity;
            let maxY = -Infinity;
            let minX = Infinity;
            let minY = Infinity;
            const groupShape = elementRegistry.get(groupId);
            if (groupShape) {
                bpmn.get('elementRegistry').forEach(element => {
                    if (element.businessObject.$attrs.customGroupId === groupId) {
                        minX = Math.min(minX, element.x);
                        minY = Math.min(minY, element.y);
                        maxX = Math.max(maxX, element.x + element.width);
                        maxY = Math.max(maxY, element.y + element.height);
                    }
                });
                modeling.resizeShape(groupShape, {
                    x: minX - 25,
                    y: minY - 15,
                    width: maxX - minX + 50,
                    height: maxY - minY + 30,
                });
            }
        }
    }
    traverseTreeBFS(root, callback) {
        const queue = [root];
        const processedNodes = new Set();
        const AUTO_HEIGHT = 150;
        while (queue.length > 0) {
            const current = queue.shift();
            if (current && !processedNodes.has(current.id)) {
                processedNodes.add(current.id);
                if (current.id != root.id) {
                    const parentData = current.parentData;
                    let n = 0;
                    if (parentData) {
                        for (let i = 0; i < parentData.children.length; i++) {
                            if (parentData.children[i].id === current.id)
                                break;
                            if (parentData.children[i].wnType === typeConfluence) {
                                parentData.children[i].virtualWidth = 320;
                            }
                            n += parentData.children[i].virtualWidth;
                        }
                    }
                    const parentX = parentData.offset ? parentData.offset.x : parentData.x;
                    const parentY = parentData.offset ? parentData.offset.y : parentData.y;
                    let minX = parentX - parentData.virtualWidth / 2;
                    let currentVirtualWidth = current.virtualWidth / 2;
                    if (current.children && parentData.virtualWidth > current.virtualWidth && parentData.children?.length === 1)
                        currentVirtualWidth = parentData.virtualWidth / 2;
                    if (parentData.children?.length === 1 && !parentData.children.some(o => o.wnType != typeTrigger)) {
                        minX = parentX - (parentData.virtualWidth + 320) / 2;
                    }
                    const isTrigger = parentData.children.every(s => s.wnType === typeTrigger);
                    if (isTrigger) {
                        n += 320;
                    }
                    let offset = {
                        x: minX + currentVirtualWidth - (current.width - parentData.width) / 2 + n,
                        y: parentY + AUTO_HEIGHT + current.height,
                    };
                    if (current.id.includes('_confluence')) {
                        const id = current.id.replace('_confluence', '');
                        const gatewayOffset = this.getParentOffsetById(current, id);
                        offset = {
                            x: gatewayOffset.x,
                            y: parentY + AUTO_HEIGHT + current.height,
                        };
                    }
                    current.offset = offset;
                }
                callback(current);
                current.children = current.children.map((children) => {
                    return { ...children, parentData: { ...current } };
                });
                queue.push(...current.children);
            }
        }
    }
    updateConnectionWaypoints(connect, modeling, type) {
        const source = connect.source;
        const target = connect.target;
        let newWaypoints = [];
        if (type === 'vertical') {
            if (source.x < target.x) {
                newWaypoints = [
                    { x: source.x + source.width / 2, y: source.y + source.height },
                    { x: source.x + source.width / 2, y: target.y - 60 },
                    { x: target.x + target.width / 2, y: target.y - 60 },
                    { x: target.x + target.width / 2, y: target.y },
                ];
            }
            else if (source.x > target.x) {
                newWaypoints = [
                    { x: source.x + source.width / 2, y: source.y + source.height },
                    { x: source.x + source.width / 2, y: target.y - 60 },
                    { x: target.x + target.width / 2, y: target.y - 60 },
                    { x: target.x + target.width / 2, y: target.y },
                ];
            }
            else {
                newWaypoints = [
                    { x: source.x + source.width / 2, y: source.y + source.height },
                    { x: target.x + target.width / 2, y: target.y },
                ];
            }
        }
        else {
            if (source.y < target.y) {
                newWaypoints = [
                    { x: source.x + source.width, y: source.y + source.height / 2 },
                    { x: target.x - DEFAULT_CONNECT / 2, y: source.y + source.height / 2 },
                    { x: target.x - DEFAULT_CONNECT / 2, y: target.y + target.height / 2 },
                    { x: target.x, y: target.y + target.height / 2 },
                ];
            }
            else if (source.y > target.y) {
                newWaypoints = [
                    { x: source.x + source.width, y: source.y + source.height / 2 },
                    { x: target.x - DEFAULT_CONNECT / 2, y: source.y + source.height / 2 },
                    { x: target.x - DEFAULT_CONNECT / 2, y: target.y + target.height / 2 },
                    { x: target.x, y: target.y + target.height / 2 },
                ];
            }
            else {
                newWaypoints = [
                    { x: source.x + source.width, y: source.y + source.height / 2 },
                    { x: target.x, y: target.y + target.height / 2 },
                ];
            }
        }
        modeling.updateWaypoints(connect, newWaypoints);
    }
    addUniqueChild(parent, child) {
        if (!parent.children.some(c => c.id === child.id))
            parent.children.push(child);
    }
    updateParent(stack, number, type) {
        if (stack.length > 0) {
            const parent = stack[stack.length - 1];
            type === 'horizontal' ? (parent.totalWidth += number) : (parent.totalHeight += number);
        }
    }
}
