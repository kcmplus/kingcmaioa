# -*- coding: utf-8 -*-
"""
清理关联表里仍带日期、但供应商主档已不存在的旧编码快照。
规则与主迁移一致：SUP + 末4位；若与现有供应商编码冲突则随机重试。
"""
from __future__ import annotations

import random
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


def main() -> int:
    conn = pymysql.connect(**DB)
    cur = conn.cursor()
    try:
        cur.execute(
            "SELECT supplierCode FROM mt_kcg_supplier WHERE supplierCode IS NOT NULL AND supplierCode<>''"
        )
        occupied = {r[0] for r in cur.fetchall()}

        # collect distinct residual old codes across related tables
        tables = [
            ("mt_kcg_product_supplier", "supplierCode"),
            ("mt_kcg_product", "defaultSupplierCode"),
            ("mt_kcg_pre_coop_product", "supplierCode"),
            ("mt_kcg_purchase", "supplierCode"),
            ("mt_kcg_newproduct", "supplierCode"),
        ]
        old_codes = set()
        for table, col in tables:
            cur.execute(
                f"SELECT DISTINCT `{col}` FROM `{table}` WHERE `{col}` REGEXP %s",
                (OLD_RE,),
            )
            for (code,) in cur.fetchall():
                old_codes.add(code)

        log(f"关联表残留旧编码数: {len(old_codes)} -> {sorted(old_codes)}")
        if not old_codes:
            conn.commit()
            return 0

        mapping = {}
        for old in sorted(old_codes):
            preferred = "SUP" + old[-4:]
            if preferred not in occupied and preferred not in mapping.values():
                new = preferred
            else:
                new = None
                for _ in range(200):
                    cand = "SUP" + f"{random.randint(0, 9999):04d}"
                    if cand not in occupied and cand not in mapping.values():
                        new = cand
                        break
                if new is None:
                    raise RuntimeError(f"无法为残留编码 {old} 分配唯一值")
            mapping[old] = new
            occupied.add(new)
            # 记入备份，便于追溯
            cur.execute(
                """
INSERT INTO mt_kcg_supplier_code_migrate_bak (f_id, old_code, new_code)
VALUES (%s, %s, %s)
ON DUPLICATE KEY UPDATE old_code=VALUES(old_code), new_code=VALUES(new_code)
""",
                (f"orphan:{old}", old, new),
            )
            log(f"  {old} -> {new}")

        for table, col in tables:
            for old, new in mapping.items():
                cur.execute(
                    f"UPDATE `{table}` SET `{col}`=%s WHERE `{col}`=%s",
                    (new, old),
                )
                if cur.rowcount:
                    log(f"更新 {table}.{col}: {old} -> {new} ({cur.rowcount})")

        # verify
        remain = 0
        for table, col in tables:
            cur.execute(
                f"SELECT COUNT(*) FROM `{table}` WHERE `{col}` REGEXP %s", (OLD_RE,)
            )
            c = cur.fetchone()[0]
            remain += c
            log(f"校验 {table}.{col} remain_old={c}")

        if remain > 0:
            conn.rollback()
            log("仍有残留，已回滚")
            return 2

        conn.commit()
        log("关联表残留旧编码清理完成")
        return 0
    except Exception as e:
        conn.rollback()
        log(f"异常回滚: {e}")
        raise
    finally:
        conn.close()


if __name__ == "__main__":
    raise SystemExit(main())
