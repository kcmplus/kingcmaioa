<script lang="ts" setup>
import { computed, reactive, ref } from 'vue';
import { useRouter } from 'vue-router';
import { BasicPopup, usePopupInner } from '@kingcmaioa/ui/popup';
import { resolveUsersByIds, getUserDisplayName, parseUserIdTokens } from '#/utils/userDisplay';
import { getAuthMediaUrl } from '#/utils/kingcmaioa';
import Preview from '#/components/Kingcmaioa/upload/src/Preview.vue';
import { getInfo } from '#/api/kcg/supplierCenter';
import { getList as getPurchaseList } from '#/api/kcg/purchaseCenter';
import { PO_SCENE_OPTIONS, PURCHASE_TYPE_OPTIONS, displayStatus } from '../purchaseCenter/helper/options';
import KcgListPager from '../_shared/KcgListPager.vue';
import {
  CURRENCY_OPTIONS,
  DELIVERY_METHOD_OPTIONS,
  MAIN_CATEGORY_OPTIONS,
  QUAL_OPTIONS,
  SUPPLIER_REGION_OPTIONS,
  SUPPLIER_SOURCE_OPTIONS,
  SUPPLIER_STATUS_OPTIONS,
  SUPPLIER_TYPE_OPTIONS,
  areaDisplayText,
  formatTime,
  labelOf,
  optionStyleOf,
  parseJsonList,
  splitFlags,
} from './helper/options';

const emit = defineEmits(['register', 'edit', 'audit', 'openChange']);
function onPopupOpenChange(open: boolean) {
  emit('openChange', open);
}

const info = ref<Recordable>({});
const bankRows = ref<any[]>([]);
const purchaseRows = ref<Recordable[]>([]);
const purchaseTotal = ref(0);
const purchasePage = ref(1);
const purchasePageSize = ref(7);
const purchaseLoading = ref(false);
const router = useRouter();
const operatorUsers = reactive<Record<string, any>>({});

const attachSections = computed(() => {
  const supplier = parseJsonList(info.value.supplierAttach);
  const contract = parseJsonList(info.value.contractAttach);
  const extra = parseJsonList(info.value.extraAttach);
  const pick = (group: string) => supplier.filter((f: any) => f && typeof f === 'object' && f.group === group);
  // 历史数据无 group 标记，统一归入「资质与其他资料」
  const legacy = supplier.filter((f: any) => !(f && typeof f === 'object' && f.group));
  return [
    { key: 'license', label: '营业执照', files: pick('license') },
    { key: 'intro', label: '公司介绍', files: pick('intro') },
    { key: 'qualification', label: '资质与其他资料', files: [...pick('qualification'), ...legacy] },
    { key: 'contract', label: '合同附件', files: contract },
    { key: 'extra', label: '其他文件', files: extra },
  ];
});

const purchaseColumns = [
  { title: '采购单号', dataIndex: 'poNo', key: 'poNo', width: 170 },
  { title: '采购场景', dataIndex: 'poScene', key: 'poScene', width: 120 },
  { title: '采购类型', dataIndex: 'purchaseType', key: 'purchaseType', width: 110 },
  { title: '商品摘要', dataIndex: 'productSummary', key: 'productSummary', width: 160 },
  { title: '采购数量', dataIndex: 'totalQty', key: 'totalQty', width: 100 },
  { title: '采购金额', dataIndex: 'totalAmount', key: 'totalAmount', width: 120 },
  { title: '预计到货', dataIndex: 'expectArriveDate', key: 'expectArriveDate', width: 120 },
  { title: '当前状态', dataIndex: 'poStatus', key: 'poStatus', width: 110 },
  { title: '采购专员', dataIndex: 'buyerName', key: 'buyerName', width: 110 },
];

const attachCount = computed(() => attachSections.value.reduce((sum, s) => sum + s.files.length, 0));
const filePreviewRef = ref<any>(null);

const region = computed(() => (info.value.supplierRegion === '海外' ? '海外' : '国内'));
const isOverseas = computed(() => region.value === '海外');

const title = computed(() => (info.value.supplierName ? `供应商详情 · ${info.value.supplierName}` : '供应商详情'));

