-- ============================================================
-- 门店管理菜单发布（目录 + 业务页 + 占位交易页）
-- 库：kingcmaioa_v7
-- APP_ID = 870110000000000001 (kcgSupply)
-- MENU_DIR = 870270000000000010 门店管理
-- ============================================================

-- 0) 目录：门店管理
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

UPDATE base_module SET
  f_full_name='门店管理', f_parent_id='-1', f_enabled_mark=1, f_sort_code=40, f_last_modify_time=NOW()
WHERE f_id='870270000000000010';

-- 辅助：插入自定义页面菜单（幂等）
-- 门店进货单
INSERT INTO base_module (
  f_id, f_parent_id, f_type, f_full_name, f_en_code, f_category,
  f_url_address, f_page_address, f_icon, f_link_target,
  f_is_button_authorize, f_is_column_authorize, f_is_data_authorize, f_is_form_authorize,
  f_module_id, f_system_id, f_property_json, f_description,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id, f_no_show
)
SELECT
  '870270000000000021', '870270000000000010', 2, '门店进货单', 'kcgStorePo', 'Web',
  'kcg/storeMgmt/placeholder/storePo', 'kcg/storeMgmt/placeholder/storePo', 'icon-ym icon-ym-generator-order', '_self',
  1, 1, 1, 1, '870110000000000001', '870110000000000001',
  '{"iconBackgroundColor":"","isTree":0,"moduleId":"870110000000000001","webType":2}',
  '门店进货单', 1, 10, NOW(), '349057407209541', '0', 0
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM base_module WHERE f_id='870270000000000021' OR f_en_code='kcgStorePo');

-- 门店订单
INSERT INTO base_module (
  f_id, f_parent_id, f_type, f_full_name, f_en_code, f_category,
  f_url_address, f_page_address, f_icon, f_link_target,
  f_is_button_authorize, f_is_column_authorize, f_is_data_authorize, f_is_form_authorize,
  f_module_id, f_system_id, f_property_json, f_description,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id, f_no_show
)
SELECT
  '870270000000000022', '870270000000000010', 2, '门店订单', 'kcgStoreOrder', 'Web',
  'kcg/storeMgmt/placeholder/storeOrder', 'kcg/storeMgmt/placeholder/storeOrder', 'icon-ym icon-ym-generator-order', '_self',
  1, 1, 1, 1, '870110000000000001', '870110000000000001',
  '{"iconBackgroundColor":"","isTree":0,"moduleId":"870110000000000001","webType":2}',
  '门店订单', 1, 20, NOW(), '349057407209541', '0', 0
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM base_module WHERE f_id='870270000000000022' OR f_en_code='kcgStoreOrder');

-- 销售出库
INSERT INTO base_module (
  f_id, f_parent_id, f_type, f_full_name, f_en_code, f_category,
  f_url_address, f_page_address, f_icon, f_link_target,
  f_is_button_authorize, f_is_column_authorize, f_is_data_authorize, f_is_form_authorize,
  f_module_id, f_system_id, f_property_json, f_description,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id, f_no_show
)
SELECT
  '870270000000000023', '870270000000000010', 2, '销售出库', 'kcgStoreSalesOut', 'Web',
  'kcg/storeMgmt/placeholder/salesOut', 'kcg/storeMgmt/placeholder/salesOut', 'icon-ym icon-ym-generator-jobs', '_self',
  1, 1, 1, 1, '870110000000000001', '870110000000000001',
  '{"iconBackgroundColor":"","isTree":0,"moduleId":"870110000000000001","webType":2}',
  '销售出库', 1, 30, NOW(), '349057407209541', '0', 0
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM base_module WHERE f_id='870270000000000023' OR f_en_code='kcgStoreSalesOut');

