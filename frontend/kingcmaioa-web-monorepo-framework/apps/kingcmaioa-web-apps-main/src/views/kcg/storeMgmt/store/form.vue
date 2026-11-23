<script lang="ts" setup>
import { computed, onMounted, reactive, ref } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import { useMessage } from '@kingcmaioa/hooks';
import { useI18n } from '@vben/locales';
import { getList as getCustomerList } from '#/api/kcg/customerCenter';
import { createStore, getStoreInfo, updateStore } from '#/api/kcg/storeMgmt';

defineOptions({ name: 'KcgStoreProfileForm' });

const router = useRouter();
const route = useRoute();
const { t } = useI18n();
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

const photoCards = computed(() => [
  { key: 'storefront', label: t('kcg.storeMgmt.store.storePhotoRequired'), bg: '#E8E0FF', limit: 9, tip: t('kcg.storeMgmt.store.uploadMany') },
  { key: 'display', label: t('kcg.storeMgmt.store.storeDisplay'), bg: '#F5F0FF', limit: 9, tip: t('kcg.storeMgmt.store.uploadMany') },
]);

const businessStatusOptions = computed(() => [
  { value: 'operating', label: t('kcg.storeMgmt.store.operating') },
  { value: 'paused', label: t('kcg.storeMgmt.store.paused') },
  { value: 'closed', label: t('kcg.storeMgmt.store.closed') },
]);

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
  for (const p of photoCards.value) {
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
        const target = photoLists[type];
        if (target) target.push(item);
      } else if (type === 'exterior' || type === 'other') {
        photoLists.storefront.push(item);
      }
    }
  } catch {
    createMessage.error(t('kcg.storeMgmt.store.loadFailed'));
  }
}

async function save() {
  if (!form.customerId) {
    createMessage.error(t('kcg.storeMgmt.store.selectCustomerRequired'));
    return;
  }
  if (!form.storeName?.trim()) {
    createMessage.error(t('kcg.storeMgmt.store.storeNameRequired'));
    return;
  }
  if (!(photoLists.storefront || []).length) {
    createMessage.error(t('kcg.storeMgmt.store.photoRequired'));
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
    createMessage.success(t('kcg.storeMgmt.store.saved'));
    const q = form.customerId ? `?customerId=${form.customerId}` : '';
    router.push(`/kcg/storeMgmt/store/index${q}`);
  } catch (e: any) {
    createMessage.error(e?.message || t('kcg.storeMgmt.store.saveFailed'));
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
        <a-button @click="router.back()">{{ t('kcg.storeMgmt.store.back') }}</a-button>
        <a-button type="primary" class="vx-primary" :loading="saving" @click="save">{{ t('kcg.storeMgmt.store.saveProfile') }}</a-button>
      </div>
    </div>

    <div class="vx-card">
      <div class="vx-section-title">{{ t('kcg.storeMgmt.store.basicInfo') }}</div>
      <a-alert
        type="info"
        show-icon
        style="margin-bottom: 16px"
        :message="t('kcg.storeMgmt.store.createCustomerFirst')"
      />
      <a-form layout="vertical">
        <a-row :gutter="16">
          <a-col :span="8">
            <a-form-item :label="t('kcg.storeMgmt.store.customer')" required>
              <a-select
                v-model:value="form.customerId"
                allow-clear
                show-search
                option-filter-prop="label"
                :options="customerOpts"
                :placeholder="t('kcg.storeMgmt.store.selectCustomer')"
                :disabled="!!route.query.customerId && !form.id"
              />
            </a-form-item>
          </a-col>
          <a-col :span="8">
            <a-form-item :label="t('kcg.storeMgmt.store.storeName')" required>
              <a-input v-model:value="form.storeName" placeholder="Sunrise Market – Arcadia" />
            </a-form-item>
          </a-col>
          <a-col :span="8">
            <a-form-item :label="t('kcg.storeMgmt.store.storeType')">
              <a-input v-model:value="form.storeType" placeholder="Supermarket" />
            </a-form-item>
          </a-col>
          <a-col :span="8">
            <a-form-item :label="t('kcg.storeMgmt.store.countryRegion')">
              <a-input v-model:value="form.country" />
            </a-form-item>
          </a-col>
          <a-col :span="8">
            <a-form-item :label="t('kcg.storeMgmt.store.state')">
              <a-input v-model:value="form.state" placeholder="CA" />
            </a-form-item>
          </a-col>
          <a-col :span="8">
            <a-form-item :label="t('kcg.storeMgmt.store.city')">
              <a-input v-model:value="form.city" placeholder="Arcadia" />
            </a-form-item>
          </a-col>
          <a-col :span="16">
            <a-form-item :label="t('kcg.storeMgmt.store.storeAddress')">
              <a-input v-model:value="form.address" placeholder="175 W Duarte Rd, Arcadia, CA 91007" />
            </a-form-item>
          </a-col>
          <a-col :span="8">
            <a-form-item :label="t('kcg.storeMgmt.store.storePhone')">
              <a-input v-model:value="form.storePhone" placeholder="+1 (626) 555-1234" />
            </a-form-item>
          </a-col>
          <a-col :span="8">
            <a-form-item :label="t('kcg.storeMgmt.store.businessStatus')">
              <a-select
                v-model:value="form.bizStatus"
                :options="businessStatusOptions"
              />
            </a-form-item>
          </a-col>
          <a-col :span="8">
            <a-form-item :label="t('kcg.storeMgmt.store.contact')">
              <a-input v-model:value="form.contactName" />
            </a-form-item>
          </a-col>
          <a-col :span="8">
            <a-form-item :label="t('kcg.storeMgmt.store.contactPhone')">
              <a-input v-model:value="form.contactPhone" />
            </a-form-item>
          </a-col>
          <a-col :span="8">
            <a-form-item :label="t('kcg.storeMgmt.store.contactEmail')">
              <a-input v-model:value="form.contactEmail" />
            </a-form-item>
          </a-col>
        </a-row>
      </a-form>
    </div>

    <div class="vx-card">
      <div class="vx-section-title">{{ t('kcg.storeMgmt.store.storePhotos') }}</div>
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
      <div class="vx-tip">{{ t('kcg.storeMgmt.store.photoUploadNotice') }}</div>
    </div>

    <div class="vx-card">
      <div class="vx-section-title">{{ t('kcg.storeMgmt.store.attachments') }}</div>
      <kingcmaioa-upload-file
        v-model:value="fileList"
        show-type="dragger"
        :limit="10"
        :file-size="20"
        size-unit="MB"
        accept=".pdf,.doc,.docx,.xls,.xlsx,.jpg,.jpeg,.png,.zip"
        :tip-text="t('kcg.storeMgmt.store.attachmentUpload')"
      />
    </div>
  </div>
</template>

<style scoped>
.vx-page {
  --vx-primary: #8b7cf6;
  --vx-primary-soft: #ede9fe;
  --vx-border: #e8e0ff;
  box-sizing: border-box;
  min-height: 100%;
  height: auto;
  overflow: visible;
  padding: 16px 20px 28px;
  background: linear-gradient(180deg, #f7f5ff 0%, #faf8ff 100%);
  color: #4b4664;
  -webkit-overflow-scrolling: touch;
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
