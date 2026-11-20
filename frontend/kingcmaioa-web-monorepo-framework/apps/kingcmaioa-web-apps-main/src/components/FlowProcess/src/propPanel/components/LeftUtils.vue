<script lang="ts" setup>
import {
  bpmnAssignment,
  bpmnCrossTable,
  bpmnDecisionCondition,
  bpmnEnd,
  bpmnMultiCompute,
  bpmnRating,
  bpmnRules,
  bpmnStart,
  changeTypeByDecisionShape,
  typeAssignment,
  typeCrossTable,
  typeDecisionCondition,
  typeEnd,
  typeMultiCompute,
  typeRating,
  typeRules,
  typeStart,
} from '@kingcmaioa/bpmn/config';

const props = defineProps(['bpmn', 'flowState', 'isPreview', 'type']);

const list = [
  {
    label: '输入输出',
    list: [
      {
        label: '开始节点',
        icon: 'icon-ym icon-ym icon-ym-flow-node-start',
        type: bpmnStart,
        option: {
          wnType: typeStart,
          wnName: '开始节点',
        },
      },
      {
        label: '结束节点',
        icon: 'icon-ym icon-ym-flow-node-end',
        type: bpmnEnd,
        option: {
          wnType: typeEnd,
          wnName: '结束节点',
        },
      },
    ],
  },
  {
    label: '数据处理',
    list: [
      {
        label: '条件分支',
        icon: 'icon-ym icon-ym-flow-node-condition1',
        type: bpmnDecisionCondition,
        option: {
          wnType: typeDecisionCondition,
          wnName: '条件分支',
        },
      },
      {
        label: '规则集',
        icon: 'icon-ym icon-ym-flow-node-ruleset',
        type: bpmnRules,
        option: {
          wnType: typeRules,
          wnName: '规则集',
        },
      },
      {
        label: '赋值节点',
        icon: 'icon-ym icon-ym-flow-node-decision-flow',
        type: bpmnAssignment,
        option: {
          wnType: typeAssignment,
          wnName: '赋值节点',
        },
      },
      {
        label: '多元计算',
        icon: 'icon-ym icon-ym-flow-node-calculate',
        type: bpmnMultiCompute,
        option: {
          wnType: typeMultiCompute,
          wnName: '赋值节点',
        },
      },
      {
        label: '简单评分卡',
        icon: 'icon-ym icon-ym-generator-rate',
        type: bpmnRating,
        option: {
          wnType: typeRating,
          wnName: '简单评分卡',
        },
      },
      // {
      //   label: '复杂评分卡',
      //   icon: 'icon-ym icon-ym-flow-node-complexRating',
      //   type: bpmnComplexRating,
      //   option: {
      //     wnType: typeComplexRating,
      //     wnName: '复杂评分卡',
      //   },
      // },
      // {
      //   label: '决策流',
      //   icon: 'icon-ym icon-ym-flow-node-external',
      // },
      // {
      //   label: '决策表',
      //   icon: 'ym-custom ym-custom-table-large',
      // },
      {
        label: '交叉决策表',
        icon: 'icon-ym icon-ym-flow-node-cross-decision-table',
        type: bpmnCrossTable,
        option: {
          wnType: typeCrossTable,
          wnName: '交叉决策表',
        },
      },
      // {
      //   label: '决策树',
      //   icon: 'ym-custom ym-custom-file-tree',
      // },
    ],
  },
];

function handleSelect(event: any, type: any, options: any = {}) {
  event.preventDefault();
  if (changeTypeByDecisionShape[type]) type = 'bpmn:UserTask';
  const bpmnFactory = props.bpmn.get('bpmnFactory');
  const businessObject = bpmnFactory.create(type);
  const ElementFactory = props.bpmn.get('elementFactory');
  const create = props.bpmn.get('create');
  const shape = ElementFactory.createShape(Object.assign({ type, businessObject }, options));
  create.start(event, shape);
}

function onMouseDown(e: MouseEvent, item) {
  // 阻止 click 生成
  e.preventDefault();
  const startX = e.clientX;
  const startY = e.clientY;
  let dragged = false;
  const moveThreshold = 5; // 判定为拖拽的最小移动距离（px）
  const onMouseMove = (ev: MouseEvent) => {
    const dx = Math.abs(ev.clientX - startX);
    const dy = Math.abs(ev.clientY - startY);
    if (!dragged && (dx > moveThreshold || dy > moveThreshold)) {
      dragged = true;
      // 只有拖拽才触发
      handleSelect(ev, item.type, {
        ...item.option,
        shapeType: 'mouseDown',
      });
      cleanup();
    }
  };
  const onMouseUp = () => {
    cleanup();
  };
  const cleanup = () => {
    document.removeEventListener('mousemove', onMouseMove);
    document.removeEventListener('mouseup', onMouseUp);
  };
  document.addEventListener('mousemove', onMouseMove);
  document.addEventListener('mouseup', onMouseUp);
}
</script>
<template>
  <div class="left-utils">
    <div class="left-utils-item" v-for="(data, index) in list" :key="index">
      <div class="title">{{ data.label }}</div>
      <a-button v-for="item in data.list" :key="item" class="utils-list-item" @mousedown="onMouseDown($event, item)">
        <i :class="item.icon"></i>
        <div class="label">{{ item.label }}</div>
        <div></div>
      </a-button>
    </div>
  </div>
</template>

<style lang="scss">
.left-utils {
  position: relative;
  display: flex;
  flex-flow: column;
  background: var(--component-background);
  border-radius: 8px;

  .left-utils-item {
    padding: 12px;

    .title {
      margin-bottom: 12px;
      font-size: 14px;
      font-weight: bold;
    }
  }

  .utils-list-item {
    display: flex;
    align-items: center;
    width: 140px;
    height: 34px;
    margin-bottom: 8px;
    cursor: move;
    border: 1px dashed var(--border-color-base);
    border-radius: 6px;

    & > i {
      line-height: 30px;
    }

    .label {
      margin-left: 6px;
    }
  }
}
</style>
