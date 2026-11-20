-- ============================================================
-- 商品类目：确保树形 + 补齐各一级下的二级项
-- 库：kingcmaioa_v7
-- ============================================================

-- 1) 分类标记为树形（基础数据页可「加子项」）
UPDATE `mt_kcg_base_type`
SET `isTree` = 1, `f_last_modify_time` = NOW()
WHERE `enCode` = 'kcg_category';

-- 2) 补插二级类目（已存在则跳过）
INSERT INTO `mt_kcg_base_data` (`f_id`,`typeId`,`parentId`,`fullName`,`enCode`,`textColor`,`sortCode`,`enabledMark`,`f_tenant_id`,`f_creator_time`)
SELECT * FROM (
  -- 方便食品
  SELECT '870140000000002037' AS f_id,'870140000000001004' AS typeId,'870140000000002031' AS parentId,'方便面' AS fullName,'instant_noodle' AS enCode,'#28c76f' AS textColor,1 AS sortCode,1 AS enabledMark,'0' AS f_tenant_id,NOW() AS f_creator_time UNION ALL
  SELECT '870140000000002038','870140000000001004','870140000000002031','速食粥','instant_porridge','#00cfe8',2,1,'0',NOW() UNION ALL
  SELECT '870140000000002039','870140000000001004','870140000000002031','自热食品','self_heating','#ff9f43',3,1,'0',NOW() UNION ALL
  -- 休闲食品
  SELECT '870140000000002040','870140000000001004','870140000000002032','坚果炒货','nuts','#ff9f43',1,1,'0',NOW() UNION ALL
  SELECT '870140000000002045','870140000000001004','870140000000002032','膨化食品','puffed','#ea5455',2,1,'0',NOW() UNION ALL
  SELECT '870140000000002046','870140000000001004','870140000000002032','糖果巧克力','candy','#7367f0',3,1,'0',NOW() UNION ALL
  -- 乳制品
  SELECT '870140000000002047','870140000000001004','870140000000002033','液态奶','milk','#00cfe8',1,1,'0',NOW() UNION ALL
  SELECT '870140000000002048','870140000000001004','870140000000002033','酸奶','yogurt','#28c76f',2,1,'0',NOW() UNION ALL
  SELECT '870140000000002049','870140000000001004','870140000000002033','奶粉','milk_powder','#7367f0',3,1,'0',NOW() UNION ALL
  -- 饮料（冰红茶/矿泉水种子里已有，补果汁）
  SELECT '870140000000002050','870140000000001004','870140000000002034','果汁','juice','#28c76f',3,1,'0',NOW()
) AS d
WHERE NOT EXISTS (SELECT 1 FROM `mt_kcg_base_data` x WHERE x.`f_id` = d.f_id OR (x.`typeId` = d.typeId AND x.`enCode` = d.enCode));
