-- Publish the read-only KCG product sales-flow dashboard.
-- Idempotent: the menu is added under the existing store-sales menu group.
USE `kingcmaioa_v7`;

INSERT INTO base_module (
  f_id, f_parent_id, f_type, f_full_name, f_en_code, f_category,
  f_url_address, f_page_address, f_icon, f_link_target,
  f_is_button_authorize, f_is_column_authorize, f_is_data_authorize, f_is_form_authorize,
  f_module_id, f_system_id, f_property_json, f_description,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id, f_no_show
)
SELECT
  '870270000000000026', '870270000000000010', 11, '商品流向看板', 'kcgSalesFlow',
  'Web', 'kcg/storeMgmt/salesFlow/index', 'kcg/storeMgmt/salesFlow/index',
  'icon-ym icon-ym-generator-flow', '_self',
  1, 1, 1, 1,
  '870270000000000010', '870110000000000001',
  '{"iconBackgroundColor":"","isTree":0,"moduleId":"870270000000000010","webType":2}',
  'KCG商品实际出库、销售人员、门店及发票状态追踪',
  1, 10, NOW(), '349057407209541', '0', 0
FROM DUAL
WHERE NOT EXISTS (
  SELECT 1 FROM base_module
  WHERE f_id = '870270000000000026' OR f_en_code = 'kcgSalesFlow'
);

UPDATE base_module
SET
  f_parent_id = '870270000000000010',
  f_type = 11,
  f_full_name = '商品流向看板',
  f_en_code = 'kcgSalesFlow',
  f_category = 'Web',
  f_url_address = 'kcg/storeMgmt/salesFlow/index',
  f_page_address = 'kcg/storeMgmt/salesFlow/index',
  f_icon = 'icon-ym icon-ym-generator-flow',
  f_module_id = '870270000000000010',
  f_system_id = '870110000000000001',
  f_enabled_mark = 1,
  f_sort_code = 10,
  f_no_show = 0,
  f_delete_mark = NULL,
  f_last_modify_time = NOW()
WHERE f_id = '870270000000000026' OR f_en_code = 'kcgSalesFlow';

INSERT INTO base_authorize (
  f_id, f_item_type, f_item_id, f_object_type, f_object_id,
  f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id
)
SELECT
  REPLACE(UUID(), '-', ''),
  IFNULL(NULLIF(a.f_item_type, ''), 'module'),
  '870270000000000026',
  a.f_object_type,
  a.f_object_id,
  a.f_sort_code,
  NOW(),
  '349057407209541',
  IFNULL(a.f_tenant_id, '0')
FROM base_authorize a
WHERE a.f_item_id = '870270000000000022'
  AND IFNULL(a.f_delete_mark, 0) = 0
  AND NOT EXISTS (
    SELECT 1 FROM base_authorize x
    WHERE x.f_item_id = '870270000000000026'
      AND x.f_object_type = a.f_object_type
      AND x.f_object_id = a.f_object_id
      AND IFNULL(x.f_delete_mark, 0) = 0
  );

SELECT f_id, f_full_name, f_en_code, f_url_address, f_enabled_mark, f_no_show
FROM base_module
WHERE f_id = '870270000000000026';
