-- ============================================================
-- 供应商中心 · 字段清单补齐（主表加列）
-- 库：kingcmaioa_v7
-- 说明：已存在列跳过（存储过程判断 INFORMATION_SCHEMA）
-- ============================================================

DROP PROCEDURE IF EXISTS sp_kcg_add_column_if_missing;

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

-- ---------- 主表新增列 ----------
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'provinceCityDistrict', '`provinceCityDistrict` varchar(200) DEFAULT NULL COMMENT ''省市区''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'detailAddress', '`detailAddress` varchar(500) DEFAULT NULL COMMENT ''详细地址''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'creditLimit', '`creditLimit` decimal(14,2) DEFAULT NULL COMMENT ''信用额度''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'leadTimeDays', '`leadTimeDays` int(11) DEFAULT NULL COMMENT ''交货周期天''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'supplyMethod', '`supplyMethod` varchar(64) DEFAULT NULL COMMENT ''供货方式''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'minOrderAmount', '`minOrderAmount` decimal(14,2) DEFAULT NULL COMMENT ''最小起订金额''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'minOrderQty', '`minOrderQty` decimal(14,3) DEFAULT NULL COMMENT ''最小起订量''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'returnBiz', '`returnBiz` varchar(64) DEFAULT NULL COMMENT ''退货业务''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'priceValidDays', '`priceValidDays` int(11) DEFAULT NULL COMMENT ''价格有效天数''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'contractAttach', '`contractAttach` longtext COMMENT ''合同附件''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'scopeFlags', '`scopeFlags` varchar(500) DEFAULT NULL COMMENT ''经营范围标记''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'telephone', '`telephone` varchar(50) DEFAULT NULL COMMENT ''公司电话''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'fax', '`fax` varchar(50) DEFAULT NULL COMMENT ''传真''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'contactAddress', '`contactAddress` varchar(500) DEFAULT NULL COMMENT ''联系地址''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'zipCode', '`zipCode` varchar(20) DEFAULT NULL COMMENT ''邮编''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'contactTitle', '`contactTitle` varchar(64) DEFAULT NULL COMMENT ''联系人职务''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'firstCoopDate', '`firstCoopDate` date DEFAULT NULL COMMENT ''首次合作日期''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'supplierScore', '`supplierScore` decimal(8,2) DEFAULT NULL COMMENT ''供应商评分''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'evalResult', '`evalResult` varchar(64) DEFAULT NULL COMMENT ''评估结果''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'taxIdNo', '`taxIdNo` varchar(64) DEFAULT NULL COMMENT ''纳税人识别号''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'enterpriseType', '`enterpriseType` varchar(64) DEFAULT NULL COMMENT ''企业类型''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'bizScope', '`bizScope` text COMMENT ''经营范围''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'regNo', '`regNo` varchar(64) DEFAULT NULL COMMENT ''工商注册号''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'payeeName', '`payeeName` varchar(150) DEFAULT NULL COMMENT ''收款人''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'settleMode', '`settleMode` varchar(64) DEFAULT NULL COMMENT ''结算模式''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'invoiceHeader', '`invoiceHeader` varchar(200) DEFAULT NULL COMMENT ''发票抬头''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'invoiceTaxNo', '`invoiceTaxNo` varchar(64) DEFAULT NULL COMMENT ''发票税号''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'invoiceAddrTel', '`invoiceAddrTel` varchar(300) DEFAULT NULL COMMENT ''发票地址电话''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'invoiceBankAccount', '`invoiceBankAccount` varchar(300) DEFAULT NULL COMMENT ''发票开户行账号''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'prepaidRatio', '`prepaidRatio` decimal(8,2) DEFAULT NULL COMMENT ''预付比例%''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'remark1', '`remark1` varchar(500) DEFAULT NULL COMMENT ''备注1''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'remark2', '`remark2` varchar(500) DEFAULT NULL COMMENT ''备注2''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'custom1', '`custom1` varchar(200) DEFAULT NULL COMMENT ''自定义1''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'coopAttach', '`coopAttach` longtext COMMENT ''合作附件''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'bankAccountsJson', '`bankAccountsJson` longtext COMMENT ''多银行账户JSON''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'settleCycle', '`settleCycle` varchar(64) DEFAULT NULL COMMENT ''结算周期''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'manageScope', '`manageScope` varchar(500) DEFAULT NULL COMMENT ''经营管理范围''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'quoteInclude', '`quoteInclude` varchar(64) DEFAULT NULL COMMENT ''报价包含''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'orderReceiverName', '`orderReceiverName` varchar(100) DEFAULT NULL COMMENT ''接收订单人''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'perfEvalCycle', '`perfEvalCycle` varchar(64) DEFAULT NULL COMMENT ''绩效评价周期''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'lastScoreTime', '`lastScoreTime` datetime DEFAULT NULL COMMENT ''最近评分时间''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'nextEvalTime', '`nextEvalTime` datetime DEFAULT NULL COMMENT ''下次评价时间''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'enterpriseNature', '`enterpriseNature` varchar(64) DEFAULT NULL COMMENT ''经营性质''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'bankBranchCode', '`bankBranchCode` varchar(64) DEFAULT NULL COMMENT ''开户行联行号''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'bankAddress', '`bankAddress` varchar(300) DEFAULT NULL COMMENT ''开户地址''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'mnemonic', '`mnemonic` varchar(100) DEFAULT NULL COMMENT ''助记符''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'supplierSource', '`supplierSource` varchar(64) DEFAULT NULL COMMENT ''供应商来源''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'developDate', '`developDate` date DEFAULT NULL COMMENT ''发展日期''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'defaultWarehouse', '`defaultWarehouse` varchar(100) DEFAULT NULL COMMENT ''默认仓库''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'imAccount', '`imAccount` varchar(100) DEFAULT NULL COMMENT ''旺旺即时通讯''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'scoreScheme', '`scoreScheme` varchar(64) DEFAULT NULL COMMENT ''评分方案''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'settleDays', '`settleDays` int(11) DEFAULT NULL COMMENT ''账期天数''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'remark3', '`remark3` varchar(500) DEFAULT NULL COMMENT ''备注3''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier', 'coopTags', '`coopTags` varchar(500) DEFAULT NULL COMMENT ''合作标签''');
CALL sp_kcg_add_column_if_missing('mt_kcg_supplier_cert', 'certWarnDays', '`certWarnDays` int(11) DEFAULT NULL COMMENT ''到期提醒天''');

DROP PROCEDURE IF EXISTS sp_kcg_add_column_if_missing;

-- 若不用存储过程，也可逐条执行（已存在列会报 Duplicate column，可忽略）：
-- ALTER TABLE `mt_kcg_supplier` ADD COLUMN `provinceCityDistrict` varchar(200) DEFAULT NULL COMMENT '省市区';
-- ...（其余列同上）
