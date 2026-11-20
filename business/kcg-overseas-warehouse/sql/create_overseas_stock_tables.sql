-- ============================================================
-- 国外仓库 · 库存主表 + 流水表
-- 库：kingcmaioa_v7（与国内仓同库，独立表，非独立库）
-- 幂等可重复执行
-- ============================================================

USE `kingcmaioa_v7`;

CREATE TABLE IF NOT EXISTS `mt_kcg_overseas_stock` (
  `f_id` varchar(50) NOT NULL,
  `warehouseCode` varchar(32) NOT NULL COMMENT '仓编码 US-NJ/US-LA/US-NY',
  `warehouseName` varchar(100) DEFAULT NULL COMMENT '仓名称',
  `productId` varchar(50) NOT NULL COMMENT '商品ID',
  `skuCode` varchar(64) DEFAULT NULL,
  `productName` varchar(255) DEFAULT NULL,
  `productNameEn` varchar(255) DEFAULT NULL,
  `barcode` varchar(64) DEFAULT NULL,
  `brand` varchar(100) DEFAULT NULL,
  `category1` varchar(100) DEFAULT NULL,
  `specModel` varchar(200) DEFAULT NULL,
  `baseUnit` varchar(32) DEFAULT NULL,
  `packConvert` varchar(100) DEFAULT NULL,
  `productImages` varchar(2000) DEFAULT NULL,
  `purchasePrice` decimal(18,4) DEFAULT NULL,
  `salePrice` decimal(18,4) DEFAULT NULL,
  `marketPrice` decimal(18,4) DEFAULT NULL,
  `originUnitPrice` decimal(18,4) DEFAULT NULL COMMENT '原采购单价',
  `allocatedUnitCost` decimal(18,4) DEFAULT NULL COMMENT '单位头程分摊',
  `landedUnitCost` decimal(18,4) DEFAULT NULL COMMENT '库存成本/到岸单价',
  `costStatus` varchar(32) DEFAULT 'pending' COMMENT 'pending/locked',
  `receivedQty` decimal(18,2) DEFAULT 0 COMMENT '累计到货',
  `availableQty` decimal(18,2) DEFAULT 0 COMMENT '可售库存',
  `lockQty` decimal(18,2) DEFAULT 0 COMMENT '锁定库存',
  `storeSyncStatus` int DEFAULT 0 COMMENT '同步门店进货：0未同步 1已同步',
  `storeSyncTime` datetime DEFAULT NULL COMMENT '同步门店进货时间',
  `f_tenant_id` varchar(50) DEFAULT NULL,
  `f_creator_time` datetime DEFAULT NULL,
  `f_creator_user_id` varchar(50) DEFAULT NULL,
  `f_last_modify_time` datetime DEFAULT NULL,
  `f_last_modify_user_id` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`f_id`),
  UNIQUE KEY `uk_os_wh_product` (`warehouseCode`, `productId`),
  KEY `idx_os_sku` (`skuCode`),
  KEY `idx_os_category` (`category1`),
  KEY `idx_os_available` (`availableQty`),
  KEY `idx_os_store_sync` (`storeSyncStatus`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='国外仓库存';

CREATE TABLE IF NOT EXISTS `mt_kcg_overseas_stock_log` (
  `f_id` varchar(50) NOT NULL,
  `stockId` varchar(50) DEFAULT NULL COMMENT '库存行ID',
  `warehouseCode` varchar(32) DEFAULT NULL,
  `productId` varchar(50) DEFAULT NULL,
  `changeType` varchar(32) NOT NULL COMMENT 'receive/first_mile_in/manual_in/manual_out/lock/unlock/outbound/return_in/return_loss',
  `changeQty` decimal(18,2) DEFAULT NULL,
  `beforeQty` decimal(18,2) DEFAULT NULL,
  `afterQty` decimal(18,2) DEFAULT NULL,
  `bizId` varchar(50) DEFAULT NULL COMMENT '业务单ID',
  `bizNo` varchar(64) DEFAULT NULL COMMENT '业务单号',
  `remark` varchar(500) DEFAULT NULL,
  `f_tenant_id` varchar(50) DEFAULT NULL,
  `f_creator_time` datetime DEFAULT NULL,
  `f_creator_user_id` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`f_id`),
  KEY `idx_osl_stock` (`stockId`),
  KEY `idx_osl_biz` (`bizId`, `changeType`),
  KEY `idx_osl_wh_product` (`warehouseCode`, `productId`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='国外仓库存流水';
