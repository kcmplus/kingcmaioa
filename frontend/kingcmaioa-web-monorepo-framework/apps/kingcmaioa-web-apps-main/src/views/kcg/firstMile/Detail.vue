<script lang="ts" setup>
import { computed, onMounted, reactive, ref } from 'vue';
import { useRouter } from 'vue-router';
import {
  ArrowLeftOutlined,
  CheckCircleOutlined,
  CloseCircleOutlined,
  EditOutlined,
  FileTextOutlined,
  PaperClipOutlined,
} from '@ant-design/icons-vue';
import dayjs from 'dayjs';
import { useMessage } from '@kingcmaioa/hooks';
import { BasicModal, useModal } from '@kingcmaioa/ui/modal';
import {
  cancelFirstMile,
  confirmInbound,
  getDetail,
  markArrive,
  markPacked,
  markShip,
  updateLogistics,
} from '#/api/kcg/firstMile';
import { displayStatus, statusColor, statusLabel } from './helper/options';

defineOptions({ name: 'KcgFirstMileDetail' });
const props = defineProps<{ id: string }>();
const emit = defineEmits(['back', 'changed']);
const router = useRouter();
const { createMessage, createConfirm } = useMessage();

const loading = ref(false);
const savingLogistics = ref(false);
const info = ref<Recordable>({});
const lines = ref<Recordable[]>([]);
const attaches = ref<Recordable[]>([]);
const [registerLogisticsModal, { openModal: openLogisticsModal, closeModal: closeLogisticsModal }] = useModal();
const logisticsForm = reactive({
  forwarder: '',
  blNo: '',
  pol: '',
  pod: '',
  etd: undefined as string | undefined,
  eta: undefined as string | undefined,
  logisticsRemark: '',
});

/** 主流程节点（不含作废） */
const FLOW_STEPS = [
  { key: 'pending_pack', title: '待装箱', desc: '锁定国内库存，等待装箱' },
  { key: 'pending_ship', title: '待发运', desc: '已装箱，等待发运出库' },
  { key: 'in_transit', title: '在途', desc: '已发运，国内仓已扣减' },
  { key: 'arrived', title: '已到仓', desc: '到达国外仓，待办理入库验收与分摊' },
  { key: 'inbounded', title: '已入库', desc: '分摊确认后国外仓可用库存已增加' },
];

const INBOUND_LABEL: Recordable = {
  none: '未到入库环节',
  pending: '验收/分摊中',
  done: '已入库完成',
};

function fmtDate(val: any) {
  if (!val) return '—';
  const d = dayjs(val);
  return d.isValid() ? d.format('YYYY-MM-DD') : String(val);
}

function fmtDateTime(val: any) {
  if (!val) return '—';
  const d = dayjs(val);
  return d.isValid() ? d.format('YYYY-MM-DD HH:mm') : String(val);
}

function moneyText(v: any) {
  if (v == null || v === '') return '待确认';
  const n = Number(v);
  if (!Number.isFinite(n)) return String(v);
  return `¥ ${n.toLocaleString('zh-CN', { minimumFractionDigits: 2, maximumFractionDigits: 2 })}`;
}

function qtyText(v: any) {
  const n = Number(v);
  return Number.isFinite(n) ? String(n) : '0';
}

const isCancelled = computed(() => info.value.status === 'cancelled');
const canEditLogistics = computed(() => {
  const st = info.value.status;
  return !!st && st !== 'cancelled' && st !== 'inbounded';
});

const flowIndex = computed(() => {
  const st = info.value.status;
  if (st === 'cancelled') return -1;
  const idx = FLOW_STEPS.findIndex((s) => s.key === st);
  return idx >= 0 ? idx : 0;
});

const currentStepDesc = computed(() => {
  if (isCancelled.value) return '单据已作废，国内锁定库存已释放';
  return FLOW_STEPS[flowIndex.value]?.desc || '';
});

