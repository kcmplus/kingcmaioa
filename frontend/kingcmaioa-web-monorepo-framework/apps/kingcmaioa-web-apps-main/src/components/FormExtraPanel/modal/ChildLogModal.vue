<script lang="ts" setup>
import { reactive, toRefs } from 'vue';

import { createImgPreview } from '@kingcmaioa/ui';
import { BasicModal, useModalInner } from '@kingcmaioa/ui/modal';

import { getAuthMediaUrl } from '#/utils/kingcmaioa';

interface State {
  list: any[];
  columnList: any[];
}

const state = reactive<State>({
  list: [],
  columnList: [],
});
const { list, columnList } = toRefs(state);

const [registerModal] = useModalInner(init);

function customRow(record) {
  if (record.kingcmaioa_type === 2) return { style: { background: '#fca0a0' } };
  if (record.kingcmaioa_type === 0) return { style: { background: '#aeeec2' } };
}
function getCellText(column, record) {
  if (column.kingcmaioaKey === 'sign') {
    return record.kingcmaioa_type === 2 ? '旧签名' : record.kingcmaioa_type === 1 ? '签名' : '新签名';
  }
  if (column.kingcmaioaKey === 'signature') {
    return record.kingcmaioa_type === 2 ? '旧签章' : record.kingcmaioa_type === 1 ? '签章' : '新签章';
  }
  if (column.nameModified) {
    return record[column.prop] == record[`kingcmaioa_old_${column.prop}`] ? '未修改' : '已修改';
  }
  return record.kingcmaioa_type === 2 ? record[`kingcmaioa_old_${column.prop}`] : record[column.prop];
}
function getCellClass(column, record) {
  return {
    'line-through': record.kingcmaioa_type === 2,
    'value-cell-more': column.kingcmaioaKey && ['sign', 'signature'].includes(column.kingcmaioaKey),
    'value-cell-modify': !!column.nameModified,
  };
}
function showMore(column, record) {
  if (!column.kingcmaioaKey || !['sign', 'signature'].includes(column.kingcmaioaKey)) return;
  const url = record.kingcmaioa_type === 2 ? record[`kingcmaioa_old_${column.prop}`] : record[column.prop];
  if (!url) return;
  handlePreview(url);
}
function handlePreview(image) {
  createImgPreview({ imageList: [getAuthMediaUrl(image)] });
}
function init(data) {
  state.list = data.chidData || [];
  state.columnList = data.chidField.map((o) => ({ ...o, title: o.label, align: 'center', dataIndex: o.prop, width: 150 }));
}
</script>
<template>
  <BasicModal v-bind="$attrs" width="1000px" class="child-log-Modal" @register="registerModal" title="修改详情" :footer="null" destroy-on-close>
    <a-table size="small" :data-source="list" :columns="columnList" bordered :pagination="false" :custom-row="customRow" :scroll="{ y: 'calc(60vh - 40px)' }">
      <template #bodyCell="{ column, record }">
        <template v-if="record.kingcmaioa_type === 0">
          <div class="min-h-[20px]">
            <span :class="getCellClass(column, record)" @click="showMore(column, record)" v-if="record[column.prop]">
              {{ getCellText(column, record) }}
            </span>
          </div>
        </template>
        <template v-else-if="record.kingcmaioa_type === 2">
          <div class="min-h-[20px]">
            <span :class="getCellClass(column, record)" @click="showMore(column, record)" v-if="record[`kingcmaioa_old_${column.prop}`]">
              {{ getCellText(column, record) }}
            </span>
          </div>
        </template>
        <template v-else>
          <template v-if="record[column.prop] == record[`kingcmaioa_old_${column.prop}`]">
            <div class="min-h-[20px]">
              <span :class="getCellClass(column, record)" @click="showMore(column, record)" v-if="record[column.prop]">
                {{ getCellText(column, record) }}
              </span>
            </div>
          </template>
          <template v-else>
            <template v-if="column.nameModified">
              <span class="value-cell-modify">已修改</span>
            </template>
            <template v-else-if="column.kingcmaioaKey === 'sign'">
              <span class="value-cell-more line-through" v-if="record[`kingcmaioa_old_${column.prop}`]" @click="handlePreview(record[`kingcmaioa_old_${column.prop}`])">
                旧签名
              </span>
              <div class="h-[6px]" v-if="record[`kingcmaioa_old_${column.prop}`] && record[column.prop]"></div>
              <span class="value-cell-more" v-if="record[column.prop]" @click="handlePreview(record[column.prop])">新签名</span>
            </template>
            <template v-else-if="column.kingcmaioaKey === 'signature'">
              <span class="value-cell-more line-through" v-if="record[`kingcmaioa_old_${column.prop}`]" @click="handlePreview(record[`kingcmaioa_old_${column.prop}`])">
                旧签章
              </span>
              <div class="h-[6px]" v-if="record[`kingcmaioa_old_${column.prop}`] && record[column.prop]"></div>
              <span class="value-cell-more" v-if="record[column.prop]" @click="handlePreview(record[column.prop])">新签章</span>
            </template>
            <template v-else>
              <span class="value-cell-old value-cell" v-if="record[`kingcmaioa_old_${column.prop}`]">{{ record[`kingcmaioa_old_${column.prop}`] }}</span>
              <div class="h-[6px]" v-if="record[`kingcmaioa_old_${column.prop}`] && record[column.prop]"></div>
              <span class="value-cell-new value-cell" v-if="record[column.prop]">{{ record[column.prop] }}</span>
            </template>
          </template>
        </template>
      </template>
    </a-table>
  </BasicModal>
</template>
<style lang="scss">
.child-log-Modal {
  .ant-modal-body {
    height: 60vh;

    & > .scrollbar {
      padding: 0;
    }
  }

  .ant-table-wrapper .ant-table-tbody > tr > td.ant-table-cell-row-hover,
  .ant-table-wrapper .ant-table-tbody > tr > td.ant-table-cell {
    min-height: 39px !important;
    background: inherit !important;
  }

  .value-cell {
    display: inline-block;
    padding: 2px 10px;
    word-break: break-all;
    border-radius: 4px;
  }

  .value-cell-old {
    text-decoration: line-through;
    background: #fca0a0;
  }

  .value-cell-new {
    background-color: #aeeec2;
  }

  .value-cell-more {
    color: var(--primary-color);
    cursor: pointer;
  }

  .value-cell-modify {
    color: var(--warning-color);
  }
}
</style>
