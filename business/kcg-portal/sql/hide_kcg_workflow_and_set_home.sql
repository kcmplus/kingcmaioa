-- ============================================================
-- KCG：去掉「审批中心」+ 经营驾驶舱作为进入后的默认首页门户
-- 库：kingcmaioa_v7
-- APP_ID      = 870110000000000001 (kcgSupply)
-- PORTAL_ID   = 870110000000000090  (门户实体，customUrl=kcg/dashboard/index)
-- MENU_HOME   = 870110000000000092  (type=8 门户菜单，系统 f_portal_id 指向它)
-- MENU_WF_WEB = 870110000000000101  审批中心(Web)
-- MENU_WF_APP = 870110000000000201  审批中心(App)
-- 说明：平台登录取默认门户时，base_system.f_portal_id 存的是「门户菜单 ID」(type=8)，
--       不是门户实体 ID；菜单的 f_module_id 才指向门户实体。
-- ============================================================

USE `kingcmaioa_v7`;

-- 1) 停用 / 隐藏 KCG 应用下的「审批中心」及其子菜单（Web + App）
UPDATE base_module
SET f_enabled_mark = 0,
    f_no_show = 1,
    f_last_modify_time = NOW(),
    f_last_modify_user_id = '349057407209541'
WHERE f_system_id = '870110000000000001'
  AND (
    f_id IN ('870110000000000101', '870110000000000201')
    OR f_parent_id IN ('870110000000000101', '870110000000000201')
    OR (f_en_code = 'workFlow' AND f_parent_id = '-1')
    OR f_en_code LIKE 'workFlow.%'
  );

-- 2) 门户实体：命名 + 自定义首页路径
UPDATE base_portal
SET f_full_name = '供应链经营驾驶舱',
    f_custom_url = 'kcg/dashboard/index',
    f_type = 1,
    f_state = 1,
    f_link_type = 0,
    f_enabled_mark = 1,
    f_delete_mark = NULL,
    f_system_id = '870110000000000001',
    f_description = '进入 KCG 供应链后的默认首页门户',
    f_last_modify_time = NOW(),
    f_last_modify_user_id = '349057407209541'
WHERE f_id = '870110000000000090'
   OR f_en_code = 'kcgSupplyPortal';

-- 3) 门户菜单 type=8（登录默认首页依赖此菜单）
UPDATE base_module
SET f_parent_id = '-1',
    f_type = 8,
    f_full_name = '供应链经营驾驶舱',
    f_en_code = 'kcgSupplyCockpit',
    f_category = 'Web',
    f_url_address = 'portal/kcgSupplyCockpit',
    f_page_address = 'portal/kcgSupplyCockpit',
    f_module_id = '870110000000000090',
    f_system_id = '870110000000000001',
    f_icon = 'icon-ym icon-ym-nav-home-fill',
    f_enabled_mark = 1,
    f_no_show = 1,
    f_sort_code = 0,
    f_description = 'KCG 默认首页门户菜单（type=8）',
    f_last_modify_time = NOW(),
    f_last_modify_user_id = '349057407209541',
    f_delete_mark = NULL
WHERE f_id = '870110000000000092'
   OR f_en_code IN ('kcgSupplyCockpit', 'kcgSupplyWorkbench');

-- 4) 应用默认门户 = 门户菜单 ID（不是门户实体 ID）
UPDATE base_system
SET f_portal_id = '870110000000000092',
    f_last_modify_time = NOW(),
    f_last_modify_user_id = '349057407209541'
WHERE f_id = '870110000000000001'
   OR f_en_code = 'kcgSupply';

-- 5) 门户授权保持启用
UPDATE base_portal_manage
SET f_enabled_mark = 1,
    f_delete_mark = NULL,
    f_last_modify_time = NOW()
WHERE f_portal_id = '870110000000000090'
  AND f_system_id = '870110000000000001';

-- 6) 菜单授权：凡已授权「供应商中心」的对象，同步授权首页门户菜单
INSERT INTO base_authorize (
  f_id, f_item_type, f_item_id, f_object_type, f_object_id,
  f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id
)
SELECT
  REPLACE(UUID(), '-', ''),
  IFNULL(NULLIF(a.f_item_type, ''), 'module'),
  '870110000000000092',
  a.f_object_type,
  a.f_object_id,
  0,
  NOW(),
  '349057407209541',
  IFNULL(a.f_tenant_id, '0')
FROM base_authorize a
WHERE a.f_item_id = '870110000000000021'
  AND IFNULL(a.f_delete_mark, 0) = 0
  AND NOT EXISTS (
    SELECT 1 FROM base_authorize x
    WHERE x.f_item_id = '870110000000000092'
      AND x.f_object_id = a.f_object_id
      AND x.f_object_type = a.f_object_type
      AND IFNULL(x.f_delete_mark, 0) = 0
  );

-- 完成。请重新登录 / 切换到 KCG 应用后验证：
--   - 侧栏不再出现「审批中心」
--   - 进入应用首页即为「供应链经营驾驶舱」(kcg/dashboard/index)
