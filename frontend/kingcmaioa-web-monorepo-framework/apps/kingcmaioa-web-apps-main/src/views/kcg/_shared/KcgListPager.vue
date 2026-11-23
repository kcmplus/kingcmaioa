<script lang="ts" setup>
import { computed } from 'vue';
import { Pagination } from 'ant-design-vue';
import { useI18n } from '@vben/locales';

defineOptions({ name: 'KcgListPager' });

const props = withDefaults(
  defineProps<{
    current?: number;
    pageSize?: number;
    total?: number;
  }>(),
  {
    current: 1,
    pageSize: 10,
    total: 0,
  },
);

const emit = defineEmits<{
  'update:current': [page: number];
  'update:pageSize': [size: number];
  change: [page: number, pageSize: number];
}>();
const { t } = useI18n();

const PAGE_SIZE_OPTIONS = ['7', '10', '20', '50'];

const rangeText = computed(() => {
  const total = Number(props.total) || 0;
  if (!total) return t('kcg.pagination.rangeEmpty');
  const page = Number(props.current) || 1;
  const size = Number(props.pageSize) || 10;
  const start = (page - 1) * size + 1;
  const end = Math.min(page * size, total);
  return t('kcg.pagination.range', { start, end, total });
});

function showTotalText(total: number) {
  return t('kcg.pagination.total', { total });
}

function onChange(page: number, size: number) {
  const nextSize = Number(size) || props.pageSize;
  const sizeChanged = nextSize !== props.pageSize;
  const nextPage = sizeChanged ? 1 : Number(page) || 1;
  if (sizeChanged) {
    emit('update:pageSize', nextSize);
  }
  emit('update:current', nextPage);
  emit('change', nextPage, nextSize);
}
</script>

<template>
  <div class="kcg-pager">
    <div class="kcg-pager-left">{{ rangeText }}</div>
    <Pagination
      class="kcg-pagination"
      size="small"
      :current="current"
      :page-size="pageSize"
      :total="total"
      :hide-on-single-page="false"
      :show-size-changer="true"
      :show-quick-jumper="true"
      :page-size-options="PAGE_SIZE_OPTIONS"
      :show-total="showTotalText"
      @change="onChange"
    />
  </div>
</template>

<style scoped lang="scss">
.kcg-pager {
  display: flex;
  justify-content: space-between;
  align-items: center;
  flex-shrink: 0;
  padding: 10px 16px;
  border-top: 1px solid #ebe9f1;
  background: #fff;
}
.kcg-pager-left {
  font-size: 12px;
  color: #a5a3ae;
}
.kcg-pagination {
  :deep(.ant-pagination-item-active) {
    border-color: #7c6bf0;
  }
  :deep(.ant-pagination-item-active a) {
    color: #7c6bf0;
  }
}
</style>
