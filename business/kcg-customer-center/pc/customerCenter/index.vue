<script lang="ts" setup>
import { computed, onMounted, reactive, ref } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import {
  DeleteOutlined,
  PlusOutlined,
  ReloadOutlined,
  SearchOutlined,
  SettingOutlined,
} from '@ant-design/icons-vue';
import { Pagination } from 'ant-design-vue';
import dayjs from 'dayjs';
import { useMessage } from '@kingcmaioa/hooks';
import { useKcgBtnAuth } from '../_shared/useKcgBtnAuth';
import { usePopup } from '@kingcmaioa/ui/popup';
import { batchDelete, del, getList } from '#/api/kcg/customerCenter';
import Form from './Form.vue';
import Detail from './Detail.vue';
import VxSelect from './VxSelect.vue';
import {
  BIZ_REGION_OPTIONS,
  CUSTOMER_SOURCE_OPTIONS,
  CUSTOMER_STATUS_OPTIONS,
  KCG_DICT_CODES,
  labelOf,
  loadDictOptions,
  optionStyleOf,
  withStyleFallback,
  type DictOption,
} from './helper/options';

defineOptions({ name: 'KcgCustomerCenter' });

const route = useRoute();
const router = useRouter();
const { createMessage, createConfirm } = useMessage();
const { btn } = useKcgBtnAuth(['btn_remove', 'btn_batchRemove']);

const loading = ref(false);
const list = ref<any[]>([]);
const selectedRowKeys = ref<string[]>([]);
const total = ref(0);

const customerSourceOptions = ref<DictOption[]>(withStyleFallback(CUSTOMER_SOURCE_OPTIONS));
const bizRegionOptions = ref<DictOption[]>(withStyleFallback(BIZ_REGION_OPTIONS));
const customerStatusOptions = ref<DictOption[]>(withStyleFallback(CUSTOMER_STATUS_OPTIONS));

const [registerForm, { openPopup: openFormPopup }] = usePopup();
const [registerDetail, { openPopup: openDetailPopup }] = usePopup();
const formOpen = ref(false);
const detailOpen = ref(false);
const popupOpen = computed(() => formOpen.value || detailOpen.value);
function onFormOpenChange(v: boolean) { formOpen.value = v; }
function onDetailOpenChange(v: boolean) { detailOpen.value = v; }

const COL_STORAGE_KEY = 'kcg-customer-center-cols-v1';

type ColDef = {
  key: string;
  title: string;
  dataIndex?: string;
  width: number;
  fixed?: 'left' | 'right';
  sortKey?: string;
  hideable?: boolean;
  defaultVisible?: boolean;
};

const allColumnDefs = ref<ColDef[]>([
  { key: 'customer', title: '客户', width: 220, sortKey: 'legalName', hideable: false, defaultVisible: true },
  { key: 'accountNo', title: '客户账户', dataIndex: 'accountNo', width: 120, hideable: true, defaultVisible: true },
  { key: 'companyName', title: '公司账户名', dataIndex: 'companyName', width: 160, hideable: true, defaultVisible: false },
  { key: 'storeCount', title: '门店数', dataIndex: 'storeCount', width: 90, hideable: true, defaultVisible: true },
  { key: 'applyNo', title: '申请编号', dataIndex: 'applyNo', width: 140, sortKey: 'applyNo', hideable: true, defaultVisible: true },
  { key: 'customerSource', title: '来源', width: 100, sortKey: 'customerSource', hideable: true, defaultVisible: true },
  { key: 'bizRegion', title: '区域', width: 90, sortKey: 'bizRegion', hideable: true, defaultVisible: true },
  { key: 'salesOwnerName', title: '负责销售', dataIndex: 'salesOwnerName', width: 110, sortKey: 'salesOwnerName', hideable: true, defaultVisible: true },
  { key: 'federalTaxId', title: 'EIN', dataIndex: 'federalTaxId', width: 120, hideable: true, defaultVisible: false },
  { key: 'customerStatus', title: '状态', width: 100, sortKey: 'customerStatus', hideable: true, defaultVisible: true },
  { key: 'applyDate', title: '申请日期', width: 110, sortKey: 'applyDate', hideable: true, defaultVisible: true },
  { key: 'creatorTime', title: '创建时间', dataIndex: 'creatorTime', width: 140, sortKey: 'creatorTime', hideable: true, defaultVisible: false },
  { key: 'action', title: '操作', width: 220, fixed: 'right', hideable: false, defaultVisible: true },
]);

