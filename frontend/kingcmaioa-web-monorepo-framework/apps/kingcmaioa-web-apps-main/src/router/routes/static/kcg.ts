import type { RouteRecordRaw } from 'vue-router';

/**
 * KCG 隐藏页路由。
 *
 * 为什么必须在前端登记：
 * 后端 LoginServiceImpl 构建 menuList 时会过滤掉 f_no_show = 1 的菜单
 *   .filter(t -> ... && !Objects.equals(t.getNoShow(), 1) && ...)
 * 因此「详情 / 表单 / 审核」这类没有菜单入口的隐藏页，永远拿不到后端下发的路由，
 * 点击就是 404。所以隐藏页的路由只能由前端提供。
 *
 * 为什么 DB 里仍然保留这些菜单节点：
 * base_authorize 按 module_id 授权，删掉节点会让门店详情 / 开户审核等页面
 * 失去权限控制，属于业务风险。因此 DB 只负责权限与菜单管理，路由由这里负责。
 *
 * 维护方式：KCG_HIDDEN_PAGES 是隐藏页的唯一声明处。
 * 组件一律用 #/views 显式懒加载，避免相对 glob 匹配失败落到 not-found。
 */
const KCG_HIDDEN_PAGES: {
  /** 路由名，需全局唯一 */
  name: string;
  /** 路由 path（不含 query） */
  path: string;
  /** 页面标题 */
  title: string;
  /** 与后端菜单相同的国际化键 */
  i18nCode: string;
  /** 懒加载组件 */
  component: RouteRecordRaw['component'];
}[] = [
  {
    name: 'KcgStoreDetail',
    path: '/kcg/storeMgmt/store/detail',
    title: '门店档案详情',
    i18nCode: 'routes.kcgStoreProfileDetail',
    component: () => import('#/views/kcg/storeMgmt/store/detail.vue'),
  },
  {
    name: 'KcgStoreCompanyPage',
    path: '/kcg/storeMgmt/company/index',
    title: '客户公司管理',
    i18nCode: 'routes.kcgStoreCompany',
    component: () => import('#/views/kcg/storeMgmt/company/index.vue'),
  },
  {
    name: 'KcgStoreForm',
    path: '/kcg/storeMgmt/store/form',
    title: '新增门店',
    i18nCode: 'routes.kcgStoreProfileCreate',
    component: () => import('#/views/kcg/storeMgmt/store/form.vue'),
  },
  {
    name: 'KcgOnboardForm',
    path: '/kcg/storeMgmt/onboard/form',
    title: '开户申请',
    i18nCode: 'routes.kcgStoreOnboardForm',
    component: () => import('#/views/kcg/storeMgmt/onboard/form.vue'),
  },
  {
    name: 'KcgOnboardAudit',
    path: '/kcg/storeMgmt/onboard/audit',
    title: '开户审核',
    i18nCode: 'routes.kcgStoreOnboardAudit',
    component: () => import('#/views/kcg/storeMgmt/onboard/audit.vue'),
  },
  {
    name: 'KcgOnboardDetail',
    path: '/kcg/storeMgmt/onboard/detail',
    title: '开户申请详情',
    i18nCode: 'routes.kcgStoreOnboardDetail',
    component: () => import('#/views/kcg/storeMgmt/onboard/detail.vue'),
  },
  {
    name: 'KcgCreditForm',
    path: '/kcg/storeMgmt/credit/form',
    title: '信用申请',
    i18nCode: 'routes.kcgStoreCreditForm',
    component: () => import('#/views/kcg/storeMgmt/credit/form.vue'),
  },
  {
    name: 'KcgCreditAudit',
    path: '/kcg/storeMgmt/credit/audit',
    title: '授信审核',
    i18nCode: 'routes.kcgStoreCreditAudit',
    component: () => import('#/views/kcg/storeMgmt/credit/audit.vue'),
  },
  {
    name: 'KcgCreditDetail',
    path: '/kcg/storeMgmt/credit/detail',
    title: '信用申请详情',
    i18nCode: 'routes.kcgStoreCreditDetail',
    component: () => import('#/views/kcg/storeMgmt/credit/detail.vue'),
  },
];

const hiddenPageRoutes: RouteRecordRaw[] = KCG_HIDDEN_PAGES.map((item): RouteRecordRaw => ({
  path: item.path,
  name: item.name,
  component: item.component!,
  meta: { title: item.title, i18nCode: item.i18nCode, hideInMenu: true },
}));

/**
 * 导出给 access.ts 手动登记使用。
 * 原因见文件顶部：accessMode 为 backend 时，routes/static/** 会被整体忽略。
 */
export const routes: RouteRecordRaw[] = [
  {
    path: '/kcg/customerCenter',
    name: 'KcgCustomerCenterAlias',
    redirect: (to) => ({ path: '/kcg/customerCenter/index', query: to.query, hash: to.hash }),
    meta: { title: '客户管理', i18nCode: 'routes.kcgCustomera51c2', hideInMenu: true },
  },
  {
    path: '/kcg/dashboard',
    name: 'KcgSupplyPortalAlias',
    redirect: (to) => ({ path: '/kcg/dashboard/index', query: to.query, hash: to.hash }),
    meta: { title: 'KCG供应链数据门户', i18nCode: 'routes.kcgSupplyCockpit', hideInMenu: true },
  },
  {
    path: '/kcg/dashboard/index',
    name: 'KcgSupplyPortalPage',
    component: () => import('#/views/kcg/dashboard/index.vue'),
    meta: { title: 'KCG供应链数据门户', i18nCode: 'routes.kcgSupplyCockpit', hideInMenu: true },
  },
  {
    path: '/kcg/clueOrder/create',
    name: 'KcgClueOrderCreate',
    component: () => import('#/views/kcg/clueOrder/create.vue'),
    meta: { title: '创建线索订单', i18nCode: 'routes.kcgClueOrderCreate', hideInMenu: true },
  },
  {
    path: '/kcg/clueOrder/CreateFromClue',
    name: 'KcgCreateFromClueRoute',
    component: () => import('#/views/kcg/clueOrder/CreateFromClue.vue'),
    meta: { title: '从线索创建采购单', i18nCode: 'routes.kcgCreateFromClue', hideInMenu: true },
  },
  {
    path: '/kcg/salesLead/index',
    name: 'KcgSalesLeadList',
    component: () => import('#/views/kcg/salesLead/index.vue'),
    meta: { title: '销售线索', i18nCode: 'routes.kcgSalesLead', hideInMenu: true },
  },
  ...hiddenPageRoutes,
];

export default routes;
