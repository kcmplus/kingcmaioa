<script lang="ts" setup>
import { computed, onMounted, reactive, ref } from 'vue';
import { DownOutlined, SearchOutlined } from '@ant-design/icons-vue';
import { useMessage, usePermission } from '@kingcmaioa/hooks';
import { usePopup } from '@kingcmaioa/ui/popup';
import { BasicModal, useModal } from '@kingcmaioa/ui/modal';
import { getAuthMediaUrl } from '#/utils/kingcmaioa';
import {
  audit,
  batchAudit,
  batchChangeStatus,
  batchDelete,
  del,
  getList,
  update,
} from '#/api/kcg/supplierCenter';
import Form from './Form.vue';
import Detail from './Detail.vue';
import VxSelect from './VxSelect.vue';
import KcgListPager from '../_shared/KcgListPager.vue';
import {
  CURRENCY_OPTIONS,
  KCG_DICT_CODES,
  MAIN_CATEGORY_OPTIONS,
  QUAL_OPTIONS,
  SUPPLIER_REGION_OPTIONS,
  SUPPLIER_STATUS_OPTIONS,
  SUPPLIER_TYPE_OPTIONS,
  areaDisplayText,
  formatTime,
  loadDictOptions,
  optionStyleOf,
  splitFlags,
  withStyleFallback,
  type DictOption,
} from './helper/options';

defineOptions({ name: 'KcgSupplierCenter' });

const { createMessage, createConfirm } = useMessage();
/** 按钮权限：与菜单 base_module_button.f_en_code 对应，可在角色权限里勾选 */
const { hasBtnP } = usePermission();

/** 本页用到的全部按钮编码，用于判断权限数据是否已下发 */
const ALL_BTN_CODES = [
  'btn_detail', 'btn_edit', 'btn_remove', 'btn_add', 'btn_import', 'btn_export',
  'btn_submit', 'btn_audit', 'btn_withdraw', 'btn_suspend', 'btn_restore', 'btn_reapply', 'btn_terminate',
  'btn_batchSubmit', 'btn_batchAudit', 'btn_batchWithdraw', 'btn_batchSuspend',
  'btn_batchRestore', 'btn_batchReapply', 'btn_batchTerminate', 'btn_batchRemove',
];

/**
 * 该菜单是否下发了按钮权限。
 * 未下发（菜单未配 base_module_button / 角色未授权）时按「全部可见」处理，
 * 避免「修改、审核」等按钮因权限数据缺失而整体不显示；
 * 一旦配置了任意一个按钮权限，则严格按逐个编码校验。
 */
const btnAuthEnabled = computed(() => ALL_BTN_CODES.some((code) => hasBtnP(code)));
function btn(code: string) {
  if (!btnAuthEnabled.value) return true;
  return hasBtnP(code);
}

/** 详情/编辑/删除始终行内展示，这里只判断「更多」里是否有可用操作 */
function hasMore(row: any = {}) {
  const s = row.supplierStatus;
  return [
    btn('btn_submit') && (!s || s === '建联中'),
    btn('btn_audit') && s === '合作审核中',
    btn('btn_withdraw') && s === '合作审核中',
    btn('btn_suspend') && s === '合作中',
    btn('btn_restore') && s === '暂停合作',
    btn('btn_reapply') && s === '已终止',
    btn('btn_terminate') && (s === '合作中' || s === '暂停合作'),
  ].some(Boolean);
}

const loading = ref(false);
const list = ref<any[]>([]);
/** 表格多选主键（供应商 id） */
const selectedRowKeys = ref<string[]>([]);
const total = ref(0);
const activeStatus = ref('all');

const STATUS_TABS = [
  { key: 'all', label: '全部供应商' },
  { key: '建联中', label: '建联中' },
  { key: '合作审核中', label: '合作审核中' },
  { key: '合作中', label: '合作中' },
  { key: '暂停合作', label: '暂停合作' },
  { key: '已终止', label: '已终止' },
];
const counts = reactive<Record<string, number>>({ all: 0, '建联中': 0, '合作审核中': 0, '合作中': 0, '暂停合作': 0, '已终止': 0 });

const regionOptions = ref<DictOption[]>(withStyleFallback(SUPPLIER_REGION_OPTIONS));
const supplierTypeOptions = ref<DictOption[]>(withStyleFallback(SUPPLIER_TYPE_OPTIONS));
const qualOptions = ref<DictOption[]>(withStyleFallback(QUAL_OPTIONS));
const statusOptions = ref<DictOption[]>(withStyleFallback(SUPPLIER_STATUS_OPTIONS));
const categoryOptions = ref<DictOption[]>(withStyleFallback(MAIN_CATEGORY_OPTIONS));
const currencyOptions = ref<DictOption[]>(withStyleFallback(CURRENCY_OPTIONS));

