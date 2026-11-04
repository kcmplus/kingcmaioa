<script lang="ts" setup>
/**
 * 品牌弹框（与供应商中心共用 kcgSupplierBrand）：搜索 + 表格 + 分页。
 * 仅展示/维护【品牌名称】，编码自动与名称一致。
 * 支持：新增 / 编辑 / 删除 / 批量删除，多选回填逗号分隔的品牌名称。
 * 按钮权限：btn_brandAdd / btn_brandRemove / btn_batchBrandRemove（挂在商品库菜单）。
 */
import { computed, nextTick, ref } from 'vue';
import { CloseCircleFilled, PlusOutlined, SearchOutlined } from '@ant-design/icons-vue';
import { BasicModal, useModal } from '@kingcmaioa/ui/modal';
import { useMessage, usePermission } from '@kingcmaioa/hooks';
import { Pagination as APagination } from 'ant-design-vue';
import * as baseDataApi from '#/api/kcg/baseData';
import {
  BRAND_OPTIONS,
  KCG_DICT_CODES,
  clearDictCache,
  joinFlags,
  splitFlags,
  type DictOption,
} from './helper/options';

defineOptions({ name: 'BrandSelect', inheritAttrs: false });

/** 与商品列表 btn_remove / btn_batchRemove 区分的品牌维护权限 */
const BRAND_BTN_CODES = ['btn_brandAdd', 'btn_brandRemove', 'btn_batchBrandRemove'] as const;

const props = withDefaults(
  defineProps<{
    placeholder?: string;
    allowClear?: boolean;
    disabled?: boolean;
  }>(),
  { placeholder: '请选择品牌', allowClear: true, disabled: false },
);

const model = defineModel<string | undefined>({ default: undefined });
const { createMessage, createConfirm } = useMessage();
const { hasBtnP } = usePermission();
/** 严格校验；无权限则隐藏（不可因「三个品牌编码都没有」而全开） */
function brandBtn(code: (typeof BRAND_BTN_CODES)[number]) {
  return hasBtnP(code);
}
const api: any = baseDataApi as any;

const [registerSelectModal, { openModal: openSelectModal, closeModal: closeSelectModal }] = useModal();
const [registerEditModal, { openModal: openEditModal, closeModal: closeEditModal }] = useModal();

interface BrandRow extends DictOption {
  id?: string;
  fullName: string;
}

const loading = ref(false);
const saving = ref(false);
const keyword = ref('');
const typeId = ref('');
const allRows = ref<BrandRow[]>([]);
const selectedKeys = ref<string[]>([]);
const current = ref(1);
const pageSize = ref(5);

const isEditBrand = ref(false);
const editForm = ref({ id: '', fullName: '' });

const selectedLabels = computed(() => {
  const vals = splitFlags(model.value);
  if (!vals.length) return [] as string[];
  return vals.map((v) => {
    const hit = allRows.value.find((r) => r.value === v || r.label === v);
    return hit?.label || v;
  });
});

const filteredRows = computed(() => {
  const q = keyword.value.trim().toLowerCase();
  if (!q) return allRows.value;
  return allRows.value.filter((r) => r.label.toLowerCase().includes(q));
});

const pagedRows = computed(() => {
  const start = (current.value - 1) * pageSize.value;
  return filteredRows.value.slice(start, start + pageSize.value);
});

const rowSelection = computed(() => ({
  selectedRowKeys: selectedKeys.value,
  onChange: (keys: (string | number)[]) => {
    const pageKeys = new Set(pagedRows.value.map((r) => r.value));
    const keep = selectedKeys.value.filter((k) => !pageKeys.has(k));
    selectedKeys.value = [...keep, ...keys.map(String)];
  },
  preserveSelectedRowKeys: true,
}));

const columns = [
  { title: '品牌名称', dataIndex: 'label', key: 'label' },
  { title: '操作', key: 'action', width: 140, align: 'center' as const },
];