const visibleColKeys = ref<string[]>(
  allColumnDefs.value.filter((c) => c.defaultVisible !== false).map((c) => c.key),
);
const settingCols = computed(() => allColumnDefs.value);
const lockedColKeys = new Set(['customer', 'action']);

const query = reactive({
  keyword: '',
  customerSource: undefined as string | undefined,
  bizRegion: undefined as string | undefined,
  customerStatus: undefined as string | undefined,
  smCompanyId: (route.query.companyId as string) || undefined,
  currentPage: 1,
  pageSize: 10,
  sidx: 'creatorTime',
  sort: 'desc',
});

function loadColPrefs() {
  try {
    const raw = localStorage.getItem(COL_STORAGE_KEY);
    if (!raw) return;
    const prefs = JSON.parse(raw) as { widths?: Record<string, number>; visible?: string[] };
    if (prefs.widths) {
      allColumnDefs.value.forEach((c) => {
        if (prefs.widths![c.key]) c.width = Number(prefs.widths![c.key]) || c.width;
      });
    }
    if (Array.isArray(prefs.visible) && prefs.visible.length) {
      const allowed = new Set(allColumnDefs.value.map((c) => c.key));
      const next = prefs.visible.filter((k) => allowed.has(k));
      if (!next.includes('customer')) next.unshift('customer');
      if (!next.includes('action')) next.push('action');
      visibleColKeys.value = allColumnDefs.value.map((c) => c.key).filter((k) => next.includes(k));
    }
  } catch {
    /* ignore */
  }
}

function saveColPrefs() {
  const widths: Record<string, number> = {};
  allColumnDefs.value.forEach((c) => {
    widths[c.key] = c.width;
  });
  localStorage.setItem(COL_STORAGE_KEY, JSON.stringify({ widths, visible: visibleColKeys.value }));
}

function onVisibleColsChange(keys: string[]) {
  const set = new Set(keys);
  lockedColKeys.forEach((k) => set.add(k));
  visibleColKeys.value = allColumnDefs.value.map((c) => c.key).filter((k) => set.has(k));
  saveColPrefs();
}

let suppressSortClick = false;
function startResize(e: MouseEvent, key: string) {
  e.preventDefault();
  e.stopPropagation();
  const col = allColumnDefs.value.find((c) => c.key === key);
  if (!col || col.key === 'action') return;
  const startX = e.clientX;
  const startW = col.width;
  let moved = false;
  const onMove = (ev: MouseEvent) => {
    if (Math.abs(ev.clientX - startX) > 2) moved = true;
    col.width = Math.min(480, Math.max(72, startW + (ev.clientX - startX)));
  };
  const onUp = () => {
    document.removeEventListener('mousemove', onMove);
    document.removeEventListener('mouseup', onUp);
    document.body.classList.remove('vx-col-resizing');
    if (moved) {
      suppressSortClick = true;
      setTimeout(() => {
        suppressSortClick = false;
      }, 0);
      saveColPrefs();
    }
  };
  document.body.classList.add('vx-col-resizing');
  document.addEventListener('mousemove', onMove);
  document.addEventListener('mouseup', onUp);
}

const columns = computed(() =>
  allColumnDefs.value
    .filter((c) => visibleColKeys.value.includes(c.key))
    .map((c) => {
      const col: Recordable = {
        title: c.title,
        key: c.key,
        dataIndex: c.dataIndex || c.key,
        width: c.width,
        fixed: c.fixed,
        ellipsis: !['customer', 'customerSource', 'bizRegion', 'customerStatus', 'action'].includes(c.key),
        customHeaderCell: () => ({
          class: c.key === 'action' ? '' : 'vx-resizable-th',
          onMousemove: (e: MouseEvent) => {
            if (c.key === 'action') return;
            const el = e.currentTarget as HTMLElement;
            el.style.cursor = el.getBoundingClientRect().right - e.clientX <= 8 ? 'col-resize' : '';
          },
          onMouseleave: (e: MouseEvent) => {
            (e.currentTarget as HTMLElement).style.cursor = '';
          },
          onMousedown: (e: MouseEvent) => {
            if (c.key === 'action') return;
            if ((e.currentTarget as HTMLElement).getBoundingClientRect().right - e.clientX > 8) return;
            startResize(e, c.key);
          },
          onClick: (e: MouseEvent) => {
            if (suppressSortClick) {
              e.preventDefault();
              e.stopPropagation();
            }
          },
        }),
      };
      if (c.sortKey) {
        col.sorter = true;
        col.sortOrder = query.sidx === c.sortKey ? (query.sort === 'asc' ? 'ascend' : 'descend') : null;
      }
      return col;
    }),
);

