<script lang="ts" setup>
/**
 * 销售线索新增/编辑（居中 BasicModal）
 */
import { computed, reactive, ref } from 'vue';
import { useMessage } from '@kingcmaioa/hooks';
import { BasicModal, useModal } from '@kingcmaioa/ui/modal';
import { create, getInfo, update } from '#/api/kcg/salesLead';
import { parseImages } from '#/views/kcg/productCenter/helper/options';

defineOptions({ name: 'KcgSalesLeadForm' });

const emit = defineEmits<{ done: [payload?: { id?: string; leadNo?: string }] }>();
const { createMessage } = useMessage();
const [registerModal, { openModal, closeModal }] = useModal();

const submitting = ref(false);
const editId = ref('');
const photoList = ref<any[]>([]);
const form = reactive({
  leadNo: '',
  productName: '',
  spec: '',
  price: undefined as number | undefined,
  remark: '',
});

const isEdit = computed(() => !!editId.value);
const title = computed(() => (isEdit.value ? '编辑销售线索' : '新增销售线索'));

function reset() {
  editId.value = '';
  form.leadNo = '';
  form.productName = '';
  form.spec = '';
  form.price = undefined;
  form.remark = '';
  photoList.value = [];
}

function toJson(list: any[]) {
  if (!list?.length) return '';
  try {
    return JSON.stringify(list);
  } catch {
    return '';
  }
}

async function open(record?: Recordable) {
  reset();
  const id = String(record?.id || record?.f_id || '').trim();
  if (id) {
    editId.value = id;
    try {
      const res: any = await getInfo(id);
      const info = res?.data || res || {};
      form.leadNo = info.leadNo || '';
      form.productName = info.productName || '';
      form.spec = info.spec || '';
      form.price = info.price != null && info.price !== '' ? Number(info.price) : undefined;
      form.remark = info.remark || '';
      photoList.value = parseImages(info.photoFiles);
    } catch (e: any) {
      createMessage.error(e?.message || '加载失败');
      return;
    }
  }
  openModal(true);
}

async function onOk() {
  const name = String(form.productName || '').trim();
  if (!name) {
    createMessage.warning('请填写商品名称');
    return;
  }
  submitting.value = true;
  try {
    const payload = {
      id: editId.value || undefined,
      productName: name,
      spec: String(form.spec || '').trim() || undefined,
      price: form.price != null && form.price !== ('' as any) ? Number(form.price) : undefined,
      photoFiles: toJson(photoList.value) || undefined,
      remark: String(form.remark || '').trim() || undefined,
    };
    if (isEdit.value) {
      await update(payload);
      createMessage.success('已保存');
      closeModal();
      emit('done', { id: editId.value, leadNo: form.leadNo });
    } else {
      const res: any = await create(payload);
      const data = res?.data || res || {};
      createMessage.success(data.leadNo ? `已创建 ${data.leadNo}` : '已创建');
      closeModal();
      emit('done', { id: data.id, leadNo: data.leadNo });
    }
  } catch (e: any) {
    createMessage.error(e?.message || '保存失败');
  } finally {
    submitting.value = false;
  }
}

defineExpose({ open });
</script>

<template>
  <BasicModal
    @register="registerModal"
    :title="title"
    :width="640"
    :centered="true"
    :mask-closable="false"
    :destroy-on-close="true"
    :confirm-loading="submitting"
    show-ok-btn
    ok-text="保存"
    @ok="onOk"
  >
    <a-form layout="vertical" class="sl-form">
      <a-form-item v-if="isEdit" label="线索单号">
        <a-input :value="form.leadNo" disabled />
      </a-form-item>
      <a-alert
        v-else
        type="info"
        show-icon
        message="保存后自动生成线索单号（SL-yyyyMM-xxxx）"
        style="margin-bottom: 12px"
      />
      <a-form-item label="商品名称" required>
        <a-input v-model:value="form.productName" allow-clear placeholder="请输入商品名称" maxlength="200" />
      </a-form-item>
      <a-form-item label="规格">
        <a-input v-model:value="form.spec" allow-clear placeholder="规格 / 型号" maxlength="200" />
      </a-form-item>
      <a-form-item label="价格">
        <a-input-number
          v-model:value="form.price"
          :min="0"
          :precision="2"
          style="width: 100%"
          placeholder="价格"
        />
      </a-form-item>
      <a-form-item label="照片">
        <kingcmaioa-upload-img
          v-model:value="photoList"
          :limit="5"
          tip-text="上传商品照片；支持 JPG / PNG，最多 5 张"
        />
      </a-form-item>
      <a-form-item label="备注说明">
        <a-textarea
          v-model:value="form.remark"
          :rows="3"
          allow-clear
          placeholder="备注说明"
          maxlength="1000"
          show-count
        />
      </a-form-item>
    </a-form>
  </BasicModal>
</template>

<style scoped>
.sl-form :deep(.ant-form-item) {
  margin-bottom: 14px;
}
</style>
