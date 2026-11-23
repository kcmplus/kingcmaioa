-- ============================================================
-- 供应链商品库 · 合作审核字段（幂等）
-- productAuditStatus: draft / auditing / passed / rejected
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

CALL sp_kcg_add_col('mt_kcg_product','productAuditStatus','`productAuditStatus` varchar(32) DEFAULT ''draft'' COMMENT ''draft/auditing/passed/rejected''');
CALL sp_kcg_add_col('mt_kcg_product','lastSubmitBy','`lastSubmitBy` varchar(50) NULL COMMENT ''最后提交审核人''');
CALL sp_kcg_add_col('mt_kcg_product','lastSubmitAt','`lastSubmitAt` datetime NULL COMMENT ''最后提交审核时间''');
CALL sp_kcg_add_col('mt_kcg_product','lastAuditBy','`lastAuditBy` varchar(50) NULL COMMENT ''最后审核人''');
CALL sp_kcg_add_col('mt_kcg_product','lastAuditAt','`lastAuditAt` datetime NULL COMMENT ''最后审核时间''');
CALL sp_kcg_add_col('mt_kcg_product','auditComment','`auditComment` varchar(500) NULL COMMENT ''审核意见''');

DROP PROCEDURE IF EXISTS sp_kcg_add_col;

UPDATE mt_kcg_product
SET productAuditStatus = 'draft'
WHERE productAuditStatus IS NULL OR productAuditStatus = '';

SELECT COLUMN_NAME, COLUMN_TYPE, COLUMN_DEFAULT, COLUMN_COMMENT
FROM INFORMATION_SCHEMA.COLUMNS
WHERE TABLE_SCHEMA = DATABASE()
  AND TABLE_NAME = 'mt_kcg_product'
  AND COLUMN_NAME IN (
    'productAuditStatus','lastSubmitBy','lastSubmitAt',
    'lastAuditBy','lastAuditAt','auditComment'
  )
ORDER BY ORDINAL_POSITION;