const tableScrollX = computed(() =>
  Math.max(1000, columns.value.reduce((s: number, c: any) => s + (Number(c.width) || 120), 60)),
);

const rangeText = computed(() => {
  if (!total.value) return '显示 0 条';
  const start = (query.currentPage - 1) * query.pageSize + 1;
  const end = Math.min(query.currentPage * query.pageSize, total.value);
  return `显示 ${start} 至 ${end} 条（共 ${total.value} 条条目）`;
});

function showTotalText(t: number) {
  return `共 ${t} 条`;
}

function pickId(row: Recordable = {}) {
  return row.id || row.f_id || row.F_ID || '';
}

function formatTime(val: any) {
  if (val == null || val === '') return '-';
  let d: dayjs.Dayjs;
  if (typeof val === 'number' || (/^\d+$/.test(String(val).trim()) && String(val).trim().length >= 10)) {
    const n = Number(val);
    d = dayjs(n < 1e12 ? n * 1000 : n);
  } else {
    d = dayjs(val);
  }
  return d.isValid() ? d.format('YYYY-MM-DD HH:mm') : String(val);
}

function formatDate(val: any) {
  if (val == null || val === '') return '-';
  const d = dayjs(val);
  return d.isValid() ? d.format('YYYY-MM-DD') : String(val);
}

function chipStyle(options: DictOption[], value: any) {
  const s = optionStyleOf(options, value);
  return { color: s.color, background: s.soft };
}

function statusMeta(value: any) {
  const opt = customerStatusOptions.value.find((o) => o.value === value);
  const s = optionStyleOf(customerStatusOptions.value, value);
  return { label: opt?.label || value || '-', tone: s.color, soft: s.soft };
}

async function loadDictBundles() {
  await Promise.all([
    loadDictOptions(KCG_DICT_CODES.customerSource, CUSTOMER_SOURCE_OPTIONS).then((d) => { customerSourceOptions.value = d; }),
    loadDictOptions(KCG_DICT_CODES.bizRegion, BIZ_REGION_OPTIONS).then((d) => { bizRegionOptions.value = d; }),
    loadDictOptions(KCG_DICT_CODES.customerStatus, CUSTOMER_STATUS_OPTIONS).then((d) => { customerStatusOptions.value = d; }),
  ]);
}

async function loadData() {
  loading.value = true;
  try {
    const res = await getList({ ...query });
    const payload = res?.data || res || {};
    list.value = (payload.list || []).map((row: Recordable) => ({ ...row, id: pickId(row) }));
    const page = payload.pagination || {};
    const t = page.total ?? page.records;
    total.value = t != null && t !== '' ? Number(t) : list.value.length;
  } finally {
    loading.value = false;
  }
}

function onFormReload() {
  query.sidx = 'creatorTime';
  query.sort = 'desc';
  query.currentPage = 1;
  loadData();
}

function onTableChange(_pag: any, _filters: any, sorter: any) {
  const s = Array.isArray(sorter) ? sorter[0] : sorter;
  if (s?.order && s?.columnKey) {
    const def = allColumnDefs.value.find((c) => c.key === s.columnKey);
    query.sidx = def?.sortKey || 'creatorTime';
    query.sort = s.order === 'ascend' ? 'asc' : 'desc';
  } else {
    query.sidx = 'creatorTime';
    query.sort = 'desc';
  }
  query.currentPage = 1;
  loadData();
}

function onPageChange(page: number, pageSize: number) {
  if (pageSize !== query.pageSize) {
    query.currentPage = 1;
    query.pageSize = pageSize;
  } else {
    query.currentPage = page;
  }
  loadData();
}

