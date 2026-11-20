-- 补齐实体多余字段（幂等：已存在则跳过需人工或靠异常忽略）
ALTER TABLE mt_kcg_sm_company ADD COLUMN IF NOT EXISTS shipAddress varchar(500) DEFAULT NULL COMMENT '收货地址';
ALTER TABLE mt_kcg_sm_company ADD COLUMN IF NOT EXISTS contactName varchar(100) DEFAULT NULL;
ALTER TABLE mt_kcg_sm_company ADD COLUMN IF NOT EXISTS contactPhone varchar(50) DEFAULT NULL;
ALTER TABLE mt_kcg_sm_company ADD COLUMN IF NOT EXISTS contactEmail varchar(150) DEFAULT NULL;
ALTER TABLE mt_kcg_sm_company ADD COLUMN IF NOT EXISTS apPhone varchar(50) DEFAULT NULL;
ALTER TABLE mt_kcg_sm_company ADD COLUMN IF NOT EXISTS legalRep varchar(100) DEFAULT NULL;
ALTER TABLE mt_kcg_sm_company ADD COLUMN IF NOT EXISTS legalPhone varchar(50) DEFAULT NULL;
ALTER TABLE mt_kcg_sm_company ADD COLUMN IF NOT EXISTS bizLicense longtext;
ALTER TABLE mt_kcg_sm_company ADD COLUMN IF NOT EXISTS taxCert longtext;
ALTER TABLE mt_kcg_sm_company ADD COLUMN IF NOT EXISTS f_version int(11) DEFAULT NULL;
ALTER TABLE mt_kcg_sm_store ADD COLUMN IF NOT EXISTS f_version int(11) DEFAULT NULL;
ALTER TABLE mt_kcg_sm_onboard ADD COLUMN IF NOT EXISTS f_version int(11) DEFAULT NULL;
ALTER TABLE mt_kcg_sm_credit ADD COLUMN IF NOT EXISTS f_version int(11) DEFAULT NULL;
