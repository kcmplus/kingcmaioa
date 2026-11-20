<script lang="ts" setup>
import BizTodoPane from '#/views/_core/home/dashboard/BizTodoPane.vue';

defineOptions({ name: 'SystemBizTodoConsole' });
</script>

<template>
  <div class="kingcmaioa-content-wrapper">
    <div class="kingcmaioa-content-wrapper-center">
      <div class="kingcmaioa-content-wrapper-content biz-todo-console-page">
        <BizTodoPane standalone paginated :page-size="20" />
      </div>
    </div>
  </div>
</template>

<style scoped lang="scss">
.biz-todo-console-page {
  display: flex;
  flex-direction: column;
  height: 100%;
  min-height: 0;
}
</style>