function pickId(d: Recordable = {}) { return d.id || d.f_id || ''; }
function fmt(val: any) {
  return formatTime(val);
}
function tag(opts: any[], v?: string) {
  const s = optionStyleOf(opts, v);
  return { color: s.tone || s.color, background: s.soft };
}
const regionTag = computed(() => tag(SUPPLIER_REGION_OPTIONS, region.value));
const qualTag = computed(() => tag(QUAL_OPTIONS, info.value.qualification));
const statusTag = computed(() => tag(SUPPLIER_STATUS_OPTIONS, info.value.supplierStatus || '建联中'));
const initials = computed(() => String(info.value.supplierName || '供').trim().slice(0, 2));

function applyInfo(raw: Recordable) {
  info.value = { ...(raw || {}) };
  if (!info.value.id) info.value.id = pickId(info.value);
  bankRows.value = parseJsonList(info.value.bankAccountsJson);
}

const [registerPopup, { changeLoading, closePopup }] = usePopupInner(init);

function onEdit() {
  emit('edit', { id: pickId(info.value), record: { ...info.value } });
  closePopup();
}

function onAudit(result: 'pass' | 'reject') {
  emit('audit', { id: pickId(info.value), record: { ...info.value }, result });
  closePopup();
}

function openPreview(file: any, index: number) {
  const url = typeof file === 'string' ? file : file?.url || file?.fileUrl || file?.downloadUrl || '';
  if (!url) return;
  const name = typeof file === 'string' ? `附件${index + 1}` : file?.name || file?.fileName || `附件${index + 1}`;
  filePreviewRef.value?.init({
    name,
    url,
    fileId: file?.fileId || file?.id || file?.fileName || name,
    fileVersionId: file?.fileVersionId,
  });
}

function purchaseId(row: Recordable = {}) {
  return String(row.id || row.f_id || '').trim();
}

async function loadPurchaseRows() {
  const supplierName = String(info.value.supplierName || '').trim();
  if (!supplierName) {
    purchaseRows.value = [];
    purchaseTotal.value = 0;
    return;
  }
  purchaseLoading.value = true;
  try {
    const res = await getPurchaseList({
      supplierName,
      supplierId: pickId(info.value),
      currentPage: purchasePage.value,
      pageSize: purchasePageSize.value,
      sidx: 'creatorTime',
      sort: 'desc',
    });
    const payload = (res as any)?.data || res || {};
    purchaseRows.value = (payload.list || []).map((row: Recordable) => ({ ...row, id: purchaseId(row) }));
    purchaseTotal.value = Number(payload.pagination?.total || payload.total || purchaseRows.value.length);
  } catch (e) {
    purchaseRows.value = [];
    purchaseTotal.value = 0;
    console.warn('[KcgSupplier Detail] purchase list failed', e);
  } finally {
    purchaseLoading.value = false;
  }
}

function onPurchasePageChange(page: number, pageSize: number) {
  purchasePage.value = pageSize !== purchasePageSize.value ? 1 : page;
  purchasePageSize.value = pageSize;
  loadPurchaseRows();
}

function goPurchase(row: Recordable) {
  router.push({ path: '/kcg/purchaseCenter/index', query: { poNo: row.poNo || '' } });
}

function operatorRawValues() {
  return [
    info.value.lastModifyUserId || info.value.lastModifyBy,
    info.value.auditUserId || info.value.auditorId || info.value.lastAuditBy,
    info.value.creatorUserId || info.value.creatorId || info.value.creatorBy,
    info.value.lastModifyUserName || info.value.lastModifyUser,
    info.value.auditUserName || info.value.auditorName,
    info.value.creatorName || info.value.creatorUserName || info.value.creatorUser,
  ].filter(Boolean);
}

async function loadOperatorUsers() {
  const ids = [...new Set(operatorRawValues().flatMap((value) => parseUserIdTokens(value)))];
  if (!ids.length) return;
  try {
    const users = await resolveUsersByIds(ids);
    users.forEach((user: any) => {
      if (user?.id) operatorUsers[String(user.id)] = user;
    });
  } catch {
    // 姓名解析失败时保留后端原始值
  }
}

function operatorName(raw: any) {
  const id = parseUserIdTokens(raw)[0];
  return getUserDisplayName((id && operatorUsers[id]) || raw) || '-';
}