function onSearch() {
  query.currentPage = 1;
  loadData();
}

function onReset() {
  query.keyword = '';
  query.customerSource = undefined;
  query.bizRegion = undefined;
  query.customerStatus = undefined;
  query.currentPage = 1;
  loadData();
}

function onAdd() {
  openFormPopup(true, { companyId: query.smCompanyId || route.query.companyId });
}
function onEdit(record: Recordable) {
  openFormPopup(true, { id: pickId(record) });
}
function onDetail(record: Recordable) {
  openDetailPopup(true, { id: pickId(record) });
}
function goStores(record: Recordable) {
  const id = pickId(record);
  if (!id) {
    createMessage.warning('缺少客户ID');
    return;
  }
  const companyId = record.smCompanyId || record.companyId;
  const q = companyId ? `customerId=${id}&companyId=${companyId}` : `customerId=${id}`;
  router.push(`/kcg/storeMgmt/store/index?${q}`);
}
function goOnboard(record: Recordable) {
  const id = pickId(record);
  if (!id) {
    createMessage.warning('缺少客户ID');
    return;
  }
  router.push(`/kcg/storeMgmt/onboard/index?customerId=${encodeURIComponent(id)}`);
}
function goCredit(record: Recordable) {
  const id = pickId(record);
  if (!id) {
    createMessage.warning('缺少客户ID');
    return;
  }
  router.push(`/kcg/storeMgmt/credit/index?customerId=${encodeURIComponent(id)}`);
}

function onDelete(record: Recordable) {
  createConfirm({
    iconType: 'warning',
    title: '确认删除',
    content: `确定删除客户「${record.legalName || record.dbaName || ''}」吗？`,
    onOk: async () => {
      await del(pickId(record));
      createMessage.success('删除成功');
      loadData();
    },
  });
}

function onBatchDelete() {
  if (!selectedRowKeys.value.length) return;
  createConfirm({
    iconType: 'warning',
    title: '批量删除',
    content: `确定删除选中的 ${selectedRowKeys.value.length} 条记录吗？`,
    onOk: async () => {
      await batchDelete(selectedRowKeys.value);
      selectedRowKeys.value = [];
      createMessage.success('删除成功');
      loadData();
    },
  });
}

onMounted(async () => {
  loadColPrefs();
  await loadDictBundles();
  await loadData();
  // openId / openDetailId：从门店/开户/授信「查看客户」进入，打开详情弹层（非编辑）
  const openDetailId = String(route.query.openDetailId || route.query.openId || '');
  if (openDetailId) {
    openDetailPopup(true, { id: openDetailId });
  }
});
</script>

