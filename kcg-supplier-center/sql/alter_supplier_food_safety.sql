-- ============================================================
-- 供应商中心：是否出现重大食品安全问题
-- 库：kingcmaioa_v7（幂等，可重复执行）
-- majorFoodSafetyIssue：是 / 否
-- majorFoodSafetyDesc：选“是”时填写问题说明
-- ============================================================

SET @has_issue := (
  SELECT COUNT(*) FROM INFORMATION_SCHEMA.COLUMNS
  WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'mt_kcg_supplier' AND COLUMN_NAME = 'majorFoodSafetyIssue'
);
SET @add_issue_sql := IF(@has_issue = 0,
  'ALTER TABLE mt_kcg_supplier ADD COLUMN majorFoodSafetyIssue VARCHAR(10) NULL COMMENT ''是否出现重大食品安全问题（是/否）''',
  'SELECT 1');
PREPARE stmt_add_issue FROM @add_issue_sql;
EXECUTE stmt_add_issue;
DEALLOCATE PREPARE stmt_add_issue;

SET @has_desc := (
  SELECT COUNT(*) FROM INFORMATION_SCHEMA.COLUMNS
  WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'mt_kcg_supplier' AND COLUMN_NAME = 'majorFoodSafetyDesc'
);
SET @add_desc_sql := IF(@has_desc = 0,
  'ALTER TABLE mt_kcg_supplier ADD COLUMN majorFoodSafetyDesc VARCHAR(1000) NULL COMMENT ''重大食品安全问题说明'' AFTER majorFoodSafetyIssue',
  'SELECT 1');
PREPARE stmt_add_desc FROM @add_desc_sql;
EXECUTE stmt_add_desc;
DEALLOCATE PREPARE stmt_add_desc;

SELECT COLUMN_NAME, COLUMN_TYPE, COLUMN_COMMENT FROM INFORMATION_SCHEMA.COLUMNS
WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'mt_kcg_supplier'
  AND COLUMN_NAME IN ('majorFoodSafetyIssue', 'majorFoodSafetyDesc');
