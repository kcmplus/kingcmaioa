-- ============================================================
-- KCG 供应链 · 删除/批量删除按钮权限初始化（幂等）
-- 库：kingcmaioa_v7
-- 编码约定：btn_remove / btn_batchRemove（与供应商中心一致）
-- 执行后：系统管理 → 角色权限 → 对应菜单 → 按钮权限 勾选
-- ============================================================

USE `kingcmaioa_v7`;

-- 开启按钮授权
UPDATE base_module
SET f_is_button_authorize = 1,
    f_last_modify_time = NOW()
WHERE f_id IN (
  '870110000000000021', -- 供应商中心（已有，幂等）
  '870120000000000021', -- 供应链商品库
  '870130000000000025', -- 基础数据
  '870130000000000021', -- 客户档案
  '870140000000000021', -- 采购单
  '870250000000000021', -- 线索/需求订单
  '870240000000000021', -- 商品中心(选品)
  '870165000000000021', -- 国内仓库主档
  '870165000000000022', -- 国外仓库主档
  '870165000000000023', -- 国内仓库商品
  '870165000000000024', -- 国外仓库商品
  '870165000000000025', -- 国外仓入库
  '870165000000000026', -- 入库异常单
  '870165000000000027', -- 国内仓入库
  '870165000000000041', -- 头程运输单
  '870270000000000031', -- 客户公司总表
  '870270000000000041', -- 门店档案
  '870270000000000051', -- 开户申请
  '870270000000000061', -- 信用申请
  '870270000000000021', -- 门店进货单
  '870270000000000022', -- 门店订单
  '870270000000000023', -- 仓库拣货单
  '870270000000000024', -- 送货单
  '870270000000000025', -- 门店售后
  '870280000000000021', -- 销售发票
  '870280000000000022', -- Credit Memo
  '870280000000000023'  -- 客户结算单
);

-- 辅助：按模块插入删除/批量删除（不存在才插）
-- 按钮 ID 规则：菜单ID末位替换为按钮段，保证全局唯一

-- ---------- 商品库 ----------
INSERT INTO base_module_button (
  f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,
  f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id
) SELECT '870120000000000124','-1','删除','btn_remove','',NULL,'870120000000000021',1,90,NOW(),'admin','0'
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_module_id='870120000000000021' AND f_en_code='btn_remove');

INSERT INTO base_module_button (
  f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,
  f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id
) SELECT '870120000000000125','-1','批量删除','btn_batchRemove','',NULL,'870120000000000021',1,91,NOW(),'admin','0'
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_module_id='870120000000000021' AND f_en_code='btn_batchRemove');

-- ---------- 基础数据 ----------
INSERT INTO base_module_button (
  f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,
  f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id
) SELECT '870130000000000254','-1','删除','btn_remove','',NULL,'870130000000000025',1,90,NOW(),'admin','0'
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_module_id='870130000000000025' AND f_en_code='btn_remove');

INSERT INTO base_module_button (
  f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,
  f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id
) SELECT '870130000000000255','-1','批量删除','btn_batchRemove','',NULL,'870130000000000025',1,91,NOW(),'admin','0'
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_module_id='870130000000000025' AND f_en_code='btn_batchRemove');

-- ---------- 客户档案 ----------
INSERT INTO base_module_button (
  f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,
  f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id
) SELECT '870130000000000124','-1','删除','btn_remove','',NULL,'870130000000000021',1,90,NOW(),'admin','0'
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_module_id='870130000000000021' AND f_en_code='btn_remove');

INSERT INTO base_module_button (
  f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,
  f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id
) SELECT '870130000000000125','-1','批量删除','btn_batchRemove','',NULL,'870130000000000021',1,91,NOW(),'admin','0'
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_module_id='870130000000000021' AND f_en_code='btn_batchRemove');

-- ---------- 采购单 ----------
INSERT INTO base_module_button (
  f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,
  f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id
) SELECT '870140000000000124','-1','删除','btn_remove','',NULL,'870140000000000021',1,90,NOW(),'admin','0'
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_module_id='870140000000000021' AND f_en_code='btn_remove');

INSERT INTO base_module_button (
  f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,
  f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id
) SELECT '870140000000000125','-1','批量删除','btn_batchRemove','',NULL,'870140000000000021',1,91,NOW(),'admin','0'
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_module_id='870140000000000021' AND f_en_code='btn_batchRemove');

