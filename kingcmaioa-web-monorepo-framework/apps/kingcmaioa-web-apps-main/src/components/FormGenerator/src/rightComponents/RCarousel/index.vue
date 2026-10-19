<script lang="ts" setup>
import { computed, inject } from 'vue';

import { useModal } from '@kingcmaioa/ui/modal';

import { arrowList, directionList, fillStyleList, indicatorPositionList } from '#/components/VisualPortal/Design/helper/dataMap';

import CarouselModal from './CarouselModal.vue';

defineOptions({ inheritAttrs: false });

const props = defineProps(['activeData']);
const [registerCarousel, { openModal: openCarouselModal }] = useModal();
const getShowType: (() => string | undefined) | undefined = inject('getShowType');

const showType = computed(() => (getShowType as () => string | undefined)());

function openCarousel() {
  openCarouselModal(true, { imgList: props.activeData.imgList });
}
function onCarouselChange(data: any) {
  props.activeData.imgList = data;
}
</script>
<template>
  <a-form-item label="高度">
    <kingcmaioa-input-number v-model:value="activeData.height" placeholder="请输入" :min="50" :max="1000" addon-after="px" />
  </a-form-item>
  <a-form-item label="轮播图方向" v-show="showType == 'pc'">
    <kingcmaioa-radio v-model:value="activeData.direction" :options="directionList" option-type="button" button-style="solid" />
  </a-form-item>
  <a-form-item label="自动轮播">
    <a-switch v-model:checked="activeData.autoplay" />
  </a-form-item>
  <a-form-item label="轮播间隔">
    <kingcmaioa-input-number v-model:value="activeData.interval" placeholder="请输入" :min="500" :max="500000" addon-after="ms" />
  </a-form-item>
  <a-form-item label="指示点显示">
    <kingcmaioa-radio
      v-model:value="activeData.indicatorPosition"
      :options="indicatorPositionList"
      option-type="button"
      button-style="solid"
      :field-names="{ label: activeData.direction == 'horizontal' ? 'label' : 'title' }" />
  </a-form-item>
  <template v-if="showType == 'pc'">
    <a-form-item label="箭头显示" v-if="activeData.direction == 'horizontal'">
      <kingcmaioa-radio v-model:value="activeData.arrow" :options="arrowList" option-type="button" button-style="solid" />
    </a-form-item>
  </template>
  <a-form-item label="选项">
    <a-button @click="openCarousel">设置</a-button>
  </a-form-item>
  <a-form-item label="填充方式">
    <kingcmaioa-select v-model:value="activeData.imageFillStyle" :options="fillStyleList" show-search />
  </a-form-item>
  <CarouselModal @register="registerCarousel" @change="onCarouselChange" />
</template>
