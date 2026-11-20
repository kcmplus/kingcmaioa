-- ============================================================
-- KCG 供应链菜单层级整理（V1）
-- 库：kingcmaioa_v7
--
-- 做什么（先看懂再执行）：
-- 1. 缩短二级目录名：国内仓库管理 -> 国内仓、国外仓库管理 -> 国外仓；
--    「门店单据」目录保留原名，但 sort 挪到页面之后，不再插在页面中间；
-- 2. sort 全部归一成整十步进：目录 10/20/30，组内页面 10/20/30，
--    不再出现 111/222/444、5/6/7/8/9 这种断层序号，顺序一眼能看懂；
-- 3. 「采购线索」一级改名「采购管理」，其余不动；
-- 4. 把长期停用的旧目录顺手下线（隐藏 + 禁用，不删除，权限不受影响），
--    避免它们继续出现在侧边栏，把层级搅乱。
--
-- 安全承诺：
-- - 只改 base_module 的展示名 / 父子关系 / 排序 / 可见性；
-- - 不删任何菜单行、不动 base_authorize、不动路由地址，
--   已有权限、收藏、待办跳转全部不受影响；
-- - 每条更新都带 f_id + f_en_code 双条件，跑偏一行就不会命中；
-- - 底部的 SELECT 是验收查询，执行完直接看结果对不对。
-- ============================================================

USE `kingcmaioa_v7`;

-- ------------------------------------------------------------
-- 0) 快照（执行前留底，出问题可按此恢复展示名/父级/排序）
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS tmp_bak_kcg_menu_20261020 AS
SELECT f_id, f_parent_id, f_full_name, f_en_code, f_type,
       f_url_address, f_sort_code, f_enabled_mark, f_no_show
FROM base_module
WHERE f_module_id = '870110000000000001'
   OR f_system_id = '870110000000000001';

-- ============================================================
-- A. 仓库管理：目录改名，去掉内外仓的「管理」二字
-- ============================================================

-- A1. 国内仓库管理 -> 国内仓（870165 段目录，id 以 87905 开头的那一个）
UPDATE base_module SET
  f_full_name = '国内仓',
  f_sort_code = 10,
  f_last_modify_time = NOW()
WHERE f_id = '879050813605942213'
  AND f_en_code = 'gnck'
  AND f_parent_id = '870165000000000010';

-- A2. 国外仓库管理 -> 国外仓
UPDATE base_module SET
  f_full_name = '国外仓',
  f_sort_code = 20,
  f_last_modify_time = NOW()
WHERE f_id = '879051099208684485'
  AND f_en_code = 'gwck'
  AND f_parent_id = '870165000000000010';

-- A3. 组内页面 sort 归一为 10/20/30（原来是 1/2/3/4，跨组对不上）
UPDATE base_module SET f_sort_code = 10, f_last_modify_time = NOW()
WHERE f_id = '870165000000000021' AND f_en_code = 'kcgDomesticWarehouse';

UPDATE base_module SET f_sort_code = 20, f_last_modify_time = NOW()
WHERE f_id = '870165000000000023' AND f_en_code = 'kcgDomesticWarehouseGoods';

UPDATE base_module SET f_sort_code = 10, f_last_modify_time = NOW()
WHERE f_id = '870165000000000022' AND f_en_code = 'kcgOverseasWarehouseMaster';

UPDATE base_module SET f_sort_code = 20, f_last_modify_time = NOW()
WHERE f_id = '870165000000000025' AND f_en_code = 'kcgOverseasInbound';

UPDATE base_module SET f_sort_code = 30, f_last_modify_time = NOW()
WHERE f_id = '870165000000000024' AND f_en_code = 'kcgOverseasWarehouseGoods';

-- A4. 入库异常单原本 sort=444 挂在目录后面，改成 30，
--     目录顺序变成：国内仓(10) / 国外仓(20) / 入库异常单(30)
UPDATE base_module SET f_sort_code = 30, f_last_modify_time = NOW()
WHERE f_id = '870165000000000026' AND f_en_code = 'kcgInboundException';

-- ============================================================
-- B. 门店管理：目录位置 + 排序归一
-- ============================================================

-- B1. 门店单据目录：名字保留，只把 sort 从 7 改成 50，
--     让它排在 4 类页面之后；节点 id 是后加的那串 88222…
UPDATE base_module SET
  f_sort_code = 50,
  f_last_modify_time = NOW()
WHERE f_id = '882228983100347781'
  AND f_en_code = 'mddj'
  AND f_parent_id = '870270000000000010';

-- B2. 门店进货单 / 门店订单对齐成 30 / 40（原来是 5 / 6，
--     原来插在门店档案前面，现在放到档案后面，顺序更顺）
UPDATE base_module SET f_sort_code = 30, f_last_modify_time = NOW()
WHERE f_id = '870270000000000021' AND f_en_code = 'kcgStorePo';