-- ---------- 线索/需求订单 ----------
INSERT INTO base_module_button (
  f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,
  f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id
) SELECT '870250000000000124','-1','删除','btn_remove','',NULL,'870250000000000021',1,90,NOW(),'admin','0'
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_module_id='870250000000000021' AND f_en_code='btn_remove');

INSERT INTO base_module_button (
  f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,
  f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id
) SELECT '870250000000000125','-1','批量删除','btn_batchRemove','',NULL,'870250000000000021',1,91,NOW(),'admin','0'
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_module_id='870250000000000021' AND f_en_code='btn_batchRemove');

-- ---------- 商品中心(选品) ----------
INSERT INTO base_module_button (
  f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,
  f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id
) SELECT '870240000000000124','-1','删除','btn_remove','',NULL,'870240000000000021',1,90,NOW(),'admin','0'
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_module_id='870240000000000021' AND f_en_code='btn_remove');

INSERT INTO base_module_button (
  f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,
  f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id
) SELECT '870240000000000125','-1','批量删除','btn_batchRemove','',NULL,'870240000000000021',1,91,NOW(),'admin','0'
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_module_id='870240000000000021' AND f_en_code='btn_batchRemove');

-- ---------- 仓库主档 / 库存 / 入库 / 头程 ----------
INSERT INTO base_module_button (f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id)
SELECT '870165000000000214','-1','删除','btn_remove','',NULL,'870165000000000021',1,90,NOW(),'admin','0' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_module_id='870165000000000021' AND f_en_code='btn_remove');
INSERT INTO base_module_button (f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id)
SELECT '870165000000000215','-1','批量删除','btn_batchRemove','',NULL,'870165000000000021',1,91,NOW(),'admin','0' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_module_id='870165000000000021' AND f_en_code='btn_batchRemove');

INSERT INTO base_module_button (f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id)
SELECT '870165000000000224','-1','删除','btn_remove','',NULL,'870165000000000022',1,90,NOW(),'admin','0' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_module_id='870165000000000022' AND f_en_code='btn_remove');
INSERT INTO base_module_button (f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id)
SELECT '870165000000000225','-1','批量删除','btn_batchRemove','',NULL,'870165000000000022',1,91,NOW(),'admin','0' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_module_id='870165000000000022' AND f_en_code='btn_batchRemove');

INSERT INTO base_module_button (f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id)
SELECT '870165000000000234','-1','删除','btn_remove','',NULL,'870165000000000023',1,90,NOW(),'admin','0' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_module_id='870165000000000023' AND f_en_code='btn_remove');
INSERT INTO base_module_button (f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id)
SELECT '870165000000000235','-1','批量删除','btn_batchRemove','',NULL,'870165000000000023',1,91,NOW(),'admin','0' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_module_id='870165000000000023' AND f_en_code='btn_batchRemove');

INSERT INTO base_module_button (f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id)
SELECT '870165000000000244','-1','删除','btn_remove','',NULL,'870165000000000024',1,90,NOW(),'admin','0' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_module_id='870165000000000024' AND f_en_code='btn_remove');
INSERT INTO base_module_button (f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id)
SELECT '870165000000000245','-1','批量删除','btn_batchRemove','',NULL,'870165000000000024',1,91,NOW(),'admin','0' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_module_id='870165000000000024' AND f_en_code='btn_batchRemove');

INSERT INTO base_module_button (f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id)
SELECT '870165000000000254','-1','删除','btn_remove','',NULL,'870165000000000025',1,90,NOW(),'admin','0' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_module_id='870165000000000025' AND f_en_code='btn_remove');
INSERT INTO base_module_button (f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id)
SELECT '870165000000000255','-1','批量删除','btn_batchRemove','',NULL,'870165000000000025',1,91,NOW(),'admin','0' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_module_id='870165000000000025' AND f_en_code='btn_batchRemove');

INSERT INTO base_module_button (f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id)
SELECT '870165000000000264','-1','删除','btn_remove','',NULL,'870165000000000026',1,90,NOW(),'admin','0' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_module_id='870165000000000026' AND f_en_code='btn_remove');
INSERT INTO base_module_button (f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id)
SELECT '870165000000000265','-1','批量删除','btn_batchRemove','',NULL,'870165000000000026',1,91,NOW(),'admin','0' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_module_id='870165000000000026' AND f_en_code='btn_batchRemove');

