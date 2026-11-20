-- ============================================================
-- KCG 链路菜单发布(修正版): 表 base_module, 父菜单=主数据 870110000000000020
-- 库: kingcmaioa_v7, 幂等可重复执行
-- ============================================================
INSERT INTO base_module (
  f_id, f_parent_id, f_type, f_full_name, f_en_code, f_category,
  f_url_address, f_page_address, f_icon, f_link_target,
  f_is_button_authorize, f_is_column_authorize, f_is_data_authorize, f_is_form_authorize,
  f_module_id, f_system_id, f_property_json, f_description,
  f_enabled_mark, f_sort_code, f_creator_time, f_creator_user_id, f_tenant_id, f_no_show
)
SELECT * FROM (
  SELECT '870130000000000031' AS f_id,'870110000000000020' AS f_parent_id,11 AS f_type,'线索池' AS f_full_name,'kcgCluePool' AS f_en_code,'Web' AS f_category,'kcg/cluePool/index' AS f_url_address,'kcg/cluePool/index' AS f_page_address,'icon-ym icon-ym-generator-dictionary' AS f_icon,'_self' AS f_link_target,1 AS f_is_button_authorize,1 AS f_is_column_authorize,1 AS f_is_data_authorize,1 AS f_is_form_authorize,'870130000000000010' AS f_module_id,'870110000000000001' AS f_system_id,'{"iconBackgroundColor":"","isTree":0,"moduleId":"870130000000000010","webType":2}' AS f_property_json,'KCG线索池' AS f_description,1 AS f_enabled_mark,31 AS f_sort_code,NOW() AS f_creator_time,'349057407209541' AS f_creator_user_id,'0' AS f_tenant_id,0 AS f_no_show UNION ALL
  SELECT '870130000000000032','870110000000000020',11,'线索订单','kcgClueOrder','Web','kcg/clueOrder/index','kcg/clueOrder/index','icon-ym icon-ym-generator-dictionary','_self',1,1,1,1,'870130000000000010','870110000000000001','{"iconBackgroundColor":"","isTree":0,"moduleId":"870130000000000010","webType":2}','KCG线索订单',1,32,NOW(),'349057407209541','0',0 UNION ALL
  SELECT '870130000000000033','870110000000000020',11,'国内收货','kcgReceipt','Web','kcg/receipt/index','kcg/receipt/index','icon-ym icon-ym-generator-dictionary','_self',1,1,1,1,'870130000000000010','870110000000000001','{"iconBackgroundColor":"","isTree":0,"moduleId":"870130000000000010","webType":2}','KCG国内收货',1,33,NOW(),'349057407209541','0',0 UNION ALL
  SELECT '870130000000000034','870110000000000020',11,'头程','kcgHeadship','Web','kcg/headship/index','kcg/headship/index','icon-ym icon-ym-generator-dictionary','_self',1,1,1,1,'870130000000000010','870110000000000001','{"iconBackgroundColor":"","isTree":0,"moduleId":"870130000000000010","webType":2}','KCG头程',1,34,NOW(),'349057407209541','0',0 UNION ALL
  SELECT '870130000000000035','870110000000000020',11,'美国仓入库','kcgInbound','Web','kcg/inbound/index','kcg/inbound/index','icon-ym icon-ym-generator-dictionary','_self',1,1,1,1,'870130000000000010','870110000000000001','{"iconBackgroundColor":"","isTree":0,"moduleId":"870130000000000010","webType":2}','KCG美国仓入库',1,35,NOW(),'349057407209541','0',0 UNION ALL
  SELECT '870130000000000036','870110000000000020',11,'费用分摊','kcgAllocation','Web','kcg/allocation/index','kcg/allocation/index','icon-ym icon-ym-generator-dictionary','_self',1,1,1,1,'870130000000000010','870110000000000001','{"iconBackgroundColor":"","isTree":0,"moduleId":"870130000000000010","webType":2}','KCG费用分摊',1,36,NOW(),'349057407209541','0',0
) AS t
WHERE NOT EXISTS (SELECT 1 FROM base_module x WHERE x.f_id = t.f_id OR x.f_en_code = t.f_en_code);
