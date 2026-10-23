-- ============================================================
-- 采购中心 · 子表：门店需求 / 付款 / 附件
-- 库：kingcmaioa_v7
-- ============================================================

CREATE TABLE IF NOT EXISTS `mt_kcg_purchase_store` (
  `f_id` varchar(50) NOT NULL,
  `f_foreign_id` varchar(50) DEFAULT NULL COMMENT '采购单ID',
  `customerId` varchar(50) DEFAULT NULL COMMENT '客户ID',
  `customerName` varchar(200) DEFAULT NULL COMMENT '客户账户',
  `storeId` varchar(50) DEFAULT NULL COMMENT '门店ID',
  `storeName` varchar(200) DEFAULT NULL COMMENT '门店',
  `storeRegion` varchar(100) DEFAULT NULL COMMENT '区域',
  `demandType` varchar(32) DEFAULT NULL COMMENT '需求类型',
  `relatedSoNo` varchar(64) DEFAULT NULL COMMENT '关联销售订单号',
  `demandQty` decimal(18,2) DEFAULT NULL COMMENT '需求箱数',
  `requireDate` datetime DEFAULT NULL COMMENT '要求到货日',
  `allocWarehouse` varchar(64) DEFAULT NULL COMMENT '分配仓',
  `lineRemark` varchar(500) DEFAULT NULL COMMENT '备注',
  `f_tenant_id` varchar(50) DEFAULT NULL,
  `f_sort_code` bigint(20) DEFAULT 0,
  PRIMARY KEY (`f_id`),
  KEY `idx_ps_fk` (`f_foreign_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='采购单关联门店需求';

CREATE TABLE IF NOT EXISTS `mt_kcg_purchase_pay` (
  `f_id` varchar(50) NOT NULL,
  `f_foreign_id` varchar(50) DEFAULT NULL COMMENT '采购单ID',
  `payNo` varchar(64) DEFAULT NULL COMMENT '付款单号',
  `payDate` datetime DEFAULT NULL COMMENT '付款日期',
  `payType` varchar(32) DEFAULT NULL COMMENT '付款类型',
  `payAmount` decimal(18,2) DEFAULT NULL COMMENT '金额',
  `currency` varchar(16) DEFAULT NULL COMMENT '币种',
  `payMethod` varchar(64) DEFAULT NULL COMMENT '付款方式',
  `payStatus` varchar(32) DEFAULT NULL COMMENT '状态',
  `voucherFile` varchar(500) DEFAULT NULL COMMENT '凭证',
  `f_tenant_id` varchar(50) DEFAULT NULL,
  `f_sort_code` bigint(20) DEFAULT 0,
  PRIMARY KEY (`f_id`),
  KEY `idx_pp_fk` (`f_foreign_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='采购单付款记录';

CREATE TABLE IF NOT EXISTS `mt_kcg_purchase_attach` (
  `f_id` varchar(50) NOT NULL,
  `f_foreign_id` varchar(50) DEFAULT NULL COMMENT '采购单ID',
  `fileName` varchar(255) DEFAULT NULL COMMENT '文件名称',
  `fileType` varchar(32) DEFAULT NULL COMMENT '文件类型',
  `fileUrl` varchar(1000) DEFAULT NULL COMMENT '文件地址',
  `uploader` varchar(64) DEFAULT NULL COMMENT '上传人',
  `uploadTime` datetime DEFAULT NULL COMMENT '上传时间',
  `f_tenant_id` varchar(50) DEFAULT NULL,
  `f_sort_code` bigint(20) DEFAULT 0,
  PRIMARY KEY (`f_id`),
  KEY `idx_pa_fk` (`f_foreign_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='采购单附件';
