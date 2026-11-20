<script lang="ts" setup>
import { onMounted, reactive, ref } from 'vue';
import { useRouter } from 'vue-router';
import { useMessage } from '@kingcmaioa/hooks';
import { useKcgBtnAuth } from '../../_shared/useKcgBtnAuth';
import { BasicModal, useModal } from '@kingcmaioa/ui/modal';
import { batchDeleteCompany, createCompany, createCustomerFromCompany, deleteCompany, getCompanyInfo, getCompanyList } from '#/api/kcg/storeMgmt';
import { accountMap, creditDisplay, creditMap, lb, tradeMap } from '../helper/labels';
import KcgListPager from '../../_shared/KcgListPager.vue';

defineOptions({ name: 'KcgStoreCompanyList' });

const router = useRouter();
const { createMessage, createConfirm } = useMessage();
const { btn } = useKcgBtnAuth(['btn_remove', 'btn_batchRemove']);

const loading = ref(false);
const list = ref<any[]>([]);
const selectedRowKeys = ref<string[]>([]);

const total = ref(0);
const expandedRowKeys = ref<string[]>([]);
const saving = ref(false);
const creatingCustomerId = ref('');
const [registerCompanyModal, { openModal: openCompanyModal, closeModal: closeCompanyModal }] = useModal();

const customerStatusMap: Record<string, string> = {
  pending: '待完善',
  reviewing: '审核中',
  approved: '已通过',
  rejected: '已驳回',
};

const query = reactive({
  keyword: '',
  accountStatus: undefined as string | undefined,
  creditStatus: undefined as string | undefined,
  currentPage: 1,
  pageSize: 10,
});

const form = reactive({ companyName: '', legalName: '', dbaName: '' });

const accountOpts = Object.entries(accountMap).map(([value, label]) => ({ value, label }));
const creditOpts = Object.entries(creditMap).map(([value, label]) => ({ value, label }));

const columns = [
  { title: '客户账户', dataIndex: 'accountNo', key: 'accountNo', width: 130 },
  { title: '客户公司', dataIndex: 'companyName', key: 'companyName', width: 180 },
  { title: '客户档案', key: 'customer', width: 160 },
  { title: '关联门店', key: 'stores', width: 110 },
  { title: '开户状态', key: 'accountStatus', width: 100 },
  { title: '授信额度 / 账期', key: 'credit', width: 150 },
  { title: '交易方式', key: 'tradeMethod', width: 100 },
  { title: '下一步', key: 'next', width: 150 },
  { title: '操作', key: 'action', width: 100, fixed: 'right' as const },
];

function unwrapList(res: any) {
  const payload = res?.data || res || {};
  const rows = payload.list || payload.records || [];
  const page = payload.pagination || {};
  return {
    list: rows,
    total: Number(page.total ?? page.records ?? rows.length) || 0,
  };
}

async function loadData() {
  loading.value = true;
  try {
    const res = await getCompanyList({ ...query });
    const data = unwrapList(res);
    list.value = data.list;
    total.value = data.total;
  } catch {
    list.value = [];
    total.value = 0;
  } finally {
    loading.value = false;
  }
}

async function onExpand(expanded: boolean, record: any) {
  if (!expanded) {
    expandedRowKeys.value = expandedRowKeys.value.filter((k) => k !== record.id);
    return;
  }
  expandedRowKeys.value = [record.id];
  try {
    const info: any = await getCompanyInfo(record.id);
    const payload = info?.data || info || {};
    record._stores = payload.stores || [];
  } catch {
    record._stores = [];
  }
}

function nextAction(record: any) {
  if (!record.customerId) {
    return { text: '创建客户档案', go: () => onCreateCustomer(record) };
  }
  if (record.accountStatus === 'profile') {
    return { text: '填写开户资料', go: () => router.push(`/kcg/storeMgmt/onboard/form?companyId=${record.id}`) };
  }
  if (record.accountStatus === 'auditing') {
    return { text: '审核开户', go: () => router.push(`/kcg/storeMgmt/onboard/index?keyword=${encodeURIComponent(record.companyName || '')}`) };
  }
  return { text: '查看门店', go: () => router.push(`/kcg/storeMgmt/store/index?companyId=${record.id}`) };
}

async function onCreateCustomer(record: any) {
  if (!record?.id || creatingCustomerId.value) return;
  creatingCustomerId.value = record.id;
  try {
    const res: any = await createCustomerFromCompany(record.id);
    const customerId = res?.data || res;
    createMessage.success('客户档案已创建');
    await loadData();
    if (customerId) {
      router.push(`/kcg/customerCenter?openId=${customerId}`);
    }
  } catch (e: any) {
    createMessage.error(e?.message || '创建客户档案失败');
  } finally {
    creatingCustomerId.value = '';
  }
}

function openCustomer(record: any) {
  if (!record.customerId) return;
  router.push(`/kcg/customerCenter?openId=${record.customerId}`);
}

function openCreateModal() {
  form.companyName = '';
  form.legalName = '';
  form.dbaName = '';
  openCompanyModal(true);
}

