import { usePermission } from '@kingcmaioa/hooks';

/**
 * KCG 列表按钮权限：与 base_module_button.f_en_code 对应。
 * 严格按 hasBtnP 校验——用户没有对应编码则隐藏。
 * 注意：不能用「用户是否拥有任一编码」做开关，否则没删权限时反而会把删除全打开。
 */
export function useKcgBtnAuth(_allCodes: string[] = ['btn_remove', 'btn_batchRemove']) {
  const { hasBtnP } = usePermission();
  function btn(code: string) {
    return hasBtnP(code);
  }
  return { btn, hasBtnP };
}
