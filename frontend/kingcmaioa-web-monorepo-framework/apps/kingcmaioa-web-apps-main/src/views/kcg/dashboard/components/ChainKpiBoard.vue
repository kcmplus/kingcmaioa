<script lang="ts" setup>
import type { KpiItem } from '../helper/types';
import { kpiLabel } from '../helper/presentation';

defineProps<{ items: KpiItem[]; loading?: boolean }>();
const emit = defineEmits<{ (e: 'click', item: KpiItem): void }>();

const stageMeta: Record<string, { color: string; label: string }> = {
  master: { color: '#7367F0', label: '主数据' },
  purchase: { color: '#00CFE8', label: '采购' },
  warehouse: { color: '#28C76F', label: '仓储' },
  sales: { color: '#FF9F43', label: '销售' },
  finance: { color: '#EA5455', label: '财务' },
};
</script>

<template>
  <a-card class="portal-card" :bordered="false" title="供应链经营指标">
    <a-spin :spinning="!!loading">
      <div class="kpi-grid">
        <div
          v-for="item in items"
          :key="item.key"
          class="kpi-item"
          :class="{ clickable: !!item.path }"
          :style="{ '--accent': stageMeta[item.stage || 'master']?.color || '#7367F0' }"
          @click="item.path && emit('click', item)">
          <div class="kpi-item__stage">{{ stageMeta[item.stage || 'master']?.label || '业务' }}</div>
          <div class="kpi-item__value">{{ item.value }}</div>
          <div class="kpi-item__label">{{ kpiLabel(item) }}</div>
        </div>
        <div v-if="!items.length" class="kpi-empty">暂无指标数据</div>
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

.kpi-grid {
  display: grid;
  grid-template-columns: repeat(5, minmax(0, 1fr));
  gap: 10px;

  @media (max-width: 1200px) {
    grid-template-columns: repeat(3, minmax(0, 1fr));
  }
  @media (max-width: 768px) {
    grid-template-columns: repeat(2, minmax(0, 1fr));
  }
}

.kpi-item {
  position: relative;
  background: #f8f7fa;
  border-radius: 10px;
  padding: 14px 14px 12px;
  border-left: 3px solid var(--accent, #7367f0);
  overflow: hidden;

  &.clickable {
    cursor: pointer;
    transition: transform 0.15s ease, box-shadow 0.15s ease;
    &:hover {
      transform: translateY(-2px);
      box-shadow: 0 6px 14px rgba(115, 103, 240, 0.12);
      background: #fff;
    }
  }
}

.kpi-item__stage {
  font-size: 11px;
  color: var(--accent, #7367f0);
  font-weight: 600;
  margin-bottom: 4px;
}

.kpi-item__value {
  font-size: 24px;
  font-weight: 700;
  color: #2f2b3d;
  line-height: 1.15;
}

.kpi-item__label {
  margin-top: 4px;
  font-size: 12px;
  color: #6f6b7d;
}

.kpi-empty {
  grid-column: 1 / -1;
  text-align: center;
  color: #a8aaae;
  padding: 20px;
}
</style>
