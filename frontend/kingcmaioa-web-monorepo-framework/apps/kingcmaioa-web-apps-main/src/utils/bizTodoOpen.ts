import { openWindow } from '@kingcmaioa/utils';
import { useAccessStore } from '@vben/stores';
import { openRouteInNewWindow } from '@vben/utils';

import { APP_PREFIX } from '#/utils/constants';
import { getSystemUrlPrefix } from '#/utils/kingcmaioa';

export type BizTodoOpenItem = {
  dataId?: string;
  formId?: string;
  systemCode?: string;
  systemId?: string;
  systemName?: string;
};

function normalizeMenuPath(urlAddress: string) {
  const url = String(urlAddress);
  return (url.startsWith('/') ? url : `/${url}`).split('?')[0];
}

function matchFormMenu(node: any, formId: string): string | undefined {
  if (node?.propertyJson) {
    try {
      const pj = typeof node.propertyJson === 'string' ? JSON.parse(node.propertyJson) : node.propertyJson;
      if ((pj?.moduleId === formId || pj?.formId === formId) && node.urlAddress) {
        return normalizeMenuPath(node.urlAddress);
      }
    } catch {
      /* ignore */
    }
  }
  if (node?.urlAddress && String(node.urlAddress).includes(formId)) {
    return normalizeMenuPath(node.urlAddress);
  }
  return undefined;
}

/** 按表单ID在菜单树中查找已挂载的在线表单/流程菜单 */
export function findMenuPathByFormId(formId: string, systemCode?: string): string | undefined {
  if (!formId) return undefined;
  const accessStore = useAccessStore();

  const walkBack = (nodes: any[]): string | undefined => {
    for (const node of nodes || []) {
      const hit = matchFormMenu(node, formId);
      if (hit) return hit;
      const child = walkBack(node.children || []);
      if (child) return child;
    }
  };

  if (systemCode && systemCode !== 'mainSystem') {
    const scoped = walkBack(accessStore.backMenus || []);
    if (scoped) return scoped;
  } else {
    const fromBack = walkBack(accessStore.backMenus || []);
    if (fromBack) return fromBack;
  }

  const walkRoutes = (routes: any[]): string | undefined => {
    for (const r of routes || []) {
      if ((r?.meta?.relationId === formId || r?.meta?.modelId === formId) && r.path) {
        return r.path;
      }
      const child = walkRoutes(r.children || []);
      if (child) return child;
    }
  };
  return walkRoutes(accessStore.accessRoutes || []);
}

export function buildBizTodoOpenLocation(item: { formId: string; dataId: string; systemCode?: string }) {
  const dataId = String(item.dataId);
  const formId = String(item.formId);
  const systemCode = item.systemCode;
  const menuPath = findMenuPathByFormId(formId, systemCode);
  if (menuPath) {
    return { path: menuPath, query: { bizTodoDataId: dataId }, systemCode };
  }
  return {
    path: '/dataManage',
    query: {
      isDataManage: '1',
      id: formId,
      bizTodoDataId: dataId,
    },
    systemCode,
  };
}

/** 打开业务待办对应数据（新窗口 + 列表筛选；子应用带 systemCode 前缀） */
export function openBizTodoData(item: BizTodoOpenItem) {
  const formId = item?.formId;
  const dataId = item?.dataId;
  if (!formId || !dataId || dataId === 'null') {
    return false;
  }
  const loc = buildBizTodoOpenLocation({
    formId,
    dataId,
    systemCode: item.systemCode,
  });
  const qs = new URLSearchParams(loc.query as Record<string, string>).toString();
  const pathWithQuery = `${loc.path}${qs ? `?${qs}` : ''}`;
  const code = item.systemCode || loc.systemCode;
  if (code && code !== 'mainSystem') {
    // 与主应用一致：hash 路由下需带 /#，否则 query 会丢失导致无法筛选
    const { hash } = location;
    const hashPrefix = hash && !pathWithQuery.startsWith('/#') ? '/#' : '';
    const fullUrl = `${getSystemUrlPrefix()}${APP_PREFIX}${code}${hashPrefix}${pathWithQuery.startsWith('/') ? pathWithQuery : `/${pathWithQuery}`}`;
    openWindow(fullUrl, { target: '_blank' });
    return true;
  }
  openRouteInNewWindow(pathWithQuery);
  return true;
}

/** 站内信 bodyText 是否为业务待办跳转载荷 */
export function tryOpenBizTodoFromBody(bodyText: any): boolean {
  if (!bodyText || !bodyText.bizTodo) return false;
  const formId = bodyText.formId || bodyText.formTemplateId;
  const dataId = bodyText.dataId || bodyText.formDataId;
  return openBizTodoData({
    formId,
    dataId,
    systemCode: bodyText.systemCode,
    systemId: bodyText.systemId,
    systemName: bodyText.systemName,
  });
}