function flattenData(list: any[]): BrandRow[] {
  const out: BrandRow[] = [];
  const walk = (arr: any[]) => {
    (arr || []).forEach((item) => {
      const label = String(item?.fullName || item?.label || '');
      const value = String(item?.fullName || item?.enCode || item?.value || label);
      const id = String(item?.id ?? item?.f_id ?? '');
      if (label) out.push({ label, value, fullName: label, id });
      if (item?.children?.length) walk(item.children);
    });
  };
  walk(list);
  return out;
}

async function ensureBrandTypeId(): Promise<string> {
  if (typeId.value) return typeId.value;
  const res = await api.getBaseTypeList();
  const list = res?.data?.list || res?.data || [];
  const flat: any[] = [];
  const walk = (arr: any[]) => {
    (arr || []).forEach((t) => {
      flat.push(t);
      if (t.children?.length) walk(t.children);
    });
  };
  walk(list);
  let hit = flat.find((t) => t.enCode === KCG_DICT_CODES.brand);
  if (!hit) {
    await api.createBaseType({
      fullName: '品牌库',
      enCode: KCG_DICT_CODES.brand,
      parentId: '0',
      isTree: 0,
      sortCode: 90,
      enabledMark: 1,
      description: '供应商中心/供应链商品库共用品牌库',
    });
    const again = await api.getBaseTypeList();
    const againList = again?.data?.list || again?.data || [];
    flat.length = 0;
    walk(againList);
    hit = flat.find((t) => t.enCode === KCG_DICT_CODES.brand);
  }
  const tid = hit?.id || hit?.f_id;
  if (!tid) throw new Error('共用品牌库分类不存在');
  typeId.value = tid;
  return typeId.value;
}

async function loadBrands() {
  loading.value = true;
  try {
    const tid = await ensureBrandTypeId();
    const res = await api.getBaseDataList(tid);
    const list = res?.data?.list || res?.data || [];
    const mapped = flattenData(list);
    allRows.value = mapped.length ? mapped : BRAND_OPTIONS.map((o) => ({ ...o, fullName: o.label }));
    // 已选值：兼容历史编码存量，按名称归一
    const known = new Set(allRows.value.map((r) => r.value));
    selectedKeys.value = selectedKeys.value.filter((k) => known.has(k) || splitFlags(model.value).includes(k));
  } catch (e) {
    console.warn('[BrandSelect] load failed', e);
    allRows.value = BRAND_OPTIONS.map((o) => ({ ...o, fullName: o.label }));
  } finally {
    loading.value = false;
  }
}

async function openPicker() {
  if (props.disabled) return;
  selectedKeys.value = splitFlags(model.value);
  keyword.value = '';
  current.value = 1;
  await openSelectModal(true);
  await loadBrands();
}

function onSearch() {
  current.value = 1;
}

function onPageChange(page: number, size: number) {
  current.value = page;
  pageSize.value = size;
}

function clearValue(e?: Event) {
  e?.stopPropagation();
  if (props.disabled || !props.allowClear) return;
  model.value = undefined;
}

function confirmSelect() {
  model.value = joinFlags(selectedKeys.value) || undefined;
  closeSelectModal();
}

// ---------- 新增 / 编辑（仅品牌名称） ----------
async function openAdd() {
  isEditBrand.value = false;
  editForm.value = { id: '', fullName: '' };
  await nextTick();
  openEditModal(true);
}

async function openEdit(row: BrandRow) {
  isEditBrand.value = true;
  editForm.value = { id: row.id || '', fullName: row.fullName };
  await nextTick();
  openEditModal(true);
}

