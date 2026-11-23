<script lang="ts" setup>
import { onMounted, reactive, ref } from 'vue';
import { SearchOutlined } from '@ant-design/icons-vue';
import { usePopup } from '@kingcmaioa/ui/popup';
import { useMessage } from '@kingcmaioa/hooks';
import { useKcgBtnAuth } from '../_shared/useKcgBtnAuth';
import KcgListPager from '../_shared/KcgListPager.vue';
import ProductDetail from '#/views/kcg/productCenter/Detail.vue';
import { getList } from '#/api/kcg/preCoopProduct';
import { formatTime } from '#/views/kcg/productCenter/helper/options';

defineOptions({ name: 'KcgPreCoopProduct' });

const { createMessage } = useMessage();
const { btn } = useKcgBtnAuth(['btn_detail', 'btn_export']);

const loading = ref(false);
const list = ref<any[]>([]);
const total = ref(0);
const detailOpen = ref(false);
const [registerDetail, { openPopup: openDetailPopup }] = usePopup();

const query = reactive({
  keyword: '',
  skuCode: '',
  supplierId: '',
  currentPage: 1,
  pageSize: 20,
});

const columns = [
  { title: 'SKU', dataIndex: 'skuCode', key: 'skuCode', width: 130 },
  { title: '商品名称', dataIndex: 'productName', key: 'productName', ellipsis: true },
  { title: '条码', dataIndex: 'barcode', key: 'barcode', width: 140 },
  { title: '品牌', dataIndex: 'brand', key: 'brand', width: 110 },
  { title: '供应商编码', dataIndex: 'supplierCode', key: 'supplierCode', width: 120 },
  { title: '供应商名称', dataIndex: 'supplierName', key: 'supplierName', width: 160, ellipsis: true },
  { title: '采购价', dataIndex: 'supplierPurchasePrice', key: 'supplierPurchasePrice', width: 110 },
  { title: '供应商状态', dataIndex: 'supplierStatus', key: 'supplierStatus', width: 100 },
  { title: '入池时间', key: 'enteredAt', width: 160 },
  { title: '操作', key: 'action', width: 90, fixed: 'right' as const },
];

function pickId(row: any = {}) {
  return row.id || row.f_id || '';
}

async function loadData() {
  loading.value = true;
  try {
    const res: any = await getList({
      ...query,
      status: 'valid',
    });
    const payload = res?.data || res || {};
    list.value = Array.isArray(payload.list) ? payload.list : [];
    const pg = payload?.pagination || {};
    total.value = Number(pg.total ?? payload?.total ?? list.value.length) || 0;
  } catch (e: any) {
    createMessage.error(e?.message || '加载预合作商品失败');
    list.value = [];
    total.value = 0;
  } finally {
    loading.value = false;
  }
}

function onSearch() {
  query.currentPage = 1;
  loadData();
}

function onReset() {
  query.keyword = '';
  query.skuCode = '';
  query.supplierId = '';
  query.currentPage = 1;
  loadData();
}

function onPageChange() {
  loadData();
}

function onDetail(row: any) {
  const productId = row.productId;
  if (!productId) {
    createMessage.warning('缺少商品ID');
    return;
  }
  openDetailPopup(true, { id: productId });
}

onMounted(() => loadData());
</script>

<template>
  <div class="kcg-page" :class="{ 'kcg-has-popup': detailOpen }">
    <div v-show="!detailOpen" class="kcg-list-layer">
      <div class="kcg-card kcg-toolbar">
        <div class="kcg-f keyword">
          <label>关键词</label>
          <a-input
            v-model:value="query.keyword"
            placeholder="商品名称 / SKU / 条码 / 供应商"
            @press-enter="onSearch"
          >
            <template #prefix><SearchOutlined /></template>
          </a-input>
        </div>
        <div class="kcg-f">
          <label>SKU</label>
          <a-input v-model:value="query.skuCode" placeholder="SKU" allow-clear @press-enter="onSearch" />
        </div>
        <div class="kcg-actions">
          <a-button type="primary" @click="onSearch">查询</a-button>
          <a-button @click="onReset">重置</a-button>
        </div>
      </div>

      <div class="kcg-card kcg-hint">
        预合作商品 = 商品「供应商审核」与「内部审核」均通过后自动入池。数据按「商品 × 供应商」一条展示。
      </div>

      <div class="kcg-card kcg-table-wrap">
        <a-table
          size="middle"
          :loading="loading"
          :columns="columns"
          :data-source="list"
          :pagination="false"
          :scroll="{ x: 1280 }"
          row-key="id"
        >
          <template #bodyCell="{ column, record }">
            <template v-if="column.key === 'enteredAt'">
              {{ formatTime(record.enteredAt) }}
            </template>
            <template v-else-if="column.key === 'action'">
              <a
                v-if="btn('btn_detail')"
                class="kcg-link"
                @click="onDetail(record)"
              >详情</a>
              <a v-else class="kcg-link" @click="onDetail(record)">详情</a>
            </template>
          </template>
        </a-table>

        <KcgListPager
          v-model:current="query.currentPage"
          v-model:page-size="query.pageSize"
          :total="total"
          @change="onPageChange"
        />
      </div>
    </div>

    <ProductDetail
      @register="registerDetail"
      @open-change="(v: boolean) => (detailOpen = v)"
      @audited="loadData"
    />
  </div>
</template>

<style scoped lang="scss">
.kcg-page { min-height: 100%; }
.kcg-list-layer { padding: 16px; }
.kcg-card {
  background: #fff;
  border: 1px solid #e3ddf7;
  border-radius: 12px;
  margin-bottom: 12px;
}
.kcg-toolbar {
  display: grid;
  grid-template-columns: 1.4fr 1fr auto;
  gap: 12px;
  padding: 14px 16px;
  align-items: end;
}
.kcg-f label {
  display: block;
  font-size: 12px;
  color: #8d8aa3;
  margin-bottom: 6px;
}
.kcg-actions { display: flex; gap: 8px; }
.kcg-hint {
  padding: 10px 16px;
  font-size: 13px;
  color: #52657d;
  background: #faf8ff;
}
.kcg-table-wrap { padding: 8px 12px 12px; }
.kcg-link { color: #6d5ef0; cursor: pointer; }
.kcg-has-popup .kcg-list-layer { display: none; }
</style>
