# 头程运输单（First Mile Shipping）

国内仓出库发往国外仓：创建锁定 → 发运扣减 → 到仓不入库 → 确认入库后国外仓可用增加。

## 目录

- `sql/` — 建表/改表 + 菜单发布
- `pc/` — Vue 镜像（同步到 `kingcmaioa-web-apps-main`）
- 运行时 Java：`kingcmaioa-example` 中 `KcgFirstMile*` / 国内仓 lock·outbound / 国外仓 `receiveFromFirstMile`

## 接口前缀

`/api/example/KcgFirstMile`

## 菜单

- 父：头程管理 `870165000000000040`
- 本页：头程运输单 `870165000000000041` → `kcg/firstMile/index`

## SQL 执行顺序

1. `sql/create_first_mile_tables.sql`
2. `sql/publish_first_mile_menu.sql`

## 状态

`pending_pack` → `pending_ship` → `in_transit` → `arrived` → `inbounded`（可作废：待装箱/待发运）
