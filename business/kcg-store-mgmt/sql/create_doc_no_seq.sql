-- NEW-20261027-01：单据号原子序列，避免业务表 FOR UPDATE 并发死锁
CREATE TABLE IF NOT EXISTS `mt_kcg_doc_no_seq` (
  `prefix`   varchar(64) NOT NULL COMMENT '单号前缀，如 SO-202610-',
  `next_val` bigint      NOT NULL DEFAULT 0 COMMENT '已分配到的最大序号',
  PRIMARY KEY (`prefix`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='KCG单据号序列';
