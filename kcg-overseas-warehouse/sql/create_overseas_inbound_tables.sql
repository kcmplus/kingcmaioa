-- ============================================================
-- 国外仓入库单 + 明细；库存表补成本列
-- 库：kingcmaioa_v7（与国内仓同库）
-- 幂等可重复执行
-- ============================================================

USE `kingcmaioa_v7`;

CREATE TABLE IF NOT EXISTS `mt_kcg_overseas_inbound` (
  `f_id` varchar(50) NOT NULL,
  `inboundNo` varchar(64) NOT NULL COMMENT '入库单号 RCV-US-yyyyMM-####',
  `shipId` varchar(50) NOT NULL COMMENT '头程单ID',
  `shipNo` varchar(64) DEFAULT NULL COMMENT '头程单号',
  `warehouseCode` varchar(32) NOT NULL COMMENT '国外仓编码',
  `warehouseName` varchar(100) DEFAULT NULL,
  `boxCount` int DEFAULT NULL COMMENT '到仓箱数',
  `actualQtyTotal` decimal(18,2) DEFAULT 0 COMMENT '实收商品件数合计',
  `firstLegFeeUsd` decimal(18,4) DEFAULT NULL COMMENT '头程实际费用USD',
  `exchangeRate` decimal(18,6) DEFAULT NULL COMMENT '采购汇率 1USD=CNY',
  `allocStatus` varchar(32) DEFAULT 'pending' COMMENT 'pending/done',
  `status` varchar(32) DEFAULT 'pending_accept' COMMENT 'pending_accept/pending_alloc/inbounded',
  `remark` varchar(500) DEFAULT NULL,
  `f_tenant_id` varchar(50) DEFAULT NULL,
  `f_creator_time` datetime DEFAULT NULL,
  `f_creator_user_id` varchar(50) DEFAULT NULL,
  `f_last_modify_time` datetime DEFAULT NULL,
  `f_last_modify_user_id` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`f_id`),
  UNIQUE KEY `uk_oi_no` (`inboundNo`),
  UNIQUE KEY `uk_oi_ship` (`shipId`),
  KEY `idx_oi_status` (`status`),
  KEY `idx_oi_wh` (`warehouseCode`),
  KEY `idx_oi_ship_no` (`shipNo`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='国外仓入库单';

CREATE TABLE IF NOT EXISTS `mt_kcg_overseas_inbound_line` (
  `f_id` varchar(50) NOT NULL,
  `inboundId` varchar(50) NOT NULL COMMENT '入库单ID',
  `productId` varchar(50) NOT NULL,
  `skuCode` varchar(64) DEFAULT NULL,
  `productName` varchar(255) DEFAULT NULL,
  `expectQty` decimal(18,2) DEFAULT 0 COMMENT '头程/采购数量',
  `intactQty` decimal(18,2) DEFAULT NULL COMMENT '完好可入可售',
  `damageQty` decimal(18,2) DEFAULT 0 COMMENT '破损不入库存',
  `lostQty` decimal(18,2) DEFAULT 0 COMMENT '丢件/短少不入库存',
  `actualQty` decimal(18,2) DEFAULT 0 COMMENT '美国仓实收(=intactQty)',
  `batchNo` varchar(64) DEFAULT NULL,
  `unitGrossWeight` decimal(18,4) DEFAULT NULL COMMENT '单件毛重kg',
  `chargeableWeight` decimal(18,4) DEFAULT NULL COMMENT '计费重=单件毛重x实收',
  `originUnitPriceCny` decimal(18,4) DEFAULT NULL COMMENT '原采购单价CNY',
  `originUnitPriceUsd` decimal(18,6) DEFAULT NULL COMMENT '折算USD/件',
  `weightRatio` decimal(18,6) DEFAULT NULL COMMENT '重量占比',
  `allocAmountUsd` decimal(18,4) DEFAULT NULL COMMENT '分摊头程USD',
  `firstMileUnitUsd` decimal(18,6) DEFAULT NULL COMMENT '单位头程USD',
  `landedUnitUsd` decimal(18,6) DEFAULT NULL COMMENT '到岸USD/件',
  `acceptStatus` varchar(32) DEFAULT '合格',
  `f_tenant_id` varchar(50) DEFAULT NULL,
  `f_creator_time` datetime DEFAULT NULL,
  `f_sort_code` bigint DEFAULT 0,
  PRIMARY KEY (`f_id`),
  KEY `idx_oil_inbound` (`inboundId`),
  KEY `idx_oil_product` (`productId`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='国外仓入库明细';

-- 库存表补成本列（幂等）
DELIMITER $$
DROP PROCEDURE IF EXISTS kcg_alter_overseas_stock_cost$$
CREATE PROCEDURE kcg_alter_overseas_stock_cost()
BEGIN
  DECLARE n INT DEFAULT 0;
  SELECT COUNT(*) INTO n FROM INFORMATION_SCHEMA.COLUMNS
   WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='mt_kcg_overseas_stock' AND COLUMN_NAME='originUnitPrice';
  IF n=0 THEN
    ALTER TABLE mt_kcg_overseas_stock ADD COLUMN originUnitPrice DECIMAL(18,4) NULL COMMENT '原采购单价' AFTER marketPrice;
  END IF;
  SELECT COUNT(*) INTO n FROM INFORMATION_SCHEMA.COLUMNS
   WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='mt_kcg_overseas_stock' AND COLUMN_NAME='allocatedUnitCost';
  IF n=0 THEN
    ALTER TABLE mt_kcg_overseas_stock ADD COLUMN allocatedUnitCost DECIMAL(18,4) NULL COMMENT '单位头程分摊' AFTER originUnitPrice;
  END IF;
  SELECT COUNT(*) INTO n FROM INFORMATION_SCHEMA.COLUMNS
   WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='mt_kcg_overseas_stock' AND COLUMN_NAME='landedUnitCost';
  IF n=0 THEN
    ALTER TABLE mt_kcg_overseas_stock ADD COLUMN landedUnitCost DECIMAL(18,4) NULL COMMENT '库存成本/到岸单价' AFTER allocatedUnitCost;
  END IF;
  SELECT COUNT(*) INTO n FROM INFORMATION_SCHEMA.COLUMNS
   WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='mt_kcg_overseas_stock' AND COLUMN_NAME='costStatus';
  IF n=0 THEN
    ALTER TABLE mt_kcg_overseas_stock ADD COLUMN costStatus VARCHAR(32) DEFAULT 'pending' COMMENT 'pending/locked' AFTER landedUnitCost;
  END IF;
END$$
DELIMITER ;
CALL kcg_alter_overseas_stock_cost();
DROP PROCEDURE IF EXISTS kcg_alter_overseas_stock_cost;
