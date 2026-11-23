-- ============================================================
-- 预合作商品 · 表单回传菜单发布（Vuexy 自定义页）
-- 库：kingcmaioa_v7
-- 打开页面：views/kcg/preCoopProduct/index.vue
-- 接口：/api/example/KcgPreCoopProduct
-- ============================================================
--   APP_ID      = 870110000000000001   (kcgSupply)
--   MENU_DIR_ID = 870110000000000020   (主数据)
--   MENU_ID     = 870120000000000041   (预合作商品菜单)
--   MENU_CODE   = kcgPreCoopProduct
--   VISUAL_ID   = 870120000000000030   (预合作商品表单)
-- 注意：勿使用 870120000000000031（现网「需求池」kcgCluePool）
-- ============================================================

USE `kingcmaioa_v7`;

-- 1) 表单设计
UPDATE base_visual_dev
SET
  f_full_name        = '预合作商品',
  f_en_code          = 'kcgPreCoopProduct',
  f_web_address      = 'kcg/preCoopProduct/index',
  f_app_address      = '/pages/kcg/preCoopProduct/index',
  f_interface_url    = '/api/example/KcgPreCoopProduct',
  f_url_address      = 'kcg/preCoopProduct/index',
  f_app_url_address  = '/pages/kcg/preCoopProduct/index',
  f_last_modify_time = NOW(),
  f_last_modify_user_id = '349057407209541'
WHERE f_id = '870120000000000030';

INSERT INTO base_visual_dev (
  f_id, f_full_name, f_en_code, f_type, f_web_type,
  f_web_address, f_app_address, f_interface_url, f_url_address, f_app_url_address,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id
)
SELECT
  '870120000000000030',
  '预合作商品',
  'kcgPreCoopProduct',
  1,
  2,
  'kcg/preCoopProduct/index',
  '/pages/kcg/preCoopProduct/index',
  '/api/example/KcgPreCoopProduct',
  'kcg/preCoopProduct/index',
  '/pages/kcg/preCoopProduct/index',
  1, 1, NOW(), '349057407209541', '0'
FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_visual_dev WHERE f_id = '870120000000000030' OR f_en_code = 'kcgPreCoopProduct');

-- 2) 已发布表单（若无该表/列可忽略报错）
UPDATE base_visual_release
SET
  f_web_address      = 'kcg/preCoopProduct/index',
  f_app_address      = '/pages/kcg/preCoopProduct/index',
  f_interface_url    = '/api/example/KcgPreCoopProduct',
  f_url_address      = 'kcg/preCoopProduct/index',
  f_app_url_address  = '/pages/kcg/preCoopProduct/index',
  f_last_modify_time = NOW(),
  f_last_modify_user_id = '349057407209541'
WHERE f_id = '870120000000000030';

-- 3) 菜单（仅按新 ID / 正确 en_code 更新，绝不碰 031 需求池）
UPDATE base_module
SET
  f_type           = 11,
  f_full_name      = '预合作商品',
  f_en_code        = 'kcgPreCoopProduct',
  f_url_address    = 'kcg/preCoopProduct/index',
  f_page_address   = 'kcg/preCoopProduct/index',
  f_module_id      = '870120000000000030',
  f_parent_id      = '870110000000000020',
  f_system_id      = '870110000000000001',
  f_property_json  = '{"iconBackgroundColor":"","isTree":0,"moduleId":"870120000000000030","webType":2}',
  f_icon           = 'icon-ym icon-ym-generator-goods',
  f_enabled_mark   = 1,
  f_is_button_authorize = 1,
  f_is_column_authorize = 1,
  f_is_data_authorize   = 1,
  f_is_form_authorize   = 1,
  f_description    = 'KCG预合作商品-双审核入池',
  f_last_modify_time = NOW(),
  f_last_modify_user_id = '349057407209541'
WHERE f_id = '870120000000000041'
   OR f_en_code = 'kcgPreCoopProduct';

INSERT INTO base_module (
  f_id, f_parent_id, f_type, f_full_name, f_en_code, f_category,
  f_url_address, f_page_address, f_icon, f_link_target,
  f_is_button_authorize, f_is_column_authorize, f_is_data_authorize, f_is_form_authorize,
  f_module_id, f_system_id, f_property_json, f_description,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id, f_no_show
)
SELECT
  '870120000000000041',
  '870110000000000020',
  11,
  '预合作商品',
  'kcgPreCoopProduct',
  'Web',
  'kcg/preCoopProduct/index',
  'kcg/preCoopProduct/index',
  'icon-ym icon-ym-generator-goods',
  '_self',
  1, 1, 1, 1,
  '870120000000000030',
  '870110000000000001',
  '{"iconBackgroundColor":"","isTree":0,"moduleId":"870120000000000030","webType":2}',
  'KCG预合作商品-双审核入池',
  1, 3, NOW(), '349057407209541', '0', 0
FROM DUAL
WHERE NOT EXISTS (
  SELECT 1 FROM base_module
  WHERE f_id = '870120000000000041' OR f_en_code = 'kcgPreCoopProduct'
);

-- 4) 按钮
INSERT INTO base_module_button (
  f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,
  f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id
) SELECT '870120000000000171','-1','查看','btn_detail','',NULL,'870120000000000041',1,1,NOW(),'admin','0'
FROM DUAL WHERE NOT EXISTS (
  SELECT 1 FROM base_module_button
  WHERE f_id='870120000000000171' OR (f_module_id='870120000000000041' AND f_en_code='btn_detail')
);

INSERT INTO base_module_button (
  f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,
  f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id
) SELECT '870120000000000172','-1','导出','btn_export','',NULL,'870120000000000041',1,2,NOW(),'admin','0'
FROM DUAL WHERE NOT EXISTS (
  SELECT 1 FROM base_module_button
  WHERE f_id='870120000000000172' OR (f_module_id='870120000000000041' AND f_en_code='btn_export')
);

UPDATE base_module_button
SET f_module_id = '870120000000000041'
WHERE f_id IN ('870120000000000171','870120000000000172');

-- 5) 授权给常用角色
INSERT INTO base_authorize (
  f_id, f_item_type, f_item_id, f_object_type, f_object_id,
  f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id
)
SELECT t.f_id, 'module', '870120000000000041', 'role', t.rid, 0, NOW(), '349057407209541', '0'
FROM (
  SELECT '870120000903000001' AS f_id, '666911261245571844' AS rid UNION ALL
  SELECT '870120000903000002', '666911261245571845' UNION ALL
  SELECT '870120000903000003', '666911261245571846' UNION ALL
  SELECT '870120000903000004', '709763803566315205' UNION ALL
  SELECT '870120000903000005', '709763847572952773'
) t
WHERE NOT EXISTS (
  SELECT 1 FROM base_authorize a
  WHERE a.f_item_type = 'module'
    AND a.f_item_id = '870120000000000041'
    AND a.f_object_type = 'role'
    AND a.f_object_id = t.rid
);

SELECT f_id, f_full_name, f_type, f_en_code, f_url_address, f_enabled_mark
FROM base_module
WHERE f_id IN ('870120000000000041','870120000000000031')
   OR f_en_code IN ('kcgPreCoopProduct','kcgCluePool')
ORDER BY f_id;
