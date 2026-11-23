<script lang="ts" setup>
import { computed, nextTick, onMounted, reactive, ref } from 'vue';
import { useRoute } from 'vue-router';
import {
  DeleteOutlined,
  EditOutlined,
  PlusOutlined,
  ReloadOutlined,
} from '@ant-design/icons-vue';
import { BasicModal, useModal } from '@kingcmaioa/ui/modal';
import { useMessage } from '@kingcmaioa/hooks';
import { useI18n } from '@vben/locales';
import { useKcgBtnAuth } from '../_shared/useKcgBtnAuth';
import {
  createBaseData,
  createBaseType,
  delBaseData,
  delBaseType,
  getBaseDataList,
  getBaseTypeList,
  updateBaseData,
  updateBaseType,
} from '#/api/kcg/baseData';
import { clearDictCache, DEFAULT_OPTION_PALETTE, resolveOptionStyle } from '../productCenter/helper/options';

defineOptions({ name: 'KcgBaseData' });

const { createMessage, createConfirm } = useMessage();
const { t } = useI18n();
const { btn } = useKcgBtnAuth(['btn_remove', 'btn_batchRemove']);

const route = useRoute();

const [registerTypeModal, { openModal: openTypeModal, closeModal: closeTypeModal }] = useModal();
const [registerDataModal, { openModal: openDataModal, closeModal: closeDataModal }] = useModal();

const typeLoading = ref(false);
const dataLoading = ref(false);
const typeList = ref<any[]>([]);
const dataList = ref<any[]>([]);
const selectedTypeId = ref('');
const selectedType = computed(() => typeList.value.find((t) => t.id === selectedTypeId.value) || flatTypes.value.find((t) => t.id === selectedTypeId.value));
const keyword = ref('');
const typeKeyword = ref('');

const typeForm = reactive<Recordable>({
  id: undefined,
  fullName: '',
  enCode: '',
  parentId: '0',
  isTree: 0,
  sortCode: 0,
  enabledMark: 1,
  description: '',
});
const dataForm = reactive<Recordable>({
  id: undefined,
  typeId: '',
  parentId: '0',
  fullName: '',
  enCode: '',
  bgColor: '',
  textColor: '',
  sortCode: 0,
  enabledMark: 1,
  description: '',
});

const flatTypes = computed(() => flattenTypes(typeList.value));

const filteredFlatTypes = computed(() => {
  const q = typeKeyword.value.trim().toLowerCase();
  if (!q) return flatTypes.value;
  return flatTypes.value.filter((t) => {
    const name = String(t.fullName || '').toLowerCase();
    const code = String(t.enCode || '').toLowerCase();
    return name.includes(q) || code.includes(q);
  });
});

function flattenTypes(list: any[], depth = 0): any[] {
  const out: any[] = [];
  (list || []).forEach((t) => {
    out.push({ ...t, _depth: depth, label: `${'　'.repeat(depth)}${t.fullName}` });
    if (t.children?.length) out.push(...flattenTypes(t.children, depth + 1));
  });
  return out;
}

/** 去掉空 children，避免叶子节点出现无用展开图标 */
function normalizeTree(list: any[]): any[] {
  return (list || []).map((row) => {
    const kids = Array.isArray(row.children) && row.children.length
      ? normalizeTree(row.children)
      : undefined;
    const next = { ...row };
    if (kids?.length) next.children = kids;
    else delete next.children;
    return next;
  });
}

function flattenForSelect(list: any[], depth = 0): any[] {
  const out: any[] = [];
  (list || []).forEach((row) => {
    out.push({ id: row.id, fullName: row.fullName, _depth: depth });
    if (row.children?.length) out.push(...flattenForSelect(row.children, depth + 1));
  });
  return out;
}

function collectExpandKeys(list: any[]): string[] {
  const keys: string[] = [];
  const walk = (arr: any[]) => {
    (arr || []).forEach((row) => {
      if (row.children?.length) {
        keys.push(row.id);
        walk(row.children);
      }
    });
  };
  walk(list);
  return keys;
}

const isTreeType = computed(() => Number(selectedType.value?.isTree) === 1);
const tableRows = computed(() => normalizeTree(dataList.value));
const expandedRowKeys = ref<string[]>([]);