async function saveBrand() {
  const name = editForm.value.fullName.trim();
  if (!name) {
    createMessage.warning('请填写品牌名称');
    return Promise.reject();
  }
  if (allRows.value.some((r) => r.label === name && r.id !== editForm.value.id)) {
    createMessage.warning('该品牌名称已存在');
    return Promise.reject();
  }
  saving.value = true;
  try {
    const tid = await ensureBrandTypeId();
    if (isEditBrand.value && editForm.value.id) {
      const updateFn = api.updateBaseData || api.update || api.editBaseData;
      if (updateFn) {
        await updateFn({ id: editForm.value.id, f_id: editForm.value.id, typeId: tid, fullName: name, enCode: name });
      } else {
        // 无更新接口时：删旧建新
        await removeById(editForm.value.id);
        await api.createBaseData({ typeId: tid, parentId: '0', fullName: name, enCode: name, sortCode: allRows.value.length + 1, enabledMark: 1 });
      }
      selectedKeys.value = selectedKeys.value.map((k) => k);
      createMessage.success('品牌已更新');
    } else {
      await api.createBaseData({
        typeId: tid,
        parentId: '0',
        fullName: name,
        enCode: name,
        sortCode: allRows.value.length + 1,
        enabledMark: 1,
      });
      createMessage.success('品牌已新增');
    }
    clearDictCache(KCG_DICT_CODES.brand);
    closeEditModal();
    await loadBrands();
    if (!selectedKeys.value.includes(name)) selectedKeys.value = [...selectedKeys.value, name];
  } finally {
    saving.value = false;
  }
}

// ---------- 删除 / 批量删除 ----------
async function removeById(id: string) {
  const delFn = api.deleteBaseData || api.removeBaseData || api.delete || api.delBaseData;
  if (!delFn) throw new Error('基础数据接口不支持删除，请在【基础数据】页面维护');
  await delFn(id);
}

function handleDelete(row: BrandRow) {
  createConfirm({
    iconType: 'warning',
    title: '确认删除',
    content: `确定删除品牌「${row.label}」吗？`,
    onOk: async () => {
      try {
        if (row.id) await removeById(row.id);
        else throw new Error('该品牌为本地兜底数据，不可删除');
        selectedKeys.value = selectedKeys.value.filter((k) => k !== row.value);
        createMessage.success('删除成功');
        clearDictCache(KCG_DICT_CODES.brand);
        await loadBrands();
      } catch (e: any) {
        createMessage.error(e?.message || '删除失败');
      }
    },
  });
}

function handleBatchDelete() {
  if (!selectedKeys.value.length) {
    createMessage.warning('请先勾选要删除的品牌');
    return;
  }
  createConfirm({
    iconType: 'warning',
    title: '批量删除',
    content: `确定删除选中的 ${selectedKeys.value.length} 个品牌吗？`,
    onOk: async () => {
      try {
        const idByValue = new Map(allRows.value.map((r) => [r.value, r.id]));
        for (const key of selectedKeys.value) {
          const id = idByValue.get(key);
          if (id) await removeById(id);
        }
        selectedKeys.value = [];
        createMessage.success('批量删除成功');
        clearDictCache(KCG_DICT_CODES.brand);
        await loadBrands();
      } catch (e: any) {
        createMessage.error(e?.message || '批量删除失败');
      }
    },
  });
}
</script>

