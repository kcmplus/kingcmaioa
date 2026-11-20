-- ============================================================
-- 商品中心 · 供应商与采购价格子表
-- 库：kingcmaioa_v7
-- 主表：mt_kcg_product.f_id  ←  f_foreign_id
-- ============================================================

CREATE TABLE IF NOT EXISTS `mt_kcg_product_supplier` (
  `f_id` varchar(50) NOT NULL COMMENT '主键',
  `f_foreign_id` varchar(50) DEFAULT NULL COMMENT '商品ID',
  `supplierId` varchar(50) DEFAULT NULL COMMENT '供应商ID',
  `supplierCode` varchar(32) DEFAULT NULL COMMENT '供应商编码',
  `supplierName` varchar(100) DEFAULT NULL COMMENT '供应商名称',
  `supplierProductCode` varchar(64) DEFAULT NULL COMMENT '供应商商品编码',
  `supplierStyleCode` varchar(64) DEFAULT NULL COMMENT '供应商款式编码',
  `supplierPurchasePrice` decimal(12,4) DEFAULT NULL COMMENT '含税采购价',
  `supplierCaseQty` decimal(12,3) DEFAULT NULL COMMENT '装箱数/单位换算量',
  `moq` decimal(12,3) DEFAULT NULL COMMENT '最小起订量',
  `purchaseMultiple` decimal(12,3) DEFAULT NULL COMMENT '采购倍数',
  `leadTimeDays` int(11) DEFAULT NULL COMMENT '供货周期(天)',
  `taxRate` decimal(5,2) DEFAULT NULL COMMENT '税率',
  `isDefaultSupplier` int(11) DEFAULT 0 COMMENT '是否默认供应商 1是0否',
  `tierStartQty` decimal(12,3) DEFAULT NULL COMMENT '阶梯起订数量',
  `tierEndQty` decimal(12,3) DEFAULT NULL COMMENT '阶梯截止数量',
  `tierPurchasePrice` decimal(12,4) DEFAULT NULL COMMENT '阶梯采购价',
  `priceEffectiveDate` date DEFAULT NULL COMMENT '价格生效日',
  `priceExpiryDate` date DEFAULT NULL COMMENT '价格失效日',
  `purchaseUnit` varchar(32) DEFAULT NULL COMMENT '采购单位',
  `taxInclusive` varchar(20) DEFAULT '含税' COMMENT '含税标识',
  `quoteNo` varchar(64) DEFAULT NULL COMMENT '报价单号',
  `quoteFile` longtext COMMENT '报价附件JSON',
  `purchaseRemark` varchar(500) DEFAULT NULL COMMENT '采购备注',
  `f_tenant_id` varchar(50) DEFAULT NULL,
  `f_sort_code` bigint(20) DEFAULT 0,
  PRIMARY KEY (`f_id`),
  KEY `idx_product_supplier_fk` (`f_foreign_id`),
  KEY `idx_product_supplier_sid` (`supplierId`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='商品-供应商采购价格';