const parentDataOptions = computed(() =>
  flattenForSelect(dataList.value)
    .filter((r) => r.id !== dataForm.id)
    .map((r) => ({ label: `${'　'.repeat(r._depth || 0)}${r.fullName}`, value: r.id })),
);

async function loadTypes(selectFirst = false) {
  typeLoading.value = true;
  try {
    const res = await getBaseTypeList();
    typeList.value = res?.data?.list || res?.data || [];
    if (selectFirst && typeList.value.length && !selectedTypeId.value) {
      selectedTypeId.value = typeList.value[0].id;
    }
    if (selectedTypeId.value && !flatTypes.value.some((t) => t.id === selectedTypeId.value)) {
      selectedTypeId.value = typeList.value[0]?.id || '';
    }
    if (selectedTypeId.value) await loadData();
  } finally {
    typeLoading.value = false;
  }
}

async function loadData() {
  if (!selectedTypeId.value) {
    dataList.value = [];
    expandedRowKeys.value = [];
    return;
  }
  dataLoading.value = true;
  try {
    const res = await getBaseDataList(selectedTypeId.value, { keyword: keyword.value || undefined });
    dataList.value = res?.data?.list || res?.data || [];
    expandedRowKeys.value = collectExpandKeys(normalizeTree(dataList.value));
  } finally {
    dataLoading.value = false;
  }
}

function onSelectType(id: string) {
  selectedTypeId.value = id;
  keyword.value = '';
  loadData();
}

async function openTypeCreate(presetEnCode = '') {
  Object.assign(typeForm, {
    id: undefined,
    fullName: '',
    enCode: presetEnCode || '',
    parentId: '0',
    isTree: 0,
    sortCode: flatTypes.value.length + 1,
    enabledMark: 1,
    description: '',
  });
  await nextTick();
  openTypeModal(true);
}

async function openTypeEdit(row: any) {
  Object.assign(typeForm, {
    id: row.id,
    fullName: row.fullName,
    enCode: row.enCode,
    parentId: row.parentId || '0',
    isTree: Number(row.isTree) || 0,
    sortCode: row.sortCode ?? 0,
    enabledMark: row.enabledMark ?? 1,
    description: row.description || '',
  });
  await nextTick();
  openTypeModal(true);
}

async function saveType() {
  if (!typeForm.fullName || !typeForm.enCode) {
    createMessage.warning(t('kcg.baseData.completeCategory'));
    return Promise.reject();
  }
  if (typeForm.id) await updateBaseType({ ...typeForm });
  else await createBaseType({ ...typeForm });
  createMessage.success(t('kcg.baseData.saved'));
  closeTypeModal();
  clearDictCache();
  await loadTypes();
}

function removeType(row: any) {
  createConfirm({
    iconType: 'warning',
    title: t('kcg.baseData.deleteConfirmTitle'),
    content: t('kcg.baseData.deleteCategoryConfirm', { name: row.fullName }),
    onOk: async () => {
      await delBaseType(row.id);
      createMessage.success(t('kcg.baseData.deleted'));
      clearDictCache();
      if (selectedTypeId.value === row.id) selectedTypeId.value = '';
      await loadTypes(true);
    },
  });
}

async function openDataCreate(parentId = '0') {
  if (!selectedTypeId.value) {
    createMessage.warning(t('kcg.baseData.selectCategory'));
    return;
  }
  Object.assign(dataForm, {
    id: undefined,
    typeId: selectedTypeId.value,
    parentId: parentId || '0',
    fullName: '',
    enCode: '',
    bgColor: '',
    textColor: '',
    sortCode: flattenForSelect(dataList.value).length + 1,
    enabledMark: 1,
    description: '',
  });
  await nextTick();
  openDataModal(true);
}

async function openDataEdit(row: any) {
  Object.assign(dataForm, {
    id: row.id,
    typeId: row.typeId || selectedTypeId.value,
    parentId: row.parentId || '0',
    fullName: row.fullName,
    enCode: row.enCode,
    bgColor: row.bgColor || '',
    textColor: row.textColor || '',
    sortCode: row.sortCode ?? 0,
    enabledMark: row.enabledMark ?? 1,
    description: row.description || '',
  });
  await nextTick();
  openDataModal(true);
}

