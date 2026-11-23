<script lang="ts" setup>
import { inject } from 'vue';

import { ScrollContainer } from '@kingcmaioa/ui';

import emptyImage from '#/assets/images/portal/dashboardNodata.png';

import Parser from '../../Design/components/Parser.vue';
import { noNeedMaskList } from '../../Design/helper/dataMap';

defineProps({
  layout: { type: Array as PropType<any[]>, default: () => [] },
  mask: { type: Boolean, default: false },
  detailed: { type: Boolean, default: false },
  enabledLock: { type: Number, default: 1 },
  portalId: { type: String, default: '' },
});
const emit = defineEmits(['register', 'layoutUpdatedEvent']);
const emitter: any = inject('emitter');
function movedEvent() {
  emit('layoutUpdatedEvent');
}
function resizedEvent(i, item) {
  emitter.emit(`eChart${i}`);
  const loop = (data) => {
    if (data.children && item.children.length) {
      data.children.map((ele) => {
        if (ele.kingcmaioaKey) emitter.emit(`eChart${ele.i}`);
        if (ele.children && ele.children.length) loop(ele);
        return ele;
      });
    }
  };
  loop(item);
  movedEvent();
}
</script>
<template>
  <ScrollContainer class="layout-area kingcmaioa-basic-portal !p-0">
    <template v-if="layout.length">
      <grid-layout :layout="layout" :row-height="40">
        <grid-item
          v-for="item in layout"
          :x="item.x"
          :y="item.y"
          :w="item.w"
          :h="item.h"
          :i="item.i"
          :key="item.i"
          :max-h="item.maxH"
          :min-h="item.minH"
          :min-w="item.minW"
          :max-w="item.maxW"
          @resized="resizedEvent(item.i, item)"
          @moved="movedEvent"
          :static="!!enabledLock">
          <Parser :item="item" :portal-id="portalId" :detailed="true" />
          <div class="mask" v-if="mask && !noNeedMaskList.includes(item.kingcmaioaKey)"></div>
        </grid-item>
      </grid-layout>
    </template>
    <div class="portal-layout-nodata" v-else>
      <kingcmaioa-empty :image="emptyImage" />
    </div>
  </ScrollContainer>
</template>
<style lang="scss" scoped>
.layout-area {
  height: 100%;
  min-height: 0;

  :deep(.ant-card) {
    width: 100%;
    height: 100%;

    .el-card__body {
      padding: 0;
    }
  }
}
</style>