async function saveCompany() {
  if (!form.companyName?.trim()) {
    createMessage.error('请填写公司名称');
    return;
  }
  saving.value = true;
  try {
    await createCompany({
      companyName: form.companyName.trim(),
      legalName: form.legalName || form.companyName.trim(),
      dbaName: form.dbaName || form.companyName.trim(),
    });
    createMessage.success('客户公司已创建');
    closeCompanyModal();
    form.companyName = '';
    form.legalName = '';
    form.dbaName = '';
    query.currentPage = 1;
    await loadData();
  } catch (e: any) {
    createMessage.error(e?.message || '创建失败');
  } finally {
    saving.value = false;
  }
}

function onPageChange(page: number, pageSize: number) {
  query.currentPage = page;
  query.pageSize = pageSize;
  loadData();
}


function pickDelId(row: Recordable = {}) {
  return String(row?.id || row?.f_id || '').trim();
}
function onDelete(row: Recordable) {
  const id = pickDelId(row);
  if (!id) return;
  createConfirm({
    iconType: 'warning',
    title: '确认删除',
    content: '确认删除该记录？删除后不可恢复。',
    onOk: async () => {
      await deleteCompany(id);
      createMessage.success('已删除');
      selectedRowKeys.value = selectedRowKeys.value.filter((k) => k !== id);
      loadData();
    },
  });
}
function onBatchDelete() {
  if (!selectedRowKeys.value.length) return;
  createConfirm({
    iconType: 'warning',
    title: '批量删除',
    content: `确认删除选中的 ${selectedRowKeys.value.length} 条记录？删除后不可恢复。`,
    onOk: async () => {
      await batchDeleteCompany([...selectedRowKeys.value]);
      createMessage.success('已删除');
      selectedRowKeys.value = [];
      loadData();
    },
  });
}

onMounted(loadData);
</script>

<template>
  <div class="vx-page">
    <a-alert
      type="info"
      show-icon
      style="margin-bottom: 12px"
      message="业务入口已调整：请优先在「客户管理」手填公司主体资料，再在客户下新建门店。本页为兼容查看入口。"
    >
      <template #action>
        <a-button size="small" type="primary" @click="router.push('/kcg/customerCenter')">去客户管理</a-button>
      </template>
    </a-alert>
    <div class="vx-card vx-toolbar">
      <div class="vx-filters">
        <a-input v-model:value="query.keyword" allow-clear placeholder="公司名称 / 账户编号" style="width: 240px" @press-enter="loadData" />
        <a-select v-model:value="query.accountStatus" allow-clear placeholder="开户状态" :options="accountOpts" style="width: 150px" />
        <a-select v-model:value="query.creditStatus" allow-clear placeholder="授信状态" :options="creditOpts" style="width: 150px" />
        <a-button v-if="btn('btn_batchRemove')" danger :disabled="!selectedRowKeys.length" @click="onBatchDelete">批量删除</a-button>
        <a-button type="primary" class="vx-primary" @click="() => { query.currentPage = 1; loadData(); }">查询</a-button>
      </div>
      <div class="vx-actions">
        <a-button @click="router.push('/kcg/storeMgmt/store/form')">+ 新增门店</a-button>
        <a-button type="primary" class="vx-primary" @click="router.push('/kcg/customerCenter')">去客户管理建档</a-button>
      </div>
    </div>

    <div class="vx-card">
      <div class="vx-section-title">客户公司与门店数量</div>
      <a-table
        :columns="columns"
        :data-source="list"
        :loading="loading"
        row-key="id"
        :pagination="false"
        :expanded-row-keys="expandedRowKeys"
        @expand="onExpand"
       :row-selection="{ selectedRowKeys, onChange: (keys: string[]) => (selectedRowKeys = keys) }">
        <template #bodyCell="{ column, record }">
          <template v-if="column.key === 'action'">
            <a v-if="btn('btn_remove')" style="color:#dc2626" @click.prevent="onDelete(record)">删除</a>
          </template>
          <template v-else-if="column.key === 'accountNo'">
            <a class="vx-link" @click="onExpand(true, record)">{{ record.accountNo || '-' }}</a>
          </template>
          <template v-else-if="column.key === 'customer'">
            <template v-if="record.customerId">
              <a class="vx-link" @click="openCustomer(record)">{{ record.customerApplyNo || '查看档案' }}</a>
              <div class="vx-sub">{{ customerStatusMap[record.customerStatus] || record.customerStatus || '-' }}</div>
            </template>
            <a v-else class="vx-link" @click="onCreateCustomer(record)">创建客户档案</a>
          </template>
          <template v-else-if="column.key === 'stores'">
            <a class="vx-link" @click="onExpand(!expandedRowKeys.includes(record.id), record)">
              {{ record.storeCount ?? 0 }}家 · 展开
            </a>
          </template>
          <template v-else-if="column.key === 'accountStatus'">
            <span class="vx-tag" :class="record.accountStatus">{{ lb(accountMap, record.accountStatus) }}</span>
          </template>
          <template v-else-if="column.key === 'credit'">
            {{ creditDisplay(record) }}
          </template>
          <template v-else-if="column.key === 'tradeMethod'">
            <span class="vx-tag soft">{{ lb(tradeMap, record.tradeMethod) }}</span>
          </template>
          <template v-else-if="column.key === 'next'">
            <a class="vx-link" @click="nextAction(record).go()">{{ nextAction(record).text }}</a>
          </template>
        </template>
        <template #expandedRowRender="{ record }">
          <div class="vx-expand">
            <div v-for="s in record._stores || []" :key="s.id" class="vx-store-chip" @click="router.push(`/kcg/storeMgmt/store/detail?id=${s.id}`)">
              <b>{{ s.storeNo }}</b>
              <span>{{ s.storeName }}</span>
              <em>{{ lb(accountMap, s.accountStatus) }}</em>
            </div>
            <span v-if="!(record._stores || []).length" class="vx-muted">暂无关联门店</span>
          </div>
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
      @register="registerCompanyModal"
      title="新增客户公司"
      :width="520"
      :centered="true"
      :mask-closable="false"
      :destroy-on-close="true"
      :confirm-loading="saving"
      show-ok-btn
      ok-text="保存"
      cancel-text="取消"
      @ok="saveCompany"
    >
      <a-form layout="vertical" class="company-create-form">
        <a-form-item label="公司名称" required>
          <a-input v-model:value="form.companyName" placeholder="如 Sunrise Trading Inc." allow-clear />
        </a-form-item>
        <a-form-item label="法定名称">
          <a-input v-model:value="form.legalName" placeholder="默认与公司名称相同" allow-clear />
        </a-form-item>
        <a-form-item label="DBA / 营业名称">
          <a-input v-model:value="form.dbaName" placeholder="可选" allow-clear />
        </a-form-item>
      </a-form>
    </BasicModal>
  </div>
