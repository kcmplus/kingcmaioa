-- ============================================================
-- 财务对账菜单：销售发票 / Credit Memo / 客户结算单
-- 库：kingcmaioa_v7
-- APP_ID = 870110000000000001
-- ============================================================

USE `kingcmaioa_v7`;

INSERT INTO base_module (
  f_id, f_parent_id, f_type, f_full_name, f_en_code, f_category,
  f_url_address, f_page_address, f_icon, f_link_target,
  f_is_button_authorize, f_is_column_authorize, f_is_data_authorize, f_is_form_authorize,
  f_module_id, f_system_id, f_property_json, f_description,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id, f_no_show
)
SELECT
  '870280000000000010', '-1', 1, '财务对账', 'kcg.finance', 'Web',
  '', '', 'icon-ym icon-ym-generator-finance', '_self',
  0,0,0,0, '870110000000000001', '870110000000000001', '{}', 'KCG财务对账',
  1, 45, NOW(), '349057407209541', '0', 0
FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module WHERE f_id='870280000000000010' OR f_en_code='kcg.finance');

UPDATE base_module SET f_full_name='财务对账', f_enabled_mark=1, f_no_show=0, f_sort_code=45
WHERE f_id='870280000000000010';

INSERT INTO base_module (
  f_id, f_parent_id, f_type, f_full_name, f_en_code, f_category,
  f_url_address, f_page_address, f_icon, f_link_target,
  f_is_button_authorize, f_is_column_authorize, f_is_data_authorize, f_is_form_authorize,
  f_module_id, f_system_id, f_property_json, f_description,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id, f_no_show
)
SELECT
  '870280000000000021', '870280000000000010', 2, '销售发票', 'kcgSalesInvoice', 'Web',
  'kcg/finance/invoice/index', 'kcg/finance/invoice/index', 'icon-ym icon-ym-generator-order', '_self',
  1,1,1,1, '', '870110000000000001', '{}', '销售发票总表',
  1, 10, NOW(), '349057407209541', '0', 0
FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module WHERE f_id='870280000000000021' OR f_en_code='kcgSalesInvoice');

UPDATE base_module SET
  f_full_name='销售发票', f_url_address='kcg/finance/invoice/index', f_page_address='kcg/finance/invoice/index',
  f_parent_id='870280000000000010', f_enabled_mark=1, f_no_show=0, f_sort_code=10
WHERE f_id='870280000000000021';

INSERT INTO base_module (
  f_id, f_parent_id, f_type, f_full_name, f_en_code, f_category,
  f_url_address, f_page_address, f_icon, f_link_target,
  f_is_button_authorize, f_is_column_authorize, f_is_data_authorize, f_is_form_authorize,
  f_module_id, f_system_id, f_property_json, f_description,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id, f_no_show
)
SELECT
  '870280000000000022', '870280000000000010', 2, 'Credit Memo', 'kcgCreditMemo', 'Web',
  'kcg/finance/creditMemo/index', 'kcg/finance/creditMemo/index', 'icon-ym icon-ym-generator-revert', '_self',
  1,1,1,1, '', '870110000000000001', '{}', 'Credit Memo总表',
  1, 20, NOW(), '349057407209541', '0', 0
FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module WHERE f_id='870280000000000022' OR f_en_code='kcgCreditMemo');

UPDATE base_module SET
  f_full_name='Credit Memo', f_url_address='kcg/finance/creditMemo/index', f_page_address='kcg/finance/creditMemo/index',
  f_parent_id='870280000000000010', f_enabled_mark=1, f_no_show=0, f_sort_code=20
WHERE f_id='870280000000000022';