-- 送货单
INSERT INTO base_module (
  f_id, f_parent_id, f_type, f_full_name, f_en_code, f_category,
  f_url_address, f_page_address, f_icon, f_link_target,
  f_is_button_authorize, f_is_column_authorize, f_is_data_authorize, f_is_form_authorize,
  f_module_id, f_system_id, f_property_json, f_description,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id, f_no_show
)
SELECT
  '870270000000000024', '870270000000000010', 2, '送货单', 'kcgStoreDelivery', 'Web',
  'kcg/storeMgmt/placeholder/delivery', 'kcg/storeMgmt/placeholder/delivery', 'icon-ym icon-ym-generator-nature', '_self',
  1, 1, 1, 1, '870110000000000001', '870110000000000001',
  '{"iconBackgroundColor":"","isTree":0,"moduleId":"870110000000000001","webType":2}',
  '送货单', 1, 40, NOW(), '349057407209541', '0', 0
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM base_module WHERE f_id='870270000000000024' OR f_en_code='kcgStoreDelivery');

-- 门店退货
INSERT INTO base_module (
  f_id, f_parent_id, f_type, f_full_name, f_en_code, f_category,
  f_url_address, f_page_address, f_icon, f_link_target,
  f_is_button_authorize, f_is_column_authorize, f_is_data_authorize, f_is_form_authorize,
  f_module_id, f_system_id, f_property_json, f_description,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id, f_no_show
)
SELECT
  '870270000000000025', '870270000000000010', 2, '门店退货', 'kcgStoreReturn', 'Web',
  'kcg/storeMgmt/placeholder/storeReturn', 'kcg/storeMgmt/placeholder/storeReturn', 'icon-ym icon-ym-generator-revert', '_self',
  1, 1, 1, 1, '870110000000000001', '870110000000000001',
  '{"iconBackgroundColor":"","isTree":0,"moduleId":"870110000000000001","webType":2}',
  '门店退货', 1, 50, NOW(), '349057407209541', '0', 0
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM base_module WHERE f_id='870270000000000025' OR f_en_code='kcgStoreReturn');

-- 客户公司总表
INSERT INTO base_module (
  f_id, f_parent_id, f_type, f_full_name, f_en_code, f_category,
  f_url_address, f_page_address, f_icon, f_link_target,
  f_is_button_authorize, f_is_column_authorize, f_is_data_authorize, f_is_form_authorize,
  f_module_id, f_system_id, f_property_json, f_description,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id, f_no_show
)
SELECT
  '870270000000000031', '870270000000000010', 2, '客户公司总表', 'kcgStoreCompany', 'Web',
  'kcg/storeMgmt/company/index', 'kcg/storeMgmt/company/index', 'icon-ym icon-ym-generator-company', '_self',
  1, 1, 1, 1, '870110000000000001', '870110000000000001',
  '{"iconBackgroundColor":"","isTree":0,"moduleId":"870110000000000001","webType":2}',
  '客户公司总表', 1, 60, NOW(), '349057407209541', '0', 0
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM base_module WHERE f_id='870270000000000031' OR f_en_code='kcgStoreCompany');

UPDATE base_module SET
  f_full_name='客户公司总表', f_url_address='kcg/storeMgmt/company/index', f_page_address='kcg/storeMgmt/company/index',
  f_parent_id='870270000000000010', f_enabled_mark=1, f_last_modify_time=NOW()
WHERE f_id='870270000000000031';

-- 门店档案
INSERT INTO base_module (
  f_id, f_parent_id, f_type, f_full_name, f_en_code, f_category,
  f_url_address, f_page_address, f_icon, f_link_target,
  f_is_button_authorize, f_is_column_authorize, f_is_data_authorize, f_is_form_authorize,
  f_module_id, f_system_id, f_property_json, f_description,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id, f_no_show
)
SELECT
  '870270000000000041', '870270000000000010', 2, '门店档案', 'kcgStoreProfile', 'Web',
  'kcg/storeMgmt/store/index', 'kcg/storeMgmt/store/index', 'icon-ym icon-ym-generator-form', '_self',
  1, 1, 1, 1, '870110000000000001', '870110000000000001',
  '{"iconBackgroundColor":"","isTree":0,"moduleId":"870110000000000001","webType":2}',
  '门店档案', 1, 70, NOW(), '349057407209541', '0', 0
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM base_module WHERE f_id='870270000000000041' OR f_en_code='kcgStoreProfile');

