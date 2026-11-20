-- ============================================================
-- 门店管理为主：客户档案 / 门店双向关联字段
-- 库：kingcmaioa_v7
-- 可重复执行：列/索引已存在报 Duplicate 可忽略
-- ============================================================

ALTER TABLE mt_kcg_sm_company ADD COLUMN customerId varchar(50) DEFAULT NULL COMMENT '关联客户档案ID' AFTER remark;
ALTER TABLE mt_kcg_sm_company ADD UNIQUE INDEX uk_sm_company_customer (customerId);

ALTER TABLE mt_kcg_sm_store ADD COLUMN customerId varchar(50) DEFAULT NULL COMMENT '所属客户档案ID' AFTER companyId;
ALTER TABLE mt_kcg_sm_store ADD INDEX idx_sm_store_customer (customerId);

ALTER TABLE mt_kcg_customer ADD COLUMN smCompanyId varchar(50) DEFAULT NULL COMMENT '所属客户公司ID' AFTER applyNo;
ALTER TABLE mt_kcg_customer ADD UNIQUE INDEX uk_kcg_customer_sm_company (smCompanyId);

ALTER TABLE mt_kcg_customer_store ADD COLUMN smStoreId varchar(50) DEFAULT NULL COMMENT '关联门店档案ID' AFTER f_foreign_id;
ALTER TABLE mt_kcg_customer_store ADD INDEX idx_kcg_customer_store_sm (smStoreId);
