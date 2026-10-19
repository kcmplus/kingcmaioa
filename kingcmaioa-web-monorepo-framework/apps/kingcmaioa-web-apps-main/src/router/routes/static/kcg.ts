import type { RouteRecordRaw } from 'vue-router';

const routes: RouteRecordRaw[] = [
  {
    path: '/kcg/clueOrder/create',
    name: 'KcgClueOrderCreate',
    component: () => import('#/views/kcg/clueOrder/create.vue'),
    meta: { title: '创建线索订单', hideInMenu: true },
  },
  {
    path: '/kcg/clueOrder/CreateFromClue',
    name: 'KcgCreateFromClueRoute',
    component: () => import('#/views/kcg/clueOrder/CreateFromClue.vue'),
    meta: { title: '从线索创建采购单', hideInMenu: true },
  },
];

export default routes;
