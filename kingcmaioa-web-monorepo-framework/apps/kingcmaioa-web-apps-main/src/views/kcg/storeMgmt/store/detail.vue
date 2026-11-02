<script lang="ts" setup>
import { computed, onMounted, ref } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import { useMessage } from '@kingcmaioa/hooks';
import { getCreditList, getOnboardList, getStoreInfo } from '#/api/kcg/storeMgmt';
import { accountMap, applyStatusMap, creditMap, lb, storePhotoSrc, tradeMap } from '../helper/labels';

defineOptions({ name: 'KcgStoreProfileDetail' });

const route = useRoute();
const router = useRouter();
const { createMessage } = useMessage();
const loading = ref(false);
const tab = ref('basic');
const store = ref<any>({});
const onboardList = ref<any[]>([]);
const creditList = ref<any[]>([]);

const id = computed(() => String(route.query.id || ''));

const bizStatusMap: Record<string, string> = {
  operating: '营业中',
  closed: '停业',
  preparing: '筹备中',
};

async function load() {
  if (!id.value) {
    createMessage.error('缺少门店ID');
    return;
  }
  loading.value = true;
  try {
    const res: any = await getStoreInfo(id.value);
    const row = res?.data?.info || res?.data || res || {};
    if (!row?.id && !row?.storeNo && !row?.storeName) {
      createMessage.error('加载门店详情失败');
      store.value = {};
      return;
    }
    store.value = row;
    const [onb, cr] = await Promise.all([
      getOnboardList({ storeId: id.value, currentPage: 1, pageSize: 20 }).catch(() => null),
      getCreditList({ storeId: id.value, currentPage: 1, pageSize: 20 }).catch(() => null),
    ]);
    const onbList = (onb?.data || onb || {}).list || [];
    const crList = (cr?.data || cr || {}).list || [];
    onboardList.value = onbList.map((r: any) => ({ ...r, id: r.id || r.f_id }));
    creditList.value = crList.map((r: any) => ({ ...r, id: r.id || r.f_id }));
  } catch {
    createMessage.error('加载门店详情失败');
  } finally {
    loading.value = false;
  }
}

/* ---------------- 展示辅助 ---------------- */

function photosOf(type: string) {
  return (store.value.photos || []).filter((p: any) => (p.photoType || '').toLowerCase() === type);
}
function filesOf() {
  return (store.value.photos || []).filter((p: any) => (p.photoType || '').toLowerCase() === 'file');
}

const PHOTO_GROUPS = [
  { k: 'storefront', l: '门店照片', desc: '门店外观与招牌', bg: '#f1ecff' },
  { k: 'display', l: '店内陈列', desc: '货架与商品陈列', bg: '#f7f2ff' },
];

const allPhotos = computed(() =>
  (store.value.photos || []).filter((p: any) => (p.photoType || '').toLowerCase() !== 'file' && p.fileUrl),
);

/** 状态 → 徽标配色（统一语义：绿=完成、橙=进行中、灰=未开始、红=异常） */
function tone(value?: string): { bg: string; fg: string } {
  if (value === 'opened' || value === 'approved') return { bg: '#e7f7ee', fg: '#1f9d57' };
  if (value === 'auditing' || value === 'pending') return { bg: '#fff4e5', fg: '#d48806' };
  if (value === 'rejected') return { bg: '#ffecec', fg: '#cf1322' };
  if (value === 'returned') return { bg: '#fff1f0', fg: '#d46b08' };
  if (value === 'draft' || value === 'profile' || value === 'none') return { bg: '#f2f3f7', fg: '#6b7280' };
  return { bg: '#ede9fe', fg: '#6d5ae6' };
}

const accountTone = computed(() => tone(store.value.accountStatus));
const creditTone = computed(() => tone(store.value.creditStatus));
const bizTone = computed(() => (store.value.bizStatus === 'closed'
  ? { bg: '#ffecec', fg: '#cf1322' }
  : store.value.bizStatus === 'preparing'
    ? { bg: '#fff4e5', fg: '#d48806' }
    : { bg: '#e7f7ee', fg: '#1f9d57' }));

