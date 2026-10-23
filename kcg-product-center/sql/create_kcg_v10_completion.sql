-- KCG V1.0 missing business domains: stores, sales, visits, adjustments, audit trail
CREATE TABLE IF NOT EXISTS mt_kcg_store_visit (
  f_id VARCHAR(50) PRIMARY KEY, storeId VARCHAR(50) NOT NULL, visitDate DATE NOT NULL,
  salesUserId VARCHAR(50), displayInfo TEXT, inventoryInfo TEXT, competitorInfo TEXT,
  issueInfo TEXT, photoFiles TEXT, rectifyInfo TEXT, status VARCHAR(32) DEFAULT 'open',
  f_creator_time DATETIME, f_tenant_id VARCHAR(50), KEY idx_visit_store(storeId)
);
CREATE TABLE IF NOT EXISTS mt_kcg_sales_order_line (
  f_id VARCHAR(50) PRIMARY KEY, orderId VARCHAR(50) NOT NULL, stockBatchId VARCHAR(50),
  productId VARCHAR(50), skuCode VARCHAR(64), qty DECIMAL(18,3) NOT NULL,
  salePrice DECIMAL(18,4) NOT NULL, costPrice DECIMAL(18,4), lineAmount DECIMAL(18,2),
  KEY idx_sales_line_order(orderId)
);
CREATE TABLE IF NOT EXISTS mt_kcg_cost_adjustment (
  f_id VARCHAR(50) PRIMARY KEY, adjustmentNo VARCHAR(64) NOT NULL, batchId VARCHAR(50),
  deltaAmount DECIMAL(18,4) NOT NULL, reason VARCHAR(500), approverId VARCHAR(50),
  status VARCHAR(32) DEFAULT 'pending', f_creator_time DATETIME,
  UNIQUE KEY uk_adjust_no(adjustmentNo)
);
ALTER TABLE mt_kcg_customer ADD COLUMN IF NOT EXISTS storeCode VARCHAR(64),
  ADD COLUMN IF NOT EXISTS approvalStatus VARCHAR(32) DEFAULT 'draft',
  ADD COLUMN IF NOT EXISTS billingAddress TEXT,
  ADD COLUMN IF NOT EXISTS creditCurrency VARCHAR(10) DEFAULT 'USD';
ALTER TABLE mt_kcg_sales_order ADD COLUMN IF NOT EXISTS shipStatus VARCHAR(32) DEFAULT 'pending',
  ADD COLUMN IF NOT EXISTS paymentStatus VARCHAR(32) DEFAULT 'unpaid',
  ADD COLUMN IF NOT EXISTS currency VARCHAR(10) DEFAULT 'USD';
