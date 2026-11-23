-- ============================================================
-- 销售线索 · 自定义页面菜单发布
-- 库：kingcmaioa_v7
-- 页面：views/kcg/salesLead/index.vue
-- 接口：/api/example/KcgSalesLead
-- ============================================================
--   APP_ID    = 870110000000000001
--   VISUAL_ID = 870250000000000050
--   MENU_ID   = 870250000000000051
--   父级优先取「需求单」同级目录；否则 870250000000000010 / 870210000000000020
-- ============================================================

USE `kingcmaioa_v7`;

-- 0) 解析父级：与需求单同目录
SET @sl_parent := (
  SELECT f_parent_id FROM base_module
  WHERE f_en_code IN ('kcgClueOrder', 'kcgDemandOrder')
     OR f_id = '870250000000000021'
     OR f_full_name IN ('需求单', '线索订单')
  ORDER BY CASE WHEN f_en_code = 'kcgClueOrder' THEN 0 ELSE 1 END
  LIMIT 1
);
SET @sl_parent := IFNULL(@sl_parent, (
  SELECT f_id FROM base_module
  WHERE f_id IN ('870250000000000010', '870210000000000020')
     OR f_full_name = '采购管理'
  ORDER BY CASE WHEN f_full_name = '采购管理' THEN 0 ELSE 1 END
  LIMIT 1
));
SET @sl_parent := IFNULL(@sl_parent, '870250000000000010');

-- 父级显示名统一为采购管理（若仍是旧「采购线索」文案）
UPDATE base_module
SET f_full_name = '采购管理', f_last_modify_time = NOW()
WHERE f_id = @sl_parent
  AND f_full_name IN ('采购线索', '采购线索2');

-- 1) visualdev
INSERT INTO base_visual_dev (
  f_id, f_full_name, f_en_code, f_type, f_web_type,
  f_web_address, f_app_address, f_interface_url, f_url_address, f_app_url_address,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id
)
SELECT
  '870250000000000050', '销售线索', 'kcgSalesLead', 1, 2,
  'kcg/salesLead/index', '/pages/kcg/salesLead/index',
  '/api/example/KcgSalesLead', 'kcg/salesLead/index', '/pages/kcg/salesLead/index',
  1, 25, NOW(), '349057407209541', '0'
FROM DUAL
WHERE NOT EXISTS (
  SELECT 1 FROM base_visual_dev WHERE f_id = '870250000000000050' OR f_en_code = 'kcgSalesLead'
);

UPDATE base_visual_dev SET
  f_full_name = '销售线索',
  f_en_code = 'kcgSalesLead',
  f_web_address = 'kcg/salesLead/index',
  f_url_address = 'kcg/salesLead/index',
  f_app_address = '/pages/kcg/salesLead/index',
  f_app_url_address = '/pages/kcg/salesLead/index',
  f_interface_url = '/api/example/KcgSalesLead',
  f_last_modify_time = NOW()
WHERE f_id = '870250000000000050' OR f_en_code = 'kcgSalesLead';

-- 2) 菜单
INSERT INTO base_module (
  f_id, f_parent_id, f_type, f_full_name, f_en_code, f_category,
  f_url_address, f_page_address, f_icon, f_link_target,
  f_is_button_authorize, f_is_column_authorize, f_is_data_authorize, f_is_form_authorize,
  f_module_id, f_system_id, f_property_json, f_description,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id, f_no_show
)
SELECT
  '870250000000000051', @sl_parent, 2, '销售线索', 'kcgSalesLead', 'Web',
  'kcg/salesLead/index', 'kcg/salesLead/index', 'icon-ym icon-ym-generator-order', '_self',
  1, 1, 1, 1,
  '', '870110000000000001',
  '{}',
  'KCG销售线索表单', 1, 25, NOW(), '349057407209541', '0', 0
FROM DUAL
WHERE NOT EXISTS (
  SELECT 1 FROM base_module WHERE f_id = '870250000000000051' OR f_en_code = 'kcgSalesLead'
);

UPDATE base_module SET
  f_type = 2,
  f_full_name = '销售线索',
  f_en_code = 'kcgSalesLead',
  f_url_address = 'kcg/salesLead/index',
  f_page_address = 'kcg/salesLead/index',
  f_module_id = '',
  f_property_json = '{}',
  f_parent_id = @sl_parent,
  f_system_id = '870110000000000001',
  f_enabled_mark = 1,
  f_no_show = 0,
  f_sort_code = 25,
  f_is_button_authorize = 1,
  f_icon = 'icon-ym icon-ym-generator-order',
  f_description = 'KCG销售线索表单',
  f_last_modify_time = NOW()
WHERE f_id = '870250000000000051' OR f_en_code = 'kcgSalesLead';

-- 3) 按钮
INSERT INTO base_module_button (
  f_id, f_parent_id, f_full_name, f_en_code, f_icon, f_url_address, f_module_id,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id
) SELECT '870250000000000061', '-1', '新增', 'btn_add', '', NULL, '870250000000000051', 1, 1, NOW(), 'admin', '0'
FROM DUAL WHERE NOT EXISTS (
  SELECT 1 FROM base_module_button
  WHERE f_id = '870250000000000061' OR (f_module_id = '870250000000000051' AND f_en_code = 'btn_add')
);

INSERT INTO base_module_button (
  f_id, f_parent_id, f_full_name, f_en_code, f_icon, f_url_address, f_module_id,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id
) SELECT '870250000000000062', '-1', '编辑', 'btn_edit', '', NULL, '870250000000000051', 1, 2, NOW(), 'admin', '0'
FROM DUAL WHERE NOT EXISTS (
  SELECT 1 FROM base_module_button
  WHERE f_id = '870250000000000062' OR (f_module_id = '870250000000000051' AND f_en_code = 'btn_edit')
);