INSERT INTO base_module (
  f_id, f_parent_id, f_type, f_full_name, f_en_code, f_category,
  f_url_address, f_page_address, f_icon, f_link_target,
  f_is_button_authorize, f_is_column_authorize, f_is_data_authorize, f_is_form_authorize,
  f_module_id, f_system_id, f_property_json, f_description,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id, f_no_show
)
SELECT
  '870280000000000023', '870280000000000010', 2, '客户结算单', 'kcgSettlement', 'Web',
  'kcg/finance/statement/index', 'kcg/finance/statement/index', 'icon-ym icon-ym-generator-jobs', '_self',
  1,1,1,1, '', '870110000000000001', '{}', '客户结算单总表',
  1, 30, NOW(), '349057407209541', '0', 0
FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module WHERE f_id='870280000000000023' OR f_en_code='kcgSettlement');

UPDATE base_module SET
  f_full_name='客户结算单', f_url_address='kcg/finance/statement/index', f_page_address='kcg/finance/statement/index',
  f_parent_id='870280000000000010', f_enabled_mark=1, f_no_show=0, f_sort_code=30
WHERE f_id='870280000000000023';

INSERT INTO base_authorize (
  f_id, f_item_type, f_item_id, f_object_type, f_object_id,
  f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id
)
SELECT t.f_id, 'module', t.mid, 'role', t.rid, 0, NOW(), '349057407209541', '0'
FROM (
  SELECT '870280000902000011' AS f_id, '870280000000000010' AS mid, '666911261245571844' AS rid UNION ALL
  SELECT '870280000902000012', '870280000000000010', '666911261245571845' UNION ALL
  SELECT '870280000902000013', '870280000000000010', '666911261245571846' UNION ALL
  SELECT '870280000902000014', '870280000000000010', '709763803566315205' UNION ALL
  SELECT '870280000902000015', '870280000000000010', '709763847572952773' UNION ALL
  SELECT '870280000902000016', '870280000000000010', '96240625-934F-490B-8AA6-0BC775B18468' UNION ALL
  SELECT '870280000902000021', '870280000000000021', '666911261245571844' UNION ALL
  SELECT '870280000902000022', '870280000000000021', '666911261245571845' UNION ALL
  SELECT '870280000902000023', '870280000000000021', '666911261245571846' UNION ALL
  SELECT '870280000902000024', '870280000000000021', '709763803566315205' UNION ALL
  SELECT '870280000902000025', '870280000000000021', '709763847572952773' UNION ALL
  SELECT '870280000902000026', '870280000000000021', '96240625-934F-490B-8AA6-0BC775B18468' UNION ALL
  SELECT '870280000902000031', '870280000000000022', '666911261245571844' UNION ALL
  SELECT '870280000902000032', '870280000000000022', '666911261245571845' UNION ALL
  SELECT '870280000902000033', '870280000000000022', '666911261245571846' UNION ALL
  SELECT '870280000902000034', '870280000000000022', '709763803566315205' UNION ALL
  SELECT '870280000902000035', '870280000000000022', '709763847572952773' UNION ALL
  SELECT '870280000902000036', '870280000000000022', '96240625-934F-490B-8AA6-0BC775B18468' UNION ALL
  SELECT '870280000902000041', '870280000000000023', '666911261245571844' UNION ALL
  SELECT '870280000902000042', '870280000000000023', '666911261245571845' UNION ALL
  SELECT '870280000902000043', '870280000000000023', '666911261245571846' UNION ALL
  SELECT '870280000902000044', '870280000000000023', '709763803566315205' UNION ALL
  SELECT '870280000902000045', '870280000000000023', '709763847572952773' UNION ALL
  SELECT '870280000902000046', '870280000000000023', '96240625-934F-490B-8AA6-0BC775B18468'
) t
WHERE NOT EXISTS (
  SELECT 1 FROM base_authorize a
  WHERE a.f_item_type='module' AND a.f_item_id=t.mid AND a.f_object_type='role' AND a.f_object_id=t.rid
);

SELECT f_id, f_full_name, f_en_code, f_url_address, f_parent_id, f_enabled_mark
FROM base_module
WHERE f_id LIKE '870280%' OR f_en_code IN ('kcg.finance','kcgSalesInvoice','kcgCreditMemo','kcgSettlement');
