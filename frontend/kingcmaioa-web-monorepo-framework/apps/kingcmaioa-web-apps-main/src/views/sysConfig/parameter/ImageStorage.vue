<script lang="ts" setup>
import { computed, onBeforeUnmount, onMounted, reactive, ref } from 'vue';
import { useMessage } from '@kingcmaioa/hooks';
import { defHttp } from '#/api/request';

const endpoint = '/api/file/image-storage';
const { createMessage } = useMessage();
const form = reactive({ writeMode: 'LOCAL', readMode: 'LOCAL', delivery: 'APP', cdnOrigin: '' });
const info = ref<{ installed: boolean; cosEnabled: boolean; bucket: string; region: string; cdnKeyConfigured: boolean; previousOrigin: string }>();
const job = ref<{ phase?: string; counts?: { state: string; total: number }[]; errors?: { path: string; error: string }[] }>({});
const busy = ref(false);
const sample = ref('');
const previewUrl = ref('');
const phaseNames: Record<string, string> = { IDLE: '待扫描', SCANNING: '正在扫描', SCANNED: '扫描完成', RUNNING: '正在上传', PAUSED: '已暂停', DONE: '本轮结束' };
const stateNames: Record<string, string> = { PENDING: '待上传', READY: '已校验', FAILED: '失败', MISSING: '本地缺失', INVALID: '路径无效' };
const phase = computed(() => job.value.phase || 'IDLE');
const canStart = computed(() => ['SCANNED', 'PAUSED', 'DONE'].includes(phase.value));
let timer: ReturnType<typeof setTimeout>;
let closed = false;

async function refresh() {
  job.value = (await defHttp.get({ url: endpoint + '/migration' })).data;
}
async function poll() {
  try {
    if (!busy.value) await refresh();
  } finally {
    if (!closed) timer = setTimeout(() => void poll().catch(() => {}), 5000);
  }
}
async function run(action: () => Promise<void>) {
  if (busy.value) return;
  busy.value = true;
  try { await action(); } finally { busy.value = false; }
}
onMounted(async () => {
  const { data } = await defHttp.get({ url: endpoint });
  info.value = data;
  Object.assign(form, data.settings);
  if (!closed && data.installed) await poll();
});
onBeforeUnmount(() => { closed = true; clearTimeout(timer); });