async function saveData() {
  if (!dataForm.fullName || !dataForm.enCode) {
    createMessage.warning(t('kcg.baseData.completeNameCode'));
    return Promise.reject();
  }
  const payload = {
    ...dataForm,
    bgColor: dataForm.bgColor || null,
    textColor: dataForm.textColor || null,
  };
  if (dataForm.id) await updateBaseData(payload);
  else await createBaseData(payload);
  createMessage.success(t('kcg.baseData.saved'));
  closeDataModal();
  clearDictCache(selectedType.value?.enCode);
  await loadData();
}

function removeData(row: any) {
  createConfirm({
    iconType: 'warning',
    title: t('kcg.baseData.deleteConfirmTitle'),
    content: t('kcg.baseData.deleteItemConfirm', { name: row.fullName }),
    onOk: async () => {
      await delBaseData(row.id);
      createMessage.success(t('kcg.baseData.deleted'));
      clearDictCache(selectedType.value?.enCode);
      await loadData();
    },
  });
}

function previewStyle(row: any, index: number) {
  return resolveOptionStyle(
    { bgColor: row.bgColor, textColor: row.textColor, color: row.textColor },
    index,
  );
}

function clearColor(field: 'bgColor' | 'textColor') {
  dataForm[field] = '';
}

onMounted(async () => {
  await loadTypes(true);
  // 从业务页齿轮跳转过来：按编码定位分类，没有则自动弹出新增且编码已填好
  const code = String(route.query.code || '').trim();
  if (!code) return;
  const hit = flatTypes.value.find((t) => String(t.enCode || '').toLowerCase() === code.toLowerCase());
  if (hit) {
    onSelectType(hit.id);
  } else {
    createMessage.info(t('kcg.baseData.missingCategoryCode', { code }));
    openTypeCreate(code);
  }
});
</script>