const lineTotalQty = computed(() =>
  lines.value.reduce((s, r) => s + Number(r.qty || 0), 0),
);

const lineSkuCount = computed(() => {
  const set = new Set(lines.value.map((r) => r.productId || r.skuCode).filter(Boolean));
  return set.size;
});

const lineColumns = [
  { title: 'SKU', dataIndex: 'skuCode', key: 'skuCode', width: 130 },
  { title: '商品名称', dataIndex: 'productName', key: 'productName', ellipsis: true },
  { title: '采购单', dataIndex: 'purchaseNo', key: 'purchaseNo', width: 160 },
  { title: '发货仓', dataIndex: 'fromWarehouseCode', key: 'fromWarehouseCode', width: 120 },
  { title: '数量', dataIndex: 'qty', key: 'qty', width: 90, align: 'right' as const },
];

async function load() {
  if (!props.id) return;
  loading.value = true;
  try {
    const res: any = await getDetail(props.id);
    const data = res?.data || res || {};
    info.value = data;
    lines.value = data.tableItem || [];
    attaches.value = data.tableAttach || [];
  } catch (e: any) {
    createMessage.error(e?.message || '加载失败');
  } finally {
    loading.value = false;
  }
}

function openEditLogistics() {
  logisticsForm.forwarder = info.value.forwarder || '';
  logisticsForm.blNo = info.value.blNo || '';
  logisticsForm.pol = info.value.pol || '';
  logisticsForm.pod = info.value.pod || '';
  logisticsForm.etd = info.value.etd ? dayjs(info.value.etd).format('YYYY-MM-DD') : undefined;
  logisticsForm.eta = info.value.eta ? dayjs(info.value.eta).format('YYYY-MM-DD') : undefined;
  logisticsForm.logisticsRemark = info.value.logisticsRemark || '';
  openLogisticsModal(true);
}

async function saveLogistics() {
  savingLogistics.value = true;
  try {
    await updateLogistics(props.id, { ...logisticsForm });
    createMessage.success('物流信息已保存');
    closeLogisticsModal();
    emit('changed');
    await load();
  } catch (e: any) {
    createMessage.error(e?.message || '保存失败');
  } finally {
    savingLogistics.value = false;
  }
}

function run(key: string) {
  const id = props.id;
  if (key === 'inbound') {
    createConfirm({
      iconType: 'warning',
      title: '办理入库验收',
      content: '将生成国外入库单；验收并确认分摊后才增加可售库存。继续？',
      onOk: async () => {
        try {
          const res: any = await confirmInbound(id);
          const data = res?.data || res || {};
          createMessage.success('已生成入库单');
          emit('changed');
          if (data.id) {
            router.push({ path: '/kcg/inbound/index', query: { id: String(data.id) } });
          } else {
            await load();
          }
        } catch (e: any) {
          createMessage.error(e?.message || '操作失败');
        }
      },
    });
    return;
  }
  const map: Recordable = {
    pack: () => markPacked(id, {}),
    ship: () => markShip(id, {}),
    arrive: () => markArrive(id),
    cancel: () => cancelFirstMile(id),
  };
  const tips: Recordable = {
    pack: '确认装箱并进入「待发运」？建议先完善箱数/物流信息。',
    ship: '确认发运？将扣减国内仓锁定库存，状态变为「在途」。',
    arrive: '确认到仓？仅标记到达国外仓，不会增加可售库存。',
    cancel: '确认作废？将释放国内仓锁定库存，且不可恢复。',
  };
  createConfirm({
    iconType: 'warning',
    title: '确认操作',
    content: tips[key],
    onOk: async () => {
      try {
        await map[key]();
        createMessage.success('操作成功');
        emit('changed');
        await load();
      } catch (e: any) {
        createMessage.error(e?.message || '操作失败');
      }
    },
  });
}

onMounted(load);
</script>

