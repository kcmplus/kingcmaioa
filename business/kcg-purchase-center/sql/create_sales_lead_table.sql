-- ============================================================
-- 销售线索表（轻量填表，与需求单 mt_kcg_clue_order 隔离）
-- 库：kingcmaioa_v7
-- 单号：SL-yyyyMM-xxxx
-- ============================================================

USE `kingcmaioa_v7`;

CREATE TABLE IF NOT EXISTS mt_kcg_sales_lead (
  f_id VARCHAR(50) PRIMARY KEY,
  leadNo VARCHAR(64) NOT NULL COMMENT '线索单号 SL-yyyyMM-xxxx',
  productName VARCHAR(200) NOT NULL COMMENT '商品名称（手填）',
  spec VARCHAR(200) NULL COMMENT '规格',
  price DECIMAL(18,4) NULL COMMENT '价格',
  photoFiles MEDIUMTEXT NULL COMMENT '照片 JSON（upload-img）',
  remark VARCHAR(1000) NULL COMMENT '备注说明',
  usedInPo TINYINT NOT NULL DEFAULT 0 COMMENT '预留：是否已用于采购单 0否1是',
  f_creator_user_id VARCHAR(50) NULL,
  f_creator_time DATETIME NULL,
  f_last_modify_user_id VARCHAR(50) NULL,
  f_last_modify_time DATETIME NULL,
  f_tenant_id VARCHAR(50) NULL,
  UNIQUE KEY uk_sales_lead_no (leadNo),
  KEY idx_sales_lead_creator_time (f_creator_time),
  KEY idx_sales_lead_product (productName)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='KCG销售线索表单';