<template>
  <div class="kingcmaioa-content-wrapper vx-product-page" :class="{ 'kcg-has-popup': popupOpen }">
    <div v-show="!popupOpen" class="kingcmaioa-content-wrapper-center">
      <div class="vx-card vx-toolbar">
        <div class="vx-toolbar-left">
          <a-input
            v-model:value="query.keyword"
            class="vx-search"
            allow-clear
            placeholder="申请号 / 法律名 / DBA / EIN / 销售"
            @press-enter="onSearch"
          >
            <template #prefix><SearchOutlined /></template>
          </a-input>
          <VxSelect
            v-model="query.customerSource"
            class="vx-filter"
            :options="customerSourceOptions"
            placeholder="客户来源"
            allow-clear
            @change="onSearch"
          />
          <VxSelect
            v-model="query.bizRegion"
            class="vx-filter"
            :options="bizRegionOptions"
            placeholder="所属区域"
            allow-clear
            @change="onSearch"
          />
          <VxSelect
            v-model="query.customerStatus"
            class="vx-filter"
            :options="customerStatusOptions"
            placeholder="客户状态"
            allow-clear
            @change="onSearch"
          />
          <a-button @click="onSearch"><SearchOutlined /> 查询</a-button>
          <a-button @click="onReset"><ReloadOutlined /> 重置</a-button>
        </div>
        <div class="vx-toolbar-right">
          <a-button v-if="btn('btn_batchRemove')" danger :disabled="!selectedRowKeys.length" @click="onBatchDelete">
            <DeleteOutlined /> 批量删除
          </a-button>
          <a-button type="primary" class="vx-btn-primary" @click="onAdd">
            <PlusOutlined /> 新增客户
          </a-button>
          <a-dropdown :trigger="['click']" placement="bottomRight">
            <a-tooltip title="列设置">
              <a-button type="text" class="vx-col-setting-btn"><SettingOutlined /></a-button>
            </a-tooltip>
            <template #overlay>
              <div class="vx-col-setting" @click.stop>
                <div class="vx-col-setting-title">显示列</div>
                <a-checkbox-group :value="visibleColKeys" class="vx-col-setting-group" @change="onVisibleColsChange">
                  <a-checkbox
                    v-for="col in settingCols"
                    :key="col.key"
                    :value="col.key"
                    :disabled="lockedColKeys.has(col.key)"
                    class="vx-col-setting-item"
                  >
                    {{ col.title }}
                  </a-checkbox>
                </a-checkbox-group>
              </div>
            </template>
          </a-dropdown>
        </div>
      </div>

      <div class="kingcmaioa-content-wrapper-content vx-table-panel">
        <div class="vx-table-scroll">
          <a-table
            :columns="columns"
            :data-source="list"
            :loading="loading"
            :pagination="false"
            row-key="id"
            :row-selection="{ selectedRowKeys, onChange: (keys: string[]) => (selectedRowKeys = keys) }"
            :scroll="{ x: tableScrollX }"
            @change="onTableChange"
          >
            <template #bodyCell="{ column, record }">
              <div v-if="column.key === 'customer'" class="vx-name-cell" @click.stop="onDetail(record)">
                <div class="vx-name">{{ record.legalName || '-' }}</div>
                <div class="vx-sub">{{ record.dbaName || '无DBA' }}</div>
              </div>
              <a v-else-if="column.key === 'accountNo'" class="vx-link" @click.stop="goStores(record)">{{ record.accountNo || '-' }}</a>
              <a v-else-if="column.key === 'companyName'" class="vx-link" @click.stop="onDetail(record)">{{ record.companyName || '-' }}</a>
              <a v-else-if="column.key === 'storeCount'" class="vx-link" @click.stop="goStores(record)">{{ record.storeCount ?? 0 }} 家</a>
              <span v-else-if="column.key === 'customerSource'" class="vx-chip" :style="chipStyle(customerSourceOptions, record.customerSource)">
                <span class="vx-chip-dot" :style="{ background: optionStyleOf(customerSourceOptions, record.customerSource).color }" />
                {{ labelOf(customerSourceOptions, record.customerSource) }}
              </span>
              <span v-else-if="column.key === 'bizRegion'" class="vx-chip" :style="chipStyle(bizRegionOptions, record.bizRegion)">
                <span class="vx-chip-dot" :style="{ background: optionStyleOf(bizRegionOptions, record.bizRegion).color }" />
                {{ labelOf(bizRegionOptions, record.bizRegion) }}
              </span>
              <span
                v-else-if="column.key === 'customerStatus'"
                class="vx-status"
                :style="{ color: statusMeta(record.customerStatus).tone, background: statusMeta(record.customerStatus).soft }"
              >
                {{ statusMeta(record.customerStatus).label }}
              </span>
              <span v-else-if="column.key === 'applyDate'" class="vx-muted-num">{{ formatDate(record.applyDate) }}</span>
              <span v-else-if="column.key === 'creatorTime'" class="vx-muted-num">{{ formatTime(record.creatorTime) }}</span>
              <a-space v-else-if="column.key === 'action'" :size="8">
                <a class="vx-link" @click.stop="onDetail(record)">详情</a>
                <a class="vx-link" @click.stop="onEdit(record)">编辑</a>
                <a v-if="btn('btn_remove')" class="vx-link vx-danger" @click.stop="onDelete(record)">删除</a>
                <a-dropdown>
                  <a class="vx-link" @click.stop>更多</a>
                  <template #overlay>
                    <a-menu>
                      <a-menu-item @click="goStores(record)">查看门店</a-menu-item>
                      <a-menu-item @click="goOnboard(record)">开户申请</a-menu-item>
                      <a-menu-item @click="goCredit(record)">信用申请</a-menu-item>
                    </a-menu>
                  </template>
                </a-dropdown>
              </a-space>
            </template>
          </a-table>
        </div>
        <div class="vx-page-footer">
          <div class="vx-footer-tip">{{ rangeText }}</div>
          <Pagination
            v-model:current="query.currentPage"
            v-model:page-size="query.pageSize"
            class="vx-pagination"
            :total="total"
            size="small"
            :show-size-changer="true"
            :show-quick-jumper="true"
            :page-size-options="['7', '10', '20', '50']"
            :show-total="showTotalText"
            @change="onPageChange"
          />
        </div>
      </div>
    </div>
    <Form @register="registerForm" @reload="onFormReload" @open-change="onFormOpenChange" />
    <Detail @register="registerDetail" @open-change="onDetailOpenChange" />
  </div>