/** 内部负责人显示名/头像缓存：id -> 用户对象 */
const userMap = reactive<Record<string, any>>({});
async function resolveUserNames(ids: (string | undefined)[]) {
  const list = [...new Set(ids.filter((id): id is string => !!id && !userMap[id]))];
  if (!list.length) return;
  try {
    const { resolveUsersByIds } = await import('#/utils/userDisplay');
    const users = await resolveUsersByIds(list);
    users.forEach((u: any) => { if (u?.id) userMap[u.id] = u; });
    // 反查不到的 id 用原文占位，避免空白
    list.forEach((id) => { if (!userMap[id]) userMap[id] = { id, realName: id }; });
  } catch { /* 显示原文 */ }
}
function userOf(id?: string) {
  return (id && userMap[String(id)]) || null;
}
function userLabel(id?: string) {
  if (!id) return '-';
  const u = userOf(id);
  if (!u) return String(id);
  return u.realName || u.userName || (u.fullName || '').split('/')[0] || String(id);
}
function userAvatar(id?: string) {
  const icon = userOf(id)?.headIcon;
  if (!icon) return undefined;
  try {
    return getAuthMediaUrl(icon);
  } catch {
    return icon;
  }
}

/** 下拉框全部走基础数据维护，编码见 KCG_DICT_CODES，取不到时用本地兜底 */
async function loadFilterDicts() {
  await Promise.all([
    loadDictOptions(KCG_DICT_CODES.supplierType, SUPPLIER_TYPE_OPTIONS).then((d) => { supplierTypeOptions.value = d; }),
    loadDictOptions(KCG_DICT_CODES.qualification, QUAL_OPTIONS).then((d) => { qualOptions.value = d; }),
    loadDictOptions(KCG_DICT_CODES.supplierStatus, SUPPLIER_STATUS_OPTIONS).then((d) => { statusOptions.value = d; }),
    loadDictOptions(KCG_DICT_CODES.mainCategory, MAIN_CATEGORY_OPTIONS).then((d) => { categoryOptions.value = d; }),
    loadDictOptions(KCG_DICT_CODES.currency, CURRENCY_OPTIONS).then((d) => { currencyOptions.value = d; }),
  ]);
}

const [registerForm, { openPopup: openFormPopup }] = usePopup();
const [registerDetail, { openPopup: openDetailPopup, closePopup: closeDetailPopup }] = usePopup();
/** 弹层打开时隐藏列表，避免滚到底露出底层表格 */
const formOpen = ref(false);
const detailOpen = ref(false);
const popupOpen = computed(() => formOpen.value || detailOpen.value);
function onFormOpenChange(v: boolean) { formOpen.value = v; }
function onDetailOpenChange(v: boolean) { detailOpen.value = v; }

const query = reactive({
  keyword: '',
  supplierRegion: undefined as string | undefined,
  supplierType: undefined as string | undefined,
  qualification: undefined as string | undefined,
  owner: undefined as string | undefined,
  currentPage: 1,
  pageSize: 10,
});

const COL_STORAGE_KEY = 'kcg-supplier-center-col-widths';
const colDefs = ref([
  { key: 'supplierCode', title: '供应商编码', dataIndex: 'supplierCode', width: 110 },
  { key: 'supplierName', title: '供应商名称', dataIndex: 'supplierName', width: 220, ellipsis: true },
  { key: 'supplierRegion', title: '区域', dataIndex: 'supplierRegion', width: 80 },
  { key: 'provinceCityDistrict', title: '省/市/区', dataIndex: 'provinceCityDistrict', width: 160 },
  { key: 'brand', title: '品牌', dataIndex: 'brand', width: 110 },
  { key: 'supplierType', title: '供应商类型', dataIndex: 'supplierType', width: 100 },
  { key: 'mainCategory', title: '主营品类', dataIndex: 'mainCategory', width: 110 },
  { key: 'contactName', title: '主要联系人', dataIndex: 'contactName', width: 110 },
  { key: 'currency', title: '结算币种', dataIndex: 'currency', width: 90 },
  { key: 'buyerOwner', title: '内部负责人', dataIndex: 'buyerOwner', width: 100 },
  { key: 'qualification', title: '资质状态', dataIndex: 'qualification', width: 100 },
  { key: 'majorFoodSafetyIssue', title: '重大食品安全问题', dataIndex: 'majorFoodSafetyIssue', width: 180 },
  { key: 'supplierStatus', title: '合作状态', dataIndex: 'supplierStatus', width: 115 },
  { key: 'creatorTime', title: '更新时间', dataIndex: 'creatorTime', width: 150 },
  { key: 'action', title: '操作', dataIndex: 'action', width: 280, fixed: 'right' as const },
]);

try {
  const saved = JSON.parse(localStorage.getItem(COL_STORAGE_KEY) || '{}');
  colDefs.value.forEach((c) => {
    const w = Number(saved[c.key]);
    if (Number.isFinite(w) && w >= 60 && w <= 600) c.width = w;
  });
} catch { /* ignore */ }

function saveColWidths() {
  const map: Record<string, number> = {};
  colDefs.value.forEach((c) => { map[c.key] = c.width; });
  try { localStorage.setItem(COL_STORAGE_KEY, JSON.stringify(map)); } catch { /* ignore */ }
}

