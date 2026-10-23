-- ============================================================
-- 头程运输单 · 主表扩展 + 明细 + 附件
-- 库：kingcmaioa_v7
-- 幂等可重复执行
-- ============================================================

CREATE TABLE IF NOT EXISTS `mt_kcg_first_mile` (
  `f_id` varchar(50) NOT NULL,
  `shipNo` varchar(64) NOT NULL COMMENT '头程单号 FM-yyyyMM-####',
  `fromWarehouse` varchar(100) DEFAULT NULL COMMENT '发货仓名称(兼容旧字段)',
  `toWarehouse` varchar(100) DEFAULT NULL COMMENT '目的仓名称(兼容旧字段)',
  `fromWarehouseCode` varchar(32) DEFAULT NULL COMMENT '发货国内仓编码',
  `toWarehouseCode` varchar(32) DEFAULT NULL COMMENT '目的国外仓编码',
  `shipMethod` varchar(64) DEFAULT NULL COMMENT '运输方式',
  `forwarder` varchar(200) DEFAULT NULL COMMENT '货代',
  `pol` varchar(100) DEFAULT NULL,
  `pod` varchar(100) DEFAULT NULL,
  `etd` date DEFAULT NULL,
  `eta` date DEFAULT NULL COMMENT '预计到仓',
  `blNo` varchar(100) DEFAULT NULL COMMENT '运单/提单号',
  `estFee` decimal(18,2) DEFAULT NULL COMMENT '预估费用(旧)',
  `boxCount` int DEFAULT NULL COMMENT '箱数',
  `grossWeight` decimal(18,3) DEFAULT NULL COMMENT '毛重kg',
  `firstLegFee` decimal(18,2) DEFAULT NULL COMMENT '头程费用',
  `packingRemark` varchar(2000) DEFAULT NULL COMMENT '装箱单/Packing List备注',
  `logisticsRemark` varchar(2000) DEFAULT NULL COMMENT '物流备注',
  `status` varchar(32) DEFAULT 'pending_pack' COMMENT 'pending_pack/pending_ship/in_transit/arrived/inbounded/cancelled',
  `inboundStatus` varchar(32) DEFAULT 'none' COMMENT 'none/pending/done',
  `poSummary` varchar(500) DEFAULT NULL COMMENT '采购单来源摘要',
  `f_tenant_id` varchar(50) DEFAULT NULL,
  `f_creator_time` datetime DEFAULT NULL,
  `f_creator_user_id` varchar(50) DEFAULT NULL,
  `f_last_modify_time` datetime DEFAULT NULL,
  `f_last_modify_user_id` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`f_id`),
  UNIQUE KEY `uk_fm_no` (`shipNo`),
  KEY `idx_fm_status` (`status`),
  KEY `idx_fm_to_wh` (`toWarehouseCode`),
  KEY `idx_fm_from_wh` (`fromWarehouseCode`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='头程运输单';

-- 旧库可能已有精简版主表，幂等补列
DELIMITER $$
DROP PROCEDURE IF EXISTS kcg_alter_first_mile$$
CREATE PROCEDURE kcg_alter_first_mile()
BEGIN
  DECLARE n INT DEFAULT 0;
  SELECT COUNT(*) INTO n FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='mt_kcg_first_mile' AND COLUMN_NAME='fromWarehouseCode';
  IF n=0 THEN ALTER TABLE mt_kcg_first_mile ADD COLUMN fromWarehouseCode varchar(32) DEFAULT NULL COMMENT '发货国内仓编码' AFTER toWarehouse; END IF;
  SELECT COUNT(*) INTO n FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='mt_kcg_first_mile' AND COLUMN_NAME='toWarehouseCode';
  IF n=0 THEN ALTER TABLE mt_kcg_first_mile ADD COLUMN toWarehouseCode varchar(32) DEFAULT NULL COMMENT '目的国外仓编码' AFTER fromWarehouseCode; END IF;
  SELECT COUNT(*) INTO n FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='mt_kcg_first_mile' AND COLUMN_NAME='shipMethod';
  IF n=0 THEN ALTER TABLE mt_kcg_first_mile ADD COLUMN shipMethod varchar(64) DEFAULT NULL COMMENT '运输方式' AFTER toWarehouseCode; END IF;
  SELECT COUNT(*) INTO n FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='mt_kcg_first_mile' AND COLUMN_NAME='boxCount';
  IF n=0 THEN ALTER TABLE mt_kcg_first_mile ADD COLUMN boxCount int DEFAULT NULL COMMENT '箱数' AFTER estFee; END IF;
  SELECT COUNT(*) INTO n FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='mt_kcg_first_mile' AND COLUMN_NAME='grossWeight';
  IF n=0 THEN ALTER TABLE mt_kcg_first_mile ADD COLUMN grossWeight decimal(18,3) DEFAULT NULL COMMENT '毛重kg' AFTER boxCount; END IF;
  SELECT COUNT(*) INTO n FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='mt_kcg_first_mile' AND COLUMN_NAME='firstLegFee';
  IF n=0 THEN ALTER TABLE mt_kcg_first_mile ADD COLUMN firstLegFee decimal(18,2) DEFAULT NULL COMMENT '头程费用' AFTER grossWeight; END IF;
  SELECT COUNT(*) INTO n FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='mt_kcg_first_mile' AND COLUMN_NAME='packingRemark';
  IF n=0 THEN ALTER TABLE mt_kcg_first_mile ADD COLUMN packingRemark varchar(2000) DEFAULT NULL COMMENT '装箱单备注' AFTER firstLegFee; END IF;
  SELECT COUNT(*) INTO n FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='mt_kcg_first_mile' AND COLUMN_NAME='logisticsRemark';
  IF n=0 THEN ALTER TABLE mt_kcg_first_mile ADD COLUMN logisticsRemark varchar(2000) DEFAULT NULL COMMENT '物流备注' AFTER packingRemark; END IF;
  SELECT COUNT(*) INTO n FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='mt_kcg_first_mile' AND COLUMN_NAME='inboundStatus';
  IF n=0 THEN ALTER TABLE mt_kcg_first_mile ADD COLUMN inboundStatus varchar(32) DEFAULT 'none' COMMENT 'none/pending/done' AFTER status; END IF;
  SELECT COUNT(*) INTO n FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='mt_kcg_first_mile' AND COLUMN_NAME='poSummary';
  IF n=0 THEN ALTER TABLE mt_kcg_first_mile ADD COLUMN poSummary varchar(500) DEFAULT NULL COMMENT '采购单来源摘要' AFTER inboundStatus; END IF;
  SELECT COUNT(*) INTO n FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='mt_kcg_first_mile' AND COLUMN_NAME='f_creator_time';
  IF n=0 THEN ALTER TABLE mt_kcg_first_mile ADD COLUMN f_creator_time datetime DEFAULT NULL; END IF;
  SELECT COUNT(*) INTO n FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='mt_kcg_first_mile' AND COLUMN_NAME='f_creator_user_id';
  IF n=0 THEN ALTER TABLE mt_kcg_first_mile ADD COLUMN f_creator_user_id varchar(50) DEFAULT NULL; END IF;
  SELECT COUNT(*) INTO n FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='mt_kcg_first_mile' AND COLUMN_NAME='f_last_modify_time';
  IF n=0 THEN ALTER TABLE mt_kcg_first_mile ADD COLUMN f_last_modify_time datetime DEFAULT NULL; END IF;
  SELECT COUNT(*) INTO n FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='mt_kcg_first_mile' AND COLUMN_NAME='f_last_modify_user_id';
  IF n=0 THEN ALTER TABLE mt_kcg_first_mile ADD COLUMN f_last_modify_user_id varchar(50) DEFAULT NULL; END IF;
END$$
DELIMITER ;
CALL kcg_alter_first_mile();
DROP PROCEDURE IF EXISTS kcg_alter_first_mile;

CREATE TABLE IF NOT EXISTS `mt_kcg_first_mile_line` (
  `f_id` varchar(50) NOT NULL,
  `shipId` varchar(50) NOT NULL COMMENT '头程单ID',
  `productId` varchar(50) NOT NULL,
  `skuCode` varchar(64) DEFAULT NULL,
  `productName` varchar(255) DEFAULT NULL,
  `purchaseId` varchar(50) DEFAULT '' COMMENT '采购单ID，空串表示单独选商品',
  `purchaseNo` varchar(64) DEFAULT NULL,
  `qty` decimal(18,2) NOT NULL DEFAULT 0,
  `fromWarehouseCode` varchar(32) DEFAULT NULL,
  `f_tenant_id` varchar(50) DEFAULT NULL,
  `f_creator_time` datetime DEFAULT NULL,
  `f_sort_code` bigint DEFAULT 0,
  PRIMARY KEY (`f_id`),
  UNIQUE KEY `uk_fml_ship_prod_po` (`shipId`, `productId`, `purchaseId`),
  KEY `idx_fml_ship` (`shipId`),
  KEY `idx_fml_product` (`productId`),
  KEY `idx_fml_po` (`purchaseId`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='头程运输单明细';

-- 旧库明细表可能缺列（CREATE IF NOT EXISTS 不会补列）
DELIMITER $$
DROP PROCEDURE IF EXISTS kcg_alter_first_mile_line$$
CREATE PROCEDURE kcg_alter_first_mile_line()
BEGIN
  DECLARE n INT DEFAULT 0;
  SELECT COUNT(*) INTO n FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='mt_kcg_first_mile_line' AND COLUMN_NAME='purchaseId';
  IF n=0 THEN ALTER TABLE mt_kcg_first_mile_line ADD COLUMN purchaseId varchar(50) DEFAULT '' COMMENT '采购单ID，空串表示单独选商品' AFTER productName; END IF;
  SELECT COUNT(*) INTO n FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='mt_kcg_first_mile_line' AND COLUMN_NAME='purchaseNo';
  IF n=0 THEN ALTER TABLE mt_kcg_first_mile_line ADD COLUMN purchaseNo varchar(64) DEFAULT NULL AFTER purchaseId; END IF;
  SELECT COUNT(*) INTO n FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='mt_kcg_first_mile_line' AND COLUMN_NAME='fromWarehouseCode';
  IF n=0 THEN ALTER TABLE mt_kcg_first_mile_line ADD COLUMN fromWarehouseCode varchar(32) DEFAULT NULL AFTER qty; END IF;
  SELECT COUNT(*) INTO n FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='mt_kcg_first_mile_line' AND COLUMN_NAME='skuCode';
  IF n=0 THEN ALTER TABLE mt_kcg_first_mile_line ADD COLUMN skuCode varchar(64) DEFAULT NULL AFTER productId; END IF;
  SELECT COUNT(*) INTO n FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='mt_kcg_first_mile_line' AND COLUMN_NAME='productName';
  IF n=0 THEN ALTER TABLE mt_kcg_first_mile_line ADD COLUMN productName varchar(255) DEFAULT NULL AFTER skuCode; END IF;
  SELECT COUNT(*) INTO n FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='mt_kcg_first_mile_line' AND COLUMN_NAME='f_tenant_id';
  IF n=0 THEN ALTER TABLE mt_kcg_first_mile_line ADD COLUMN f_tenant_id varchar(50) DEFAULT NULL; END IF;
  SELECT COUNT(*) INTO n FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='mt_kcg_first_mile_line' AND COLUMN_NAME='f_creator_time';
  IF n=0 THEN ALTER TABLE mt_kcg_first_mile_line ADD COLUMN f_creator_time datetime DEFAULT NULL; END IF;
  SELECT COUNT(*) INTO n FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='mt_kcg_first_mile_line' AND COLUMN_NAME='f_sort_code';
  IF n=0 THEN ALTER TABLE mt_kcg_first_mile_line ADD COLUMN f_sort_code bigint DEFAULT 0; END IF;
  SELECT COUNT(*) INTO n FROM INFORMATION_SCHEMA.STATISTICS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='mt_kcg_first_mile_line' AND INDEX_NAME='idx_fml_po';
  IF n=0 THEN ALTER TABLE mt_kcg_first_mile_line ADD KEY idx_fml_po (purchaseId); END IF;
END$$
DELIMITER ;
CALL kcg_alter_first_mile_line();
DROP PROCEDURE IF EXISTS kcg_alter_first_mile_line;

CREATE TABLE IF NOT EXISTS `mt_kcg_first_mile_attach` (
  `f_id` varchar(50) NOT NULL,
  `f_foreign_id` varchar(50) NOT NULL COMMENT '头程单ID',
  `fileName` varchar(255) DEFAULT NULL,
  `fileType` varchar(64) DEFAULT NULL,
  `fileUrl` varchar(1000) DEFAULT NULL,
  `uploader` varchar(100) DEFAULT NULL,
  `uploadTime` datetime DEFAULT NULL,
  `f_tenant_id` varchar(50) DEFAULT NULL,
  `f_sort_code` bigint DEFAULT 0,
  PRIMARY KEY (`f_id`),
  KEY `idx_fma_foreign` (`f_foreign_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='头程运输单附件';