/** 门店流程进度：建档 → 开户 → 授信 → 可交易 */
const steps = computed(() => {
  const a = store.value.accountStatus || 'profile';
  const c = store.value.creditStatus || 'none';
  const trade = store.value.tradeMethod;
  const s1 = { t: '门店建档', d: '门店档案已创建', done: true };
  const s2 = a === 'opened'
    ? { t: '开户完成', d: '账户已开立', done: true }
    : a === 'auditing'
      ? { t: '开户审核中', d: '资料已提交，待审核', done: false, active: true }
      : a === 'rejected'
        ? { t: '开户被拒', d: '需重新提交资料', done: false, active: true, err: true }
        : { t: '待开户', d: '仅建档，尚未提交开户资料', done: false };
  const s3 = c === 'approved'
    ? { t: '授信通过', d: trade === 'credit' ? '可账期下单' : '额度已生效', done: true }
    : c === 'pending'
      ? { t: '授信审核中', d: '额度申请待审核', done: false, active: true }
      : c === 'rejected'
        ? { t: '授信被拒', d: '可继续预付款下单', done: false, active: true, err: true }
        : { t: '未申请授信', d: '预付款即可下单', done: false };
  const s4 = trade === 'cannot_order'
    ? { t: '暂不可下单', d: '开户与授信均未完成', done: false }
    : { t: '可交易', d: trade === 'credit' ? '支持额度账期下单' : '支持预付款下单', done: true };
  return [s1, s2, s3, s4];
});

/** 概览指标卡 */
const metrics = computed(() => [
  { l: '开户状态', v: lb(accountMap, store.value.accountStatus), s: tone(store.value.accountStatus) },
  { l: '授信状态', v: lb(creditMap, store.value.creditStatus), s: creditTone.value },
  {
    l: '授信额度',
    v: store.value.creditLimit ? `$${Number(store.value.creditLimit).toLocaleString()}` : '—',
    s: { bg: '#ede9fe', fg: '#6d5ae6' },
  },
  { l: '账期', v: store.value.paymentTerm || '—', s: { bg: '#ede9fe', fg: '#6d5ae6' } },
  { l: '交易方式', v: lb(tradeMap, store.value.tradeMethod), s: { bg: '#ede9fe', fg: '#6d5ae6' } },
  { l: '累计订单', v: `${store.value.orderCount ?? 0} 笔`, s: { bg: '#ede9fe', fg: '#6d5ae6' } },
]);

/** 基本信息分组，按语义分区展示，避免长列表堆砌 */
const basicGroups = computed(() => [
  {
    t: '门店识别',
    items: [
      { l: '门店名称', v: store.value.storeName },
      { l: '门店编号', v: store.value.storeNo, mono: true },
      { l: '门店类型', v: store.value.storeType },
      {
        l: '经营状态',
        v: lb(bizStatusMap, store.value.bizStatus),
        chip: bizTone.value,
      },
    ],
  },
  {
    t: '位置信息',
    items: [
      { l: '国家 / 地区', v: store.value.country },
      { l: '州', v: store.value.state },
      { l: '城市', v: store.value.city },
      { l: '详细地址', v: store.value.address, wide: true },
    ],
  },
  {
    t: '联系方式',
    items: [
      { l: '门店电话', v: store.value.storePhone },
      { l: '收货联系人', v: store.value.contactName },
      { l: '联系人电话', v: store.value.contactPhone },
      { l: '联系邮箱', v: store.value.contactEmail, wide: true },
    ],
  },
  {
    t: '主体关系',
    items: [
      { l: '客户公司', v: store.value.companyName },
      { l: '客户账户', v: store.value.accountNo, mono: true },
      { l: '客户档案', v: store.value.customerId ? (store.value.customerLegalName || store.value.customerApplyNo || '已关联') : '未关联', link: !!store.value.customerId },
      { l: '订单数', v: `${store.value.orderCount ?? 0} 笔` },
    ],
  },
]);

