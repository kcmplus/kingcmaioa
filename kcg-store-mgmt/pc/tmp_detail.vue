<script lang="ts" setup>
import { computed, onMounted, ref } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import { getCreditList, getOnboardList, getStoreInfo } from '#/api/kcg/storeMgmt';
import { accountMap, applyStatusMap, creditMap, lb, storePhotoSrc, tradeMap } from '../helper/labels';

defineOptions({ name: 'KcgStoreDetail' });
const route = useRoute();
const router = useRouter();
const id = computed(() => String(route.query.id || ''));
const info = ref<any>({});
const onboardLatest = ref<any[]>([]);
const creditLatest = ref<any[]>([]);
const activeTab = ref('1');

function unwrapOne(res: any) { return res?.data?.info || res?.data || res || {}; }

async function load() {
  if (!id.value) return;
  const res: any = await getStoreInfo(id.value);
  info.value = unwrapOne(res);
  try {
    const o: any = await getOnboardList({ storeId: id.value, currentPage: 1, pageSize: 20 });
    onboardLatest.value = (o?.data || o || {}).list || [];
  } catch { /* ignore */ }
  try {
    const c: any = await getCreditList({ storeId: id.value, currentPage: 1, pageSize: 20 });
    creditLatest.value = (c?.data || c || {}).list || [];
  } catch { /* ignore */ }
}
onMounted(load);

const photos = computed(() => {
  const v = info.value.photos || info.value.photoUrls || [];
  if (Array.isArray(v)) return v;
  try { const a = JSON.parse(v); return Array.isArray(a) ? a : []; } catch { return []; }
});

function tone(value?: string): { bg: string; fg: string } {
  if (value === 'opened' || value === 'approved') return { bg: '#e7f7ee', fg: '#1f9d57' };
  if (value === 'auditing' || value === 'pending') return { bg: '#fff4e5', fg: '#d48806' };
  if (value === 'rejected') return { bg: '#ffecec', fg: '#cf1322' };
  if (value === 'returned') return { bg: '#fff1f0', fg: '#d46b08' };
  return { bg: '#f2f3f7', fg: '#6b7280' };
}

const metrics = computed(() => [
  { l: '开户状态', v: lb(accountMap, info.value.accountStatus), s: tone(info.value.accountStatus) },
  { l: '授信状态', v: lb(creditMap, info.value.creditStatus), s: tone(info.value.creditStatus) },
  { l: '交易方式', v: lb(tradeMap, info.value.tradeMethod), s: { bg: '#ede9fe', fg: '#6d5ae6' } },
  { l: '授信额度', v: info.value.creditLimit ? `$${Number(info.value.creditLimit).toLocaleString()}` : '—', s: { bg: '#ede9fe', fg: '#6d5ae6' } },
  { l: '账期', v: info.value.paymentTerm || '—', s: { bg: '#ede9fe', fg: '#6d5ae6' } },
  { l: '累计订单', v: `${info.value.orderCount ?? 0} 笔`, s: { bg: '#ede9fe', fg: '#6d5ae6' } },
]);

const groups = computed(() => [
  {
    t: '门店识别',
    items: [
      { l: '门店名称', v: info.value.storeName },
      { l: '门店编号', v: info.value.storeNo, mono: true },
      { l: '门店类型', v: info.value.storeType },
      { l: '门店电话', v: info.value.storePhone || info.value.phone },
    ],
  },
  {
    t: '位置信息',
    items: [
      { l: '国家 / 地区', v: info.value.country },
      { l: '州', v: info.value.state },
      { l: '城市', v: info.value.city },
      { l: '详细地址', v: info.value.address, wide: true },
    ],
  },
  {
    t: '联系方式',
    items: [
      { l: '联系人', v: info.value.contactName },
      { l: '联系电话', v: info.value.contactPhone },
      { l: '联系邮箱', v: info.value.contactEmail, wide: true },
    ],
  },
  {
    t: '主体关系',
    items: [
      { l: '所属公司', v: info.value.companyName },
      { l: '公司账号', v: info.value.accountNo, mono: true },
      { l: '客户档案', v: info.value.customerId ? '已关联' : '未关联', link: !!info.value.customerId },
      { l: '订单数', v: `${info.value.orderCount ?? 0} 笔` },
    ],
  },
]);

