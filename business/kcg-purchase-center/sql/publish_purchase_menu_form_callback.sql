-- ============================================================
-- 采购订单 · 自定义页面菜单发布（纯代码页，不走零代码 OnlineModel）
-- 库：kingcmaioa_v7
-- 打开页面：views/kcg/purchaseCenter/index.vue
-- 接口：/api/example/KcgPurchase
-- 菜单类型：f_type = 2（页面），不是 3（在线表单）
-- ============================================================
--   APP_ID      = 870110000000000001   (kcgSupply)
--   MENU_DIR_ID = 870250000000000010   (采购线索)
--   MENU_ID     = 870140000000000021   (采购单菜单)
--   MENU_CODE   = kcgPurchasea51c2
-- ============================================================

-- 0) 确保「采购线索」目录存在（采购单挂在此目录下）
INSERT INTO base_module (
  f_id, f_parent_id, f_type, f_full_name, f_en_code, f_category,
  f_url_address, f_page_address, f_icon, f_link_target,
  f_is_button_authorize, f_is_column_authorize, f_is_data_authorize, f_is_form_authorize,
  f_module_id, f_system_id, f_property_json, f_description,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id, f_no_show
)
SELECT
  '870250000000000010',
  '-1',
  1,
  '采购线索',
  'kcg.clue',
  'Web',
  '',
  '',
  'icon-ym icon-ym-generator-fold',
  '_self',
  0, 0, 0, 0,
  '870110000000000001',
  '870110000000000001',
  '{}',
  'KCG采购线索',
  1, 12, NOW(), '349057407209541', '0', 0
FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module WHERE f_id = '870250000000000010' OR f_en_code = 'kcg.clue');

-- 1) 菜单：强制改为自定义页面 (f_type=2)，挂到「采购线索」
UPDATE base_module
SET
  f_type           = 2,
  f_full_name      = '采购单',
  f_url_address    = 'kcg/purchaseCenter/index',
  f_page_address   = 'kcg/purchaseCenter/index',
  f_module_id      = '',
  f_parent_id      = '870250000000000010',
  f_system_id      = '870110000000000001',
  f_property_json  = '{}',
  f_icon           = 'icon-ym icon-ym-generator-goods',
  f_enabled_mark   = 1,
  f_no_show        = 0,
  f_sort_code      = 30,
  f_is_button_authorize = 1,
  f_is_column_authorize = 1,
  f_is_data_authorize   = 1,
  f_is_form_authorize   = 1,
  f_description    = 'KCG采购单-自定义Vue页面',
  f_last_modify_time = NOW(),
  f_last_modify_user_id = '349057407209541'
WHERE f_id = '870140000000000021'
   OR f_en_code = 'kcgPurchasea51c2'
   OR (f_full_name IN ('采购订单', '采购单') AND f_system_id = '870110000000000001' AND f_type IN (3, 9, 11));

INSERT INTO base_module (
  f_id, f_parent_id, f_type, f_full_name, f_en_code, f_category,
  f_url_address, f_page_address, f_icon, f_link_target,
  f_is_button_authorize, f_is_column_authorize, f_is_data_authorize, f_is_form_authorize,
  f_module_id, f_system_id, f_property_json, f_description,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id, f_no_show
)
SELECT
  '870140000000000021',
  '870250000000000010',
  2,
  '采购单',
  'kcgPurchasea51c2',
  'Web',
  'kcg/purchaseCenter/index',
  'kcg/purchaseCenter/index',
  'icon-ym icon-ym-generator-goods',
  '_self',
  1, 1, 1, 1,
  '',
  '870110000000000001',
  '{}',
  'KCG采购单-自定义Vue页面',
  1, 30, NOW(), '349057407209541', '0', 0
FROM DUAL
WHERE NOT EXISTS (
  SELECT 1 FROM base_module
  WHERE f_id = '870140000000000021' OR f_en_code = 'kcgPurchasea51c2'
);

-- 2) 同步 visualdev 回传地址（若仍有旧关联，避免预览走到零代码）
UPDATE base_visual_dev
SET
  f_full_name        = '采购订单',
  f_web_address      = 'kcg/purchaseCenter/index',
  f_app_address      = '/pages/kcg/purchaseCenter/index',
  f_interface_url    = '/api/example/KcgPurchase',
  f_url_address      = 'kcg/purchaseCenter/index',
  f_app_url_address  = '/pages/kcg/purchaseCenter/index',
  f_last_modify_time = NOW(),
  f_last_modify_user_id = '349057407209541'
WHERE f_id = '870140000000000010'
   OR f_en_code = 'kcgPurchasea51c2';

UPDATE base_visual_release
SET
  f_full_name        = '采购订单',
  f_web_address      = 'kcg/purchaseCenter/index',
  f_app_address      = '/pages/kcg/purchaseCenter/index',
  f_interface_url    = '/api/example/KcgPurchase',
  f_url_address      = 'kcg/purchaseCenter/index',
  f_app_url_address  = '/pages/kcg/purchaseCenter/index',
  f_last_modify_time = NOW(),
  f_last_modify_user_id = '349057407209541'
WHERE f_id = '870140000000000010'
   OR f_en_code = 'kcgPurchasea51c2';

-- 3) 授权给常用角色
INSERT INTO base_authorize (
  f_id, f_item_type, f_item_id, f_object_type, f_object_id,
  f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id
)
SELECT t.f_id, 'module', '870140000000000021', 'role', t.rid, 0, NOW(), '349057407209541', '0'
FROM (
  SELECT '870140000901000001' AS f_id, '666911261245571844' AS rid UNION ALL
  SELECT '870140000901000002', '666911261245571845' UNION ALL
  SELECT '870140000901000003', '666911261245571846' UNION ALL
  SELECT '870140000901000004', '709763803566315205' UNION ALL
  SELECT '870140000901000005', '709763847572952773'
) t
WHERE NOT EXISTS (
  SELECT 1 FROM base_authorize a
  WHERE a.f_item_type = 'module'
    AND a.f_item_id = '870140000000000021'
    AND a.f_object_type = 'role'
    AND a.f_object_id = t.rid
);

-- 4) 校验：必须是 type=2，地址指向自定义页
SELECT f_id, f_full_name, f_type, f_en_code, f_url_address, f_page_address, f_module_id, f_enabled_mark
FROM base_module
WHERE f_id = '870140000000000021'
   OR f_en_code = 'kcgPurchasea51c2'
   OR (f_full_name LIKE '%采购%' AND f_url_address LIKE '%purchase%');
