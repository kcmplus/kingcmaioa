-- ============================================================
-- 商品中心 · 字段清单补齐（主表加列 + 子表）
-- 库：kingcmaioa_v7
-- 说明：已存在列跳过（由部署脚本判断）；本文件供手工对照
-- ============================================================

-- ---------- 主表新增列（若 Duplicate column 可忽略）----------
ALTER TABLE `mt_kcg_product` ADD COLUMN `colorSpec` varchar(100) DEFAULT NULL COMMENT '颜色及规格';
ALTER TABLE `mt_kcg_product` ADD COLUMN `salesUnit` varchar(16) DEFAULT NULL COMMENT '销售单位';
ALTER TABLE `mt_kcg_product` ADD COLUMN `purchaseUnit` varchar(16) DEFAULT NULL COMMENT '采购单位';
ALTER TABLE `mt_kcg_product` ADD COLUMN `netWeight` decimal(10,3) DEFAULT NULL COMMENT '净重kg';
ALTER TABLE `mt_kcg_product` ADD COLUMN `lengthCm` decimal(10,2) DEFAULT NULL COMMENT '长cm';
ALTER TABLE `mt_kcg_product` ADD COLUMN `widthCm` decimal(10,2) DEFAULT NULL COMMENT '宽cm';
ALTER TABLE `mt_kcg_product` ADD COLUMN `heightCm` decimal(10,2) DEFAULT NULL COMMENT '高cm';
ALTER TABLE `mt_kcg_product` ADD COLUMN `volumeCm3` decimal(16,2) DEFAULT NULL COMMENT '体积cm3';
ALTER TABLE `mt_kcg_product` ADD COLUMN `mainImage` longtext COMMENT '商品主图';
ALTER TABLE `mt_kcg_product` ADD COLUMN `galleryImages` longtext COMMENT '轮播图JSON';
ALTER TABLE `mt_kcg_product` ADD COLUMN `packageImage` longtext COMMENT '包装图';
ALTER TABLE `mt_kcg_product` ADD COLUMN `inspectionReport` longtext COMMENT '检测报告';
ALTER TABLE `mt_kcg_product` ADD COLUMN `certificateFile` longtext COMMENT '合格证';
ALTER TABLE `mt_kcg_product` ADD COLUMN `shelfLifeUnit` varchar(10) DEFAULT NULL COMMENT '保质期单位';
ALTER TABLE `mt_kcg_product` ADD COLUMN `stopSaleDays` int(11) DEFAULT NULL COMMENT '禁售剩余天数';
ALTER TABLE `mt_kcg_product` ADD COLUMN `stopReceiveDays` int(11) DEFAULT NULL COMMENT '禁收剩余天数';
ALTER TABLE `mt_kcg_product` ADD COLUMN `storageTempMin` decimal(5,1) DEFAULT NULL COMMENT '存储温度下限';
ALTER TABLE `mt_kcg_product` ADD COLUMN `storageTempMax` decimal(5,1) DEFAULT NULL COMMENT '存储温度上限';
ALTER TABLE `mt_kcg_product` ADD COLUMN `manufacturer` varchar(150) DEFAULT NULL COMMENT '生产厂家';
ALTER TABLE `mt_kcg_product` ADD COLUMN `productionLicenseNo` varchar(64) DEFAULT NULL COMMENT '生产许可证号';
ALTER TABLE `mt_kcg_product` ADD COLUMN `ingredients` text COMMENT '配料表';
ALTER TABLE `mt_kcg_product` ADD COLUMN `allergenInfo` varchar(500) DEFAULT NULL COMMENT '过敏原';
ALTER TABLE `mt_kcg_product` ADD COLUMN `productionDateManaged` int(11) DEFAULT 0 COMMENT '生产日期管理';
ALTER TABLE `mt_kcg_product` ADD COLUMN `inventorySyncEnabled` int(11) DEFAULT 0 COMMENT '库存同步';
ALTER TABLE `mt_kcg_product` ADD COLUMN `inventorySyncRule` varchar(64) DEFAULT NULL COMMENT '同步规则';
ALTER TABLE `mt_kcg_product` ADD COLUMN `inventorySyncRatio` decimal(5,2) DEFAULT NULL COMMENT '同步比例';
ALTER TABLE `mt_kcg_product` ADD COLUMN `channelSafetyDeduction` decimal(12,3) DEFAULT NULL COMMENT '渠道安全扣减';
ALTER TABLE `mt_kcg_product` ADD COLUMN `presaleEnabled` int(11) DEFAULT 0 COMMENT '允许预售';
ALTER TABLE `mt_kcg_product` ADD COLUMN `presaleStartAt` datetime DEFAULT NULL COMMENT '预售开始';
ALTER TABLE `mt_kcg_product` ADD COLUMN `presaleEndAt` datetime DEFAULT NULL COMMENT '预售结束';
ALTER TABLE `mt_kcg_product` ADD COLUMN `expectedArrivalDate` date DEFAULT NULL COMMENT '预计到货';
ALTER TABLE `mt_kcg_product` ADD COLUMN `presaleTotalQty` decimal(14,3) DEFAULT NULL COMMENT '预售总量';
ALTER TABLE `mt_kcg_product` ADD COLUMN `presaleQty3d` decimal(14,3) DEFAULT NULL COMMENT '3天预售量';
ALTER TABLE `mt_kcg_product` ADD COLUMN `presaleQty7d` decimal(14,3) DEFAULT NULL COMMENT '7天预售量';
ALTER TABLE `mt_kcg_product` ADD COLUMN `presaleQty15d` decimal(14,3) DEFAULT NULL COMMENT '15天预售量';
ALTER TABLE `mt_kcg_product` ADD COLUMN `presaleQty30d` decimal(14,3) DEFAULT NULL COMMENT '30天预售量';
ALTER TABLE `mt_kcg_product` ADD COLUMN `presaleQty45d` decimal(14,3) DEFAULT NULL COMMENT '45天预售量';
ALTER TABLE `mt_kcg_product` ADD COLUMN `defaultZoneId` varchar(64) DEFAULT NULL COMMENT '默认库区';
ALTER TABLE `mt_kcg_product` ADD COLUMN `defaultLocationId` varchar(64) DEFAULT NULL COMMENT '默认库位';
ALTER TABLE `mt_kcg_product` ADD COLUMN `pickingLocationId` varchar(64) DEFAULT NULL COMMENT '拣货位';
ALTER TABLE `mt_kcg_product` ADD COLUMN `replenishmentLocationId` varchar(64) DEFAULT NULL COMMENT '补货位';
ALTER TABLE `mt_kcg_product` ADD COLUMN `maxLocationQty` decimal(14,3) DEFAULT NULL COMMENT '最大库容';
ALTER TABLE `mt_kcg_product` ADD COLUMN `minReplenishQty` decimal(14,3) DEFAULT NULL COMMENT '最小补货量';
ALTER TABLE `mt_kcg_product` ADD COLUMN `mixedStorageAllowed` int(11) DEFAULT 0 COMMENT '混放允许';
ALTER TABLE `mt_kcg_product` ADD COLUMN `productStatus` varchar(10) DEFAULT 'enabled' COMMENT '商品状态';
ALTER TABLE `mt_kcg_product` ADD COLUMN `purchaseStatus` varchar(12) DEFAULT 'enabled' COMMENT '采购状态';
ALTER TABLE `mt_kcg_product` ADD COLUMN `allowNegativeStock` int(11) DEFAULT 0 COMMENT '允许负库存';
ALTER TABLE `mt_kcg_product` ADD COLUMN `returnable` int(11) DEFAULT 1 COMMENT '允许退货';
ALTER TABLE `mt_kcg_product` ADD COLUMN `breakBulkAllowed` int(11) DEFAULT 0 COMMENT '允许拆零';
ALTER TABLE `mt_kcg_product` ADD COLUMN `serialManaged` int(11) DEFAULT 0 COMMENT '序列号管理';
ALTER TABLE `mt_kcg_product` ADD COLUMN `weightedProduct` int(11) DEFAULT 0 COMMENT '称重商品';
ALTER TABLE `mt_kcg_product` ADD COLUMN `attributeTemplateId` varchar(64) DEFAULT NULL COMMENT '属性模板';
ALTER TABLE `mt_kcg_product` ADD COLUMN `attributeJson` longtext COMMENT '类目属性JSON';