function fmt(v: any) {
  if (v === undefined || v === null || v === '') return '-';
  return v;
}

const onboardColumns = [
  { title: '申请编号', dataIndex: 'applyNo', width: 160 },
  { title: '申请人', dataIndex: 'applicant' },
  { title: '法定公司名称', dataIndex: 'legalName' },
  { title: '状态', dataIndex: 'status', width: 110 },
  { title: '申请时间', dataIndex: 'applyTime', width: 170 },
];
const creditColumns = [
  { title: '申请编号', dataIndex: 'applyNo', width: 160 },
  { title: '申请额度', dataIndex: 'applyLimit', width: 130, align: 'right' as const },
  { title: '申请账期', dataIndex: 'applyTerm', width: 110 },
  { title: '状态', dataIndex: 'status', width: 110 },
  { title: '申请时间', dataIndex: 'applyTime', width: 170 },
];
</script>

<template>
  <div class="td-page">
    <div class="td-hero">
      <div class="td-hero-top">
        <span class="td-back" @click="router.push('/kcg/storeMgmt/store/index')">← 返回门店列表</span>
        <div class="td-hero-actions">
          <a-button @click="router.push(`/kcg/storeMgmt/store/form?id=${info.id}`)">编辑门店</a-button>
          <a-button @click="router.push(`/kcg/storeMgmt/onboard/form?storeId=${info.id}`)">开户申请</a-button>
          <a-button type="primary" @click="router.push(`/kcg/storeMgmt/credit/form?storeId=${info.id}`)">授信申请</a-button>
        </div>
      </div>
      <div class="td-hero-main">
        <div class="td-cover">
          <img v-if="info.storefrontUrl" :src="storePhotoSrc(info.storefrontUrl)" alt="门店招牌" />
          <span v-else>暂无<br />招牌图</span>
        </div>
        <div class="td-hero-info">
          <div class="td-crumb">门店管理 / 门店详情</div>
          <h1 class="td-title">{{ info.storeName || '门店详情' }} <span class="td-no">{{ info.storeNo || '—' }}</span></h1>
          <div class="td-sub">
            {{ [info.companyName, info.accountNo, info.city, info.state].filter(Boolean).join(' · ') || '暂无归属信息' }}
          </div>
        </div>
      </div>
    </div>

    <div class="td-metrics">
      <div v-for="m in metrics" :key="m.l" class="td-metric">
        <div class="l">{{ m.l }}</div>
        <div class="n" :style="{ color: m.s.fg }">{{ m.v }}</div>
      </div>
    </div>

    <div class="td-card">
      <a-tabs v-model:active-key="activeTab">
        <a-tab-pane key="1" tab="基本信息与照片">
          <div class="td-groups">
            <div v-for="g in groups" :key="g.t" class="td-group">
              <div class="td-group-title">{{ g.t }}</div>
              <div class="td-grid">
                <div v-for="it in g.items" :key="it.l" class="td-cell" :class="{ wide: it.wide }">
                  <div class="k">{{ it.l }}</div>
                  <div class="v">
                    <a
                      v-if="it.link"
                      class="td-link"
                      @click="router.push(`/kcg/customerCenter?openId=${info.customerId}`)"
                    >{{ it.v }}</a>
                    <span v-else :class="{ mono: it.mono }">{{ fmt(it.v) }}</span>
                  </div>
                </div>
              </div>
            </div>
            <div class="td-group">
              <div class="td-group-title">门店照片 <span class="td-group-sub">共 {{ photos.length }} 张</span></div>
              <div class="td-photos">
                <a-image
                  v-for="(p, i) in photos"
                  :key="i"
                  :src="storePhotoSrc(typeof p === 'string' ? p : p.url || p.fileUrl)"
                  class="td-photo-item"
                />
                <div v-if="!photos.length" class="td-empty block">暂无照片</div>
              </div>
            </div>
          </div>
        </a-tab-pane>
        <a-tab-pane key="2" tab="开户资料与审核">
          <a-empty v-if="!onboardLatest.length" description="尚未提交开户申请" />
          <a-table v-else row-key="id" size="small" :pagination="false" :columns="onboardColumns" :data-source="onboardLatest" :scroll="{ x: 800 }">
            <template #bodyCell="{ column, record }">
              <template v-if="column.key === 'applyNo'"><span class="mono">{{ record.applyNo || '-' }}</span></template>
              <template v-else-if="column.key === 'status'">
                <span class="td-chip" :style="{ background: tone(record.status).bg, color: tone(record.status).fg }">{{ lb(applyStatusMap, record.status) }}</span>
              </template>
            </template>
          </a-table>
          <div class="td-more">
            <a class="td-link" @click="router.push(`/kcg/storeMgmt/onboard/index?keyword=${encodeURIComponent(info.storeName || '')}`)">查看全部开户记录 →</a>
          </div>
        </a-tab-pane>
        <a-tab-pane key="3" tab="信用额度与账期">
          <a-empty v-if="!creditLatest.length" description="尚未提交信用申请" />
          <a-table v-else row-key="id" size="small" :pagination="false" :columns="creditColumns" :data-source="creditLatest" :scroll="{ x: 800 }">
            <template #bodyCell="{ column, record }">
              <template v-if="column.key === 'applyNo'"><span class="mono">{{ record.applyNo || '-' }}</span></template>
              <template v-else-if="column.key === 'applyLimit'">
                <span v-if="record.applyLimit != null">${{ Number(record.applyLimit).toLocaleString() }}</span>
                <span v-else>-</span>
              </template>
              <template v-else-if="column.key === 'status'">
                <span class="td-chip" :style="{ background: tone(record.status).bg, color: tone(record.status).fg }">{{ lb(applyStatusMap, record.status) }}</span>
              </template>
            </template>
          </a-table>
          <div class="td-more">
            <a class="td-link" @click="router.push(`/kcg/storeMgmt/credit/index?keyword=${encodeURIComponent(info.storeName || '')}`)">查看全部授信记录 →</a>
          </div>
        </a-tab-pane>
        <a-tab-pane key="4" tab="门店订单记录">
          <div class="td-order">
            <div class="td-order-card">
              <div class="l">累计有效订单</div>
              <div class="n">{{ info.orderCount ?? 0 }}</div><div class="u">笔</div>
            </div>
            <div class="td-order-note">
              门店订单记录功能建设中，请先完成开户与授信。
              <div style="margin-top:8px">
                <a class="td-link" @click="router.push('/kcg/storeMgmt/placeholder/storeOrder')">前往订单占位页 →</a>
              </div>
            </div>
          </div>
        </a-tab-pane>
      </a-tabs>
    </div>
  </div>