let suppressSortClick = false;
function startResize(e: MouseEvent, key: string) {
  e.preventDefault();
  e.stopPropagation();
  const col = colDefs.value.find((c) => c.key === key);
  if (!col) return;
  const startX = e.clientX;
  const startW = col.width;
  let moved = false;
  document.body.classList.add('kcg-col-resizing');
  const onMove = (ev: MouseEvent) => {
    if (Math.abs(ev.clientX - startX) > 2) moved = true;
    col.width = Math.min(600, Math.max(60, startW + (ev.clientX - startX)));
  };
  const onUp = () => {
    document.removeEventListener('mousemove', onMove);
    document.removeEventListener('mouseup', onUp);
    document.body.classList.remove('kcg-col-resizing');
    if (moved) {
      suppressSortClick = true;
      setTimeout(() => { suppressSortClick = false; }, 0);
      saveColWidths();
    }
  };
  document.addEventListener('mousemove', onMove);
  document.addEventListener('mouseup', onUp);
}

const columns = computed(() =>
  colDefs.value.map((c) => ({
    ...c,
    customHeaderCell: () => ({
      class: 'kcg-resizable-th',
      onMousemove: (e: MouseEvent) => {
        const el = e.currentTarget as HTMLElement;
        const near = el.getBoundingClientRect().right - e.clientX <= 8;
        el.style.cursor = near ? 'col-resize' : '';
      },
      onMouseleave: (e: MouseEvent) => { (e.currentTarget as HTMLElement).style.cursor = ''; },
      onMousedown: (e: MouseEvent) => {
        const el = e.currentTarget as HTMLElement;
        if (el.getBoundingClientRect().right - e.clientX > 8) return;
        startResize(e, c.key);
      },
      onClick: (e: MouseEvent) => {
        if (suppressSortClick) { e.preventDefault(); e.stopPropagation(); }
      },
    }),
  })),
);
const tableScrollX = computed(() => colDefs.value.reduce((s, c) => s + c.width, 0));

function pickId(row: any = {}) { return row.id || row.f_id || ''; }
function tagOf(opts: DictOption[], v?: string) {
  const s = optionStyleOf(opts, v);
  return { color: s.tone || s.color, background: s.soft };
}
const regionTag = (v?: string) => tagOf(regionOptions.value, v);
const qualTag = (v?: string) => tagOf(qualOptions.value, v);
const statusTag = (v?: string) => tagOf(statusOptions.value, v);
/** 与编辑下拉（基础数据配的背景色/字体色）同色 */
const typeTag = (v?: string) => tagOf(supplierTypeOptions.value, v);
const categoryTag = (v?: string) => tagOf(categoryOptions.value, v);
const currencyTag = (v?: string) => tagOf(currencyOptions.value, v);

function baseParams() {
  return {
    keyword: query.keyword || undefined,
    supplierRegion: query.supplierRegion || undefined,
    supplierType: query.supplierType || undefined,
    qualification: query.qualification || undefined,
    owner: query.owner || undefined,
    currentPage: query.currentPage,
    pageSize: query.pageSize,
  };
}

// 各状态数量从后端实时统计：每个状态请求 1 条取总数
async function loadCounts() {
  const jobs = STATUS_TABS.map(async (t) => {
    try {
      const res = await getList({
        ...baseParams(),
        currentPage: 1,
        pageSize: 1,
        supplierStatus: t.key === 'all' ? undefined : t.key,
      });
      const payload = (res as any)?.data || (res as any) || {};
      counts[t.key] = Number(payload?.pagination?.total ?? payload?.total ?? payload?.totalCount ?? (Array.isArray(payload.list) ? payload.list.length : 0)) || 0;
    } catch {
      counts[t.key] = 0;
    }
  });
  await Promise.all(jobs);
}

async function loadData() {
  loading.value = true;
  try {
    const res = await getList({
      ...baseParams(),
      supplierStatus: activeStatus.value === 'all' ? undefined : activeStatus.value,
    }).catch(() => null);
    const payload = (res as any)?.data || (res as any) || {};
    const rows = payload.list || [];
    // 只展示后端真实数据；统一补齐 id，供表格多选 row-key 使用
    list.value = (Array.isArray(rows) ? rows : []).map((r: any) => {
      const id = r?.id || r?.f_id || '';
      return id && !r.id ? { ...r, id } : r;
    });
    selectedRowKeys.value = [];
    const pg = payload?.pagination || {};
    total.value = Number(pg.total ?? payload?.total ?? payload?.totalCount ?? list.value.length) || 0;
    if (activeStatus.value === 'all') counts.all = total.value;
    else counts[activeStatus.value] = total.value;
    resolveUserNames(list.value.map((r: any) => r.buyerOwner));
  } finally { loading.value = false; }
  loadCounts();
}

