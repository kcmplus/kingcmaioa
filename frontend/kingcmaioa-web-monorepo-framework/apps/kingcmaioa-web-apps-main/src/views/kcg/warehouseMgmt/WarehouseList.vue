<script lang="ts" setup>
import { onMounted, reactive, ref } from 'vue';
import { useMessage } from '@kingcmaioa/hooks';
import { useKcgBtnAuth } from '../_shared/useKcgBtnAuth';
import { BasicModal, useModal } from '@kingcmaioa/ui/modal';
import { batchDelete, create, del, getList, update } from '#/api/kcg/warehouseMgmt';
import KcgListPager from '../_shared/KcgListPager.vue';

const props = defineProps<{
  regionType: 'domestic' | 'overseas';
  title: string;
}>();

const { createMessage, createConfirm } = useMessage();
const { btn } = useKcgBtnAuth(['btn_remove', 'btn_batchRemove']);

const loading = ref(false);
const list = ref<Recordable[]>([]);
const selectedRowKeys = ref<string[]>([]);

const total = ref(0);
const saving = ref(false);
const editingId = ref('');
const [registerModal, { openModal, closeModal, setModalProps }] = useModal();

const query = reactive({
  keyword: '',
  enabledMark: undefined as number | undefined,
  currentPage: 1,
  pageSize: 10,
});

const form = reactive({
  whCode: '',
  whName: '',
  country: '',
  city: '',
  storageCond: '常温',
  address: '',
  managerName: '',
  contactPhone: '',
  enabledMark: 1,
  sortCode: 0 as number,
  remark: '',
});

const storageOpts = [
  { label: '常温', value: '常温' },
  { label: '冷藏', value: '冷藏' },
  { label: '冷冻', value: '冷冻' },
  { label: '恒温', value: '恒温' },
];

const columns = [
  { title: '仓库编码', dataIndex: 'whCode', width: 120 },
  { title: '仓库名称', dataIndex: 'whName', width: 160 },
  { title: '国家/地区', dataIndex: 'country', width: 100 },
  { title: '城市', dataIndex: 'city', width: 100 },
  { title: '存储条件', dataIndex: 'storageCond', width: 90 },
  { title: '地址', dataIndex: 'address', ellipsis: true },
  { title: '负责人', dataIndex: 'managerName', width: 90 },
  { title: '电话', dataIndex: 'contactPhone', width: 130 },
  { title: '状态', dataIndex: 'enabledMark', width: 80 },
  { title: '操作', key: 'action', width: 140, fixed: 'right' as const },
];

function resetForm() {
  form.whCode = '';
  form.whName = '';
  form.country = props.regionType === 'domestic' ? '中国' : '美国';
  form.city = '';
  form.storageCond = '常温';
  form.address = '';
  form.managerName = '';
  form.contactPhone = '';
  form.enabledMark = 1;
  form.sortCode = 0;
  form.remark = '';
}

async function loadData() {
  loading.value = true;
  try {
    const res = await getList({
      keyword: query.keyword,
      regionType: props.regionType,
      enabledMark: query.enabledMark,
      currentPage: query.currentPage,
      pageSize: query.pageSize,
    });
    const payload = res?.data || res || {};
    list.value = (payload.list || []).map((r: Recordable) => ({ ...r, id: r.id || r.f_id }));
    total.value = Number(payload.pagination?.total || payload.total || list.value.length);
  } catch (e: any) {
    createMessage.error(e?.message || '加载失败');
  } finally {
    loading.value = false;
  }
}

function onSearch() {
  query.currentPage = 1;
  loadData();
}

function openCreate() {
  editingId.value = '';
  resetForm();
  openModal(true, { title: `新建${props.title}` });
}