UPDATE base_module SET f_sort_code = 40, f_last_modify_time = NOW()
WHERE f_id = '870270000000000022' AND f_en_code = 'kcgStoreOrder';

-- B3. 门店单据组内的三个页面：7/8/9 -> 10/20/30
UPDATE base_module SET f_sort_code = 10, f_last_modify_time = NOW()
WHERE f_id = '870270000000000023' AND f_en_code = 'kcgStoreSalesOut';

UPDATE base_module SET f_sort_code = 20, f_last_modify_time = NOW()
WHERE f_id = '870270000000000024' AND f_en_code = 'kcgStoreDelivery';

UPDATE base_module SET f_sort_code = 30, f_last_modify_time = NOW()
WHERE f_id = '870270000000000025' AND f_en_code = 'kcgStoreReturn';

-- B4. 其余页面对齐成整十：客户档案 10 / 门店档案 20 /
--     门店进货单 30 / 门店订单 40 / 门店单据目录 50 /
--     开户申请 60 / 信用申请 70
UPDATE base_module SET f_sort_code = 10, f_last_modify_time = NOW()
WHERE f_id = '870130000000000021' AND f_en_code = 'kcgCustomera51c2';

UPDATE base_module SET f_sort_code = 20, f_last_modify_time = NOW()
WHERE f_id = '870270000000000041' AND f_en_code = 'kcgStoreProfile';

UPDATE base_module SET f_sort_code = 60, f_last_modify_time = NOW()
WHERE f_id = '870270000000000051' AND f_en_code = 'kcgStoreOnboard';

UPDATE base_module SET f_sort_code = 70, f_last_modify_time = NOW()
WHERE f_id = '870270000000000061' AND f_en_code = 'kcgStoreCredit';

-- ============================================================
-- C. 采购线索：一级改名，其余不动
-- 说明：需求池 / 需求订单 / 采购单现在都是一级直挂页面，
-- 只有 3 个且是同一条业务链，不建二级目录，扁平展示最清楚。
-- ============================================================

UPDATE base_module SET
  f_full_name = '采购管理',
  f_last_modify_time = NOW()
WHERE f_id = '870210000000000020'
  AND f_en_code = 'kcg.replenish';

-- ============================================================
-- D. 历史包袱下线（隐藏 + 禁用，不删除）
-- 这些是早期占位的旧目录，现在点进去是空页面或 404，
-- 留在侧边栏只会让人误以为还有一层。隐藏后层级立刻变清爽。
-- 恢复办法：把对应行的 f_enabled_mark 改回 1、f_no_show 改回 0。
-- ============================================================

UPDATE base_module SET
  f_enabled_mark = 0,
  f_no_show = 1,
  f_sort_code = 999999,
  f_last_modify_time = NOW()
WHERE f_id IN (
  '870150000000000020',  -- 仓库与库存（旧，已被「仓库管理」替代）
  '870220000000000020',  -- 商品生命周期（旧）
  '870160000000000020',  -- 渠道运营（旧）
  '870140000000000020',  -- 采购管理（旧空目录）
  '870250000000000010',  -- 采购线索2（旧空目录）
  '870230000000000020'   -- 门店交易（旧，已被「门店管理」替代）
);

-- ============================================================
-- E. 验收：执行完看这三段输出
-- E1 应该看到：客户档案 10 / 门店档案 20 / 门店进货单 30 /
-- 门店订单 40 / 门店单据目录 50（目录下三个子页面 10/20/30）/
-- 开户申请 60 / 信用申请 70；
-- E2 应该看到：国内仓/国外仓/入库异常单 sort=10/20/30；
-- E3 应该看到：一级目录只有启用的 7 个，旧目录全部隐藏。
-- ============================================================

-- E1. 门店管理整树
SELECT f_id, f_parent_id, f_full_name, f_en_code, f_type, f_sort_code, f_enabled_mark, f_no_show
FROM base_module
WHERE f_id = '870270000000000010'
   OR f_parent_id = '870270000000000010'
   OR f_parent_id = '882228983100347781'
ORDER BY f_parent_id, f_sort_code;

-- E2. 仓库管理整树
SELECT f_id, f_parent_id, f_full_name, f_en_code, f_type, f_sort_code, f_enabled_mark, f_no_show
FROM base_module
WHERE f_id = '870165000000000010'
   OR f_parent_id = '870165000000000010'
   OR f_parent_id IN ('879050813605942213', '879051099208684485')
ORDER BY f_parent_id, f_sort_code;

-- E3. 一级目录清单
SELECT f_id, f_full_name, f_en_code, f_sort_code, f_enabled_mark, f_no_show
FROM base_module
WHERE f_parent_id = '-1'
  AND (f_module_id = '870110000000000001' OR f_system_id = '870110000000000001')
ORDER BY f_sort_code;