function fmt(v: any) {
  if (v === undefined || v === null || v === '') return '-';
  return v;
}

const onboardColumns = [
  { title: '申请编号', dataIndex: 'applyNo', key: 'applyNo', width: 160 },
  { title: '法定公司名称', dataIndex: 'legalName' },
  { title: '申请人', dataIndex: 'applicant', width: 120 },
  { title: '状态', dataIndex: 'status', key: 'status', width: 110 },
  { title: '申请时间', dataIndex: 'applyTime', key: 'applyTime', width: 170 },
  { title: '操作', key: 'op', width: 110, fixed: 'right' as const },
];
const creditColumns = [
  { title: '申请编号', dataIndex: 'applyNo', key: 'applyNo', width: 160 },
  { title: '申请额度', dataIndex: 'applyLimit', key: 'applyLimit', width: 130, align: 'right' as const },
  { title: '批准额度', dataIndex: 'approvedLimit', width: 130, align: 'right' as const },
  { title: '账期', dataIndex: 'approvedTerm', width: 100 },
  { title: '状态', dataIndex: 'status', key: 'status', width: 110 },
  { title: '申请时间', dataIndex: 'applyTime', key: 'applyTime', width: 170 },
  { title: '操作', key: 'op', width: 110, fixed: 'right' as const },
];

function goApply(row: any, kind: 'onboard' | 'credit') {
  const base = kind === 'onboard' ? '/kcg/storeMgmt/onboard' : '/kcg/storeMgmt/credit';
  if (!row?.id) {
    createMessage.warning('缺少申请ID');
    return;
  }
  if (row.status === 'pending') return router.push(`${base}/audit?id=${row.id}`);
  if (['draft', 'returned', 'rejected'].includes(String(row.status || ''))) {
    return router.push(`${base}/form?id=${row.id}`);
  }
  return router.push(`${base}/detail?id=${row.id}`);
}

function actionOf(row: any) {
  if (row.status === 'pending') return '去审核';
  if (['draft', 'returned', 'rejected'].includes(String(row.status || ''))) return '编辑';
  return '详情';
}

/** 顶部主操作：已开户 / 已授信不再重复申请，已审核中则跳转对应记录查看进度 */
const accountAction = computed(() => {
  const a = store.value.accountStatus || 'profile';
  if (a === 'opened') {
    return {
      text: '查看开户资料',
      type: 'default' as const,
      path: `/kcg/storeMgmt/onboard/index?keyword=${encodeURIComponent(store.value.storeNo || '')}`,
    };
  }
  if (a === 'auditing') {
    return {
      text: '开户审核中',
      type: 'default' as const,
      path: `/kcg/storeMgmt/onboard/index?keyword=${encodeURIComponent(store.value.storeNo || '')}`,
    };
  }
  if (a === 'rejected') {
    return { text: '重新提交开户', type: 'primary' as const, path: `/kcg/storeMgmt/onboard/form?storeId=${id.value}` };
  }
  return { text: '开户申请', type: 'default' as const, path: `/kcg/storeMgmt/onboard/form?storeId=${id.value}` };
});

const creditAction = computed(() => {
  const c = store.value.creditStatus || 'none';
  if (c === 'approved') {
    return {
      text: '查看授信记录',
      type: 'default' as const,
      path: `/kcg/storeMgmt/credit/index?keyword=${encodeURIComponent(store.value.storeNo || '')}`,
    };
  }
  if (c === 'pending') {
    return {
      text: '授信审核中',
      type: 'default' as const,
      path: `/kcg/storeMgmt/credit/index?keyword=${encodeURIComponent(store.value.storeNo || '')}`,
    };
  }
  if (c === 'rejected') {
    return { text: '重新申请授信', type: 'primary' as const, path: `/kcg/storeMgmt/credit/form?storeId=${id.value}` };
  }
  return { text: '授信申请', type: 'primary' as const, path: `/kcg/storeMgmt/credit/form?storeId=${id.value}` };
});

onMounted(load);
</script>

