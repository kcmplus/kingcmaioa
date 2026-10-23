import type { RouteRecordRaw } from 'vue-router';

import { preferences } from '@vben/preferences';

import { BasicLayout } from '#/layouts';

/** 鍩烘湰璺敱锛岃繖浜涜矾鐢辨槸蹇呴』瀛樺湪鐨?*/
const basicRoutes: RouteRecordRaw[] = [
  {
    component: BasicLayout,
    meta: {
      order: -1,
      title: '棣栭〉',
      i18nCode: 'page.dashboard.title',
      icon: 'lucide:layout-dashboard',
    },
    path: '/',
    name: 'Basic',
    redirect: preferences.app.defaultHomePath,
    children: [
      {
        name: 'Home',
        path: preferences.app.defaultHomePath,
        component: () => import('#/views/_core/home/index.vue'),
        meta: {
          affixTab: false,
          title: '棣栭〉',
          i18nCode: 'routes.basic.home',
          icon: 'icon-ym icon-ym-nav-home-fill',
        },
      },
    ],
  },
  {
    path: '/common-route',
    name: 'commonRoute',
    component: BasicLayout,
    meta: {
      title: 'commonRoute',
    },
    children: [
      {
        path: '/messageRecord',
        component: () => import('#/views/_core/messageRecord/index.vue'),
        name: 'messageRecord',
        meta: {
          title: '绔欏唴娑堟伅',
          i18nCode: 'routes.basic.messageRecord',
          icon: 'icon-ym icon-ym-sysNotice',
        },
      },
      {
        path: '/externalLink',
        component: () => import('#/views/common/externalLink/index.vue'),
        name: 'externalLink',
        meta: {
          title: '閾炬帴',
          i18nCode: 'routes.basic.externalLink',
          icon: 'icon-ym icon-ym-generator-link',
        },
      },
      {
        path: '/addFlow/:id',
        component: () => import('#/views/workFlow/addFlow/index.vue'),
        name: 'addFlow',
        meta: {
          title: '鍙戣捣娴佺▼',
          i18nCode: 'routes.workFlow-addFlow',
          icon: 'icon-ym icon-ym-app-rename',
          ignoreAccess: true,
        },
      },
      {
        path: '/workFlowDetail',
        component: () => import('#/views/workFlow/workFlowDetail/index.vue'),
        name: 'workFlowDetail',
        meta: {
          title: '娴佺▼璇︽儏',
          i18nCode: 'routes.basic.workFlowDetail',
          icon: 'icon-ym icon-ym-workFlow',
          ignoreAccess: true,
        },
      },
      {
        path: '/previewModel',
        component: () => import('#/views/common/dynamicModel/index.vue'),
        name: 'previewModel',
        meta: {
          title: '鍔熻兘棰勮',
          i18nCode: 'routes.basic.previewModel',
          icon: 'icon-ym icon-ym-btn-preview',
        },
      },
      {
        path: '/dataManage',
        component: () => import('#/views/common/dynamicModel/index.vue'),
        name: 'dataManage',
        meta: {
          title: '鏁版嵁绠＄悊',
          i18nCode: 'routes.basic.dataManage',
          icon: 'icon-ym icon-ym-webForm',
        },
      },
      {
        path: '/system/bizTodo/console',
        component: () => import('#/views/system/bizTodo/console/index.vue'),
        name: 'systemBizTodoConsole',
        meta: {
          title: '业务待办',
          i18nCode: 'routes.system-bizTodoConsole',
          icon: 'icon-ym icon-ym-generator-todo',
          ignoreAccess: true,
        },
      },
      {
        path: '/system/bizTodo/portal',
        component: () => import('#/views/system/bizTodo/portal/index.vue'),
        name: 'systemBizTodoPortal',
        meta: {
          title: '待办门户',
          i18nCode: 'routes.system-bizTodoPortal',
          icon: 'icon-ym icon-ym-generator-todo',
          ignoreAccess: true,
        },
      },
    ],
  },
  {
    name: 'join',
    path: '/join',
    component: () => import('#/views/_core/join/index.vue'),
    meta: {
      hideMenu: true,
      title: '',
    },
  },
];

export { basicRoutes };
