# -*- coding: utf-8 -*-
"""供应商中心：执行 V2 加列 + 写入下拉基础数据（幂等，可重复跑）。"""
from pathlib import Path
import re
import uuid
import pymysql

DB = dict(host='1.117.204.44', port=3309, user='kingcmaioa_v7',
          password='DeDekW8ccw3kCbNm', database='kingcmaioa_v7', charset='utf8mb4')

OPTIONS_TS = (Path(__file__).resolve().parents[3] / 'frontend/kingcmaioa-web-monorepo-framework'
              / 'apps/kingcmaioa-web-apps-main/src/views/kcg/supplierCenter/helper/options.ts')

# option 常量 -> (字典编码, 字典分类名称)
DICT_MAP = {
    'SUPPLIER_TYPE_OPTIONS': ('kcgSupplierType', '供应商类型'),
    'MAIN_CATEGORY_OPTIONS': ('kcgMainCategory', '主营品类'),
    'SUPPLIER_STATUS_OPTIONS': ('kcgSupplierStatus', '合作状态'),
    'QUAL_OPTIONS': ('kcgQualification', '资质状态'),
    'COUNTRY_OPTIONS': ('kcgCountry', '国家/地区'),
    'CURRENCY_OPTIONS': ('kcgCurrency', '结算币种'),
    'INVOICE_TYPE_OPTIONS': ('kcgInvoiceType', '发票类型'),
    'TAX_RATE_OPTIONS': ('kcgTaxRate', '税率'),
    'CERT_TYPE_OPTIONS': ('kcgCertType', '证照类型'),
    'DELIVERY_METHOD_OPTIONS': ('kcgSupplyMethod', '交货方式'),
    'SETTLE_MODE_OPTIONS': ('kcgSettleMode', '结算方式'),
    'ENTERPRISE_TYPE_OPTIONS': ('kcgEnterpriseType', '企业类型'),
    'SUPPLIER_SOURCE_OPTIONS': ('kcgSupplierSource', '供应商来源'),
    'WAREHOUSE_OPTIONS': ('kcgWarehouse', '收货仓库'),
    'COOP_TAG_OPTIONS': ('kcgCoopTag', '合作标签'),
    'PAY_METHOD_OPTIONS': ('kcgSettleType', '付款方式'),
}

NEW_COLUMNS = [
    ('supplierRegion', 'varchar(20) DEFAULT NULL COMMENT \'供应商区域:国内/海外\''),
    ('countryCity', 'varchar(100) DEFAULT NULL COMMENT \'国家/城市\''),
    ('legalPerson', 'varchar(100) DEFAULT NULL COMMENT \'法定代表人\''),
    ('englishName', 'varchar(300) DEFAULT NULL COMMENT \'英文注册名称\''),
    ('regCountry', 'varchar(100) DEFAULT NULL COMMENT \'注册国家/州\''),
    ('businessAddress', 'text COMMENT \'经营地址\''),
    ('supplierAttach', 'longtext COMMENT \'供应商资料附件JSON\''),
    ('contactListJson', 'longtext COMMENT \'联系人列表JSON\''),
    ('addressListJson', 'longtext COMMENT \'地址列表JSON\''),
    ('leadTime', 'varchar(64) DEFAULT NULL COMMENT \'货期\''),
    ('supplyCurrency', 'varchar(64) DEFAULT NULL COMMENT \'供货币种\''),
    ('tradeTerms', 'varchar(64) DEFAULT NULL COMMENT \'贸易条款\''),
    ('originPort', 'varchar(100) DEFAULT NULL COMMENT \'起运港\''),
    ('destinationPort', 'varchar(100) DEFAULT NULL COMMENT \'目的港\''),
    ('businessNotes', 'text COMMENT \'业务备注\''),
    ('swiftCode', 'varchar(64) DEFAULT NULL COMMENT \'SWIFT代码\''),
    ('ibanNo', 'varchar(100) DEFAULT NULL COMMENT \'IBAN账号\''),
    ('taxFormType', 'varchar(64) DEFAULT NULL COMMENT \'纳税人类型\''),
    ('billingAddress', 'text COMMENT \'账单地址\''),
    ('qualification', 'varchar(64) DEFAULT NULL COMMENT \'资质状态\''),
    ('supplierRemark', 'text COMMENT \'供应商备注\''),
    ('riskRemark', 'text COMMENT \'风险备注\''),
    ('followNote', 'text COMMENT \'跟进记录\''),
    ('extraAttach', 'longtext COMMENT \'补充附件JSON\''),
    ('lastSubmitBy', 'varchar(64) DEFAULT NULL COMMENT \'最后提交审核人\''),
    ('lastAuditBy', 'varchar(64) DEFAULT NULL COMMENT \'最后审核人\''),
    ('lastAuditAt', 'datetime DEFAULT NULL COMMENT \'最后审核时间\''),
    ('auditComment', 'text COMMENT \'审核意见\''),
]

NEW_INDEXES = [
    ('idx_kcg_supplier_status', '(`supplierStatus`)'),
    ('idx_kcg_supplier_owner', '(`buyerOwner`)'),
    ('idx_kcg_supplier_region', '(`supplierRegion`)'),
]


