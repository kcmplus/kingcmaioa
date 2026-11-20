import ElementFactory from 'bpmn-js/lib/features/modeling/ElementFactory';

import { bpmnInclusive, typeConfluence } from '../config/variableName';
import YmDefaultSize from './shapeSize';

class YmElementFactory extends ElementFactory {
  create(elementType: any, attrs: any): any {
    if (attrs.type === `${bpmnInclusive}_confluence`) {
      attrs.type = bpmnInclusive;
      attrs.businessObject.wnType = typeConfluence;
    }
    return super.create(elementType, attrs);
  }

  createBpmnElement(elementType: any, attrs: any) {
    return super.createElement(elementType, attrs);
  }

  createParticipantShape(attrs: any) {
    return super.createParticipantShape(attrs);
  }

  getDefaultSize(element: any, di: any) {
    return YmDefaultSize(element, di);
  }
}

YmElementFactory.$inject = ['bpmnFactory', 'moddle', 'translate'];

export default YmElementFactory;
