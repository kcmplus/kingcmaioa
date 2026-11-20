<template>
  <div class="page">
    <a-card title="巡店记录">
      <div class="form">
        <a-input v-model:value="form.storeId" placeholder="门店ID" />
        <a-date-picker v-model:value="form.visitDate" value-format="YYYY-MM-DD" />
        <a-textarea v-model:value="form.issueInfo" placeholder="问题与整改" />
        <a-button type="primary" @click="save">保存巡店记录</a-button>
      </div>
      <a-table :data-source="rows" row-key="f_id">
        <a-table-column title="门店" data-index="storeId" />
        <a-table-column title="日期" data-index="visitDate" />
        <a-table-column title="问题" data-index="issueInfo" />
        <a-table-column title="整改" data-index="rectifyInfo" />
      </a-table>
    </a-card>
  </div>
</template>

<script setup lang="ts">
import { onMounted, ref } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';

import { visitCreate, visitList } from '#/api/kcg/chain';

const { createMessage } = useMessage();
const form = ref({
  storeId: '',
  visitDate: '',
  issueInfo: '',
  rectifyInfo: '',
  salesUserId: '',
  displayInfo: '',
  inventoryInfo: '',
  competitorInfo: '',
  photoFiles: '',
});
const rows = ref<Record<string, any>[]>([]);

async function load() {
  const r: any = await visitList();
  rows.value = r?.data || r || [];
}

async function save() {
  await visitCreate(form.value);
  createMessage.success('巡店记录已保存');
  load();
}

onMounted(load);
</script>

<style scoped>
.page {
  padding: 20px;
  background: #f5f3ff;
  min-height: 100%;
}
.form {
  display: flex;
  gap: 8px;
  margin-bottom: 16px;
  align-items: center;
}
</style>
