# -*- coding: utf-8 -*-
import pymysql

DB = dict(host='1.117.204.44', port=3309, user='kingcmaioa_v7',
          password='DeDekW8ccw3kCbNm', database='kingcmaioa_v7', charset='utf8mb4')

conn = pymysql.connect(**DB)
try:
    with conn.cursor() as cur:
        cur.execute("SELECT ROW_FORMAT FROM INFORMATION_SCHEMA.TABLES "
                    "WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='mt_kcg_supplier'")
        print('row_format:', cur.fetchone()[0])
        print('converting to DYNAMIC ...')
        cur.execute('ALTER TABLE `mt_kcg_supplier` ROW_FORMAT=DYNAMIC')
    conn.commit()
    print('converted OK')
finally:
    conn.close()
