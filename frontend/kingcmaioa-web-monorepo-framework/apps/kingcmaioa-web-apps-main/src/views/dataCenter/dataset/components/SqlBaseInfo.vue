<script lang="ts" setup>
import { ref } from 'vue';

import { MonacoEditor } from '@kingcmaioa/ui';

import { DownOutlined } from '@ant-design/icons-vue';

defineProps({
  sqlData: {
    type: Object,
    default: () => {},
  },
  sqlTitle: {
    type: String,
    default: 'SQL语句',
  },
  showSqlTitleTip: {
    type: Boolean,
    default: false,
  },
  sysVariableList: {
    type: Array as PropType<any>,
    default: () => [],
  },
});
defineExpose({ handelInsertSql });
const sqlEditorRef = ref(null);
const sqlTipText = `如何定义参数：SQL语句中输入\${abc}，示例：select * from table where id=\${abc}，abc为参数名。系统会自动生成服务入参`;

function handelInsertSql(data) {
  (sqlEditorRef.value as any)?.insert(data);
}
</script>
<template>
  <div class="kingcmaioa-sql-base-info-contain">
    <span> {{ sqlTitle }} <BasicHelp text="支持SQL语句&存储过程语句" v-if="showSqlTitleTip" /> </span>
    <a-dropdown>
      <span class="cursor-pointer">系统变量<DownOutlined /></span>
      <template #overlay>
        <a-menu>
          <a-menu-item disabled>当前系统变量仅支持内部接口引用</a-menu-item>
          <a-menu-divider />
          <a-menu-item v-for="(item, index) in sysVariableList" :key="index" @click="handelInsertSql(item.id)">
            <span>{{ item.id }}</span>
            <span class="float-right pl-[10px]" style="color: #8492a6">{{ item.fullName }}</span>
          </a-menu-item>
        </a-menu>
      </template>
    </a-dropdown>
  </div>
  <MonacoEditor class="h-full" ref="sqlEditorRef" language="sql" v-model="sqlData.sql" />
  <div class="kingcmaioa-sql-base-info-tip" :title="sqlTipText">{{ sqlTipText }}</div>
</template>
<style lang="scss" scoped>
.kingcmaioa-sql-base-info-contain {
  display: flex;
  flex-shrink: 0;
  justify-content: space-between;
  height: 36px;
  padding: 0 10px;
  font-size: 14px;
  line-height: 36px;
  color: var(--text-color-label);
  border-bottom: 1px solid var(--border-color-base);
}

.kingcmaioa-sql-base-info-tip {
  flex-shrink: 0;
  width: 100%;
  height: 42px;
  padding: 0 10px;
  overflow: hidden;
  text-overflow: ellipsis;
  line-height: 42px;
  white-space: nowrap;
  background: var(--app-content-background);
}
</style>
