-- KCG V1.0 全链路补表：线索池/线索订单/国内收货/头程/美国仓批次/费用分摊/销售财务
CREATE TABLE IF NOT EXISTS mt_kcg_clue_pool (
  f_id VARCHAR(50) PRIMARY KEY, productId VARCHAR(50) NOT NULL, skuCode VARCHAR(64),
  productName VARCHAR(200), brand VARCHAR(100), supplierName VARCHAR(200),
  purchasePrice DECIMAL(18,4), specModel VARCHAR(200), mainImage TEXT,
  syncStatus VARCHAR(32) DEFAULT 'synced', syncTime DATETIME, f_tenant_id VARCHAR(50),
  UNIQUE KEY uk_clue_product (productId)
);
CREATE TABLE IF NOT EXISTS mt_kcg_clue_order (
  f_id VARCHAR(50) PRIMARY KEY, orderNo VARCHAR(64) NOT NULL, creatorName VARCHAR(100),
  researchNote TEXT, attachFiles TEXT, auditStatus VARCHAR(32) DEFAULT 'draft',
  auditHistory TEXT, f_creator_time DATETIME, f_tenant_id VARCHAR(50),
  UNIQUE KEY uk_clue_no (orderNo)
);
CREATE TABLE IF NOT EXISTS mt_kcg_clue_order_line (
  f_id VARCHAR(50) PRIMARY KEY, orderId VARCHAR(50) NOT NULL, productId VARCHAR(50),
  skuCode VARCHAR(64), qty DECIMAL(18,3), supplierId VARCHAR(50), supplierName VARCHAR(200),
  KEY idx_clue_line_order (orderId)
);
CREATE TABLE IF NOT EXISTS mt_kcg_domestic_receipt (
  f_id VARCHAR(50) PRIMARY KEY, purchaseId VARCHAR(50), purchaseNo VARCHAR(64),
  productId VARCHAR(50), skuCode VARCHAR(64), receivedQty DECIMAL(18,3),
  cartonCount INT, grossWeight DECIMAL(18,3), volumeCbm DECIMAL(18,4),
  cartonMark VARCHAR(200), f_creator_time DATETIME, f_tenant_id VARCHAR(50)
);
CREATE TABLE IF NOT EXISTS mt_kcg_first_mile (
  f_id VARCHAR(50) PRIMARY KEY, shipNo VARCHAR(64) NOT NULL, fromWarehouse VARCHAR(100),
  toWarehouse VARCHAR(100), forwarder VARCHAR(200), pol VARCHAR(100), pod VARCHAR(100),
  etd DATE, eta DATE, blNo VARCHAR(100), estFee DECIMAL(18,2), status VARCHAR(32) DEFAULT 'draft',
  f_tenant_id VARCHAR(50), UNIQUE KEY uk_fm_no (shipNo)
);
CREATE TABLE IF NOT EXISTS mt_kcg_freight_expense (
  f_id VARCHAR(50) PRIMARY KEY, shipId VARCHAR(50) NOT NULL, feeItem VARCHAR(100),
  actualAmount DECIMAL(18,2), currency VARCHAR(10) DEFAULT 'CNY', exchangeRate DECIMAL(12,6) DEFAULT 1,
  baseType VARCHAR(32), billFile TEXT, confirmed TINYINT DEFAULT 0,
  KEY idx_exp_ship (shipId)
);
-- 美国仓批次扩展字段(MySQL 5.7/8.0 通用幂等写法)
DELIMITER $$
DROP PROCEDURE IF EXISTS kcg_add_overseas_cols$$
CREATE PROCEDURE kcg_add_overseas_cols()
BEGIN
  DECLARE n INT DEFAULT 0;
  SELECT COUNT(*) INTO n FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='mt_kcg_overseas_stock' AND COLUMN_NAME='expectQty';
  IF n=0 THEN ALTER TABLE mt_kcg_overseas_stock ADD COLUMN expectQty DECIMAL(18,3) NULL; END IF;
  SELECT COUNT(*) INTO n FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='mt_kcg_overseas_stock' AND COLUMN_NAME='actualQty';
  IF n=0 THEN ALTER TABLE mt_kcg_overseas_stock ADD COLUMN actualQty DECIMAL(18,3) NULL; END IF;
  SELECT COUNT(*) INTO n FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='mt_kcg_overseas_stock' AND COLUMN_NAME='intactQty';
  IF n=0 THEN ALTER TABLE mt_kcg_overseas_stock ADD COLUMN intactQty DECIMAL(18,3) NULL; END IF;
  SELECT COUNT(*) INTO n FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='mt_kcg_overseas_stock' AND COLUMN_NAME='damageQty';
  IF n=0 THEN ALTER TABLE mt_kcg_overseas_stock ADD COLUMN damageQty DECIMAL(18,3) NULL; END IF;
  SELECT COUNT(*) INTO n FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='mt_kcg_overseas_stock' AND COLUMN_NAME='shortageQty';
  IF n=0 THEN ALTER TABLE mt_kcg_overseas_stock ADD COLUMN shortageQty DECIMAL(18,3) NULL; END IF;
  SELECT COUNT(*) INTO n FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='mt_kcg_overseas_stock' AND COLUMN_NAME='batchNo';
  IF n=0 THEN ALTER TABLE mt_kcg_overseas_stock ADD COLUMN batchNo VARCHAR(64) NULL; END IF;
  SELECT COUNT(*) INTO n FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='mt_kcg_overseas_stock' AND COLUMN_NAME='productionDate';
  IF n=0 THEN ALTER TABLE mt_kcg_overseas_stock ADD COLUMN productionDate DATE NULL; END IF;
  SELECT COUNT(*) INTO n FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='mt_kcg_overseas_stock' AND COLUMN_NAME='expiryDate';
  IF n=0 THEN ALTER TABLE mt_kcg_overseas_stock ADD COLUMN expiryDate DATE NULL; END IF;
  SELECT COUNT(*) INTO n FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='mt_kcg_overseas_stock' AND COLUMN_NAME='locationCode';
  IF n=0 THEN ALTER TABLE mt_kcg_overseas_stock ADD COLUMN locationCode VARCHAR(64) NULL; END IF;
  SELECT COUNT(*) INTO n FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='mt_kcg_overseas_stock' AND COLUMN_NAME='originUnitPrice';
  IF n=0 THEN ALTER TABLE mt_kcg_overseas_stock ADD COLUMN originUnitPrice DECIMAL(18,4) NULL; END IF;
  SELECT COUNT(*) INTO n FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='mt_kcg_overseas_stock' AND COLUMN_NAME='allocatedUnitCost';
  IF n=0 THEN ALTER TABLE mt_kcg_overseas_stock ADD COLUMN allocatedUnitCost DECIMAL(18,4) NULL; END IF;
  SELECT COUNT(*) INTO n FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='mt_kcg_overseas_stock' AND COLUMN_NAME='landedUnitCost';
  IF n=0 THEN ALTER TABLE mt_kcg_overseas_stock ADD COLUMN landedUnitCost DECIMAL(18,4) NULL; END IF;
  SELECT COUNT(*) INTO n FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='mt_kcg_overseas_stock' AND COLUMN_NAME='costStatus';
  IF n=0 THEN ALTER TABLE mt_kcg_overseas_stock ADD COLUMN costStatus VARCHAR(32) DEFAULT 'pending'; END IF;
  SELECT COUNT(*) INTO n FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='mt_kcg_overseas_stock' AND COLUMN_NAME='shipId';
  IF n=0 THEN ALTER TABLE mt_kcg_overseas_stock ADD COLUMN shipId VARCHAR(50) NULL; END IF;
