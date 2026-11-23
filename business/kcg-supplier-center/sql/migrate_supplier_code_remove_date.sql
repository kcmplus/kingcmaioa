-- =============================================================================
-- 历史供应商编码去日期迁移（SUP + yyyyMMdd + 4位 → SUP + 4位）
-- 关联业务主键仍是 supplierId，本脚本只改冗余编码字段，不改 ID。
-- 建议：先备份，再执行；或直接跑同目录 migrate_supplier_code_remove_date.py
-- =============================================================================

-- 0) 映射备份表（可重复执行：已存在则跳过建表）
CREATE TABLE IF NOT EXISTS `mt_kcg_supplier_code_migrate_bak` (
  `f_id` varchar(50) NOT NULL COMMENT '供应商ID',
  `old_code` varchar(64) NOT NULL COMMENT '原编码',
  `new_code` varchar(64) NOT NULL COMMENT '新编码',
  `migrated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`f_id`),
  KEY `idx_old_code` (`old_code`),
  KEY `idx_new_code` (`new_code`)
) COMMENT='供应商编码去日期迁移映射备份';

-- 1) 预览待迁移（执行前可先看）
-- SELECT f_id, supplierCode, CONCAT('SUP', RIGHT(supplierCode, 4)) AS candidate
-- FROM mt_kcg_supplier
-- WHERE supplierCode REGEXP '^SUP[0-9]{12}$';

-- 2) 写入映射（优先保留末 4 位；冲突时由 Python 脚本改随机，纯 SQL 版仅处理无冲突场景）
INSERT INTO mt_kcg_supplier_code_migrate_bak (f_id, old_code, new_code)
SELECT s.f_id, s.supplierCode, CONCAT('SUP', RIGHT(s.supplierCode, 4))
FROM mt_kcg_supplier s
WHERE s.supplierCode REGEXP '^SUP[0-9]{12}$'
  AND NOT EXISTS (
    SELECT 1 FROM mt_kcg_supplier_code_migrate_bak b WHERE b.f_id = s.f_id
  )
  AND NOT EXISTS (
    SELECT 1 FROM mt_kcg_supplier x
    WHERE x.supplierCode = CONCAT('SUP', RIGHT(s.supplierCode, 4))
      AND x.f_id <> s.f_id
  )
  AND NOT EXISTS (
    SELECT 1 FROM (
      SELECT CONCAT('SUP', RIGHT(supplierCode, 4)) AS c, COUNT(*) cnt
      FROM mt_kcg_supplier
      WHERE supplierCode REGEXP '^SUP[0-9]{12}$'
      GROUP BY CONCAT('SUP', RIGHT(supplierCode, 4))
      HAVING COUNT(*) > 1
    ) d WHERE d.c = CONCAT('SUP', RIGHT(s.supplierCode, 4))
  );

-- 3) 更新供应商主表
UPDATE mt_kcg_supplier s
INNER JOIN mt_kcg_supplier_code_migrate_bak b ON b.f_id = s.f_id
SET s.supplierCode = b.new_code
WHERE s.supplierCode = b.old_code;

-- 4) 按 supplierId 同步关联冗余编码
UPDATE mt_kcg_product_supplier t
INNER JOIN mt_kcg_supplier s ON s.f_id = t.supplierId
SET t.supplierCode = s.supplierCode
WHERE t.supplierId IS NOT NULL AND t.supplierId <> '';

UPDATE mt_kcg_product t
INNER JOIN mt_kcg_supplier s ON s.f_id = t.defaultSupplierId
SET t.defaultSupplierCode = s.supplierCode
WHERE t.defaultSupplierId IS NOT NULL AND t.defaultSupplierId <> '';

UPDATE mt_kcg_pre_coop_product t
INNER JOIN mt_kcg_supplier s ON s.f_id = t.supplierId
SET t.supplierCode = s.supplierCode
WHERE t.supplierId IS NOT NULL AND t.supplierId <> '';

UPDATE mt_kcg_purchase t
INNER JOIN mt_kcg_supplier s ON s.f_id = t.supplierId
SET t.supplierCode = s.supplierCode
WHERE t.supplierId IS NOT NULL AND t.supplierId <> '';

UPDATE mt_kcg_newproduct t
INNER JOIN mt_kcg_supplier s ON s.f_id = t.supplierId
SET t.supplierCode = s.supplierCode
WHERE t.supplierId IS NOT NULL AND t.supplierId <> '';

-- 5) 无有效 supplierId、仅存旧编码的快照行：按旧编码映射更新
UPDATE mt_kcg_product_supplier t
INNER JOIN mt_kcg_supplier_code_migrate_bak b ON b.old_code = t.supplierCode
SET t.supplierCode = b.new_code;

UPDATE mt_kcg_product t
INNER JOIN mt_kcg_supplier_code_migrate_bak b ON b.old_code = t.defaultSupplierCode
SET t.defaultSupplierCode = b.new_code;

UPDATE mt_kcg_pre_coop_product t
INNER JOIN mt_kcg_supplier_code_migrate_bak b ON b.old_code = t.supplierCode
SET t.supplierCode = b.new_code;

UPDATE mt_kcg_purchase t
INNER JOIN mt_kcg_supplier_code_migrate_bak b ON b.old_code = t.supplierCode
SET t.supplierCode = b.new_code;

UPDATE mt_kcg_newproduct t
INNER JOIN mt_kcg_supplier_code_migrate_bak b ON b.old_code = t.supplierCode
SET t.supplierCode = b.new_code;

-- 6) 校验
-- SELECT COUNT(*) AS remain_old FROM mt_kcg_supplier WHERE supplierCode REGEXP '^SUP[0-9]{12}$';
-- SELECT COUNT(*) AS new_fmt FROM mt_kcg_supplier WHERE supplierCode REGEXP '^SUP[0-9]{4}$';
-- SELECT new_code, COUNT(*) FROM mt_kcg_supplier_code_migrate_bak GROUP BY new_code HAVING COUNT(*)>1;
