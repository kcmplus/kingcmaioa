import { computed, unref } from 'vue';

import { useMessage } from '@kingcmaioa/hooks';
import { openWindow } from '@kingcmaioa/utils';

import { updatePreferences } from '@vben/preferences';
import { useAccessStore, useUserStore } from '@vben/stores';
import { merge } from '@vben/utils';

import { updateUserInfo } from '#/api/permission/userSetting';
import { $t } from '#/locales';
import { router } from '#/router';
import { APP_PREFIX, defaultPreferencesConfig } from '#/utils/constants';
import { getSystemUrlPrefix } from '#/utils/kingcmaioa';

const userStore = useUserStore();
const accessStore = useAccessStore();
const { createMessage } = useMessage();
const sysBgList: any[] = [
  {
    fullName: '经典主题',
    id: '',
    i18nCode: 'preferences.theme.bgType.defaultBg',
  },
  {
    fullName: '蔚蓝星辰',
    id: 'blue',
    i18nCode: 'preferences.theme.bgType.blueBg',
  },
  {
    fullName: '紫藤萝兰',
    id: 'purple',
    i18nCode: 'preferences.theme.bgType.purpleBg',
  },
  {
    fullName: '碧绿翠风',
    id: 'green',
    i18nCode: 'preferences.theme.bgType.greenBg',
  },
];
const themeList: any[] = [
  {
    fullName: '浅色',
    id: 'light',
    i18nCode: 'preferences.theme.light',
  },
  {
    fullName: '深色',
    id: 'dark',
    i18nCode: 'preferences.theme.dark',
  },
];

const getUserInfo: any = computed(() => userStore.getUserInfo || {});

export function useReceiver(options) {
  function handleReceiver(data) {
    const { type, value = '' } = data;
    const lowerValue = value.toLowerCase();

    switch (type) {
      // 打开应用
      case 'app_open': {
        if (!value) return;
        openSystem(value);
        break;
      }
      // 菜单跳转
      case 'menu_jump': {
        if (!value) return;
        const menus = accessStore.accessMenus;
        const menu = getMenuByName(menus, value);
        if (!menu || (menu.type && [0, 6, 7].includes(menu.type))) return createMessage.warning(`未找到"${value}"页面`);
        router.push(menu.path);
        break;
      }
      // 菜单搜索
      case 'menu_search': {
        if (!value) return;
        options.emitter?.emit('openSearchMenuModal', value);
        break;
      }
      // 切换系统背景
      case 'system_bg': {
        if (!value) return;
        const list = sysBgList.filter((o) => o.fullName.toLowerCase() === lowerValue || $t(o.i18nCode).toLowerCase() === lowerValue);
        if (!list.length) return;
        const preferenceJson = unref(getUserInfo).preferenceJson;
        const preference = merge(preferenceJson ? JSON.parse(preferenceJson) : {}, defaultPreferencesConfig);
        preference.theme.bgType = list[0].id;
        updateUserInfo({ preferenceJson: JSON.stringify(preference) });
        userStore.setUserInfo({ preferenceJson: JSON.stringify(preference) });
        updatePreferences({
          theme: {
            bgType: preference.theme.bgType,
          },
        });
        break;
      }
      // 切换系统主题
      case 'system_theme': {
        if (!value) return;
        const list = themeList.filter((o) => o.fullName.toLowerCase() === lowerValue || $t(o.i18nCode).toLowerCase() === lowerValue);
        if (!list.length) return;
        const preferenceJson = unref(getUserInfo).preferenceJson;
        const preference = merge(preferenceJson ? JSON.parse(preferenceJson) : {}, defaultPreferencesConfig);
        preference.theme.mode = list[0].id;
        updateUserInfo({ preferenceJson: JSON.stringify(preference) });
        userStore.setUserInfo({ preferenceJson: JSON.stringify(preference) });
        updatePreferences({
          theme: {
            mode: preference.theme.mode,
          },
        });
        break;
      }
      // 关闭所有页签
      case 'tab_all': {
        options.closeAllTabs();
        break;
      }
      // 关闭指定页签
      case 'tab_assign': {
        if (!value) return;
        const tabs = options.tabbarStore?.getTabs;
        const list = tabs.filter((o) => {
          if (!o.meta) return false;
          return o.meta?.title.toLowerCase() === lowerValue || $t(o.meta?.i18nCode).toLowerCase() === lowerValue;
        });
        if (!list.length) return createMessage.warning(`未找到"${value}"页签`);
        options.closeCurrentTab(list[0]);
        break;
      }
      // 关闭左侧所有页签
      case 'tab_left': {
        options.closeLeftTabs();
        break;
      }
      // 关闭其他页签
      case 'tab_other': {
        options.closeOtherTabs();
        break;
      }
      // 关闭右侧所有页签
      case 'tab_right': {
        options.closeRightTabs();
        break;
      }

      default: {
        break;
      }
    }
  }
  function openSystem(enCode) {
    const url = getSystemUrlPrefix() + APP_PREFIX + enCode;
    if (url) openWindow(url);
  }
  function getMenuByName(menus, name: string) {
    function findMenu(menus: any[], name: string) {
      for (const menu of menus) {
        if (menu.name.toLowerCase() === name.toLowerCase() || (menu.i18nCode && $t(menu.i18nCode).toLowerCase() === name.toLowerCase())) {
          return menu;
        }
        if (menu.children) {
          const matched = findMenu(menu.children, name);
          if (matched) {
            return matched;
          }
        }
      }
    }
    return findMenu(menus, name);
  }

  return {
    handleReceiver,
  };
}
