-- ============================================================
-- 国外仓库商品 · 自定义页面菜单发布
-- 库：kingcmaioa_v7
-- 打开页面：views/kcg/overseasWarehouse/index.vue
-- 接口：/api/example/KcgOverseasStock
-- 菜单类型：f_type = 2（页面）
-- 挂载：仓库管理（与「国内仓库商品」同级）
-- ============================================================
--   APP_ID      = 870110000000000001   (kcgSupply)
--   MENU_DIR_ID = 870165000000000010   (仓库管理)
--   MENU_ID     = 870165000000000024   (国外仓库商品)
--   MENU_CODE   = kcgOverseasWarehouseGoods
-- ============================================================

-- 0) 确保「仓库管理」目录存在且启用
INSERT INTO base_module (
  f_id, f_parent_id, f_type, f_full_name, f_en_code, f_category,
  f_url_address, f_page_address, f_icon, f_link_target,
  f_is_button_authorize, f_is_column_authorize, f_is_data_authorize, f_is_form_authorize,
  f_module_id, f_system_id, f_property_json, f_description,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id, f_no_show
)
SELECT
  '870165000000000010', '-1', 1, '仓库管理', 'kcg.warehouseMgmt', 'Web',
  '', '', 'icon-ym icon-ym-generator-warehouse', '_self',
  0,0,0,0, '870110000000000001', '870110000000000001', '{}', 'KCG仓库管理',
  1, 36, NOW(), '349057407209541', '0', 0
FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module WHERE f_id='870165000000000010' OR f_en_code='kcg.warehouseMgmt');

UPDATE base_module
SET f_enabled_mark = 1, f_type = 1, f_full_name = '仓库管理',
    f_system_id = '870110000000000001', f_last_modify_time = NOW()
WHERE f_id = '870165000000000010' OR f_en_code = 'kcg.warehouseMgmt';

-- 1) 菜单：国外仓库商品（库存页）
UPDATE base_module
SET
  f_type           = 2,
  f_full_name      = '国外仓库商品',
  f_en_code        = 'kcgOverseasWarehouseGoods',
  f_url_address    = 'kcg/overseasWarehouse/index',
  f_page_address   = 'kcg/overseasWarehouse/index',
  f_module_id      = '',
  f_parent_id      = '870165000000000010',
  f_system_id      = '870110000000000001',
  f_category       = 'Web',
  f_property_json  = '{}',
  f_icon           = 'icon-ym icon-ym-generator-goods',
  f_enabled_mark   = 1,
  f_no_show        = 0,
  f_sort_code      = 4,
  f_is_button_authorize = 1,
  f_is_column_authorize = 1,
  f_is_data_authorize   = 1,
  f_is_form_authorize   = 1,
  f_description    = 'KCG国外仓库商品-自定义Vue页面',
  f_last_modify_time = NOW(),
  f_last_modify_user_id = '349057407209541'
WHERE f_id = '870165000000000024'
   OR f_en_code = 'kcgOverseasWarehouseGoods';

INSERT INTO base_module (
  f_id, f_parent_id, f_type, f_full_name, f_en_code, f_category,
  f_url_address, f_page_address, f_icon, f_link_target,
  f_is_button_authorize, f_is_column_authorize, f_is_data_authorize, f_is_form_authorize,
  f_module_id, f_system_id, f_property_json, f_description,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id, f_no_show
)
SELECT
  '870165000000000024',
  '870165000000000010',
  2,
  '国外仓库商品',
  'kcgOverseasWarehouseGoods',
  'Web',
  'kcg/overseasWarehouse/index',
  'kcg/overseasWarehouse/index',
  'icon-ym icon-ym-generator-goods',
  '_self',
  1, 1, 1, 1,
  '',
  '870110000000000001',
  '{}',
  'KCG国外仓库商品-自定义Vue页面',
  1, 4, NOW(), '349057407209541', '0', 0
FROM DUAL
WHERE NOT EXISTS (
  SELECT 1 FROM base_module
  WHERE f_id = '870165000000000024' OR f_en_code = 'kcgOverseasWarehouseGoods'
);

-- 2) 停用旧菜单位置：采购管理下错误挂载的「国外仓库」(type=11 / 父级禁用)
UPDATE base_module
SET f_enabled_mark = 0,
    f_description = '已迁移至仓库管理-国外仓库商品(870165000000000024)',
    f_last_modify_time = NOW()
WHERE f_id = '870140000000000031'
   OR f_en_code = 'kcgOverseasWarehousea51c2';

-- 3) 授权给常用角色（含管理员）
INSERT INTO base_authorize (
  f_id, f_item_type, f_item_id, f_object_type, f_object_id,
  f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id
)
SELECT t.f_id, 'module', '870165000000000024', 'role', t.rid, 0, NOW(), '349057407209541', '0'
FROM (
  SELECT '870165000902000041' AS f_id, '666911261245571844' AS rid UNION ALL
  SELECT '870165000902000042', '666911261245571845' UNION ALL
  SELECT '870165000902000043', '666911261245571846' UNION ALL
  SELECT '870165000902000044', '709763803566315205' UNION ALL
  SELECT '870165000902000045', '709763847572952773' UNION ALL
  SELECT '870165000902000046', '96240625-934F-490B-8AA6-0BC775B18468'
) t
WHERE NOT EXISTS (
  SELECT 1 FROM base_authorize a
  WHERE a.f_item_type = 'module'
    AND a.f_item_id = '870165000000000024'
    AND a.f_object_type = 'role'
    AND a.f_object_id = t.rid
);

-- 4) 校验
SELECT f_id, f_full_name, f_type, f_en_code, f_url_address, f_page_address, f_parent_id, f_enabled_mark, f_sort_code
FROM base_module
WHERE f_id IN ('870165000000000024', '870140000000000031')
   OR f_en_code IN ('kcgOverseasWarehouseGoods', 'kcgOverseasWarehousea51c2');