INSERT INTO base_module_button (
  f_id, f_parent_id, f_full_name, f_en_code, f_icon, f_url_address, f_module_id,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id
) SELECT '870250000000000063', '-1', '删除', 'btn_remove', '', NULL, '870250000000000051', 1, 3, NOW(), 'admin', '0'
FROM DUAL WHERE NOT EXISTS (
  SELECT 1 FROM base_module_button
  WHERE f_id = '870250000000000063' OR (f_module_id = '870250000000000051' AND f_en_code = 'btn_remove')
);

INSERT INTO base_module_button (
  f_id, f_parent_id, f_full_name, f_en_code, f_icon, f_url_address, f_module_id,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id
) SELECT '870250000000000064', '-1', '批量删除', 'btn_batchRemove', '', NULL, '870250000000000051', 1, 4, NOW(), 'admin', '0'
FROM DUAL WHERE NOT EXISTS (
  SELECT 1 FROM base_module_button
  WHERE f_id = '870250000000000064' OR (f_module_id = '870250000000000051' AND f_en_code = 'btn_batchRemove')
);

-- 4) 授权给常用角色（与预合作商品/门店销售一致）
INSERT INTO base_authorize (
  f_id, f_item_type, f_item_id, f_object_type, f_object_id,
  f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id
)
SELECT t.f_id, 'module', '870250000000000051', 'role', t.rid, 0, NOW(), '349057407209541', '0'
FROM (
  SELECT '870250000904000001' AS f_id, '666911261245571844' AS rid UNION ALL
  SELECT '870250000904000002', '666911261245571845' UNION ALL
  SELECT '870250000904000003', '666911261245571846' UNION ALL
  SELECT '870250000904000004', '709763803566315205' UNION ALL
  SELECT '870250000904000005', '709763847572952773' UNION ALL
  SELECT '870250000904000006', '96240625-934F-490B-8AA6-0BC775B18468'
) t
WHERE NOT EXISTS (
  SELECT 1 FROM base_authorize a
  WHERE a.f_item_type = 'module'
    AND a.f_item_id = '870250000000000051'
    AND a.f_object_type = 'role'
    AND a.f_object_id = t.rid
);

-- 按钮授权（同角色）
INSERT INTO base_authorize (
  f_id, f_item_type, f_item_id, f_object_type, f_object_id,
  f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id
)
SELECT t.f_id, 'button', t.bid, 'role', t.rid, 0, NOW(), '349057407209541', '0'
FROM (
  SELECT '870250000904000101' AS f_id, '870250000000000061' AS bid, '666911261245571844' AS rid UNION ALL
  SELECT '870250000904000102', '870250000000000061', '666911261245571845' UNION ALL
  SELECT '870250000904000103', '870250000000000061', '666911261245571846' UNION ALL
  SELECT '870250000904000104', '870250000000000061', '709763803566315205' UNION ALL
  SELECT '870250000904000105', '870250000000000061', '709763847572952773' UNION ALL
  SELECT '870250000904000106', '870250000000000061', '96240625-934F-490B-8AA6-0BC775B18468' UNION ALL
  SELECT '870250000904000111', '870250000000000062', '666911261245571844' UNION ALL
  SELECT '870250000904000112', '870250000000000062', '666911261245571845' UNION ALL
  SELECT '870250000904000113', '870250000000000062', '666911261245571846' UNION ALL
  SELECT '870250000904000114', '870250000000000062', '709763803566315205' UNION ALL
  SELECT '870250000904000115', '870250000000000062', '709763847572952773' UNION ALL
  SELECT '870250000904000116', '870250000000000062', '96240625-934F-490B-8AA6-0BC775B18468' UNION ALL
  SELECT '870250000904000121', '870250000000000063', '666911261245571844' UNION ALL
  SELECT '870250000904000122', '870250000000000063', '666911261245571845' UNION ALL
  SELECT '870250000904000123', '870250000000000063', '666911261245571846' UNION ALL
  SELECT '870250000904000124', '870250000000000063', '709763803566315205' UNION ALL
  SELECT '870250000904000125', '870250000000000063', '709763847572952773' UNION ALL
  SELECT '870250000904000126', '870250000000000063', '96240625-934F-490B-8AA6-0BC775B18468' UNION ALL
  SELECT '870250000904000131', '870250000000000064', '666911261245571844' UNION ALL
  SELECT '870250000904000132', '870250000000000064', '666911261245571845' UNION ALL
  SELECT '870250000904000133', '870250000000000064', '666911261245571846' UNION ALL
  SELECT '870250000904000134', '870250000000000064', '709763803566315205' UNION ALL
  SELECT '870250000904000135', '870250000000000064', '709763847572952773' UNION ALL
  SELECT '870250000904000136', '870250000000000064', '96240625-934F-490B-8AA6-0BC775B18468'
) t
WHERE NOT EXISTS (
  SELECT 1 FROM base_authorize a
  WHERE a.f_item_type = 'button'
    AND a.f_item_id = t.bid
    AND a.f_object_type = 'role'
    AND a.f_object_id = t.rid
);

SELECT f_id, f_parent_id, f_full_name, f_en_code, f_url_address, f_enabled_mark, f_sort_code
FROM base_module
WHERE f_id = '870250000000000051' OR f_en_code = 'kcgSalesLead';
