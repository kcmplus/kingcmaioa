-- ============================================================
-- 国外仓入库 · 自定义页面菜单发布
-- 库：kingcmaioa_v7
-- 打开页面：views/kcg/inbound/index.vue
-- 接口：/api/example/KcgOverseasInbound
-- 挂载：仓库管理（与「国外仓库商品」同级）
-- ============================================================
--   APP_ID      = 870110000000000001   (kcgSupply)
--   MENU_DIR_ID = 870165000000000010   (仓库管理)
--   MENU_ID     = 870165000000000025   (国外仓入库)
--   MENU_CODE   = kcgOverseasInbound
-- ============================================================

-- 0) 确保「仓库管理」目录存在且启用
INSERT INTO base_module (
  f_id, f_parent_id, f_type, f_full_name, f_en_code, f_category,
  f_url_address, f_page_address, f_icon, f_link_target,
  f_is_button_authorize, f_is_column_authorize, f_is_data_authorize, f_is_form_authorize,
  f_module_id, f_system_id, f_property_json, f_description,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id, f_no_show
)
SELECT
  '870165000000000010', '-1', 1, '仓库管理', 'kcg.warehouseMgmt', 'Web',
  '', '', 'icon-ym icon-ym-generator-warehouse', '_self',
  0,0,0,0, '870110000000000001', '870110000000000001', '{}', 'KCG仓库管理',
  1, 36, NOW(), '349057407209541', '0', 0
FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module WHERE f_id='870165000000000010' OR f_en_code='kcg.warehouseMgmt');

UPDATE base_module
SET f_enabled_mark = 1, f_type = 1, f_full_name = '仓库管理',
    f_system_id = '870110000000000001', f_last_modify_time = NOW()
WHERE f_id = '870165000000000010' OR f_en_code = 'kcg.warehouseMgmt';

-- 1) 菜单：国外仓入库
UPDATE base_module
SET
  f_type           = 2,
  f_full_name      = '国外仓入库',
  f_en_code        = 'kcgOverseasInbound',
  f_url_address    = 'kcg/inbound/index',
  f_page_address   = 'kcg/inbound/index',
  f_module_id      = '',
  f_parent_id      = '870165000000000010',
  f_system_id      = '870110000000000001',
  f_category       = 'Web',
  f_property_json  = '{}',
  f_icon           = 'icon-ym icon-ym-generator-inbound',
  f_enabled_mark   = 1,
  f_no_show        = 0,
  f_sort_code      = 3,
  f_is_button_authorize = 1,
  f_is_column_authorize = 1,
  f_is_data_authorize   = 1,
  f_is_form_authorize   = 1,
  f_description    = 'KCG国外仓入库-验收与成本分摊',
  f_last_modify_time = NOW(),
  f_last_modify_user_id = '349057407209541'
WHERE f_id = '870165000000000025'
   OR f_en_code = 'kcgOverseasInbound';

INSERT INTO base_module (
  f_id, f_parent_id, f_type, f_full_name, f_en_code, f_category,
  f_url_address, f_page_address, f_icon, f_link_target,
  f_is_button_authorize, f_is_column_authorize, f_is_data_authorize, f_is_form_authorize,
  f_module_id, f_system_id, f_property_json, f_description,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id, f_no_show
)
SELECT
  '870165000000000025',
  '870165000000000010',
  2,
  '国外仓入库',
  'kcgOverseasInbound',
  'Web',
  'kcg/inbound/index',
  'kcg/inbound/index',
  'icon-ym icon-ym-generator-inbound',
  '_self',
  1, 1, 1, 1,
  '',
  '870110000000000001',
  '{}',
  'KCG国外仓入库-验收与成本分摊',
  1, 3, NOW(), '349057407209541', '0', 0
FROM DUAL
WHERE NOT EXISTS (
  SELECT 1 FROM base_module
  WHERE f_id = '870165000000000025' OR f_en_code = 'kcgOverseasInbound'
);

-- 2) 授权给常用角色
INSERT INTO base_authorize (
  f_id, f_item_type, f_item_id, f_object_type, f_object_id,
  f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id
)
SELECT t.f_id, 'module', '870165000000000025', 'role', t.rid, 0, NOW(), '349057407209541', '0'
FROM (
  SELECT '870165000902000051' AS f_id, '666911261245571844' AS rid UNION ALL
  SELECT '870165000902000052', '666911261245571845' UNION ALL
  SELECT '870165000902000053', '666911261245571846' UNION ALL
  SELECT '870165000902000054', '709763803566315205' UNION ALL
  SELECT '870165000902000055', '709763847572952773' UNION ALL
  SELECT '870165000902000056', '96240625-934F-490B-8AA6-0BC775B18468'
) t
WHERE NOT EXISTS (
  SELECT 1 FROM base_authorize a
  WHERE a.f_item_type = 'module'
    AND a.f_item_id = '870165000000000025'
    AND a.f_object_type = 'role'
    AND a.f_object_id = t.rid
);

-- 3) 校验
SELECT f_id, f_full_name, f_type, f_en_code, f_url_address, f_page_address, f_parent_id, f_enabled_mark, f_sort_code
FROM base_module
WHERE f_id = '870165000000000025' OR f_en_code = 'kcgOverseasInbound';
