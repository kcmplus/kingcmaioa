export interface TreeNode {
    children: TreeNode[];
    height: number;
    id: string;
    isGateway?: boolean;
    level?: number;
    name: string;
    offset?: any;
    parentData?: any;
    subTree?: TreeNode;
    type: string;
    virtualHeight: number;
    virtualWidth: number;
    width: number;
    wnType: string;
    x: number;
    y: number;
}
type direction = 'horizontal' | 'vertical';
export declare class BPMNTreeBuilder {
    _allElement: any;
    _connectMap: any;
    constructor(allElement: any);
    bpmnTraverseTreeBFS(root: TreeNode, callback: (node: TreeNode) => void, type: direction): void;
    calculateVirtualHeight(root: TreeNode, elementRegistry?: any): number;
    calculateVirtualWidth(root: TreeNode, elementRegistry: any): number;
    constructTree(treeType?: number): TreeNode;
    findNodeById(root: TreeNode, id: string): TreeNode | undefined;
    findStartElement(obj: any): any;
    findUniqueElementsBetween(currentElement: any, targetElement: any, visitedElements?: Set<unknown>): Set<unknown>;
    formatCanvas(visited: any, modeling: any, elementRegistry: any): void;
    formatCanvasHorizontal(visited: any, modeling: any, elementRegistry: any): void;
    getElementsByGateway(gateway: any): any[];
    getGroupElementById(groupId: string, bpmn: any): any;
    getOutgoingConnections(element: any): any;
    getParentOffsetById(data: any, id: string): any;
    handleCollisionsByLevel(list: any[], type: direction): void;
    isGateway(element: any): boolean;
    isWithinThresholdDel(target: any, source: any, threshold: any): boolean;
    moveConnectedElements(connection: any, height?: any): unknown[];
    onComputerMaxElementH(bpmn: any, current: any, gatewayElement: any, groupList: any, _delElement: any, _isGateway: any, processedElements?: any, threshold?: any): {
        list: any;
        h: number;
    };
    resizeGroupShape(shapes: any[], bpmn: any): void;
    traverseTreeBFS(root: TreeNode, callback: (node: TreeNode) => void): void;
    updateConnectionWaypoints(connect: any, modeling: any, type: direction): void;
    private addUniqueChild;
    private updateParent;
}
export {};
