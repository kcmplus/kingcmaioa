-- ============================================================
-- 开户申请详情 / 信用申请详情 隐藏菜单（幂等）
-- 说明：列表「详情」跳转依赖前端静态路由；DB 节点用于授权与菜单管理对照。
-- 执行库：kingcmaioa_v7
-- ============================================================

-- 开户申请详情
INSERT INTO base_module (
  f_id, f_parent_id, f_type, f_full_name, f_en_code, f_category,
  f_url_address, f_page_address, f_icon, f_link_target,
  f_is_button_authorize, f_is_column_authorize, f_is_data_authorize, f_is_form_authorize,
  f_module_id, f_system_id, f_property_json, f_description,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id, f_no_show
)
SELECT
  '870270000000000054', '870270000000000010', 2, '开户申请详情', 'kcgStoreOnboardDetail', 'Web',
  'kcg/storeMgmt/onboard/detail', 'kcg/storeMgmt/onboard/detail', 'icon-ym icon-ym-generator-todolist', '_self',
  0, 0, 0, 0, '870110000000000001', '870110000000000001',
  '{"iconBackgroundColor":"","isTree":0,"moduleId":"870110000000000001","webType":2}',
  '开户申请详情', 1, 83, NOW(), '349057407209541', '0', 1
FROM DUAL WHERE NOT EXISTS (
  SELECT 1 FROM base_module WHERE f_id='870270000000000054' OR f_en_code='kcgStoreOnboardDetail'
);

-- 信用申请详情
INSERT INTO base_module (
  f_id, f_parent_id, f_type, f_full_name, f_en_code, f_category,
  f_url_address, f_page_address, f_icon, f_link_target,
  f_is_button_authorize, f_is_column_authorize, f_is_data_authorize, f_is_form_authorize,
  f_module_id, f_system_id, f_property_json, f_description,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id, f_no_show
)
SELECT
  '870270000000000064', '870270000000000010', 2, '信用申请详情', 'kcgStoreCreditDetail', 'Web',
  'kcg/storeMgmt/credit/detail', 'kcg/storeMgmt/credit/detail', 'icon-ym icon-ym-generator-card', '_self',
  0, 0, 0, 0, '870110000000000001', '870110000000000001',
  '{"iconBackgroundColor":"","isTree":0,"moduleId":"870110000000000001","webType":2}',
  '信用申请详情', 1, 93, NOW(), '349057407209541', '0', 1
FROM DUAL WHERE NOT EXISTS (
  SELECT 1 FROM base_module WHERE f_id='870270000000000064' OR f_en_code='kcgStoreCreditDetail'
);

-- 授权给常见角色（与 publish_store_mgmt_menu 一致）
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id)
SELECT t.f_id, 'module', t.mid, 'role', t.rid, 0, NOW(), '349057407209541', '0'
FROM (
  SELECT '870270000901000054' AS f_id, '870270000000000054' AS mid, '666911261245571844' AS rid UNION ALL
  SELECT '870270000901000055', '870270000000000054', '666911261245571845' UNION ALL
  SELECT '870270000901000056', '870270000000000054', '666911261245571846' UNION ALL
  SELECT '870270000901000057', '870270000000000054', '709763803566315205' UNION ALL
  SELECT '870270000901000058', '870270000000000054', '709763847572952773' UNION ALL
  SELECT '870270000901000064', '870270000000000064', '666911261245571844' UNION ALL
  SELECT '870270000901000065', '870270000000000064', '666911261245571845' UNION ALL
  SELECT '870270000901000066', '870270000000000064', '666911261245571846' UNION ALL
  SELECT '870270000901000067', '870270000000000064', '709763803566315205' UNION ALL
  SELECT '870270000901000068', '870270000000000064', '709763847572952773'
) t
WHERE NOT EXISTS (SELECT 1 FROM base_authorize WHERE f_id = t.f_id);

SELECT f_id, f_full_name, f_en_code, f_url_address, f_no_show
FROM base_module
WHERE f_en_code IN ('kcgStoreOnboardDetail', 'kcgStoreCreditDetail');
