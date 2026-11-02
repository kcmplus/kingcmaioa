import type { ComponentRecordType, GenerateMenuAndRoutesOptions } from '@vben/types';

import { useGlobSetting } from '@kingcmaioa/hooks';

import { generateAccessible } from '@vben/access';
import { preferences } from '@vben/preferences';
import { useAccessStore } from '@vben/stores';

import { BasicLayout, IFrameView } from '#/layouts';
import { APP_PREFIX } from '#/utils/constants';
import { getRealKingcmaioaAppEnCode } from '#/utils/kingcmaioa';

import { routes as kcgStaticRoutes } from './routes/static/kcg';

const forbiddenComponent = () => import('#/views/_core/fallback/forbidden.vue');
const NotFoundView = () => import('#/views/_core/fallback/not-found.vue');
const OnlineModelView = () => import('#/views/common/dynamicModel/index.vue');
const OnlineDictView = () => import('#/views/common/dynamicDictionary/index.vue');
const OnlineReportView = () => import('#/views/common/dynamicReport/index.vue');
// 旧版报表
const OnlineDataReportView = () => import('#/views/common/dynamicDataReport/index.vue');
const OnlinePortalView = () => import('#/views/common/dynamicPortal/index.vue');

async function generateAccess(options: GenerateMenuAndRoutesOptions) {
  const pageMap: ComponentRecordType = import.meta.glob('../views/**/*.vue');

  const layoutMap: ComponentRecordType = {
    BasicLayout,
    IFrameView,
    OnlineModelView,
    OnlineDictView,
    OnlineReportView,
    OnlineDataReportView,
    OnlinePortalView,
    NotFoundView,
  };

  const globSetting = useGlobSetting();
  const accessStore = useAccessStore();
  const appEnCode = getRealKingcmaioaAppEnCode();

  const result = await generateAccessible(preferences.app.accessMode, {
    ...options,
    // 可以指定没有权限跳转403页面
    forbiddenComponent,
    // 如果 route.meta.menuVisibleWithForbidden = true
    layoutMap,
    pageMap,
    globSetting,
    token: accessStore.accessToken || undefined,
    isAddHomeToMenu: !appEnCode,
    appEnCode,
    appPrefix: APP_PREFIX,
  });

  /**
   * 补登记前端静态路由。
   *
   * 本项目 accessMode = 'backend'，而 generateRoutes 在该分支下完全不消费
   * options.routes，导致 routes/static/** 里的路由被静默丢弃：
   *   case 'backend': resultRoutes = await generateRoutesByBackend(options);
   *
   * KCG 的隐藏页（门店详情 / 开户审核 / 授信审核…）同时又被后端
   * LoginServiceImpl 以 `!Objects.equals(t.getNoShow(), 1)` 从 menuList 中剔除，
   * 两头都拿不到路由，点击必然 404。
   *
   * 这里在 generateAccessible 之后显式 addRoute，绕开模式差异，
   * 且不改动框架层的 accessMode，业务菜单与权限逻辑完全不受影响。
   */
  const { router } = options;
  const root = router.getRoutes().find((item) => item.path === '/');
  if (root?.children) {
    const nameSet = new Set(root.children.map((item) => item.name));
    let changed = false;
    for (const item of kcgStaticRoutes) {
      if (!item.name) continue;
      const pathIdx = root.children.findIndex((c) => c.path === item.path);
      if (pathIdx >= 0) {
        // 同 path 已存在（可能是空组件/404）时强制换成正确页面
        root.children[pathIdx] = item;
        nameSet.add(item.name);
        changed = true;
        continue;
      }
      if (nameSet.has(item.name)) continue;
      root.children.push(item);
      nameSet.add(item.name);
      changed = true;
    }
    if (changed) {
      // 与 generateAccessible 的做法保持一致：挂到根路由下，
      // 这样页面仍在 BasicLayout 内（保留侧边栏/顶栏），而不是裸组件。
      if (root.name) {
        router.removeRoute(root.name);
      }
      router.addRoute(root);
    }
  }

  return result;
}

export { generateAccess };
