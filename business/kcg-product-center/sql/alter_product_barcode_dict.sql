-- ============================================================
-- 商品中心：商品条码 / UPC 基础数据字典（下拉维护）
-- 库：kingcmaioa_v7（幂等，可重复执行）
-- 编码：kcg_product_barcode
-- 维护入口：基础数据页；商品主档「商品条码 / UPC」下拉引用
-- ============================================================

INSERT INTO `mt_kcg_base_type` (`f_id`,`fullName`,`enCode`,`parentId`,`isTree`,`sortCode`,`enabledMark`,`f_tenant_id`,`f_creator_time`)
SELECT '870140000000001022','商品条码/UPC','kcg_product_barcode','0',0,22,1,'0',NOW()
FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM `mt_kcg_base_type` WHERE `enCode` = 'kcg_product_barcode');

-- 示例条码（正式数据请在【基础数据】维护；fullName/enCode 均存条码值）
-- f_id 避开 002201~002204（已被供应商类型占用）
INSERT INTO `mt_kcg_base_data` (`f_id`,`typeId`,`parentId`,`fullName`,`enCode`,`textColor`,`sortCode`,`enabledMark`,`f_tenant_id`,`f_creator_time`)
SELECT t.f_id,
       (SELECT `f_id` FROM `mt_kcg_base_type` WHERE `enCode` = 'kcg_product_barcode' LIMIT 1),
       '0', t.fullName, t.enCode, t.textColor, t.sortCode, 1, '0', NOW()
FROM (
  SELECT '870140000000002211' AS f_id, '6901234567890' AS fullName, '6901234567890' AS enCode, '#7367f0' AS textColor, 1 AS sortCode UNION ALL
  SELECT '870140000000002212', '012345678905', '012345678905', '#00cfe8', 2
) t
WHERE NOT EXISTS (
  SELECT 1 FROM `mt_kcg_base_data` d
  WHERE d.`f_id` = t.f_id
     OR (
       d.`enCode` = t.enCode
       AND d.`typeId` = (SELECT `f_id` FROM `mt_kcg_base_type` WHERE `enCode` = 'kcg_product_barcode' LIMIT 1)
     )
);

SELECT t.`enCode` AS typeCode, t.`fullName` AS typeName, d.`fullName` AS barcode, d.`enCode` AS barcodeCode
FROM `mt_kcg_base_type` t
LEFT JOIN `mt_kcg_base_data` d ON d.`typeId` = t.`f_id`
WHERE t.`enCode` = 'kcg_product_barcode'
ORDER BY d.`sortCode`;
