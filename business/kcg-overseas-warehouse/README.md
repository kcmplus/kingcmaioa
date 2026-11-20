# KCG 国外仓库

头程到仓后经「国外入库单 + 成本分摊」再增加可售库存。菜单挂在 **仓库管理 → 国外仓入库 / 国外仓库商品**。

## 业务

```
头程到仓(arrived)
  → 办理入库验收(confirmInbound / createFromFirstMile) 生成 RCV 入库单
  → 验收(pending_accept) → 待分摊(pending_alloc)
  → 确认分摊并入库(confirmAlloc，按计费重分摊)
       ↓
同库 kingcmaioa_v7
  mt_kcg_overseas_inbound / _line
  mt_kcg_overseas_stock / _log   (changeType = first_mile_in)
       ↓
国外仓库商品页：左侧选仓 + 卡片/列表库存 + 详情入库流水
```

与国内仓对比：
- **同库**：都在 `kingcmaioa_v7`
- **分表**：国内 `mt_kcg_domestic_stock*`，国外 `mt_kcg_overseas_*`

分摊规则（计费重）：
- `chargeableWeight = unitGrossWeight × actualQty`
- 头程费用 USD 按重量占比分摊；末行轧差保证合计平衡
- `到岸USD/件 = 采购CNY/汇率 + 分摊头程USD/实收件数`
- 确认分摊后才写库存；同一头程 `first_mile_in` 流水幂等

## 目录

| 路径 | 说明 |
|------|------|
| `business/kcg-overseas-warehouse/` | 源码套件 |
| `kingcmaioa-example-*` | 运行时 Java |
| `frontend/kingcmaioa-web-monorepo-framework/apps/kingcmaioa-web-apps-main/src/views/kcg/inbound/` | 入库总表 + 分摊页 |
| `frontend/kingcmaioa-web-monorepo-framework/apps/kingcmaioa-web-apps-main/src/views/kcg/overseasWarehouse/` | 库存展示 |
| `frontend/kingcmaioa-web-monorepo-framework/apps/kingcmaioa-web-apps-main/src/api/kcg/overseasInbound.ts` | 入库 API |
| `frontend/kingcmaioa-web-monorepo-framework/apps/kingcmaioa-web-apps-main/src/api/kcg/overseasWarehouse.ts` | 库存 API |

## 上线步骤

1. 执行 SQL（库 `kingcmaioa_v7`）
   - `sql/create_overseas_stock_tables.sql` — 国外库存 + 流水
   - `sql/create_overseas_inbound_tables.sql` — 入库单/明细 + 库存成本列
   - `sql/publish_overseas_warehouse_menu.sql` — 国外仓库商品菜单
   - `sql/publish_overseas_inbound_menu.sql` — 国外仓入库菜单
2. 编译并重启后端（`kingcmaioa-example`）
3. 前端重新登录，打开 **仓库管理 → 国外仓入库**

## 接口

前缀 `/api/example/KcgOverseasInbound`

| 接口 | 说明 |
|------|------|
| `POST /getList` | 入库单分页 |
| `GET /kpi` | Tab 计数 |
| `POST /createFromFirstMile` | 从头程生成 RCV |
| `GET /{id}` | 详情 |
| `PUT /{id}/saveAccept` | 保存验收草稿 |
| `POST /{id}/submitAccept` | 提交验收→待分摊 |
| `POST /{id}/previewAlloc` | 预览分摊 |
| `POST /{id}/confirmAlloc` | 确认分摊并入库 |
| `GET /arrivedShipOptions` | 可选已到仓头程 |

头程入口：`POST /api/example/KcgFirstMile/{id}/confirmInbound` → 仅生成入库单，返回 `{ id, inboundNo }`。

库存前缀 `/api/example/KcgOverseasStock`（`getList` / `warehouseOptions` / `detail` 等）。

## 仓编码

仓编码以 `mt_kcg_warehouse`（`regionType=overseas`）为准，常见示例：

| code | 名称 |
|------|------|
| US-NJ | 美国新泽西仓 |
| US-LA | 美国洛杉矶仓 |
| US-NY | KCG纽约中央仓 |
