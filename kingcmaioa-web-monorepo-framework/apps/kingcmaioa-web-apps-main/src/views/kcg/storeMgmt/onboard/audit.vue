<script lang="ts" setup>
import { computed, onMounted, reactive, ref } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import { useMessage } from '@kingcmaioa/hooks';
import { auditOnboard, getOnboardInfo } from '#/api/kcg/storeMgmt';
import { applyStatusMap, lb } from '../helper/labels';

defineOptions({ name: 'KcgOnboardAudit' });

const route = useRoute();
const router = useRouter();
const { createMessage } = useMessage();
const loading = ref(false);
const submitting = ref(false);
const info = ref<any>({});
const form = reactive({ auditOpinion: '' });

async function load() {
  const id = route.query.id as string;
  if (!id) return;
  loading.value = true;
  try {
    const res: any = await getOnboardInfo(id);
    info.value = res?.data?.info || res?.data || res || {};
    form.auditOpinion = info.value.auditOpinion || '';
  } finally {
    loading.value = false;
  }
}

async function doAudit(action: 'approve' | 'reject' | 'return') {
  if (!info.value.id) return;
  submitting.value = true;
  try {
    await auditOnboard({ id: info.value.id, action, auditOpinion: form.auditOpinion });
    createMessage.success(action === 'approve'
      ? '已审核通过'
      : action === 'reject'
        ? '已拒绝，申请已回退为草稿（数据保留）'
        : '已退回，申请已回退为草稿（数据保留）');
    router.push('/kcg/storeMgmt/onboard/index');
  } catch (e: any) {
    createMessage.error(e?.message || '审核失败');
  } finally {
    submitting.value = false;
  }
}

/* ---------------- 展示辅助 ---------------- */

function tone(value?: string): { bg: string; fg: string } {
  if (value === 'approved') return { bg: '#e7f7ee', fg: '#1f9d57' };
  if (value === 'pending') return { bg: '#fff4e5', fg: '#d48806' };
  if (value === 'rejected') return { bg: '#ffecec', fg: '#cf1322' };
  if (value === 'returned') return { bg: '#fff1f0', fg: '#d46b08' };
  return { bg: '#f2f3f7', fg: '#6b7280' };
}

const statusTone = computed(() => tone(info.value.status));

/** 顶部摘要指标 */
const metrics = computed(() => [
  { l: '申请状态', v: lb(applyStatusMap, info.value.status), s: statusTone.value },
  { l: '申请门店', v: info.value.storeName || '—', s: { bg: '#ede9fe', fg: '#6d5ae6' } },
  { l: '法定公司名称', v: info.value.legalName || '—', s: { bg: '#ede9fe', fg: '#6d5ae6' } },
  { l: '申请人', v: info.value.applicant || '—', s: { bg: '#ede9fe', fg: '#6d5ae6' } },
  { l: '申请时间', v: info.value.applyTime || '—', s: { bg: '#ede9fe', fg: '#6d5ae6' } },
]);

/** 按业务语义分组展示，长地址单独整行 */
const groups = computed(() => [
  {
    t: '公司与主体',
    items: [
      { l: '法定公司名称', v: info.value.legalName },
      { l: 'DBA / 营业名称', v: info.value.dbaName },
      { l: '公司类型', v: info.value.companyType },
      { l: 'EIN / 税号', v: info.value.ein, mono: true },
    ],
  },
  {
    t: '账单信息',
    items: [
      { l: '注册地址', v: info.value.regAddress, wide: true },
      { l: 'Bill To 账单地址', v: info.value.billAddress, wide: true },
    ],
  },
  {
    t: '交付与联系人',
    items: [
      { l: '门店名称', v: info.value.storeName },
      { l: '门店编号', v: info.value.storeNo, mono: true },
      { l: 'AP 账单联系人', v: info.value.apName },
      { l: 'AP 邮箱', v: info.value.apEmail },
      { l: 'Ship To 收货地址', v: info.value.shipAddress, wide: true },
    ],
  },
  {
    t: '证明附件',
    items: [
      { l: '公司注册证明', v: info.value.attCompanyCert },
      { l: '税号证明', v: info.value.attEinCert },
      { l: 'Resale Certificate', v: info.value.attResaleCert },
    ],
  },
]);

