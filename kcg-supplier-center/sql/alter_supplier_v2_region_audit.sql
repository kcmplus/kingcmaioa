-- ============================================================
-- 供应商中心 V2：补齐前端在用但后端缺失的字段 + 审核字段
-- 库：kingcmaioa_v7（与 alter_supplier_full_fields.sql 同库）
-- 执行：mysql -h主机 -u用户 -p 库名 < alter_supplier_v2_region_audit.sql
-- 说明：幂等，已存在列自动跳过
-- ============================================================

DROP PROCEDURE IF EXISTS sp_kcg_add_column_if_missing;

-- ---------- 行宽已满时先瘦身（数据保留，只把行内大字段转 off-page） ----------
-- 以下历史大字段改为 text，为新增列腾出行空间（DYNAMIC 行格式下 text 只占指针）
ALTER TABLE `mt_kcg_supplier` MODIFY COLUMN `scopeFlags` text;
ALTER TABLE `mt_kcg_supplier` MODIFY COLUMN `manageScope` text;
ALTER TABLE `mt_kcg_supplier` MODIFY COLUMN `contactAddress` text;
ALTER TABLE `mt_kcg_supplier` MODIFY COLUMN `invoiceAddrTel` text;
ALTER TABLE `mt_kcg_supplier` MODIFY COLUMN `invoiceBankAccount` text;
ALTER TABLE `mt_kcg_supplier` MODIFY COLUMN `detailAddress` text;
ALTER TABLE `mt_kcg_supplier` MODIFY COLUMN `regAddress` text;

DELIMITER $$
CREATE PROCEDURE sp_kcg_add_column_if_missing(
  IN p_table VARCHAR(64),
  IN p_column VARCHAR(64),
  IN p_ddl TEXT
)
BEGIN
  IF NOT EXISTS (
    SELECT 1 FROM INFORMATION_SCHEMA.COLUMNS
    WHERE TABLE_SCHEMA = DATABASE()
      AND TABLE_NAME = p_table
      AND COLUMN_NAME = p_column
  ) THEN
    SET @sql = CONCAT('ALTER TABLE `', p_table, '` ADD COLUMN ', p_ddl);
    PREPARE stmt FROM @sql;
    EXECUTE stmt;
    DEALLOCATE PREPARE stmt;
  END IF;
END$$
DELIMITER ;

-- ---------- 区域 / 国家 ----------
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'supplierRegion', '`supplierRegion` varchar(20) DEFAULT NULL COMMENT ''供应商区域:国内/海外''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'countryCity', '`countryCity` varchar(100) DEFAULT NULL COMMENT ''国家/城市,如中国/深圳''');

-- ---------- 海外 / 公司补充 ----------
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'legalPerson', '`legalPerson` varchar(100) DEFAULT NULL COMMENT ''法定代表人''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'englishName', '`englishName` varchar(300) DEFAULT NULL COMMENT ''英文注册名称''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'regCountry', '`regCountry` varchar(100) DEFAULT NULL COMMENT ''注册国家/州''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'businessAddress', '`businessAddress` text COMMENT ''经营地址''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'supplierAttach', '`supplierAttach` longtext COMMENT ''供应商资料附件JSON''');

-- ---------- 联系人 / 地址子表 JSON ----------
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'contactListJson', '`contactListJson` longtext COMMENT ''联系人列表JSON''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'addressListJson', '`addressListJson` longtext COMMENT ''地址列表JSON''');

-- ---------- 贸易 / 货运 ----------
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'leadTime', '`leadTime` varchar(64) DEFAULT NULL COMMENT ''货期''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'supplyCurrency', '`supplyCurrency` varchar(64) DEFAULT NULL COMMENT ''供货币种''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'tradeTerms', '`tradeTerms` varchar(64) DEFAULT NULL COMMENT ''贸易条款''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'originPort', '`originPort` varchar(100) DEFAULT NULL COMMENT ''起运港''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'destinationPort', '`destinationPort` varchar(100) DEFAULT NULL COMMENT ''目的港''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'businessNotes', '`businessNotes` text COMMENT ''业务备注''');

-- ---------- 银行补充 ----------
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'swiftCode', '`swiftCode` varchar(64) DEFAULT NULL COMMENT ''SWIFT代码''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'ibanNo', '`ibanNo` varchar(100) DEFAULT NULL COMMENT ''IBAN账号''');

-- ---------- 发票 / 合作补充 ----------
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'taxFormType', '`taxFormType` varchar(64) DEFAULT NULL COMMENT ''纳税人类型''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'billingAddress', '`billingAddress` text COMMENT ''账单地址''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'qualification', '`qualification` varchar(64) DEFAULT NULL COMMENT ''资质状态''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'supplierRemark', '`supplierRemark` text COMMENT ''供应商备注''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'riskRemark', '`riskRemark` text COMMENT ''风险备注''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'followNote', '`followNote` text COMMENT ''跟进记录''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'extraAttach', '`extraAttach` longtext COMMENT ''补充附件JSON''');

-- ---------- 审核流转 ----------
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'lastSubmitBy', '`lastSubmitBy` varchar(64) DEFAULT NULL COMMENT ''最后提交审核人''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'lastAuditBy', '`lastAuditBy` varchar(64) DEFAULT NULL COMMENT ''最后审核人''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'lastAuditAt', '`lastAuditAt` datetime DEFAULT NULL COMMENT ''最后审核时间''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'auditComment', '`auditComment` text COMMENT ''审核意见''');

DROP PROCEDURE IF EXISTS sp_kcg_add_column_if_missing;

-- ---------- 常用筛选索引（不存在则创建） ----------
-- MySQL 不支持 IF NOT EXISTS 建索引，用存储过程包一层
DROP PROCEDURE IF EXISTS sp_kcg_add_index_if_missing;
DELIMITER $$
CREATE PROCEDURE sp_kcg_add_index_if_missing(
  IN p_table VARCHAR(64),
  IN p_index VARCHAR(64),
  IN p_ddl TEXT
)
BEGIN
  IF NOT EXISTS (
    SELECT 1 FROM INFORMATION_SCHEMA.STATISTICS
    WHERE TABLE_SCHEMA = DATABASE()
      AND TABLE_NAME = p_table
      AND INDEX_NAME = p_index
  ) THEN
    SET @sql = CONCAT('ALTER TABLE `', p_table, '` ADD ', p_ddl);
    PREPARE stmt FROM @sql;
    EXECUTE stmt;
    DEALLOCATE PREPARE stmt;
  END IF;
END$$
DELIMITER ;
CALL sp_kcg_add_index_if_missing('mt_kcg_supplier', 'idx_kcg_supplier_status', 'INDEX `idx_kcg_supplier_status` (`supplierStatus`)');
CALL sp_kcg_add_index_if_missing('mt_kcg_supplier', 'idx_kcg_supplier_owner', 'INDEX `idx_kcg_supplier_owner` (`buyerOwner`)');
CALL sp_kcg_add_index_if_missing('mt_kcg_supplier', 'idx_kcg_supplier_region', 'INDEX `idx_kcg_supplier_region` (`supplierRegion`)');
DROP PROCEDURE IF EXISTS sp_kcg_add_index_if_missing;
