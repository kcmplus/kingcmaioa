<script lang="ts" setup>
import { computed, onMounted, reactive, ref } from 'vue';
import { Button, Input, InputNumber, Space, Table } from 'ant-design-vue';
import { useMessage } from '@kingcmaioa/hooks';
import { chainList, createSales } from '#/api/kcg/chainFull';
import KcgListPager from '../_shared/KcgListPager.vue';

defineOptions({ name: 'KcgSalesOrder' });

const { createMessage } = useMessage();
const f = ref<any>({ storeName: '', totalAmount: undefined });
const allList = ref<any[]>([]);
const loading = ref(false);
const query = reactive({
  currentPage: 1,
  pageSize: 10,
});

const columns = [
  { title: '单号', dataIndex: 'orderNo', key: 'orderNo' },
  { title: '门店', dataIndex: 'storeName', key: 'storeName' },
  { title: '金额', dataIndex: 'totalAmount', key: 'totalAmount' },
  { title: '状态', dataIndex: 'status', key: 'status' },
];

const total = computed(() => allList.value.length);
const pageList = computed(() => {
  const start = (query.currentPage - 1) * query.pageSize;
  return allList.value.slice(start, start + query.pageSize);
});

function pickRows(r: any) {
  if (Array.isArray(r)) return r;
  if (Array.isArray(r?.list)) return r.list;
  if (Array.isArray(r?.data?.list)) return r.data.list;
  if (Array.isArray(r?.data)) return r.data;
  return [];
}

function rowKey(row: Recordable) {
  return String(row.f_id || row.id || row.orderNo || Math.random());
}

async function load() {
  loading.value = true;
  try {
    const r: any = await chainList('salesOrder');
    allList.value = pickRows(r);
    query.currentPage = 1;
  } catch (e: any) {
    createMessage.error(e?.message || '加载销售单失败');
    allList.value = [];
  } finally {
    loading.value = false;
  }
}

function onPageChange(page: number, pageSize: number) {
  if (pageSize !== query.pageSize) {
    query.currentPage = 1;
    query.pageSize = pageSize;
  } else {
    query.currentPage = page;
  }
}

async function save() {
  if (!f.value.storeName) {
    createMessage.warning('请填写目标门店');
    return;
  }
  await createSales(f.value);
  createMessage.success('已创建');
  f.value = { storeName: '', totalAmount: undefined };
  load();
}

onMounted(load);
</script>

<template>
  <div class="kcg-list-page is-fixed">
    <div class="kcg-head">
      <div>
        <div class="kcg-title">销售单</div>
        <div class="kcg-subtitle">创建与查看销售单列表</div>
      </div>
    </div>

    <div class="kcg-filter">
      <div class="kcg-filter-row">
        <Space wrap>
          <Input v-model:value="f.storeName" placeholder="目标门店" style="width: 220px" />
          <InputNumber v-model:value="f.totalAmount" placeholder="金额" :min="0" style="width: 160px" />
          <Button type="primary" class="kcg-btn-primary" @click="save">创建销售单</Button>
        </Space>
      </div>
    </div>

    <div class="kcg-table-card">
      <div class="kcg-table-scroll">
        <Table
          :data-source="pageList"
          :columns="columns"
          :loading="loading"
          :row-key="rowKey"
          :locale="{ emptyText: '暂无销售单，请先在上方创建' }"
          :pagination="false"
          size="middle"
        />
      </div>
      <KcgListPager
        v-model:current="query.currentPage"
        v-model:page-size="query.pageSize"
        :total="total"
        @change="onPageChange"
      />
    </div>
  </div>
</template>

<style scoped lang="scss">
@import '../_shared/kcg-list-page.scss';
</style>
