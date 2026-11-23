<script lang="ts" setup>
import { computed, reactive, ref } from 'vue';
import { BasicPopup, usePopup, usePopupInner } from '@kingcmaioa/ui/popup';
import { downloadByUrl } from '@kingcmaioa/utils';
import { useMessage } from '@kingcmaioa/hooks';
import { getDownloadUrl } from '#/api/core/common';
import Preview from '#/components/Kingcmaioa/upload/src/Preview.vue';
import { getInfo, getProducts } from '#/api/kcg/supplierCenter';
import ProductDetail from '#/views/kcg/productCenter/Detail.vue';
import { PRODUCT_AUDIT_STATUS_OPTIONS, PRODUCT_STATUS_OPTIONS } from '#/views/kcg/productCenter/helper/options';
import VxSelect from './VxSelect.vue';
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

const AUDIT_LABELS: Record<string, string> = {
  draft: '待提交',
  auditing: '审核中',
  passed: '已通过',
  rejected: '已驳回',
};

const PRECOOP_OPTIONS = [
  { label: '已入池', value: 1 },
  { label: '未入池', value: 0 },
];

const emit = defineEmits(['register', 'edit', 'audit', 'openChange']);
const { createMessage } = useMessage();
function onPopupOpenChange(open: boolean) {
  emit('openChange', open);
}

const info = ref<Recordable>({});
const bankRows = ref<any[]>([]);
const relatedProducts = ref<any[]>([]);
const productsLoading = ref(false);
const productsTotal = ref(0);
const productQuery = reactive({
  keyword: '',
  productAuditStatus: undefined as string | undefined,
  supplierAuditStatus: undefined as string | undefined,
  productStatus: undefined as string | undefined,
  inPreCoop: undefined as number | undefined,
  currentPage: 1,
  pageSize: 10,
});
const filePreviewRef = ref<any>(null);
const downloadingKey = ref('');
const [registerProductDetail, { openPopup: openProductDetail }] = usePopup();

const productColumns = [
  { title: 'SKU', dataIndex: 'skuCode', key: 'skuCode', width: 120 },
  { title: '商品名称', dataIndex: 'productName', key: 'productName', ellipsis: true },
  { title: '条码', dataIndex: 'barcode', key: 'barcode', width: 130 },
  { title: '品牌', dataIndex: 'brand', key: 'brand', width: 100 },
  { title: '商品状态', dataIndex: 'productStatus', key: 'productStatus', width: 90 },
  { title: '供应商审核', key: 'supplierAuditStatus', width: 100 },
  { title: '内部审核', key: 'productAuditStatus', width: 100 },
  { title: '预合作', key: 'inPreCoop', width: 80 },
  { title: '操作', key: 'action', width: 80 },
];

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

const attachCount = computed(() => attachSections.value.reduce((sum, s) => sum + s.files.length, 0));

const title = computed(() => (info.value.supplierName ? `供应商详情 · ${info.value.supplierName}` : '供应商详情'));

const region = computed(() => (info.value.supplierRegion === '海外' ? '海外' : '国内'));
const isOverseas = computed(() => region.value === '海外');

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
/** 合作审核中：详情页展示审核入口，与列表「更多 → 审核」一致 */
const canAudit = computed(() => info.value.supplierStatus === '合作审核中');

function applyInfo(raw: Recordable) {
  info.value = { ...(raw || {}) };
  if (!info.value.id) info.value.id = pickId(info.value);
  bankRows.value = parseJsonList(info.value.bankAccountsJson);
}

async function loadProducts(supplierId?: string) {
  const id = supplierId || pickId(info.value);
  if (!id) {
    relatedProducts.value = [];
    productsTotal.value = 0;
    return;
  }
  productsLoading.value = true;
  try {
    const res: any = await getProducts(id, {
      currentPage: productQuery.currentPage,
      pageSize: productQuery.pageSize,
      keyword: productQuery.keyword || undefined,
      productAuditStatus: productQuery.productAuditStatus || undefined,
      supplierAuditStatus: productQuery.supplierAuditStatus || undefined,
      productStatus: productQuery.productStatus || undefined,
      inPreCoop: productQuery.inPreCoop,
    });
    const data = res?.data || res || {};
    const list = Array.isArray(data) ? data : (data.list || []);
    relatedProducts.value = Array.isArray(list) ? list : [];
    const pagination = data.pagination || {};
    productsTotal.value = Number(pagination.total ?? data.total ?? relatedProducts.value.length) || 0;
  } catch (e) {
    console.warn('[KcgSupplier Detail] products failed', e);
    relatedProducts.value = [];
    productsTotal.value = 0;
  } finally {
    productsLoading.value = false;
  }
}