function operatorAvatar(raw: any) {
  const id = parseUserIdTokens(raw)[0];
  const icon = id ? operatorUsers[id]?.headIcon || operatorUsers[id]?.avatar : '';
  if (!icon) return undefined;
  try { return getAuthMediaUrl(icon); } catch { return icon; }
}

async function init(data: { id?: string; record?: Recordable } = {}) {
  if (data.record && Object.keys(data.record).length) applyInfo(data.record);
  else applyInfo({});
  const id = data.id || pickId(data.record || {});
  if (!id) return;
  changeLoading(true);
  try {
    const res = await getInfo(id);
    const detail = (res?.data && typeof res.data === 'object' ? res.data : null) || (res && typeof res === 'object' && !res.code ? res : null) || {};
    if (detail && (pickId(detail) || detail.supplierName)) applyInfo(detail);
    await loadOperatorUsers();
    purchasePage.value = 1;
    await loadPurchaseRows();
  } catch (e) {
    console.warn('[KcgSupplier Detail] getInfo failed', e);
  } finally { changeLoading(false); }
}

const timeline = computed(() => {
  const rows: any[] = [];
  if (info.value.lastModifyTime) rows.push({ text: '供应商资料最近更新', time: fmt(info.value.lastModifyTime), operator: info.value.lastModifyUserId || info.value.lastModifyBy || info.value.lastModifyUserName || info.value.lastModifyUser, dot: 'green' });
  if (info.value.lastAuditAt || info.value.auditTime) rows.push({ text: info.value.supplierStatus === '合作中' ? '合作审核通过' : '供应商审核', time: fmt(info.value.lastAuditAt || info.value.auditTime), operator: info.value.auditUserId || info.value.auditorId || info.value.lastAuditBy || info.value.auditUserName || info.value.auditorName, dot: 'purple' });
  if (info.value.creatorTime) rows.push({ text: '创建供应商主档', time: fmt(info.value.creatorTime), operator: info.value.creatorUserId || info.value.creatorId || info.value.creatorBy || info.value.creatorName || info.value.creatorUserName || info.value.creatorUser, dot: 'purple' });
  return rows.length ? rows : [{ text: '暂无操作记录', time: '', dot: 'gray' }];
});
</script>