-- ---------- 条码子表扩展 ----------
ALTER TABLE `mt_kcg_product_barcode` ADD COLUMN `packageLevel` varchar(16) DEFAULT NULL COMMENT '包装层级';
ALTER TABLE `mt_kcg_product_barcode` ADD COLUMN `parentPackageUnit` varchar(16) DEFAULT NULL COMMENT '上级包装单位';
ALTER TABLE `mt_kcg_product_barcode` ADD COLUMN `conversionQty` decimal(12,3) DEFAULT NULL COMMENT '换算数量';
ALTER TABLE `mt_kcg_product_barcode` ADD COLUMN `isPrimaryBarcode` int(11) DEFAULT 0 COMMENT '主条码';
ALTER TABLE `mt_kcg_product_barcode` ADD COLUMN `barcodeStatus` int(11) DEFAULT 1 COMMENT '启用状态';

-- ---------- 阶梯价子表 ----------
CREATE TABLE IF NOT EXISTS `mt_kcg_product_supplier_tier` (
  `f_id` varchar(50) NOT NULL,
  `f_foreign_id` varchar(50) DEFAULT NULL COMMENT '供应商关系行ID',
  `productId` varchar(50) DEFAULT NULL COMMENT '商品ID',
  `tierStartQty` decimal(12,3) DEFAULT NULL,
  `tierEndQty` decimal(12,3) DEFAULT NULL,
  `tierPurchasePrice` decimal(12,4) DEFAULT NULL,
  `priceEffectiveDate` date DEFAULT NULL,
  `priceExpiryDate` date DEFAULT NULL,
  `f_tenant_id` varchar(50) DEFAULT NULL,
  `f_sort_code` bigint(20) DEFAULT 0,
  PRIMARY KEY (`f_id`),
  KEY `idx_pst_fk` (`f_foreign_id`),
  KEY `idx_pst_pid` (`productId`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='商品供应商阶梯价';

-- ---------- 分仓库存子表 ----------
CREATE TABLE IF NOT EXISTS `mt_kcg_product_warehouse` (
  `f_id` varchar(50) NOT NULL,
  `f_foreign_id` varchar(50) DEFAULT NULL COMMENT '商品ID',
  `warehouseId` varchar(64) DEFAULT NULL COMMENT '仓库',
  `warehouseName` varchar(100) DEFAULT NULL,
  `actualStock` decimal(14,3) DEFAULT NULL COMMENT '实际库存只读占位',
  `virtualStock` decimal(14,3) DEFAULT NULL,
  `safetyStockMin` decimal(14,3) DEFAULT NULL,
  `safetyStockMax` decimal(14,3) DEFAULT NULL,
  `safetyDaysMin` int(11) DEFAULT NULL,
  `safetyDaysMax` int(11) DEFAULT NULL,
  `f_tenant_id` varchar(50) DEFAULT NULL,
  `f_sort_code` bigint(20) DEFAULT 0,
  PRIMARY KEY (`f_id`),
  KEY `idx_pw_fk` (`f_foreign_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='商品分仓库存设置';