</template>

<style scoped lang="scss">
@import './helper/vx-select.scss';

.vx-product-page {
  --vx-primary: #7367f0;
  --vx-border: #ebe9f1;
  --vx-page-bg: #f5f5f9;
  position: relative;
  height: 100%;
  padding: 12px 14px 14px;
  overflow: hidden;
  background: var(--vx-page-bg);
  &.kcg-has-popup {
    padding: 0;
  }
  :deep(.kingcmaioa-content-wrapper-center) {
    display: flex;
    flex-direction: column;
    height: 100%;
    min-height: 0;
    overflow: hidden;
    gap: 12px;
    background: transparent;
  }
  :deep(.kingcmaioa-content-wrapper-content) {
    background: transparent !important;
  }
}
.vx-card {
  background: #fff;
  border: 1px solid var(--vx-border);
  border-radius: 10px;
  box-shadow: 0 2px 12px rgba(75, 70, 92, 0.04);
}
.vx-toolbar {
  display: flex;
  flex-shrink: 0;
  justify-content: space-between;
  gap: 12px;
  flex-wrap: wrap;
  padding: 14px 16px;
}
.vx-toolbar-left,
.vx-toolbar-right {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
  align-items: center;
}
.vx-search { width: 280px; }
.vx-filter { width: 140px; }
.vx-btn-primary {
  background: var(--vx-primary) !important;
  border-color: var(--vx-primary) !important;
}
.vx-col-setting-btn {
  width: 32px;
  height: 32px;
  padding: 0 !important;
  color: #6f6b7d !important;
}
.vx-col-setting {
  min-width: 168px;
  max-height: 420px;
  overflow: auto;
  padding: 10px 12px;
  background: #fff;
  border-radius: 8px;
  box-shadow: 0 6px 16px rgba(0, 0, 0, 0.08);
}
.vx-col-setting-title {
  margin-bottom: 8px;
  font-size: 12px;
  font-weight: 600;
  color: #a5a3ae;
}
.vx-col-setting-group {
  display: flex;
  flex-direction: column;
  gap: 6px;
}
.vx-col-setting-item { margin-inline-start: 0 !important; }
.vx-table-panel {
  flex: 1;
  min-height: 0;
  display: flex;
  flex-direction: column;
  background: #fff !important;
  border: 1px solid var(--vx-border);
  border-radius: 10px;
  overflow: hidden;
}
.vx-table-scroll {
  flex: 1;
  min-height: 0;
  overflow: auto;
  padding: 0 4px;
}
.vx-name-cell { cursor: pointer; }
.vx-link { color: #6d5ae6; cursor: pointer; }
.vx-danger { color: #dc2626 !important; }
.vx-name {
  font-weight: 600;
  color: #7367f0;
}
.vx-sub {
  font-size: 12px;
  color: #a5a3ae;
}
.vx-chip {
  display: inline-flex;
  align-items: center;
  gap: 6px;
  padding: 2px 8px;
  border-radius: 4px;
  font-size: 12px;
}
.vx-chip-dot {
  width: 6px;
  height: 6px;
  border-radius: 50%;
}
.vx-status {
  display: inline-block;
  padding: 2px 10px;
  border-radius: 4px;
  font-size: 12px;
  font-weight: 600;
}
.vx-muted-num { color: #6f6b7d; }
.vx-icon-btn { color: #6f6b7d !important; }
.vx-page-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 10px 16px;
  border-top: 1px solid var(--vx-border);
}
.vx-footer-tip {
  font-size: 12px;
  color: #a5a3ae;
}
:deep(.vx-resizable-th) { position: relative; user-select: none; }
</style>
