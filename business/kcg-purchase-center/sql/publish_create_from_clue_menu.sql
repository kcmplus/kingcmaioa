-- ============================================================
-- 从线索创建采购单（隐藏路由菜单）
-- 库：kingcmaioa_v7
-- 页面：views/kcg/clueOrder/CreateFromClue.vue
-- ============================================================
-- CREATE_FROM_CLUE_MENU = 870250000000000041
-- CREATE_FROM_CLUE_FORM = 870250000000000040
-- ============================================================

INSERT INTO base_visual_dev (
  f_id, f_full_name, f_en_code, f_type, f_web_type,
  f_web_address, f_app_address, f_interface_url, f_url_address, f_app_url_address,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id
)
SELECT
  '870250000000000040', '从线索创建采购单', 'kcgCreateFromClue', 1, 2,
  'kcg/clueOrder/CreateFromClue', '/pages/kcg/clueOrder/CreateFromClue',
  '/api/example/KcgPurchase', 'kcg/clueOrder/CreateFromClue', '/pages/kcg/clueOrder/CreateFromClue',
  1, 3, NOW(), '349057407209541', '0'
FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_visual_dev WHERE f_id = '870250000000000040');

UPDATE base_visual_dev SET
  f_full_name='从线索创建采购单',
  f_web_address='kcg/clueOrder/CreateFromClue',
  f_url_address='kcg/clueOrder/CreateFromClue',
  f_interface_url='/api/example/KcgPurchase',
  f_last_modify_time=NOW()
WHERE f_id='870250000000000040';

INSERT INTO base_module (
  f_id, f_parent_id, f_type, f_full_name, f_en_code, f_category,
  f_url_address, f_page_address, f_icon, f_link_target,
  f_is_button_authorize, f_is_column_authorize, f_is_data_authorize, f_is_form_authorize,
  f_module_id, f_system_id, f_property_json, f_description,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id, f_no_show
)
SELECT
  '870250000000000041', '870250000000000010', 2, '从线索创建采购单', 'kcgCreateFromClue', 'Web',
  'kcg/clueOrder/CreateFromClue', 'kcg/clueOrder/CreateFromClue', 'icon-ym icon-ym-btn-add', '_self',
  0, 0, 0, 0,
  '', '870110000000000001',
  '{}',
  'KCG从线索按供应商拆单创建采购单', 1, 22, NOW(), '349057407209541', '0', 1
FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module WHERE f_id = '870250000000000041' OR f_en_code = 'kcgCreateFromClue');

UPDATE base_module SET
  f_type=2,
  f_url_address='kcg/clueOrder/CreateFromClue',
  f_page_address='kcg/clueOrder/CreateFromClue',
  f_module_id='',
  f_property_json='{}',
  f_parent_id='870250000000000010',
  f_enabled_mark=1,
  f_no_show=1,
  f_last_modify_time=NOW()
WHERE f_id='870250000000000041' OR f_en_code='kcgCreateFromClue';
