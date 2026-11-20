-- ============================================================
-- 门店销售单据菜单更名：销售出库 -> 仓库拣货单，门店退货 -> 门店售后
-- 路由地址保持不变，不影响已有权限与收藏
-- ============================================================

USE `kingcmaioa_v7`;

UPDATE base_module SET
  f_full_name='仓库拣货单',
  f_last_modify_time=NOW()
WHERE f_id='870270000000000023'
  AND f_url_address='kcg/storeMgmt/salesOut/index';

UPDATE base_module SET
  f_full_name='门店售后',
  f_last_modify_time=NOW()
WHERE f_id='870270000000000025'
  AND f_url_address='kcg/storeMgmt/storeReturn/index';

SELECT f_id, f_full_name, f_en_code, f_url_address, f_enabled_mark, f_no_show, f_sort_code
FROM base_module
WHERE f_id IN ('870270000000000023','870270000000000025');