function onProductSearch() {
  productQuery.currentPage = 1;
  loadProducts();
}

function onProductReset() {
  productQuery.keyword = '';
  productQuery.productAuditStatus = undefined;
  productQuery.supplierAuditStatus = undefined;
  productQuery.productStatus = undefined;
  productQuery.inPreCoop = undefined;
  productQuery.currentPage = 1;
  loadProducts();
}

function onProductPageChange(page: number, pageSize: number) {
  if (pageSize !== productQuery.pageSize) {
    productQuery.pageSize = pageSize;
    productQuery.currentPage = 1;
  } else {
    productQuery.currentPage = page;
  }
  loadProducts();
}

const [registerPopup, { changeLoading, closePopup }] = usePopupInner(init);

function onEdit() {
  emit('edit', { id: pickId(info.value), record: { ...info.value } });
  closePopup();
}

function onAudit() {
  emit('audit', { id: pickId(info.value), record: { ...info.value }, result: 'pass' });
  closePopup();
}

function fileName(f: any) {
  if (!f) return '-';
  if (typeof f === 'string') return f;
  return f.name || f.fileName || f.url || '-';
}
function fileUrl(f: any) {
  if (!f) return '';
  if (typeof f === 'string') return f;
  return f.url || f.fileUrl || f.thumbUrl || '';
}
function fileIdOf(f: any) {
  if (!f || typeof f === 'string') return '';
  return f.fileId || f.id || '';
}
/** 系统统一预览组件（含预览弹窗内下载） */
function openFile(f: any) {
  const url = fileUrl(f);
  const name = fileName(f);
  if (!url && !fileIdOf(f)) {
    createMessage.warning(`无法预览：${name}`);
    return;
  }
  filePreviewRef.value?.init({
    name,
    url,
    fileId: fileIdOf(f) || name,
    fileVersionId: f?.fileVersionId,
  });
}
/** 列表行直接下载 */
async function downloadFile(f: any) {
  const name = fileName(f);
  const id = fileIdOf(f);
  const key = id || fileUrl(f) || name;
  if (!id && !fileUrl(f)) {
    createMessage.warning(`无法下载：${name}`);
    return;
  }
  downloadingKey.value = key;
  try {
    if (id) {
      const res: any = await getDownloadUrl('annex', id);
      const url = res?.data?.url || res?.url;
      if (!url) {
        createMessage.error('获取下载地址失败');
        return;
      }
      downloadByUrl({ fileName: name, url });
    } else {
      downloadByUrl({ fileName: name, url: fileUrl(f) });
    }
  } catch (e: any) {
    createMessage.error(e?.message || '下载失败');
  } finally {
    downloadingKey.value = '';
  }
}
function isDownloading(f: any) {
  const key = fileIdOf(f) || fileUrl(f) || fileName(f);
  return downloadingKey.value === key;
}

async function init(data: { id?: string; record?: Recordable } = {}) {
  relatedProducts.value = [];
  productsTotal.value = 0;
  productQuery.keyword = '';
  productQuery.productAuditStatus = undefined;
  productQuery.supplierAuditStatus = undefined;
  productQuery.productStatus = undefined;
  productQuery.inPreCoop = undefined;
  productQuery.currentPage = 1;
  if (data.record && Object.keys(data.record).length) applyInfo(data.record);
  else applyInfo({});
  const id = data.id || pickId(data.record || {});
  if (!id) return;
  changeLoading(true);
  try {
    const res = await getInfo(id);
    const detail = (res?.data && typeof res.data === 'object' ? res.data : null) || (res && typeof res === 'object' && !res.code ? res : null) || {};
    if (detail && (pickId(detail) || detail.supplierName)) applyInfo(detail);
    await loadProducts(id);
  } catch (e) {
    console.warn('[KcgSupplier Detail] getInfo failed', e);
  } finally { changeLoading(false); }
}

function openRelatedProduct(row: any) {
  const id = row?.id || row?.f_id;
  if (!id) return;
  openProductDetail(true, { id, record: row });
}

