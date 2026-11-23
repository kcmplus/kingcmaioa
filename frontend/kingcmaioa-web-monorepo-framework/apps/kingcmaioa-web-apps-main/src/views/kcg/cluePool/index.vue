<script setup lang="ts">
import { computed, onActivated, onMounted, reactive, ref } from 'vue';
import { useMessage } from '@kingcmaioa/hooks';
import { chainList, createClueOrder } from '#/api/kcg/chainFull';
import KcgListPager from '../_shared/KcgListPager.vue';

defineOptions({ name: 'KcgCluePool' });

const { createMessage } = useMessage();
const allList = ref<any[]>([]);
const show = ref(false);
const cur = ref<any>({});
const query = reactive({
  currentPage: 1,
  pageSize: 12,
  keyword: '',
});

/**
 * 关键字过滤放在前端做：需求池总量不大，且后端接口不分页，
 * 统一在这里过滤可避免“清空搜索后列表与分页错位”。
 */
const filtered = computed(() => {
  const kw = query.keyword.trim().toLowerCase();
  if (!kw) return allList.value;
  return allList.value.filter((it) => {
    const hay = [it.productName, it.skuCode, it.brand, it.supplierName]
      .filter(Boolean)
      .join(' ')
      .toLowerCase();
    return hay.includes(kw);
  });
});

const total = computed(() => filtered.value.length);
const pageList = computed(() => {
  // 过滤后页码可能越界，先夹到合法范围，避免出现空白页
  const maxPage = Math.max(1, Math.ceil(total.value / query.pageSize));
  if (query.currentPage > maxPage) query.currentPage = maxPage;
  const start = (query.currentPage - 1) * query.pageSize;
  return filtered.value.slice(start, start + query.pageSize);
});

async function load() {
  const r: any = await chainList('cluePool');
  const rows = r?.list || r?.data?.list || r || [];
  allList.value = Array.isArray(rows) ? rows : [];
  query.currentPage = 1;
}

function onPageChange(page: number, pageSize: number) {
  if (pageSize !== query.pageSize) {
    query.currentPage = 1;
    query.pageSize = pageSize;
  } else {
    query.currentPage = page;
  }
}

function onSearch() {
  query.currentPage = 1;
}

async function add(it: any) {
  await createClueOrder({
    lines: [{ productId: it.productId, skuCode: it.skuCode, supplierName: it.supplierName, qty: 1 }],
  });
  createMessage.success('已加入需求单');
}

function detail(it: any) {
  cur.value = it;
  show.value = true;
}

onMounted(load);
// 页面被 keep-alive 缓存时，切回需重新拉取，避免展示旧的需求池数据
onActivated(load);
</script>

<template>
  <div class="kcg-list-page is-fixed">
    <div class="kcg-head">
      <div>
        <div class="kcg-title">补货商品库</div>
        <div class="kcg-subtitle">挑选商品加入需求单</div>
      </div>
      <div class="kcg-head-actions">
        <a-input
          v-model:value="query.keyword"
          allow-clear
          placeholder="商品名称 / 编码 / 供应商"
          style="width: 240px"
          @press-enter="onSearch"
          @change="onSearch"
        />
        <a-button type="primary" class="kcg-btn-primary" @click="onSearch">查询</a-button>
      </div>
    </div>

    <div class="kcg-table-card clue-pool-card">
      <div class="kcg-table-scroll">
        <a-row :gutter="[16, 16]">
          <a-col v-for="it in pageList" :key="it.f_id || it.id || it.skuCode" :xs="24" :sm="12" :md="8" :lg="6">
            <a-card size="small" class="pool-card">
              <div class="pool-title" :title="it.productName || '未命名商品'">{{ it.productName || '未命名商品' }}</div>
              <div class="pool-line">
                <span class="pool-label">品牌</span>
                <span class="pool-value">{{ it.brand || '—' }}</span>
              </div>
              <div class="pool-line">
                <span class="pool-label">供应商</span>
                <span class="pool-value">{{ it.supplierName || '—' }}</span>
              </div>
              <div class="pool-line">
                <span class="pool-label">采购价</span>
                <span class="pool-value">{{ it.purchasePrice ?? '—' }}</span>
              </div>
              <div class="pool-line">
                <span class="pool-label">编码</span>
                <span class="pool-value" :title="it.skuCode || '—'">{{ it.skuCode || '—' }}</span>
              </div>
              <div class="pool-actions">
                <a-button size="small" type="primary" class="kcg-btn-primary" @click="add(it)">加入需求单</a-button>
                <a-button size="small" @click="detail(it)">详情</a-button>
              </div>
            </a-card>
          </a-col>
        </a-row>
        <a-empty v-if="!pageList.length" :description="query.keyword ? '没有匹配的需求商品' : '暂无需求商品'" />
      </div>
      <KcgListPager
        v-model:current="query.currentPage"
        v-model:page-size="query.pageSize"
        :total="total"
        @change="onPageChange"
      />
    </div>

    <a-modal v-model:open="show" title="商品详情" :footer="null" :centered="true">
      <pre class="pool-pre">{{ cur }}</pre>
    </a-modal>
  </div>
</template>

<style scoped lang="scss">
@import '../_shared/kcg-list-page.scss';

.kcg-head-actions {
  display: flex;
  gap: 10px;
  align-items: center;
  flex-shrink: 0;
}

.kcg-table-card {
  padding: 16px;
}

.pool-card {
  height: 100%;
  border-radius: 12px;
  border: 1px solid #ede9fe;

  :deep(.ant-card-body) {
    padding: 14px;
  }
}

// 卡片内部统一两列栅格，避免长短文本把行挤错位（原表格错位的根因）
.pool-title {
  font-size: 14px;
  font-weight: 700;
  color: #2f2b3d;
  margin-bottom: 10px;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.pool-line {
  display: grid;
  grid-template-columns: 56px minmax(0, 1fr);
  gap: 8px;
  align-items: baseline;
  padding: 4px 0;
  font-size: 12.5px;
}

.pool-label {
  color: #a5a3b8;
}

.pool-value {
  color: #4c4763;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.pool-actions {
  display: flex;
  gap: 8px;
  margin-top: 12px;
  padding-top: 10px;
  border-top: 1px solid #f3effc;
}

.pool-pre {
  max-height: 50vh;
  overflow: auto;
  margin: 0;
  font-size: 12px;
  white-space: pre-wrap;
  word-break: break-all;
}
</style>