</template>

<style scoped lang="scss">
.td-page {
  --td-primary: #8b7cf6;
  --td-primary-dark: #6d5ae6;
  --td-border: #e8e0ff;
  min-height: 100%;
  padding: 18px 20px 28px;
  background: linear-gradient(180deg, #f7f5ff 0%, #faf8ff 100%);
  color: #4b4664;
}
.td-hero {
  background: #fff;
  border: 1px solid var(--td-border);
  border-radius: 14px;
  padding: 16px 20px 20px;
  margin-bottom: 12px;
  box-shadow: 0 4px 18px rgba(109, 90, 230, 0.06);
}
.td-hero-top {
  display: flex; align-items: center; justify-content: space-between; gap: 12px;
  padding-bottom: 14px; margin-bottom: 16px; border-bottom: 1px dashed var(--td-border);
}
.td-back { font-size: 13px; color: #6b6588; cursor: pointer; }
.td-back:hover { color: var(--td-primary-dark); }
.td-hero-actions { display: flex; gap: 8px; flex-shrink: 0; }
.td-hero-main { display: flex; gap: 18px; align-items: center; }
.td-cover {
  width: 132px; height: 96px; flex-shrink: 0; border-radius: 12px; overflow: hidden;
  background: linear-gradient(135deg, #f1ecff, #e6dfff); border: 1px solid var(--td-border);
  display: flex; align-items: center; justify-content: center; text-align: center;
  font-size: 12px; color: #a49ec4; line-height: 1.4;
}
.td-cover img { width: 100%; height: 100%; object-fit: cover; }
.td-crumb { font-size: 12px; color: #9a95b0; }
.td-title { margin: 6px 0 0; font-size: 24px; font-weight: 800; color: #3d3960; display: flex; align-items: baseline; gap: 10px; flex-wrap: wrap; }
.td-no { font-size: 13px; font-weight: 500; color: #8b86a5; background: #f5f2ff; border: 1px solid var(--td-border); border-radius: 6px; padding: 2px 8px; }
.td-sub { font-size: 13px; color: #8b86a5; margin-top: 10px; }

.td-metrics { display: grid; grid-template-columns: repeat(6, 1fr); gap: 12px; margin-bottom: 12px; }
.td-metric { background: #fff; border: 1px solid var(--td-border); border-left: 3px solid var(--td-primary); border-radius: 12px; padding: 14px 16px; min-width: 0; }
.td-metric .l { font-size: 12px; color: #8b86a5; }
.td-metric .n { font-size: 18px; font-weight: 800; margin-top: 6px; white-space: nowrap; overflow: hidden; text-overflow: ellipsis; }

.td-card { background: #fff; border: 1px solid var(--td-border); border-radius: 14px; padding: 4px 20px 20px; margin-bottom: 12px; }

.td-groups { display: flex; flex-direction: column; gap: 18px; padding-top: 4px; }
.td-group-title { font-size: 13px; font-weight: 700; color: #5a5480; padding-left: 10px; border-left: 3px solid var(--td-primary); margin-bottom: 10px; }
.td-group-sub { font-weight: 400; font-size: 12px; color: #9a95b0; margin-left: 6px; }
.td-grid { display: grid; grid-template-columns: repeat(4, 1fr); gap: 12px; }
.td-cell { background: #fbfaff; border: 1px solid #f0ecfb; border-radius: 10px; padding: 10px 12px; min-width: 0; }
.td-cell.wide { grid-column: span 2; }
.td-cell .k { font-size: 12px; color: #9a95b0; margin-bottom: 5px; }
.td-cell .v { font-size: 13px; font-weight: 600; color: #3d3960; word-break: break-all; line-height: 1.6; }
.mono { font-family: 'SFMono-Regular', Consolas, monospace; font-size: 12.5px; }

.td-photos { display: flex; flex-wrap: wrap; gap: 10px; padding: 12px; border: 1px dashed #cfc4ff; border-radius: 12px; min-height: 96px; }
.td-photo-item { width: 132px; height: 96px; border-radius: 10px; overflow: hidden; }
.td-photo-item :deep(img) { width: 100%; height: 100%; object-fit: cover; }
.td-empty { width: 100%; text-align: center; color: #a49ec4; font-size: 12px; padding: 26px 0; }
.td-empty.block { border: 1px dashed var(--td-border); border-radius: 12px; background: #fbfaff; }

.td-more { margin-top: 10px; }
.td-order { display: flex; gap: 16px; padding-top: 8px; flex-wrap: wrap; }
.td-order-card {
  width: 240px; flex-shrink: 0; background: linear-gradient(135deg, #f3efff, #fbf9ff);
  border: 1px solid var(--td-border); border-radius: 12px; padding: 20px;
  display: flex; align-items: baseline; gap: 6px; flex-wrap: wrap;
}
.td-order-card .l { width: 100%; font-size: 13px; color: #8b86a5; }
.td-order-card .n { font-size: 34px; font-weight: 800; color: var(--td-primary-dark); }
.td-order-card .u { font-size: 13px; color: #8b86a5; }
.td-order-note { flex: 1; min-width: 280px; border: 1px solid #f0ecfb; border-radius: 12px; padding: 16px 18px; background: #fbfaff; font-size: 13px; color: #6b6588; }

.td-chip {
  display: inline-flex; align-items: center; height: 24px; padding: 0 10px;
  border-radius: 999px; font-size: 12px; font-weight: 700;
}
.td-link { color: var(--td-primary-dark); cursor: pointer; font-weight: 600; }
.td-link:hover { text-decoration: underline; }

@media (max-width: 1400px) {
  .td-metrics { grid-template-columns: repeat(3, 1fr); }
  .td-grid { grid-template-columns: repeat(2, 1fr); }
}
@media (max-width: 900px) {
  .td-hero-main { flex-direction: column; align-items: flex-start; }
}
</style>

<style lang="scss">
.td-card .ant-tabs-tab.ant-tabs-tab-active .ant-tabs-tab-btn { color: #6d5ae6; }
.td-card .ant-tabs-ink-bar { background: #6d5ae6; }
.td-card .ant-table-thead > tr > th { background: #faf9ff; font-weight: 600; color: #5a5480; }
.td-card .ant-table-tbody > tr > td { font-size: 13px; }
</style>