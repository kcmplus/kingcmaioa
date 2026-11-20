-- ============================================================
-- 国外仓库存：门店进货同步标记（对齐供应链商品 clueSyncStatus）
-- 幂等可重复执行
-- ============================================================

USE `kingcmaioa_v7`;

SET @db := DATABASE();

SET @col_exists := (
  SELECT COUNT(1) FROM information_schema.COLUMNS
  WHERE TABLE_SCHEMA = @db AND TABLE_NAME = 'mt_kcg_overseas_stock' AND COLUMN_NAME = 'storeSyncStatus'
);
SET @sql := IF(@col_exists = 0,
  'ALTER TABLE `mt_kcg_overseas_stock` ADD COLUMN `storeSyncStatus` int DEFAULT 0 COMMENT ''同步门店进货：0未同步 1已同步'' AFTER `lockQty`',
  'SELECT 1');
PREPARE stmt FROM @sql; EXECUTE stmt; DEALLOCATE PREPARE stmt;

SET @col_exists := (
  SELECT COUNT(1) FROM information_schema.COLUMNS
  WHERE TABLE_SCHEMA = @db AND TABLE_NAME = 'mt_kcg_overseas_stock' AND COLUMN_NAME = 'storeSyncTime'
);
SET @sql := IF(@col_exists = 0,
  'ALTER TABLE `mt_kcg_overseas_stock` ADD COLUMN `storeSyncTime` datetime DEFAULT NULL COMMENT ''同步门店进货时间'' AFTER `storeSyncStatus`',
  'SELECT 1');
PREPARE stmt FROM @sql; EXECUTE stmt; DEALLOCATE PREPARE stmt;

SET @idx_exists := (
  SELECT COUNT(1) FROM information_schema.STATISTICS
  WHERE TABLE_SCHEMA = @db AND TABLE_NAME = 'mt_kcg_overseas_stock' AND INDEX_NAME = 'idx_os_store_sync'
);
SET @sql := IF(@idx_exists = 0,
  'ALTER TABLE `mt_kcg_overseas_stock` ADD KEY `idx_os_store_sync` (`storeSyncStatus`)',
  'SELECT 1');
PREPARE stmt FROM @sql; EXECUTE stmt; DEALLOCATE PREPARE stmt;
