import { changeTypeByTaskShape } from '../config';
import { typeTask, typeTrigger } from '../config/variableName';
export class BpmnLintError {
    element;
    message;
    constructor(element, message) {
        this.element = element;
        this.message = message;
    }
}
class BpmnLintBase {
    error;
    registry;
    root;
    constructor(registry, root) {
        this.registry = registry;
        this.root = root;
    }
    getError() {
        return this.error;
    }
}
let kingcmaioaProps;
class FormValidator extends BpmnLintBase {
    constructor(registry, root, props) {
        super(registry, root);
        kingcmaioaProps = props;
    }
    validate() {
        const errorList = [];
        const allElements = this.root.children;
        if (allElements && allElements.length > 0) {
            const newElementData = allElements.reduce((classified, element) => {
                const elementType = (element.type === 'bpmn:InclusiveGateway' ? element.wnGatewayType : element.type)?.replace('bpmn:', '')?.toLowerCase();
                if (!classified[elementType])
                    classified[elementType] = [];
                classified[elementType].push(element);
                return classified;
            }, {});
            if (newElementData) {
                if (!(Object.hasOwn(newElementData, 'startevent') && Object.hasOwn(newElementData, 'endevent') && Object.hasOwn(newElementData, 'usertask'))) {
                    this.error = new BpmnLintError(null, '确保画布上至少包含【开始-审批-结束】节点');
                    return false;
                }
                if (newElementData.startevent) {
                    if (newElementData.startevent.length > 1) {
                        this.error = new BpmnLintError(null, '画布上只能存在一个开始节点');
                        return false;
                    }
                    if (newElementData.startevent[0]) {
                        const outLine = newElementData.startevent[0].outgoing;
                        const inLine = newElementData.startevent[0].incoming;
                        if (inLine && inLine.length > 0) {
                            errorList.push({
                                element: newElementData.startevent[0],
                                error: '开始节点不存在进线，请删除多余线条！',
                            });
                        }
                        if (!outLine) {
                            errorList.push({
                                element: newElementData.startevent[0],
                                error: '开始元素不能单独使用，请于其它元素进行连线使用！',
                            });
                        }
                    }
                }
                if (newElementData.endevent) {
                    if (newElementData.endevent.length > 1) {
                        this.error = new BpmnLintError(null, '画布上只能存在一个结束节点，请删除多余节点元素！');
                        return false;
                    }
                    if (newElementData.endevent[0]) {
                        const outLine = newElementData.endevent[0].outgoing;
                        const inLine = newElementData.endevent[0].incoming;
                        if (outLine && outLine.length > 0) {
                            errorList.push({
                                element: newElementData.endevent[0],
                                error: '结束节点不存在出线，请删除多余线条！',
                            });
                        }
                        if (!inLine) {
                            errorList.push({
                                element: newElementData.endevent[0],
                                error: '结束元素不能单独使用，请于其它元素进行连线使用！',
                            });
                        }
                    }
                }
                if ((Object.hasOwn(newElementData, 'confluence') || Object.hasOwn(newElementData, 'divide')) &&
                    !(newElementData.confluence && newElementData.confluence.length && newElementData.divide && newElementData.divide.length)) {
                    this.error = new BpmnLintError(null, '请您检查分流与合流是否成对使用！');
                    return false;
                }
                if (newElementData.usertask) {
                    const userTaskList = newElementData.usertask;
                    userTaskList.forEach((userTaskShape) => {
                        const outLine = userTaskShape.outgoing;
                        const inLine = userTaskShape.incoming;
                        if (!(outLine?.length && inLine?.length)) {
                            if (!changeTypeByTaskShape[userTaskShape?.wnType] || (kingcmaioaProps.type === 2 && changeTypeByTaskShape[userTaskShape?.wnType])) {
                                errorList.push({
                                    element: userTaskShape,
                                    error: '元素不能单独使用，请确保连接至少一个执行节点',
                                });
                            }
                            else if (changeTypeByTaskShape[userTaskShape?.wnType] && !inLine?.length) {
                                errorList.push({
                                    element: userTaskShape,
                                    error: '执行元素不能单独使用，请确保连接到触发节点',
                                });
                            }
                        }
                        if (userTaskShape?.wnType === typeTask &&
                            outLine.every(s => s.target.wnType === typeTrigger))
                            errorList.push({
                                element: userTaskShape,
                                error: '审批元素不能只包含触发节点, 请确保至少有一条出线与其他元素相连接',
                            });
                    });
                }
                if (errorList && errorList.length > 0) {
                    this.error = new BpmnLintError(errorList, errorList[0].error);
                    return false;
                }
            }
        }
        else {
            this.error = new BpmnLintError(null, '画布上不存在元素，至少包含【开始-审批-结束】节点');
            return false;
        }
        return true;
    }
}
export function validate(registry, root, props) {
    const validators = [new FormValidator(registry, root, props)];
    for (const validator of validators) {
        if (!validator.validate()) {
            return validator.getError();
        }
    }
}
