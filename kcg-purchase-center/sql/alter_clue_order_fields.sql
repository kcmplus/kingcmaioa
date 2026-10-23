-- 线索订单字段扩展（幂等：列已存在会报错可忽略）
-- 库：kingcmaioa_v7

ALTER TABLE mt_kcg_clue_order ADD COLUMN purpose VARCHAR(200) NULL COMMENT '需求用途';
ALTER TABLE mt_kcg_clue_order ADD COLUMN expectArriveDate DATE NULL COMMENT '希望到仓时间';
ALTER TABLE mt_kcg_clue_order ADD COLUMN researchSource VARCHAR(500) NULL COMMENT '信息来源';
ALTER TABLE mt_kcg_clue_order ADD COLUMN listReason VARCHAR(500) NULL COMMENT '建议上架理由';
ALTER TABLE mt_kcg_clue_order ADD COLUMN targetPriceRef VARCHAR(200) NULL COMMENT '目标售价参考';
ALTER TABLE mt_kcg_clue_order ADD COLUMN purchaseLink VARCHAR(200) NULL COMMENT '采购关联文案';

ALTER TABLE mt_kcg_clue_order_line ADD COLUMN productName VARCHAR(200) NULL;
ALTER TABLE mt_kcg_clue_order_line ADD COLUMN packSpec VARCHAR(100) NULL;
ALTER TABLE mt_kcg_clue_order_line ADD COLUMN refPrice DECIMAL(18,4) NULL;
ALTER TABLE mt_kcg_clue_order_line ADD COLUMN currency VARCHAR(10) NULL DEFAULT 'CNY';
ALTER TABLE mt_kcg_clue_order_line ADD COLUMN marketNote VARCHAR(500) NULL;
ALTER TABLE mt_kcg_clue_order_line ADD COLUMN purchaseUnit VARCHAR(32) NULL;
ALTER TABLE mt_kcg_clue_order_line ADD COLUMN purchasedQty DECIMAL(18,3) NULL DEFAULT 0;
