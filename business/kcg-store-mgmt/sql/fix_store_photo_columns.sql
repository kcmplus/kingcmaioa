-- =============================================================================
-- BUG-01 修复：门店保存因照片表缺字段失败
-- 现象：保存门店时 mt_kcg_sm_store_photo 插入报 Unknown column 'sortCode' / 事务回滚
-- 原因：实体 KcgSmStorePhotoEntity 使用 f_sort_code / f_version / f_creator_user_id /
--       f_last_modify_time / f_last_modify_user_id 五个审计列，旧环境建表时未创建
-- 说明：本脚本幂等，重复执行安全；MySQL 5.7 及以上可用
-- =============================================================================

DROP PROCEDURE IF EXISTS kcg_fix_store_photo_columns;

DELIMITER $$
CREATE PROCEDURE kcg_fix_store_photo_columns()
BEGIN
    -- 排序列
    IF NOT EXISTS (SELECT 1 FROM information_schema.COLUMNS
                   WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'mt_kcg_sm_store_photo'
                     AND COLUMN_NAME = 'f_sort_code') THEN
        ALTER TABLE mt_kcg_sm_store_photo ADD COLUMN f_sort_code BIGINT DEFAULT 0;
    END IF;

    -- 乐观锁版本列
    IF NOT EXISTS (SELECT 1 FROM information_schema.COLUMNS
                   WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'mt_kcg_sm_store_photo'
                     AND COLUMN_NAME = 'f_version') THEN
        ALTER TABLE mt_kcg_sm_store_photo ADD COLUMN f_version INT DEFAULT 0;
    END IF;

    -- 创建时间
    IF NOT EXISTS (SELECT 1 FROM information_schema.COLUMNS
                   WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'mt_kcg_sm_store_photo'
                     AND COLUMN_NAME = 'f_creator_time') THEN
        ALTER TABLE mt_kcg_sm_store_photo ADD COLUMN f_creator_time DATETIME NULL;
    END IF;

    -- 创建人
    IF NOT EXISTS (SELECT 1 FROM information_schema.COLUMNS
                   WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'mt_kcg_sm_store_photo'
                     AND COLUMN_NAME = 'f_creator_user_id') THEN
        ALTER TABLE mt_kcg_sm_store_photo ADD COLUMN f_creator_user_id VARCHAR(50) NULL;
    END IF;

    -- 最后修改时间
    IF NOT EXISTS (SELECT 1 FROM information_schema.COLUMNS
                   WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'mt_kcg_sm_store_photo'
                     AND COLUMN_NAME = 'f_last_modify_time') THEN
        ALTER TABLE mt_kcg_sm_store_photo ADD COLUMN f_last_modify_time DATETIME NULL;
    END IF;

    -- 最后修改人
    IF NOT EXISTS (SELECT 1 FROM information_schema.COLUMNS
                   WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'mt_kcg_sm_store_photo'
                     AND COLUMN_NAME = 'f_last_modify_user_id') THEN
        ALTER TABLE mt_kcg_sm_store_photo ADD COLUMN f_last_modify_user_id VARCHAR(50) NULL;
    END IF;

    -- 租户列（早期环境可能也缺）
    IF NOT EXISTS (SELECT 1 FROM information_schema.COLUMNS
                   WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'mt_kcg_sm_store_photo'
                     AND COLUMN_NAME = 'f_tenant_id') THEN
        ALTER TABLE mt_kcg_sm_store_photo ADD COLUMN f_tenant_id VARCHAR(50) NULL;
    END IF;
END$$
DELIMITER ;

CALL kcg_fix_store_photo_columns();
DROP PROCEDURE IF EXISTS kcg_fix_store_photo_columns;

-- 校验：应能看到 f_sort_code / f_version / f_creator_user_id / f_last_modify_time / f_last_modify_user_id
-- SELECT COLUMN_NAME, COLUMN_TYPE FROM information_schema.COLUMNS
--  WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'mt_kcg_sm_store_photo'
--  ORDER BY ORDINAL_POSITION;
