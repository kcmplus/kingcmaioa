-- =============================================================================
-- 回填采购需求池（BUG-P11 / OBS-P03 修复配套）
-- 背景：旧版「同步需求池」只把 mt_kcg_product.clueSyncStatus 置 1，
--       没有写入 mt_kcg_clue_pool，导致 25 件商品显示已同步、需求池 0 条。
-- 本脚本把「主档已同步但池内无记录」的商品一次性补进需求池。
-- 幂等：productId 上有唯一键，重复执行只会刷新快照。
-- =============================================================================

INSERT INTO mt_kcg_clue_pool
  (f_id, productId, skuCode, productName, brand, supplierName, purchasePrice, specModel, mainImage, syncStatus, syncTime, f_tenant_id)
SELECT REPLACE(UUID(), '-', ''),
       p.f_id,
       p.skuCode,
       p.productName,
       p.brand,
       p.defaultSupplierName,
       p.purchasePrice,
       p.specModel,
       p.mainImage,
       'synced',
       NOW(),
       p.f_tenant_id
  FROM mt_kcg_product p
 WHERE p.clueSyncStatus = 1
   AND NOT EXISTS (SELECT 1 FROM mt_kcg_clue_pool c WHERE c.productId = p.f_id)
ON DUPLICATE KEY UPDATE
       skuCode      = VALUES(skuCode),
       productName  = VALUES(productName),
       brand        = VALUES(brand),
       supplierName = VALUES(supplierName),
       purchasePrice= VALUES(purchasePrice),
       specModel    = VALUES(specModel),
       mainImage    = VALUES(mainImage),
       syncStatus   = 'synced',
       syncTime     = NOW();

-- 清理池内已停用/已删除商品（可选，按需执行）
-- DELETE c FROM mt_kcg_clue_pool c
--  LEFT JOIN mt_kcg_product p ON p.f_id = c.productId
--  WHERE p.f_id IS NULL;

-- 校验：两边数量应基本一致
-- SELECT (SELECT COUNT(*) FROM mt_kcg_product WHERE clueSyncStatus = 1) AS synced_products,
--        (SELECT COUNT(*) FROM mt_kcg_clue_pool)                       AS pool_rows;
