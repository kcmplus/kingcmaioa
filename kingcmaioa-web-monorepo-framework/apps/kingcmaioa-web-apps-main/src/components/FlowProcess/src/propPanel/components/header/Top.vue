<script setup lang="ts">
import { computed } from 'vue';

import { Tooltip } from 'ant-design-vue';

defineOptions({ name: 'HeaderTop' });
const props = defineProps(['col', 'onClick', 'getName', 'isDel']);
const displayName = computed(() => {
  try {
    return typeof props.getName === 'function' ? props.getName(props.col) : (props.col?.name ?? '');
  } catch {
    return props.col?.name ?? '';
  }
});
</script>

<template>
  <div class="header-top">
    <div class="header-name" :style="{ width: `${col?.levelWidth}px` }">
      <span>{{ displayName }}</span>
      <div class="handle-icon">
        <Tooltip class="tooltip" title="编辑该条件" placement="top">
          <i class="icon-ym icon-ym-edit" @click="onClick(col, 'edit')"></i>
        </Tooltip>
        <Tooltip class="tooltip" title="添加下一级条件" placement="top">
          <i class="icon-ym icon-ym-btn-add" @click="onClick(col, 'add')"></i>
        </Tooltip>
        <Tooltip class="tooltip" v-if="!isDel" title="删除该条件" placement="top">
          <i class="icon-ym icon-ym-delete" @click="onClick(col, 'del')"></i>
        </Tooltip>
      </div>
    </div>
    <!-- 如果有子级，则递归渲染 -->
    <div v-if="col.children" class="header-children">
      <HeaderTop v-for="child in col.children" :key="child.id" :col="child" :on-click="onClick" :get-name="getName" />
    </div>
  </div>
</template>

<style scoped lang="scss">
.header-top {
  box-sizing: border-box;
  display: flex;
  flex-flow: column;
  align-items: center;
  justify-content: center;
  min-width: 200px;
  height: 100%;
  min-height: 50px;
  font-weight: 500;
  text-align: center;
  background: var(--component-background);

  .header-name {
    position: relative;
    display: flex;
    align-items: center;
    justify-content: start;
    width: 100%;
    min-width: 200px;
    height: 100%;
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
      -webkit-line-clamp: 2;
      font-size: 10px;
      color: rgb(192 192 192);
      word-break: break-all;
      -webkit-box-orient: vertical;
    }
  }

  .header-children {
    display: flex;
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
</style>
