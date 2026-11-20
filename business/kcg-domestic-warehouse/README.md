# 国内仓库商品（Domestic Warehouse Goods）

采购确认收货后写入国内仓库存；菜单挂在「仓库管理」下。

## 目录

- `sql/` — 建表 + 菜单发布
- `backend/` — Java 镜像（同步到 `kingcmaioa-example`）
- `pc/` — Vue 镜像（同步到 `kingcmaioa-web-apps-main`）

## 接口前缀

- 国内仓库存：`/api/example/KcgDomesticStock`
- 国内仓入库：`/api/example/KcgDomesticInbound`

## 菜单

- 父：仓库管理 `870165000000000010`
- 国内仓库商品：`870165000000000023` → `kcg/domesticWarehouseGoods/index`
- 国内仓入库：`870165000000000027` → `kcg/domesticInbound/index`

## 国内仓入库

对齐「国外仓入库（`/api/example/KcgOverseasInbound`）」的操作流程，来源改为**待收货采购单**：

1. 新建入库验收：选择待收货且尚无入库单的采购单 + 国内入库仓 → 生成 `RCV-CN-yyyyMM-####`；
2. 验收：完好 / 破损 / 丢件（三者之和须等于应收）、批次、单件毛重；
3. 分摊：按完好计费重比例分摊国内运费（CNY），算到岸单价；
4. 确认分摊并入库：完好数量写入 `mt_kcg_domestic_stock`（流水 `changeType=inbound`，`bizId=采购单ID`，`bizNo=采购单号`），采购单同步置为收货完成，破损/丢件生成入库异常单（`bizType=domestic_inbound`）。

防重复：`receiveFromPurchase`（采购中心收货）与 `receiveFromInbound`（本模块）通过 `mt_kcg_domestic_stock_log` 的 `receive` / `inbound` 流水互斥，同一采购单只会入账一次。

建表脚本：`sql/create_domestic_inbound_tables.sql`
菜单脚本：`sql/publish_domestic_inbound_menu.sql`
