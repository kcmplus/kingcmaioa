-- ============================================================
-- 仓库管理 · 国内仓 / 国外仓（自定义页面）
-- 表：复用并扩展 mt_kcg_warehouse
-- 菜单：仓库管理 → 国内仓库 / 国外仓库
-- 库：kingcmaioa_v7
-- ============================================================
-- APP_ID          = 870110000000000001
-- MENU_DIR_ID     = 870165000000000010  仓库管理（勿用 870160，已占用渠道/门店）
-- MENU_CN_ID      = 870165000000000021  国内仓库
-- MENU_US_ID      = 870165000000000022  国外仓库
-- ============================================================

-- ---------- 1) 表字段扩展（幂等） ----------
SET @db := DATABASE();

SET @sql := (
  SELECT IF(COUNT(*)=0,
    'ALTER TABLE `mt_kcg_warehouse` ADD COLUMN `regionType` varchar(32) DEFAULT NULL COMMENT ''区域类型 domestic/overseas'' AFTER `whName`',
    'SELECT 1')
  FROM information_schema.COLUMNS
  WHERE TABLE_SCHEMA=@db AND TABLE_NAME='mt_kcg_warehouse' AND COLUMN_NAME='regionType'
);
PREPARE stmt FROM @sql; EXECUTE stmt; DEALLOCATE PREPARE stmt;

SET @sql := (
  SELECT IF(COUNT(*)=0,
    'ALTER TABLE `mt_kcg_warehouse` ADD COLUMN `country` varchar(64) DEFAULT NULL COMMENT ''国家/地区'' AFTER `regionType`',
    'SELECT 1')
  FROM information_schema.COLUMNS
  WHERE TABLE_SCHEMA=@db AND TABLE_NAME='mt_kcg_warehouse' AND COLUMN_NAME='country'
);
PREPARE stmt FROM @sql; EXECUTE stmt; DEALLOCATE PREPARE stmt;

SET @sql := (
  SELECT IF(COUNT(*)=0,
    'ALTER TABLE `mt_kcg_warehouse` ADD COLUMN `city` varchar(64) DEFAULT NULL COMMENT ''城市'' AFTER `country`',
    'SELECT 1')
  FROM information_schema.COLUMNS
  WHERE TABLE_SCHEMA=@db AND TABLE_NAME='mt_kcg_warehouse' AND COLUMN_NAME='city'
);
PREPARE stmt FROM @sql; EXECUTE stmt; DEALLOCATE PREPARE stmt;

SET @sql := (
  SELECT IF(COUNT(*)=0,
    'ALTER TABLE `mt_kcg_warehouse` ADD COLUMN `contactPhone` varchar(64) DEFAULT NULL COMMENT ''联系电话'' AFTER `managerName`',
    'SELECT 1')
  FROM information_schema.COLUMNS
  WHERE TABLE_SCHEMA=@db AND TABLE_NAME='mt_kcg_warehouse' AND COLUMN_NAME='contactPhone'
);
PREPARE stmt FROM @sql; EXECUTE stmt; DEALLOCATE PREPARE stmt;

SET @sql := (
  SELECT IF(COUNT(*)=0,
    'ALTER TABLE `mt_kcg_warehouse` ADD COLUMN `sortCode` bigint DEFAULT 0 COMMENT ''排序'' AFTER `enabledMark`',
    'SELECT 1')
  FROM information_schema.COLUMNS
  WHERE TABLE_SCHEMA=@db AND TABLE_NAME='mt_kcg_warehouse' AND COLUMN_NAME='sortCode'
);
PREPARE stmt FROM @sql; EXECUTE stmt; DEALLOCATE PREPARE stmt;

SET @sql := (
  SELECT IF(COUNT(*)=0,
    'ALTER TABLE `mt_kcg_purchase` ADD COLUMN `domesticWarehouseId` varchar(50) DEFAULT NULL COMMENT ''国内仓库ID'' AFTER `consolWarehouse`',
    'SELECT 1')
  FROM information_schema.COLUMNS
  WHERE TABLE_SCHEMA=@db AND TABLE_NAME='mt_kcg_purchase' AND COLUMN_NAME='domesticWarehouseId'
);
PREPARE stmt FROM @sql; EXECUTE stmt; DEALLOCATE PREPARE stmt;

SET @sql := (
  SELECT IF(COUNT(*)=0,
    'ALTER TABLE `mt_kcg_purchase` ADD COLUMN `overseasWarehouseId` varchar(50) DEFAULT NULL COMMENT ''国外仓库ID'' AFTER `warehouse`',
    'SELECT 1')
  FROM information_schema.COLUMNS
  WHERE TABLE_SCHEMA=@db AND TABLE_NAME='mt_kcg_purchase' AND COLUMN_NAME='overseasWarehouseId'
);
PREPARE stmt FROM @sql; EXECUTE stmt; DEALLOCATE PREPARE stmt;