UPDATE base_module SET
  f_full_name='门店档案', f_url_address='kcg/storeMgmt/store/index', f_page_address='kcg/storeMgmt/store/index',
  f_parent_id='870270000000000010', f_enabled_mark=1, f_last_modify_time=NOW()
WHERE f_id='870270000000000041';

-- 开户申请
INSERT INTO base_module (
  f_id, f_parent_id, f_type, f_full_name, f_en_code, f_category,
  f_url_address, f_page_address, f_icon, f_link_target,
  f_is_button_authorize, f_is_column_authorize, f_is_data_authorize, f_is_form_authorize,
  f_module_id, f_system_id, f_property_json, f_description,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id, f_no_show
)
SELECT
  '870270000000000051', '870270000000000010', 2, '开户申请', 'kcgStoreOnboard', 'Web',
  'kcg/storeMgmt/onboard/index', 'kcg/storeMgmt/onboard/index', 'icon-ym icon-ym-generator-todolist', '_self',
  1, 1, 1, 1, '870110000000000001', '870110000000000001',
  '{"iconBackgroundColor":"","isTree":0,"moduleId":"870110000000000001","webType":2}',
  '开户申请', 1, 80, NOW(), '349057407209541', '0', 0
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM base_module WHERE f_id='870270000000000051' OR f_en_code='kcgStoreOnboard');

UPDATE base_module SET
  f_full_name='开户申请', f_url_address='kcg/storeMgmt/onboard/index', f_page_address='kcg/storeMgmt/onboard/index',
  f_parent_id='870270000000000010', f_enabled_mark=1, f_last_modify_time=NOW()
WHERE f_id='870270000000000051';

-- 信用申请
INSERT INTO base_module (
  f_id, f_parent_id, f_type, f_full_name, f_en_code, f_category,
  f_url_address, f_page_address, f_icon, f_link_target,
  f_is_button_authorize, f_is_column_authorize, f_is_data_authorize, f_is_form_authorize,
  f_module_id, f_system_id, f_property_json, f_description,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id, f_no_show
)
SELECT
  '870270000000000061', '870270000000000010', 2, '信用申请', 'kcgStoreCredit', 'Web',
  'kcg/storeMgmt/credit/index', 'kcg/storeMgmt/credit/index', 'icon-ym icon-ym-generator-card', '_self',
  1, 1, 1, 1, '870110000000000001', '870110000000000001',
  '{"iconBackgroundColor":"","isTree":0,"moduleId":"870110000000000001","webType":2}',
  '信用申请', 1, 90, NOW(), '349057407209541', '0', 0
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM base_module WHERE f_id='870270000000000061' OR f_en_code='kcgStoreCredit');

UPDATE base_module SET
  f_full_name='信用申请', f_url_address='kcg/storeMgmt/credit/index', f_page_address='kcg/storeMgmt/credit/index',
  f_parent_id='870270000000000010', f_enabled_mark=1, f_last_modify_time=NOW()
WHERE f_id='870270000000000061';

-- 隐藏页：门店详情 / 新建门店 / 开户表单 / 开户审核 / 信用表单 / 授信审核
INSERT INTO base_module (
  f_id, f_parent_id, f_type, f_full_name, f_en_code, f_category,
  f_url_address, f_page_address, f_icon, f_link_target,
  f_is_button_authorize, f_is_column_authorize, f_is_data_authorize, f_is_form_authorize,
  f_module_id, f_system_id, f_property_json, f_description,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id, f_no_show
)
SELECT
  '870270000000000042', '870270000000000010', 2, '门店档案详情', 'kcgStoreProfileDetail', 'Web',
  'kcg/storeMgmt/store/detail', 'kcg/storeMgmt/store/detail', 'icon-ym icon-ym-generator-form', '_self',
  0, 0, 0, 0, '870110000000000001', '870110000000000001',
  '{"iconBackgroundColor":"","isTree":0,"moduleId":"870110000000000001","webType":2}',
  '门店档案详情', 1, 71, NOW(), '349057407209541', '0', 1
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM base_module WHERE f_id='870270000000000042' OR f_en_code='kcgStoreProfileDetail');