END$$
DELIMITER ;
CALL kcg_add_overseas_cols();
DROP PROCEDURE IF EXISTS kcg_add_overseas_cols;
CREATE TABLE IF NOT EXISTS mt_kcg_cost_allocation (
  f_id VARCHAR(50) PRIMARY KEY, shipId VARCHAR(50), batchId VARCHAR(50),
  allocAmount DECIMAL(18,2), allocatedUnitCost DECIMAL(18,4),
  balanceStatus VARCHAR(32) DEFAULT 'draft', locked TINYINT DEFAULT 0,
  f_tenant_id VARCHAR(50)
);
CREATE TABLE IF NOT EXISTS mt_kcg_sales_order (
  f_id VARCHAR(50) PRIMARY KEY, orderNo VARCHAR(64) NOT NULL, storeId VARCHAR(50),
  storeName VARCHAR(200), totalAmount DECIMAL(18,2), status VARCHAR(32) DEFAULT 'draft',
  f_creator_time DATETIME, f_tenant_id VARCHAR(50), UNIQUE KEY uk_so_no (orderNo)
);
CREATE TABLE IF NOT EXISTS mt_kcg_finance_doc (
  f_id VARCHAR(50) PRIMARY KEY, docType VARCHAR(32), docNo VARCHAR(64) NOT NULL,
  salesOrderId VARCHAR(50), amount DECIMAL(18,2), docDate DATE,
  status VARCHAR(32) DEFAULT 'draft', exportLog TEXT, f_tenant_id VARCHAR(50),
  UNIQUE KEY uk_fin_no (docNo)
);