INSERT INTO base_module_button (f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id)
SELECT '870165000000000274','-1','删除','btn_remove','',NULL,'870165000000000027',1,90,NOW(),'admin','0' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_module_id='870165000000000027' AND f_en_code='btn_remove');
INSERT INTO base_module_button (f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id)
SELECT '870165000000000275','-1','批量删除','btn_batchRemove','',NULL,'870165000000000027',1,91,NOW(),'admin','0' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_module_id='870165000000000027' AND f_en_code='btn_batchRemove');

INSERT INTO base_module_button (f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id)
SELECT '870165000000000414','-1','删除','btn_remove','',NULL,'870165000000000041',1,90,NOW(),'admin','0' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_module_id='870165000000000041' AND f_en_code='btn_remove');
INSERT INTO base_module_button (f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id)
SELECT '870165000000000415','-1','批量删除','btn_batchRemove','',NULL,'870165000000000041',1,91,NOW(),'admin','0' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_module_id='870165000000000041' AND f_en_code='btn_batchRemove');

-- ---------- 门店管理 ----------
INSERT INTO base_module_button (f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id)
SELECT '870270000000000314','-1','删除','btn_remove','',NULL,'870270000000000031',1,90,NOW(),'admin','0' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_module_id='870270000000000031' AND f_en_code='btn_remove');
INSERT INTO base_module_button (f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id)
SELECT '870270000000000315','-1','批量删除','btn_batchRemove','',NULL,'870270000000000031',1,91,NOW(),'admin','0' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_module_id='870270000000000031' AND f_en_code='btn_batchRemove');

INSERT INTO base_module_button (f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id)
SELECT '870270000000000414','-1','删除','btn_remove','',NULL,'870270000000000041',1,90,NOW(),'admin','0' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_module_id='870270000000000041' AND f_en_code='btn_remove');
INSERT INTO base_module_button (f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id)
SELECT '870270000000000415','-1','批量删除','btn_batchRemove','',NULL,'870270000000000041',1,91,NOW(),'admin','0' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_module_id='870270000000000041' AND f_en_code='btn_batchRemove');

INSERT INTO base_module_button (f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id)
SELECT '870270000000000514','-1','删除','btn_remove','',NULL,'870270000000000051',1,90,NOW(),'admin','0' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_module_id='870270000000000051' AND f_en_code='btn_remove');
INSERT INTO base_module_button (f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id)
SELECT '870270000000000515','-1','批量删除','btn_batchRemove','',NULL,'870270000000000051',1,91,NOW(),'admin','0' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_module_id='870270000000000051' AND f_en_code='btn_batchRemove');

INSERT INTO base_module_button (f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id)
SELECT '870270000000000614','-1','删除','btn_remove','',NULL,'870270000000000061',1,90,NOW(),'admin','0' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_module_id='870270000000000061' AND f_en_code='btn_remove');
INSERT INTO base_module_button (f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id)
SELECT '870270000000000615','-1','批量删除','btn_batchRemove','',NULL,'870270000000000061',1,91,NOW(),'admin','0' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_module_id='870270000000000061' AND f_en_code='btn_batchRemove');

INSERT INTO base_module_button (f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id)
SELECT '870270000000000216','-1','删除','btn_remove','',NULL,'870270000000000021',1,90,NOW(),'admin','0' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_module_id='870270000000000021' AND f_en_code='btn_remove');
INSERT INTO base_module_button (f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id)
SELECT '870270000000000217','-1','批量删除','btn_batchRemove','',NULL,'870270000000000021',1,91,NOW(),'admin','0' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_module_id='870270000000000021' AND f_en_code='btn_batchRemove');

INSERT INTO base_module_button (f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id)
SELECT '870270000000000226','-1','删除','btn_remove','',NULL,'870270000000000022',1,90,NOW(),'admin','0' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_module_id='870270000000000022' AND f_en_code='btn_remove');
INSERT INTO base_module_button (f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id)
SELECT '870270000000000227','-1','批量删除','btn_batchRemove','',NULL,'870270000000000022',1,91,NOW(),'admin','0' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_module_id='870270000000000022' AND f_en_code='btn_batchRemove');