<template>
  <BasicPopup
    class="full-popup"
    v-bind="$attrs"
    @register="registerPopup"
    @open-change="onPopupOpenChange"
    :title="title"
    :show-ok-btn="false"
    destroy-on-close
  >
    <template #insertToolbar>
      <a-button v-if="info.supplierStatus === '合作审核中'" v-auth="'btn_audit'" type="primary" @click="onAudit('pass')">审核通过</a-button>
      <a-button v-if="info.supplierStatus === '合作审核中'" v-auth="'btn_audit'" danger @click="onAudit('reject')">审核驳回</a-button>
      <a-button v-auth="'btn_edit'" type="primary" @click="onEdit">编辑</a-button>
    </template>
    <div class="kcg-detail">
      <!-- 头部名片 -->
      <div class="kcg-card kcg-hero">
        <div class="kcg-logo">{{ initials }}</div>
        <div class="kcg-hero-main">
          <h1>{{ info.supplierName || '-' }}</h1>
          <p class="kcg-meta">{{ info.supplierCode || '-' }}　·　{{ areaDisplayText(info.provinceCityDistrict, info.countryCity) || '-' }}　·　{{ labelOf(SUPPLIER_TYPE_OPTIONS, info.supplierType) }}</p>
          <div class="kcg-tags">
            <span class="kcg-tag" :style="regionTag">{{ region }}供应商</span>
            <span class="kcg-tag" :style="qualTag">{{ info.qualification || '资质未知' }}</span>
            <span class="kcg-tag" :style="statusTag">{{ info.supplierStatus || '建联中' }}</span>
          </div>
        </div>
        <div class="kcg-hero-side">
          <div class="kcg-hero-kv"><span>结算币种</span><b>{{ info.currency || '-' }}</b></div>
          <div class="kcg-hero-kv"><span>更新时间</span><b>{{ fmt(info.lastModifyTime) }}</b></div>
        </div>
      </div>

      <div class="kcg-detail-grid">
        <div class="kcg-main">
          <div class="kcg-card kcg-sec">
            <div class="kcg-sec-title">基础档案</div>
            <dl class="kcg-kv-grid">
              <div class="kcg-kv"><dt>供应商编码</dt><dd>{{ info.supplierCode || '-' }}</dd></div>
              <div class="kcg-kv"><dt>供应商名称</dt><dd>{{ info.supplierName || '-' }}</dd></div>
              <div class="kcg-kv"><dt>区域</dt><dd><span class="kcg-tag sm" :style="regionTag">{{ region }}</span></dd></div>
              <div class="kcg-kv"><dt>省/市/区</dt><dd>{{ areaDisplayText(info.provinceCityDistrict, info.countryCity) || '-' }}</dd></div>
              <div class="kcg-kv"><dt>供应商类型</dt><dd>{{ labelOf(SUPPLIER_TYPE_OPTIONS, info.supplierType) }}</dd></div>
              <div class="kcg-kv"><dt>主营品类</dt><dd>{{ labelOf(MAIN_CATEGORY_OPTIONS, info.mainCategory) }}</dd></div>
              <div class="kcg-kv"><dt>品牌</dt><dd>{{ splitFlags(info.brand).join('、') || '-' }}</dd></div>
              <div class="kcg-kv"><dt>供应商来源</dt><dd>{{ labelOf(SUPPLIER_SOURCE_OPTIONS, info.supplierSource) }}</dd></div>
              <div class="kcg-kv"><dt>内部负责人</dt><dd><kingcmaioa-user-select v-if="info.buyerOwner" :value="info.buyerOwner" disabled /><span v-else>-</span></dd></div>
              <div class="kcg-kv full"><dt>具体经营地址</dt><dd>{{ info.businessAddress || '-' }}</dd></div>
              <div class="kcg-kv full"><dt>经营范围</dt><dd>{{ info.businessScope || '-' }}</dd></div>
            </dl>
          </div>

          <div class="kcg-card kcg-sec">
            <div class="kcg-sec-title">公司信息<span class="kcg-sec-sub">{{ region }}登记资料</span></div>
            <dl class="kcg-kv-grid">
              <template v-if="!isOverseas">
                <div class="kcg-kv"><dt>统一社会信用代码</dt><dd>{{ info.creditCode || '-' }}</dd></div>
                <div class="kcg-kv"><dt>法定代表人</dt><dd>{{ info.legalPerson || '-' }}</dd></div>
                <div class="kcg-kv"><dt>注册资本</dt><dd>{{ info.regCapital || '-' }}</dd></div>
              </template>
              <template v-else>
                <div class="kcg-kv"><dt>英文注册名称</dt><dd>{{ info.englishName || '-' }}</dd></div>
                <div class="kcg-kv"><dt>公司注册号</dt><dd>{{ info.regNo || '-' }}</dd></div>
                <div class="kcg-kv"><dt>税务识别号/EIN</dt><dd>{{ info.taxIdNo || '-' }}</dd></div>
                <div class="kcg-kv"><dt>注册国家/州</dt><dd>{{ info.regCountry || '-' }}</dd></div>
              </template>
              <div class="kcg-kv"><dt>成立日期</dt><dd>{{ fmt(info.foundDate) }}</dd></div>
              <div class="kcg-kv"><dt>注册地址</dt><dd>{{ info.regAddress || '-' }}</dd></div>
            </dl>
          </div>

          <div class="kcg-card kcg-sec">
            <div class="kcg-sec-title">联系人与业务</div>
            <dl class="kcg-kv-grid">
              <div class="kcg-kv"><dt>主要联系人</dt><dd>{{ info.contactName || '-' }}</dd></div>
              <div class="kcg-kv"><dt>手机号码</dt><dd>{{ info.contactPhone || '-' }}</dd></div>
              <div class="kcg-kv"><dt>联系邮箱</dt><dd>{{ info.contactEmail || '-' }}</dd></div>
              <div class="kcg-kv"><dt>联系电话</dt><dd>{{ info.telephone || '-' }}</dd></div>
              <div class="kcg-kv"><dt>结算币种</dt><dd>{{ info.currency || labelOf(CURRENCY_OPTIONS, info.currency) }}</dd></div>
              <div class="kcg-kv"><dt>默认交货方式</dt><dd>{{ labelOf(DELIVERY_METHOD_OPTIONS, info.supplyMethod) }}</dd></div>
              <div class="kcg-kv"><dt>贸易条款</dt><dd>{{ info.tradeTerms || (isOverseas ? 'FOB' : '-') }}</dd></div>
              <div class="kcg-kv"><dt>微信/WhatsApp</dt><dd>{{ info.imAccount || '-' }}</dd></div>
            </dl>
          </div>

          <div class="kcg-card kcg-sec">
            <div class="kcg-sec-title">资料附件<span class="kcg-sec-sub">{{ attachCount }} 个文件</span></div>
            <div v-if="attachCount" class="kcg-files">
              <template v-for="section in attachSections" :key="section.key">
                <div v-if="section.files.length" class="kcg-file-group">
                  <div class="kcg-file-group-title">{{ section.label }}<span>{{ section.files.length }} 个</span></div>
                  <div v-for="(f, i) in section.files" :key="`${section.key}-${i}`" class="kcg-file-row">
                    <span class="kcg-file-icon">▧</span>
                    <span class="kcg-file-name">{{ f.name || f.fileName || f }}</span>
                    <a class="kcg-link" @click="openPreview(f, i)">预览</a>
                  </div>
                </div>
              </template>
            </div>
            <div v-else class="kcg-empty">
              <div class="kcg-empty-icon">▧</div>
              <div>暂无附件</div>
            </div>
          </div>
        </div>

        <div class="kcg-side">
          <div class="kcg-card kcg-sec status">
            <div class="kcg-sec-title">合作信息</div>
            <div class="kcg-status-big"><span class="kcg-tag lg" :style="statusTag">{{ info.supplierStatus || '建联中' }}</span></div>
            <dl class="kcg-kv-grid one">
              <div class="kcg-kv"><dt>资质状态</dt><dd><span class="kcg-tag sm" :style="qualTag">{{ info.qualification || '-' }}</span></dd></div>
              <div class="kcg-kv"><dt>重大食品安全问题</dt><dd>{{ info.majorFoodSafetyIssue || '-' }}</dd></div>
              <div v-if="info.majorFoodSafetyIssue === '是'" class="kcg-kv"><dt>问题说明</dt><dd>{{ info.majorFoodSafetyDesc || '-' }}</dd></div>
              <div class="kcg-kv"><dt>创建时间</dt><dd>{{ fmt(info.creatorTime) }}</dd></div>
              <div class="kcg-kv"><dt>更新时间</dt><dd>{{ fmt(info.lastModifyTime) }}</dd></div>
              <div class="kcg-kv"><dt>银行账户</dt><dd>{{ bankRows.length ? `已录入 ${bankRows.length} 个` : '未录入' }}</dd></div>
            </dl>
          </div>

          <div class="kcg-card kcg-sec">
            <div class="kcg-sec-title">操作记录</div>
            <div class="kcg-timeline">
              <div v-for="(t, i) in timeline" :key="i" class="kcg-timeline-item" :class="t.dot">
                <div class="kcg-t-text">{{ t.text }}</div>
                <div class="kcg-t-operator">
                  <a-avatar :size="24" :src="operatorAvatar(t.operator)">{{ operatorName(t.operator).slice(0, 1) }}</a-avatar>
                  <span>{{ operatorName(t.operator) }}</span>
                </div>
                <div v-if="t.time" class="kcg-t-time">{{ t.time }}</div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <div class="kcg-card kcg-sec kcg-purchase-card">
          <div class="kcg-sec-title">关联采购单<span class="kcg-sec-sub">{{ purchaseTotal }} 条</span></div>
          <a-table
            size="middle"
            :columns="purchaseColumns"
            :data-source="purchaseRows"
            :loading="purchaseLoading"
            :pagination="false"
            :scroll="{ x: 1120 }"
            :row-key="(row: any) => row.id || row.poNo"
            bordered
          >
            <template #bodyCell="{ column, record }">
              <template v-if="column.key === 'poNo'">
                <a class="kcg-link" @click="goPurchase(record)">{{ record.poNo || '-' }}</a>
              </template>
              <template v-else-if="column.key === 'poScene'">{{ labelOf(PO_SCENE_OPTIONS, record.poScene) }}</template>
              <template v-else-if="column.key === 'purchaseType'">{{ labelOf(PURCHASE_TYPE_OPTIONS, record.purchaseType) }}</template>
              <template v-else-if="column.key === 'poStatus'">
                <span class="pc-status" :class="`st-${record.poStatus || 'draft'}`">{{ displayStatus(record).label }}</span>
              </template>
              <template v-else-if="column.key === 'expectArriveDate'">{{ record.expectArriveDate ? String(record.expectArriveDate).slice(0, 10) : '-' }}</template>
              <template v-else-if="column.key === 'totalAmount'">{{ record.totalAmount == null ? '-' : record.totalAmount }}</template>
              <template v-else>{{ record[column.dataIndex] ?? '-' }}</template>
            </template>
          </a-table>
          <div v-if="!purchaseLoading && !purchaseRows.length" class="kcg-empty">暂无关联采购单</div>
          <KcgListPager
            v-model:current="purchasePage"
            v-model:page-size="purchasePageSize"
            :total="purchaseTotal"
            @change="onPurchasePageChange"
          />
        </div>
      </div>
    <Preview ref="filePreviewRef" :show-download="true" />
  </BasicPopup>
