<script lang="ts" setup>
import { onMounted, reactive, ref } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import { useMessage } from '@kingcmaioa/hooks';
import { getList as getCustomerList } from '#/api/kcg/customerCenter';
import { createStore, getStoreInfo, updateStore } from '#/api/kcg/storeMgmt';

defineOptions({ name: 'KcgStoreProfileForm' });

const router = useRouter();
const route = useRoute();
const { createMessage } = useMessage();
const saving = ref(false);
const customerOpts = ref<{ label: string; value: string }[]>([]);
const fileList = ref<any[]>([]);

const form = reactive({
  id: '',
  customerId: (route.query.customerId as string) || undefined,
  companyId: undefined as string | undefined,
  storeName: '',
  storeType: '超市',
  country: '美国',
  state: '',
  city: '',
  address: '',
  storePhone: '',
  bizStatus: 'operating',
  contactName: '',
  contactPhone: '',
  contactEmail: '',
});

const photoCards = [
  { key: 'storefront', label: '门店照片（必填）', bg: '#E8E0FF', limit: 9, tip: '可上传多张，拖拽或点击上传' },
  { key: 'display', label: '店内陈列', bg: '#F5F0FF', limit: 9, tip: '可上传多张，拖拽或点击上传' },
] as const;

const photoLists = reactive<Record<string, any[]>>({
  storefront: [],
  display: [],
});

function toImgItem(p: any) {
  const url = p.fileUrl || p.url || '';
  if (!url) return null;
  return {
    fileId: p.fileId || url,
    name: p.fileName || p.name || 'photo.jpg',
    thumbUrl: p.thumbUrl || url,
    url,
  };
}

function toFileItem(p: any) {
  const url = p.fileUrl || p.url || '';
  if (!url) return null;
  return {
    fileId: p.fileId || url,
    name: p.fileName || p.name || 'file',
    url,
  };
}

function buildPhotos() {
  const rows: any[] = [];
  for (const p of photoCards) {
    for (const item of photoLists[p.key] || []) {
      const url = item.url || item.thumbUrl;
      if (!url) continue;
      rows.push({
        photoType: p.key,
        fileUrl: url,
        fileName: item.name || `${p.key}.jpg`,
      });
    }
  }
  for (const item of fileList.value || []) {
    const url = item.url || item.fileUrl;
    if (!url) continue;
    rows.push({
      photoType: 'file',
      fileUrl: url,
      fileName: item.name || 'file',
    });
  }
  return rows;
}

async function loadCustomers() {
  try {
    const res: any = await getCustomerList({ currentPage: 1, pageSize: 500 });
    const payload = res?.data || res || {};
    customerOpts.value = (payload.list || []).map((c: any) => {
      const name = c.legalName || c.dbaName || '-';
      const no = c.applyNo || c.accountNo || '';
      return {
        value: c.id,
        label: no ? `${name}（${no}）` : name,
      };
    });
  } catch {
    customerOpts.value = [];
  }
}

async function loadDetail() {
  const id = route.query.id as string;
  if (!id) return;
  try {
    const res: any = await getStoreInfo(id);
    const d = res?.data || res || {};
    Object.assign(form, {
      id: d.id,
      customerId: d.customerId || form.customerId,
      companyId: d.companyId,
      storeName: d.storeName,
      storeType: d.storeType,
      country: d.country || '美国',
      state: d.state,
      city: d.city,
      address: d.address,
      storePhone: d.storePhone,
      bizStatus: d.bizStatus || 'operating',
      contactName: d.contactName,
      contactPhone: d.contactPhone,
      contactEmail: d.contactEmail,
    });
    photoLists.storefront = [];
    photoLists.display = [];
    fileList.value = [];
    for (const p of d.photos || []) {
      const type = (p.photoType || '').toLowerCase();
      if (type === 'file') {
        const f = toFileItem(p);
        if (f) fileList.value.push(f);
        continue;
      }
      const item = toImgItem(p);
      if (!item) continue;
      if (type === 'storefront' || type === 'display') {
        photoLists[type].push(item);
      } else if (type === 'exterior' || type === 'other') {
        photoLists.storefront.push(item);
      }
    }
  } catch {
    createMessage.error('加载门店失败');
  }
}

