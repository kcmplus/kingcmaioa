-- ============================================================
-- 供应商中心 · 菜单按钮权限初始化
-- 菜单 ID：870110000000000021（kcgSuppliera51c2）
-- 执行后：系统管理 → 角色权限 → 供应商中心 → 按钮权限 可勾选配置
-- 角色建议（按业务阶段）：
--   开发专员：btn_add / btn_edit / btn_detail / btn_submit / btn_batchSubmit
--             / btn_withdraw / btn_batchWithdraw / btn_reapply / btn_batchReapply / btn_import
--   供应商管理主管：btn_detail / btn_audit / btn_batchAudit / btn_suspend / btn_batchSuspend
--                   / btn_terminate / btn_batchTerminate / btn_restore / btn_batchRestore / btn_export
--   采购负责人：btn_detail / btn_export（采购清单阶段后续扩展）
--   品牌维护（弹框，与列表新增/删除区分）：
--     btn_brandAdd / btn_brandRemove / btn_batchBrandRemove
-- ============================================================

-- 确保菜单已开启按钮权限
UPDATE base_module
SET f_is_button_authorize = 1,
    f_last_modify_time = NOW()
WHERE f_id = '870110000000000021' OR f_en_code = 'kcgSuppliera51c2';

-- ---------- 基础操作 ----------
INSERT INTO base_module_button (
  f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,
  f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id
) SELECT '870110000000000121','-1','新增','btn_add','',NULL,'870110000000000021',1,1,NOW(),'admin','0'
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_id='870110000000000121' OR (f_module_id='870110000000000021' AND f_en_code='btn_add'));

INSERT INTO base_module_button (
  f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,
  f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id
) SELECT '870110000000000122','-1','编辑','btn_edit','',NULL,'870110000000000021',1,2,NOW(),'admin','0'
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_id='870110000000000122' OR (f_module_id='870110000000000021' AND f_en_code='btn_edit'));

INSERT INTO base_module_button (
  f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,
  f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id
) SELECT '870110000000000123','-1','查看','btn_detail','',NULL,'870110000000000021',1,3,NOW(),'admin','0'
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_id='870110000000000123' OR (f_module_id='870110000000000021' AND f_en_code='btn_detail'));

INSERT INTO base_module_button (
  f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,
  f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id
) SELECT '870110000000000124','-1','删除','btn_remove','',NULL,'870110000000000021',1,4,NOW(),'admin','0'
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_id='870110000000000124' OR (f_module_id='870110000000000021' AND f_en_code='btn_remove'));

INSERT INTO base_module_button (
  f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,
  f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id
) SELECT '870110000000000125','-1','批量删除','btn_batchRemove','',NULL,'870110000000000021',1,5,NOW(),'admin','0'
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_id='870110000000000125' OR (f_module_id='870110000000000021' AND f_en_code='btn_batchRemove'));

INSERT INTO base_module_button (
  f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,
  f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id
) SELECT '870110000000000126','-1','导入','btn_import','',NULL,'870110000000000021',1,6,NOW(),'admin','0'
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_id='870110000000000126' OR (f_module_id='870110000000000021' AND f_en_code='btn_import'));

INSERT INTO base_module_button (
  f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,
  f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id
) SELECT '870110000000000127','-1','导出','btn_export','',NULL,'870110000000000021',1,7,NOW(),'admin','0'
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_id='870110000000000127' OR (f_module_id='870110000000000021' AND f_en_code='btn_export'));

-- ---------- 建联 / 审核流程 ----------
INSERT INTO base_module_button (
  f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,
  f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id
) SELECT '870110000000000131','-1','提交审核','btn_submit','',NULL,'870110000000000021',1,10,NOW(),'admin','0'
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_id='870110000000000131' OR (f_module_id='870110000000000021' AND f_en_code='btn_submit'));

INSERT INTO base_module_button (
  f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,
  f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id
) SELECT '870110000000000132','-1','批量提交审核','btn_batchSubmit','',NULL,'870110000000000021',1,11,NOW(),'admin','0'
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_id='870110000000000132' OR (f_module_id='870110000000000021' AND f_en_code='btn_batchSubmit'));

INSERT INTO base_module_button (
  f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,
  f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id
) SELECT '870110000000000133','-1','审核','btn_audit','',NULL,'870110000000000021',1,12,NOW(),'admin','0'
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_id='870110000000000133' OR (f_module_id='870110000000000021' AND f_en_code='btn_audit'));

INSERT INTO base_module_button (
  f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,
  f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id
) SELECT '870110000000000134','-1','批量审核','btn_batchAudit','',NULL,'870110000000000021',1,13,NOW(),'admin','0'
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_id='870110000000000134' OR (f_module_id='870110000000000021' AND f_en_code='btn_batchAudit'));