<template>
  <div class="fm-detail">
    <a-spin :spinning="loading">
      <!-- 顶栏 -->
      <div class="fm-hero">
        <div class="fm-hero-left">
          <a-button type="text" class="fm-back" @click="emit('back')">
            <ArrowLeftOutlined /> 返回列表
          </a-button>
          <div class="fm-hero-title">
            <h2>{{ info.shipNo || '头程详情' }}</h2>
            <a-tag :color="statusColor(info.status)">{{ displayStatus(info) }}</a-tag>
            <a-tag v-if="info.inboundStatus" color="blue">
              入库：{{ INBOUND_LABEL[info.inboundStatus] || info.inboundStatus }}
            </a-tag>
          </div>
          <div class="fm-hero-sub">
            <span>{{ info.fromWarehouse || info.fromWarehouseCode || '—' }}</span>
            <span class="fm-arrow">→</span>
            <span>{{ info.toWarehouse || info.toWarehouseCode || '—' }}</span>
            <span class="fm-dot">·</span>
            <span>{{ info.shipMethod || '运输方式未填' }}</span>
            <span class="fm-dot">·</span>
            <span>创建于 {{ fmtDateTime(info.creatorTime) }}</span>
          </div>
        </div>
        <a-space class="fm-hero-actions" wrap>
          <a-button v-if="canEditLogistics" @click="openEditLogistics">
            <EditOutlined /> 完善物流
          </a-button>
          <a-button v-if="info.status === 'pending_pack'" type="primary" class="fm-btn-primary" @click="run('pack')">确认装箱</a-button>
          <a-button v-if="info.status === 'pending_ship'" type="primary" class="fm-btn-primary" @click="run('ship')">确认发运</a-button>
          <a-button v-if="info.status === 'in_transit'" type="primary" class="fm-btn-warning" @click="run('arrive')">确认到仓</a-button>
          <a-button v-if="info.status === 'arrived'" type="primary" class="fm-btn-success" @click="run('inbound')">办理入库验收</a-button>
          <a-button
            v-if="info.status === 'pending_pack' || info.status === 'pending_ship'"
            danger
            @click="run('cancel')"
          >作废</a-button>
        </a-space>
      </div>

      <!-- 流程状态 -->
      <div class="fm-card fm-flow-card">
        <div class="fm-card-head">
          <span class="fm-card-title">头程流程</span>
          <span class="fm-card-tip">{{ currentStepDesc }}</span>
        </div>

        <div v-if="isCancelled" class="fm-cancelled">
          <CloseCircleOutlined class="fm-cancelled-icon" />
          <div>
            <div class="fm-cancelled-title">已作废</div>
            <div class="fm-cancelled-desc">
              该头程单已取消。最近更新：{{ fmtDateTime(info.lastModifyTime) }}
            </div>
          </div>
        </div>

        <div v-else class="fm-steps">
          <div
            v-for="(step, idx) in FLOW_STEPS"
            :key="step.key"
            class="fm-step"
            :class="{
              done: idx < flowIndex,
              active: idx === flowIndex,
              todo: idx > flowIndex,
            }"
          >
            <div class="fm-step-rail">
              <div class="fm-step-dot">
                <CheckCircleOutlined v-if="idx < flowIndex" />
                <span v-else>{{ idx + 1 }}</span>
              </div>
              <div v-if="idx < FLOW_STEPS.length - 1" class="fm-step-line" />
            </div>
            <div class="fm-step-body">
              <div class="fm-step-title">{{ step.title }}</div>
              <div class="fm-step-desc">{{ step.desc }}</div>
            </div>
          </div>
        </div>
      </div>

      <!-- 概览指标 -->
      <div class="fm-kpis">
        <div class="fm-kpi">
          <label>SKU 数</label>
          <b>{{ lineSkuCount }}</b>
        </div>
        <div class="fm-kpi">
          <label>发运件数</label>
          <b>{{ qtyText(lineTotalQty) }}</b>
        </div>
        <div class="fm-kpi">
          <label>箱数</label>
          <b>{{ info.boxCount != null ? info.boxCount : '—' }}</b>
        </div>
        <div class="fm-kpi">
          <label>毛重 (kg)</label>
          <b>{{ info.grossWeight != null ? info.grossWeight : '—' }}</b>
        </div>
        <div class="fm-kpi">
          <label>头程费用</label>
          <b class="fee">{{ moneyText(info.firstLegFee) }}</b>
        </div>
      </div>

      <div class="fm-grid">
        <!-- 路线 / 仓 -->
        <div class="fm-card">
          <div class="fm-card-head">
            <span class="fm-card-title">仓与路线</span>
          </div>
          <div class="fm-fields">
            <div class="fm-field">
              <label>发货国内仓</label>
              <div>{{ info.fromWarehouse || '—' }}</div>
              <div class="fm-code">{{ info.fromWarehouseCode || '—' }}</div>
            </div>
            <div class="fm-field">
              <label>目的国外仓</label>
              <div>{{ info.toWarehouse || '—' }}</div>
              <div class="fm-code">{{ info.toWarehouseCode || '—' }}</div>
            </div>
            <div class="fm-field">
              <label>运输方式</label>
              <div>{{ info.shipMethod || '—' }}</div>
            </div>
            <div class="fm-field">
              <label>采购来源</label>
              <div>{{ info.poSummary || '—' }}</div>
            </div>
          </div>
        </div>

        <!-- 物流 -->
        <div class="fm-card">
          <div class="fm-card-head">
            <span class="fm-card-title">物流信息</span>
            <a-button v-if="canEditLogistics" type="link" size="small" @click="openEditLogistics">
              <EditOutlined /> 编辑
            </a-button>
          </div>
          <div class="fm-fields">
            <div class="fm-field">
              <label>货代</label>
              <div>{{ info.forwarder || '—' }}</div>
            </div>
            <div class="fm-field">
              <label>运单 / 提单号</label>
              <div>{{ info.blNo || '—' }}</div>
            </div>
            <div class="fm-field">
              <label>起运港 POL</label>
              <div>{{ info.pol || '—' }}</div>
            </div>
            <div class="fm-field">
              <label>目的港 POD</label>
              <div>{{ info.pod || '—' }}</div>
            </div>
            <div class="fm-field">
              <label>预计开船 ETD</label>
              <div>{{ fmtDate(info.etd) }}</div>
            </div>
            <div class="fm-field">
              <label>预计到仓 ETA</label>
              <div>{{ fmtDate(info.eta) }}</div>
            </div>
          </div>
          <div v-if="canEditLogistics && !info.forwarder && !info.pol && !info.pod && !info.etd && !info.eta" class="fm-logistics-tip">
            物流信息尚未填写，可点击右上角「编辑」完善，或在装箱/发运时填写。
          </div>
        </div>
      </div>

      <!-- 商品明细 -->
      <div class="fm-card">
        <div class="fm-card-head">
          <span class="fm-card-title"><FileTextOutlined /> 商品明细</span>
          <span class="fm-card-tip">共 {{ lines.length }} 行 · {{ lineSkuCount }} 个 SKU · {{ qtyText(lineTotalQty) }} 件</span>
        </div>
        <a-table
          :data-source="lines"
          :columns="lineColumns"
          :pagination="false"
          size="middle"
          row-key="id"
          :locale="{ emptyText: '暂无明细' }"
        >
          <template #bodyCell="{ column, record }">
            <template v-if="column.key === 'purchaseNo'">
              <span :class="{ 'fm-muted': !record.purchaseNo }">{{ record.purchaseNo || '单独选品' }}</span>
            </template>
            <template v-else-if="column.key === 'fromWarehouseCode'">
              {{ record.fromWarehouseCode || info.fromWarehouseCode || '—' }}
            </template>
            <template v-else-if="column.key === 'qty'">
              <span class="fm-qty">{{ qtyText(record.qty) }}</span>
            </template>
            <template v-else-if="column.key === 'skuCode'">
              {{ record.skuCode || '—' }}
            </template>
            <template v-else-if="column.key === 'productName'">
              {{ record.productName || '—' }}
            </template>
          </template>
        </a-table>
      </div>

      <!-- 备注与附件 -->
      <div class="fm-grid">
        <div class="fm-card">
          <div class="fm-card-head">
            <span class="fm-card-title">备注</span>
          </div>
          <div class="fm-remark">
            <label>装箱单 / Packing List</label>
            <p>{{ info.packingRemark || '—' }}</p>
          </div>
          <div class="fm-remark">
            <label>物流备注</label>
            <p>{{ info.logisticsRemark || '—' }}</p>
          </div>
        </div>
        <div class="fm-card">
          <div class="fm-card-head">
            <span class="fm-card-title"><PaperClipOutlined /> 附件</span>
            <span class="fm-card-tip">{{ attaches.length }} 个文件</span>
          </div>
          <div v-if="attaches.length" class="fm-attach-list">
            <a
              v-for="a in attaches"
              :key="a.id"
              class="fm-attach"
              :href="a.fileUrl"
              target="_blank"
              rel="noopener"
            >
              <PaperClipOutlined />
              <span>{{ a.fileName || a.fileUrl || '附件' }}</span>
              <span class="fm-muted">{{ a.fileType || '' }}</span>
            </a>
          </div>
          <div v-else class="fm-empty">暂无附件</div>
        </div>
      </div>

      <!-- 系统信息 -->
      <div class="fm-card fm-meta">
        <div class="fm-fields meta">
          <div class="fm-field">
            <label>当前状态</label>
            <div>{{ statusLabel(info.status) }}</div>
          </div>
          <div class="fm-field">
            <label>入库状态</label>
            <div>{{ INBOUND_LABEL[info.inboundStatus] || info.inboundStatus || '—' }}</div>
          </div>
          <div class="fm-field">
            <label>创建时间</label>
            <div>{{ fmtDateTime(info.creatorTime) }}</div>
          </div>
          <div class="fm-field">
            <label>最近更新</label>
            <div>{{ fmtDateTime(info.lastModifyTime) }}</div>
          </div>
        </div>
      </div>

      <BasicModal
        @register="registerLogisticsModal"
        title="完善物流信息"
        :width="640"
        :centered="true"
        :mask-closable="false"
        :confirm-loading="savingLogistics"
        show-ok-btn
        ok-text="保存"
        @ok="saveLogistics"
      >
        <a-form layout="vertical">
          <a-row :gutter="12">
            <a-col :span="12">
              <a-form-item label="货代">
                <a-input v-model:value="logisticsForm.forwarder" allow-clear placeholder="货代公司" />
              </a-form-item>
            </a-col>
            <a-col :span="12">
              <a-form-item label="运单 / 提单号">
                <a-input v-model:value="logisticsForm.blNo" allow-clear />
              </a-form-item>
            </a-col>
            <a-col :span="12">
              <a-form-item label="起运港 POL">
                <a-input v-model:value="logisticsForm.pol" allow-clear />
              </a-form-item>
            </a-col>
            <a-col :span="12">
              <a-form-item label="目的港 POD">
                <a-input v-model:value="logisticsForm.pod" allow-clear />
              </a-form-item>
            </a-col>
            <a-col :span="12">
              <a-form-item label="预计开船 ETD">
                <a-date-picker v-model:value="logisticsForm.etd" value-format="YYYY-MM-DD" style="width: 100%" />
              </a-form-item>
            </a-col>
            <a-col :span="12">
              <a-form-item label="预计到仓 ETA">
                <a-date-picker v-model:value="logisticsForm.eta" value-format="YYYY-MM-DD" style="width: 100%" />
              </a-form-item>
            </a-col>
            <a-col :span="24">
              <a-form-item label="物流备注">
                <a-textarea v-model:value="logisticsForm.logisticsRemark" :rows="3" allow-clear />
              </a-form-item>
            </a-col>
          </a-row>
        </a-form>
      </BasicModal>
    </a-spin>
  </div>