function onSearch() { query.currentPage = 1; loadData(); }
function onPageChange(page: number, pageSize: number) {
  if (pageSize !== query.pageSize) {
    query.pageSize = pageSize;
    query.currentPage = 1;
  } else {
    query.currentPage = page;
  }
  loadData();
}
function onReset() {
  query.keyword = ''; query.supplierRegion = undefined;
  query.supplierType = undefined; query.qualification = undefined; query.owner = undefined;
  onSearch();
}
function onAdd() { openFormPopup(true, {}); }
function onEdit(row: any) { openFormPopup(true, { id: pickId(row), record: { ...row } }); }
function onDetail(row: any) { openDetailPopup(true, { id: pickId(row), record: { ...row } }); }
function onDetailEdit(data: { id?: string; record?: Recordable }) {
  closeDetailPopup();
  openFormPopup(true, { id: data.id, record: data.record });
}
function onDetailAudit(data: { id?: string; record?: Recordable; result?: 'pass' | 'reject' }) {
  closeDetailPopup();
  onAudit(data.record || { id: data.id }, data.result || 'pass');
}
function onDelete(row: any) {
  createConfirm({
    iconType: 'warning', title: '删除供应商',
    content: `确认删除「${row.supplierName || row.supplierCode}」吗？删除后不可恢复。`,
    onOk: async () => {
      const id = pickId(row);
      if (id) await del(id);
      createMessage.success('已删除');
      selectedRowKeys.value = selectedRowKeys.value.filter((k) => k !== id);
      loadData();
    },
  });
}
function onRestore(row: any) {
  createConfirm({
    iconType: 'warning', title: '恢复合作',
    content: `确认恢复与「${row.supplierName || row.supplierCode}」的合作吗？`,
    onOk: async () => { await changeStatus(row, '合作中', '已恢复合作'); },
  });
}
function onReapply(row: any) {
  createConfirm({
    iconType: 'warning', title: '重新申请合作',
    content: `确认将「${row.supplierName || row.supplierCode}」退回建联中并发起新的合作申请吗？`,
    onOk: async () => { await changeStatus(row, '建联中', '已重新申请合作，请编辑后提交审核'); },
  });
}
function onSuspend(row: any) {
  createConfirm({
    iconType: 'warning', title: '暂停合作',
    content: `确认暂停与「${row.supplierName || row.supplierCode}」的合作吗？暂停后可随时恢复。`,
    onOk: async () => { await changeStatus(row, '暂停合作', '已暂停合作'); },
  });
}
function onTerminate(row: any) {
  createConfirm({
    iconType: 'error', title: '终止合作',
    content: `确认终止与「${row.supplierName || row.supplierCode}」的合作吗？终止后如需继续合作，可重新申请。`,
    onOk: async () => { await changeStatus(row, '已终止', '已终止合作'); },
  });
}
function onWithdraw(row: any) {
  createConfirm({
    iconType: 'warning', title: '撤回审核',
    content: `确认撤回「${row.supplierName || row.supplierCode}」的合作审核吗？`,
    onOk: async () => { await changeStatus(row, '建联中', '已撤回审核'); },
  });
}
function onSubmit(row: any) {
  createConfirm({
    iconType: 'warning', title: '提交合作审核',
    content: `确认将「${row.supplierName}」提交合作审核吗？`,
    onOk: async () => { await changeStatus(row, '合作审核中', '已提交审核'); },
  });
}

/** 单条状态流转：走 update 持久化 */
async function changeStatus(row: any, supplierStatus: string, successMsg: string) {
  await update({ ...row, id: pickId(row), supplierStatus });
  createMessage.success(successMsg);
  loadData();
}

/** 当前勾选行（按 id 反查列表） */
function selectedRows() {
  const set = new Set(selectedRowKeys.value);
  return list.value.filter((r) => set.has(pickId(r)));
}

/** 按状态过滤勾选行，无匹配时提示并返回 null */
function pickSelectedByStatus(allowFrom: string[], tip: string): string[] | null {
  if (!selectedRowKeys.value.length) {
    createMessage.warning('请先勾选供应商');
    return null;
  }
  const ids = selectedRows()
    .filter((r) => {
      const st = r.supplierStatus || '建联中';
      return allowFrom.includes(st);
    })
    .map((r) => pickId(r))
    .filter(Boolean);
  if (!ids.length) {
    createMessage.warning(tip);
    return null;
  }
  return ids;
}

/** 通用批量状态变更 */
async function runBatchChangeStatus(opts: {
  title: string;
  content: string;
  targetStatus: string;
  allowFrom: string[];
  emptyTip: string;
  iconType?: 'warning' | 'error';
}) {
  const ids = pickSelectedByStatus(opts.allowFrom, opts.emptyTip);
  if (!ids) return;
  createConfirm({
    iconType: opts.iconType || 'warning',
    title: opts.title,
    content: `${opts.content}（符合条件 ${ids.length} 条）`,
    onOk: async () => {
      const res = await batchChangeStatus({
        ids,
        supplierStatus: opts.targetStatus,
        allowFrom: opts.allowFrom,
      });
      createMessage.success((res as any)?.msg || (res as any)?.message || `已处理 ${ids.length} 条`);
      selectedRowKeys.value = [];
      loadData();
    },
  });
}

