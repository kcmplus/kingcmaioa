-- ============================================================
-- 入库异常单（破损/丢件 + 责任归属）
-- 库：kingcmaioa_v7
-- 幂等可重复执行
-- ============================================================

USE `kingcmaioa_v7`;

CREATE TABLE IF NOT EXISTS `mt_kcg_inbound_exception` (
  `f_id` varchar(50) NOT NULL,
  `exceptionNo` varchar(64) NOT NULL COMMENT '异常单号 EXC-yyyyMM-####',
  `bizType` varchar(32) NOT NULL COMMENT 'purchase / first_mile',
  `bizId` varchar(50) NOT NULL COMMENT '采购单或头程单ID',
  `bizNo` varchar(64) DEFAULT NULL COMMENT '业务单号',
  `inboundId` varchar(50) DEFAULT NULL COMMENT '国外入库单ID',
  `inboundNo` varchar(64) DEFAULT NULL COMMENT '国外入库单号',
  `warehouseId` varchar(50) DEFAULT NULL,
  `warehouseCode` varchar(32) DEFAULT NULL,
  `warehouseName` varchar(100) DEFAULT NULL,
  `status` varchar(32) DEFAULT 'open' COMMENT 'open/processing/closed/cancelled',
  `totalDamageQty` decimal(18,2) DEFAULT 0,
  `totalLostQty` decimal(18,2) DEFAULT 0,
  `remark` varchar(500) DEFAULT NULL,
  `handleResult` varchar(500) DEFAULT NULL COMMENT '结案处理结果/索赔单号等预留',
  `f_tenant_id` varchar(50) DEFAULT NULL,
  `f_creator_time` datetime DEFAULT NULL,
  `f_creator_user_id` varchar(50) DEFAULT NULL,
  `f_last_modify_time` datetime DEFAULT NULL,
  `f_last_modify_user_id` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`f_id`),
  UNIQUE KEY `uk_ie_no` (`exceptionNo`),
  UNIQUE KEY `uk_ie_biz` (`bizType`, `bizId`),
  KEY `idx_ie_status` (`status`),
  KEY `idx_ie_wh` (`warehouseCode`),
  KEY `idx_ie_inbound` (`inboundId`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='入库异常单';

CREATE TABLE IF NOT EXISTS `mt_kcg_inbound_exception_line` (
  `f_id` varchar(50) NOT NULL,
  `exceptionId` varchar(50) NOT NULL,
  `productId` varchar(50) DEFAULT NULL,
  `skuCode` varchar(64) DEFAULT NULL,
  `productName` varchar(255) DEFAULT NULL,
  `expectQty` decimal(18,2) DEFAULT 0,
  `intactQty` decimal(18,2) DEFAULT 0,
  `damageQty` decimal(18,2) DEFAULT 0,
  `lostQty` decimal(18,2) DEFAULT 0,
  `responsibility` varchar(32) DEFAULT 'unknown' COMMENT 'supplier/carrier/warehouse/unknown',
  `reasonCode` varchar(64) DEFAULT NULL,
  `reasonRemark` varchar(500) DEFAULT NULL,
  `evidenceUrls` varchar(1000) DEFAULT NULL COMMENT '附件URL，逗号分隔预留',
  `f_tenant_id` varchar(50) DEFAULT NULL,
  `f_creator_time` datetime DEFAULT NULL,
  `f_sort_code` bigint DEFAULT 0,
  PRIMARY KEY (`f_id`),
  KEY `idx_iel_exception` (`exceptionId`),
  KEY `idx_iel_product` (`productId`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='入库异常明细';
