-- =============================================================================
-- 菜单文案统一：需求池 → 补货商品库
-- 客户要求：
--   1. 左侧菜单「采购线索」改为「采购管理」
--   2. 子菜单「线索」改为「需求单」
--   3.「线索池」改为「补货商品库」
-- 本脚本幂等，可重复执行
-- =============================================================================

-- 一级菜单：采购线索 → 采购管理
UPDATE base_module
   SET f_full_name = '采购管理'
 WHERE f_id = '870210000000000020' AND f_full_name = '采购线索';

-- 子菜单：需求订单 → 需求单（客户指定名称）
UPDATE base_module
   SET f_full_name = '需求单'
 WHERE f_id = '870120000000000032' AND f_full_name = '需求订单';

-- 补货商品库（只调整显示名称，不改变原有数据及业务规则）
UPDATE base_module
   SET f_full_name = '补货商品库'
 WHERE f_id = '870240000000000021'
   AND f_full_name IN ('采购需求池', '线索池', '需求池', 'KCG线索商品池', '补货商品库');

-- 供应链商品库下的原需求池菜单统一更名
UPDATE base_module
   SET f_full_name = '补货商品库'
 WHERE f_id = '870120000000000031'
   AND f_full_name IN ('KCG线索商品池', '需求池', '补货商品库');

-- 隐藏页：新建线索订单 / 从线索创建采购单
UPDATE base_module
   SET f_full_name = '新建需求单'
 WHERE f_id = '870250000000000031' AND f_full_name = '新建线索订单';

UPDATE base_module
   SET f_full_name = '从需求单创建采购单'
 WHERE f_id = '870250000000000041' AND f_full_name = '从线索创建采购单';

-- 已废弃的重复菜单组「采购线索2」保持停用，避免出现两个同名父级
UPDATE base_module
   SET f_enabled_mark = 0
 WHERE f_id = '870250000000000010' AND f_full_name = '采购线索2';

-- 校验
-- SELECT f_id, f_parent_id, f_full_name, f_en_code, f_url_address
--   FROM base_module
--  WHERE f_id IN ('870210000000000020','870120000000000032','870240000000000021',
--                 '870120000000000031','870250000000000031','870250000000000041');