function onBatchSubmit() {
  runBatchChangeStatus({
    title: '批量提交审核',
    content: '确认将选中且处于「建联中」的供应商提交合作审核吗？',
    targetStatus: '合作审核中',
    allowFrom: ['建联中'],
    emptyTip: '选中项中没有「建联中」的供应商',
  });
}
function onBatchWithdraw() {
  runBatchChangeStatus({
    title: '批量撤回审核',
    content: '确认撤回选中且处于「合作审核中」的供应商审核吗？',
    targetStatus: '建联中',
    allowFrom: ['合作审核中'],
    emptyTip: '选中项中没有「合作审核中」的供应商',
  });
}
function onBatchSuspend() {
  runBatchChangeStatus({
    title: '批量暂停合作',
    content: '确认暂停选中且处于「合作中」的供应商吗？',
    targetStatus: '暂停合作',
    allowFrom: ['合作中'],
    emptyTip: '选中项中没有「合作中」的供应商',
  });
}
function onBatchTerminate() {
  runBatchChangeStatus({
    title: '批量终止合作',
    content: '确认终止选中且处于「合作中 / 暂停合作」的供应商吗？',
    targetStatus: '已终止',
    allowFrom: ['合作中', '暂停合作'],
    emptyTip: '选中项中没有可终止的供应商',
    iconType: 'error',
  });
}
function onBatchRestore() {
  runBatchChangeStatus({
    title: '批量恢复合作',
    content: '确认恢复选中且处于「暂停合作」的供应商吗？',
    targetStatus: '合作中',
    allowFrom: ['暂停合作'],
    emptyTip: '选中项中没有「暂停合作」的供应商',
  });
}
function onBatchReapply() {
  runBatchChangeStatus({
    title: '批量重新申请合作',
    content: '确认将选中且处于「已终止」的供应商退回建联中吗？',
    targetStatus: '建联中',
    allowFrom: ['已终止'],
    emptyTip: '选中项中没有「已终止」的供应商',
  });
}
function onBatchDelete() {
  if (!selectedRowKeys.value.length) {
    createMessage.warning('请先勾选供应商');
    return;
  }
  createConfirm({
    iconType: 'error',
    title: '批量删除',
    content: `确认删除选中的 ${selectedRowKeys.value.length} 个供应商吗？删除后不可恢复。`,
    onOk: async () => {
      await batchDelete([...selectedRowKeys.value]);
      createMessage.success('已删除');
      selectedRowKeys.value = [];
      loadData();
    },
  });
}

const [registerAuditModal, { openModal: openAuditModal, closeModal: closeAuditModal }] = useModal();
const auditResult = ref<'pass' | 'reject'>('pass');
const auditComment = ref('');
const auditRow = ref<any>(null);
/** 审核弹窗模式：单条 / 批量 */
const auditMode = ref<'single' | 'batch'>('single');
const auditBatchIds = ref<string[]>([]);

function onAudit(row: any, result: 'pass' | 'reject' = 'pass') {
  auditMode.value = 'single';
  auditRow.value = row;
  auditBatchIds.value = [];
  auditResult.value = result;
  auditComment.value = '';
  openAuditModal(true);
}
function onBatchAudit() {
  const ids = pickSelectedByStatus(['合作审核中'], '选中项中没有「合作审核中」的供应商');
  if (!ids) return;
  auditMode.value = 'batch';
  auditRow.value = null;
  auditBatchIds.value = ids;
  auditResult.value = 'pass';
  auditComment.value = '';
  openAuditModal(true);
}
async function confirmAudit() {
  const pass = auditResult.value === 'pass';
  const comment = auditComment.value || undefined;
  if (auditMode.value === 'batch') {
    if (!auditBatchIds.value.length) { closeAuditModal(); return; }
    const res = await batchAudit({ ids: auditBatchIds.value, pass, comment });
    createMessage.success((res as any)?.msg || (res as any)?.message || (pass ? '批量审核通过' : '批量已驳回'));
    selectedRowKeys.value = [];
  } else {
    if (!auditRow.value) { closeAuditModal(); return; }
    const id = pickId(auditRow.value);
    const res = await audit(id, { pass, comment });
    createMessage.success((res as any)?.message || (pass ? '审核通过，供应商已进入合作中' : '已驳回，供应商退回建联中'));
  }
  closeAuditModal();
  loadData();
}

/** 审核弹窗标题与描述 */
const auditModalTitle = computed(() => (auditMode.value === 'batch' ? '批量合作审核' : '合作审核'));
const auditModalDesc = computed(() => {
  if (auditMode.value === 'batch') {
    return `已选符合条件 ${auditBatchIds.value.length} 个供应商（仅处理「合作审核中」）`;
  }
  return `供应商：${auditRow.value?.supplierName || '-'}（${auditRow.value?.supplierCode || '-'}）`;
});

onMounted(() => { loadFilterDicts(); loadData(); });
</script>

