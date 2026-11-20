-- 商品中心字段补齐（MySQL 5.7+ 兼容：若列已存在会报 Duplicate column，可忽略）
ALTER TABLE `mt_kcg_product` ADD COLUMN `shortName` varchar(40) DEFAULT NULL COMMENT '商品简称';
ALTER TABLE `mt_kcg_product` ADD COLUMN `materialType` varchar(20) DEFAULT 'finished' COMMENT '商品属性';
ALTER TABLE `mt_kcg_product` ADD COLUMN `category3` varchar(64) DEFAULT NULL COMMENT '三级类目';
ALTER TABLE `mt_kcg_product` ADD COLUMN `virtualCategory` varchar(200) DEFAULT NULL COMMENT '虚拟分类';
ALTER TABLE `mt_kcg_product` ADD COLUMN `productSeries` varchar(64) DEFAULT NULL COMMENT '系列/产品线';
ALTER TABLE `mt_kcg_product` ADD COLUMN `productTags` varchar(300) DEFAULT NULL COMMENT '商品标签';
ALTER TABLE `mt_kcg_product` ADD COLUMN `marketPrice` decimal(12,2) DEFAULT NULL COMMENT '市场/品牌价';
ALTER TABLE `mt_kcg_product` ADD COLUMN `costPrice` decimal(12,4) DEFAULT NULL COMMENT '成本价';
ALTER TABLE `mt_kcg_product` ADD COLUMN `protectedPrice` decimal(12,2) DEFAULT NULL COMMENT '保价金额';
ALTER TABLE `mt_kcg_product` ADD COLUMN `currency` char(3) DEFAULT 'CNY' COMMENT '币种';
ALTER TABLE `mt_kcg_product` ADD COLUMN `orderRemark` varchar(200) DEFAULT NULL COMMENT '订单留言备注';
ALTER TABLE `mt_kcg_product` ADD COLUMN `internalRemark` varchar(500) DEFAULT NULL COMMENT '内部备注';
