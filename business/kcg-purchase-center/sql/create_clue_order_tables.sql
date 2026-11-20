-- ============================================================
-- 线索订单表（完整建表，可重复执行）
-- 库：kingcmaioa_v7
-- ============================================================

CREATE TABLE IF NOT EXISTS mt_kcg_clue_order (
  f_id VARCHAR(50) PRIMARY KEY,
  orderNo VARCHAR(64) NOT NULL,
  creatorName VARCHAR(100) NULL,
  purpose VARCHAR(200) NULL COMMENT '需求用途',
  expectArriveDate DATE NULL COMMENT '希望到仓时间',
  researchNote TEXT NULL,
  researchSource VARCHAR(500) NULL COMMENT '信息来源',
  listReason VARCHAR(500) NULL COMMENT '建议上架理由',
  targetPriceRef VARCHAR(200) NULL COMMENT '目标售价参考',
  attachFiles MEDIUMTEXT NULL COMMENT '调研附件JSON',
  auditStatus VARCHAR(32) DEFAULT 'draft',
  purchaseLink VARCHAR(200) NULL COMMENT '采购关联文案',
  auditHistory TEXT NULL,
  f_creator_time DATETIME NULL,
  f_tenant_id VARCHAR(50) NULL,
  UNIQUE KEY uk_clue_no (orderNo)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='KCG线索订单';

CREATE TABLE IF NOT EXISTS mt_kcg_clue_order_line (
  f_id VARCHAR(50) PRIMARY KEY,
  orderId VARCHAR(50) NOT NULL,
  productId VARCHAR(50) NULL,
  skuCode VARCHAR(64) NULL,
  productName VARCHAR(200) NULL,
  packSpec VARCHAR(100) NULL,
  qty DECIMAL(18,3) NULL,
  refPrice DECIMAL(18,4) NULL,
  currency VARCHAR(10) NULL DEFAULT 'CNY',
  marketNote VARCHAR(500) NULL,
  supplierId VARCHAR(50) NULL,
  supplierName VARCHAR(200) NULL,
  purchaseUnit VARCHAR(32) NULL,
  purchasedQty DECIMAL(18,3) NULL DEFAULT 0,
  KEY idx_clue_line_order (orderId)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='KCG线索订单明细';

-- 旧库补列（列已存在会报错，可忽略）
-- ALTER TABLE mt_kcg_clue_order ADD COLUMN purpose VARCHAR(200) NULL;
-- ALTER TABLE mt_kcg_clue_order ADD COLUMN expectArriveDate DATE NULL;
-- ALTER TABLE mt_kcg_clue_order ADD COLUMN researchSource VARCHAR(500) NULL;
-- ALTER TABLE mt_kcg_clue_order ADD COLUMN listReason VARCHAR(500) NULL;
-- ALTER TABLE mt_kcg_clue_order ADD COLUMN targetPriceRef VARCHAR(200) NULL;
-- ALTER TABLE mt_kcg_clue_order ADD COLUMN purchaseLink VARCHAR(200) NULL;
-- ALTER TABLE mt_kcg_clue_order_line ADD COLUMN productName VARCHAR(200) NULL;
-- ALTER TABLE mt_kcg_clue_order_line ADD COLUMN packSpec VARCHAR(100) NULL;
-- ALTER TABLE mt_kcg_clue_order_line ADD COLUMN refPrice DECIMAL(18,4) NULL;
-- ALTER TABLE mt_kcg_clue_order_line ADD COLUMN currency VARCHAR(10) NULL;
-- ALTER TABLE mt_kcg_clue_order_line ADD COLUMN marketNote VARCHAR(500) NULL;
-- ALTER TABLE mt_kcg_clue_order_line ADD COLUMN purchaseUnit VARCHAR(32) NULL;
-- ALTER TABLE mt_kcg_clue_order_line ADD COLUMN purchasedQty DECIMAL(18,3) NULL DEFAULT 0;