<template>
  <div class="kcg-page" :class="{ 'kcg-has-popup': popupOpen }">
    <div v-show="!popupOpen" class="kcg-list-layer">
      <div class="kcg-card kcg-toolbar">
        <div class="kcg-f keyword"><label>关键词搜索</label><a-input v-model:value="query.keyword" placeholder="名称 / 编码 / 简称 / 联系人 / 手机" @press-enter="onSearch"><template #prefix><SearchOutlined /></template></a-input></div>
        <div class="kcg-f"><label>供应商区域</label><VxSelect v-model="query.supplierRegion" placeholder="全部区域" :options="regionOptions" allow-clear /></div>
        <div class="kcg-f"><label>供应商类型</label><VxSelect v-model="query.supplierType" placeholder="全部类型" :options="supplierTypeOptions" allow-clear /></div>
        <div class="kcg-f"><label>资质状态</label><VxSelect v-model="query.qualification" placeholder="全部状态" :options="qualOptions" allow-clear /></div>
        <div class="kcg-f"><label>内部负责人</label><kingcmaioa-user-select v-model:value="query.owner" placeholder="全部负责人" :allow-clear="true" /></div>
        <div class="kcg-actions">
          <a-button type="primary" @click="onSearch">查询</a-button><a-button @click="onReset">重置</a-button>
        </div>
      </div>

      <div class="kcg-card kcg-tabs">
        <div class="kcg-tab-list">
        <button v-for="t in STATUS_TABS" :key="t.key" class="kcg-tab" :class="{ active: activeStatus === t.key }" @click="activeStatus = t.key; onSearch();">
          {{ t.label }}（{{ counts[t.key] ?? 0 }}）
        </button>
        </div>
        <div class="kcg-actions head kcg-head-btns">
          <!-- 排版：已选数量 → 批量操作（下拉收纳）→ 导入/导出 → 新增（主操作，最右） -->
          <span v-if="selectedRowKeys.length" class="kcg-batch-chip">已选 {{ selectedRowKeys.length }}</span>
          <a-dropdown :trigger="['click']" placement="bottomRight">
            <a-button :disabled="!selectedRowKeys.length">
              批量操作
              <DownOutlined />
            </a-button>
            <template #overlay>
              <a-menu class="kcg-batch-menu">
                <a-menu-item v-if="btn('btn_batchSubmit')" :disabled="!selectedRowKeys.length" @click="onBatchSubmit">批量提交审核</a-menu-item>
                <a-menu-item v-if="btn('btn_batchAudit')" :disabled="!selectedRowKeys.length" @click="onBatchAudit">批量审核</a-menu-item>
                <a-menu-item v-if="btn('btn_batchWithdraw')" :disabled="!selectedRowKeys.length" @click="onBatchWithdraw">批量撤回</a-menu-item>
                <a-menu-divider />
                <a-menu-item v-if="btn('btn_batchSuspend')" :disabled="!selectedRowKeys.length" @click="onBatchSuspend">批量暂停</a-menu-item>
                <a-menu-item v-if="btn('btn_batchRestore')" :disabled="!selectedRowKeys.length" @click="onBatchRestore">批量恢复</a-menu-item>
                <a-menu-item v-if="btn('btn_batchReapply')" :disabled="!selectedRowKeys.length" @click="onBatchReapply">批量重新申请</a-menu-item>
                <a-menu-divider />
                <a-menu-item v-if="btn('btn_batchTerminate')" :disabled="!selectedRowKeys.length" danger @click="onBatchTerminate">批量终止合作</a-menu-item>
                <a-menu-item v-if="btn('btn_batchRemove')" :disabled="!selectedRowKeys.length" danger @click="onBatchDelete">批量删除</a-menu-item>
              </a-menu>
            </template>
          </a-dropdown>
          <a-tooltip v-if="btn('btn_import')" title="导入供应商档案（可先下载模板）">
            <a-button>⇧ 导入</a-button>
          </a-tooltip>
          <a-tooltip v-if="btn('btn_export')" title="导出当前筛选结果">
            <a-button>⇩ 导出</a-button>
          </a-tooltip>
          <a-button v-if="btn('btn_add')" type="primary" @click="onAdd">＋ 新增供应商</a-button>
        </div>
      </div>

      <div class="kcg-card kcg-table-card">
        <a-table
          :columns="columns"
          :data-source="list"
          :loading="loading"
          :pagination="false"
          row-key="id"
          :row-selection="{ selectedRowKeys, onChange: (keys: string[]) => (selectedRowKeys = keys) }"
          :scroll="{ x: tableScrollX }"
        >
          <template #bodyCell="{ column, record }">
            <template v-if="column.key === 'supplierRegion'"><span class="kcg-tag" :style="regionTag(record.supplierRegion)">{{ record.supplierRegion || '国内' }}</span></template>
            <template v-else-if="column.key === 'provinceCityDistrict'">{{ areaDisplayText(record.provinceCityDistrict, record.countryCity) || '-' }}</template>
            <template v-else-if="column.key === 'brand'">{{ splitFlags(record.brand).join('、') || '-' }}</template>
            <template v-else-if="column.key === 'supplierType'"><span class="kcg-tag" :style="typeTag(record.supplierType)">{{ record.supplierType || '-' }}</span></template>
            <template v-else-if="column.key === 'mainCategory'"><span class="kcg-tag" :style="categoryTag(record.mainCategory)">{{ record.mainCategory || '-' }}</span></template>
            <template v-else-if="column.key === 'currency'"><span class="kcg-tag" :style="currencyTag(record.currency)">{{ record.currency || '-' }}</span></template>
            <template v-else-if="column.key === 'buyerOwner'">
              <span class="kcg-user"><a-avatar :size="22" :src="userAvatar(record.buyerOwner)">{{ userLabel(record.buyerOwner).slice(0, 1) }}</a-avatar>{{ userLabel(record.buyerOwner) }}</span>
            </template>
            <template v-else-if="column.key === 'creatorTime'">{{ formatTime(record.creatorTime || record.lastModifyTime) }}</template>
            <template v-else-if="column.key === 'qualification'"><span class="kcg-tag" :style="qualTag(record.qualification)">{{ record.qualification || '-' }}</span></template>
            <template v-else-if="column.key === 'majorFoodSafetyIssue'">
              <span v-if="record.majorFoodSafetyIssue" class="kcg-tag" :style="record.majorFoodSafetyIssue === '是' ? { color: '#c2410c', background: '#ffedd5' } : { color: '#15803d', background: '#dcfce7' }">{{ record.majorFoodSafetyIssue }}</span>
              <span v-else>-</span>
            </template>
            <template v-else-if="column.key === 'supplierStatus'"><span class="kcg-tag" :style="statusTag(record.supplierStatus || '建联中')">{{ record.supplierStatus || '建联中' }}</span></template>
            <template v-else-if="column.key === 'action'">
              <div class="kcg-actions wrap">
                <a v-if="btn('btn_detail')" class="kcg-link" @click="onDetail(record)">详情</a>
                <a v-if="btn('btn_edit')" class="kcg-link" @click="onEdit(record)">编辑</a>
                <a v-if="btn('btn_remove')" class="kcg-danger" @click="onDelete(record)">删除</a>
                <a-dropdown v-if="hasMore(record)" :trigger="['click']" placement="bottomRight">
                  <a class="kcg-link kcg-more" @click.prevent>更多 <DownOutlined /></a>
                  <template #overlay>
                    <a-menu>
                      <a-menu-item v-if="btn('btn_submit') && (!record.supplierStatus || record.supplierStatus === '建联中')" @click="onSubmit(record)">提交审核</a-menu-item>
                      <a-menu-item v-if="btn('btn_audit') && record.supplierStatus === '合作审核中'" @click="onAudit(record)">审核</a-menu-item>
                      <a-menu-item v-if="btn('btn_withdraw') && record.supplierStatus === '合作审核中'" @click="onWithdraw(record)">撤回审核</a-menu-item>
                      <a-menu-item v-if="btn('btn_suspend') && record.supplierStatus === '合作中'" @click="onSuspend(record)">暂停合作</a-menu-item>
                      <a-menu-item v-if="btn('btn_restore') && record.supplierStatus === '暂停合作'" @click="onRestore(record)">恢复合作</a-menu-item>
                      <a-menu-item v-if="btn('btn_reapply') && record.supplierStatus === '已终止'" @click="onReapply(record)">重新申请合作</a-menu-item>
                      <a-menu-divider />
                      <a-menu-item v-if="btn('btn_terminate') && (record.supplierStatus === '合作中' || record.supplierStatus === '暂停合作')" danger @click="onTerminate(record)">终止合作</a-menu-item>
                    </a-menu>
                  </template>
                </a-dropdown>
              </div>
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

    <Form @register="registerForm" @reload="loadData" @open-change="onFormOpenChange" />
    <Detail @register="registerDetail" @edit="onDetailEdit" @audit="onDetailAudit" @open-change="onDetailOpenChange" />

    <BasicModal
      @register="registerAuditModal"
      :title="auditModalTitle"
      :width="480"
      :centered="true"
      :mask-closable="false"
      :destroy-on-close="true"
      show-ok-btn
      ok-text="确定"
      @ok="confirmAudit"
    >
      <p style="margin-bottom: 12px">{{ auditModalDesc }}</p>
      <a-radio-group v-model:value="auditResult">
        <a-radio value="pass">审核通过，进入合作中</a-radio>
        <a-radio value="reject">审核驳回，退回建联中</a-radio>
      </a-radio-group>
      <a-textarea v-model:value="auditComment" placeholder="审核意见（选填，将保存到供应商档案）" :rows="3" style="margin-top: 12px" />
    </BasicModal>
  </div>
