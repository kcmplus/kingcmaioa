-- ============================================================
-- 将「线索订单」「采购单」挂到「采购线索」目录下并显示
-- 库：kingcmaioa_v7
-- 页面：
--   kcg/clueOrder/index
--   kcg/purchaseCenter/index
-- ============================================================
-- MENU_DIR        = 870250000000000010  采购线索
-- CLUE_ORDER_MENU = 870250000000000021  线索订单
-- PO_MENU         = 870140000000000021  采购订单（原在采购管理下，迁入采购线索）
-- ============================================================

-- 0) 确保目录「采购线索」存在且可见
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
  f_full_name='采购线索',
  f_type=1,
  f_parent_id='-1',
  f_enabled_mark=1,
  f_no_show=0,
  f_system_id='870110000000000001',
  f_last_modify_time=NOW()
WHERE f_id='870250000000000010' OR f_en_code='kcg.clue';

-- 1) 线索订单：挂到采购线索下，强制显示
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
  '', '870110000000000001', '{}', 'KCG线索订单列表',
  1, 20, NOW(), '349057407209541', '0', 0
FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module WHERE f_id = '870250000000000021' OR f_en_code = 'kcgClueOrder');

UPDATE base_module SET
  f_type=2,
  f_full_name='线索订单',
  f_url_address='kcg/clueOrder/index',
  f_page_address='kcg/clueOrder/index',
  f_module_id='',
  f_property_json='{}',
  f_parent_id='870250000000000010',
  f_system_id='870110000000000001',
  f_enabled_mark=1,
  f_no_show=0,
  f_sort_code=20,
  f_icon='icon-ym icon-ym-generator-order',
  f_last_modify_time=NOW()
WHERE f_id='870250000000000021' OR f_en_code='kcgClueOrder';

-- 2) 采购单：挂到采购线索下，强制显示（保留原菜单ID，避免权限丢失）
INSERT INTO base_module (
  f_id, f_parent_id, f_type, f_full_name, f_en_code, f_category,
  f_url_address, f_page_address, f_icon, f_link_target,
  f_is_button_authorize, f_is_column_authorize, f_is_data_authorize, f_is_form_authorize,
  f_module_id, f_system_id, f_property_json, f_description,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id, f_no_show
)
SELECT
  '870140000000000021', '870250000000000010', 2, '采购单', 'kcgPurchasea51c2', 'Web',
  'kcg/purchaseCenter/index', 'kcg/purchaseCenter/index', 'icon-ym icon-ym-generator-goods', '_self',
  1, 1, 1, 1,
  '', '870110000000000001', '{}', 'KCG采购单-自定义Vue页面',
  1, 30, NOW(), '349057407209541', '0', 0
FROM DUAL
WHERE NOT EXISTS (
  SELECT 1 FROM base_module
  WHERE f_id = '870140000000000021' OR f_en_code = 'kcgPurchasea51c2'
);

UPDATE base_module SET
  f_type=2,
  f_full_name='采购单',
  f_url_address='kcg/purchaseCenter/index',
  f_page_address='kcg/purchaseCenter/index',
  f_module_id='',
  f_property_json='{}',
  f_parent_id='870250000000000010',
  f_system_id='870110000000000001',
  f_enabled_mark=1,
  f_no_show=0,
  f_sort_code=30,
  f_icon='icon-ym icon-ym-generator-goods',
  f_description='KCG采购单-自定义Vue页面',
  f_last_modify_time=NOW()
WHERE f_id='870140000000000021'
   OR f_en_code='kcgPurchasea51c2'
   OR (f_url_address LIKE '%purchaseCenter/index%' AND f_system_id='870110000000000001');

-- 3) 隐藏入口仍挂在采购线索下（不在侧栏显示）
UPDATE base_module SET
  f_parent_id='870250000000000010', f_enabled_mark=1, f_no_show=1, f_last_modify_time=NOW()
WHERE f_id IN ('870250000000000031', '870250000000000041')
   OR f_en_code IN ('kcgClueOrderCreate', 'kcgCreateFromClue');

-- 4) 核对结果
SELECT f_id, f_parent_id, f_full_name, f_url_address, f_enabled_mark, f_no_show, f_sort_code
FROM base_module
WHERE f_id IN (
  '870250000000000010',
  '870250000000000021',
  '870140000000000021',
  '870250000000000031',
  '870250000000000041'
)
OR f_parent_id = '870250000000000010'
ORDER BY f_sort_code, f_id;
