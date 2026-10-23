-- ============================================================
-- 入库验收：完好/破损/丢件数量字段
-- 库：kingcmaioa_v7
-- 幂等可重复执行
-- ============================================================

USE `kingcmaioa_v7`;

DELIMITER $$
DROP PROCEDURE IF EXISTS kcg_alter_inbound_exception_qty$$
CREATE PROCEDURE kcg_alter_inbound_exception_qty()
BEGIN
  DECLARE n INT DEFAULT 0;

  -- 国外仓入库明细
  SELECT COUNT(*) INTO n FROM INFORMATION_SCHEMA.COLUMNS
   WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='mt_kcg_overseas_inbound_line' AND COLUMN_NAME='intactQty';
  IF n=0 THEN
    ALTER TABLE mt_kcg_overseas_inbound_line
      ADD COLUMN intactQty DECIMAL(18,2) DEFAULT NULL COMMENT '完好可入可售' AFTER expectQty;
  END IF;
  SELECT COUNT(*) INTO n FROM INFORMATION_SCHEMA.COLUMNS
   WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='mt_kcg_overseas_inbound_line' AND COLUMN_NAME='damageQty';
  IF n=0 THEN
    ALTER TABLE mt_kcg_overseas_inbound_line
      ADD COLUMN damageQty DECIMAL(18,2) DEFAULT 0 COMMENT '破损不入库存' AFTER intactQty;
  END IF;
  SELECT COUNT(*) INTO n FROM INFORMATION_SCHEMA.COLUMNS
   WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='mt_kcg_overseas_inbound_line' AND COLUMN_NAME='lostQty';
  IF n=0 THEN
    ALTER TABLE mt_kcg_overseas_inbound_line
      ADD COLUMN lostQty DECIMAL(18,2) DEFAULT 0 COMMENT '丢件/短少不入库存' AFTER damageQty;
  END IF;

  -- 采购明细
  SELECT COUNT(*) INTO n FROM INFORMATION_SCHEMA.COLUMNS
   WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='mt_kcg_purchase_item' AND COLUMN_NAME='intactQty';
  IF n=0 THEN
    ALTER TABLE mt_kcg_purchase_item
      ADD COLUMN intactQty DECIMAL(18,2) DEFAULT NULL COMMENT '完好可入可售' AFTER qty;
  END IF;
  SELECT COUNT(*) INTO n FROM INFORMATION_SCHEMA.COLUMNS
   WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='mt_kcg_purchase_item' AND COLUMN_NAME='damageQty';
  IF n=0 THEN
    ALTER TABLE mt_kcg_purchase_item
      ADD COLUMN damageQty DECIMAL(18,2) DEFAULT 0 COMMENT '破损不入库存' AFTER intactQty;
  END IF;
  SELECT COUNT(*) INTO n FROM INFORMATION_SCHEMA.COLUMNS
   WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='mt_kcg_purchase_item' AND COLUMN_NAME='lostQty';
  IF n=0 THEN
    ALTER TABLE mt_kcg_purchase_item
      ADD COLUMN lostQty DECIMAL(18,2) DEFAULT 0 COMMENT '丢件/短少不入库存' AFTER damageQty;
  END IF;
END$$
DELIMITER ;
CALL kcg_alter_inbound_exception_qty();
DROP PROCEDURE IF EXISTS kcg_alter_inbound_exception_qty;

-- 历史行回填：完好默认=实收/采购量，破损丢件默认0
UPDATE mt_kcg_overseas_inbound_line
SET intactQty = IFNULL(intactQty, IFNULL(actualQty, expectQty)),
    damageQty = IFNULL(damageQty, 0),
    lostQty = IFNULL(lostQty, 0)
WHERE intactQty IS NULL OR damageQty IS NULL OR lostQty IS NULL;

UPDATE mt_kcg_purchase_item
SET intactQty = IFNULL(intactQty, qty),
    damageQty = IFNULL(damageQty, 0),
    lostQty = IFNULL(lostQty, 0)
WHERE intactQty IS NULL OR damageQty IS NULL OR lostQty IS NULL;
