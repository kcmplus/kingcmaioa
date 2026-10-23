-- ============================================================
-- 头程运输单 · 自定义页面菜单发布
-- 库：kingcmaioa_v7
-- 打开页面：views/kcg/firstMile/index.vue
-- 接口：/api/example/KcgFirstMile
-- ============================================================
--   APP_ID      = 870110000000000001   (kcgSupply)
--   MENU_DIR_ID = 870165000000000040   (头程管理)
--   MENU_ID     = 870165000000000041   (头程运输单)
--   MENU_CODE   = kcgFirstMile
-- ============================================================

-- 0) 确保「头程管理」目录存在
INSERT INTO base_module (
  f_id, f_parent_id, f_type, f_full_name, f_en_code, f_category,
  f_url_address, f_page_address, f_icon, f_link_target,
  f_is_button_authorize, f_is_column_authorize, f_is_data_authorize, f_is_form_authorize,
  f_module_id, f_system_id, f_property_json, f_description,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id, f_no_show
)
SELECT
  '870165000000000040', '-1', 1, '头程管理', 'kcg.firstMileMgmt', 'Web',
  '', '', 'icon-ym icon-ym-generator-truck', '_self',
  0,0,0,0, '870110000000000001', '870110000000000001', '{}', 'KCG头程管理',
  1, 38, NOW(), '349057407209541', '0', 0
FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module WHERE f_id='870165000000000040' OR f_en_code='kcg.firstMileMgmt');

-- 1) 菜单：头程运输单（同时更新旧原型 kcgHeadship 指向新页面）
UPDATE base_module
SET
  f_type           = 2,
  f_full_name      = '头程运输单',
  f_url_address    = 'kcg/firstMile/index',
  f_page_address   = 'kcg/firstMile/index',
  f_module_id      = '',
  f_parent_id      = '870165000000000040',
  f_system_id      = '870110000000000001',
  f_property_json  = '{}',
  f_icon           = 'icon-ym icon-ym-generator-truck',
  f_enabled_mark   = 1,
  f_sort_code      = 1,
  f_is_button_authorize = 1,
  f_is_column_authorize = 1,
  f_is_data_authorize   = 1,
  f_is_form_authorize   = 1,
  f_description    = 'KCG头程运输单-自定义Vue页面',
  f_last_modify_time = NOW(),
  f_last_modify_user_id = '349057407209541'
WHERE f_id = '870165000000000041'
   OR f_en_code = 'kcgFirstMile';

INSERT INTO base_module (
  f_id, f_parent_id, f_type, f_full_name, f_en_code, f_category,
  f_url_address, f_page_address, f_icon, f_link_target,
  f_is_button_authorize, f_is_column_authorize, f_is_data_authorize, f_is_form_authorize,
  f_module_id, f_system_id, f_property_json, f_description,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id, f_no_show
)
SELECT
  '870165000000000041',
  '870165000000000040',
  2,
  '头程运输单',
  'kcgFirstMile',
  'Web',
  'kcg/firstMile/index',
  'kcg/firstMile/index',
  'icon-ym icon-ym-generator-truck',
  '_self',
  1, 1, 1, 1,
  '',
  '870110000000000001',
  '{}',
  'KCG头程运输单-自定义Vue页面',
  1, 1, NOW(), '349057407209541', '0', 0
FROM DUAL
WHERE NOT EXISTS (
  SELECT 1 FROM base_module
  WHERE f_id = '870165000000000041' OR f_en_code = 'kcgFirstMile'
);

-- 同步旧「头程」菜单到新页（若存在）
UPDATE base_module
SET
  f_full_name = '头程运输单',
  f_url_address = 'kcg/firstMile/index',
  f_page_address = 'kcg/firstMile/index',
  f_last_modify_time = NOW()
WHERE f_en_code = 'kcgHeadship';

-- 2) 授权给常用角色
INSERT INTO base_authorize (
  f_id, f_item_type, f_item_id, f_object_type, f_object_id,
  f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id
)
SELECT t.f_id, 'module', '870165000000000041', 'role', t.rid, 0, NOW(), '349057407209541', '0'
FROM (
  SELECT '870165000903000041' AS f_id, '666911261245571844' AS rid UNION ALL
  SELECT '870165000903000042', '666911261245571845' UNION ALL
  SELECT '870165000903000043', '666911261245571846' UNION ALL
  SELECT '870165000903000044', '709763803566315205' UNION ALL
  SELECT '870165000903000045', '709763847572952773'
) t
WHERE NOT EXISTS (
  SELECT 1 FROM base_authorize a
  WHERE a.f_item_type = 'module'
    AND a.f_item_id = '870165000000000041'
    AND a.f_object_type = 'role'
    AND a.f_object_id = t.rid
);

-- 3) 校验
SELECT f_id, f_full_name, f_type, f_en_code, f_url_address, f_page_address, f_parent_id, f_enabled_mark, f_sort_code
FROM base_module
WHERE f_id IN ('870165000000000040','870165000000000041')
   OR f_en_code IN ('kcg.firstMileMgmt','kcgFirstMile');
