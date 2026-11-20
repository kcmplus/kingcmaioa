-- ============================================================
-- 修复门店退货主表结构（旧版 placeholder 字段 → 业务版 rtn* 字段）
-- 现象：打开门店退货页报「系统异常」
--       Unknown column 'rtnNo' in 'field list'
-- 库：kingcmaioa_v7
-- ============================================================

USE `kingcmaioa_v7`;

-- 1) 备份旧表（仅当仍是旧结构时）
SET @is_old := (
  SELECT COUNT(*) FROM information_schema.COLUMNS
  WHERE TABLE_SCHEMA = DATABASE()
    AND TABLE_NAME = 'mt_kcg_store_return'
    AND COLUMN_NAME = 'returnNo'
);
SET @has_bak := (
  SELECT COUNT(*) FROM information_schema.TABLES
  WHERE TABLE_SCHEMA = DATABASE()
    AND TABLE_NAME = 'mt_kcg_store_return_old_bak_20261011'
);

SET @sql := IF(
  @is_old > 0 AND @has_bak = 0,
  'RENAME TABLE `mt_kcg_store_return` TO `mt_kcg_store_return_old_bak_20261011`',
  'SELECT ''skip rename'''
);
PREPARE stmt FROM @sql; EXECUTE stmt; DEALLOCATE PREPARE stmt;

-- 2) 若主表已被改名或不存在，则按新结构创建
CREATE TABLE IF NOT EXISTS `mt_kcg_store_return` (
  `f_id` varchar(50) NOT NULL,
  `rtnNo` varchar(64) DEFAULT NULL COMMENT 'RTN-yyyyMM-####',
  `soId` varchar(50) DEFAULT NULL,
  `soNo` varchar(64) DEFAULT NULL,
  `deliveryId` varchar(50) DEFAULT NULL,
  `deliveryNo` varchar(64) DEFAULT NULL,
  `invoiceId` varchar(50) DEFAULT NULL,
  `invoiceNo` varchar(64) DEFAULT NULL,
  `companyId` varchar(50) DEFAULT NULL,
  `companyName` varchar(200) DEFAULT NULL,
  `storeId` varchar(50) DEFAULT NULL,
  `storeName` varchar(200) DEFAULT NULL,
  `warehouseCode` varchar(32) DEFAULT NULL,
  `warehouseName` varchar(100) DEFAULT NULL,
  `reason` varchar(200) DEFAULT NULL,
  `status` varchar(32) DEFAULT 'pending_inspect' COMMENT 'pending_inspect/confirmed/rejected',
  `totalQty` decimal(18,2) DEFAULT 0,
  `totalAmount` decimal(18,2) DEFAULT 0,
  `creditMemoId` varchar(50) DEFAULT NULL,
  `creditMemoNo` varchar(64) DEFAULT NULL,
  `photoUrls` varchar(2000) DEFAULT NULL,
  `inspectResult` varchar(500) DEFAULT NULL,
  `inspectUser` varchar(100) DEFAULT NULL,
  `inspectUserId` varchar(50) DEFAULT NULL,
  `inspectTime` datetime DEFAULT NULL,
  `templateCode` varchar(32) DEFAULT 'KCG-02',
  `remark` varchar(500) DEFAULT NULL,
  `f_tenant_id` varchar(50) DEFAULT NULL,
  `f_creator_time` datetime DEFAULT NULL,
  `f_creator_user_id` varchar(50) DEFAULT NULL,
  `f_last_modify_time` datetime DEFAULT NULL,
  `f_last_modify_user_id` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`f_id`),
  UNIQUE KEY `uk_store_rtn_no` (`rtnNo`),
  KEY `idx_store_rtn_so` (`soId`),
  KEY `idx_store_rtn_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='门店退货单';

-- 3) 从备份迁移可识别字段（幂等：仅插入新表尚无的 f_id）
INSERT INTO `mt_kcg_store_return` (
  `f_id`, `rtnNo`, `storeId`, `storeName`,
  `warehouseCode`, `warehouseName`, `reason`, `status`,
  `totalQty`, `totalAmount`, `remark`,
  `f_tenant_id`, `f_creator_time`, `f_creator_user_id`,
  `f_last_modify_time`, `f_last_modify_user_id`
)
SELECT
  o.`f_id`,
  NULLIF(o.`returnNo`, ''),
  o.`storeId`,
  o.`storeName`,
  o.`whCode`,
  o.`whName`,
  o.`reasonType`,
  CASE
    WHEN o.`returnStatus` IN ('confirmed', 'done', 'closed') THEN 'confirmed'
    WHEN o.`returnStatus` IN ('rejected', 'cancel', 'cancelled') THEN 'rejected'
    ELSE 'pending_inspect'
  END,
  IFNULL(o.`totalQty`, 0),
  IFNULL(o.`totalAmount`, 0),
  LEFT(o.`remark`, 500),
  o.`f_tenant_id`,
  o.`f_creator_time`,
  o.`f_creator_user_id`,
  o.`f_last_modify_time`,
  o.`f_last_modify_user_id`
FROM `mt_kcg_store_return_old_bak_20261011` o
WHERE EXISTS (
  SELECT 1 FROM information_schema.TABLES
  WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'mt_kcg_store_return_old_bak_20261011'
)
AND NOT EXISTS (
  SELECT 1 FROM `mt_kcg_store_return` n WHERE n.`f_id` = o.`f_id`
);

-- 4) 明细表补齐（若缺）
CREATE TABLE IF NOT EXISTS `mt_kcg_store_return_line` (
  `f_id` varchar(50) NOT NULL,
  `rtnId` varchar(50) DEFAULT NULL,
  `rtnNo` varchar(64) DEFAULT NULL,
  `soLineId` varchar(50) DEFAULT NULL,
  `productId` varchar(50) DEFAULT NULL,
  `skuCode` varchar(64) DEFAULT NULL,
  `productName` varchar(255) DEFAULT NULL,
  `shippedQty` decimal(18,2) DEFAULT 0,
  `returnQty` decimal(18,2) DEFAULT 0,
  `unitPrice` decimal(18,4) DEFAULT 0,
  `amount` decimal(18,2) DEFAULT 0,
  `disposition` varchar(32) DEFAULT NULL COMMENT 'sellable/damaged/pending',
  `remark` varchar(500) DEFAULT NULL,
  `f_tenant_id` varchar(50) DEFAULT NULL,
  `f_creator_time` datetime DEFAULT NULL,
  PRIMARY KEY (`f_id`),
  KEY `idx_store_rtn_line_rtn` (`rtnId`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='门店退货明细';

-- 校验
SELECT COLUMN_NAME
FROM information_schema.COLUMNS
WHERE TABLE_SCHEMA = DATABASE()
  AND TABLE_NAME = 'mt_kcg_store_return'
  AND COLUMN_NAME IN ('rtnNo', 'soId', 'status', 'creditMemoNo')
ORDER BY COLUMN_NAME;

SELECT COUNT(*) AS return_rows FROM mt_kcg_store_return;
