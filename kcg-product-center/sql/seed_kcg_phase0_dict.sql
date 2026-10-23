-- ============================================================
-- KCG Phase0 字典种子(已执行 2026-10-04, 幂等可重复执行)
-- mt_kcg_base_type(f_id,fullName,enCode) / mt_kcg_base_data(f_id,typeId,parentId,fullName,enCode,sortCode)
-- 注意: f_id 001030~001039 / 003001~003095 已被客户字典占用, 本批使用 001100+/004001+
-- 库: kingcmaioa_v7
-- ============================================================

-- ---------- 分类 ----------
INSERT INTO `mt_kcg_base_type` (`f_id`,`fullName`,`enCode`,`parentId`,`isTree`,`sortCode`,`enabledMark`,`f_tenant_id`,`f_creator_time`)
SELECT * FROM (
  SELECT '870140000000001100' AS f_id,'线索同步状态' AS fullName,'kcg_clue_sync_status' AS enCode,'0' AS parentId,0 AS isTree,30 AS sortCode,1 AS enabledMark,'0' AS f_tenant_id,NOW() AS f_creator_time UNION ALL
  SELECT '870140000000001101','线索订单审核状态','kcg_clue_audit_status','0',0,31,1,'0',NOW() UNION ALL
  SELECT '870140000000001102','采购来源','kcg_po_source','0',0,32,1,'0',NOW() UNION ALL
  SELECT '870140000000001103','头程状态','kcg_firstmile_status','0',0,33,1,'0',NOW() UNION ALL
  SELECT '870140000000001104','入库状态','kcg_inbound_status','0',0,34,1,'0',NOW() UNION ALL
  SELECT '870140000000001105','分摊状态','kcg_alloc_status','0',0,35,1,'0',NOW() UNION ALL
  SELECT '870140000000001106','门店开户状态','kcg_store_account_status','0',0,36,1,'0',NOW() UNION ALL
  SELECT '870140000000001107','费用项','kcg_fee_item','0',0,37,1,'0',NOW() UNION ALL
  SELECT '870140000000001108','分摊基准','kcg_alloc_base','0',0,38,1,'0',NOW() UNION ALL
  SELECT '870140000000001109','KCG流程绑定','kcg_flow_binding','0',0,39,1,'0',NOW()
) AS t
WHERE NOT EXISTS (SELECT 1 FROM `mt_kcg_base_type` x WHERE x.`enCode` = t.enCode);

-- ---------- 字典项(依赖上节分类已存在; typeId 用子查询定位, f_id 004001+ 顺序: synced,failed,draft,pending_sales,pending_purchase,approved,rejected,clue,replenish,manual,draft,shipping,arrived,pending,partial,done,draft,balanced,locked,pending,approved,ocean,customs,insurance,unloading,volume,value,carton,product_compliance,clue_order,purchase_order,store_account,cost_adjust) ----------
-- 注: 本文件分类部分可直接执行; 字典项请执行 tmp_kcg_dict.py 或按上述顺序 INSERT(见 README_KCG_EXEC.md)。
