# -*- coding: utf-8 -*-
"""
历史供应商编码去日期迁移：
  SUP + yyyyMMdd + 4位  →  SUP + 4位

安全点：
1) 先写映射备份表，可回滚
2) 优先保留原末 4 位；冲突则随机重试保证唯一
3) 业务关联仍走 supplierId；本脚本只同步冗余编码字段
4) 对无有效 supplierId 的快照行，按旧编码映射更新
"""
from __future__ import annotations

import random
import sys
from datetime import datetime

import os

import pymysql

DB = dict(
    host=os.environ["KCG_MIGRATION_DB_HOST"],
    port=int(os.environ["KCG_MIGRATION_DB_PORT"]),
    user=os.environ["KCG_MIGRATION_DB_USER"],
    password=os.environ["KCG_MIGRATION_DB_PASSWORD"],
    database=os.environ["KCG_MIGRATION_DB_DATABASE"],
    charset="utf8mb4",
    autocommit=False,
)

OLD_RE = r"^SUP[0-9]{12}$"


def log(msg: str) -> None:
    print(f"[{datetime.now().strftime('%H:%M:%S')}] {msg}")


def ensure_bak_table(cur) -> None:
    cur.execute(
        """
CREATE TABLE IF NOT EXISTS `mt_kcg_supplier_code_migrate_bak` (
  `f_id` varchar(50) NOT NULL COMMENT '供应商ID',
  `old_code` varchar(64) NOT NULL COMMENT '原编码',
  `new_code` varchar(64) NOT NULL COMMENT '新编码',
  `migrated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`f_id`),
  KEY `idx_old_code` (`old_code`),
  KEY `idx_new_code` (`new_code`)
) COMMENT='供应商编码去日期迁移映射备份'
"""
    )


def used_codes(cur) -> set[str]:
    cur.execute(
        "SELECT supplierCode FROM mt_kcg_supplier WHERE supplierCode IS NOT NULL AND supplierCode<>''"
    )
    codes = {r[0] for r in cur.fetchall()}
    cur.execute("SELECT new_code FROM mt_kcg_supplier_code_migrate_bak")
    codes.update(r[0] for r in cur.fetchall())
    return codes


def alloc_new_code(old_code: str, occupied: set[str]) -> str:
    preferred = "SUP" + old_code[-4:]
    if preferred not in occupied:
        return preferred
    for _ in range(200):
        cand = "SUP" + f"{random.randint(0, 9999):04d}"
        if cand not in occupied:
            return cand
    raise RuntimeError(f"无法为 {old_code} 分配唯一新编码")