function fmt(v: any) {
  if (v === undefined || v === null || v === '') return '-';
  return typeof v === 'string' && v.trim().startsWith('[{') ? safeJson(v) : v;
}
function safeJson(v: string) {
  try {
    const a = JSON.parse(v);
    if (Array.isArray(a) && a[0]?.name) return a[0].name;
  } catch { /* 原文 */ }
  return v;
}

onMounted(load);
</script>

<template>
  <div class="oa-page" v-loading="loading">
    <div class="oa-head">
      <div class="oa-head-left">
        <span class="oa-back" @click="router.push('/kcg/storeMgmt/onboard/index')">← 返回开户列表</span>
        <h1 class="oa-title">开户申请审核</h1>
        <div class="oa-sub">
          <span class="oa-chip" :style="{ background: statusTone.bg, color: statusTone.fg }">
            {{ lb(applyStatusMap, info.status) }}
          </span>
          <span class="oa-chip plain">{{ info.applyNo || '无申请编号' }}</span>
        </div>
      </div>
      <div v-if="info.status === 'pending'" class="oa-actions">
        <a-button :loading="submitting" @click="doAudit('return')">退回补充</a-button>
        <a-button danger :loading="submitting" @click="doAudit('reject')">拒绝</a-button>
        <a-button type="primary" class="ok" :loading="submitting" @click="doAudit('approve')">审核通过</a-button>
      </div>
      <div v-else class="oa-actions">
        <a-button @click="router.push(`/kcg/storeMgmt/onboard/detail?id=${info.id}`)">详情</a-button>
      </div>
    </div>

    <div class="oa-metrics">
      <div v-for="m in metrics" :key="m.l" class="oa-metric">
        <div class="l">{{ m.l }}</div>
        <div class="n" :style="{ color: m.s.fg }">{{ m.v }}</div>
      </div>
    </div>

    <div class="oa-card">
      <div class="oa-card-head">
        <div class="oa-card-title">申请资料</div>
        <div class="oa-card-sub">只读展示，请核对信息后在下方给出审批结论</div>
      </div>

      <div class="oa-groups">
        <div v-for="g in groups" :key="g.t" class="oa-group">
          <div class="oa-group-title">{{ g.t }}</div>
          <div class="oa-grid">
            <div v-for="it in g.items" :key="it.l" class="oa-cell" :class="{ wide: it.wide }">
              <div class="k">{{ it.l }}</div>
              <div class="v" :class="{ mono: it.mono }">{{ fmt(it.v) }}</div>
            </div>
          </div>
        </div>
      </div>
    </div>

    <div class="oa-card">
      <div class="oa-card-head">
        <div class="oa-card-title">审批处理</div>
        <div class="oa-card-sub">审核意见将随申请记录一并留存</div>
      </div>
      <a-textarea v-model:value="form.auditOpinion" :rows="4" placeholder="请填写审核意见，例如：资料齐全，予以通过 / 缺少 EIN 证明，请补充" />
      <div class="oa-tip">
        <b>通过后：</b>开户状态 = 已开户，交易方式 = 预付款；授信状态仍为「未申请」，如需 Net 账期请另行提交授信申请。
      </div>
      <div class="oa-tip warn"><b>退回 / 拒绝后：</b>申请回退为草稿，已填写数据保留，申请人可修改后重新提交。</div>
    </div>
  </div>
</template>