</template>

<style scoped>
.vx-page {
  --vx-primary: #8b7cf6;
  --vx-primary-soft: #ede9fe;
  --vx-primary-dark: #6d5ae6;
  --vx-page-bg: #f7f5ff;
  --vx-border: #e8e0ff;
  --vx-text: #4b4664;
  min-height: 100%;
  padding: 16px 20px 28px;
  background: linear-gradient(180deg, #f7f5ff 0%, #faf8ff 100%);
  color: var(--vx-text);
}
.vx-toolbar { display: flex; justify-content: space-between; align-items: center; gap: 12px; flex-wrap: wrap; }
.vx-actions { display: flex; gap: 8px; flex-wrap: wrap; }
.vx-card {
  background: #fff;
  border: 1px solid var(--vx-border);
  border-radius: 12px;
  padding: 16px 18px;
  margin-bottom: 12px;
  box-shadow: 0 2px 12px rgba(109, 90, 230, 0.04);
}
.vx-section-title { font-weight: 600; margin-bottom: 12px; color: #5a5480; }
.vx-filters { display: flex; flex-wrap: wrap; gap: 8px; align-items: center; flex: 1; }
.vx-primary { background: var(--vx-primary) !important; border-color: var(--vx-primary) !important; }
.vx-link { color: var(--vx-primary-dark); cursor: pointer; }
.vx-tag {
  display: inline-block;
  padding: 2px 10px;
  border-radius: 999px;
  font-size: 12px;
  background: var(--vx-primary-soft);
  color: var(--vx-primary-dark);
}
.vx-tag.opened { background: #e8f8ef; color: #1f9d57; }
.vx-tag.auditing { background: #fff4e5; color: #d48806; }
.vx-tag.profile { background: #ede9fe; color: #6d5ae6; }
.vx-tag.rejected { background: #fdecea; color: #cf1322; }
.vx-tag.soft { background: #f3f0ff; }
.vx-expand { display: flex; flex-wrap: wrap; gap: 8px; padding: 4px 0; }
.vx-store-chip {
  display: flex; gap: 8px; align-items: center;
  background: var(--vx-primary-soft);
  border: 1px dashed var(--vx-primary);
  border-radius: 8px;
  padding: 8px 12px;
  cursor: pointer;
  font-size: 13px;
}
.vx-store-chip em { font-style: normal; color: #8b86a5; font-size: 12px; }
.vx-muted { color: #9a95b0; }
.vx-sub { font-size: 12px; color: #9a95b0; margin-top: 2px; }
.vx-pager { display: flex; justify-content: flex-end; margin-top: 12px; }
.company-create-form { padding-top: 8px; }

/* sticky pager shell (aligned with customerCenter) */
.vx-page {
  display: flex;
  flex-direction: column;
  height: 100%;
  min-height: 0;
  overflow: hidden;
  box-sizing: border-box;
}
.vx-page .kcg-table-card {
  flex: 1;
  min-height: 0;
  overflow: auto;
}
.vx-page .kcg-pager {
  flex-shrink: 0;
}

</style>
