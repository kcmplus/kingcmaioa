-- ============================================================
-- 线索订单菜单发布（列表 + 新建）
-- 库：kingcmaioa_v7
-- 页面：views/kcg/clueOrder/index.vue 、 create.vue 、 CreateFromClue.vue
-- 另见：publish_create_from_clue_menu.sql（从线索创建采购单隐藏路由）
-- ============================================================
-- MENU_DIR   = 870250000000000010  采购线索
-- LIST_MENU  = 870250000000000021  线索订单
-- CREATE_MENU= 870250000000000031  新建线索订单（可隐藏，仅路由用）
-- FROM_CLUE  = 870250000000000041  从线索创建采购单（可隐藏）
-- LIST_FORM  = 870250000000000020
-- CREATE_FORM= 870250000000000030
-- ============================================================

-- 0) 目录：采购线索
INSERT INTO base_module (
  f_id, f_parent_id, f_type, f_full_name, f_en_code, f_category,
  f_url_address, f_page_address, f_icon, f_link_target,
  f_is_button_authorize, f_is_column_authorize, f_is_data_authorize, f_is_form_authorize,
  f_module_id, f_system_id, f_property_json, f_description,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id, f_no_show
)
SELECT
  '870250000000000010', '-1', 1, '采购线索', 'kcg.clue', 'Web',
  '', '', 'icon-ym icon-ym-generator-fold', '_self',
  0, 0, 0, 0,
  '870110000000000001', '870110000000000001', '{}', 'KCG采购线索',
  1, 12, NOW(), '349057407209541', '0', 0
FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module WHERE f_id = '870250000000000010' OR f_en_code = 'kcg.clue');

UPDATE base_module SET
  f_full_name='采购线索', f_type=1, f_parent_id='-1',
  f_enabled_mark=1, f_no_show=0, f_system_id='870110000000000001', f_last_modify_time=NOW()
WHERE f_id='870250000000000010' OR f_en_code='kcg.clue';

-- 1) 表单：线索订单列表
INSERT INTO base_visual_dev (
  f_id, f_full_name, f_en_code, f_type, f_web_type,
  f_web_address, f_app_address, f_interface_url, f_url_address, f_app_url_address,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id
)
SELECT
  '870250000000000020', '线索订单', 'kcgClueOrderList', 1, 2,
  'kcg/clueOrder/index', '/pages/kcg/clueOrder/index',
  '/api/example/KcgPurchase', 'kcg/clueOrder/index', '/pages/kcg/clueOrder/index',
  1, 1, NOW(), '349057407209541', '0'
FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_visual_dev WHERE f_id = '870250000000000020');

UPDATE base_visual_dev SET
  f_full_name='线索订单', f_web_address='kcg/clueOrder/index', f_url_address='kcg/clueOrder/index',
  f_interface_url='/api/example/KcgPurchase', f_last_modify_time=NOW()
WHERE f_id='870250000000000020';

-- 2) 表单：新建线索订单
INSERT INTO base_visual_dev (
  f_id, f_full_name, f_en_code, f_type, f_web_type,
  f_web_address, f_app_address, f_interface_url, f_url_address, f_app_url_address,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id
)
SELECT
  '870250000000000030', '新建线索订单', 'kcgClueOrderCreate', 1, 2,
  'kcg/clueOrder/create', '/pages/kcg/clueOrder/create',
  '/api/example/KcgPurchase', 'kcg/clueOrder/create', '/pages/kcg/clueOrder/create',
  1, 2, NOW(), '349057407209541', '0'
FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_visual_dev WHERE f_id = '870250000000000030');

UPDATE base_visual_dev SET
  f_full_name='新建线索订单', f_web_address='kcg/clueOrder/create', f_url_address='kcg/clueOrder/create',
  f_interface_url='/api/example/KcgPurchase', f_last_modify_time=NOW()
WHERE f_id='870250000000000030';

-- 3) 菜单：线索订单列表
INSERT INTO base_module (
  f_id, f_parent_id, f_type, f_full_name, f_en_code, f_category,
  f_url_address, f_page_address, f_icon, f_link_target,
  f_is_button_authorize, f_is_column_authorize, f_is_data_authorize, f_is_form_authorize,
  f_module_id, f_system_id, f_property_json, f_description,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id, f_no_show
)
SELECT
  '870250000000000021', '870250000000000010', 2, '线索订单', 'kcgClueOrder', 'Web',
  'kcg/clueOrder/index', 'kcg/clueOrder/index', 'icon-ym icon-ym-generator-order', '_self',
  1, 1, 1, 1,
  '', '870110000000000001',
  '{}',
  'KCG线索订单列表', 1, 20, NOW(), '349057407209541', '0', 0
FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module WHERE f_id = '870250000000000021' OR f_en_code = 'kcgClueOrder');

UPDATE base_module SET
  f_type=2, f_full_name='线索订单',
  f_url_address='kcg/clueOrder/index', f_page_address='kcg/clueOrder/index',
  f_module_id='', f_property_json='{}',
  f_parent_id='870250000000000010', f_enabled_mark=1, f_no_show=0, f_sort_code=20,
  f_last_modify_time=NOW()
WHERE f_id='870250000000000021' OR f_en_code='kcgClueOrder';

-- 5) 采购单也挂到「采购线索」下（与 move_clue_and_po_under_clue_dir.sql 一致）
UPDATE base_module SET
  f_type=2, f_full_name='采购单',
  f_url_address='kcg/purchaseCenter/index', f_page_address='kcg/purchaseCenter/index',
  f_module_id='', f_property_json='{}',
  f_parent_id='870250000000000010', f_enabled_mark=1, f_no_show=0, f_sort_code=30,
  f_last_modify_time=NOW()
WHERE f_id='870140000000000021' OR f_en_code='kcgPurchasea51c2';

-- 4) 菜单：新建线索订单（隐藏入口，供跳转；纯自定义页，避免走零代码）
INSERT INTO base_module (
  f_id, f_parent_id, f_type, f_full_name, f_en_code, f_category,
  f_url_address, f_page_address, f_icon, f_link_target,
  f_is_button_authorize, f_is_column_authorize, f_is_data_authorize, f_is_form_authorize,
  f_module_id, f_system_id, f_property_json, f_description,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id, f_no_show
)
SELECT
  '870250000000000031', '870250000000000010', 2, '新建线索订单', 'kcgClueOrderCreate', 'Web',
  'kcg/clueOrder/create', 'kcg/clueOrder/create', 'icon-ym icon-ym-btn-add', '_self',
  0, 0, 0, 0,
  '', '870110000000000001',
  '{}',
  'KCG新建线索订单', 1, 21, NOW(), '349057407209541', '0', 1
FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module WHERE f_id = '870250000000000031' OR f_en_code = 'kcgClueOrderCreate');

UPDATE base_module SET
  f_type=2,
  f_url_address='kcg/clueOrder/create', f_page_address='kcg/clueOrder/create',
  f_module_id='', f_property_json='{}',
  f_parent_id='870250000000000010', f_enabled_mark=1, f_no_show=1, f_last_modify_time=NOW()
WHERE f_id='870250000000000031' OR f_en_code='kcgClueOrderCreate';
