-- ============================================================
-- 供应链商品库 · 品牌弹框维护按钮（幂等增量）
-- 与列表 btn_remove / btn_batchRemove 区分：
--   btn_brandAdd         新增品牌
--   btn_brandRemove      删除品牌
--   btn_batchBrandRemove 批量删除品牌
-- 菜单：870120000000000021（供应链商品库）
-- 品牌数据与供应商中心共用基础数据编码：kcgSupplierBrand
-- 执行后：角色权限 → 供应链商品库 → 勾选上述三个按钮
-- ============================================================

USE `kingcmaioa_v7`;

UPDATE base_module
SET f_is_button_authorize = 1,
    f_last_modify_time = NOW()
WHERE f_id = '870120000000000021';

INSERT INTO base_module_button (
  f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,
  f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id
) SELECT '870120000000000151','-1','新增品牌','btn_brandAdd','',NULL,'870120000000000021',1,30,NOW(),'admin','0'
FROM DUAL WHERE NOT EXISTS (
  SELECT 1 FROM base_module_button
  WHERE f_id='870120000000000151' OR (f_module_id='870120000000000021' AND f_en_code='btn_brandAdd')
);

INSERT INTO base_module_button (
  f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,
  f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id
) SELECT '870120000000000152','-1','删除品牌','btn_brandRemove','',NULL,'870120000000000021',1,31,NOW(),'admin','0'
FROM DUAL WHERE NOT EXISTS (
  SELECT 1 FROM base_module_button
  WHERE f_id='870120000000000152' OR (f_module_id='870120000000000021' AND f_en_code='btn_brandRemove')
);

INSERT INTO base_module_button (
  f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,
  f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id
) SELECT '870120000000000153','-1','批量删除品牌','btn_batchBrandRemove','',NULL,'870120000000000021',1,32,NOW(),'admin','0'
FROM DUAL WHERE NOT EXISTS (
  SELECT 1 FROM base_module_button
  WHERE f_id='870120000000000153' OR (f_module_id='870120000000000021' AND f_en_code='btn_batchBrandRemove')
);

SELECT f_id, f_full_name, f_en_code, f_sort_code
FROM base_module_button
WHERE f_module_id = '870120000000000021'
  AND f_en_code IN ('btn_brandAdd', 'btn_brandRemove', 'btn_batchBrandRemove')
ORDER BY f_sort_code;