async function save() {
  if (!form.customerId) {
    createMessage.error('请选择所属客户');
    return;
  }
  if (!form.storeName?.trim()) {
    createMessage.error('请填写门店名称');
    return;
  }
  if (!(photoLists.storefront || []).length) {
    createMessage.error('至少需要上传一张门店照片');
    return;
  }
  saving.value = true;
  try {
    const payload = {
      id: form.id || undefined,
      customerId: form.customerId,
      // 公司壳由后端根据客户自动推导/建壳，前端不再选公司
      companyId: form.companyId || undefined,
      storeName: form.storeName.trim(),
      storeType: form.storeType,
      country: form.country,
      state: form.state,
      city: form.city,
      address: form.address,
      storePhone: form.storePhone,
      bizStatus: form.bizStatus,
      contactName: form.contactName,
      contactPhone: form.contactPhone,
      contactEmail: form.contactEmail,
      photos: buildPhotos(),
    };
    if (form.id) {
      await updateStore(payload);
    } else {
      await createStore(payload);
    }
    createMessage.success('门店档案已保存');
    const q = form.customerId ? `?customerId=${form.customerId}` : '';
    router.push(`/kcg/storeMgmt/store/index${q}`);
  } catch (e: any) {
    createMessage.error(e?.message || '保存失败');
  } finally {
    saving.value = false;
  }
}

onMounted(async () => {
  await loadCustomers();
  await loadDetail();
});
</script>