</template>

<style scoped lang="scss">
.kcg-detail { background: #f4f2fb; min-height: 100%; padding: 16px 18px 24px; }
.kcg-card { background: #fff; border: 1px solid #e3ddf7; border-radius: 12px; }

// 头部名片
.kcg-hero { padding: 20px 22px; display: flex; align-items: center; gap: 18px; margin-bottom: 14px; background: linear-gradient(180deg, #fbfaff 0%, #fff 100%); }
.kcg-logo { width: 64px; height: 64px; border-radius: 16px; display: grid; place-items: center; background: linear-gradient(135deg, #7b6cf0, #a855f7); color: #fff; font-size: 22px; font-weight: 800; flex-shrink: 0; box-shadow: 0 6px 16px rgba(123, 108, 240, 0.35); }
.kcg-hero-main { min-width: 0; flex: 1; }
.kcg-hero-main h1 { font-size: 22px; margin: 0 0 6px; color: #2f2b3d; }
.kcg-meta { margin: 0; color: #8d8aa3; font-size: 13px; }
.kcg-tags { display: flex; gap: 8px; margin-top: 10px; flex-wrap: wrap; }
.kcg-hero-side { display: flex; gap: 28px; flex-shrink: 0; padding-left: 22px; border-left: 1px dashed #e3ddf7; }
.kcg-hero-kv { display: flex; flex-direction: column; gap: 4px; }
.kcg-hero-kv span { font-size: 12px; color: #a5a3b8; }
.kcg-hero-kv b { font-size: 15px; color: #2f2b3d; }

.kcg-tag { display: inline-flex; align-items: center; padding: 4px 11px; border-radius: 7px; font-size: 12px; font-weight: 700; white-space: nowrap; }
.kcg-tag.sm { padding: 2px 8px; font-size: 11px; }
.kcg-tag.lg { padding: 6px 16px; font-size: 14px; border-radius: 9px; }

// 主体布局
.kcg-detail-grid { display: grid; grid-template-columns: minmax(0, 1.55fr) minmax(0, 0.85fr); gap: 14px; align-items: start; }
.kcg-main, .kcg-side { min-width: 0; display: flex; flex-direction: column; gap: 14px; }
.kcg-sec { padding: 0 20px 18px; }
.kcg-sec-title { margin: 0 -20px 6px; padding: 0 20px; min-height: 50px; display: flex; align-items: center; gap: 10px; font-size: 15px; font-weight: 800; color: #2f2b3d; border-bottom: 1px solid #f0ecfa; }
.kcg-sec-title:before { content: ""; width: 4px; height: 16px; border-radius: 2px; background: linear-gradient(180deg, #7b6cf0, #a855f7); }
.kcg-sec-sub { margin-left: auto; font-size: 12px; font-weight: 500; color: #a5a3b8; }

// 键值对
.kcg-kv-grid { display: grid; grid-template-columns: repeat(2, minmax(0, 1fr)); gap: 0 32px; margin: 0; }
.kcg-kv-grid.one { grid-template-columns: 1fr; }
.kcg-kv { display: grid; grid-template-columns: 118px 1fr; gap: 10px; padding: 10px 2px; align-items: center; border-bottom: 1px dashed #ece7f8; font-size: 13px; }
.kcg-kv.full { grid-column: 1 / -1; }
.kcg-kv dt { color: #8d8aa3; white-space: nowrap; }
.kcg-kv dd { margin: 0; color: #2f2b3d; font-weight: 500; overflow: hidden; text-overflow: ellipsis; }

// 状态卡
.kcg-status-big { display: flex; justify-content: center; padding: 14px 0 6px; }

// 附件
.kcg-files { border: 1px solid #ece7f8; border-radius: 9px; overflow: hidden; margin-top: 10px; }
.kcg-file-group + .kcg-file-group { border-top: 1px solid #ece7f8; }
.kcg-file-group-title { display: flex; align-items: center; justify-content: space-between; min-height: 36px; padding: 0 12px; background: #faf8ff; color: #6d5ef0; font-size: 13px; font-weight: 700; }
.kcg-file-group-title span { color: #a5a3b8; font-weight: 500; font-size: 12px; }
.kcg-file-row { min-height: 42px; display: flex; align-items: center; gap: 10px; padding: 8px 12px; border-bottom: 1px solid #f3effc; font-size: 13px; }
.kcg-file-row:last-child { border-bottom: 0; }
.kcg-file-icon { width: 28px; height: 28px; border-radius: 7px; display: grid; place-items: center; background: #f1edfd; color: #7b6cf0; flex-shrink: 0; }
.kcg-file-name { flex: 1; color: #4c4763; overflow: hidden; text-overflow: ellipsis; white-space: nowrap; }
.kcg-link { color: #6d5ef0; cursor: pointer; white-space: nowrap; }
.kcg-empty { padding: 34px 15px; text-align: center; color: #a5a3b8; font-size: 13px; }
.kcg-empty-icon { font-size: 30px; color: #d9d4ec; margin-bottom: 8px; }

// 时间线
.kcg-timeline { padding: 12px 0 4px; }
.kcg-timeline-item { position: relative; padding: 0 0 22px 26px; }
.kcg-timeline-item:before { content: ""; position: absolute; left: 5px; top: 5px; width: 10px; height: 10px; border-radius: 50%; background: #7b6cf0; box-shadow: 0 0 0 4px #efeafd; }
.kcg-timeline-item.green:before { background: #22c07a; box-shadow: 0 0 0 4px #e6f9ef; }
.kcg-timeline-item.gray:before { background: #b9b4cc; box-shadow: 0 0 0 4px #f0eef7; }
.kcg-timeline-item:after { content: ""; position: absolute; left: 9px; top: 19px; bottom: 0; width: 2px; border-radius: 1px; background: #ece7f8; }
.kcg-timeline-item:last-child:after { display: none; }
.kcg-t-text { color: #3f3a55; font-size: 13px; font-weight: 600; }
.kcg-t-operator { display: inline-flex; align-items: center; gap: 7px; color: #6d6782; font-size: 12px; margin-top: 5px; }
.kcg-t-operator :deep(.ant-avatar) { background: #eeeafd; color: #6d5ef0; font-size: 12px; }
.kcg-t-time { color: #a5a3b8; font-size: 12px; margin-top: 4px; }
.kcg-purchase-card { grid-column: 1 / -1; padding-bottom: 0; }
.kcg-purchase-card :deep(.ant-table-wrapper) { overflow-x: auto; }
.kcg-purchase-card :deep(.kcg-pager) { margin: 12px -20px 0; }
.pc-status { display: inline-block; padding: 2px 8px; border-radius: 999px; font-size: 12px; line-height: 18px; background: #f3f4f6; color: #4b5563; }
.pc-status.st-draft { background: #f3f4f6; color: #6b7280; }
.pc-status.st-approving { background: #fff7ed; color: #ea580c; }
.pc-status.st-toShip { background: #fffbeb; color: #d97706; }
.pc-status.st-shipping { background: #efeaff; color: #6d5bd0; }
.pc-status.st-toReceive,
.pc-status.st-domesticArrived,
.pc-status.st-partial { background: #fdf2f8; color: #db2777; }
.pc-status.st-done { background: #ecfdf5; color: #16a34a; }
.pc-status.st-closed { background: #f3f4f6; color: #9ca3af; }
</style>

