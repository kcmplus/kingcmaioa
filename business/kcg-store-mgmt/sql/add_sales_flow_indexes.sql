-- Idempotent indexes for KCG sales-flow dashboard aggregation.
USE `kingcmaioa_v7`;

SET @idx_exists := (
  SELECT COUNT(1) FROM information_schema.statistics
  WHERE table_schema = DATABASE()
    AND table_name = 'mt_kcg_store_out'
    AND index_name = 'idx_kcg_flow_out_tenant_status_ship'
);
SET @ddl := IF(@idx_exists = 0,
  'ALTER TABLE mt_kcg_store_out ADD INDEX idx_kcg_flow_out_tenant_status_ship (f_tenant_id, status, shipDate)',
  'SELECT 1'
);
PREPARE stmt FROM @ddl; EXECUTE stmt; DEALLOCATE PREPARE stmt;

SET @idx_exists := (
  SELECT COUNT(1) FROM information_schema.statistics
  WHERE table_schema = DATABASE()
    AND table_name = 'mt_kcg_store_out_line'
    AND index_name = 'idx_kcg_flow_out_line_tenant_out_product'
);
SET @ddl := IF(@idx_exists = 0,
  'ALTER TABLE mt_kcg_store_out_line ADD INDEX idx_kcg_flow_out_line_tenant_out_product (f_tenant_id, outId, productId)',
  'SELECT 1'
);
PREPARE stmt FROM @ddl; EXECUTE stmt; DEALLOCATE PREPARE stmt;

SET @idx_exists := (
  SELECT COUNT(1) FROM information_schema.statistics
  WHERE table_schema = DATABASE()
    AND table_name = 'mt_kcg_sales_invoice'
    AND index_name = 'idx_kcg_flow_invoice_tenant_out'
);
SET @ddl := IF(@idx_exists = 0,
  'ALTER TABLE mt_kcg_sales_invoice ADD INDEX idx_kcg_flow_invoice_tenant_out (f_tenant_id, outId)',
  'SELECT 1'
);
PREPARE stmt FROM @ddl; EXECUTE stmt; DEALLOCATE PREPARE stmt;

SET @idx_exists := (
  SELECT COUNT(1) FROM information_schema.statistics
  WHERE table_schema = DATABASE()
    AND table_name = 'mt_kcg_sales_invoice_line'
    AND index_name = 'idx_kcg_flow_invoice_line_tenant_invoice_product'
);
SET @ddl := IF(@idx_exists = 0,
  'ALTER TABLE mt_kcg_sales_invoice_line ADD INDEX idx_kcg_flow_invoice_line_tenant_invoice_product (f_tenant_id, invoiceId, productId)',
  'SELECT 1'
);
PREPARE stmt FROM @ddl; EXECUTE stmt; DEALLOCATE PREPARE stmt;

SET @idx_exists := (
  SELECT COUNT(1) FROM information_schema.statistics
  WHERE table_schema = DATABASE()
    AND table_name = 'mt_kcg_store_delivery_line'
    AND index_name = 'idx_kcg_flow_delivery_line_tenant_delivery_product'
);
SET @ddl := IF(@idx_exists = 0,
  'ALTER TABLE mt_kcg_store_delivery_line ADD INDEX idx_kcg_flow_delivery_line_tenant_delivery_product (f_tenant_id, deliveryId, productId)',
  'SELECT 1'
);
PREPARE stmt FROM @ddl; EXECUTE stmt; DEALLOCATE PREPARE stmt;

SET @idx_exists := (
  SELECT COUNT(1) FROM information_schema.statistics
  WHERE table_schema = DATABASE()
    AND table_name = 'mt_kcg_store_return'
    AND index_name = 'idx_kcg_flow_return_tenant_status_so'
);
SET @ddl := IF(@idx_exists = 0,
  'ALTER TABLE mt_kcg_store_return ADD INDEX idx_kcg_flow_return_tenant_status_so (f_tenant_id, status, soId)',
  'SELECT 1'
);
PREPARE stmt FROM @ddl; EXECUTE stmt; DEALLOCATE PREPARE stmt;

SET @idx_exists := (
  SELECT COUNT(1) FROM information_schema.statistics
  WHERE table_schema = DATABASE()
    AND table_name = 'mt_kcg_store_return_line'
    AND index_name = 'idx_kcg_flow_return_line_tenant_rtn_product'
);
SET @ddl := IF(@idx_exists = 0,
  'ALTER TABLE mt_kcg_store_return_line ADD INDEX idx_kcg_flow_return_line_tenant_rtn_product (f_tenant_id, rtnId, productId)',
  'SELECT 1'
);
PREPARE stmt FROM @ddl; EXECUTE stmt; DEALLOCATE PREPARE stmt;
