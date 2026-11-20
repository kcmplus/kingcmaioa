-- ============================================================
-- 商品中心（销售选品）· 表单回传菜单发布（Vuexy 自定义页）
-- 库：kingcmaioa_v7
-- 打开页面：views/kcg/sellingProducts/index.vue
-- 数据：客户与门店 /api/example/KcgCustomer + 供应链商品库 /api/example/KcgProduct
-- ============================================================
--   APP_ID      = 870110000000000001   (kcgSupply)
--   MENU_DIR_ID = 870210000000000020   (销售与补货)
--   MENU_ID     = 870240000000000021   (商品中心菜单)
--   MENU_CODE   = kcgSellingProductsa51c2
--   VISUAL_ID   = 870240000000000010   (商品中心表单)
-- ============================================================

-- 0) 确保「销售与补货」目录存在
INSERT INTO base_module (
  f_id, f_parent_id, f_type, f_full_name, f_en_code, f_category,
  f_url_address, f_page_address, f_icon, f_link_target,
  f_is_button_authorize, f_is_column_authorize, f_is_data_authorize, f_is_form_authorize,
  f_module_id, f_system_id, f_property_json, f_description,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id, f_no_show
)
SELECT
  '870210000000000020',
  '-1',
  1,
  '销售与补货',
  'kcg.replenish',
  'Web',
  '',
  '',
  'icon-ym icon-ym-generator-fold',
  '_self',
  0, 0, 0, 0,
  '870110000000000001',
  '870110000000000001',
  '{}',
  'KCG销售与补货',
  1, 13, NOW(), '349057407209541', '0', 0
FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module WHERE f_id = '870210000000000020' OR f_en_code = 'kcg.replenish');

-- 1) 表单设计
UPDATE base_visual_dev
SET
  f_full_name        = '商品中心',
  f_web_address      = 'kcg/sellingProducts/index',
  f_app_address      = '/pages/kcg/sellingProducts/index',
  f_interface_url    = '/api/example/KcgProduct',
  f_url_address      = 'kcg/sellingProducts/index',
  f_app_url_address  = '/pages/kcg/sellingProducts/index',
  f_last_modify_time = NOW(),
  f_last_modify_user_id = '349057407209541'
WHERE f_id = '870240000000000010';

INSERT INTO base_visual_dev (
  f_id, f_full_name, f_en_code, f_type, f_web_type,
  f_web_address, f_app_address, f_interface_url, f_url_address, f_app_url_address,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id
)
SELECT
  '870240000000000010',
  '商品中心',
  'kcgSellingProductsa51c2',
  1,
  2,
  'kcg/sellingProducts/index',
  '/pages/kcg/sellingProducts/index',
  '/api/example/KcgProduct',
  'kcg/sellingProducts/index',
  '/pages/kcg/sellingProducts/index',
  1, 1, NOW(), '349057407209541', '0'
FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_visual_dev WHERE f_id = '870240000000000010');

-- 2) 已发布表单（若无该表/列可忽略报错）
UPDATE base_visual_release
SET
  f_web_address      = 'kcg/sellingProducts/index',
  f_app_address      = '/pages/kcg/sellingProducts/index',
  f_interface_url    = '/api/example/KcgProduct',
  f_url_address      = 'kcg/sellingProducts/index',
  f_app_url_address  = '/pages/kcg/sellingProducts/index',
  f_last_modify_time = NOW(),
  f_last_modify_user_id = '349057407209541'
WHERE f_id = '870240000000000010';

-- 3) 菜单：表单回传 (f_type=11)，挂在「销售与补货」下
UPDATE base_module
SET
  f_type           = 11,
  f_full_name      = '商品中心',
  f_url_address    = 'kcg/sellingProducts/index',
  f_page_address   = 'kcg/sellingProducts/index',
  f_module_id      = '870240000000000010',
  f_parent_id      = '870210000000000020',
  f_system_id      = '870110000000000001',
  f_property_json  = '{"iconBackgroundColor":"","isTree":0,"moduleId":"870240000000000010","webType":2}',
  f_icon           = 'icon-ym icon-ym-generator-goods',
  f_enabled_mark   = 1,
  f_is_button_authorize = 1,
  f_is_column_authorize = 1,
  f_is_data_authorize   = 1,
  f_is_form_authorize   = 1,
  f_description    = 'KCG商品中心(销售选品)-表单回传(Vuexy)',
  f_last_modify_time = NOW(),
  f_last_modify_user_id = '349057407209541'
WHERE f_id = '870240000000000021'
   OR f_en_code = 'kcgSellingProductsa51c2';

INSERT INTO base_module (
  f_id, f_parent_id, f_type, f_full_name, f_en_code, f_category,
  f_url_address, f_page_address, f_icon, f_link_target,
  f_is_button_authorize, f_is_column_authorize, f_is_data_authorize, f_is_form_authorize,
  f_module_id, f_system_id, f_property_json, f_description,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id, f_no_show
)
SELECT
  '870240000000000021',
  '870210000000000020',
  11,
  '商品中心',
  'kcgSellingProductsa51c2',
  'Web',
  'kcg/sellingProducts/index',
  'kcg/sellingProducts/index',
  'icon-ym icon-ym-generator-goods',
  '_self',
  1, 1, 1, 1,
  '870240000000000010',
  '870110000000000001',
  '{"iconBackgroundColor":"","isTree":0,"moduleId":"870240000000000010","webType":2}',
  'KCG商品中心(销售选品)-表单回传(Vuexy)',
  1, 1, NOW(), '349057407209541', '0', 0
FROM DUAL
WHERE NOT EXISTS (
  SELECT 1 FROM base_module
  WHERE f_id = '870240000000000021' OR f_en_code = 'kcgSellingProductsa51c2'
);

-- 4) 授权给常用角色
INSERT INTO base_authorize (
  f_id, f_item_type, f_item_id, f_object_type, f_object_id,
  f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id
)
SELECT t.f_id, 'module', '870240000000000021', 'role', t.rid, 0, NOW(), '349057407209541', '0'
FROM (
  SELECT '870240000901000001' AS f_id, '666911261245571844' AS rid UNION ALL
  SELECT '870240000901000002', '666911261245571845' UNION ALL
  SELECT '870240000901000003', '666911261245571846' UNION ALL
  SELECT '870240000901000004', '709763803566315205' UNION ALL
  SELECT '870240000901000005', '709763847572952773'
) t
WHERE NOT EXISTS (
  SELECT 1 FROM base_authorize a
  WHERE a.f_item_type = 'module'
    AND a.f_item_id = '870240000000000021'
    AND a.f_object_type = 'role'
    AND a.f_object_id = t.rid
);

-- 5) 校验
SELECT f_id, f_full_name, f_type, f_en_code, f_url_address, f_page_address, f_module_id, f_parent_id, f_enabled_mark
FROM base_module
WHERE f_id = '870240000000000021' OR f_en_code = 'kcgSellingProductsa51c2';

SELECT f_id, f_en_code, f_web_address, f_app_address, f_interface_url
FROM base_visual_dev
WHERE f_id = '870240000000000010';
