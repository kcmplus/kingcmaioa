-- ============================================================
-- 门店管理：仅保留四个可见业务菜单
-- 1 客户管理  kcg/customerCenter/index
-- 2 门店管理  kcg/storeMgmt/store/index
-- 3 开户申请  kcg/storeMgmt/onboard/index
-- 4 信用申请  kcg/storeMgmt/credit/index
-- ============================================================

UPDATE base_module SET f_full_name='门店管理', f_enabled_mark=1, f_no_show=0, f_sort_code=40
WHERE f_id='870270000000000010';

UPDATE base_module SET
  f_full_name='客户管理', f_en_code='kcgCustomera51c2',
  f_parent_id='870270000000000010',
  f_url_address='kcg/customerCenter/index', f_page_address='kcg/customerCenter/index',
  f_enabled_mark=1, f_no_show=0, f_sort_code=10, f_description='门店管理-客户管理'
WHERE f_id='870130000000000021';

UPDATE base_module SET
  f_full_name='门店管理',
  f_url_address='kcg/storeMgmt/store/index', f_page_address='kcg/storeMgmt/store/index',
  f_enabled_mark=1, f_no_show=0, f_sort_code=20, f_description='门店管理-门店列表'
WHERE f_id='870270000000000041';

UPDATE base_module SET
  f_full_name='开户申请',
  f_url_address='kcg/storeMgmt/onboard/index', f_page_address='kcg/storeMgmt/onboard/index',
  f_enabled_mark=1, f_no_show=0, f_sort_code=30, f_description='门店管理-开户申请'
WHERE f_id='870270000000000051';

UPDATE base_module SET
  f_full_name='信用申请',
  f_url_address='kcg/storeMgmt/credit/index', f_page_address='kcg/storeMgmt/credit/index',
  f_enabled_mark=1, f_no_show=0, f_sort_code=40, f_description='门店管理-信用申请'
WHERE f_id='870270000000000061';

UPDATE base_module SET f_enabled_mark=0, f_no_show=1
WHERE f_id IN (
  '870270000000000021','870270000000000022','870270000000000023',
  '870270000000000024','870270000000000025','870270000000000031'
);

UPDATE base_module SET f_enabled_mark=1, f_no_show=1
WHERE f_id IN (
  '870270000000000042','870270000000000043',
  '870270000000000052','870270000000000053',
  '870270000000000062','870270000000000063'
);
