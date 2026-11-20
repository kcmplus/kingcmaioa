-- ============================================================
-- 恢复「基础数据」菜单（挂到主数据/供应链目录下）
-- 原因：原 MENU_ID 870130000000000021 被「客户档案」占用
-- 新 MENU_ID = 870130000000000025
-- 父目录    = 870110000000000020 (kcg.master)
-- 页面      = kcg/baseData/index
-- ============================================================

-- 1) 插入/刷新基础数据菜单
INSERT INTO base_module (
  f_id, f_parent_id, f_type, f_full_name, f_en_code, f_category,
  f_url_address, f_page_address, f_icon, f_link_target,
  f_is_button_authorize, f_is_column_authorize, f_is_data_authorize, f_is_form_authorize,
  f_module_id, f_system_id, f_property_json, f_description,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id, f_no_show
)
SELECT
  '870130000000000025',
  '870110000000000020',
  11,
  '基础数据',
  'kcgBaseDataa51c2',
  'Web',
  'kcg/baseData/index',
  'kcg/baseData/index',
  'icon-ym icon-ym-generator-dictionary',
  '_self',
  1, 1, 1, 1,
  '870110000000000001',
  '870110000000000001',
  '{"iconBackgroundColor":"","isTree":0,"moduleId":"870110000000000001","webType":2}',
  'KCG基础数据-表单回传(Vuexy)',
  1,
  3,
  NOW(),
  '349057407209541',
  '0',
  0
FROM DUAL
WHERE NOT EXISTS (
  SELECT 1 FROM base_module
  WHERE f_id = '870130000000000025' OR f_en_code = 'kcgBaseDataa51c2'
);

UPDATE base_module
SET
  f_parent_id      = '870110000000000020',
  f_type           = 11,
  f_full_name      = '基础数据',
  f_en_code        = 'kcgBaseDataa51c2',
  f_url_address    = 'kcg/baseData/index',
  f_page_address   = 'kcg/baseData/index',
  f_icon           = 'icon-ym icon-ym-generator-dictionary',
  f_system_id      = '870110000000000001',
  f_module_id      = '870110000000000001',
  f_property_json  = '{"iconBackgroundColor":"","isTree":0,"moduleId":"870110000000000001","webType":2}',
  f_enabled_mark   = 1,
  f_no_show        = 0,
  f_sort_code      = 3,
  f_description    = 'KCG基础数据-表单回传(Vuexy)',
  f_last_modify_time = NOW(),
  f_last_modify_user_id = '349057407209541'
WHERE f_id = '870130000000000025'
   OR f_en_code = 'kcgBaseDataa51c2';

-- 2) 修正被误改的客户档案菜单（保留在门店管理下，勿再占用基础数据编码）
UPDATE base_module
SET
  f_full_name      = '客户档案',
  f_en_code        = 'kcgCustomera51c2',
  f_parent_id      = '870270000000000010',
  f_url_address    = 'kcg/customerCenter/index',
  f_page_address   = 'kcg/customerCenter/index',
  f_enabled_mark   = 1,
  f_no_show        = 0,
  f_sort_code      = 55,
  f_description    = '客户档案（归属门店管理）',
  f_last_modify_time = NOW()
WHERE f_id = '870130000000000021';

-- 3) 授权：给已有「主数据」子菜单授权角色同步「基础数据」
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id)
SELECT
  CONCAT('ba', REPLACE(UUID(), '-', '')),
  'module',
  '870130000000000025',
  a.f_object_type,
  a.f_object_id,
  0,
  NOW(),
  '349057407209541',
  '0'
FROM base_authorize a
WHERE a.f_item_id = '870120000000000021'
  AND a.f_item_type = 'module'
  AND NOT EXISTS (
    SELECT 1 FROM base_authorize x
    WHERE x.f_item_id = '870130000000000025'
      AND x.f_object_type = a.f_object_type
      AND x.f_object_id = a.f_object_id
  );
