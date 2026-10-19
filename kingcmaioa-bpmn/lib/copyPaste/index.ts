import { isLabel } from 'bpmn-js/lib/util/LabelUtil';
import { getBusinessObject, getDi, is } from 'bpmn-js/lib/util/ModelUtil';
import { forEach, isArray, isUndefined, omit, reduce } from 'min-dash';

import { buildBitUUID } from '../utils/uuidUtil';

function copyProperties(source: any, target: any, properties: any) {
  if (!isArray(properties)) properties = [properties];
  forEach(properties, (property: any) => {
    if (!isUndefined(source[property])) target[property] = source[property];
  });
}
const LOW_PRIORITY = 750;
/**
 * BPMN-specific copy & paste.
 *
 * @param {BpmnFactory} bpmnFactory
 * @param {EventBus} eventBus
 * @param {ModdleCopy} moddleCopy
 */
export default function BpmnCopyPaste(bpmnFactory: any, eventBus: any, moddleCopy: any) {
  function copy(bo: any, clone?: any) {
    const targetBo = bpmnFactory.create(bo.$type);
    const newBo = moddleCopy.copyElement(bo, targetBo, null, clone);
    newBo.id = `${newBo.id.split('_')[0]}_${buildBitUUID()}`;
    return newBo;
  }
  eventBus.on('copyPaste.copyElement', LOW_PRIORITY, (context: any) => {
    const element = context.element;
    const businessObject = getBusinessObject(element);
    const descriptor = context.descriptor;
    if (isLabel(element)) return descriptor;
    descriptor.customGroupId = businessObject.$attrs?.customGroupId || null;
    const businessObjectCopy = (descriptor.businessObject = copy(businessObject, true));
    const diCopy = (descriptor.di = copy(getDi(element), true));
    diCopy.bpmnElement = businessObjectCopy;
    copyProperties(businessObjectCopy, descriptor, 'name');
    copyProperties(diCopy, descriptor, 'isExpanded');
    descriptor.wnType = element?.wnType || null;
    if (businessObject.default) {
      descriptor.default = businessObject.default.id;
    }
  });
  const referencesKey = '-bpmn-js-refs';
  function getReferences(cache: any) {
    return (cache[referencesKey] = cache[referencesKey] || {});
  }
  function setReferences(cache: any, references: any) {
    cache[referencesKey] = references;
  }
  function resolveReferences(descriptor: any, cache: any, references: any) {
    const businessObject = getBusinessObject(descriptor);
    if (descriptor.default) {
      references[descriptor.default] = {
        element: businessObject,
        property: 'default',
      };
    }
    if (descriptor.host) getBusinessObject(descriptor).attachedToRef = getBusinessObject(cache[descriptor.host]);
    return omit(
      references,
      reduce(
        references,
        (array: any, reference: any, key: any) => {
          const element = reference.element;
          const property = reference.property;
          if (key === descriptor.id) {
            element.set(property, businessObject);
            array.push(descriptor.id);
          }
          return array;
        },
        [],
      ),
    );
  }
  eventBus.on('copyPaste.pasteElement', (context: any) => {
    const { element } = context;
    if (!element?.businessObject) return;
    const descriptor = context.descriptor;
    let businessObject = descriptor.businessObject;
    const cache = context.cache;
    let di = descriptor.di;
    if (isLabel(descriptor)) {
      descriptor.businessObject = getBusinessObject(cache[descriptor.labelTarget]);
      descriptor.di = getDi(cache[descriptor.labelTarget]);
      return;
    }
    businessObject = descriptor.businessObject = copy(businessObject);
    descriptor?.customGroupId && (businessObject.$attrs.customGroupId = descriptor.customGroupId);
    di = descriptor.di = copy(di);
    di.bpmnElement = businessObject;
    copyProperties(descriptor, businessObject, ['isExpanded', 'name', 'wnType']); // 添加自定义的wnType
    descriptor.type = businessObject.$type;
  });
  eventBus.on('copyPaste.copyElement', LOW_PRIORITY, (context: any) => {
    const descriptor = context.descriptor;
    const element = context.element;
    if (!is(element, 'bpmn:Participant')) return;
    const participantBo = getBusinessObject(element);
    if (participantBo.processRef) descriptor.processRef = copy(participantBo.processRef, true);
  });
  eventBus.on('copyPaste.pasteElement', (context: any) => {
    const descriptor = context.descriptor;
    const processRef = descriptor.processRef;
    if (processRef) descriptor.processRef = copy(processRef);
  });
  eventBus.on('copyPaste.pasteElement', LOW_PRIORITY, (context: any) => {
    const cache = context.cache;
    const descriptor = context.descriptor;
    setReferences(cache, resolveReferences(descriptor, cache, getReferences(cache)));
  });
}
BpmnCopyPaste.$inject = ['bpmnFactory', 'eventBus', 'moddleCopy'];
