# KCG 全链路一键执行清单（库：kingcmaioa_v7）

> 以下 SQL 全部幂等，可重复执行。按顺序执行，Navicat/命令行均可。

## 1. 建表（链路 10 张表 + 海外仓批次字段，MySQL 5.7/8.0 通用）

```bash
mysql -h<host> -u<user> -p kingcmaioa_v7 < business/kcg-product-center/sql/create_kcg_v10_chain_tables.sql
mysql -h<host> -u<user> -p kingcmaioa_v7 < business/kcg-product-center/sql/create_kcg_v10_completion.sql
```

## 2. 字典种子（10 类：同步状态/审核状态/采购来源/头程/入库/分摊/开户/费用项/分摊基准/流程绑定）

```bash
mysql -h<host> -u<user> -p kingcmaioa_v7 < business/kcg-product-center/sql/seed_kcg_phase0_dict.sql
```

验证：

```sql
SELECT t.enCode, COUNT(d.f_id) FROM mt_kcg_base_type t
LEFT JOIN mt_kcg_base_data d ON d.typeId = t.f_id
WHERE t.enCode LIKE 'kcg\_%' GROUP BY t.enCode;
-- kcg_flow_binding 应为 5 条
```

## 3. 菜单发布（base_module，父=主数据 870110000000000020）

```bash
mysql -h<host> -u<user> -p kingcmaioa_v7 < business/kcg-product-center/sql/publish_kcg_chain_menus.sql
```

## 4. 建 5 个审批流程模板（工作流后台手工建）

| bizType | 建议模板名 | 回调 |
|---|---|---|
| product_compliance | 商品合规审批 | POST /api/example/KcgFlowCallback/product_compliance/{id} {result:pass/reject} |
| clue_order | 线索单双级审批 | POST /api/example/KcgFlowCallback/clue_order/{id} |
| purchase_order | 采购单审批 | POST /api/example/KcgFlowCallback/purchase_order/{id} |
| store_account | 门店开户审批 | POST /api/example/KcgFlowCallback/store_account/{id} |
| cost_adjust | 成本调整审批 | POST /api/example/KcgFlowCallback/cost_adjust/{id} |

建完把模板 ID 回填字典：

```sql
UPDATE mt_kcg_base_data SET description = '<模板ID>'
WHERE typeId = (SELECT f_id FROM mt_kcg_base_type WHERE enCode='kcg_flow_binding');
-- 按 fullName 逐条 update description 为对应模板ID
```

## 5. 编译后端

```bash
mvn -pl backend/kingcmaioa-java-boot/kingcmaioa-example/kingcmaioa-example-controller -am compile -o
```

## 6. AC 冒烟（TABLE 5 + AC01–AC14）

1. AC01 商品批量启停：`POST /KcgChain/productBatch {action:enable/disable/submitCompliance, ids:[]}`
2. AC02 同步线索池：仅合规通过+启用放行 → `POST /KcgChain/syncCluePool`
3. AC03 线索单流转：`audit submit→salesPass→purchasePass`，错序应被拒绝
4. AC04 仅 approved 单可 `createFromClueOrders`，且按 supplierId 拆单
5. 收货 `POST /KcgChain/receipt` → 头程 `POST /KcgChain/firstMile`；无收货的采购单必须被 AC06 拒绝
6. 入库破损/短少不生成批次；完好生成批次 costStatus=pending
7. 费用 `POST /KcgChain/expense` → 分摊 `POST /KcgChain/allocate/{shipId}`；不平衡拒绝，平衡后锁定且 `landed=origin+unit`
8. 新品 `POST /KcgChain/newProducts` 仅 locked+完好
9. 销售 `POST /KcgChain/salesOrder`（此阶段才选门店）→ 财务 `POST /KcgChain/financeDoc` → 对账 `POST /KcgChain/financeSummary`（Statement=Invoice-CM）
