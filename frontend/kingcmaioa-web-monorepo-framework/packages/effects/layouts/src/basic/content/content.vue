<script lang="ts" setup>
import type { VNode } from 'vue';
import type { RouteLocationNormalizedLoadedGeneric } from 'vue-router';

import { RouterView } from 'vue-router';

import { usePreferences } from '@vben/preferences';
import { getTabKey, storeToRefs, useTabbarStore } from '@vben/stores';

import { useNamespace } from '@vben-core/composables';

import { IFrameRouterView } from '../../iframe';

defineOptions({ name: 'LayoutContent' });

const tabbarStore = useTabbarStore();
const { keepAlive } = usePreferences();
const { b } = useNamespace('layout-content');

const { getCachedTabs, getExcludeCachedTabs, renderRouteView } = storeToRefs(tabbarStore);

/** KeepAlive 最多缓存页面数，防止无上限缓存导致内存暴涨、白屏 */
const KEEP_ALIVE_MAX = 30;

/** 路由视图 key：同名多开靠 pageKey/动态参数区分，其余用 name，保证 KeepAlive 能命中 include */
function getRouteViewKey(route: RouteLocationNormalizedLoadedGeneric) {
  const pageKey = route.query?.pageKey;
  const normalizedPageKey = Array.isArray(pageKey) ? pageKey[0] : pageKey;
  if (normalizedPageKey) {
    return `${String(route.name)}:${normalizedPageKey}`;
  }
  // 动态路由（/detail/:id）用 fullPath 区分，其余一律用 name，避免 query 抖动产生无限 key
  if (route.meta?.maxNumOfOpenTab && (route.meta.maxNumOfOpenTab as number) > 0) {
    return getTabKey(route);
  }
  return String(route.name ?? route.path);
}

/**
 * 转换组件，自动添加 name
 * @param component
 */
function transformComponent(component: VNode, route: RouteLocationNormalizedLoadedGeneric) {
  // 组件视图未找到，如果有设置后备视图，则返回后备视图，如果没有，则抛出错误
  if (!component) {
    console.error('Component view not found，please check the route configuration');
    return undefined;
  }

  const routeName = route.name as string;
  // 如果组件没有 name，则直接返回
  if (!routeName) {
    return component;
  }
  const componentName = (component?.type as any)?.name;

  // 已经设置过 name，则直接返回
  if (componentName) {
    return component;
  }

  // componentName 与 routeName 一致，则直接返回
  if (componentName === routeName) {
    return component;
  }

  // 设置 name
  component.type ||= {};
  (component.type as any).name = routeName;

  return component;
}
</script>

<template>
  <div :class="b()" class="relative flex h-full min-h-0 flex-col overflow-hidden p-[10px]">
    <div class="app-main">
      <IFrameRouterView />
      <RouterView v-slot="{ Component, route }">
        <template v-if="renderRouteView">
          <KeepAlive v-if="keepAlive" :exclude="getExcludeCachedTabs" :include="getCachedTabs" :max="KEEP_ALIVE_MAX">
            <component :is="transformComponent(Component, route)" v-show="!route.meta.iframeSrc" :key="getRouteViewKey(route)" />
          </KeepAlive>
          <component :is="Component" v-else :key="getRouteViewKey(route)" />
        </template>
      </RouterView>
    </div>
  </div>
</template>
<style scoped>
.app-main {
  /* flex:1 + min-height:0 才能在定高父级里真正出现纵向滚动条 */
  @apply relative min-h-0 flex-1 overflow-y-auto overflow-x-hidden;
}
</style>