def main() -> int:
    conn = pymysql.connect(**DB)
    cur = conn.cursor()
    try:
        ensure_bak_table(cur)

        cur.execute(
            "SELECT f_id, supplierCode FROM mt_kcg_supplier WHERE supplierCode REGEXP %s ORDER BY f_creator_time, f_id",
            (OLD_RE,),
        )
        rows = cur.fetchall()
        log(f"待迁移供应商数: {len(rows)}")
        if not rows:
            log("无需迁移")
            conn.commit()
            return 0

        occupied = used_codes(cur)
        # 迁移中即将释放的旧码，可从占用集合去掉，避免无意义占位
        for _, old in rows:
            occupied.discard(old)

        mapping = []
        for fid, old in rows:
            # 已备份过则跳过主表改写（幂等）
            cur.execute(
                "SELECT old_code, new_code FROM mt_kcg_supplier_code_migrate_bak WHERE f_id=%s",
                (fid,),
            )
            existed = cur.fetchone()
            if existed:
                mapping.append((fid, existed[0], existed[1]))
                occupied.add(existed[1])
                continue
            new_code = alloc_new_code(old, occupied)
            occupied.add(new_code)
            mapping.append((fid, old, new_code))
            cur.execute(
                "INSERT INTO mt_kcg_supplier_code_migrate_bak (f_id, old_code, new_code) VALUES (%s,%s,%s)",
                (fid, old, new_code),
            )

        # 更新主表
        updated_main = 0
        for fid, old, new in mapping:
            cur.execute(
                "UPDATE mt_kcg_supplier SET supplierCode=%s WHERE f_id=%s AND supplierCode=%s",
                (new, fid, old),
            )
            updated_main += cur.rowcount
        log(f"主表更新行数: {updated_main}")

        # 按 ID 同步
        sync_by_id = [
            (
                "mt_kcg_product_supplier",
                "UPDATE mt_kcg_product_supplier t INNER JOIN mt_kcg_supplier s ON s.f_id=t.supplierId "
                "SET t.supplierCode=s.supplierCode WHERE t.supplierId IS NOT NULL AND t.supplierId<>''",
            ),
            (
                "mt_kcg_product.defaultSupplierCode",
                "UPDATE mt_kcg_product t INNER JOIN mt_kcg_supplier s ON s.f_id=t.defaultSupplierId "
                "SET t.defaultSupplierCode=s.supplierCode WHERE t.defaultSupplierId IS NOT NULL AND t.defaultSupplierId<>''",
            ),
            (
                "mt_kcg_pre_coop_product",
                "UPDATE mt_kcg_pre_coop_product t INNER JOIN mt_kcg_supplier s ON s.f_id=t.supplierId "
                "SET t.supplierCode=s.supplierCode WHERE t.supplierId IS NOT NULL AND t.supplierId<>''",
            ),
            (
                "mt_kcg_purchase",
                "UPDATE mt_kcg_purchase t INNER JOIN mt_kcg_supplier s ON s.f_id=t.supplierId "
                "SET t.supplierCode=s.supplierCode WHERE t.supplierId IS NOT NULL AND t.supplierId<>''",
            ),
            (
                "mt_kcg_newproduct",
                "UPDATE mt_kcg_newproduct t INNER JOIN mt_kcg_supplier s ON s.f_id=t.supplierId "
                "SET t.supplierCode=s.supplierCode WHERE t.supplierId IS NOT NULL AND t.supplierId<>''",
            ),
        ]
        for name, sql in sync_by_id:
            cur.execute(sql)
            log(f"按ID同步 {name}: {cur.rowcount}")

        # 按旧编码同步孤儿/快照
        sync_by_old = [
            (
                "mt_kcg_product_supplier(old)",
                "UPDATE mt_kcg_product_supplier t INNER JOIN mt_kcg_supplier_code_migrate_bak b ON b.old_code=t.supplierCode "
                "SET t.supplierCode=b.new_code",
            ),
            (
                "mt_kcg_product(old)",
                "UPDATE mt_kcg_product t INNER JOIN mt_kcg_supplier_code_migrate_bak b ON b.old_code=t.defaultSupplierCode "
                "SET t.defaultSupplierCode=b.new_code",
            ),
            (
                "mt_kcg_pre_coop_product(old)",
                "UPDATE mt_kcg_pre_coop_product t INNER JOIN mt_kcg_supplier_code_migrate_bak b ON b.old_code=t.supplierCode "
                "SET t.supplierCode=b.new_code",
            ),
            (
                "mt_kcg_purchase(old)",
                "UPDATE mt_kcg_purchase t INNER JOIN mt_kcg_supplier_code_migrate_bak b ON b.old_code=t.supplierCode "
                "SET t.supplierCode=b.new_code",
            ),
            (
                "mt_kcg_newproduct(old)",
                "UPDATE mt_kcg_newproduct t INNER JOIN mt_kcg_supplier_code_migrate_bak b ON b.old_code=t.supplierCode "
                "SET t.supplierCode=b.new_code",
            ),
        ]
        for name, sql in sync_by_old:
            cur.execute(sql)
            log(f"按旧码同步 {name}: {cur.rowcount}")

        # 校验
        cur.execute(
            "SELECT COUNT(*) FROM mt_kcg_supplier WHERE supplierCode REGEXP %s", (OLD_RE,)
        )
        remain = cur.fetchone()[0]
        cur.execute(
            "SELECT COUNT(*) FROM mt_kcg_supplier WHERE supplierCode REGEXP '^SUP[0-9]{4}$'"
        )
        new_fmt = cur.fetchone()[0]
        cur.execute(
            "SELECT new_code, COUNT(*) c FROM mt_kcg_supplier_code_migrate_bak GROUP BY new_code HAVING c>1"
        )
        dup = cur.fetchall()
        cur.execute(
            """
SELECT COUNT(*) FROM (
  SELECT supplierCode, COUNT(*) c FROM mt_kcg_supplier
  WHERE supplierCode IS NOT NULL AND supplierCode<>''
  GROUP BY supplierCode HAVING c>1
) x
"""
        )
        live_dup = cur.fetchone()[0]

        log(f"校验 remain_old={remain}, new_fmt={new_fmt}, bak_dup={len(dup)}, live_dup={live_dup}")
        if remain > 0 or dup or live_dup > 0:
            conn.rollback()
            log("校验失败，已回滚")
            return 2

        # 抽样打印
        cur.execute(
            "SELECT old_code, new_code FROM mt_kcg_supplier_code_migrate_bak ORDER BY migrated_at DESC LIMIT 10"
        )
        for r in cur.fetchall():
            log(f"  {r[0]} -> {r[1]}")

        conn.commit()
        log("迁移成功并已提交")
        return 0
    except Exception as e:
        conn.rollback()
        log(f"异常回滚: {e}")
        raise
    finally:
        conn.close()


if __name__ == "__main__":
    sys.exit(main())