INSERT INTO base_module_button (f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id)
SELECT '870270000000000236','-1','删除','btn_remove','',NULL,'870270000000000023',1,90,NOW(),'admin','0' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_module_id='870270000000000023' AND f_en_code='btn_remove');
INSERT INTO base_module_button (f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id)
SELECT '870270000000000237','-1','批量删除','btn_batchRemove','',NULL,'870270000000000023',1,91,NOW(),'admin','0' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_module_id='870270000000000023' AND f_en_code='btn_batchRemove');

INSERT INTO base_module_button (f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id)
SELECT '870270000000000246','-1','删除','btn_remove','',NULL,'870270000000000024',1,90,NOW(),'admin','0' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_module_id='870270000000000024' AND f_en_code='btn_remove');
INSERT INTO base_module_button (f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id)
SELECT '870270000000000247','-1','批量删除','btn_batchRemove','',NULL,'870270000000000024',1,91,NOW(),'admin','0' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_module_id='870270000000000024' AND f_en_code='btn_batchRemove');

INSERT INTO base_module_button (f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id)
SELECT '870270000000000256','-1','删除','btn_remove','',NULL,'870270000000000025',1,90,NOW(),'admin','0' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_module_id='870270000000000025' AND f_en_code='btn_remove');
INSERT INTO base_module_button (f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id)
SELECT '870270000000000257','-1','批量删除','btn_batchRemove','',NULL,'870270000000000025',1,91,NOW(),'admin','0' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_module_id='870270000000000025' AND f_en_code='btn_batchRemove');

-- ---------- 财务 ----------
INSERT INTO base_module_button (f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id)
SELECT '870280000000000214','-1','删除','btn_remove','',NULL,'870280000000000021',1,90,NOW(),'admin','0' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_module_id='870280000000000021' AND f_en_code='btn_remove');
INSERT INTO base_module_button (f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id)
SELECT '870280000000000215','-1','批量删除','btn_batchRemove','',NULL,'870280000000000021',1,91,NOW(),'admin','0' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_module_id='870280000000000021' AND f_en_code='btn_batchRemove');

INSERT INTO base_module_button (f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id)
SELECT '870280000000000224','-1','删除','btn_remove','',NULL,'870280000000000022',1,90,NOW(),'admin','0' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_module_id='870280000000000022' AND f_en_code='btn_remove');
INSERT INTO base_module_button (f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id)
SELECT '870280000000000225','-1','批量删除','btn_batchRemove','',NULL,'870280000000000022',1,91,NOW(),'admin','0' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_module_id='870280000000000022' AND f_en_code='btn_batchRemove');

INSERT INTO base_module_button (f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id)
SELECT '870280000000000234','-1','删除','btn_remove','',NULL,'870280000000000023',1,90,NOW(),'admin','0' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_module_id='870280000000000023' AND f_en_code='btn_remove');
INSERT INTO base_module_button (f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id)
SELECT '870280000000000235','-1','批量删除','btn_batchRemove','',NULL,'870280000000000023',1,91,NOW(),'admin','0' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_module_id='870280000000000023' AND f_en_code='btn_batchRemove');

-- 供应商中心按钮已在 init_supplier_buttons.sql，这里仅保证存在
INSERT INTO base_module_button (f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id)
SELECT '870110000000000124','-1','删除','btn_remove','',NULL,'870110000000000021',1,4,NOW(),'admin','0' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_module_id='870110000000000021' AND f_en_code='btn_remove');
INSERT INTO base_module_button (f_id,f_parent_id,f_full_name,f_en_code,f_icon,f_url_address,f_module_id,f_enabled_mark,f_sort_code,f_creator_time,f_creator_user_id,f_tenant_id)
SELECT '870110000000000125','-1','批量删除','btn_batchRemove','',NULL,'870110000000000021',1,5,NOW(),'admin','0' FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM base_module_button WHERE f_module_id='870110000000000021' AND f_en_code='btn_batchRemove');

-- 验收
SELECT m.f_id AS module_id, m.f_full_name, b.f_en_code, b.f_full_name AS btn_name, b.f_enabled_mark
FROM base_module m
JOIN base_module_button b ON b.f_module_id = m.f_id
WHERE b.f_en_code IN ('btn_remove', 'btn_batchRemove')
  AND m.f_id LIKE '870%'
ORDER BY m.f_id, b.f_en_code;