-- ---------- 2) 既有仓库标为国内 ----------
UPDATE mt_kcg_warehouse
SET regionType = 'domestic', country = IFNULL(country, '中国')
WHERE regionType IS NULL OR regionType = '';

-- ---------- 3) 种子：国内仓 + 国外仓 ----------
INSERT INTO mt_kcg_warehouse (
  f_id, whCode, whName, regionType, country, city, storageCond, address, managerName, contactPhone,
  enabledMark, sortCode, remark, f_tenant_id, f_creator_time, f_creator_user_id
)
SELECT * FROM (
  SELECT '870160000000100001' AS f_id, 'CN-SH-01' AS whCode, '国内集货仓-上海' AS whName, 'domestic' AS regionType,
         '中国' AS country, '上海' AS city, '常温' AS storageCond, '上海市嘉定区供应链园区1号' AS address,
         '张仓管' AS managerName, '021-60000001' AS contactPhone, 1 AS enabledMark, 10 AS sortCode,
         '国内采购默认集货仓' AS remark, '0' AS f_tenant_id, NOW() AS f_creator_time, '349057407209541' AS f_creator_user_id
  UNION ALL
  SELECT '870160000000100002', 'CN-GZ-01', '国内集货仓-广州', 'domestic', '中国', '广州', '常温',
         '广州市白云区物流大道88号', '李仓管', '020-60000002', 1, 20, '华南集货仓', '0', NOW(), '349057407209541'
  UNION ALL
  SELECT '870160000000100003', 'CN-SZ-01', '国内集货仓-深圳', 'domestic', '中国', '深圳', '常温',
         '深圳市宝安区港区物流园', '王仓管', '0755-60000003', 1, 30, '华南出口集货仓', '0', NOW(), '349057407209541'
  UNION ALL
  SELECT '870160000000100011', 'US-NJ', '美国新泽西仓', 'overseas', '美国', 'New Jersey', '常温',
         'NJ Warehouse Park, USA', 'Mike', '+1-201-0000001', 1, 10, '美东主仓', '0', NOW(), '349057407209541'
  UNION ALL
  SELECT '870160000000100012', 'US-LA', '美国洛杉矶仓', 'overseas', '美国', 'Los Angeles', '常温',
         'LA Logistics Hub, USA', 'Anna', '+1-213-0000002', 1, 20, '美西主仓', '0', NOW(), '349057407209541'
  UNION ALL
  SELECT '870160000000100013', 'US-NY', 'KCG纽约中央仓', 'overseas', '美国', 'New York', '常温',
         'NY Central Warehouse, USA', 'Tom', '+1-212-0000003', 1, 30, '纽约中央仓', '0', NOW(), '349057407209541'
) t
WHERE NOT EXISTS (SELECT 1 FROM mt_kcg_warehouse w WHERE w.whCode = t.whCode OR w.f_id = t.f_id);

UPDATE mt_kcg_warehouse SET regionType='domestic', country=IFNULL(country,'中国')
WHERE whCode IN ('CN-SH-01','CN-GZ-01','CN-SZ-01','sh01','sz01','bj01','gz01');
UPDATE mt_kcg_warehouse SET regionType='overseas', country=IFNULL(country,'美国')
WHERE whCode IN ('US-NJ','US-LA','US-NY');

-- ---------- 4) 菜单：仓库管理（870165 命名空间） ----------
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

UPDATE base_module SET
  f_full_name='仓库管理', f_type=1, f_parent_id='-1', f_system_id='870110000000000001',
  f_icon='icon-ym icon-ym-generator-warehouse', f_enabled_mark=1, f_sort_code=36,
  f_last_modify_time=NOW()
WHERE f_id='870165000000000010' OR f_en_code='kcg.warehouseMgmt';

INSERT INTO base_module (
  f_id, f_parent_id, f_type, f_full_name, f_en_code, f_category,
  f_url_address, f_page_address, f_icon, f_link_target,
  f_is_button_authorize, f_is_column_authorize, f_is_data_authorize, f_is_form_authorize,
  f_module_id, f_system_id, f_property_json, f_description,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id, f_no_show
)
SELECT
  '870165000000000021', '870165000000000010', 2, '国内仓库', 'kcgDomesticWarehouse', 'Web',
  'kcg/warehouseMgmt/domestic/index', 'kcg/warehouseMgmt/domestic/index',
  'icon-ym icon-ym-generator-warehouse', '_self',
  1,1,1,1, '', '870110000000000001', '{}', 'KCG国内仓库档案',
  1, 1, NOW(), '349057407209541', '0', 0
FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module WHERE f_id='870165000000000021' OR f_en_code='kcgDomesticWarehouse');

UPDATE base_module SET
  f_full_name='国内仓库', f_type=2, f_parent_id='870165000000000010',
  f_url_address='kcg/warehouseMgmt/domestic/index', f_page_address='kcg/warehouseMgmt/domestic/index',
  f_module_id='', f_system_id='870110000000000001', f_enabled_mark=1, f_sort_code=1,
  f_last_modify_time=NOW()
WHERE f_id='870165000000000021' OR f_en_code='kcgDomesticWarehouse';

INSERT INTO base_module (
  f_id, f_parent_id, f_type, f_full_name, f_en_code, f_category,
  f_url_address, f_page_address, f_icon, f_link_target,
  f_is_button_authorize, f_is_column_authorize, f_is_data_authorize, f_is_form_authorize,
  f_module_id, f_system_id, f_property_json, f_description,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id, f_no_show
)
SELECT
  '870165000000000022', '870165000000000010', 2, '国外仓库', 'kcgOverseasWarehouseMaster', 'Web',
  'kcg/warehouseMgmt/overseas/index', 'kcg/warehouseMgmt/overseas/index',
  'icon-ym icon-ym-generator-warehouse', '_self',
  1,1,1,1, '', '870110000000000001', '{}', 'KCG国外仓库档案',
  1, 2, NOW(), '349057407209541', '0', 0
FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module WHERE f_id='870165000000000022' OR f_en_code='kcgOverseasWarehouseMaster');

UPDATE base_module SET
  f_full_name='国外仓库', f_type=2, f_parent_id='870165000000000010',
  f_url_address='kcg/warehouseMgmt/overseas/index', f_page_address='kcg/warehouseMgmt/overseas/index',
  f_module_id='', f_system_id='870110000000000001', f_enabled_mark=1, f_sort_code=2,
  f_last_modify_time=NOW()
WHERE f_id='870165000000000022' OR f_en_code='kcgOverseasWarehouseMaster';

-- ---------- 5) 授权 ----------
INSERT INTO base_authorize (
  f_id, f_item_type, f_item_id, f_object_type, f_object_id,
  f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id
)
SELECT t.f_id, 'module', t.mid, 'role', t.rid, 0, NOW(), '349057407209541', '0'
FROM (
  SELECT '870165000902000001' AS f_id, '870165000000000010' AS mid, '666911261245571844' AS rid UNION ALL
  SELECT '870165000902000002', '870165000000000010', '666911261245571845' UNION ALL
  SELECT '870165000902000003', '870165000000000010', '666911261245571846' UNION ALL
  SELECT '870165000902000004', '870165000000000010', '709763803566315205' UNION ALL
  SELECT '870165000902000005', '870165000000000010', '709763847572952773' UNION ALL
  SELECT '870165000902000011', '870165000000000021', '666911261245571844' UNION ALL
  SELECT '870165000902000012', '870165000000000021', '666911261245571845' UNION ALL
  SELECT '870165000902000013', '870165000000000021', '666911261245571846' UNION ALL
  SELECT '870165000902000014', '870165000000000021', '709763803566315205' UNION ALL
  SELECT '870165000902000015', '870165000000000021', '709763847572952773' UNION ALL
  SELECT '870165000902000021', '870165000000000022', '666911261245571844' UNION ALL
  SELECT '870165000902000022', '870165000000000022', '666911261245571845' UNION ALL
  SELECT '870165000902000023', '870165000000000022', '666911261245571846' UNION ALL
  SELECT '870165000902000024', '870165000000000022', '709763803566315205' UNION ALL
  SELECT '870165000902000025', '870165000000000022', '709763847572952773'
) t
WHERE NOT EXISTS (
  SELECT 1 FROM base_authorize a
  WHERE a.f_item_type='module' AND a.f_item_id=t.mid AND a.f_object_type='role' AND a.f_object_id=t.rid
);

-- ---------- 6) 校验 ----------
SELECT f_id, f_full_name, f_en_code, f_url_address, f_parent_id
FROM base_module
WHERE f_id IN ('870165000000000010','870165000000000021','870165000000000022');

SELECT f_id, whCode, whName, regionType, country, city, enabledMark
FROM mt_kcg_warehouse
ORDER BY regionType, sortCode, whCode;
