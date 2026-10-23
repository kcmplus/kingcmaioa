-- ============================================================
-- 采购中心 · 主表/明细字段补齐（幂等：列已存在可忽略 Duplicate column）
-- 库：kingcmaioa_v7
-- ============================================================

-- ---------- 主表扩展 ----------
ALTER TABLE `mt_kcg_purchase` ADD COLUMN `poScene` varchar(32) DEFAULT NULL COMMENT '采购场景';
ALTER TABLE `mt_kcg_purchase` ADD COLUMN `sourceType` varchar(32) DEFAULT NULL COMMENT '来源类型';
ALTER TABLE `mt_kcg_purchase` ADD COLUMN `sourceNo` varchar(64) DEFAULT NULL COMMENT '来源单号';
ALTER TABLE `mt_kcg_purchase` ADD COLUMN `purchaseType` varchar(32) DEFAULT NULL COMMENT '国内外采购类型';
ALTER TABLE `mt_kcg_purchase` ADD COLUMN `productSummary` varchar(255) DEFAULT NULL COMMENT '商品摘要';
ALTER TABLE `mt_kcg_purchase` ADD COLUMN `customerStoreSummary` varchar(255) DEFAULT NULL COMMENT '关联客户门店摘要';
ALTER TABLE `mt_kcg_purchase` ADD COLUMN `totalQty` decimal(18,2) DEFAULT NULL COMMENT '采购总数量';
ALTER TABLE `mt_kcg_purchase` ADD COLUMN `originPoId` varchar(50) DEFAULT NULL COMMENT '补货来源采购单ID';
ALTER TABLE `mt_kcg_purchase` ADD COLUMN `originPoNo` varchar(64) DEFAULT NULL COMMENT '补货来源采购单号';

ALTER TABLE `mt_kcg_purchase` ADD COLUMN `firstLegStatus` varchar(32) DEFAULT NULL COMMENT '头程状态';
ALTER TABLE `mt_kcg_purchase` ADD COLUMN `shipStatus` varchar(32) DEFAULT NULL COMMENT '发货状态';
ALTER TABLE `mt_kcg_purchase` ADD COLUMN `receiveStatus` varchar(32) DEFAULT NULL COMMENT '收货状态';
ALTER TABLE `mt_kcg_purchase` ADD COLUMN `qcStatus` varchar(32) DEFAULT NULL COMMENT '质检状态';

ALTER TABLE `mt_kcg_purchase` ADD COLUMN `goodsAmount` decimal(18,2) DEFAULT NULL COMMENT '货款金额';
ALTER TABLE `mt_kcg_purchase` ADD COLUMN `supplierDiscount` decimal(18,2) DEFAULT NULL COMMENT '供应商折扣';
ALTER TABLE `mt_kcg_purchase` ADD COLUMN `domesticPickupFee` decimal(18,2) DEFAULT NULL COMMENT '国内提货费';
ALTER TABLE `mt_kcg_purchase` ADD COLUMN `domesticShipFee` decimal(18,2) DEFAULT NULL COMMENT '国内运费';
ALTER TABLE `mt_kcg_purchase` ADD COLUMN `firstLegFee` decimal(18,2) DEFAULT NULL COMMENT '预估头程费';
ALTER TABLE `mt_kcg_purchase` ADD COLUMN `insuranceFee` decimal(18,2) DEFAULT NULL COMMENT '保险报关费';
ALTER TABLE `mt_kcg_purchase` ADD COLUMN `otherFee` decimal(18,2) DEFAULT NULL COMMENT '其他费用';
ALTER TABLE `mt_kcg_purchase` ADD COLUMN `paidAmount` decimal(18,2) DEFAULT NULL COMMENT '已付金额';
ALTER TABLE `mt_kcg_purchase` ADD COLUMN `payStatus` varchar(32) DEFAULT NULL COMMENT '付款状态';

ALTER TABLE `mt_kcg_purchase` ADD COLUMN `domesticTrackingNo` varchar(128) DEFAULT NULL COMMENT '国内运单号';
ALTER TABLE `mt_kcg_purchase` ADD COLUMN `firstLegNo` varchar(128) DEFAULT NULL COMMENT '头程物流单号';
ALTER TABLE `mt_kcg_purchase` ADD COLUMN `shipMethod` varchar(64) DEFAULT NULL COMMENT '运输方式';
ALTER TABLE `mt_kcg_purchase` ADD COLUMN `pol` varchar(64) DEFAULT NULL COMMENT '起运港';
ALTER TABLE `mt_kcg_purchase` ADD COLUMN `pod` varchar(64) DEFAULT NULL COMMENT '目的港';
ALTER TABLE `mt_kcg_purchase` ADD COLUMN `bookingNo` varchar(64) DEFAULT NULL COMMENT '订舱号';
ALTER TABLE `mt_kcg_purchase` ADD COLUMN `blNo` varchar(64) DEFAULT NULL COMMENT '提单号';
ALTER TABLE `mt_kcg_purchase` ADD COLUMN `etd` datetime DEFAULT NULL COMMENT '预计开船';
ALTER TABLE `mt_kcg_purchase` ADD COLUMN `eta` datetime DEFAULT NULL COMMENT '预计到港';
ALTER TABLE `mt_kcg_purchase` ADD COLUMN `estInboundDate` datetime DEFAULT NULL COMMENT '预计入库';
ALTER TABLE `mt_kcg_purchase` ADD COLUMN `pickupAddress` varchar(255) DEFAULT NULL COMMENT '提货地址';
ALTER TABLE `mt_kcg_purchase` ADD COLUMN `consolWarehouse` varchar(128) DEFAULT NULL COMMENT '集货仓';
ALTER TABLE `mt_kcg_purchase` ADD COLUMN `currentNode` varchar(64) DEFAULT NULL COMMENT '当前物流节点';

ALTER TABLE `mt_kcg_purchase` ADD COLUMN `expectQty` decimal(18,2) DEFAULT NULL COMMENT '应收数量';
ALTER TABLE `mt_kcg_purchase` ADD COLUMN `receivedQtyTotal` decimal(18,2) DEFAULT NULL COMMENT '已收数量合计';
ALTER TABLE `mt_kcg_purchase` ADD COLUMN `diffQty` decimal(18,2) DEFAULT NULL COMMENT '差异数量';
ALTER TABLE `mt_kcg_purchase` ADD COLUMN `qcRemark` varchar(500) DEFAULT NULL COMMENT '质检说明';

-- ---------- 明细扩展 ----------
ALTER TABLE `mt_kcg_purchase_item` ADD COLUMN `productNameEn` varchar(255) DEFAULT NULL COMMENT '英文名';
ALTER TABLE `mt_kcg_purchase_item` ADD COLUMN `upcCode` varchar(64) DEFAULT NULL COMMENT 'UPC';
ALTER TABLE `mt_kcg_purchase_item` ADD COLUMN `specModel` varchar(128) DEFAULT NULL COMMENT '规格';
ALTER TABLE `mt_kcg_purchase_item` ADD COLUMN `targetWarehouse` varchar(64) DEFAULT NULL COMMENT '目标仓';
ALTER TABLE `mt_kcg_purchase_item` ADD COLUMN `suggestQty` decimal(18,2) DEFAULT NULL COMMENT '建议补货量';
ALTER TABLE `mt_kcg_purchase_item` ADD COLUMN `availableQty` decimal(18,2) DEFAULT NULL COMMENT '当前可用库存';
ALTER TABLE `mt_kcg_purchase_item` ADD COLUMN `demandQty` decimal(18,2) DEFAULT NULL COMMENT '门店需求量';
