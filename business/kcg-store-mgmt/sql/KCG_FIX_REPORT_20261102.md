# KCG 供应链系统缺陷修复说明（2026-11-02）

依据《KCG系统测试与问题台账》及复测报告（ab595b8 / E2E-20261028-F）完成修复。

## 修复统计

| 编号 | 标题 | 结果 | 修复方式 |
|------|------|------|----------|
| NEW-20261028-01 | 出库/退货验收报「仓库与商品不能为空」 | 已修复 | `confirmOut` / `inspectReturn` 状态抢占改为 `UpdateWrapper` 仅更新状态字段，避免 `FieldStrategy.ALWAYS` 把仓码/单号刷成 null |
| NEW-20261027-01 | 并发下单死锁（MySQL 1213） | 已修复 | 去掉业务表 `SELECT ... FOR UPDATE`；新增 `mt_kcg_doc_no_seq` 原子序列分配单号；失败回退 JVM 同步 + MAX |
| NEW-20261027-04 | 同 SKU 混批头程成本少计 210 元 | 已修复 | 美国仓入库草稿按「商品+采购来源」分行汇总；有采购来源时不再回退到「最近落地成本」 |
| NEW-20261028-02 | 供应商详情/修改越权 | 已修复 | `getInfo` / `update` / `delete` / `audit` / 批量状态变更统一 `assertRecordAccessible` |
| OBS-P05 | 空白供应商可保存并可提审 | 已修复 | 草稿强制名称；提审强制名称+联系人+联系方式（含批量提审） |
| 系统优化-经营范围 | `businessScope` 无法落库 | 已修复 | 前后端对齐 `bizScope`/`businessScope` 双向映射；详情回显兼容 |
| NEW-20261027-03 | 同商品重复退货明细回库少计 | 依赖解除 | 创建侧已合并明细；验收被 NEW-20261028-01 阻断，根因修复后可复测回库 |
| BUG-L07 | 库存追溯剩余不准 | 保持已有修复 | `return_loss` 不参与 FIFO 扣减（此前已改，本轮未回退） |

## 关键变更文件（核心）

- `KcgStoreSalesServiceImpl.java`：出库/退货状态原子更新；序列号分配
- `KcgFinanceServiceImpl.java`：发票/贷项/对账/收款单号序列分配
- `KcgOverseasInboundServiceImpl.java`：混批成本分行
- `KcgSupplierServiceImpl.java`：越权校验 + 必填校验
- `KcgSupplierEntity` / `KcgSupplierForm` / 供应商 Form&Detail.vue：经营范围映射
- `KcgDocNoSeqMapper.java` + `business/kcg-store-mgmt/sql/create_doc_no_seq.sql`：单号序列表
- 各 `findMax*ByPrefix` Mapper：移除 `FOR UPDATE`

## 部署注意

1. 执行 SQL：`business/kcg-store-mgmt/sql/create_doc_no_seq.sql`
2. 若序列表暂未建，单号分配会自动回退到同步 MAX（不再死锁），但建议尽快建表以支持多实例。
3. 前端供应商页需随包发布，经营范围字段才能完整回显。

## 复测建议（优先）

1. 正常出库确认 → 应成功扣库并开票
2. 可售退货验收 → 应回库成功并生成贷项
3. 同仓同月并发两张销售单 → 两单均成功、单号不重复、无 1213
4. 同头程混装两采购批次同 SKU → 入库草稿两行成本分别为 11 / 32（合计 430）
5. 账号 A 请求账号 B 供应商详情/修改 → 应拒绝
6. 空名称供应商创建 / 空资料提审 → 应拒绝；填写名称后草稿可存；经营范围保存后详情可见