INSERT INTO base_module_button (
  f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,
  f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id
) SELECT '870110000000000135','-1','撤回审核','btn_withdraw','',NULL,'870110000000000021',1,14,NOW(),'admin','0'
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_id='870110000000000135' OR (f_module_id='870110000000000021' AND f_en_code='btn_withdraw'));

INSERT INTO base_module_button (
  f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,
  f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id
) SELECT '870110000000000136','-1','批量撤回审核','btn_batchWithdraw','',NULL,'870110000000000021',1,15,NOW(),'admin','0'
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_id='870110000000000136' OR (f_module_id='870110000000000021' AND f_en_code='btn_batchWithdraw'));

-- ---------- 合作状态流转 ----------
INSERT INTO base_module_button (
  f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,
  f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id
) SELECT '870110000000000141','-1','暂停合作','btn_suspend','',NULL,'870110000000000021',1,20,NOW(),'admin','0'
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_id='870110000000000141' OR (f_module_id='870110000000000021' AND f_en_code='btn_suspend'));

INSERT INTO base_module_button (
  f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,
  f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id
) SELECT '870110000000000142','-1','批量暂停合作','btn_batchSuspend','',NULL,'870110000000000021',1,21,NOW(),'admin','0'
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_id='870110000000000142' OR (f_module_id='870110000000000021' AND f_en_code='btn_batchSuspend'));

INSERT INTO base_module_button (
  f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,
  f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id
) SELECT '870110000000000143','-1','终止合作','btn_terminate','',NULL,'870110000000000021',1,22,NOW(),'admin','0'
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_id='870110000000000143' OR (f_module_id='870110000000000021' AND f_en_code='btn_terminate'));

INSERT INTO base_module_button (
  f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,
  f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id
) SELECT '870110000000000144','-1','批量终止合作','btn_batchTerminate','',NULL,'870110000000000021',1,23,NOW(),'admin','0'
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_id='870110000000000144' OR (f_module_id='870110000000000021' AND f_en_code='btn_batchTerminate'));

INSERT INTO base_module_button (
  f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,
  f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id
) SELECT '870110000000000145','-1','恢复合作','btn_restore','',NULL,'870110000000000021',1,24,NOW(),'admin','0'
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_id='870110000000000145' OR (f_module_id='870110000000000021' AND f_en_code='btn_restore'));

INSERT INTO base_module_button (
  f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,
  f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id
) SELECT '870110000000000146','-1','批量恢复合作','btn_batchRestore','',NULL,'870110000000000021',1,25,NOW(),'admin','0'
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_id='870110000000000146' OR (f_module_id='870110000000000021' AND f_en_code='btn_batchRestore'));

INSERT INTO base_module_button (
  f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,
  f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id
) SELECT '870110000000000147','-1','重新申请合作','btn_reapply','',NULL,'870110000000000021',1,26,NOW(),'admin','0'
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_id='870110000000000147' OR (f_module_id='870110000000000021' AND f_en_code='btn_reapply'));

INSERT INTO base_module_button (
  f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,
  f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id
) SELECT '870110000000000148','-1','批量重新申请','btn_batchReapply','',NULL,'870110000000000021',1,27,NOW(),'admin','0'
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_id='870110000000000148' OR (f_module_id='870110000000000021' AND f_en_code='btn_batchReapply'));

-- ---------- 品牌弹框维护（与列表 btn_add / btn_remove / btn_batchRemove 区分） ----------
INSERT INTO base_module_button (
  f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,
  f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id
) SELECT '870110000000000151','-1','新增品牌','btn_brandAdd','',NULL,'870110000000000021',1,30,NOW(),'admin','0'
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_id='870110000000000151' OR (f_module_id='870110000000000021' AND f_en_code='btn_brandAdd'));

INSERT INTO base_module_button (
  f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,
  f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id
) SELECT '870110000000000152','-1','删除品牌','btn_brandRemove','',NULL,'870110000000000021',1,31,NOW(),'admin','0'
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_id='870110000000000152' OR (f_module_id='870110000000000021' AND f_en_code='btn_brandRemove'));

INSERT INTO base_module_button (
  f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,
  f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id
) SELECT '870110000000000153','-1','批量删除品牌','btn_batchBrandRemove','',NULL,'870110000000000021',1,32,NOW(),'admin','0'
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_id='870110000000000153' OR (f_module_id='870110000000000021' AND f_en_code='btn_batchBrandRemove'));

-- 校验
SELECT f_id, f_full_name, f_en_code, f_sort_code, f_enabled_mark
FROM base_module_button
WHERE f_module_id = '870110000000000021'
ORDER BY f_sort_code, f_en_code;
