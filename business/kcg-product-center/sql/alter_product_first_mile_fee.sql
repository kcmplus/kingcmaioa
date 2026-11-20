-- 商品主表：头程费用（成本 = 头程费用 + 采购参考价）
-- 库：kingcmaioa_v7

ALTER TABLE `mt_kcg_product`
  ADD COLUMN `firstMileFee` decimal(12,4) DEFAULT NULL COMMENT '头程费用' AFTER `purchasePrice`;
