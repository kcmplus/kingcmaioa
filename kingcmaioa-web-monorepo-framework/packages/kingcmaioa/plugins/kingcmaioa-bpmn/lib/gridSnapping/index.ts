import { isObject } from 'min-dash';

import { findFreePosition, generateGetNextPosition, getConnectedDistance } from '../autoPlace/YmAutoPlaceUtil';
import { changeTypeByDecisionShape } from '../config';
import { DEFAULT_CONNECT } from '../config/constants';
import { bpmnStart } from '../config/variableName';
import { is, isAny } from '../utils/modelUtil';

const HIGH_PRIORITY = 2000;
let _type = 0;
function distance(a: any, b: any) {
  return Math.hypot(a.x - b.x, a.y - b.y);
}
/**
 * Convert the given bounds to a { top, left, bottom, right } descriptor.
 *
 * @param {Point|Rect} bounds
 *
 * @return {RectTRBL}
 */
export function asTRBL(bounds: any) {
  return {
    top: bounds.y,
    right: bounds.x + (bounds.width || 0),
    bottom: bounds.y + (bounds.height || 0),
    left: bounds.x,
  };
}
export function getConnectionMid(connection: any) {
  const waypoints = connection.waypoints;
  const parts = waypoints.reduce((parts: any, point: any, index: any) => {
    const lastPoint = waypoints[index - 1];
    if (lastPoint) {
      const lastPart = parts[parts.length - 1];
      const startLength = (lastPart && lastPart.endLength) || 0;
      const length = distance(lastPoint, point);
      parts.push({
        start: lastPoint,
        end: point,
        startLength,
        endLength: startLength + length,
        length,
      });
    }
    return parts;
  }, []);
  const totalLength = parts.reduce((length: any, part: any) => {
    return length + part.length;
  }, 0);
  // find which segement contains middle point
  const midLength = totalLength / 2;
  let i = 0;
  let midSegment = parts[i];
  while (midSegment.endLength < midLength) {
    midSegment = parts[++i];
  }
  // calculate relative position on mid segment
  const segmentProgress = (midLength - midSegment.startLength) / midSegment.length;
  const midPoint = {
    x: midSegment.start.x + (midSegment.end.x - midSegment.start.x) * segmentProgress,
    y: midSegment.start.y + (midSegment.end.y - midSegment.start.y) * segmentProgress,
  };

  return midPoint;
}
export function roundPoint(point: any) {
  return {
    x: Math.round(point.x),
    y: Math.round(point.y),
  };
}
export function getBoundsMid(bounds: any) {
  return roundPoint({
    x: bounds.x + (bounds.width || 0) / 2,
    y: bounds.y + (bounds.height || 0) / 2,
  });
}
export function getMid(element: any) {
  if (element.waypoints) return getConnectionMid(element);
  return getBoundsMid(element);
}
export function getOrientation(rect: any, reference: any, padding: any = 0) {
  if (!isObject(padding)) padding = { x: padding, y: padding };

  const rectOrientation = asTRBL(rect);
  const referenceOrientation = asTRBL(reference);
  const bottom = rectOrientation.top - padding.y >= referenceOrientation.bottom;
  const left = rectOrientation.right + padding.x <= referenceOrientation.left;
  const right = rectOrientation.left - padding.x >= referenceOrientation.right;
  const top = rectOrientation.bottom + padding.y <= referenceOrientation.top;
  const horizontal = left ? 'left' : right ? 'right' : null;
  const vertical = top ? 'top' : bottom ? 'bottom' : null;
  return horizontal && vertical ? `${vertical}-${horizontal}` : horizontal || vertical || 'intersect';
}

function getVerticalDistance(orientation: any, minDistance: any) {
  if (orientation.includes('top')) return -1 * minDistance;
  else if (orientation.includes('bottom')) return minDistance;
  else return 0;
}
/**
 * horizontalDistance 控制距离 计算默认取50 如果有连接过 获取之前的连接距离
 */
