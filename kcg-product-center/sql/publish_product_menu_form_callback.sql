-- ============================================================
-- 供应链商品库 · 表单回传菜单发布（Vuexy 自定义页）
-- 库：kingcmaioa_v7
-- 效果：把原「在线开发」菜单(type=3) 改为「表单回传」(type=11)
--       打开页面：views/kcg/productCenter/index.vue
-- 接口：/api/example/KcgProduct
-- 手机：/pages/kcg/productCenter/index
-- ============================================================
-- 相关 ID（与 docs/kcg-lowcode/02_deploy_product_center.py 一致）
--   APP_ID      = 870110000000000001   (kcgSupply)
--   MENU_DIR_ID = 870110000000000020   (主数据)
--   MENU_ID     = 870120000000000021   (供应链商品库菜单)
--   MENU_CODE   = kcgProducta51c2
--   VISUAL_ID   = 870120000000000010   (供应链商品库表单)
-- ============================================================

-- 1) 表单设计：写入 Web/App 回传地址 + 后端接口
UPDATE base_visual_dev
SET
  f_web_address      = 'kcg/productCenter/index',
  f_app_address      = '/pages/kcg/productCenter/index',
  f_interface_url    = '/api/example/KcgProduct',
  f_url_address      = 'kcg/productCenter/index',
  f_app_url_address  = '/pages/kcg/productCenter/index',
  f_last_modify_time = NOW(),
  f_last_modify_user_id = '349057407209541'
WHERE f_id = '870120000000000010';

-- 2) 已发布表单：同步回传地址（若无该列可忽略报错）
UPDATE base_visual_release
SET
  f_web_address      = 'kcg/productCenter/index',
  f_app_address      = '/pages/kcg/productCenter/index',
  f_interface_url    = '/api/example/KcgProduct',
  f_url_address      = 'kcg/productCenter/index',
  f_app_url_address  = '/pages/kcg/productCenter/index',
  f_last_modify_time = NOW(),
  f_last_modify_user_id = '349057407209541'
WHERE f_id = '870120000000000010';

-- 3) 菜单：改为表单回传 (f_type=11)
--    f_url_address / f_page_address 都指向自定义 Vue 路径（同订单示例 extend/saleOrder）
UPDATE base_module
SET
  f_type           = 11,
  f_full_name      = '供应链商品库',
  f_url_address    = 'kcg/productCenter/index',
  f_page_address   = 'kcg/productCenter/index',
  f_module_id      = '870120000000000010',
  f_parent_id      = '870110000000000020',
  f_system_id      = '870110000000000001',
  f_property_json  = '{"iconBackgroundColor":"","isTree":0,"moduleId":"870120000000000010","webType":2}',
  f_icon           = 'icon-ym icon-ym-generator-goods',
  f_enabled_mark   = 1,
  f_is_button_authorize = 1,
  f_is_column_authorize = 1,
  f_is_data_authorize   = 1,
  f_is_form_authorize   = 1,
  f_description    = 'KCG供应链商品库-表单回传(Vuexy)',
  f_last_modify_time = NOW(),
  f_last_modify_user_id = '349057407209541'
WHERE f_id = '870120000000000021'
   OR f_en_code = 'kcgProducta51c2';

-- 若上面 UPDATE 影响行数为 0（菜单不存在），则 INSERT：
INSERT INTO base_module (
  f_id, f_parent_id, f_type, f_full_name, f_en_code, f_category,
  f_url_address, f_page_address, f_icon, f_link_target,
  f_is_button_authorize, f_is_column_authorize, f_is_data_authorize, f_is_form_authorize,
  f_module_id, f_system_id, f_property_json, f_description,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id, f_no_show
)
SELECT
  '870120000000000021',
  '870110000000000020',
  11,
  '供应链商品库',
  'kcgProducta51c2',
  'Web',
  'kcg/productCenter/index',
  'kcg/productCenter/index',
  'icon-ym icon-ym-generator-goods',
  '_self',
  1, 1, 1, 1,
  '870120000000000010',
  '870110000000000001',
  '{"iconBackgroundColor":"","isTree":0,"moduleId":"870120000000000010","webType":2}',
  'KCG供应链商品库-表单回传(Vuexy)',
  1, 2, NOW(), '349057407209541', '0', 0
FROM DUAL
WHERE NOT EXISTS (
  SELECT 1 FROM base_module
  WHERE f_id = '870120000000000021' OR f_en_code = 'kcgProducta51c2'
);

-- 4) 授权给常用角色（已有则跳过；固定授权ID，避免变量冲突）
INSERT INTO base_authorize (
  f_id, f_item_type, f_item_id, f_object_type, f_object_id,
  f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id
)
SELECT t.f_id, 'module', '870120000000000021', 'role', t.rid, 0, NOW(), '349057407209541', '0'
FROM (
  SELECT '870120000901000001' AS f_id, '666911261245571844' AS rid UNION ALL
  SELECT '870120000901000002', '666911261245571845' UNION ALL
  SELECT '870120000901000003', '666911261245571846' UNION ALL
  SELECT '870120000901000004', '709763803566315205' UNION ALL
  SELECT '870120000901000005', '709763847572952773'
) t
WHERE NOT EXISTS (
  SELECT 1 FROM base_authorize a
  WHERE a.f_item_type = 'module'
    AND a.f_item_id = '870120000000000021'
    AND a.f_object_type = 'role'
    AND a.f_object_id = t.rid
);

-- 5) 校验
SELECT f_id, f_full_name, f_type, f_en_code, f_url_address, f_page_address, f_module_id, f_enabled_mark
FROM base_module
WHERE f_id = '870120000000000021' OR f_en_code = 'kcgProducta51c2';

SELECT f_id, f_en_code, f_web_address, f_app_address, f_interface_url
FROM base_visual_dev
WHERE f_id = '870120000000000010';
