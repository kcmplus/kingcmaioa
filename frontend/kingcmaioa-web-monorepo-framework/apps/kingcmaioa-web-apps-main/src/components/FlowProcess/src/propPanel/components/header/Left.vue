<script setup lang="ts">
import { computed } from 'vue';

import { Tooltip } from 'ant-design-vue';

defineOptions({ name: 'HeaderLeft' });

const props = defineProps(['row', 'onClick', 'getName', 'isDel']);

const displayName = computed(() => {
  try {
    // 保护调用：如果 getName 被覆盖为非函数也能容错
    return typeof props.getName === 'function' ? props.getName(props.row) : (props.row?.name ?? '');
  } catch {
    return props.row?.name ?? '';
  }
});
</script>

<template>
  <div class="header-left">
    <div class="header-name">
      <span>{{ displayName }}</span>
      <div class="handle-icon">
        <Tooltip class="tooltip" title="编辑该条件" placement="top">
          <i class="icon-ym icon-ym-edit" @click="onClick(row, 'edit')"></i>
        </Tooltip>
        <Tooltip class="tooltip" title="添加下一级条件" placement="top">
          <i class="icon-ym icon-ym-btn-add" @click="onClick(row, 'add')"></i>
        </Tooltip>
        <Tooltip class="tooltip" v-if="!isDel" title="删除该条件" placement="top">
          <i class="icon-ym icon-ym-delete" @click="onClick(row, 'del')"></i>
        </Tooltip>
      </div>
    </div>
    <div v-if="row.children" class="header-children">
      <HeaderLeft v-for="child in row.children" :key="child.id" :row="child" :on-click="onClick" :get-name="getName" />
    </div>
  </div>
</template>

<style scoped lang="scss">
.header-left {
  box-sizing: border-box;
  display: flex;
  flex-direction: row;
  align-items: stretch;
  justify-content: flex-start;
  background: var(--component-background);

  .header-name {
    position: relative;
    box-sizing: border-box;
    display: flex;
    flex: 1 0 0;
    align-items: center;
    justify-content: start;
    min-width: 200px;
    min-height: 50px;
    padding: 0 8px;
    font-weight: 500;
    cursor: pointer;
    border-right: 1px solid var(--border-color-base1);
    border-bottom: 1px solid var(--border-color-base1);

    &:hover {
      .handle-icon {
        display: flex;
      }
    }

    span {
      display: -webkit-box;
      overflow: hidden;
      -webkit-line-clamp: 3;
      font-size: 10px;
      color: rgb(192 192 192);
      word-break: break-all;
      -webkit-box-orient: vertical;
    }
  }

  .handle-icon {
    position: absolute;
    top: 2px;
    right: 4px;
    display: none;
    padding: 2px;
    background-color: var(--component-background);
    border-radius: 4px;

    .tooltip {
      display: flex;
      align-items: center;
      justify-content: center;
      width: 18px;
      height: 18px;
      padding: 2px 3px;
      font-size: 13px;
      color: var(--primary-color);

      &:hover {
        background: var(--hover-background);
      }
    }
  }

  .header-children {
    display: flex;
    flex: 1;
    flex-direction: column;
  }
}
</style>
