<script lang="ts" setup>
import { getAuthMediaUrl } from '#/utils/kingcmaioa';
import KcgLazyImg from '../../_shared/KcgLazyImg.vue';

import type { HotProduct } from '../helper/types';

defineProps<{ items: HotProduct[]; loading?: boolean }>();
const emit = defineEmits<{ (e: 'click', item: HotProduct): void }>();

function imgSrc(url?: string) {
  if (!url) return '';
  try {
    return getAuthMediaUrl(url, false) || url;
  } catch {
    return url;
  }
}

function money(v?: number) {
  if (v == null || Number.isNaN(Number(v))) return '-';
  return `¥${Number(v).toFixed(2)}`;
}
</script>

<template>
  <a-card class="portal-card" :bordered="false" title="商品图墙（最近上架 / 热门 SKU）">
    <a-spin :spinning="!!loading">
      <div v-if="!items.length" class="empty">暂无商品图片，可先在商品库维护主图</div>
      <div v-else class="wall">
        <div
          v-for="item in items"
          :key="item.id"
          class="wall-item"
          @click="emit('click', item)">
          <div class="wall-item__cover">
            <KcgLazyImg v-if="imgSrc(item.image)" :src="imgSrc(item.image)" :alt="item.name || ''" />
            <div v-else class="wall-item__placeholder">暂无图</div>
          </div>
          <div class="wall-item__body">
            <div class="wall-item__name" :title="item.name">{{ item.name || '-' }}</div>
            <div class="wall-item__meta">
              <span>{{ item.skuCode || '-' }}</span>
              <b>{{ money(item.salePrice) }}</b>
            </div>
          </div>
        </div>
      </div>
    </a-spin>
  </a-card>
</template>

<style scoped lang="scss">
.portal-card {
  border-radius: 10px;
  box-shadow: 0 2px 8px rgba(47, 43, 61, 0.05);
  margin-bottom: 12px;
  :deep(.ant-card-head-title) {
    font-size: 15px;
    font-weight: 600;
    padding: 10px 0;
  }
}

.empty {
  text-align: center;
  color: #a8aaae;
  padding: 28px 0;
  font-size: 13px;
}

.wall {
  display: grid;
  grid-template-columns: repeat(6, minmax(0, 1fr));
  gap: 10px;

  @media (max-width: 1200px) {
    grid-template-columns: repeat(4, minmax(0, 1fr));
  }
  @media (max-width: 768px) {
    grid-template-columns: repeat(2, minmax(0, 1fr));
  }
}

.wall-item {
  background: #f8f7fa;
  border-radius: 10px;
  overflow: hidden;
  cursor: pointer;
  transition: transform 0.15s ease, box-shadow 0.15s ease;

  &:hover {
    transform: translateY(-2px);
    box-shadow: 0 8px 18px rgba(115, 103, 240, 0.14);
    background: #fff;
  }
}

.wall-item__cover {
  aspect-ratio: 1 / 1;
  background: #eceaf5;
  display: flex;
  align-items: center;
  justify-content: center;

  img {
    width: 100%;
    height: 100%;
    object-fit: cover;
  }
}

.wall-item__placeholder {
  color: #a8aaae;
  font-size: 12px;
}

.wall-item__body {
  padding: 8px 10px 10px;
}

.wall-item__name {
  font-size: 13px;
  color: #2f2b3d;
  font-weight: 600;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.wall-item__meta {
  margin-top: 4px;
  display: flex;
  justify-content: space-between;
  gap: 6px;
  font-size: 11px;
  color: #a8aaae;

  b {
    color: #7367f0;
    font-weight: 700;
  }
}
</style>