INSERT INTO base_module (
  f_id, f_parent_id, f_type, f_full_name, f_en_code, f_category,
  f_url_address, f_page_address, f_icon, f_link_target,
  f_is_button_authorize, f_is_column_authorize, f_is_data_authorize, f_is_form_authorize,
  f_module_id, f_system_id, f_property_json, f_description,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id, f_no_show
)
SELECT
  '870270000000000043', '870270000000000010', 2, '新增门店', 'kcgStoreProfileCreate', 'Web',
  'kcg/storeMgmt/store/form', 'kcg/storeMgmt/store/form', 'icon-ym icon-ym-btn-add', '_self',
  0, 0, 0, 0, '870110000000000001', '870110000000000001',
  '{"iconBackgroundColor":"","isTree":0,"moduleId":"870110000000000001","webType":2}',
  '新增门店', 1, 72, NOW(), '349057407209541', '0', 1
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM base_module WHERE f_id='870270000000000043' OR f_en_code='kcgStoreProfileCreate');

INSERT INTO base_module (
  f_id, f_parent_id, f_type, f_full_name, f_en_code, f_category,
  f_url_address, f_page_address, f_icon, f_link_target,
  f_is_button_authorize, f_is_column_authorize, f_is_data_authorize, f_is_form_authorize,
  f_module_id, f_system_id, f_property_json, f_description,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id, f_no_show
)
SELECT
  '870270000000000052', '870270000000000010', 2, '开户申请表单', 'kcgStoreOnboardForm', 'Web',
  'kcg/storeMgmt/onboard/form', 'kcg/storeMgmt/onboard/form', 'icon-ym icon-ym-generator-todolist', '_self',
  0, 0, 0, 0, '870110000000000001', '870110000000000001',
  '{"iconBackgroundColor":"","isTree":0,"moduleId":"870110000000000001","webType":2}',
  '开户申请表单', 1, 81, NOW(), '349057407209541', '0', 1
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM base_module WHERE f_id='870270000000000052' OR f_en_code='kcgStoreOnboardForm');

INSERT INTO base_module (
  f_id, f_parent_id, f_type, f_full_name, f_en_code, f_category,
  f_url_address, f_page_address, f_icon, f_link_target,
  f_is_button_authorize, f_is_column_authorize, f_is_data_authorize, f_is_form_authorize,
  f_module_id, f_system_id, f_property_json, f_description,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id, f_no_show
)
SELECT
  '870270000000000053', '870270000000000010', 2, '开户审核', 'kcgStoreOnboardAudit', 'Web',
  'kcg/storeMgmt/onboard/audit', 'kcg/storeMgmt/onboard/audit', 'icon-ym icon-ym-generator-todolist', '_self',
  0, 0, 0, 0, '870110000000000001', '870110000000000001',
  '{"iconBackgroundColor":"","isTree":0,"moduleId":"870110000000000001","webType":2}',
  '开户审核', 1, 82, NOW(), '349057407209541', '0', 1
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM base_module WHERE f_id='870270000000000053' OR f_en_code='kcgStoreOnboardAudit');

INSERT INTO base_module (
  f_id, f_parent_id, f_type, f_full_name, f_en_code, f_category,
  f_url_address, f_page_address, f_icon, f_link_target,
  f_is_button_authorize, f_is_column_authorize, f_is_data_authorize, f_is_form_authorize,
  f_module_id, f_system_id, f_property_json, f_description,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id, f_no_show
)
SELECT
  '870270000000000062', '870270000000000010', 2, '信用申请表单', 'kcgStoreCreditForm', 'Web',
  'kcg/storeMgmt/credit/form', 'kcg/storeMgmt/credit/form', 'icon-ym icon-ym-generator-card', '_self',
  0, 0, 0, 0, '870110000000000001', '870110000000000001',
  '{"iconBackgroundColor":"","isTree":0,"moduleId":"870110000000000001","webType":2}',
  '信用申请表单', 1, 91, NOW(), '349057407209541', '0', 1
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM base_module WHERE f_id='870270000000000062' OR f_en_code='kcgStoreCreditForm');

