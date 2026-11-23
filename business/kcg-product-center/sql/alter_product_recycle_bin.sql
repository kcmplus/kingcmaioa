-- 商品回收站状态（迁移前先备份数据库）
USE `kingcmaioa_v7`;

DROP PROCEDURE IF EXISTS sp_kcg_add_recycle_col;
DELIMITER $$
CREATE PROCEDURE sp_kcg_add_recycle_col()
BEGIN
  IF NOT EXISTS (
    SELECT 1 FROM INFORMATION_SCHEMA.COLUMNS
    WHERE TABLE_SCHEMA = DATABASE()
      AND TABLE_NAME = 'mt_kcg_product'
      AND COLUMN_NAME = 'recycleStatus'
  ) THEN
    ALTER TABLE `mt_kcg_product`
      ADD COLUMN `recycleStatus` TINYINT NOT NULL DEFAULT 0
      COMMENT '商品回收站状态：0正常，1回收站';
  END IF;
END$$
DELIMITER ;

CALL sp_kcg_add_recycle_col();
DROP PROCEDURE IF EXISTS sp_kcg_add_recycle_col;
