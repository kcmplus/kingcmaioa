<script lang="ts" setup>
/**
 * 在售商品 - 创建订货单（菜单 kcg/sellingProducts/create）
 * 选品加购后在此确认数量并一键生成采购订单草稿，生成后跳转采购单列表
 */
import { computed, onMounted, reactive, ref } from 'vue';
import { MinusOutlined, PlusOutlined } from '@ant-design/icons-vue';
import { useGo, useMessage } from '@kingcmaioa/hooks';
import { createFromCart } from '#/api/kcg/purchaseCenter';
import { getList as getProductList } from '#/api/kcg/productCenter';

defineOptions({ name: 'KcgSellingOrderCreate' });

const { createMessage } = useMessage();
const go = useGo();

type CartItem = { id: string; productName: string; skuCode?: string; salePrice: number; qty: number; stock?: number };

const loading = ref(false);
const submitting = ref(false);
const productList = ref<Recordable[]>([]);
const qtyDraft = reactive<Record<string, number>>({});
const cart = ref<CartItem[]>([]);
const supplierId = ref('');
const supplierName = ref('');

async function loadProducts() {
  loading.value = true;
  try {
    const res: any = await getProductList({ currentPage: 1, pageSize: 50 } as any);
    productList.value = res?.list || res?.data?.list || [];
  } finally {
    loading.value = false;
  }
}

function addToCart(p: Recordable) {
  const stock = Number(p.availableStock ?? p.availableQty);
  if (!Number.isFinite(stock) || stock <= 0) {
    createMessage.warning('该商品暂无库存，无法加入订单');
    return;
  }
  const qty = qtyDraft[p.id] || 1;
  const found = cart.value.find((c) => c.id === p.id);
  const inCart = found?.qty || 0;
  if (inCart + qty > stock) {
    createMessage.warning(`库存仅剩 ${stock}，无法再加`);
    return;
  }
  if (found) found.qty += qty;
  else cart.value.push({ id: p.id, productName: p.productName || p.cnName, skuCode: p.skuCode, salePrice: Number(p.defaultPrice || 0), qty, stock });
  createMessage.success('已加入订货单');
}

function changeQty(id: string, delta: number) {
  const it = cart.value.find((c) => c.id === id);
  if (!it) return;
  const next = it.qty + delta;
  if (delta > 0 && it.stock != null && next > it.stock) {
    createMessage.warning(`库存仅剩 ${it.stock}，无法再加`);
    return;
  }
  it.qty = Math.max(1, next);
}

function removeItem(id: string) {
  cart.value = cart.value.filter((c) => c.id !== id);
}

const totalAmount = computed(() => cart.value.reduce((s, c) => s + c.salePrice * c.qty, 0));

async function submit() {
  if (!cart.value.length) {
    createMessage.warning('请先选品加购');
    return;
  }
  submitting.value = true;
  try {
    await createFromCart({ items: cart.value, supplierId: supplierId.value, supplierName: supplierName.value });
    createMessage.success('采购订单草稿已创建');
    go('/kcg/purchaseCenter/index');
  } catch (e: any) {
    createMessage.error(e?.message || '创建失败');
  } finally {
    submitting.value = false;
  }
}

onMounted(loadProducts);
</script>

<template>
  <div class="p-4" style="background: #f5f5f9; min-height: 100%">
    <a-row :gutter="16">
      <a-col :span="15">
        <a-card title="选品" :loading="loading">
          <a-list :data-source="productList" :pagination="{ pageSize: 10 }">
            <template #renderItem="{ item }">
              <a-list-item>
                <a-list-item-meta :title="item.productName || item.cnName" :description="item.skuCode" />
                <template #actions>
                  <a-input-number v-model:value="qtyDraft[item.id]" :min="1" :default-value="1" style="width: 80px" />
                  <a-button type="primary" size="small" @click="addToCart(item)">加入</a-button>
                </template>
              </a-list-item>
            </template>
          </a-list>
        </a-card>
      </a-col>
      <a-col :span="9">
        <a-card title="订货单确认">
          <a-form layout="vertical">
            <a-form-item label="供应商名称"><a-input v-model:value="supplierName" placeholder="可选" /></a-form-item>
          </a-form>
          <a-list :data-source="cart">
            <template #renderItem="{ item }">
              <a-list-item>
                <span>{{ item.productName }} × {{ item.qty }}</span>
                <template #actions>
                  <a-button size="small" :icon="MinusOutlined" @click="changeQty(item.id, -1)" />
                  <a-button size="small" :icon="PlusOutlined" @click="changeQty(item.id, 1)" />
                  <a-button size="small" danger @click="removeItem(item.id)">移除</a-button>
                </template>
              </a-list-item>
            </template>
          </a-list>
          <p class="mt-2">合计：{{ totalAmount }}</p>
          <a-button type="primary" block :loading="submitting" @click="submit">生成采购订单草稿</a-button>
        </a-card>
      </a-col>
    </a-row>
  </div>
</template>