def parse_options(ts):
    """解析 options.ts 里各 XXX_OPTIONS 数组 -> {const: [{label,value,tone,soft}]}"""
    with open(ts, encoding='utf-8') as f:
        src = f.read()
    out = {}
    for m in re.finditer(r'export const (\w+_OPTIONS): DictOption\[\] = \[(.*?)\];', src, re.S):
        name, body = m.group(1), m.group(2)
        items = []
        for im in re.finditer(r'\{([^{}]*)\}', body):
            kv = dict(re.findall(r"(\w+):\s*'((?:[^'\\]|\\.)*)'", im.group(1)))
            if kv.get('value'):
                items.append({
                    'label': kv.get('label', kv['value']),
                    'value': kv['value'],
                    'tone': kv.get('tone') or kv.get('color'),
                    'soft': kv.get('soft'),
                })
        out[name] = items
    return out


def uid():
    return uuid.uuid4().hex


def main():
    opts = parse_options(OPTIONS_TS)
    print('parsed consts:', sorted(opts.keys()))
    conn = pymysql.connect(**DB)
    try:
        with conn.cursor() as cur:
            cur.execute('SELECT DATABASE()')
            print('database:', cur.fetchone()[0])
            # 0. 表行宽已到上限：把几个历史大 varchar 改成 text（数据保留，行内只占指针），腾地方
            for slim_col in ['scopeFlags', 'manageScope', 'contactAddress', 'invoiceAddrTel',
                             'invoiceBankAccount', 'detailAddress', 'regAddress', 'contactAddress']:
                cur.execute(
                    "SELECT DATA_TYPE FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA=DATABASE() "
                    "AND TABLE_NAME='mt_kcg_supplier' AND COLUMN_NAME=%s", (slim_col,))
                r = cur.fetchone()
                if r and r[0].lower() not in ('text', 'longtext', 'mediumtext'):
                    try:
                        cur.execute(f'ALTER TABLE `mt_kcg_supplier` MODIFY COLUMN `{slim_col}` text')
                        print(f'  slimmed to text: {slim_col}')
                    except Exception as e:
                        conn.rollback()
                        print(f'  slim FAILED: {slim_col} -> {e}')
            # 1. 加列
            for col, ddl in NEW_COLUMNS:
                cur.execute(
                    "SELECT 1 FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA=DATABASE() "
                    "AND TABLE_NAME='mt_kcg_supplier' AND COLUMN_NAME=%s", (col,))
                if cur.fetchone():
                    print(f'  col exists: {col}')
                else:
                    try:
                        cur.execute(f'ALTER TABLE `mt_kcg_supplier` ADD COLUMN `{col}` {ddl}')
                        print(f'  col added: {col}')
                    except Exception as e:
                        conn.rollback()
                        print(f'  col FAILED: {col} -> {e}')
            # 2. 加索引
            for idx, cols in NEW_INDEXES:
                cur.execute(
                    "SELECT 1 FROM INFORMATION_SCHEMA.STATISTICS WHERE TABLE_SCHEMA=DATABASE() "
                    "AND TABLE_NAME='mt_kcg_supplier' AND INDEX_NAME=%s", (idx,))
                if cur.fetchone():
                    print(f'  idx exists: {idx}')
                else:
                    cur.execute(f'ALTER TABLE `mt_kcg_supplier` ADD INDEX `{idx}` {cols}')
                    print(f'  idx added: {idx}')
            # 3. 字典分类 + 字典项
            n_type = n_data = 0
            sort_t = 1
            for const, (code, cname) in DICT_MAP.items():
                items = opts.get(const, [])
                if not items:
                    print(f'  WARN no options parsed for {const}')
                    continue
                cur.execute('SELECT f_id FROM mt_kcg_base_type WHERE enCode=%s LIMIT 1', (code,))
                row = cur.fetchone()
                if row:
                    type_id = row[0]
                    print(f'  type exists: {code} ({cname}) {len(items)}项待同步')
                else:
                    type_id = uid()
                    cur.execute(
                        'INSERT INTO mt_kcg_base_type(f_id,fullName,enCode,parentId,isTree,sortCode,enabledMark,description,f_creator_time) '
                        'VALUES(%s,%s,%s,%s,0,%s,1,%s,NOW())',
                        (type_id, cname, code, '0', sort_t, f'供应商中心-{cname}'))
                    sort_t += 1
                    n_type += 1
                    print(f'  type added: {code} ({cname})')
                for i, it in enumerate(items, start=1):
                    cur.execute(
                        'SELECT f_id FROM mt_kcg_base_data WHERE typeId=%s AND enCode=%s LIMIT 1',
                        (type_id, it['value']))
                    if cur.fetchone():
                        continue
                    cur.execute(
                        'INSERT INTO mt_kcg_base_data(f_id,typeId,parentId,fullName,enCode,bgColor,textColor,sortCode,enabledMark,f_creator_time) '
                        'VALUES(%s,%s,%s,%s,%s,%s,%s,%s,1,NOW())',
                        (uid(), type_id, '0', it['label'], it['value'],
                         it['soft'], it['tone'], i))
                    n_data += 1
        conn.commit()
        print(f'DONE new_types={n_type} new_items={n_data}')
    finally:
        conn.close()


if __name__ == '__main__':
    main()
