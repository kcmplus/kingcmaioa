-- =============================================================================
-- 门店编号统一：KCGSTR-00128 格式 + 全局唯一
-- 背景（OBS-03 / docx 第 4 点）：
--   历史版本分别产出 KCG-S00128、STR-00128、ST20260926001 三种编号，
--   客户要求门店统一命名为 KCGSTR-00128，且每个门店编码系统唯一生成。
--
-- 执行前请先备份：
--   CREATE TABLE mt_kcg_sm_store_bak_20261022 AS SELECT * FROM mt_kcg_sm_store;
--   CREATE TABLE mt_kcg_customer_store_bak_20261022 AS SELECT * FROM mt_kcg_customer_store;
--
-- 注意：按现有记录顺序重新编号，会改变既有门店编号，执行前需与客户确认。
-- =============================================================================

-- 1) 建立临时序号表（按创建时间顺序）
DROP TEMPORARY TABLE IF EXISTS tmp_store_seq;
CREATE TEMPORARY TABLE tmp_store_seq AS
SELECT f_id, ROW_NUMBER() OVER (ORDER BY f_creator_time, f_id) AS seq
  FROM mt_kcg_sm_store;

-- 2) 门店管理表：门店编号统一为 KCGSTR-0xxxx
UPDATE mt_kcg_sm_store s
  JOIN tmp_store_seq t ON t.f_id = s.f_id
   SET s.storeNo = CONCAT('KCGSTR-', LPAD(CAST(t.seq AS UNSIGNED), 5, '0'));

-- 3) 客户门店子表：编号与门店管理保持一致
UPDATE mt_kcg_customer_store cs
  JOIN mt_kcg_sm_store s ON s.f_id = cs.smStoreId
   SET cs.storeCode = s.storeNo
 WHERE cs.smStoreId IS NOT NULL;

-- 4) 无关联门店档案的子表记录：接着最大序号补齐
SET @seq := (SELECT COALESCE(MAX(CAST(SUBSTRING(storeNo, 8) AS UNSIGNED)), 0)
               FROM mt_kcg_sm_store);

UPDATE mt_kcg_customer_store
   SET storeCode = CONCAT('KCGSTR-', LPAD(CAST(@seq := @seq + 1 AS UNSIGNED), 5, '0'))
 WHERE storeCode IS NULL OR storeCode = '';

DROP TEMPORARY TABLE IF EXISTS tmp_store_seq;

-- =============================================================================
-- 校验：以下查询都应返回 0 行
-- =============================================================================
-- SELECT storeNo   FROM mt_kcg_sm_store      WHERE storeNo   NOT REGEXP '^KCGSTR-[0-9]{5}$';
-- SELECT storeCode FROM mt_kcg_customer_store WHERE storeCode NOT REGEXP '^KCGSTR-[0-9]{5}$';
-- SELECT storeNo,   COUNT(*) c FROM mt_kcg_sm_store       GROUP BY storeNo   HAVING c > 1;
-- SELECT storeCode, COUNT(*) c FROM mt_kcg_customer_store GROUP BY storeCode HAVING c > 1;
