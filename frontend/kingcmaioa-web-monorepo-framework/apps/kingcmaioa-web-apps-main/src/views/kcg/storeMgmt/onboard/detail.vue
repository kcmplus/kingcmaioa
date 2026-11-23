<script lang="ts" setup>
import { computed, onMounted, ref } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import { useMessage } from '@kingcmaioa/hooks';
import { getOnboardInfo } from '#/api/kcg/storeMgmt';
import { applyStatusMap, lb } from '../helper/labels';

defineOptions({ name: 'KcgOnboardDetail' });

const route = useRoute();
const router = useRouter();
const { createMessage } = useMessage();
const loading = ref(false);
const info = ref<any>({});

const id = computed(() => String(route.query.id || ''));
const status = computed(() => String(info.value.status || 'draft'));
const isPending = computed(() => status.value === 'pending');
const isEditable = computed(() => ['draft', 'returned', 'rejected'].includes(status.value));

function tone(value?: string): { bg: string; fg: string } {
  if (value === 'approved') return { bg: '#e7f7ee', fg: '#1f9d57' };
  if (value === 'pending') return { bg: '#fff4e5', fg: '#d48806' };
  if (value === 'rejected') return { bg: '#ffecec', fg: '#cf1322' };
  if (value === 'returned') return { bg: '#fff1f0', fg: '#d46b08' };
  return { bg: '#f2f3f7', fg: '#6b7280' };
}
const statusTone = computed(() => tone(status.value));

const stepCurrent = computed(() => {
  if (status.value === 'approved') return 2;
  if (status.value === 'pending') return 1;
  return 0;
});

const metrics = computed(() => [
  { l: '??????', v: lb(applyStatusMap, status.value), s: statusTone.value },
  { l: '???????', v: info.value.storeName || '??', s: { bg: '#ede9fe', fg: '#6d5ae6' } },
  { l: '??????', v: info.value.customerLegalName || info.value.companyName || '??', s: { bg: '#ede9fe', fg: '#6d5ae6' } },
  { l: '??????', v: info.value.applicant || '??', s: { bg: '#ede9fe', fg: '#6d5ae6' } },
  { l: '???????', v: info.value.applyTime || '??', s: { bg: '#ede9fe', fg: '#6d5ae6' } },
]);

const groups = computed(() => [
  {
    t: '?????????',
    items: [
      { l: '???????????', v: info.value.legalName },
      { l: 'DBA / ??????', v: info.value.dbaName },
      { l: '???????', v: info.value.companyType },
      { l: 'EIN / ???', v: info.value.ein, mono: true },
    ],
  },
  {
    t: '??????',
    items: [
      { l: '?????', v: info.value.regAddress, wide: true },
      { l: 'Bill To ??????', v: info.value.billAddress, wide: true },
    ],
  },
  {
    t: '???????????',
    items: [
      { l: '???????', v: info.value.storeName },
      { l: '?????', v: info.value.storeNo, mono: true },
      { l: 'AP ????????', v: info.value.apName },
      { l: 'AP ????', v: info.value.apEmail },
      { l: 'Ship To ??????', v: info.value.shipAddress, wide: true },
    ],
  },
]);

function attName(v: any) {
  if (!v) return '';
  if (typeof v !== 'string') return String(v);
  try {
    const a = JSON.parse(v);
    if (Array.isArray(a)) return a.map((x) => x?.name).filter(Boolean).join('??');
  } catch { /* plain */ }
  return v;
}

const attachments = computed(() => [
  { l: '?????????', v: attName(info.value.attCompanyCert) },
  { l: '?????? / EIN', v: attName(info.value.attEinCert) },
  { l: 'Resale Certificate', v: attName(info.value.attResaleCert || '') || '��??' },
]);

const hasAudit = computed(() => !!(info.value.auditUser || info.value.auditTime || info.value.auditOpinion));

function goStore() {
  if (info.value.storeId) router.push(`/kcg/storeMgmt/store/detail?id=${info.value.storeId}`);
}

function goCustomer() {
  if (info.value.customerId) router.push(`/kcg/customerCenter?openId=${info.value.customerId}`);
}

