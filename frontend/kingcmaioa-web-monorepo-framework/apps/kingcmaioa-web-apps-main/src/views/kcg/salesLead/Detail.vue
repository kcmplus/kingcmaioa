<script lang="ts" setup>
/**
 * 销售线索详情（居中 BasicModal）
 */
import { computed, ref } from 'vue';
import { useMessage } from '@kingcmaioa/hooks';
import { BasicModal, useModal } from '@kingcmaioa/ui/modal';
import { getInfo } from '#/api/kcg/salesLead';
import { formatTime, parseImages, resolveMediaUrl } from '#/views/kcg/productCenter/helper/options';

defineOptions({ name: 'KcgSalesLeadDetail' });

const { createMessage } = useMessage();
const [registerModal, { openModal }] = useModal();

const loading = ref(false);
const info = ref<Recordable>({});

const photos = computed(() => parseImages(info.value.photoFiles));
const title = computed(() => `销售线索详情 · ${info.value.leadNo || '-'}`);

function money(v: any) {
  if (v == null || v === '') return '-';
  const n = Number(v);
  return Number.isFinite(n) ? n.toFixed(2) : '-';
}

async function open(recordOrId?: Recordable | string) {
  const id = typeof recordOrId === 'string'
    ? recordOrId
    : String(recordOrId?.id || recordOrId?.f_id || '').trim();
  info.value = {};
  if (!id) {
    createMessage.warning('缺少线索 ID');
    return;
  }
  loading.value = true;
  openModal(true);
  try {
    const res: any = await getInfo(id);
    info.value = res?.data || res || {};
  } catch (e: any) {
    createMessage.error(e?.message || '加载失败');
  } finally {
    loading.value = false;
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
    :mask-closable="true"
    :destroy-on-close="true"
    :show-ok-btn="false"
    cancel-text="关闭"
  >
    <a-spin :spinning="loading">
      <div class="sl-detail">
        <div class="sl-row"><span class="k">线索单号</span><span class="v mono">{{ info.leadNo || '-' }}</span></div>
        <div class="sl-row"><span class="k">商品名称</span><span class="v">{{ info.productName || '-' }}</span></div>
        <div class="sl-row"><span class="k">规格</span><span class="v">{{ info.spec || '-' }}</span></div>
        <div class="sl-row"><span class="k">价格</span><span class="v">{{ money(info.price) }}</span></div>
        <div class="sl-row"><span class="k">创建时间</span><span class="v">{{ formatTime(info.creatorTime) }}</span></div>
        <div class="sl-row block">
          <span class="k">备注说明</span>
          <span class="v">{{ info.remark || '-' }}</span>
        </div>
        <div class="sl-row block">
          <span class="k">照片</span>
          <div v-if="photos.length" class="sl-photos">
            <a
              v-for="(p, i) in photos"
              :key="i"
              class="sl-photo"
              :href="resolveMediaUrl(p)"
              target="_blank"
              rel="noopener"
            >
              <img :src="resolveMediaUrl(p)" alt="" />
            </a>
          </div>
          <span v-else class="v muted">暂无照片</span>
        </div>
      </div>
    </a-spin>
  </BasicModal>
</template>

<style scoped>
.sl-detail { display: flex; flex-direction: column; gap: 12px; color: #1e3a5f; }
.sl-row { display: flex; gap: 12px; align-items: flex-start; font-size: 14px; }
.sl-row.block { flex-direction: column; gap: 8px; }
.sl-row .k { width: 88px; flex-shrink: 0; color: #6b7280; font-weight: 600; }
.sl-row.block .k { width: auto; }
.sl-row .v { flex: 1; word-break: break-word; }
.sl-row .v.muted { color: #9ca3af; }
.mono { font-family: ui-monospace, SFMono-Regular, Menlo, Consolas, monospace; }
.sl-photos { display: flex; flex-wrap: wrap; gap: 10px; }
.sl-photo {
  width: 88px; height: 88px; border-radius: 8px; overflow: hidden;
  border: 1px solid #e8ecf3; background: #f5f7fb; display: block;
}
.sl-photo img { width: 100%; height: 100%; object-fit: cover; }
</style>