<template>
  <div class="kingcmaioa-content-wrapper vx-base-page">
    <div class="kingcmaioa-content-wrapper-center">
      <div class="vx-layout">
        <aside class="vx-left" v-loading="typeLoading">
          <div class="vx-left-head">
            <span>{{ t('kcg.baseData.category') }}</span>
            <a-button type="link" size="small" @click="openTypeCreate"><PlusOutlined /> {{ t('kcg.baseData.add') }}</a-button>
          </div>
          <div class="vx-type-search">
            <a-input
              v-model:value="typeKeyword"
              allow-clear
              :placeholder="t('kcg.baseData.searchCategory')"
            />
          </div>
          <div class="vx-type-list">
            <div
              v-for="category in filteredFlatTypes"
              :key="category.id"
              class="vx-type-item"
              :class="{ active: category.id === selectedTypeId }"
              :style="{ paddingLeft: `${12 + (category._depth || 0) * 14}px` }"
              @click="onSelectType(category.id)"
            >
              <div class="vx-type-main">
                <div class="vx-type-name">{{ category.fullName }}</div>
                <div class="vx-type-code">{{ category.enCode }}</div>
              </div>
              <a-space :size="0" @click.stop>
                <a-tooltip :title="t('kcg.baseData.edit')">
                  <a-button type="text" size="small" @click="openTypeEdit(category)"><EditOutlined /></a-button>
                </a-tooltip>
                <a-tooltip :title="t('kcg.baseData.delete')">
                  <a-button type="text" size="small" danger @click="removeType(category)"><DeleteOutlined /></a-button>
                </a-tooltip>
              </a-space>
            </div>
            <div v-if="!filteredFlatTypes.length" class="vx-empty">
              {{ typeKeyword.trim() ? t('kcg.baseData.noMatch') : t('kcg.baseData.emptyCategories') }}
            </div>
          </div>
        </aside>

        <section class="vx-right">
          <div class="vx-toolbar">
            <div>
              <div class="vx-title">{{ selectedType?.fullName || t('kcg.baseData.selectCategory') }}</div>
              <div class="vx-sub" v-if="selectedType">
                {{ t('kcg.baseData.code') }} {{ selectedType.enCode }} · {{ Number(selectedType.isTree) === 1 ? t('kcg.baseData.treeMulti') : t('kcg.baseData.flat') }}
              </div>
            </div>
            <a-space>
              <a-input v-model:value="keyword" allow-clear :placeholder="t('kcg.baseData.searchData')" style="width: 200px" @press-enter="loadData" />
              <a-button @click="loadData"><ReloadOutlined /> {{ t('kcg.baseData.refresh') }}</a-button>
              <a-button type="primary" :disabled="!selectedTypeId" @click="openDataCreate('0')"><PlusOutlined /> {{ t('kcg.baseData.addItem') }}</a-button>
            </a-space>
          </div>

          <a-table
            :loading="dataLoading"
            :data-source="tableRows"
            :pagination="false"
            row-key="id"
            size="middle"
            :indent-size="24"
            v-model:expandedRowKeys="expandedRowKeys"
            :scroll="{ y: 'calc(100vh - 260px)' }"
            class="vx-data-table"
            :class="{ 'is-tree': isTreeType }"
          >
            <a-table-column :title="t('kcg.baseData.name')" data-index="fullName">
              <template #default="{ record }">
                <span class="vx-tree-name">{{ record.fullName }}</span>
              </template>
            </a-table-column>
            <a-table-column :title="t('kcg.baseData.code')" data-index="enCode" width="140" />
            <a-table-column :title="t('kcg.baseData.preview')" width="160">
              <template #default="{ record, index }">
                <span class="vx-preview-tag" :style="previewStyle(record, index)">{{ record.fullName }}</span>
              </template>
            </a-table-column>
            <a-table-column :title="t('kcg.baseData.backgroundColor')" data-index="bgColor" width="100">
              <template #default="{ record }">
                <span v-if="record.bgColor" class="vx-color-cell"><i :style="{ background: record.bgColor }" />{{ record.bgColor }}</span>
                <span v-else class="vx-muted">{{ t('kcg.baseData.default') }}</span>
              </template>
            </a-table-column>
            <a-table-column :title="t('kcg.baseData.fontColor')" data-index="textColor" width="100">
              <template #default="{ record }">
                <span v-if="record.textColor" class="vx-color-cell"><i :style="{ background: record.textColor }" />{{ record.textColor }}</span>
                <span v-else class="vx-muted">{{ t('kcg.baseData.default') }}</span>
              </template>
            </a-table-column>
            <a-table-column :title="t('kcg.baseData.sort')" data-index="sortCode" width="70" align="center" />
            <a-table-column :title="t('kcg.baseData.status')" width="80" align="center">
              <template #default="{ record }">
                <a-tag :color="Number(record.enabledMark) === 1 ? 'success' : 'default'">
                  {{ Number(record.enabledMark) === 1 ? t('kcg.baseData.enabled') : t('kcg.baseData.disabled') }}
                </a-tag>
              </template>
            </a-table-column>
            <a-table-column :title="t('kcg.baseData.actions')" width="160" fixed="right">
              <template #default="{ record }">
                <a-space>
                  <a v-if="isTreeType" @click="openDataCreate(record.id)">{{ t('kcg.baseData.addChild') }}</a>
                  <a @click="openDataEdit(record)">{{ t('kcg.baseData.edit') }}</a>
                  <a class="danger" v-if="btn('btn_remove')" @click="removeData(record)">{{ t('kcg.baseData.delete') }}</a>
                </a-space>
              </template>
            </a-table-column>
          </a-table>
        </section>
      </div>
    </div>

    <BasicModal
      @register="registerTypeModal"
      :title="typeForm.id ? t('kcg.baseData.editCategory') : t('kcg.baseData.createCategory')"
      :width="520"
      :min-height="120"
      :centered="true"
      :mask-closable="false"
      :destroy-on-close="true"
      show-ok-btn
      :ok-text="t('kcg.baseData.confirm')"
      @ok="saveType"
    >
      <a-form layout="vertical" class="vx-modal-form">
        <a-form-item :label="t('kcg.baseData.name')" required>
          <a-input v-model:value="typeForm.fullName" :placeholder="t('kcg.baseData.brandExample')" />
        </a-form-item>
        <a-form-item :label="t('kcg.baseData.code')" required>
          <a-input v-model:value="typeForm.enCode" :placeholder="t('kcg.baseData.codeExample')" :disabled="!!typeForm.id" />
        </a-form-item>
        <a-form-item :label="t('kcg.baseData.parentCategory')">
          <a-select v-model:value="typeForm.parentId" allow-clear :placeholder="t('kcg.baseData.topLevel')">
            <a-select-option value="0">{{ t('kcg.baseData.topLevel') }}</a-select-option>
            <a-select-option v-for="t in flatTypes.filter((x) => x.id !== typeForm.id)" :key="t.id" :value="t.id">{{ t.label }}</a-select-option>
          </a-select>
        </a-form-item>
        <a-form-item :label="t('kcg.baseData.treeSetting')">
          <a-radio-group v-model:value="typeForm.isTree">
            <a-radio :value="0">{{ t('kcg.baseData.flat') }}</a-radio>
            <a-radio :value="1">{{ t('kcg.baseData.treeMode') }}</a-radio>
          </a-radio-group>
        </a-form-item>
        <a-form-item :label="t('kcg.baseData.sort')">
          <a-input-number v-model:value="typeForm.sortCode" :min="0" style="width: 100%" />
        </a-form-item>
        <a-form-item :label="t('kcg.baseData.status')">
          <a-radio-group v-model:value="typeForm.enabledMark">
            <a-radio :value="1">{{ t('kcg.baseData.enabled') }}</a-radio>
            <a-radio :value="0">{{ t('kcg.baseData.disabled') }}</a-radio>
          </a-radio-group>
        </a-form-item>
      </a-form>
    </BasicModal>

    <BasicModal
      @register="registerDataModal"
      :title="dataForm.id ? t('kcg.baseData.editItem') : t('kcg.baseData.createItem')"
      :width="560"
      :min-height="160"
      :centered="true"
      :mask-closable="false"
      :destroy-on-close="true"
      show-ok-btn
      :ok-text="t('kcg.baseData.confirm')"
      @ok="saveData"
    >
      <a-form layout="vertical" class="vx-modal-form">
        <a-form-item :label="t('kcg.baseData.name')" required>
          <a-input v-model:value="dataForm.fullName" :placeholder="t('kcg.baseData.displayName')" />
        </a-form-item>
        <a-form-item :label="t('kcg.baseData.code')" required>
          <a-input v-model:value="dataForm.enCode" :placeholder="t('kcg.baseData.storedValue')" />
        </a-form-item>
        <a-form-item v-if="Number(selectedType?.isTree) === 1" :label="t('kcg.baseData.parentCategory')">
          <a-select v-model:value="dataForm.parentId" allow-clear :placeholder="t('kcg.baseData.topLevel')">
            <a-select-option value="0">{{ t('kcg.baseData.topLevel') }}</a-select-option>
            <a-select-option v-for="o in parentDataOptions" :key="o.value" :value="o.value">{{ o.label }}</a-select-option>
          </a-select>
        </a-form-item>
        <a-row :gutter="12">
          <a-col :span="12">
            <a-form-item :label="t('kcg.baseData.backgroundColor')">
              <div class="vx-color-row">
                <input type="color" class="vx-color-input" :value="dataForm.bgColor || '#7367f0'" @input="dataForm.bgColor = ($event.target as HTMLInputElement).value" />
                <a-input v-model:value="dataForm.bgColor" :placeholder="t('kcg.baseData.emptyDefault')" allow-clear @change="(e: any) => { if (!e?.target?.value) clearColor('bgColor'); }" />
              </div>
            </a-form-item>
          </a-col>
          <a-col :span="12">
            <a-form-item :label="t('kcg.baseData.fontColor')">
              <div class="vx-color-row">
                <input type="color" class="vx-color-input" :value="dataForm.textColor || '#7367f0'" @input="dataForm.textColor = ($event.target as HTMLInputElement).value" />
                <a-input v-model:value="dataForm.textColor" :placeholder="t('kcg.baseData.emptyDefault')" allow-clear />
              </div>
            </a-form-item>
          </a-col>
        </a-row>
        <a-form-item :label="t('kcg.baseData.preview')">
          <span class="vx-preview-tag" :style="resolveOptionStyle({ bgColor: dataForm.bgColor, textColor: dataForm.textColor }, 0)">
            {{ dataForm.fullName || t('kcg.baseData.exampleTag') }}
          </span>
          <div class="vx-muted" style="margin-top: 8px">{{ t('kcg.baseData.paletteFallback') }}</div>
          <div class="vx-palette">
            <span v-for="(p, i) in DEFAULT_OPTION_PALETTE" :key="i" class="vx-preview-tag" :style="{ color: p.text, background: p.bg }">{{ t('kcg.baseData.defaultIndex', { index: i + 1 }) }}</span>
          </div>
        </a-form-item>
        <a-form-item :label="t('kcg.baseData.sort')">
          <a-input-number v-model:value="dataForm.sortCode" :min="0" style="width: 100%" />
        </a-form-item>
        <a-form-item :label="t('kcg.baseData.status')">
          <a-radio-group v-model:value="dataForm.enabledMark">
            <a-radio :value="1">{{ t('kcg.baseData.enabled') }}</a-radio>
            <a-radio :value="0">{{ t('kcg.baseData.disabled') }}</a-radio>
          </a-radio-group>
        </a-form-item>
      </a-form>
    </BasicModal>
  </div>