async function load() {
  if (!id.value) {
    createMessage.error('???????ID');
    return;
  }
  loading.value = true;
  try {
    const res: any = await getOnboardInfo(id.value);
    const row = res?.data?.info || res?.data || res || {};
    if (!row?.id && !row?.applyNo) {
      createMessage.error('??????????????');
      info.value = {};
      return;
    }
    info.value = row;
  } catch {
    createMessage.error('??????????????');
  } finally {
    loading.value = false;
  }
}

onMounted(load);
</script>

<template>
  <div class="od-page" v-loading="loading">
    <div class="od-head">
      <div class="od-head-left">
        <span class="od-back" @click="router.push('/kcg/storeMgmt/onboard/index')">?? ???????????</span>
        <h1 class="od-title">????????????</h1>
        <div class="od-sub">
          <span class="od-chip" :style="{ background: statusTone.bg, color: statusTone.fg }">
            {{ lb(applyStatusMap, status) }}
          </span>
          <span class="od-chip plain">{{ info.applyNo || '????????' }}</span>
        </div>
      </div>
      <div class="od-actions">
        <a-button v-if="info.storeId" @click="goStore">?????</a-button>
        <a-button v-if="info.customerId" @click="goCustomer">?????</a-button>
        <a-button v-if="isEditable" :type="isPending ? 'default' : 'primary'" @click="router.push(`/kcg/storeMgmt/onboard/form?id=${id}`)">
          ??
        </a-button>
        <a-button v-if="isPending" type="primary" class="ok" @click="router.push(`/kcg/storeMgmt/onboard/audit?id=${id}`)">
          ????
        </a-button>
      </div>
    </div>

    <div class="od-card">
      <div class="od-steps">
        <a-steps size="small" :current="stepCurrent" :status="status === 'rejected' ? 'error' : 'process'">
          <a-step title="??��????" description="????????????????" />
          <a-step title="???????" description="????????????????" />
          <a-step
            :title="status === 'approved' ? '???????' : status === 'rejected' ? '?????' : '???????'"
            :description="status === 'approved' ? '??????????????????��?' : '??????????��'"
          />
        </a-steps>
      </div>
    </div>

    <div class="od-metrics">
      <div v-for="m in metrics" :key="m.l" class="od-metric">
        <div class="l">{{ m.l }}</div>
        <div class="n" :style="{ color: m.s.fg }">{{ m.v }}</div>
      </div>
    </div>

    <div class="od-card">
      <div class="od-card-head">
        <div class="od-card-title">????????</div>
        <div class="od-card-sub">???????�]??????????</div>
      </div>
      <div class="od-groups">
        <div v-for="g in groups" :key="g.t" class="od-group">
          <div class="od-group-title">{{ g.t }}</div>
          <div class="od-grid">
            <div v-for="it in g.items" :key="it.l" class="od-cell" :class="{ wide: it.wide }">
              <div class="k">{{ it.l }}</div>
              <div class="v" :class="{ mono: it.mono }">{{ it.v || '??' }}</div>
            </div>
          </div>
        </div>
        <div class="od-group">
          <div class="od-group-title">???????</div>
          <div class="od-grid">
            <div v-for="a in attachments" :key="a.l" class="od-cell">
              <div class="k">{{ a.l }}</div>
              <div class="v">{{ a.v || '??' }}</div>
            </div>
          </div>
        </div>
      </div>
    </div>

    <div class="od-card">
      <div class="od-card-head">
        <div class="od-card-title">?????</div>
        <div class="od-card-sub">??????????????????</div>
      </div>
      <div v-if="hasAudit" class="od-grid">
        <div class="od-cell">
          <div class="k">?????</div>
          <div class="v">
            <span class="od-chip" :style="{ background: statusTone.bg, color: statusTone.fg }">
              {{ lb(applyStatusMap, status) }}
            </span>
          </div>
        </div>
        <div class="od-cell">
          <div class="k">?????</div>
          <div class="v">{{ info.auditUser || '??' }}</div>
        </div>
        <div class="od-cell">
          <div class="k">??????</div>
          <div class="v">{{ info.auditTime || '??' }}</div>
        </div>
        <div class="od-cell wide">
          <div class="k">??????</div>
          <div class="v">{{ info.auditOpinion || '??' }}</div>
        </div>
      </div>
      <div v-else class="od-empty">??��?????????????????</div>
      <div class="od-tip">
        <b>?????</b>????????????????????????????????????????? Net ?????????????????????
        <template v-if="isEditable"> ????????????????????</template>
      </div>
    </div>
  </div>
