-- ============================================================
-- 国内仓入库单 + 明细
-- 库：kingcmaioa_v7（与国内仓库存同库）
-- 幂等可重复执行
-- ============================================================

USE `kingcmaioa_v7`;

CREATE TABLE IF NOT EXISTS `mt_kcg_domestic_inbound` (
  `f_id` varchar(50) NOT NULL,
  `inboundNo` varchar(64) NOT NULL COMMENT '入库单号 RCV-CN-yyyyMM-####',
  `purchaseId` varchar(50) NOT NULL COMMENT '来源采购单ID',
  `purchaseNo` varchar(64) DEFAULT NULL COMMENT '来源采购单号',
  `warehouseCode` varchar(32) NOT NULL COMMENT '国内仓编码',
  `warehouseName` varchar(100) DEFAULT NULL,
  `boxCount` int DEFAULT NULL COMMENT '到仓箱数',
  `actualQtyTotal` decimal(18,2) DEFAULT 0 COMMENT '实收商品件数合计',
  `freightFeeCny` decimal(18,4) DEFAULT NULL COMMENT '国内到仓运费/提货费 CNY',
  `allocStatus` varchar(32) DEFAULT 'pending' COMMENT 'pending/done',
  `status` varchar(32) DEFAULT 'pending_accept' COMMENT 'pending_accept/pending_alloc/inbounded',
  `remark` varchar(500) DEFAULT NULL,
  `f_tenant_id` varchar(50) DEFAULT NULL,
  `f_creator_time` datetime DEFAULT NULL,
  `f_creator_user_id` varchar(50) DEFAULT NULL,
  `f_last_modify_time` datetime DEFAULT NULL,
  `f_last_modify_user_id` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`f_id`),
  UNIQUE KEY `uk_di_no` (`inboundNo`),
  UNIQUE KEY `uk_di_purchase` (`purchaseId`),
  KEY `idx_di_status` (`status`),
  KEY `idx_di_wh` (`warehouseCode`),
  KEY `idx_di_purchase_no` (`purchaseNo`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='国内仓入库单';

CREATE TABLE IF NOT EXISTS `mt_kcg_domestic_inbound_line` (
  `f_id` varchar(50) NOT NULL,
  `inboundId` varchar(50) NOT NULL COMMENT '入库单ID',
  `productId` varchar(50) NOT NULL,
  `skuCode` varchar(64) DEFAULT NULL,
  `productName` varchar(255) DEFAULT NULL,
  `expectQty` decimal(18,2) DEFAULT 0 COMMENT '采购收货数量',
  `intactQty` decimal(18,2) DEFAULT NULL COMMENT '完好可入可售',
  `damageQty` decimal(18,2) DEFAULT 0 COMMENT '破损不入库存',
  `lostQty` decimal(18,2) DEFAULT 0 COMMENT '丢件/短少不入库存',
  `actualQty` decimal(18,2) DEFAULT 0 COMMENT '实收(=intactQty)',
  `batchNo` varchar(64) DEFAULT NULL,
  `unitGrossWeight` decimal(18,4) DEFAULT NULL COMMENT '单件毛重kg',
  `chargeableWeight` decimal(18,4) DEFAULT NULL COMMENT '计费重=单件毛重x完好',
  `originUnitPriceCny` decimal(18,4) DEFAULT NULL COMMENT '原采购单价CNY',
  `weightRatio` decimal(18,6) DEFAULT NULL COMMENT '重量占比',
  `allocAmountCny` decimal(18,4) DEFAULT NULL COMMENT '分摊国内运费CNY',
  `freightUnitCny` decimal(18,6) DEFAULT NULL COMMENT '单位运费CNY',
  `landedUnitCny` decimal(18,6) DEFAULT NULL COMMENT '到岸单价CNY',
  `acceptStatus` varchar(32) DEFAULT '合格',
  `f_tenant_id` varchar(50) DEFAULT NULL,
  `f_creator_time` datetime DEFAULT NULL,
  `f_sort_code` bigint DEFAULT 0,
  PRIMARY KEY (`f_id`),
  KEY `idx_dil_inbound` (`inboundId`),
  KEY `idx_dil_product` (`productId`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='国内仓入库明细';
