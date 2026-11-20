-- ============================================================
-- 将「客户与门店」改名并挂到「门店管理」目录下
-- 库：kingcmaioa_v7
-- MENU_ID     = 870130000000000021  (客户档案；勿与基础数据 870130000000000025 混用)
-- PARENT_DIR  = 870270000000000010  (门店管理)
-- 注意：若误改过基础数据菜单，请执行 business/kcg-product-center/sql/restore_base_data_menu.sql
-- ============================================================

-- 确保门店管理目录存在
INSERT INTO base_module (
  f_id, f_parent_id, f_type, f_full_name, f_en_code, f_category,
  f_url_address, f_page_address, f_icon, f_link_target,
  f_is_button_authorize, f_is_column_authorize, f_is_data_authorize, f_is_form_authorize,
  f_module_id, f_system_id, f_property_json, f_description,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id, f_no_show
)
SELECT
  '870270000000000010', '-1', 1, '门店管理', 'kcg.storeMgmt', 'Web',
  '', '', 'icon-ym icon-ym-generator-fold', '_self',
  0, 0, 0, 0,
  '870110000000000001', '870110000000000001', '{}', 'KCG门店管理',
  1, 40, NOW(), '349057407209541', '0', 0
FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module WHERE f_id = '870270000000000010' OR f_en_code = 'kcg.storeMgmt');

-- 原「客户与门店」挂到「门店管理」下
-- 子菜单与目录不能同名，展示名用「客户档案」（页面仍是 kcg/customerCenter）
UPDATE base_module SET
  f_full_name = '客户档案',
  f_parent_id = '870270000000000010',
  f_system_id = '870110000000000001',
  f_url_address = 'kcg/customerCenter/index',
  f_page_address = 'kcg/customerCenter/index',
  f_enabled_mark = 1,
  f_no_show = 0,
  f_sort_code = 55,
  f_description = '原客户与门店，已归属门店管理',
  f_last_modify_time = NOW()
WHERE f_id = '870130000000000021' OR f_en_code = 'kcgCustomera51c2';

UPDATE base_visual_dev SET
  f_full_name = '客户档案',
  f_last_modify_time = NOW()
WHERE f_id = '870130000000000010';
