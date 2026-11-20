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

3. **重新登录**并进入 KCG 应用（`kcgSupply`），首页应为业务数据门户。

4. 侧栏「工作台」或直接打开 `/kcg/dashboard/index` 也可进入。

> 开发库已执行发布：portalId=`870110000000000090`，`base_system.f_portal_id` 已指向该门户。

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

## 验收清单

- [ ] 执行 SQL 后 `base_system.f_portal_id = 870110000000000090`
- [ ] 进入 KCG 应用默认首页即为业务数据门户
- [ ] 切换时间 / 视图后 KPI、折线、柱状、饼图联动刷新
- [ ] 接口失败时仍有降级数据，不白屏
- [ ] 首页「切换门户」列表中有「KCG供应链门户」

## 门户技术说明

- `base_portal.f_type = 1`（自定义路径）
- `f_custom_url = kcg/dashboard/index`
- 应用首页通过 `childApp` + `usePortal` 动态 `importViewsFile` 加载该 Vue 页

## ID

| 项 | 值 |
|----|----|
| APP_ID | `870110000000000001` |
| PORTAL_ID | `870110000000000090` |
| PORTAL_CODE | `kcgSupplyPortal` |
| MENU_ID | `870110000000000092`（工作台） |
