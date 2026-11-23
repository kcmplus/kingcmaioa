-- ============================================================
-- 商品双审核：供应商审核 + 内部审核（幂等）
-- 入预合作池条件：supplierAuditStatus=passed AND productAuditStatus=passed
-- （不再要求供应商「合作中」）
-- ============================================================

USE `kingcmaioa_v7`;

DROP PROCEDURE IF EXISTS sp_kcg_add_col;
DELIMITER $$
CREATE PROCEDURE sp_kcg_add_col(IN t VARCHAR(64), IN c VARCHAR(64), IN d TEXT)
BEGIN
  IF NOT EXISTS (
    SELECT 1 FROM INFORMATION_SCHEMA.COLUMNS
    WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = t AND COLUMN_NAME = c
  ) THEN
    SET @s = CONCAT('ALTER TABLE `', t, '` ADD COLUMN ', d);
    PREPARE st FROM @s; EXECUTE st; DEALLOCATE PREPARE st;
  END IF;
END$$
DELIMITER ;

CALL sp_kcg_add_col('mt_kcg_product','supplierAuditStatus','`supplierAuditStatus` varchar(32) DEFAULT ''draft'' COMMENT ''供应商审核 draft/auditing/passed/rejected''');
CALL sp_kcg_add_col('mt_kcg_product','supplierLastSubmitBy','`supplierLastSubmitBy` varchar(50) NULL COMMENT ''供应商审核提交人''');
CALL sp_kcg_add_col('mt_kcg_product','supplierLastSubmitAt','`supplierLastSubmitAt` datetime NULL COMMENT ''供应商审核提交时间''');
CALL sp_kcg_add_col('mt_kcg_product','supplierLastAuditBy','`supplierLastAuditBy` varchar(50) NULL COMMENT ''供应商审核人''');
CALL sp_kcg_add_col('mt_kcg_product','supplierLastAuditAt','`supplierLastAuditAt` datetime NULL COMMENT ''供应商审核时间''');
CALL sp_kcg_add_col('mt_kcg_product','supplierAuditComment','`supplierAuditComment` varchar(500) NULL COMMENT ''供应商审核意见''');

DROP PROCEDURE IF EXISTS sp_kcg_add_col;

UPDATE mt_kcg_product
SET supplierAuditStatus = 'draft'
WHERE supplierAuditStatus IS NULL OR supplierAuditStatus = '';

-- 已内部通过的历史数据：供应商审核默认视作已通过，避免已入池数据被踢出
UPDATE mt_kcg_product
SET supplierAuditStatus = 'passed'
WHERE productAuditStatus = 'passed'
  AND (supplierAuditStatus IS NULL OR supplierAuditStatus IN ('draft',''));

-- 按钮：供应商审核（内部审核沿用 btn_submitAudit / btn_audit，改名）
UPDATE base_module
SET f_is_button_authorize = 1, f_last_modify_time = NOW()
WHERE f_id = '870120000000000021';

UPDATE base_module_button
SET f_full_name = '提交内部审核', f_last_modify_time = NOW()
WHERE f_module_id = '870120000000000021' AND f_en_code = 'btn_submitAudit';

UPDATE base_module_button
SET f_full_name = '内部审核', f_last_modify_time = NOW()
WHERE f_module_id = '870120000000000021' AND f_en_code = 'btn_audit';

INSERT INTO base_module_button (
  f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,
  f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id
) SELECT '870120000000000163','-1','提交供应商审核','btn_submitSupplierAudit','',NULL,'870120000000000021',1,38,NOW(),'admin','0'
FROM DUAL WHERE NOT EXISTS (
  SELECT 1 FROM base_module_button
  WHERE f_id='870120000000000163' OR (f_module_id='870120000000000021' AND f_en_code='btn_submitSupplierAudit')
);

INSERT INTO base_module_button (
  f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,
  f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id
) SELECT '870120000000000164','-1','供应商审核','btn_auditSupplier','',NULL,'870120000000000021',1,39,NOW(),'admin','0'
FROM DUAL WHERE NOT EXISTS (
  SELECT 1 FROM base_module_button
  WHERE f_id='870120000000000164' OR (f_module_id='870120000000000021' AND f_en_code='btn_auditSupplier')
);

SELECT COLUMN_NAME, COLUMN_TYPE, COLUMN_DEFAULT
FROM INFORMATION_SCHEMA.COLUMNS
WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'mt_kcg_product'
  AND COLUMN_NAME LIKE '%Audit%'
ORDER BY ORDINAL_POSITION;