const timeline = computed(() => {
  const rows: any[] = [];
  if (info.value.lastModifyTime) rows.push({ text: '供应商资料最近更新', time: fmt(info.value.lastModifyTime), dot: 'green' });
  if (info.value.creatorTime) rows.push({ text: '创建供应商主档', time: fmt(info.value.creatorTime), dot: 'purple' });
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
      <a-button v-if="canAudit" v-auth="'btn_audit'" type="primary" @click="onAudit">审核</a-button>
      <a-button v-auth="'btn_edit'" :type="canAudit ? 'default' : 'primary'" @click="onEdit">编辑</a-button>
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
              <div class="kcg-kv full"><dt>经营范围</dt><dd>{{ info.businessScope || info.bizScope || '-' }}</dd></div>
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
                    <span class="kcg-file-name" :title="fileName(f)" @click="openFile(f)">{{ fileName(f) }}</span>
                    <a class="kcg-link" @click.prevent="openFile(f)">预览</a>
                    <a class="kcg-link" :class="{ disabled: isDownloading(f) }" @click.prevent="downloadFile(f)">
                      {{ isDownloading(f) ? '下载中…' : '下载' }}
                    </a>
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
                <div v-if="t.time" class="kcg-t-time">{{ t.time }}</div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <div class="kcg-card kcg-sec kcg-products">
        <div class="kcg-sec-title">
          关联商品
          <span class="kcg-sec-sub">共 {{ productsTotal }} 个</span>
        </div>
        <div class="kcg-product-filters">
          <a-input
            v-model:value="productQuery.keyword"
            allow-clear
            placeholder="SKU / 名称 / 条码 / 品牌"
            style="width: 200px"
            @press-enter="onProductSearch"
          />
          <VxSelect
            v-model="productQuery.supplierAuditStatus"
            placeholder="供应商审核"
            :options="PRODUCT_AUDIT_STATUS_OPTIONS"
            allow-clear
            style="width: 140px"
          />
          <VxSelect
            v-model="productQuery.productAuditStatus"
            placeholder="内部审核"
            :options="PRODUCT_AUDIT_STATUS_OPTIONS"
            allow-clear
            style="width: 140px"
          />
          <VxSelect
            v-model="productQuery.productStatus"
            placeholder="商品状态"
            :options="PRODUCT_STATUS_OPTIONS"
            allow-clear
            style="width: 130px"
          />
          <VxSelect
            v-model="productQuery.inPreCoop"
            placeholder="预合作"
            :options="PRECOOP_OPTIONS"
            allow-clear
            style="width: 120px"
          />
          <a-button type="primary" @click="onProductSearch">查询</a-button>
          <a-button @click="onProductReset">重置</a-button>
        </div>
        <a-table
          size="small"
          :loading="productsLoading"
          :columns="productColumns"
          :data-source="relatedProducts"
          :pagination="{
            current: productQuery.currentPage,
            pageSize: productQuery.pageSize,
            total: productsTotal,
            showSizeChanger: true,
            showTotal: (t: number) => `共 ${t} 条`,
            pageSizeOptions: ['10', '20', '50'],
          }"
          row-key="id"
          :scroll="{ x: 1100 }"
          @change="(p: any) => onProductPageChange(p.current, p.pageSize)"
        >
          <template #bodyCell="{ column, record }">
            <template v-if="column.key === 'supplierAuditStatus'">
              {{ AUDIT_LABELS[record.supplierAuditStatus || 'draft'] || record.supplierAuditStatus || '待提交' }}
            </template>
            <template v-else-if="column.key === 'productAuditStatus'">
              {{ AUDIT_LABELS[record.productAuditStatus || 'draft'] || record.productAuditStatus || '待提交' }}
            </template>
            <template v-else-if="column.key === 'inPreCoop'">
              <span class="kcg-tag sm" :style="Number(record.inPreCoop) === 1
                ? { color: '#15803d', background: 'rgba(40,199,111,0.14)' }
                : { color: '#8d8aa3', background: 'rgba(165,163,174,0.14)' }">
                {{ Number(record.inPreCoop) === 1 ? '已入池' : '未入池' }}
              </span>
            </template>
            <template v-else-if="column.key === 'action'">
              <a class="kcg-link" @click.prevent="openRelatedProduct(record)">详情</a>
            </template>
          </template>
        </a-table>
        <div v-if="!productsLoading && !relatedProducts.length" class="kcg-empty" style="padding: 20px 15px">
          暂无关联商品，可在供应链商品库中关联本供应商
        </div>
      </div>
    </div>
    <Preview ref="filePreviewRef" :show-download="true" />
    <ProductDetail @register="registerProductDetail" />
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

.kcg-product-filters {
  display: flex; flex-wrap: wrap; gap: 8px; align-items: center; margin: 0 0 12px;
}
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
.kcg-file-name { flex: 1; color: #4c4763; overflow: hidden; text-overflow: ellipsis; white-space: nowrap; cursor: pointer; }
.kcg-file-name:hover { color: #6d5ef0; }
.kcg-link { color: #6d5ef0; cursor: pointer; white-space: nowrap; margin-left: 8px; }
.kcg-link.disabled { opacity: 0.55; pointer-events: none; }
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
.kcg-t-time { color: #a5a3b8; font-size: 12px; margin-top: 4px; }

.kcg-products { margin-top: 14px; }
.kcg-products :deep(.ant-table) { margin-top: 8px; }
</style>

