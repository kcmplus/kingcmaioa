-- ============================================================
-- 预合作商品表（商品 × 供应商）
-- 入池条件：商品 supplierAuditStatus=passed + productAuditStatus=passed（不要求供应商合作中）
-- ============================================================

USE `kingcmaioa_v7`;

CREATE TABLE IF NOT EXISTS `mt_kcg_pre_coop_product` (
  `f_id` varchar(50) NOT NULL COMMENT '主键',
  `productId` varchar(50) NOT NULL COMMENT '商品ID',
  `supplierId` varchar(50) NOT NULL COMMENT '供应商ID',
  `sourceProductSupplierId` varchar(50) DEFAULT NULL COMMENT 'mt_kcg_product_supplier.f_id',
  `skuCode` varchar(64) DEFAULT NULL COMMENT 'SKU',
  `spuCode` varchar(64) DEFAULT NULL,
  `productName` varchar(200) DEFAULT NULL,
  `barcode` varchar(64) DEFAULT NULL,
  `brand` varchar(200) DEFAULT NULL,
  `productStatus` varchar(32) DEFAULT NULL,
  `productAuditStatus` varchar(32) DEFAULT 'passed',
  `supplierCode` varchar(32) DEFAULT NULL,
  `supplierName` varchar(100) DEFAULT NULL,
  `supplierStatus` varchar(32) DEFAULT NULL,
  `supplierPurchasePrice` decimal(12,4) DEFAULT NULL,
  `purchaseUnit` varchar(32) DEFAULT NULL,
  `moq` decimal(12,3) DEFAULT NULL,
  `leadTimeDays` int(11) DEFAULT NULL,
  `status` varchar(20) DEFAULT 'valid' COMMENT 'valid/invalid',
  `enteredAt` datetime DEFAULT NULL COMMENT '入池时间',
  `enteredBy` varchar(50) DEFAULT NULL COMMENT '入池操作人',
  `productAuditBy` varchar(50) DEFAULT NULL,
  `productAuditAt` datetime DEFAULT NULL,
  `f_creator_time` datetime DEFAULT NULL,
  `f_creator_user_id` varchar(50) DEFAULT NULL,
  `f_last_modify_time` datetime DEFAULT NULL,
  `f_last_modify_user_id` varchar(50) DEFAULT NULL,
  `f_tenant_id` varchar(50) DEFAULT NULL,
  `f_sort_code` bigint(20) DEFAULT 0,
  PRIMARY KEY (`f_id`),
  UNIQUE KEY `uk_pre_coop_product_supplier` (`productId`,`supplierId`),
  KEY `idx_pre_coop_supplier` (`supplierId`),
  KEY `idx_pre_coop_status` (`status`),
  KEY `idx_pre_coop_sku` (`skuCode`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='预合作商品（双审核入池）';
