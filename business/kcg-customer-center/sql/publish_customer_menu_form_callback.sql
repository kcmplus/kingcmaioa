-- ============================================================
-- 客户与门店 · 表单回传菜单发布（Vuexy 自定义页）
-- 库：kingcmaioa_v7
-- 打开页面：views/kcg/customerCenter/index.vue
-- 接口：/api/example/KcgCustomer
-- 手机：/pages/kcg/customerCenter/index（预留）
-- ============================================================
--   APP_ID      = 870110000000000001   (kcgSupply)
--   MENU_DIR_ID = 870270000000000010   (门店管理)
--   MENU_ID     = 870130000000000021   (客户档案，原客户与门店)
--   MENU_CODE   = kcgCustomera51c2
--   VISUAL_ID   = 870130000000000010   (客户与门店表单)
-- ============================================================

-- 1) 表单设计（若无记录则后续 INSERT）
UPDATE base_visual_dev
SET
  f_full_name        = '客户档案',
  f_web_address      = 'kcg/customerCenter/index',
  f_app_address      = '/pages/kcg/customerCenter/index',
  f_interface_url    = '/api/example/KcgCustomer',
  f_url_address      = 'kcg/customerCenter/index',
  f_app_url_address  = '/pages/kcg/customerCenter/index',
  f_last_modify_time = NOW(),
  f_last_modify_user_id = '349057407209541'
WHERE f_id = '870130000000000010';

INSERT INTO base_visual_dev (
  f_id, f_full_name, f_en_code, f_type, f_web_type,
  f_web_address, f_app_address, f_interface_url, f_url_address, f_app_url_address,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id
)
SELECT
  '870130000000000010',
  '客户档案',
  'kcgCustomera51c2',
  1,
  2,
  'kcg/customerCenter/index',
  '/pages/kcg/customerCenter/index',
  '/api/example/KcgCustomer',
  'kcg/customerCenter/index',
  '/pages/kcg/customerCenter/index',
  1, 3, NOW(), '349057407209541', '0'
FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_visual_dev WHERE f_id = '870130000000000010');

-- 2) 已发布表单（若无该表/列可忽略报错）
UPDATE base_visual_release
SET
  f_web_address      = 'kcg/customerCenter/index',
  f_app_address      = '/pages/kcg/customerCenter/index',
  f_interface_url    = '/api/example/KcgCustomer',
  f_url_address      = 'kcg/customerCenter/index',
  f_app_url_address  = '/pages/kcg/customerCenter/index',
  f_last_modify_time = NOW(),
  f_last_modify_user_id = '349057407209541'
WHERE f_id = '870130000000000010';

-- 3) 菜单：表单回传 (f_type=11)
UPDATE base_module
SET
  f_type           = 11,
  f_full_name      = '客户档案',
  f_url_address    = 'kcg/customerCenter/index',
  f_page_address   = 'kcg/customerCenter/index',
  f_module_id      = '870130000000000010',
  f_parent_id      = '870270000000000010',
  f_system_id      = '870110000000000001',
  f_property_json  = '{"iconBackgroundColor":"","isTree":0,"moduleId":"870130000000000010","webType":2}',
  f_icon           = 'icon-ym icon-ym-generator-user',
  f_enabled_mark   = 1,
  f_sort_code      = 55,
  f_is_button_authorize = 1,
  f_is_column_authorize = 1,
  f_is_data_authorize   = 1,
  f_is_form_authorize   = 1,
  f_description    = '原客户与门店，归属门店管理',
  f_last_modify_time = NOW(),
  f_last_modify_user_id = '349057407209541'
WHERE f_id = '870130000000000021'
   OR f_en_code = 'kcgCustomera51c2';

INSERT INTO base_module (
  f_id, f_parent_id, f_type, f_full_name, f_en_code, f_category,
  f_url_address, f_page_address, f_icon, f_link_target,
  f_is_button_authorize, f_is_column_authorize, f_is_data_authorize, f_is_form_authorize,
  f_module_id, f_system_id, f_property_json, f_description,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id, f_no_show
)
SELECT
  '870130000000000021',
  '870270000000000010',
  11,
  '客户档案',
  'kcgCustomera51c2',
  'Web',
  'kcg/customerCenter/index',
  'kcg/customerCenter/index',
  'icon-ym icon-ym-generator-user',
  '_self',
  1, 1, 1, 1,
  '870130000000000010',
  '870110000000000001',
  '{"iconBackgroundColor":"","isTree":0,"moduleId":"870130000000000010","webType":2}',
  '原客户与门店，归属门店管理',
  1, 55, NOW(), '349057407209541', '0', 0
FROM DUAL
WHERE NOT EXISTS (
  SELECT 1 FROM base_module
  WHERE f_id = '870130000000000021' OR f_en_code = 'kcgCustomera51c2'
);

-- 4) 授权给常用角色
INSERT INTO base_authorize (
  f_id, f_item_type, f_item_id, f_object_type, f_object_id,
  f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id
)
SELECT t.f_id, 'module', '870130000000000021', 'role', t.rid, 0, NOW(), '349057407209541', '0'
FROM (
  SELECT '870130000901000001' AS f_id, '666911261245571844' AS rid UNION ALL
  SELECT '870130000901000002', '666911261245571845' UNION ALL
  SELECT '870130000901000003', '666911261245571846' UNION ALL
  SELECT '870130000901000004', '709763803566315205' UNION ALL
  SELECT '870130000901000005', '709763847572952773'
) t
WHERE NOT EXISTS (
  SELECT 1 FROM base_authorize a
  WHERE a.f_item_type = 'module'
    AND a.f_item_id = '870130000000000021'
    AND a.f_object_type = 'role'
    AND a.f_object_id = t.rid
);

-- 5) 校验
SELECT f_id, f_full_name, f_type, f_en_code, f_url_address, f_page_address, f_module_id, f_enabled_mark
FROM base_module
WHERE f_id = '870130000000000021' OR f_en_code = 'kcgCustomera51c2';

SELECT f_id, f_en_code, f_web_address, f_app_address, f_interface_url
FROM base_visual_dev
WHERE f_id = '870130000000000010';
