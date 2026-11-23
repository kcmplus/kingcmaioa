-- ============================================================
-- KCG 供应链应用门户发布
-- 库：kingcmaioa_v7（MySQL）
-- 效果：
--   1) 注册自定义门户 base_portal.type=1，customUrl=kcg/dashboard/index
--   2) 挂到 KCG 应用并写入门户授权 base_portal_manage
--   3) 将应用默认门户设为本门户（base_system.f_portal_id）
--   4) 侧栏增加「工作台」菜单，可从菜单再次进入同页
-- ============================================================
--   APP_ID         = 870110000000000001   (kcgSupply)
--   PORTAL_ID      = 870110000000000090
--   PORTAL_MGMT_ID = 870110000000000091
--   MENU_ID        = 870110000000000092
--   PORTAL_CODE    = kcgSupplyPortal
-- ============================================================

-- 0) 门户分类：优先字典；否则复用库内已有门户最常用分类
SET @portal_category := (
  SELECT d.f_id
  FROM base_dictionary_data d
  INNER JOIN base_dictionary_type t ON t.f_id = d.f_dictionary_type_id
  WHERE t.f_en_code IN ('portalCategory', 'PortalCategory', 'portal.type')
    AND IFNULL(d.f_delete_mark, 0) = 0
  ORDER BY d.f_sort_code ASC
  LIMIT 1
);
SET @portal_category := IFNULL(@portal_category, (
  SELECT f_category FROM base_portal
  WHERE IFNULL(f_delete_mark, 0) = 0 AND f_enabled_mark = 1 AND IFNULL(f_category, '') <> ''
  GROUP BY f_category
  ORDER BY COUNT(*) DESC
  LIMIT 1
));
SET @portal_category := IFNULL(@portal_category, '');

-- 1) 自定义门户（type=1 自定义路径）
INSERT INTO base_portal (
  f_id, f_full_name, f_en_code, f_category, f_type, f_state,
  f_custom_url, f_link_type, f_enabled_lock, f_platform, f_description,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id,
  f_tenant_id, f_platform_release, f_system_id, f_delete_mark
)
SELECT
  '870110000000000090',
  'KCG供应链门户',
  'kcgSupplyPortal',
  @portal_category,
  1,
  1,
  'kcg/dashboard/index',
  0,
  1,
  'Web',
  'KCG供应链数据门户：时间筛选 + KPI + 折线/柱状/饼图 + 商品图墙 + 待办',
  1,
  1,
  NOW(),
  '349057407209541',
  '0',
  'Web',
  '870110000000000001',
  NULL
FROM DUAL
WHERE NOT EXISTS (
  SELECT 1 FROM base_portal
  WHERE f_id = '870110000000000090' OR f_en_code = 'kcgSupplyPortal'
);

UPDATE base_portal
SET
  f_full_name        = 'KCG供应链门户',
  f_en_code          = 'kcgSupplyPortal',
  f_type             = 1,
  f_state            = 1,
  f_custom_url       = 'kcg/dashboard/index',
  f_link_type        = 0,
  f_enabled_lock     = 1,
  f_platform         = 'Web',
  f_platform_release = 'Web',
  f_enabled_mark     = 1,
  f_system_id        = '870110000000000001',
  f_description      = 'KCG供应链数据门户：时间筛选 + KPI + 折线/柱状/饼图 + 商品图墙 + 待办',
  f_last_modify_time = NOW(),
  f_last_modify_user_id = '349057407209541',
  f_delete_mark      = NULL,
  f_category         = IF(IFNULL(f_category, '') = '', @portal_category, f_category)
WHERE f_id = '870110000000000090' OR f_en_code = 'kcgSupplyPortal';

-- 2) 门户授权到 KCG 应用（PC）
INSERT INTO base_portal_manage (
  f_id, f_portal_id, f_system_id, f_platform, f_description,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id, f_delete_mark
)
SELECT
  '870110000000000091',
  '870110000000000090',
  '870110000000000001',
  'Web',
  'KCG供应链默认门户授权',
  1,
  1,
  NOW(),
  '349057407209541',
  '0',
  NULL
FROM DUAL
WHERE NOT EXISTS (
  SELECT 1 FROM base_portal_manage
  WHERE f_id = '870110000000000091'
     OR (f_portal_id = '870110000000000090' AND f_system_id = '870110000000000001' AND f_platform = 'Web')
);

UPDATE base_portal_manage
SET
  f_enabled_mark = 1,
  f_delete_mark  = NULL,
  f_last_modify_time = NOW()
WHERE f_portal_id = '870110000000000090'
  AND f_system_id = '870110000000000001';

-- 3) type=8 门户菜单（平台默认首页依赖菜单 ID，f_module_id 指向门户实体）
INSERT INTO base_module (
  f_id, f_parent_id, f_type, f_full_name, f_en_code, f_category,
  f_url_address, f_page_address, f_icon, f_link_target,
  f_is_button_authorize, f_is_column_authorize, f_is_data_authorize, f_is_form_authorize,
  f_module_id, f_system_id, f_property_json, f_description,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id, f_no_show
)
SELECT
  '870110000000000092',
  '-1',
  8,
  '供应链经营驾驶舱',
  'kcgSupplyCockpit',
  'Web',
  'portal/kcgSupplyCockpit',
  'portal/kcgSupplyCockpit',
  'icon-ym icon-ym-nav-home-fill',
  '_self',
  0, 0, 0, 0,
  '870110000000000090',
  '870110000000000001',
  '{}',
  'KCG 默认首页门户菜单（type=8）',
  1,
  0,
  NOW(),
  '349057407209541',
  '0',
  1
FROM DUAL
WHERE NOT EXISTS (
  SELECT 1 FROM base_module
  WHERE f_id = '870110000000000092'
     OR f_en_code IN ('kcgSupplyCockpit', 'kcgSupplyWorkbench')
);

UPDATE base_module
SET
  f_type           = 8,
  f_full_name      = '供应链经营驾驶舱',
  f_en_code        = 'kcgSupplyCockpit',
  f_url_address    = 'portal/kcgSupplyCockpit',
  f_page_address   = 'portal/kcgSupplyCockpit',
  f_module_id      = '870110000000000090',
  f_parent_id      = '-1',
  f_system_id      = '870110000000000001',
  f_icon           = 'icon-ym icon-ym-nav-home-fill',
  f_enabled_mark   = 1,
  f_no_show        = 1,
  f_sort_code      = 0,
  f_description    = 'KCG 默认首页门户菜单（type=8）',
  f_last_modify_time = NOW(),
  f_last_modify_user_id = '349057407209541',
  f_delete_mark    = NULL
WHERE f_id = '870110000000000092'
   OR f_en_code IN ('kcgSupplyCockpit', 'kcgSupplyWorkbench');

-- 4) 应用默认门户 = 门户菜单 ID（不是门户实体 ID）
UPDATE base_system
SET
  f_portal_id = '870110000000000092',
  f_last_modify_time = NOW(),
  f_last_modify_user_id = '349057407209541'
WHERE f_id = '870110000000000001'
   OR f_en_code = 'kcgSupply';

-- 5) 菜单授权：凡已授权「供应商中心」的对象，同步授权首页门户菜单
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

-- 完成。重新登录或切换到 KCG 应用后，首页应加载 kcg/dashboard/index（供应链经营驾驶舱）。
-- 注意：base_system.f_portal_id 必须是 type=8 门户菜单 ID（092），不是门户实体 ID（090）。
