-- ============================================================
-- 采购单：采购场景「线索采购」改名「需求采购」· 历史数据同步
-- 库：kingcmaioa_v7
--
-- 背景：
--   采购场景存的是编码（poScene='clue'），前端由 options.ts 映射展示名，
--   所以历史 10 张来自需求订单的采购单，改完前端会自动显示「需求采购」，
--   这里只需要把已经落库的文案（订单备注 / 操作日志）里的「线索订单」同步成
--   「需求订单」，与菜单「需求订单」保持一致。
--
-- 安全承诺：
--   - 只替换固定前缀「由线索订单」，不碰来源单号（CL-xxx）、金额、状态等字段；
--   - 带 poScene='clue' / LIKE 双条件，不会误伤其他场景的采购单；
--   - 可重复执行（REPLACE 幂等）。
-- ============================================================

USE `kingcmaioa_v7`;

-- 1) 采购单备注
UPDATE mt_kcg_purchase
SET remark = REPLACE(remark, '由线索订单', '由需求订单'),
    f_last_modify_time = NOW()
WHERE poScene = 'clue'
  AND remark LIKE '%由线索订单%';

-- 2) 采购单操作日志
UPDATE mt_kcg_purchase_log
SET logRemark = REPLACE(logRemark, '由线索订单', '由需求订单')
WHERE logRemark LIKE '%由线索订单%';

-- 3) 验收：应全部返回 0
SELECT
  (SELECT COUNT(*) FROM mt_kcg_purchase WHERE remark LIKE '%由线索订单%')        AS po_remain,
  (SELECT COUNT(*) FROM mt_kcg_purchase WHERE poScene = 'clue')                  AS clue_po_count,
  (SELECT COUNT(*) FROM mt_kcg_purchase_log WHERE logRemark LIKE '%由线索订单%') AS log_remain;

-- 4) 验收：10 张需求采购单（场景值仍为 clue，页面显示「需求采购」）
SELECT f_id, poNo, poScene, remark
FROM mt_kcg_purchase
WHERE poScene = 'clue'
ORDER BY poNo;
