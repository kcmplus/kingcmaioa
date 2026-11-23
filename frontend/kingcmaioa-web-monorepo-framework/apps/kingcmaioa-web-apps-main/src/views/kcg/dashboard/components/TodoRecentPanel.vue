<script lang="ts" setup>
import type { RecentDoc, TodoItem } from '../helper/types';
import { systemLabel, todoTitle } from '../helper/presentation';

defineProps<{
  todos: TodoItem[];
  recent: RecentDoc[];
  loading?: boolean;
}>();

const emit = defineEmits<{
  (e: 'todo', item: TodoItem): void;
  (e: 'doc', item: RecentDoc): void;
}>();

const recentColumns = [
  { title: '类型', dataIndex: 'type', key: 'type', width: 70 },
  { title: '单号', dataIndex: 'billNo', key: 'billNo', width: 130, ellipsis: true },
  { title: '摘要', dataIndex: 'title', key: 'title', ellipsis: true },
  { title: '状态', dataIndex: 'status', key: 'status', width: 100 },
];
</script>

<template>
  <a-row :gutter="[12, 12]" class="mb">
    <a-col :xs="24" :lg="10">
      <a-card class="portal-card" :bordered="false" title="待办事项">
        <a-spin :spinning="!!loading">
          <div v-if="!todos.length" class="empty">当前时间窗内暂无待办</div>
          <div v-else class="todo-list">
            <div
              v-for="item in todos"
              :key="item.id"
              class="todo-item"
              @click="item.path && emit('todo', item)">
              <a-tag color="purple">{{ systemLabel(item.tag) }}</a-tag>
              <div class="todo-item__title">{{ todoTitle(item) }}</div>
              <i class="icon-ym icon-ym-right" />
            </div>
          </div>
        </a-spin>
      </a-card>
    </a-col>
    <a-col :xs="24" :lg="14">
      <a-card class="portal-card" :bordered="false" title="最近单据">
        <a-table
          size="small"
          row-key="id"
          :loading="loading"
          :columns="recentColumns"
          :data-source="recent"
          :pagination="false"
          :locale="{ emptyText: '暂无单据' }"
          :custom-row="
            (record: RecentDoc) => ({
              onClick: () => record.path && emit('doc', record),
              style: record.path ? { cursor: 'pointer' } : undefined,
            })
          ">
          <template #bodyCell="{ column, record }">
            <template v-if="column.key === 'type'">{{ systemLabel(record.type) }}</template>
          </template>
        </a-table>
      </a-card>
    </a-col>
  </a-row>
</template>

<style scoped lang="scss">
.mb {
  margin-bottom: 12px;
}

.portal-card {
  border-radius: 10px;
  box-shadow: 0 2px 8px rgba(47, 43, 61, 0.05);
  height: 100%;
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

.todo-list {
  display: flex;
  flex-direction: column;
  gap: 8px;
  max-height: 280px;
  overflow: auto;
}

.todo-item {
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 10px 12px;
  border-radius: 8px;
  background: #f8f7fa;
  cursor: pointer;

  &:hover {
    background: rgba(115, 103, 240, 0.08);
  }

  .icon-ym-right {
    color: #c2c1c8;
    font-size: 12px;
  }
}

.todo-item__title {
  flex: 1;
  min-width: 0;
  font-size: 13px;
  color: #2f2b3d;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}
</style>