<template>
  <div class="sd-page" v-loading="loading">
    <!-- 顶部：面包屑 + 门店主信息 + 主操作 -->
    <div class="sd-hero">
      <div class="sd-hero-top">
        <a class="sd-back" @click="router.push('/kcg/storeMgmt/store/index')">← 返回门店列表</a>
        <div class="sd-hero-actions">
          <a-button @click="router.push(`/kcg/storeMgmt/store/form?id=${id}`)">编辑门店</a-button>
          <a-button :type="accountAction.type" @click="router.push(accountAction.path)">
            {{ accountAction.text }}
          </a-button>
          <a-button :type="creditAction.type" @click="router.push(creditAction.path)">
            {{ creditAction.text }}
          </a-button>
        </div>
      </div>

      <div class="sd-hero-main">
        <div class="sd-cover">
          <img v-if="store.storefrontUrl" :src="storePhotoSrc(store.storefrontUrl)" alt="门店招牌" />
          <span v-else>暂无<br />招牌图</span>
        </div>
        <div class="sd-hero-info">
          <div class="sd-crumb">门店管理 / 门店详情</div>
          <h1 class="sd-title">
            {{ store.storeName || '门店详情' }}
            <span class="sd-no">{{ store.storeNo || '—' }}</span>
          </h1>
          <div class="sd-meta">
            <span class="sd-chip" :style="{ background: accountTone.bg, color: accountTone.fg }">
              开户：{{ lb(accountMap, store.accountStatus) }}
            </span>
            <span class="sd-chip" :style="{ background: creditTone.bg, color: creditTone.fg }">
              授信：{{ lb(creditMap, store.creditStatus) }}
            </span>
            <span class="sd-chip" :style="{ background: bizTone.bg, color: bizTone.fg }">
              {{ lb(bizStatusMap, store.bizStatus) }}
            </span>
            <span class="sd-chip plain">{{ store.storeType || '未分类' }}</span>
          </div>
          <div class="sd-sub">
            {{ [store.companyName, store.city, store.state, store.country].filter(Boolean).join(' · ') || '暂无归属信息' }}
          </div>
        </div>
      </div>
    </div>

    <!-- 指标概览 -->
    <div class="sd-metrics">
      <div v-for="m in metrics" :key="m.l" class="sd-metric">
        <div class="l">{{ m.l }}</div>
        <div class="n" :style="{ color: m.s.fg }">{{ m.v }}</div>
      </div>
    </div>

    <!-- 流程进度 -->
    <div class="sd-card">
      <div class="sd-card-head">
        <div class="sd-card-title">合作进度</div>
        <div class="sd-card-sub">按建档 → 开户 → 授信 → 可交易顺序推进</div>
      </div>
      <div class="sd-steps">
        <div
          v-for="(s, i) in steps"
          :key="s.t"
          class="sd-step"
          :class="{ done: s.done, active: s.active, err: s.err }"
        >
          <div class="idx">{{ i + 1 }}</div>
          <div class="txt">
            <div class="t">{{ s.t }}</div>
            <div class="d">{{ s.d }}</div>
          </div>
        </div>
      </div>
    </div>

    <!-- 详情标签页 -->
    <div class="sd-card">
      <a-tabs v-model:activeKey="tab" class="sd-tabs">
        <!-- 基本信息 -->
        <a-tab-pane key="basic" tab="基本信息">
          <div class="sd-groups">
            <div v-for="g in basicGroups" :key="g.t" class="sd-group">
              <div class="sd-group-title">{{ g.t }}</div>
              <div class="sd-grid">
                <div v-for="it in g.items" :key="it.l" class="sd-cell" :class="{ wide: it.wide }">
                  <div class="k">{{ it.l }}</div>
                  <div class="v">
                    <span
                      v-if="it.chip"
                      class="sd-chip"
                      :style="{ background: it.chip.bg, color: it.chip.fg }"
                    >{{ fmt(it.v) }}</span>
                    <a
                      v-else-if="it.link"
                      class="sd-link"
                      @click="router.push(`/kcg/customerCenter?openId=${store.customerId}`)"
                    >{{ it.v }}</a>
                    <span v-else :class="{ mono: it.mono }">{{ fmt(it.v) }}</span>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </a-tab-pane>

        <!-- 照片与附件 -->
        <a-tab-pane key="photo" tab="照片与附件">
          <div class="sd-groups">
            <div v-for="g in PHOTO_GROUPS" :key="g.k" class="sd-group">
              <div class="sd-group-title">
                {{ g.l }}
                <span class="sd-group-sub">{{ g.desc }} · {{ photosOf(g.k).length }} 张</span>
              </div>
              <div class="sd-photos" :style="{ background: g.bg }">
                <a-image
                  v-for="(p, i) in photosOf(g.k)"
                  :key="i"
                  :src="storePhotoSrc(p.fileUrl)"
                  :alt="p.fileName || g.l"
                  class="sd-photo-item"
                />
                <div v-if="!photosOf(g.k).length" class="sd-photo-empty">暂无{{ g.l }}</div>
              </div>
            </div>

            <div class="sd-group">
              <div class="sd-group-title">
                附件文件
                <span class="sd-group-sub">合同 / 执照等证明材料 · {{ filesOf().length }} 个</span>
              </div>
              <div v-if="!filesOf().length" class="sd-photo-empty block">暂无附件文件</div>
              <div v-else class="sd-files">
                <a
                  v-for="(f, i) in filesOf()"
                  :key="i"
                  class="sd-file"
                  :href="storePhotoSrc(f.fileUrl)"
                  target="_blank"
                  rel="noopener"
                >
                  <span class="ic">📄</span>
                  <span class="nm">{{ f.fileName || '附件' }}</span>
                </a>
              </div>
            </div>
          </div>
        </a-tab-pane>

        <!-- 开户资料 -->
        <a-tab-pane key="onboard" tab="开户资料">
          <div class="sd-toolbar">
            <div class="sd-toolbar-title">开户申请记录（{{ onboardList.length }}）</div>
            <a-button size="small" type="primary" ghost @click="router.push(`/kcg/storeMgmt/onboard/form?storeId=${id}`)">
              发起开户申请
            </a-button>
          </div>
          <a-empty v-if="!onboardList.length" description="尚未提交开户申请" />
          <a-table
            v-else
            row-key="id"
            size="small"
            :pagination="false"
            :columns="onboardColumns"
            :data-source="onboardList"
            :scroll="{ x: 900 }"
          >
            <template #bodyCell="{ column, record }">
              <template v-if="column.key === 'applyNo'">
                <a class="sd-link mono" @click="goApply(record, 'onboard')">{{ record.applyNo || '-' }}</a>
              </template>
              <template v-else-if="column.key === 'status'">
                <span class="sd-chip" :style="{ background: tone(record.status).bg, color: tone(record.status).fg }">
                  {{ lb(applyStatusMap, record.status) }}
                </span>
              </template>
              <template v-else-if="column.key === 'applyTime'">
                {{ record.applyTime || '-' }}
              </template>
              <template v-else-if="column.key === 'op'">
                <a class="sd-link" @click="goApply(record, 'onboard')">{{ actionOf(record) }}</a>
              </template>
            </template>
          </a-table>
        </a-tab-pane>

        <!-- 信用额度 -->
        <a-tab-pane key="credit" tab="信用额度">
          <div class="sd-toolbar">
            <div class="sd-toolbar-title">授信申请记录（{{ creditList.length }}）</div>
            <a-button size="small" type="primary" ghost @click="router.push(`/kcg/storeMgmt/credit/form?storeId=${id}`)">
              发起授信申请
            </a-button>
          </div>
          <a-empty v-if="!creditList.length" description="尚未提交信用申请" />
          <a-table
            v-else
            row-key="id"
            size="small"
            :pagination="false"
            :columns="creditColumns"
            :data-source="creditList"
            :scroll="{ x: 900 }"
          >
            <template #bodyCell="{ column, record }">
              <template v-if="column.key === 'applyNo'">
                <a class="sd-link mono" @click="goApply(record, 'credit')">{{ record.applyNo || '-' }}</a>
              </template>
              <template v-else-if="column.key === 'applyLimit'">
                <span v-if="record.applyLimit != null">${{ Number(record.applyLimit).toLocaleString() }}</span>
                <span v-else>-</span>
              </template>
              <template v-else-if="column.key === 'approvedLimit'">
                <b v-if="record.approvedLimit != null">${{ Number(record.approvedLimit).toLocaleString() }}</b>
                <span v-else>-</span>
              </template>
              <template v-else-if="column.key === 'status'">
                <span class="sd-chip" :style="{ background: tone(record.status).bg, color: tone(record.status).fg }">
                  {{ lb(applyStatusMap, record.status) }}
                </span>
              </template>
              <template v-else-if="column.key === 'applyTime'">
                {{ record.applyTime || '-' }}
              </template>
              <template v-else-if="column.key === 'op'">
                <a class="sd-link" @click="goApply(record, 'credit')">{{ actionOf(record) }}</a>
              </template>
            </template>
          </a-table>
        </a-tab-pane>

        <!-- 订单 -->
        <a-tab-pane key="orders" tab="门店订单">
          <div class="sd-orders">
            <div class="sd-order-card">
              <div class="l">累计有效订单</div>
              <div class="n">{{ store.orderCount ?? 0 }}</div>
              <div class="u">笔</div>
            </div>
            <div class="sd-order-note">
              <div class="t">订单明细说明</div>
              <ul>
                <li>列表页「订单数」与本页数值实时一致，取自订单库汇总。</li>
                <li>订单明细请前往对应业务模块（销售出库 / 门店订单）按门店筛选查看。</li>
                <li>若订单数为 0，请先完成开户与授信，门店方可下单。</li>
              </ul>
              <a class="sd-link" @click="router.push('/kcg/storeMgmt/storeOrder/index')">前往门店订单 →</a>
            </div>
          </div>
        </a-tab-pane>
      </a-tabs>
    </div>
  </div>