</template>

<style scoped lang="scss">
.od-page {
  --od-primary: #8b7cf6;
  --od-primary-dark: #6d5ae6;
  --od-border: #e8e0ff;
  box-sizing: border-box;
  min-height: 100%;
  height: auto;
  overflow: visible;
  padding: 18px 20px 28px;
  background: linear-gradient(180deg, #f7f5ff 0%, #faf8ff 100%);
  color: #4b4664;
  -webkit-overflow-scrolling: touch;
}

.od-head {
  display: flex;
  align-items: flex-start;
  justify-content: space-between;
  gap: 12px;
  background: #fff;
  border: 1px solid var(--od-border);
  border-radius: 14px;
  padding: 16px 20px;
  margin-bottom: 12px;
  box-shadow: 0 4px 18px rgba(109, 90, 230, 0.06);
}
.od-back { font-size: 13px; color: #6b6588; cursor: pointer; }
.od-back:hover { color: var(--od-primary-dark); }
.od-title { margin: 6px 0 10px; font-size: 22px; font-weight: 800; color: #3d3960; }
.od-sub { display: flex; gap: 8px; flex-wrap: wrap; }
.od-chip {
  display: inline-flex;
  align-items: center;
  height: 24px;
  padding: 0 10px;
  border-radius: 999px;
  font-size: 12px;
  font-weight: 700;
  white-space: nowrap;
}
.od-chip.plain { background: #f5f2ff; color: var(--od-primary-dark); }
.od-actions { display: flex; gap: 8px; flex-shrink: 0; flex-wrap: wrap; }
.ok { background: #1f9d57 !important; border-color: #1f9d57 !important; }

.od-card {
  background: #fff;
  border: 1px solid var(--od-border);
  border-radius: 14px;
  padding: 4px 20px 20px;
  margin-bottom: 12px;
}
.od-card-head { display: flex; align-items: baseline; gap: 10px; padding: 16px 0 12px; }
.od-card-title { font-size: 15px; font-weight: 700; color: #3d3960; }
.od-card-sub { font-size: 12px; color: #9a95b0; }

.od-steps { padding: 16px 8px 8px; }

.od-metrics {
  display: grid;
  grid-template-columns: repeat(5, 1fr);
  gap: 12px;
  margin-bottom: 12px;
}
.od-metric {
  background: #fff;
  border: 1px solid var(--od-border);
  border-left: 3px solid var(--od-primary);
  border-radius: 12px;
  padding: 14px 16px;
  min-width: 0;
}
.od-metric .l { font-size: 12px; color: #8b86a5; }
.od-metric .n {
  font-size: 16px;
  font-weight: 800;
  margin-top: 6px;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.od-groups { display: flex; flex-direction: column; gap: 18px; }
.od-group-title {
  font-size: 13px;
  font-weight: 700;
  color: #5a5480;
  padding-left: 10px;
  border-left: 3px solid var(--od-primary);
  margin-bottom: 10px;
}
.od-grid { display: grid; grid-template-columns: repeat(4, 1fr); gap: 12px; }
.od-cell {
  background: #fbfaff;
  border: 1px solid #f0ecfb;
  border-radius: 10px;
  padding: 10px 12px;
  min-width: 0;
}
.od-cell.wide { grid-column: span 2; }
.od-cell .k { font-size: 12px; color: #9a95b0; margin-bottom: 5px; }
.od-cell .v { font-size: 13px; font-weight: 600; color: #3d3960; word-break: break-all; line-height: 1.6; }
.mono { font-family: 'SFMono-Regular', Consolas, monospace; font-size: 12.5px; }

.od-empty {
  padding: 26px 16px;
  text-align: center;
  color: #a49ec4;
  font-size: 13px;
  background: #fbfaff;
  border: 1px dashed var(--od-border);
  border-radius: 12px;
}

.od-tip {
  margin-top: 12px;
  background: #f5f2ff;
  border: 1px dashed var(--od-primary);
  border-radius: 10px;
  padding: 10px 14px;
  font-size: 12px;
  color: #5a5480;
  line-height: 1.7;
}

@media (max-width: 1400px) {
  .od-metrics { grid-template-columns: repeat(3, 1fr); }
  .od-grid { grid-template-columns: repeat(2, 1fr); }
}
@media (max-width: 900px) {
  .od-head { flex-direction: column; }
}
</style>
