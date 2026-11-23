<script lang="ts" setup>
const emit = defineEmits<{ (e: 'go', path: string): void }>();

const groups = [
  {
    name: '主数据',
    items: [
      { label: '供应商中心', path: '/kcg/supplierCenter/index', icon: 'icon-ym icon-ym-header-user-info' },
      { label: '商品库', path: '/kcg/productCenter/index', icon: 'icon-ym icon-ym-generator-goods' },
      { label: '客户中心', path: '/kcg/customerCenter/index', icon: 'icon-ym icon-ym-generator-user' },
      { label: '门店档案', path: '/kcg/storeMgmt/store/index', icon: 'icon-ym icon-ym-generator-form' },
    ],
  },
  {
    name: '采购',
    items: [
      { label: '补货商品库', path: '/kcg/sellingProducts/index', icon: 'icon-ym icon-ym-generator-todo' },
      { label: '采购单', path: '/kcg/purchaseCenter/index', icon: 'icon-ym icon-ym-generator-order' },
      { label: '线索订单', path: '/kcg/clueOrder/index', icon: 'icon-ym icon-ym-wf-commissionCirculate' },
    ],
  },
  {
    name: '仓储物流',
    items: [
      { label: '国内入库', path: '/kcg/domesticInbound/index', icon: 'icon-ym icon-ym-btn-download' },
      { label: '国内仓商品', path: '/kcg/domesticWarehouseGoods/index', icon: 'icon-ym icon-ym-generator-fold' },
      { label: '头程发运', path: '/kcg/firstMile/index', icon: 'icon-ym icon-ym-generator-flow' },
      { label: '海外入库', path: '/kcg/inbound/index', icon: 'icon-ym icon-ym-btn-download' },
      { label: '海外仓商品', path: '/kcg/overseasWarehouse/index', icon: 'icon-ym icon-ym-generator-fold' },
    ],
  },
  {
    name: '销售 / 财务',
    items: [
      { label: '商品流向看板', path: '/kcg/storeMgmt/salesFlow/index', icon: 'icon-ym icon-ym-generator-flow' },
      { label: '销售订单', path: '/kcg/salesOrder/index', icon: 'icon-ym icon-ym-generator-order' },
      { label: '财务单据', path: '/kcg/finance/index', icon: 'icon-ym icon-ym-generator-nature' },
    ],
  },
];
</script>

<template>
  <a-card class="portal-card" :bordered="false" title="业务快捷入口">
    <div v-for="g in groups" :key="g.name" class="nav-group">
      <div class="nav-group__title">{{ g.name }}</div>
      <div class="nav-group__grid">
        <button v-for="item in g.items" :key="item.path" type="button" class="nav-item" @click="emit('go', item.path)">
          <i :class="item.icon" />
          <span>{{ item.label }}</span>
        </button>
      </div>
    </div>
  </a-card>
</template>

<style scoped lang="scss">
.portal-card {
  border-radius: 10px;
  box-shadow: 0 2px 8px rgba(47, 43, 61, 0.05);
  :deep(.ant-card-head-title) {
    font-size: 15px;
    font-weight: 600;
    padding: 10px 0;
  }
}

.nav-group + .nav-group {
  margin-top: 14px;
}

.nav-group__title {
  font-size: 12px;
  color: #6f6b7d;
  font-weight: 600;
  margin-bottom: 8px;
}

.nav-group__grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(128px, 1fr));
  gap: 8px;
}

.nav-item {
  display: flex;
  align-items: center;
  gap: 8px;
  border: 1px solid rgba(115, 103, 240, 0.12);
  background: #fff;
  border-radius: 8px;
  padding: 10px 12px;
  cursor: pointer;
  font-size: 13px;
  color: #2f2b3d;
  text-align: left;

  i {
    width: 26px;
    height: 26px;
    border-radius: 7px;
    background: rgba(115, 103, 240, 0.12);
    color: #7367f0;
    display: inline-flex;
    align-items: center;
    justify-content: center;
    font-size: 13px;
  }

  &:hover {
    border-color: #7367f0;
    box-shadow: 0 4px 12px rgba(115, 103, 240, 0.12);
  }
}
</style>
