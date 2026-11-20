-- ============================================================
-- 供应商中心 · v3：品牌字段（基础数据 kcgSupplierBrand 维护，弹框多选）
-- 库：kingcmaioa_v7（已执行：brand 列已存在；本文件幂等，可重复跑）
-- 注意：品牌字典走 KCG 基础数据（mt_kcg_base_type / mt_kcg_base_data），
--       与产品品牌 kcgBrand 区分，供应商使用独立编码 kcgSupplierBrand。
--       多选值以英文逗号拼接存入 brand（如：自有品牌,代理品牌）。
-- ============================================================

-- 1) 主表加 brand 列（幂等；若列已存在则跳过）
SET @has_brand := (
  SELECT COUNT(*) FROM INFORMATION_SCHEMA.COLUMNS
  WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'mt_kcg_supplier' AND COLUMN_NAME = 'brand'
);
SET @add_brand_sql := IF(@has_brand = 0,
  'ALTER TABLE mt_kcg_supplier ADD COLUMN brand VARCHAR(500) NULL COMMENT ''品牌（多选，逗号分隔；基础数据kcgSupplierBrand）''',
  'SELECT 1');
PREPARE stmt_add_brand FROM @add_brand_sql;
EXECUTE stmt_add_brand;
DEALLOCATE PREPARE stmt_add_brand;

-- 1.1) 已有 brand 列时扩容到 VARCHAR(500) 以支持多选（幂等）
SET @widen_brand_sql := IF(@has_brand > 0,
  'ALTER TABLE mt_kcg_supplier MODIFY COLUMN brand VARCHAR(500) NULL COMMENT ''品牌（多选，逗号分隔；基础数据kcgSupplierBrand）''',
  'SELECT 1');
PREPARE stmt_widen_brand FROM @widen_brand_sql;
EXECUTE stmt_widen_brand;
DEALLOCATE PREPARE stmt_widen_brand;

-- 2) 品牌字典分类（KCG基础数据 -> 供应商品牌 kcgSupplierBrand）
INSERT INTO mt_kcg_base_type (f_id, fullName, enCode, parentId, isTree, sortCode, enabledMark, description, f_creator_time)
SELECT '87011000000supbrand', '供应商品牌', 'kcgSupplierBrand', '0', 0, 90, 1,
       '供应商中心-基础信息-品牌下拉（基础数据维护）', NOW()
FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM mt_kcg_base_type WHERE enCode = 'kcgSupplierBrand');

-- 3) 品牌字典项（示例；正式品牌在【基础数据】页面维护）
INSERT INTO mt_kcg_base_data (f_id, typeId, parentId, fullName, enCode, sortCode, enabledMark, f_creator_time)
SELECT CONCAT('87011000000supbr', t.suffix),
       (SELECT f_id FROM mt_kcg_base_type WHERE enCode = 'kcgSupplierBrand' LIMIT 1),
       '0', t.name, t.name, t.sort_no, 1, NOW()
FROM (
  SELECT '自有品牌' AS name, '01' AS suffix, 1 AS sort_no UNION ALL
  SELECT '代理品牌', '02', 2 UNION ALL
  SELECT '白牌', '03', 3
) t
WHERE NOT EXISTS (
  SELECT 1 FROM mt_kcg_base_data d
  WHERE d.typeId = (SELECT f_id FROM mt_kcg_base_type WHERE enCode = 'kcgSupplierBrand' LIMIT 1)
    AND d.enCode = t.name
);

-- 4) 校验
SELECT COLUMN_NAME, COLUMN_TYPE, COLUMN_COMMENT FROM INFORMATION_SCHEMA.COLUMNS
WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'mt_kcg_supplier'
  AND COLUMN_NAME IN ('brand', 'provinceCityDistrict', 'detailAddress', 'businessAddress', 'countryCity');
SELECT f_id, fullName, enCode FROM mt_kcg_base_type WHERE enCode = 'kcgSupplierBrand';
SELECT fullName, enCode FROM mt_kcg_base_data
WHERE typeId = (SELECT f_id FROM mt_kcg_base_type WHERE enCode = 'kcgSupplierBrand' LIMIT 1);