function save() {
  return run(async () => {
    const { data } = await defHttp.put({ url: endpoint, data: { ...form } });
    info.value = data;
    Object.assign(form, data.settings);
    createMessage.success('图片存储配置已保存');
  });
}
function command(action: string) {
  return run(async () => {
    job.value = (await defHttp.post({ url: endpoint + '/migration/' + action })).data;
  });
}
function preview() {
  return run(async () => {
    previewUrl.value = '';
    const fileName = sample.value.trim().replace(/^\/api\/file\/Image\/annexpic\//, '');
    const { data } = await defHttp.post({ url: endpoint + '/preview', data: { fileName, origin: form.cdnOrigin } });
    previewUrl.value = data.url;
  });
}
function testCos() {
  return run(async () => {
    await defHttp.post({ url: endpoint + '/test' });
    createMessage.success('COS 写入和读取校验通过');
  });
}
</script>

<template>
  <a-spin :spinning="!info">
    <section v-if="info" class="image-settings">
      <a-alert v-if="!info.installed" type="warning" message="请在供应链主库执行 image-storage.sql 后刷新页面。" show-icon />
      <p v-if="info.cosEnabled">COS 存储桶：{{ info.bucket }}（{{ info.region }}）
        <a-button type="link" :disabled="busy" @click="testCos">测试读写</a-button>
      </p>
      <p v-else>启用后端 COS 配置后，可选择云端存储并迁移历史图片。</p>
      <div class="ant-form-vertical">
        <a-form-item label="新上传的图片保存到">
          <a-radio-group v-model:value="form.writeMode">
            <a-radio value="LOCAL">本地</a-radio><a-radio value="COS" :disabled="!info.cosEnabled">腾讯云 COS</a-radio>
          </a-radio-group>
        </a-form-item>
        <a-form-item label="本地和 COS 都有副本时优先读取">
          <a-radio-group v-model:value="form.readMode">
            <a-radio value="LOCAL">本地</a-radio><a-radio value="COS" :disabled="!info.cosEnabled">COS 已校验副本</a-radio>
          </a-radio-group>
        </a-form-item>
        <a-form-item label="云端图片的访问方式">
          <a-radio-group v-model:value="form.delivery">
            <a-radio value="APP">应用接口</a-radio><a-radio value="COS" :disabled="!info.cosEnabled">COS 签名地址</a-radio>
            <a-radio value="CDN" :disabled="!info.cosEnabled || !info.cdnKeyConfigured">CDN 签名地址</a-radio>
          </a-radio-group>
        </a-form-item>
        <a-form-item label="CDN 域名" :extra="info.cdnKeyConfigured ? '' : '使用 CDN 前，请在服务端设置 APP_CDN_SIGNING_KEY。'">
          <a-input v-model:value="form.cdnOrigin" placeholder="https://img.example.com" @change="previewUrl = ''" />
          <a-button v-if="info.previousOrigin" type="link" @click="form.cdnOrigin = info.previousOrigin; previewUrl = ''">使用上次域名 {{ info.previousOrigin }}</a-button>
        </a-form-item>
        <a-form-item label="预览 CDN 图片">
          <a-input v-model:value="sample" placeholder="填写已上传至 COS 的图片路径，例如 /api/file/Image/annexpic/photo.jpg" @change="previewUrl = ''" />
          <a-button class="mt-2" :disabled="busy || !info.cosEnabled || !info.cdnKeyConfigured || !sample || !form.cdnOrigin" @click="preview">用当前域名预览</a-button>
          <img v-if="previewUrl" class="preview" :src="previewUrl" referrerpolicy="no-referrer" alt="CDN 图片预览" @error="createMessage.error('图片加载失败，请检查 CDN 回源、域名和鉴权设置')" />
        </a-form-item>
        <a-button type="primary" :disabled="busy || !info.installed" @click="save">保存配置</a-button>
      </div>
      <a-divider />
      <h3>历史图片迁移至 COS</h3>
      <p>扫描业务图片和缩略图。每个文件上传并校验后即可切换读取，本地副本保留。</p>
      <p>任务状态：{{ phaseNames[phase] }}</p>
      <a-space wrap>
        <span v-for="row in job.counts" :key="row.state">{{ stateNames[row.state] }} {{ row.total }}</span>
      </a-space>
      <div class="mt-3">
        <a-space wrap>
          <a-button :disabled="busy || !info.installed || !info.cosEnabled || ['SCANNING', 'RUNNING'].includes(phase)" @click="command('scan')">扫描历史图片</a-button>
          <a-button type="primary" :disabled="busy || !canStart" @click="command('start')">{{ phase === 'PAUSED' ? '继续上传' : '开始批量上传' }}</a-button>
          <a-button :disabled="busy || phase !== 'RUNNING'" @click="command('pause')">暂停</a-button>
          <a-button :disabled="busy || !canStart || !job.counts?.some(row => ['FAILED', 'MISSING'].includes(row.state))" @click="command('retry')">重试失败和缺失文件</a-button>
        </a-space>
      </div>
      <a-table v-if="job.errors?.length" size="small" class="mt-3" row-key="path" :pagination="false" :data-source="job.errors"
        :columns="[{ title: '异常文件（最多 20 条）', dataIndex: 'path' }, { title: '原因', dataIndex: 'error' }]" />
    </section>
  </a-spin>
</template>

<style scoped>
.image-settings { max-width: 760px; }
.image-settings p { margin: 12px 0; }
.preview { display: block; margin-top: 12px; max-width: 240px; max-height: 160px; }
</style>