function openEdit(row: Recordable) {
  editingId.value = row.id;
  form.whCode = row.whCode || '';
  form.whName = row.whName || '';
  form.country = row.country || (props.regionType === 'domestic' ? '中国' : '美国');
  form.city = row.city || '';
  form.storageCond = row.storageCond || '常温';
  form.address = row.address || '';
  form.managerName = row.managerName || '';
  form.contactPhone = row.contactPhone || '';
  form.enabledMark = row.enabledMark == null ? 1 : Number(row.enabledMark);
  form.sortCode = Number(row.sortCode || 0);
  form.remark = row.remark || '';
  openModal(true, { title: `编辑${props.title}` });
}

async function onSave() {
  if (!form.whCode?.trim()) {
    createMessage.warning('请填写仓库编码');
    return;
  }
  if (!form.whName?.trim()) {
    createMessage.warning('请填写仓库名称');
    return;
  }
  saving.value = true;
  setModalProps({ confirmLoading: true });
  try {
    const body = {
      ...form,
      whCode: form.whCode.trim(),
      whName: form.whName.trim(),
      regionType: props.regionType,
      id: editingId.value || undefined,
    };
    if (editingId.value) {
      await update(body);
      createMessage.success('已保存');
    } else {
      await create(body);
      createMessage.success('已创建');
    }
    closeModal();
    loadData();
  } catch (e: any) {
    createMessage.error(e?.message || '保存失败');
  } finally {
    saving.value = false;
    setModalProps({ confirmLoading: false });
  }
}

function onBatchDelete() {
  if (!selectedRowKeys.value.length) return;
  createConfirm({
    iconType: 'warning',
    title: '批量删除',
    content: `确认删除选中的 ${selectedRowKeys.value.length} 个仓库？`,
    onOk: async () => {
      await batchDelete([...selectedRowKeys.value]);
      createMessage.success('已删除');
      selectedRowKeys.value = [];
      loadData();
    },
  });
}

function onDelete(row: Recordable) {
  createConfirm({
    iconType: 'warning',
    title: '删除仓库',
    content: `确认删除「${row.whName || row.whCode}」？`,
    onOk: async () => {
      await del(row.id);
      createMessage.success('已删除');
      loadData();
    },
  });
}

function onPageChange(page: number, pageSize: number) {
  query.currentPage = page;
  query.pageSize = pageSize;
  loadData();
}

onMounted(loadData);
</script>