INSERT INTO base_module (
  f_id, f_parent_id, f_type, f_full_name, f_en_code, f_category,
  f_url_address, f_page_address, f_icon, f_link_target,
  f_is_button_authorize, f_is_column_authorize, f_is_data_authorize, f_is_form_authorize,
  f_module_id, f_system_id, f_property_json, f_description,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id, f_no_show
)
SELECT
  '870270000000000063', '870270000000000010', 2, '授信审核', 'kcgStoreCreditAudit', 'Web',
  'kcg/storeMgmt/credit/audit', 'kcg/storeMgmt/credit/audit', 'icon-ym icon-ym-generator-card', '_self',
  0, 0, 0, 0, '870110000000000001', '870110000000000001',
  '{"iconBackgroundColor":"","isTree":0,"moduleId":"870110000000000001","webType":2}',
  '授信审核', 1, 92, NOW(), '349057407209541', '0', 1
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM base_module WHERE f_id='870270000000000063' OR f_en_code='kcgStoreCreditAudit');

-- 角色授权（与其他 KCG 菜单一致）
INSERT INTO base_authorize (f_id, f_item_type, f_item_id, f_object_type, f_object_id, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id)
SELECT t.f_id, 'module', t.mid, 'role', t.rid, 0, NOW(), '349057407209541', '0'
FROM (
  SELECT '870270000901000001' AS f_id, '870270000000000010' AS mid, '666911261245571844' AS rid UNION ALL
  SELECT '870270000901000002', '870270000000000010', '666911261245571845' UNION ALL
  SELECT '870270000901000003', '870270000000000010', '666911261245571846' UNION ALL
  SELECT '870270000901000004', '870270000000000010', '709763803566315205' UNION ALL
  SELECT '870270000901000005', '870270000000000010', '709763847572952773' UNION ALL
  SELECT '870270000901000011', '870270000000000031', '666911261245571844' UNION ALL
  SELECT '870270000901000012', '870270000000000031', '666911261245571845' UNION ALL
  SELECT '870270000901000013', '870270000000000031', '666911261245571846' UNION ALL
  SELECT '870270000901000014', '870270000000000031', '709763803566315205' UNION ALL
  SELECT '870270000901000015', '870270000000000031', '709763847572952773' UNION ALL
  SELECT '870270000901000021', '870270000000000041', '666911261245571844' UNION ALL
  SELECT '870270000901000022', '870270000000000041', '666911261245571845' UNION ALL
  SELECT '870270000901000023', '870270000000000041', '666911261245571846' UNION ALL
  SELECT '870270000901000024', '870270000000000041', '709763803566315205' UNION ALL
  SELECT '870270000901000025', '870270000000000041', '709763847572952773' UNION ALL
  SELECT '870270000901000031', '870270000000000051', '666911261245571844' UNION ALL
  SELECT '870270000901000032', '870270000000000051', '666911261245571845' UNION ALL
  SELECT '870270000901000033', '870270000000000051', '666911261245571846' UNION ALL
  SELECT '870270000901000034', '870270000000000051', '709763803566315205' UNION ALL
  SELECT '870270000901000035', '870270000000000051', '709763847572952773' UNION ALL
  SELECT '870270000901000041', '870270000000000061', '666911261245571844' UNION ALL
  SELECT '870270000901000042', '870270000000000061', '666911261245571845' UNION ALL
  SELECT '870270000901000043', '870270000000000061', '666911261245571846' UNION ALL
  SELECT '870270000901000044', '870270000000000061', '709763803566315205' UNION ALL
  SELECT '870270000901000045', '870270000000000061', '709763847572952773'
) t
WHERE NOT EXISTS (
  SELECT 1 FROM base_authorize a WHERE a.f_id = t.f_id OR (a.f_item_id = t.mid AND a.f_object_id = t.rid AND a.f_item_type='module')
);