export function getFlowNodePosition(source: any, element: any, kingcmaioaData: any) {
  const sourceTrbl = asTRBL(source);
  const sourceMid = getMid(source);
  const layout = kingcmaioaData.data.layout; // horizontal: 横向， vertical：纵向
  const horizontalDistance =
    layout?.value === 'horizontal'
      ? getConnectedDistance(source, {
          filter(connection: any) {
            return is(connection, 'bpmn:SequenceFlow');
          },
        })
      : 120;
  let margin = 30;
  const minDistance = 50;
  let orientation = 'left';
  if (is(source, 'bpmn:BoundaryEvent')) {
    orientation = getOrientation(source, source.host, -25);
    if (orientation.includes('top')) margin *= -1;
  }
  let position: any = {};
  let nextPositionDirection: any = {};

  // 获取排序 横向还是竖向 横向
  if (layout?.value === 'horizontal') {
    const decisionY = _type === 4 && changeTypeByDecisionShape[element.wnType] ? 28 : 0;
    position = {
      x: sourceTrbl.right + DEFAULT_CONNECT + element.width / 2,
      y: sourceMid.y + getVerticalDistance(orientation, minDistance) + decisionY,
    };
    nextPositionDirection = {
      y: {
        margin,
        minDistance,
      },
    };
  } else {
    const decisionX = changeTypeByDecisionShape[element.wnType] || changeTypeByDecisionShape[source.wnType] ? 55 : 0;
    position = {
      x: sourceTrbl.right + getVerticalDistance(orientation, minDistance) + decisionX,
      y: sourceMid.y + (element.height + source.height) / 2 + horizontalDistance,
    };
    nextPositionDirection = {
      x: {
        margin: (source.width - element.width) / 2 + element.width + 20,
        minDistance,
      },
    };
  }
  return findFreePosition(source, element, position, generateGetNextPosition(nextPositionDirection));
}
export function getNewShapePosition(source: any, element: any, kingcmaioaData: any) {
  if (is(element, 'bpmn:TextAnnotation')) return getTextAnnotationPosition(source, element);
  if (isAny(element, ['bpmn:DataObjectReference', 'bpmn:DataStoreReference'])) return getDataElementPosition(source, element);
  if (is(element, 'bpmn:FlowNode')) return getFlowNodePosition(source, element, kingcmaioaData);
}
/**
 * Always put element bottom right of source.
 */
export function getDataElementPosition(source: any, element: any) {
  const sourceTrbl = asTRBL(source);
  const position = {
    x: sourceTrbl.right - 10 + element.width / 2,
    y: sourceTrbl.bottom + 40 + element.width / 2,
  };
  const nextPositionDirection = {
    x: {
      margin: 30,
      minDistance: 30,
    },
  };
  return findFreePosition(source, element, position, generateGetNextPosition(nextPositionDirection));
}
/**
 * Always try to place text annotations top right of source.
 */
export function getTextAnnotationPosition(source: any, element: any) {
  const sourceTrbl = asTRBL(source);
  let position = {
    x: sourceTrbl.right + element.width / 2,
    y: sourceTrbl.top - 50 - element.height / 2,
  };
  if (source.waypoints) {
    position = getMid(source);
    position.x += 100;
    position.y -= 50;
  }
  const nextPositionDirection = {
    y: {
      margin: -30,
      minDistance: 20,
    },
  };
  return findFreePosition(source, element, position, generateGetNextPosition(nextPositionDirection));
}
export default function YmGridSnappingAutoPlaceBehavior(eventBus: any, gridSnapping: any, kingcmaioaData: any, type: any) {
  _type = type;
  eventBus.on('autoPlace', HIGH_PRIORITY, (context: any) => {
    const layout = kingcmaioaData.data.layout; // horizontal: 横向， vertical：纵向
    const shape = context.shape;
    const source = context.source;
    const sourceMid: any = getMid(source);
    let position: any = getNewShapePosition(source, shape, kingcmaioaData);
    ['x', 'y'].forEach((axis: any) => {
      const options: any = {};
      if (position[axis] === sourceMid[axis]) return;
      if (position[axis] > sourceMid[axis]) options.min = position[axis];
      else options.max = position[axis];

      if (is(shape, 'bpmn:TextAnnotation')) {
        options.offset = isHorizontal(axis) ? -shape.width / 2 : -shape.height / 2;
      }
    });
    if (layout?.value === 'vertical') {
      position =
        source.type === bpmnStart
          ? {
              x: position.x + (source.width - shape.width) / 2 + 10,
              y: position.y,
            }
          : {
              x: position.x - 100,
              y: position.y,
            };
    }
    return position;
  });
}

YmGridSnappingAutoPlaceBehavior.$inject = ['eventBus', 'gridSnapping', 'kingcmaioaData', 'config.type'];
function isHorizontal(axis: any) {
  return axis === 'x';
}
