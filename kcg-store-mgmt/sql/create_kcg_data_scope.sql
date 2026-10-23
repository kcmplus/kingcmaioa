-- ============================================================
-- 门店订单数据权限（按权限组配置）
-- 库：kingcmaioa_v7
-- 说明：scopeType 取值 self（仅本人）/ subordinate（本人及下属）/ all（全部）
-- ============================================================

USE `kingcmaioa_v7`;

CREATE TABLE IF NOT EXISTS `mt_kcg_data_scope` (
  `f_id` varchar(50) NOT NULL,
  `f_group_id` varchar(50) DEFAULT NULL COMMENT '权限组主键 base_permission_group.f_id',
  `f_scope_type` varchar(20) DEFAULT 'self' COMMENT 'self/subordinate/all',
  `f_tenant_id` varchar(50) DEFAULT NULL,
  `f_creator_time` datetime DEFAULT NULL,
  `f_creator_user_id` varchar(50) DEFAULT NULL,
  `f_last_modify_time` datetime DEFAULT NULL,
  `f_last_modify_user_id` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`f_id`),
  UNIQUE KEY `uk_kcg_data_scope_group` (`f_group_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='门店订单数据权限';

-- 门店订单创建人补充索引（按创建人筛选与数据权限走该字段）
-- ALTER TABLE `mt_kcg_store_so` ADD INDEX `idx_store_so_creator` (`f_creator_user_id`);