</template>

<style scoped>
.fm-detail {
  background: #f3f5f8;
  box-sizing: border-box;
  min-height: 100%;
  height: auto;
  overflow: visible;
  padding: 16px 16px 28px;
  -webkit-overflow-scrolling: touch;
}
.fm-hero {
  display: flex;
  justify-content: space-between;
  gap: 16px;
  align-items: flex-start;
  background: linear-gradient(135deg, #ffffff 0%, #f0f5ff 100%);
  border: 1px solid #e6ebf2;
  border-radius: 12px;
  padding: 16px 18px;
  margin-bottom: 12px;
}
.fm-back {
  padding-left: 0;
  color: #64748b;
  margin-bottom: 4px;
}
.fm-hero-title {
  display: flex;
  align-items: center;
  gap: 8px;
  flex-wrap: wrap;
}
.fm-hero-title h2 {
  margin: 0;
  font-size: 22px;
  font-weight: 700;
  color: #0f172a;
  letter-spacing: 0.2px;
}
.fm-hero-sub {
  margin-top: 8px;
  color: #64748b;
  font-size: 13px;
  display: flex;
  flex-wrap: wrap;
  align-items: center;
  gap: 6px;
}
.fm-arrow {
  color: #1677ff;
  font-weight: 700;
}
.fm-dot {
  color: #cbd5e1;
}
.fm-hero-actions {
  flex-shrink: 0;
}
.fm-btn-primary {
  background: #1677ff !important;
  border-color: #1677ff !important;
}
.fm-btn-success {
  background: #16a34a !important;
  border-color: #16a34a !important;
}
.fm-btn-warning {
  background: #d97706 !important;
  border-color: #d97706 !important;
}
.fm-logistics-tip {
  margin-top: 12px;
  padding: 8px 12px;
  background: #fff7e6;
  border: 1px solid #ffe58f;
  border-radius: 8px;
  color: #ad6800;
  font-size: 12px;
}

.fm-card {
  background: #fff;
  border: 1px solid #e8edf3;
  border-radius: 12px;
  padding: 16px;
  margin-bottom: 12px;
}
.fm-card-head {
  display: flex;
  align-items: baseline;
  justify-content: space-between;
  gap: 12px;
  margin-bottom: 14px;
}
.fm-card-title {
  font-size: 15px;
  font-weight: 700;
  color: #111827;
  display: inline-flex;
  align-items: center;
  gap: 6px;
}
.fm-card-tip {
  font-size: 12px;
  color: #94a3b8;
}

.fm-flow-card {
  background: linear-gradient(180deg, #fff 0%, #fafcff 100%);
}
.fm-steps {
  display: grid;
  grid-template-columns: repeat(5, 1fr);
  gap: 8px;
}
.fm-step {
  min-width: 0;
}
.fm-step-rail {
  display: flex;
  align-items: center;
  margin-bottom: 10px;
}
.fm-step-dot {
  width: 28px;
  height: 28px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 12px;
  font-weight: 700;
  flex-shrink: 0;
  border: 2px solid #d0d7e2;
  background: #fff;
  color: #94a3b8;
}
.fm-step-line {
  flex: 1;
  height: 2px;
  margin: 0 6px;
  background: #e2e8f0;
}
.fm-step.done .fm-step-dot {
  border-color: #52c41a;
  background: #f6ffed;
  color: #52c41a;
}
.fm-step.done .fm-step-line {
  background: #95de64;
}
.fm-step.active .fm-step-dot {
  border-color: #1677ff;
  background: #1677ff;
  color: #fff;
  box-shadow: 0 0 0 4px rgba(22, 119, 255, 0.15);
}
.fm-step.active .fm-step-title {
  color: #1677ff;
}
.fm-step-title {
  font-size: 13px;
  font-weight: 700;
  color: #334155;
}
.fm-step-desc {
  margin-top: 4px;
  font-size: 12px;
  color: #94a3b8;
  line-height: 1.4;
}
.fm-cancelled {
  display: flex;
  gap: 12px;
  align-items: flex-start;
  padding: 12px 14px;
  border-radius: 10px;
  background: #fff2f0;
  border: 1px solid #ffccc7;
}
.fm-cancelled-icon {
  font-size: 22px;
  color: #ff4d4f;
  margin-top: 2px;
}
.fm-cancelled-title {
  font-weight: 700;
  color: #cf1322;
}
.fm-cancelled-desc {
  margin-top: 4px;
  font-size: 13px;
  color: #8c8c8c;
}

.fm-kpis {
  display: grid;
  grid-template-columns: repeat(5, 1fr);
  gap: 10px;
  margin-bottom: 12px;
}
.fm-kpi {
  background: #fff;
  border: 1px solid #e8edf3;
  border-radius: 10px;
  padding: 12px 14px;
}
.fm-kpi label {
  display: block;
  font-size: 12px;
  color: #94a3b8;
  margin-bottom: 4px;
}
.fm-kpi b {
  font-size: 20px;
  color: #0f172a;
  font-weight: 700;
}
.fm-kpi b.fee {
  color: #1677ff;
  font-size: 18px;
}

.fm-grid {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 12px;
}
.fm-fields {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 14px 18px;
}
.fm-fields.meta {
  grid-template-columns: repeat(4, 1fr);
}
.fm-field label {
  display: block;
  font-size: 12px;
  color: #94a3b8;
  margin-bottom: 4px;
}
.fm-field > div {
  font-size: 14px;
  color: #1e293b;
  word-break: break-all;
}
.fm-code {
  margin-top: 2px !important;
  font-size: 12px !important;
  color: #64748b !important;
  font-family: ui-monospace, SFMono-Regular, Menlo, Consolas, monospace;
}
.fm-qty {
  color: #1677ff;
  font-weight: 700;
}
.fm-muted {
  color: #94a3b8;
}
.fm-remark {
  margin-bottom: 14px;
}
.fm-remark:last-child {
  margin-bottom: 0;
}
.fm-remark label {
  display: block;
  font-size: 12px;
  color: #94a3b8;
  margin-bottom: 4px;
}
.fm-remark p {
  margin: 0;
  padding: 10px 12px;
  background: #f8fafc;
  border-radius: 8px;
  color: #334155;
  font-size: 13px;
  line-height: 1.6;
  white-space: pre-wrap;
  min-height: 44px;
}
.fm-attach-list {
  display: flex;
  flex-direction: column;
  gap: 8px;
}
.fm-attach {
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 10px 12px;
  border: 1px solid #eef2f7;
  border-radius: 8px;
  color: #1677ff;
  text-decoration: none;
}
.fm-attach:hover {
  background: #f0f5ff;
  border-color: #bacafc;
}
.fm-empty {
  padding: 28px;
  text-align: center;
  color: #94a3b8;
  background: #f8fafc;
  border-radius: 8px;
}
.fm-meta {
  margin-bottom: 0;
}

@media (max-width: 1100px) {
  .fm-kpis,
  .fm-grid,
  .fm-fields.meta {
    grid-template-columns: 1fr 1fr;
  }
  .fm-steps {
    display: flex;
    overflow-x: auto;
    gap: 12px;
    padding-bottom: 4px;
  }
  .fm-step {
    min-width: 140px;
    flex: 0 0 140px;
  }
}
@media (max-width: 720px) {
  .fm-hero {
    flex-direction: column;
  }
  .fm-kpis,
  .fm-grid,
  .fm-fields,
  .fm-fields.meta {
    grid-template-columns: 1fr;
  }
}
</style>