</template>

<style scoped lang="scss">
.sd-page {
  --sd-primary: #8b7cf6;
  --sd-primary-dark: #6d5ae6;
  --sd-border: #e8e0ff;
  min-height: 100%;
  padding: 18px 20px 28px;
  background: linear-gradient(180deg, #f7f5ff 0%, #faf8ff 100%);
  color: #4b4664;
}

/* ---------- Hero ---------- */
.sd-hero {
  background: #fff;
  border: 1px solid var(--sd-border);
  border-radius: 14px;
  padding: 16px 20px 20px;
  margin-bottom: 12px;
  box-shadow: 0 4px 18px rgba(109, 90, 230, 0.06);
}
.sd-hero-top {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 12px;
  padding-bottom: 14px;
  margin-bottom: 16px;
  border-bottom: 1px dashed var(--sd-border);
}
.sd-back {
  color: #6b6588;
  font-size: 13px;
  cursor: pointer;
  white-space: nowrap;
}
.sd-back:hover { color: var(--sd-primary-dark); }
.sd-hero-actions { display: flex; gap: 8px; flex-shrink: 0; }

.sd-hero-main { display: flex; gap: 18px; align-items: center; }
.sd-cover {
  width: 132px;
  height: 96px;
  flex-shrink: 0;
  border-radius: 12px;
  overflow: hidden;
  background: linear-gradient(135deg, #f1ecff, #e6dfff);
  border: 1px solid var(--sd-border);
  display: flex;
  align-items: center;
  justify-content: center;
  text-align: center;
  font-size: 12px;
  color: #a49ec4;
  line-height: 1.4;
}
.sd-cover img { width: 100%; height: 100%; object-fit: cover; }

.sd-hero-info { min-width: 0; flex: 1; }
.sd-crumb { font-size: 12px; color: #9a95b0; }
.sd-title {
  margin: 6px 0 10px;
  font-size: 24px;
  font-weight: 800;
  color: #3d3960;
  display: flex;
  align-items: baseline;
  gap: 10px;
  flex-wrap: wrap;
}
.sd-no {
  font-size: 13px;
  font-weight: 500;
  color: #8b86a5;
  background: #f5f2ff;
  border: 1px solid var(--sd-border);
  border-radius: 6px;
  padding: 2px 8px;
}
.sd-meta { display: flex; flex-wrap: wrap; gap: 8px; margin-bottom: 8px; }
.sd-chip {
  display: inline-flex;
  align-items: center;
  height: 24px;
  padding: 0 10px;
  border-radius: 999px;
  font-size: 12px;
  font-weight: 700;
  white-space: nowrap;
}
.sd-chip.plain { background: #f5f2ff; color: var(--sd-primary-dark); }
.sd-sub { font-size: 13px; color: #8b86a5; }

/* ---------- 指标 ---------- */
.sd-metrics {
  display: grid;
  grid-template-columns: repeat(6, 1fr);
  gap: 12px;
  margin-bottom: 12px;
}
.sd-metric {
  background: #fff;
  border: 1px solid var(--sd-border);
  border-radius: 12px;
  padding: 14px 16px;
  border-left: 3px solid var(--sd-primary);
}
.sd-metric .l { font-size: 12px; color: #8b86a5; }
.sd-metric .n {
  font-size: 18px;
  font-weight: 800;
  margin-top: 6px;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

/* ---------- 卡片 ---------- */
.sd-card {
  background: #fff;
  border: 1px solid var(--sd-border);
  border-radius: 14px;
  padding: 4px 20px 20px;
  margin-bottom: 12px;
  box-shadow: 0 2px 12px rgba(109, 90, 230, 0.04);
}
.sd-card-head {
  display: flex;
  align-items: baseline;
  gap: 10px;
  padding: 16px 0 4px;
}
.sd-card-title { font-size: 15px; font-weight: 700; color: #3d3960; }
.sd-card-sub { font-size: 12px; color: #9a95b0; }

/* ---------- 步骤 ---------- */
.sd-steps {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 12px;
  padding: 12px 0 4px;
}
.sd-step {
  display: flex;
  align-items: center;
  gap: 10px;
  padding: 12px 14px;
  border-radius: 10px;
  background: #faf9ff;
  border: 1px solid #efecfb;
}
.sd-step .idx {
  width: 26px;
  height: 26px;
  flex-shrink: 0;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 13px;
  font-weight: 700;
  background: #ece9fb;
  color: #8b86a5;
}
.sd-step .t { font-size: 13px; font-weight: 700; color: #4b4664; }
.sd-step .d { font-size: 12px; color: #9a95b0; margin-top: 2px; }
.sd-step.done { background: #f4fcf7; border-color: #d6f0e2; }
.sd-step.done .idx { background: #1f9d57; color: #fff; }
.sd-step.done .t { color: #1f9d57; }
.sd-step.active { background: #fffaf0; border-color: #ffe6bd; }
.sd-step.active .idx { background: #d48806; color: #fff; }
.sd-step.active .t { color: #b26b00; }
.sd-step.err { background: #fff5f5; border-color: #ffd6d6; }
.sd-step.err .idx { background: #cf1322; color: #fff; }
.sd-step.err .t { color: #cf1322; }

/* ---------- 信息分组 ---------- */
.sd-groups { display: flex; flex-direction: column; gap: 18px; padding-top: 4px; }
.sd-group-title {
  font-size: 13px;
  font-weight: 700;
  color: #5a5480;
  padding-left: 10px;
  border-left: 3px solid var(--sd-primary);
  margin-bottom: 10px;
}
.sd-group-sub { font-weight: 400; font-size: 12px; color: #9a95b0; margin-left: 6px; }
.sd-grid { display: grid; grid-template-columns: repeat(4, 1fr); gap: 12px; }
.sd-cell {
  background: #fbfaff;
  border: 1px solid #f0ecfb;
  border-radius: 10px;
  padding: 10px 12px;
  min-width: 0;
}
.sd-cell.wide { grid-column: span 2; }
.sd-cell .k { font-size: 12px; color: #9a95b0; margin-bottom: 5px; }
.sd-cell .v {
  font-size: 13px;
  font-weight: 600;
  color: #3d3960;
  word-break: break-all;
  line-height: 1.6;
}
.mono { font-family: 'SFMono-Regular', Consolas, monospace; font-size: 12.5px; }

/* ---------- 照片 ---------- */
.sd-photos {
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
  padding: 12px;
  border: 1px dashed #cfc4ff;
  border-radius: 12px;
  min-height: 96px;
}
.sd-photo-item { width: 132px; height: 96px; border-radius: 10px; overflow: hidden; }
.sd-photo-item :deep(img) { width: 100%; height: 100%; object-fit: cover; }
.sd-photo-empty {
  width: 100%;
  text-align: center;
  color: #a49ec4;
  font-size: 12px;
  padding: 26px 0;
}
.sd-photo-empty.block {
  border: 1px dashed var(--sd-border);
  border-radius: 12px;
  background: #fbfaff;
}
.sd-files { display: flex; flex-direction: column; gap: 8px; }
.sd-file {
  display: flex;
  align-items: center;
  gap: 10px;
  padding: 10px 12px;
  border: 1px solid #f0ecfb;
  border-radius: 10px;
  background: #fbfaff;
  color: #4b4664;
  text-decoration: none;
}
.sd-file:hover { border-color: var(--sd-primary); background: #f8f5ff; }
.sd-file .ic { font-size: 16px; }
.sd-file .nm { font-size: 13px; font-weight: 600; word-break: break-all; }

/* ---------- 表格区 ---------- */
.sd-toolbar {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 12px;
  padding: 4px 0 12px;
}
.sd-toolbar-title { font-size: 14px; font-weight: 700; color: #3d3960; }

/* ---------- 订单 ---------- */
.sd-orders { display: flex; gap: 16px; padding-top: 8px; flex-wrap: wrap; }
.sd-order-card {
  width: 240px;
  flex-shrink: 0;
  background: linear-gradient(135deg, #f3efff, #fbf9ff);
  border: 1px solid var(--sd-border);
  border-radius: 12px;
  padding: 20px;
  display: flex;
  align-items: baseline;
  gap: 6px;
  flex-wrap: wrap;
}
.sd-order-card .l { width: 100%; font-size: 13px; color: #8b86a5; }
.sd-order-card .n { font-size: 34px; font-weight: 800; color: var(--sd-primary-dark); }
.sd-order-card .u { font-size: 13px; color: #8b86a5; }
.sd-order-note {
  flex: 1;
  min-width: 280px;
  border: 1px solid #f0ecfb;
  border-radius: 12px;
  padding: 16px 18px;
  background: #fbfaff;
}
.sd-order-note .t { font-size: 13px; font-weight: 700; color: #5a5480; margin-bottom: 8px; }
.sd-order-note ul { margin: 0 0 10px; padding-left: 18px; color: #6b6588; font-size: 13px; line-height: 1.9; }

.sd-link { color: var(--sd-primary-dark); cursor: pointer; font-weight: 600; }
.sd-link:hover { text-decoration: underline; }

/* ---------- 响应式 ---------- */
@media (max-width: 1400px) {
  .sd-metrics { grid-template-columns: repeat(3, 1fr); }
  .sd-grid { grid-template-columns: repeat(2, 1fr); }
}
@media (max-width: 900px) {
  .sd-steps { grid-template-columns: 1fr; }
  .sd-hero-main { flex-direction: column; align-items: flex-start; }
}
</style>

<style lang="scss">
// 详情页标签页与表格融入淡紫主题
.sd-tabs {
  .ant-tabs-nav { margin-bottom: 14px; }
  .ant-tabs-tab.ant-tabs-tab-active .ant-tabs-tab-btn { color: #6d5ae6; }
  .ant-tabs-ink-bar { background: #6d5ae6; }
  .ant-table-thead > tr > th { background: #faf9ff; font-weight: 600; color: #5a5480; }
  .ant-table-tbody > tr > td { font-size: 13px; }
}
</style>