</template>

<style scoped lang="scss">
.vx-base-page {
  --vx-primary: #7367f0;
  --vx-border: #ebe9f1;
  --vx-text: #5d596c;
  height: 100%;
  background: #f5f5f9;
}
.vx-layout {
  display: flex;
  gap: 12px;
  min-height: calc(100vh - 120px);
  padding: 12px;
}
.vx-left {
  width: 280px;
  flex-shrink: 0;
  background: #fff;
  border: 1px solid var(--vx-border);
  border-radius: 10px;
  overflow: hidden;
}
.vx-left-head {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 12px 14px;
  border-bottom: 1px solid var(--vx-border);
  font-weight: 600;
  color: var(--vx-text);
}
.vx-type-search {
  padding: 10px 12px 8px;
  border-bottom: 1px solid var(--vx-border);
}
.vx-type-list {
  max-height: calc(100vh - 250px);
  overflow: auto;
}
.vx-type-item {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 10px 8px 10px 12px;
  cursor: pointer;
  border-bottom: 1px solid #f3f2f7;
  &:hover { background: rgba(115, 103, 240, 0.06); }
  &.active {
    background: rgba(115, 103, 240, 0.12);
    .vx-type-name { color: var(--vx-primary); }
  }
}
.vx-type-name { font-weight: 600; color: var(--vx-text); }
.vx-type-code { font-size: 12px; color: #a5a3ae; }
.vx-empty {
  padding: 40px 16px;
  text-align: center;
  color: #a5a3ae;
  font-size: 13px;
}
.vx-right {
  flex: 1;
  background: #fff;
  border: 1px solid var(--vx-border);
  border-radius: 10px;
  padding: 12px 14px;
  min-width: 0;
}
.vx-toolbar {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-bottom: 12px;
  gap: 12px;
}
.vx-title { font-size: 16px; font-weight: 700; color: #5d596c; }
.vx-sub { font-size: 12px; color: #a5a3ae; margin-top: 2px; }
.vx-tree-name {
  font-weight: 600;
  color: var(--vx-text);
}
.vx-data-table.is-tree {
  :deep(.ant-table-row-level-1) .vx-tree-name,
  :deep(.ant-table-row-level-2) .vx-tree-name,
  :deep(.ant-table-row-level-3) .vx-tree-name {
    font-weight: 500;
    color: #6f6b7d;
  }
  :deep(.ant-table-row-indent + .ant-table-row-expand-icon) {
    margin-right: 8px;
  }
}
.vx-preview-tag {
  display: inline-flex;
  align-items: center;
  padding: 2px 10px;
  border-radius: 6px;
  font-weight: 600;
  font-size: 12px;
}
.vx-color-cell {
  display: inline-flex;
  align-items: center;
  gap: 6px;
  font-size: 12px;
  i {
    width: 12px;
    height: 12px;
    border-radius: 3px;
    border: 1px solid #ebe9f1;
  }
}
.vx-muted { color: #a5a3ae; font-size: 12px; }
.vx-color-row {
  display: flex;
  gap: 8px;
  align-items: center;
}
.vx-color-input {
  width: 36px;
  height: 32px;
  padding: 0;
  border: 1px solid var(--vx-border);
  border-radius: 6px;
  cursor: pointer;
  background: transparent;
}
.vx-palette {
  display: flex;
  flex-wrap: wrap;
  gap: 6px;
  margin-top: 8px;
}
.vx-modal-form {
  padding: 4px 4px 0;
}
.danger { color: #ea5455; }
</style>
