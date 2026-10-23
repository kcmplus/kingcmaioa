-- ============================================================
-- 门店订单计数表 + 门店编号统一为 KCG-Sxxxxx
-- ============================================================

CREATE TABLE IF NOT EXISTS `mt_kcg_sm_store_order` (
  `f_id` varchar(50) NOT NULL,
  `storeId` varchar(50) DEFAULT NULL COMMENT '门店ID',
  `orderNo` varchar(64) DEFAULT NULL COMMENT '订单号',
  `orderAmount` decimal(14,2) DEFAULT NULL,
  `orderStatus` varchar(32) DEFAULT 'done' COMMENT 'draft/done/cancel',
  `f_tenant_id` varchar(50) DEFAULT NULL,
  `f_creator_time` datetime DEFAULT NULL,
  `f_creator_user_id` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`f_id`),
  KEY `idx_sm_order_store` (`storeId`),
  KEY `idx_sm_order_no` (`orderNo`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='门店管理-门店订单(计数用)';

DELETE FROM mt_kcg_sm_store_order WHERE f_id LIKE 'smc-ord-%';
INSERT INTO mt_kcg_sm_store_order (f_id, storeId, orderNo, orderAmount, orderStatus, f_tenant_id, f_creator_time, f_creator_user_id) VALUES
('smc-ord-001','smc-store-001','SO-KCG-00001',1280.00,'done','0',DATE_SUB(NOW(), INTERVAL 5 DAY),'349057407209541'),
('smc-ord-002','smc-store-001','SO-KCG-00002',2560.50,'done','0',DATE_SUB(NOW(), INTERVAL 3 DAY),'349057407209541'),
('smc-ord-003','smc-store-001','SO-KCG-00003',890.00,'done','0',DATE_SUB(NOW(), INTERVAL 1 DAY),'349057407209541'),
('smc-ord-004','smc-store-002','SO-KCG-00004',430.00,'done','0',DATE_SUB(NOW(), INTERVAL 2 DAY),'349057407209541'),
('smc-ord-005','smc-store-004','SO-KCG-00005',2100.00,'done','0',DATE_SUB(NOW(), INTERVAL 8 DAY),'349057407209541');

UPDATE mt_kcg_sm_store
SET storeNo = CONCAT('KCG-S', LPAD(CAST(SUBSTRING(storeNo, 5) AS UNSIGNED), 5, '0'))
WHERE storeNo LIKE 'STR-%' AND storeNo REGEXP '^STR-[0-9]+$';
