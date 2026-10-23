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
 * 维护方式：KCG_HIDDEN_PAGES 是隐藏页的唯一声明处，
 * 新增隐藏页只需加一行，path 与 component 都由它派生。
 */
const KCG_HIDDEN_PAGES: {
  /** 路由名，需全局唯一 */
  name: string;
  /** 相对 src/views 的组件路径 */
  view: string;
  /** 页面标题 */
  title: string;
}[] = [
  { name: 'KcgStoreDetail', view: 'kcg/storeMgmt/store/detail.vue', title: '门店档案详情' },
  { name: 'KcgStoreCompanyPage', view: 'kcg/storeMgmt/company/index.vue', title: '客户公司管理' },
  { name: 'KcgStoreForm', view: 'kcg/storeMgmt/store/form.vue', title: '新增门店' },
  { name: 'KcgOnboardForm', view: 'kcg/storeMgmt/onboard/form.vue', title: '开户申请' },
  { name: 'KcgOnboardAudit', view: 'kcg/storeMgmt/onboard/audit.vue', title: '开户审核' },
  { name: 'KcgOnboardDetail', view: 'kcg/storeMgmt/onboard/detail.vue', title: '开户申请详情' },
  { name: 'KcgCreditForm', view: 'kcg/storeMgmt/credit/form.vue', title: '信用申请' },
  { name: 'KcgCreditAudit', view: 'kcg/storeMgmt/credit/audit.vue', title: '授信审核' },
  { name: 'KcgCreditDetail', view: 'kcg/storeMgmt/credit/detail.vue', title: '信用申请详情' },
];

/**
 * 本文件在 src/router/routes/static/ 下，回到 src/views 需要三级 ..。
 * 少一级会匹配不到组件，隐藏页就会被换成 404。
 */
const viewModules = import.meta.glob('../../../views/**/*.vue');

/**
 * 由 view 派生路由 path：kcg/storeMgmt/store/detail.vue -> /kcg/storeMgmt/store/detail
 * 与后端 base_module.f_page_address 同一写法，便于两边对照。
 */
function toRoutePath(view: string) {
  const withoutExt = view.replace(/\.vue$/, '');
  const dir = withoutExt.split('/').pop() ?? '';
  return `/${dir === 'index' ? withoutExt.slice(0, -'/index'.length) : withoutExt}`;
}

function toComponent(view: string) {
  const normalized = view.replace(/\\/g, '/');
  const key = Object.keys(viewModules).find((item) => item.replace(/\\/g, '/').endsWith(`/${normalized}`));
  const loader = key ? viewModules[key] : undefined;
  if (!loader) {
    console.warn(`[kcg] 隐藏页组件不存在：${view}`);
    return () => import('#/views/_core/fallback/not-found.vue');
  }
  return loader;
}

const hiddenPageRoutes: RouteRecordRaw[] = KCG_HIDDEN_PAGES.map((item) => ({
  path: toRoutePath(item.view),
  name: item.name,
  component: toComponent(item.view),
  meta: { title: item.title, hideInMenu: true },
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
    meta: { title: '客户管理', hideInMenu: true },
  },
  {
    path: '/kcg/dashboard',
    name: 'KcgSupplyPortalAlias',
    redirect: (to) => ({ path: '/kcg/dashboard/index', query: to.query, hash: to.hash }),
    meta: { title: 'KCG供应链数据门户', hideInMenu: true },
  },
  {
    path: '/kcg/dashboard/index',
    name: 'KcgSupplyPortalPage',
    component: () => import('#/views/kcg/dashboard/index.vue'),
    meta: { title: 'KCG供应链数据门户', hideInMenu: true },
  },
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
  ...hiddenPageRoutes,
];

export default routes;
