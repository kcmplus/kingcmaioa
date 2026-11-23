-- ============================================================
-- 供应链商品库 · 双审核按钮（幂等增量）
-- 菜单：870120000000000021（供应链商品库）
-- 执行后：角色权限 → 供应链商品库 → 勾选按钮
-- ============================================================

USE `kingcmaioa_v7`;

UPDATE base_module
SET f_is_button_authorize = 1,
    f_last_modify_time = NOW()
WHERE f_id = '870120000000000021';

-- 内部审核（沿用原按钮，改名）
INSERT INTO base_module_button (
  f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,
  f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id
) SELECT '870120000000000161','-1','提交内部审核','btn_submitAudit','',NULL,'870120000000000021',1,40,NOW(),'admin','0'
FROM DUAL WHERE NOT EXISTS (
  SELECT 1 FROM base_module_button
  WHERE f_id='870120000000000161' OR (f_module_id='870120000000000021' AND f_en_code='btn_submitAudit')
);

INSERT INTO base_module_button (
  f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,
  f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id
) SELECT '870120000000000162','-1','内部审核','btn_audit','',NULL,'870120000000000021',1,41,NOW(),'admin','0'
FROM DUAL WHERE NOT EXISTS (
  SELECT 1 FROM base_module_button
  WHERE f_id='870120000000000162' OR (f_module_id='870120000000000021' AND f_en_code='btn_audit')
);

UPDATE base_module_button SET f_full_name='提交内部审核', f_last_modify_time=NOW()
WHERE f_module_id='870120000000000021' AND f_en_code='btn_submitAudit';

UPDATE base_module_button SET f_full_name='内部审核', f_last_modify_time=NOW()
WHERE f_module_id='870120000000000021' AND f_en_code='btn_audit';

-- 供应商审核
INSERT INTO base_module_button (
  f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,
  f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id
) SELECT '870120000000000163','-1','提交供应商审核','btn_submitSupplierAudit','',NULL,'870120000000000021',1,38,NOW(),'admin','0'
FROM DUAL WHERE NOT EXISTS (
  SELECT 1 FROM base_module_button
  WHERE f_id='870120000000000163' OR (f_module_id='870120000000000021' AND f_en_code='btn_submitSupplierAudit')
);

INSERT INTO base_module_button (
  f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,
  f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id
) SELECT '870120000000000164','-1','供应商审核','btn_auditSupplier','',NULL,'870120000000000021',1,39,NOW(),'admin','0'
FROM DUAL WHERE NOT EXISTS (
  SELECT 1 FROM base_module_button
  WHERE f_id='870120000000000164' OR (f_module_id='870120000000000021' AND f_en_code='btn_auditSupplier')
);

SELECT f_id, f_full_name, f_en_code, f_sort_code
FROM base_module_button
WHERE f_module_id = '870120000000000021'
  AND f_en_code IN ('btn_submitSupplierAudit','btn_auditSupplier','btn_submitAudit','btn_audit')
ORDER BY f_sort_code;
