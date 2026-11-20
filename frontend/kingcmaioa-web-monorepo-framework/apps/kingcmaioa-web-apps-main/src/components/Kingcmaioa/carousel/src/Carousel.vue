<script lang="ts" setup>
import { computed, onMounted, ref, watch } from 'vue';

import { LeftCircleOutlined, RightCircleOutlined } from '@ant-design/icons-vue';
import { Carousel as ACarousel } from 'ant-design-vue';
import { cloneDeep } from 'lodash-es';

import { getDatasetRes } from '#/api/systemData/dataset';
import webLink from '#/components/VisualPortal/Portal/Link/index.vue';
import { $t } from '#/locales';
import { getAuthMediaUrl } from '#/utils/kingcmaioa';

import { carouselProps } from './props';

defineOptions({ inheritAttrs: false, name: 'KingcmaioaCarousel' });

const props = defineProps(carouselProps);
const list = ref<any[]>([]);

const getDotPosition = computed(() => {
  if (props.direction == 'horizontal') return props.indicatorPosition == 'topLeft' ? 'top' : 'bottom';
  return props.indicatorPosition == 'topLeft' ? 'left' : 'right';
});

watch(
  () => props.imgList,
  () => {
    initData();
  },
);

async function initData() {
  const imgList: any[] = cloneDeep(props.imgList);
  for (const ele of imgList) {
    if (ele.textI18nCode) ele.text = $t(ele.textI18nCode, ele.text);
    if (ele.dataType == 1) ele.imageUrl = getAuthMediaUrl(ele.imageUrl);
    if (ele.dataType == 3) {
      const res = await getDatasetRes(ele.propsApi);
      ele.imageUrl = Array.isArray(res.data?.list) ? res.data.list : [];
    }
  }
  list.value = imgList;
}

onMounted(() => initData());
</script>

<template>
  <div class="kingcmaioa-carousel" :style="{ height: `${Number(height) ? Number(height) : 200}px` }">
    <ACarousel
      :autoplay-speed="interval || 3000"
      :autoplay="autoplay"
      :dot-position="getDotPosition"
      :dots="indicatorPosition !== 'none'"
      :arrows="arrow !== 'never'"
      :class="{ 'carousel-arrows-hover': arrow == 'hover' }">
      <template #prevArrow>
        <div class="custom-slick-arrow !left-[10px] z-[1]">
          <LeftCircleOutlined />
        </div>
      </template>
      <template #nextArrow>
        <div class="custom-slick-arrow !right-[10px]">
          <RightCircleOutlined />
        </div>
      </template>
      <web-link
        class="web-link"
        :link-type="item.linkType"
        :url-address="item.urlAddress"
        :link-target="item.linkTarget"
        :type="item.type"
        :property-json="item.propertyJson"
        :disabled="disabled"
        v-for="(item, index) in list"
        :key="index">
        <img :style="{ objectFit: imageFillStyle } as any" :src="item.imageUrl" />
        <div
          class="bottom-text"
          v-if="item.text"
          :title="item.text"
          :style="{
            padding: indicatorPosition == 'bottomRight' && direction == 'horizontal' ? '0 10px 15px' : '',
          }">
          {{ item.text }}
        </div>
      </web-link>
    </ACarousel>
  </div>
</template>
<style lang="scss" scoped>
.kingcmaioa-carousel {
  :deep(.ant-carousel) {
    height: 100%;
  }

  :deep(.slick-slider) {
    height: 100% !important;

    .slick-list,
    .slick-track {
      height: 100% !important;
    }

    .slick-slide {
      height: 100% !important;

      > div {
        height: 100% !important;
      }
    }

    ul {
      margin-bottom: unset;
    }
  }

  :deep(.slick-arrow.custom-slick-arrow) {
    z-index: 1;
    width: 25px;
    height: 25px;
    font-size: 25px;
    color: #fff;
    background-color: rgb(31 45 61 / 11%);
    border-radius: 50%;
    opacity: 0.3;
  }

  :deep(.custom-slick-arrow::before) {
    display: none;
  }

  :deep(.custom-slick-arrow:hover) {
    opacity: 0.5;
  }

  .carousel-arrows-hover {
    :deep(.slick-arrow.custom-slick-arrow) {
      display: none !important;
    }

    &:hover {
      :deep(.slick-arrow.custom-slick-arrow) {
        display: block !important;
      }
    }
  }

  .web-link {
    position: relative;
  }

  .web-link,
  img {
    width: 100%;
    height: 100%;
  }

  .bottom-text {
    position: absolute;
    bottom: 0;
    box-sizing: content-box;
    width: calc(100% - 20px);
    height: 30px;
    padding: 0 10px;
    overflow: hidden;
    text-overflow: ellipsis;
    font-size: 14px;
    line-height: 30px;
    color: #fff;
    text-align: center;
    white-space: nowrap;
    background: rgb(48 49 51 / 60%);
  }
}
</style>
