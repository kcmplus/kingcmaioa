# KCG 供应链数据门户

进入 KCG 应用后的默认业务数据门户：时间筛选 + KPI + 折线/柱状/饼图 + 商品图墙 + 待办/最近单据 + 快捷入口。

## 目录

| 路径 | 说明 |
|------|------|
| `business/kcg-portal/sql/publish_kcg_portal.sql` | 注册自定义门户并设为应用默认 |
| `business/kcg-portal/pc/dashboard/` | 前端源码镜像（与运行时同步） |
| `business/kcg-portal/pc/api/portal.ts` | 门户 API 镜像 |
| `business/kcg-portal/backend/` | overview 聚合接口镜像 |
| 运行时 Vue | `frontend/kingcmaioa-web-monorepo-framework/.../views/kcg/dashboard/` |
| 运行时 API | `.../src/api/kcg/portal.ts` |
| 运行时后端 | `kingcmaioa-example` 下 `KcgPortal*` |

## 上线步骤

1. 在 `kingcmaioa_v7` 执行 SQL（或跑脚本）：

```bash
python business/kcg-portal/sql/_run_publish.py
```

2. 确认前端已包含 `views/kcg/dashboard/`，后端已包含 `KcgPortal` overview 接口。

3. **重新登录**并进入 KCG 应用（`kcgSupply`），首页应为「供应链经营驾驶舱」。

4. 也可直接打开 `/kcg/dashboard/index`。

> 开发库已执行：门户实体=`870110000000000090`，门户菜单(type=8)=`870110000000000092`，`base_system.f_portal_id` 指向菜单 092。
> 去掉审批中心 + 首页切换脚本：`sql/hide_kcg_workflow_and_set_home.sql`。

## 门户布局

1. **筛选条**：近 7/30 天、本月、本季、自定义区间；全链路 / 采购 / 仓储 / 销售视图
2. **KPI 看板**：主数据 → 采购 → 仓储 → 销售 → 财务关键指标（可点击跳转）
3. **折线图**：采购单 / 国内入库 / 销售单业务量趋势
4. **柱状图**：各阶段待办对比
5. **饼图**：按视图切换供应商/采购/头程/销售状态分布
6. **商品图墙**：最近上架 / 热门 SKU
7. **待办 + 最近单据**：列表/表格可跳转业务页
8. **快捷入口**：主数据 / 采购 / 仓储物流 / 销售财务

## 数据接口

`GET /api/example/KcgPortal/overview?start=&end=&view=`

- 前端优先走聚合接口；失败则降级拼装各模块 KPI（无趋势），避免白屏。
- 商品流向看板接口：`GET /api/example/KcgPortal/sales-flow`。该只读看板按实际出库商品行关联销售订单、经办人、门店、配送、发票及收款状态；数量按商品基本单位分组，已确认退货单单独扣减得出净销售量，金额按币种分别汇总。
- 上线菜单前执行 `kcg-store-mgmt/sql/publish_sales_flow_menu.sql`，首次上线同时执行 `kcg-store-mgmt/sql/add_sales_flow_indexes.sql`。部署前端与后端后，重新登录可从 KCG 的「门店单据」菜单或首页快捷入口进入；接口按当前租户和门店数据范围过滤。

## 验收清单

- [ ] 执行 SQL 后 `base_system.f_portal_id = 870110000000000092`（type=8 菜单）
- [ ] 进入 KCG 应用默认首页即为「供应链经营驾驶舱」
- [ ] 侧栏不再显示「审批中心」
- [ ] 切换时间 / 视图后 KPI、折线、柱状、饼图联动刷新
- [ ] 接口失败时仍有降级数据，不白屏
- [ ] 首页「切换门户」列表中有「供应链经营驾驶舱」

## 门户技术说明

- `base_portal.f_type = 1`（自定义路径）
- `f_custom_url = kcg/dashboard/index`
- 应用首页通过 `childApp` + `usePortal` 动态 `importViewsFile` 加载该 Vue 页

## ID

| 项 | 值 |
|----|----|
| APP_ID | `870110000000000001` |
| PORTAL_ID | `870110000000000090`（门户实体） |
| PORTAL_CODE | `kcgSupplyPortal` |
| MENU_ID | `870110000000000092`（type=8 默认首页菜单） |