<template>
  <div class="brand-select" :class="{ disabled }">
    <div class="brand-select-trigger" @click="openPicker">
      <template v-if="selectedLabels.length">
        <a-tag v-for="(label, i) in selectedLabels" :key="`${label}-${i}`" class="brand-tag">{{ label }}</a-tag>
      </template>
      <span v-else class="brand-placeholder">{{ placeholder }}</span>
      <CloseCircleFilled
        v-if="allowClear && selectedLabels.length && !disabled"
        class="brand-clear"
        @click="clearValue"
      />
    </div>

    <BasicModal
      @register="registerSelectModal"
      title="选择品牌"
      :width="720"
      :centered="true"
      :mask-closable="false"
      :destroy-on-close="true"
      show-ok-btn
      ok-text="确定"
      @ok="confirmSelect"
    >
      <div class="brand-modal-toolbar">
        <a-input
          v-model:value="keyword"
          allow-clear
          placeholder="搜索品牌名称"
          style="max-width: 280px"
          @press-enter="onSearch"
          @change="onSearch"
        >
          <template #prefix><SearchOutlined /></template>
        </a-input>
        <a-button @click="onSearch">搜索</a-button>
        <a-button v-if="brandBtn('btn_brandAdd')" type="primary" @click="openAdd">
          <PlusOutlined /> 新增品牌
        </a-button>
        <a-button
          v-if="brandBtn('btn_batchBrandRemove')"
          danger
          :disabled="!selectedKeys.length"
          @click="handleBatchDelete"
        >批量删除</a-button>
      </div>

      <a-table
        size="small"
        bordered
        row-key="value"
        :loading="loading"
        :columns="columns"
        :data-source="pagedRows"
        :row-selection="rowSelection"
        :pagination="false"
        :scroll="{ y: 300 }"
      >
        <template #bodyCell="{ column, record }">
          <template v-if="column.key === 'action'">
            <a-button type="link" size="small" @click="openEdit(record)">编辑</a-button>
            <a-button
              v-if="brandBtn('btn_brandRemove')"
              type="link"
              size="small"
              danger
              @click="handleDelete(record)"
            >删除</a-button>
          </template>
        </template>
      </a-table>

      <div class="brand-modal-pager">
        <span class="brand-selected-tip">已选 {{ selectedKeys.length }} 项</span>
        <a-pagination
          v-model:current="current"
          v-model:page-size="pageSize"
          :total="filteredRows.length"
          size="small"
          show-size-changer
          show-quick-jumper
          :hide-on-single-page="false"
          :page-size-options="['5', '10', '20', '50', '100']"
          :show-total="(t: number) => `共 ${t} 条`"
          @change="onPageChange"
          @show-size-change="onPageChange"
        />
      </div>
    </BasicModal>

    <BasicModal
      @register="registerEditModal"
      :title="isEditBrand ? '编辑品牌' : '新增品牌'"
      :width="480"
      :centered="true"
      :mask-closable="false"
      :destroy-on-close="true"
      show-ok-btn
      ok-text="保存"
      :confirm-loading="saving"
      @ok="saveBrand"
    >
      <a-form layout="vertical" class="brand-add-form">
        <a-form-item label="品牌名称" required>
          <a-input
            v-model:value="editForm.fullName"
            placeholder="请输入品牌名称"
            allow-clear
            :maxlength="50"
            show-count
          />
        </a-form-item>
      </a-form>
    </BasicModal>
  </div>
</template>

<style scoped lang="scss">
.brand-select {
  flex: 1;
  min-width: 0;
}
.brand-select.disabled .brand-select-trigger {
  cursor: not-allowed;
  background: #f5f5f5;
}
.brand-select-trigger {
  min-height: 32px;
  border: 1px solid #d9d9d9;
  border-radius: 6px;
  padding: 3px 28px 3px 8px;
  display: flex;
  flex-wrap: wrap;
  align-items: center;
  gap: 4px;
  cursor: pointer;
  background: #fff;
  position: relative;
  transition: border-color 0.2s;
  &:hover { border-color: #6d5ef0; }
}
.brand-tag {
  margin: 0;
  max-width: 100%;
}
.brand-placeholder {
  color: #bfbfbf;
  font-size: 14px;
  line-height: 24px;
}
.brand-clear {
  position: absolute;
  right: 8px;
  top: 50%;
  transform: translateY(-50%);
  color: #bfbfbf;
  font-size: 12px;
  &:hover { color: #8c8c8c; }
}
.brand-modal-toolbar {
  display: flex;
  align-items: center;
  gap: 8px;
  margin-bottom: 12px;
}
.brand-modal-pager {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-top: 12px;
  gap: 12px;
}
.brand-selected-tip {
  color: #7a8ba0;
  font-size: 12px;
  white-space: nowrap;
}
.brand-add-form {
  padding-top: 4px;
}
</style>