<template>
  <div class="vx-page">
    <div class="vx-head">
      <div class="vx-actions">
        <a-button @click="router.back()">返回</a-button>
        <a-button type="primary" class="vx-primary" :loading="saving" @click="save">保存门店档案</a-button>
      </div>
    </div>

    <div class="vx-card">
      <div class="vx-section-title">门店基本信息</div>
      <a-alert
        type="info"
        show-icon
        style="margin-bottom: 16px"
        message="先建客户（公司主体），再在客户下新建门店。请选择所属客户。"
      />
      <a-form layout="vertical">
        <a-row :gutter="16">
          <a-col :span="8">
            <a-form-item label="所属客户" required>
              <a-select
                v-model:value="form.customerId"
                allow-clear
                show-search
                option-filter-prop="label"
                :options="customerOpts"
                placeholder="请选择客户（公司）"
                :disabled="!!route.query.customerId && !form.id"
              />
            </a-form-item>
          </a-col>
          <a-col :span="8">
            <a-form-item label="门店名称" required>
              <a-input v-model:value="form.storeName" placeholder="Sunrise Market – Arcadia" />
            </a-form-item>
          </a-col>
          <a-col :span="8">
            <a-form-item label="门店类型">
              <a-input v-model:value="form.storeType" placeholder="超市" />
            </a-form-item>
          </a-col>
          <a-col :span="8">
            <a-form-item label="国家/地区">
              <a-input v-model:value="form.country" />
            </a-form-item>
          </a-col>
          <a-col :span="8">
            <a-form-item label="州">
              <a-input v-model:value="form.state" placeholder="CA" />
            </a-form-item>
          </a-col>
          <a-col :span="8">
            <a-form-item label="城市">
              <a-input v-model:value="form.city" placeholder="Arcadia" />
            </a-form-item>
          </a-col>
          <a-col :span="16">
            <a-form-item label="门店地址">
              <a-input v-model:value="form.address" placeholder="175 W Duarte Rd, Arcadia, CA 91007" />
            </a-form-item>
          </a-col>
          <a-col :span="8">
            <a-form-item label="门店电话">
              <a-input v-model:value="form.storePhone" placeholder="+1 (626) 555-1234" />
            </a-form-item>
          </a-col>
          <a-col :span="8">
            <a-form-item label="经营状态">
              <a-select
                v-model:value="form.bizStatus"
                :options="[
                  { value: 'operating', label: '营业中' },
                  { value: 'paused', label: '暂停' },
                  { value: 'closed', label: '关闭' },
                ]"
              />
            </a-form-item>
          </a-col>
          <a-col :span="8">
            <a-form-item label="联系人">
              <a-input v-model:value="form.contactName" />
            </a-form-item>
          </a-col>
          <a-col :span="8">
            <a-form-item label="联系电话">
              <a-input v-model:value="form.contactPhone" />
            </a-form-item>
          </a-col>
          <a-col :span="8">
            <a-form-item label="联系邮箱">
              <a-input v-model:value="form.contactEmail" />
            </a-form-item>
          </a-col>
        </a-row>
      </a-form>
    </div>

    <div class="vx-card">
      <div class="vx-section-title">门店照片</div>
      <div class="vx-photos">
        <div v-for="p in photoCards" :key="p.key" class="vx-photo" :style="{ background: p.bg }">
          <div class="lab">{{ p.label }}</div>
          <kingcmaioa-upload-img
            v-model:value="photoLists[p.key]"
            show-type="dragger"
            :limit="p.limit"
            :file-size="10"
            size-unit="MB"
            :tip-text="p.tip"
          />
        </div>
      </div>
      <div class="vx-tip">支持拖拽或点击上传 JPG / PNG。门店照片至少一张，可上传多张。</div>
    </div>

    <div class="vx-card">
      <div class="vx-section-title">附件文件</div>
      <kingcmaioa-upload-file
        v-model:value="fileList"
        show-type="dragger"
        :limit="10"
        :file-size="20"
        size-unit="MB"
        accept=".pdf,.doc,.docx,.xls,.xlsx,.jpg,.jpeg,.png,.zip"
        tip-text="点击或拖拽上传合同、执照等附件，支持 PDF / Word / Excel / 图片 / ZIP"
      />
    </div>
  </div>
</template>

<style scoped>
.vx-page {
  --vx-primary: #8b7cf6;
  --vx-primary-soft: #ede9fe;
  --vx-border: #e8e0ff;
  min-height: 100%;
  padding: 16px 20px 28px;
  background: linear-gradient(180deg, #f7f5ff 0%, #faf8ff 100%);
  color: #4b4664;
}
.vx-head { display: flex; justify-content: flex-end; gap: 12px; margin-bottom: 14px; }
.vx-actions { display: flex; gap: 8px; }
.vx-card { background: #fff; border: 1px solid var(--vx-border); border-radius: 12px; padding: 16px 18px; margin-bottom: 12px; }
.vx-section-title { font-weight: 600; margin-bottom: 12px; }
.vx-primary { background: var(--vx-primary) !important; border-color: var(--vx-primary) !important; }
.vx-photos { display: grid; grid-template-columns: repeat(2, 1fr); gap: 12px; margin-bottom: 12px; }
.vx-photo { border-radius: 12px; padding: 12px; border: 1px dashed #cfc4ff; }
.vx-photo .lab { font-size: 13px; font-weight: 600; margin-bottom: 8px; color: #5a5480; }
.vx-photo :deep(.img-uploader-dragger) { min-height: 110px; border-color: #cfc4ff !important; background: rgba(255,255,255,0.7); }
.vx-photo :deep(.ant-upload-text) { color: #6d5ae6; font-size: 13px; }
.vx-tip { background: var(--vx-primary-soft); border: 1px dashed var(--vx-primary); border-radius: 8px; padding: 10px 14px; font-size: 12px; }
@media (max-width: 900px) { .vx-photos { grid-template-columns: 1fr; } }
</style>