<template>
  <div class="wh-page">
    <div class="wh-head">
      <div class="wh-title">{{ title }}</div>
      <div style="display:flex;gap:8px">
        <a-button v-if="btn('btn_batchRemove')" danger :disabled="!selectedRowKeys.length" @click="onBatchDelete">批量删除</a-button>
        <a-button type="primary" @click="openCreate">+ 新建仓库</a-button>
      </div>
    </div>

    <div class="wh-filter">
      <a-input
        v-model:value="query.keyword"
        allow-clear
        placeholder="编码 / 名称 / 城市 / 地址 / 负责人"
        style="width: 280px"
        @press-enter="onSearch"
      />
      <a-select
        v-model:value="query.enabledMark"
        allow-clear
        placeholder="状态"
        style="width: 120px"
        :options="[
          { label: '启用', value: 1 },
          { label: '停用', value: 0 },
        ]"
      />
      <a-button type="primary" @click="onSearch">查询</a-button>
      <a-button
        @click="
          () => {
            query.keyword = '';
            query.enabledMark = undefined;
            onSearch();
          }
        "
      >
        重置
      </a-button>
    </div>

    <div class="wh-card">
      <a-table
        row-key="id"
        size="middle"
        :loading="loading"
        :columns="columns"
        :data-source="list"
        :pagination="false"
        :scroll="{ x: 1100 }"
       :row-selection="{ selectedRowKeys, onChange: (keys: string[]) => (selectedRowKeys = keys) }">
        <template #bodyCell="{ column, record }">
          <template v-if="column.dataIndex === 'enabledMark'">
            <a-tag :color="record.enabledMark === 1 ? 'success' : 'default'">
              {{ record.enabledMark === 1 ? '启用' : '停用' }}
            </a-tag>
          </template>
          <template v-else-if="column.key === 'action'">
            <a class="wh-link" @click="openEdit(record)">编辑</a>
            <a v-if="btn('btn_remove')" class="wh-link danger" @click="onDelete(record)">删除</a>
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

    <BasicModal
      @register="registerModal"
      :title="editingId ? `编辑${title}` : `新建${title}`"
      :width="640"
      :centered="true"
      :mask-closable="false"
      :destroy-on-close="true"
      show-ok-btn
      ok-text="保存"
      @ok="onSave"
    >
      <a-form layout="vertical" class="wh-form">
        <a-row :gutter="12">
          <a-col :span="12">
            <a-form-item label="仓库编码" required>
              <a-input v-model:value="form.whCode" placeholder="如 CN-SH-01 / US-NJ" />
            </a-form-item>
          </a-col>
          <a-col :span="12">
            <a-form-item label="仓库名称" required>
              <a-input v-model:value="form.whName" placeholder="请输入仓库名称" />
            </a-form-item>
          </a-col>
          <a-col :span="12">
            <a-form-item label="国家/地区">
              <a-input v-model:value="form.country" />
            </a-form-item>
          </a-col>
          <a-col :span="12">
            <a-form-item label="城市">
              <a-input v-model:value="form.city" />
            </a-form-item>
          </a-col>
          <a-col :span="12">
            <a-form-item label="存储条件">
              <a-select v-model:value="form.storageCond" :options="storageOpts" />
            </a-form-item>
          </a-col>
          <a-col :span="12">
            <a-form-item label="状态">
              <a-select
                v-model:value="form.enabledMark"
                :options="[
                  { label: '启用', value: 1 },
                  { label: '停用', value: 0 },
                ]"
              />
            </a-form-item>
          </a-col>
          <a-col :span="24">
            <a-form-item label="地址">
              <a-input v-model:value="form.address" placeholder="仓库详细地址" />
            </a-form-item>
          </a-col>
          <a-col :span="12">
            <a-form-item label="负责人">
              <a-input v-model:value="form.managerName" />
            </a-form-item>
          </a-col>
          <a-col :span="12">
            <a-form-item label="联系电话">
              <a-input v-model:value="form.contactPhone" />
            </a-form-item>
          </a-col>
          <a-col :span="12">
            <a-form-item label="排序">
              <a-input-number v-model:value="form.sortCode" :min="0" style="width: 100%" />
            </a-form-item>
          </a-col>
          <a-col :span="24">
            <a-form-item label="备注">
              <a-textarea v-model:value="form.remark" :rows="2" />
            </a-form-item>
          </a-col>
        </a-row>
      </a-form>
    </BasicModal>
  </div>
</template>

<style scoped>
.wh-page {
  padding: 16px 18px 28px;
  background: #f5f5f9;
  min-height: 100%;
}
.wh-head {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-bottom: 12px;
}
.wh-title {
  font-size: 20px;
  font-weight: 800;
  color: #1f2937;
}
.wh-filter {
  display: flex;
  gap: 10px;
  flex-wrap: wrap;
  margin-bottom: 12px;
  padding: 12px 14px;
  background: #fff;
  border: 1px solid #e8e4f5;
  border-radius: 10px;
}
.wh-card {
  background: #fff;
  border: 1px solid #e8e4f5;
  border-radius: 10px;
  padding: 12px;
}
.wh-pager {
  display: flex;
  justify-content: flex-end;
  margin-top: 12px;
}
.wh-link {
  color: #6d5ef0;
  margin-right: 12px;
  cursor: pointer;
}
.wh-link.danger {
  color: #dc2626;
}
.wh-form {
  padding-top: 4px;
}

/* sticky pager shell (aligned with customerCenter) */
.wh-page {
  display: flex;
  flex-direction: column;
  height: 100%;
  min-height: 0;
  overflow: hidden;
  box-sizing: border-box;
}
.wh-page .kcg-table-card {
  flex: 1;
  min-height: 0;
  overflow: auto;
}
.wh-page .kcg-pager {
  flex-shrink: 0;
}

</style>
