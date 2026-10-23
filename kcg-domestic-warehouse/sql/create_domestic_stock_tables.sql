-- ============================================================
-- 国内仓库 · 库存主表 + 流水表
-- 库：kingcmaioa_v7
-- ============================================================

CREATE TABLE IF NOT EXISTS `mt_kcg_domestic_stock` (
  `f_id` varchar(50) NOT NULL,
  `warehouseCode` varchar(32) NOT NULL COMMENT '仓编码 CN-SH-01 等',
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
  `receivedQty` decimal(18,2) DEFAULT 0 COMMENT '累计到货',
  `availableQty` decimal(18,2) DEFAULT 0 COMMENT '可用库存',
  `lockQty` decimal(18,2) DEFAULT 0 COMMENT '锁定库存',
  `f_tenant_id` varchar(50) DEFAULT NULL,
  `f_creator_time` datetime DEFAULT NULL,
  `f_creator_user_id` varchar(50) DEFAULT NULL,
  `f_last_modify_time` datetime DEFAULT NULL,
  `f_last_modify_user_id` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`f_id`),
  UNIQUE KEY `uk_ds_wh_product` (`warehouseCode`, `productId`),
  KEY `idx_ds_sku` (`skuCode`),
  KEY `idx_ds_category` (`category1`),
  KEY `idx_ds_available` (`availableQty`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='国内仓库存';

CREATE TABLE IF NOT EXISTS `mt_kcg_domestic_stock_log` (
  `f_id` varchar(50) NOT NULL,
  `stockId` varchar(50) DEFAULT NULL COMMENT '库存行ID',
  `warehouseCode` varchar(32) DEFAULT NULL,
  `productId` varchar(50) DEFAULT NULL,
  `changeType` varchar(32) NOT NULL COMMENT 'receive/manual_in/manual_out/outbound',
  `changeQty` decimal(18,2) DEFAULT NULL,
  `beforeQty` decimal(18,2) DEFAULT NULL,
  `afterQty` decimal(18,2) DEFAULT NULL,
  `bizId` varchar(50) DEFAULT NULL COMMENT '业务单ID（采购单等）',
  `bizNo` varchar(64) DEFAULT NULL COMMENT '业务单号',
  `remark` varchar(500) DEFAULT NULL,
  `f_tenant_id` varchar(50) DEFAULT NULL,
  `f_creator_time` datetime DEFAULT NULL,
  `f_creator_user_id` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`f_id`),
  KEY `idx_dsl_stock` (`stockId`),
  KEY `idx_dsl_biz` (`bizId`, `changeType`),
  KEY `idx_dsl_biz_no` (`bizNo`),
  KEY `idx_dsl_wh_product` (`warehouseCode`, `productId`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='国内仓库存流水';