<style scoped lang="scss">
.oa-page {
  --oa-primary: #8b7cf6;
  --oa-primary-dark: #6d5ae6;
  --oa-border: #e8e0ff;
  min-height: 100%;
  padding: 18px 20px 28px;
  background: linear-gradient(180deg, #f7f5ff 0%, #faf8ff 100%);
  color: #4b4664;
}

.oa-head {
  display: flex;
  align-items: flex-start;
  justify-content: space-between;
  gap: 12px;
  background: #fff;
  border: 1px solid var(--oa-border);
  border-radius: 14px;
  padding: 16px 20px;
  margin-bottom: 12px;
  box-shadow: 0 4px 18px rgba(109, 90, 230, 0.06);
}
.oa-back { font-size: 13px; color: #6b6588; cursor: pointer; }
.oa-back:hover { color: var(--oa-primary-dark); }
.oa-title { margin: 6px 0 10px; font-size: 22px; font-weight: 800; color: #3d3960; }
.oa-sub { display: flex; gap: 8px; flex-wrap: wrap; }
.oa-chip {
  display: inline-flex;
  align-items: center;
  height: 24px;
  padding: 0 10px;
  border-radius: 999px;
  font-size: 12px;
  font-weight: 700;
}
.oa-chip.plain { background: #f5f2ff; color: var(--oa-primary-dark); }
.oa-actions { display: flex; gap: 8px; flex-shrink: 0; }
.ok { background: #1f9d57 !important; border-color: #1f9d57 !important; }

.oa-metrics {
  display: grid;
  grid-template-columns: repeat(5, 1fr);
  gap: 12px;
  margin-bottom: 12px;
}
.oa-metric {
  background: #fff;
  border: 1px solid var(--oa-border);
  border-left: 3px solid var(--oa-primary);
  border-radius: 12px;
  padding: 14px 16px;
  min-width: 0;
}
.oa-metric .l { font-size: 12px; color: #8b86a5; }
.oa-metric .n {
  font-size: 16px;
  font-weight: 800;
  margin-top: 6px;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.oa-card {
  background: #fff;
  border: 1px solid var(--oa-border);
  border-radius: 14px;
  padding: 4px 20px 20px;
  margin-bottom: 12px;
}
.oa-card-head {
  display: flex;
  align-items: baseline;
  gap: 10px;
  padding: 16px 0 12px;
}
.oa-card-title { font-size: 15px; font-weight: 700; color: #3d3960; }
.oa-card-sub { font-size: 12px; color: #9a95b0; }

.oa-groups { display: flex; flex-direction: column; gap: 18px; }
.oa-group-title {
  font-size: 13px;
  font-weight: 700;
  color: #5a5480;
  padding-left: 10px;
  border-left: 3px solid var(--oa-primary);
  margin-bottom: 10px;
}
.oa-grid { display: grid; grid-template-columns: repeat(4, 1fr); gap: 12px; }
.oa-cell {
  background: #fbfaff;
  border: 1px solid #f0ecfb;
  border-radius: 10px;
  padding: 10px 12px;
  min-width: 0;
}
.oa-cell.wide { grid-column: span 2; }
.oa-cell .k { font-size: 12px; color: #9a95b0; margin-bottom: 5px; }
.oa-cell .v { font-size: 13px; font-weight: 600; color: #3d3960; word-break: break-all; line-height: 1.6; }
.mono { font-family: 'SFMono-Regular', Consolas, monospace; font-size: 12.5px; }

.oa-tip {
  margin-top: 10px;
  background: #f5f2ff;
  border: 1px dashed var(--oa-primary);
  border-radius: 10px;
  padding: 10px 14px;
  font-size: 12px;
  color: #5a5480;
  line-height: 1.7;
}
.oa-tip.warn { background: #fffaf0; border-color: #f0c36d; color: #8a5a00; }

@media (max-width: 1400px) {
  .oa-metrics { grid-template-columns: repeat(3, 1fr); }
  .oa-grid { grid-template-columns: repeat(2, 1fr); }
}
@media (max-width: 900px) {
  .oa-head { flex-direction: column; }
}
</style>