</template>

<style scoped lang="scss">
@import './helper/vx-select.scss';
.kcg-page { position: relative; padding: 18px 20px 30px; background: #f4f2fb; min-height: 100%; }
.kcg-page.kcg-has-popup { height: 100%; min-height: calc(100vh - 120px); max-height: 100%; overflow: hidden; padding: 0; background: #f4f2fb; }
.kcg-list-layer { min-height: 100%; }
.kcg-toolbar { display: flex; align-items: center; gap: 10px; padding: 14px 18px; margin-bottom: 12px; flex-wrap: nowrap; overflow-x: auto; }
.kcg-toolbar .kcg-title { font-size: 20px; font-weight: 800; white-space: nowrap; flex-shrink: 0; }
.kcg-toolbar .kcg-f { display: flex; align-items: center; gap: 6px; flex-shrink: 0; }
.kcg-toolbar .kcg-f.keyword { flex: 1; min-width: 200px; }
.kcg-toolbar .kcg-f:not(.keyword) :deep(.vx-select) { width: 132px; }
.kcg-toolbar label { font-size: 12px; color: #52657d; font-weight: 600; white-space: nowrap; flex-shrink: 0; }
.kcg-toolbar .kcg-actions { display: flex; gap: 8px; flex-shrink: 0; }
.kcg-toolbar .kcg-actions.head { margin-left: auto; }
.kcg-card { background: #fff; border: 1px solid #e3ddf7; border-radius: 10px; }
.kcg-tabs { display: flex; align-items: center; gap: 6px; padding: 0 14px; margin-bottom: 12px; overflow: hidden; }
.kcg-tab-list { display: flex; align-items: center; gap: 6px; overflow-x: auto; flex: 1; min-width: 0; scrollbar-width: thin; }
.kcg-tabs .kcg-actions.head { margin-left: auto; flex-shrink: 0; }
/* 批量操作已收进下拉，工具栏不再换行，避免把状态 Tab 挤扁 */
.kcg-head-btns { display: flex; align-items: center; gap: 8px; flex-wrap: nowrap; white-space: nowrap; }
.kcg-batch-chip {
  display: inline-flex;
  align-items: center;
  height: 28px;
  padding: 0 10px;
  border-radius: 14px;
  background: #f0ecff;
  color: #6d5ef0;
  font-size: 12px;
  font-weight: 700;
  white-space: nowrap;
}
.kcg-tab { height: 62px; border: 0; background: transparent; padding: 0 18px; color: #42546c; font-weight: 600; font-size: 14px; border-bottom: 3px solid transparent; cursor: pointer; white-space: nowrap; }
.kcg-tab.active { color: #6d5ef0; border-bottom-color: #6d5ef0; }
.kcg-table-card { padding: 14px 14px 14px; }
.kcg-tag { display: inline-flex; align-items: center; min-height: 24px; padding: 3px 9px; border-radius: 6px; font-weight: 700; font-size: 12px; white-space: nowrap; }
.kcg-user { display: inline-flex; align-items: center; gap: 6px; white-space: nowrap; }
.kcg-actions { display: flex; align-items: center; gap: 6px; }
.kcg-actions.wrap { flex-wrap: wrap; row-gap: 4px; }
.kcg-danger { color: #ea5455; cursor: pointer; white-space: nowrap; }
.kcg-more { display: inline-flex; align-items: center; gap: 2px; color: #52657d; }
.kcg-link { color: #6d5ef0; cursor: pointer; white-space: nowrap; }
.kcg-pagination { display: flex; align-items: center; justify-content: flex-end; gap: 12px; padding: 12px 4px 2px; margin-top: 4px; border-top: 1px solid #efeafb; }
.kcg-total { color: #6f7d95; font-size: 13px; }
</style>

<style lang="scss">
// 分页悬浮右下角时，ant 分页高亮跟随淡紫主题
.ant-pagination-item-active { border-color: #6d5ef0; }
.ant-pagination-item-active a { color: #6d5ef0; }
</style>

<style lang="scss">
// 表头右侧 8px 为拖拽区，拖动调整列宽；拖拽时禁止文本选中
.kcg-resizable-th { position: relative; }
body.kcg-col-resizing { cursor: col-resize; user-select: none; }
body.kcg-col-resizing .kcg-resizable-th { cursor: col-resize; }

/* sticky pager shell (aligned with customerCenter) */
.kcg-page {
  display: flex !important;
  flex-direction: column;
  height: 100% !important;
  min-height: 0 !important;
  overflow: hidden !important;
  box-sizing: border-box;
  padding-bottom: 12px !important;
}
.kcg-page > .kcg-list-layer {
  flex: 1;
  min-height: 0;
  display: flex;
  flex-direction: column;
  overflow: hidden;
}
.kcg-page > .kcg-list-layer > .kcg-toolbar,
.kcg-page > .kcg-list-layer > .kcg-tabs {
  flex-shrink: 0;
}
.kcg-page .kcg-table-card {
  flex: 1;
  min-height: 0;
  display: flex;
  flex-direction: column;
  overflow: hidden !important;
}
.kcg-page .kcg-table-card > .ant-spin-nested-loading,
.kcg-page .kcg-table-card > .ant-table-wrapper {
  flex: 1;
  min-height: 0;
  overflow: auto;
}
.kcg-page .kcg-table-card > .kcg-pager {
  flex-shrink: 0;
}

</style>
