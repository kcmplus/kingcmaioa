# KCG 采购订单（自定义 Vue + Java，不走零代码）

选品创建采购单、列表 KPI、订单补货、详情全链路（费用/付款/物流/收货/审批/附件）。

## 业务流

```
商品中心选品（无需客户/门店）
  → 去创建采购订单（createFromCart）
  → 采购单列表（截图1）
  → 订单补货弹窗（截图2，此处再选客户门店）
  → 采购单详情（截图3~5：费用/物流/收货/附件）
```

## 目录

```
business/kcg-purchase-center/
  sql/          字段补齐 / 子表 / 菜单发布
  backend/      Java 源码镜像（与 example 模块同步）
  pc/           PC Vue 页面镜像
  README.md
```

## 已落地到平台的位置

| 层 | 路径 |
|----|------|
| 后端 | `backend/kingcmaioa-java-boot/kingcmaioa-example/...` → `KcgPurchase*` |
| API | `/api/example/KcgPurchase` |
| PC | `frontend/kingcmaioa-web-monorepo-framework/apps/kingcmaioa-web-apps-main/src/views/kcg/purchaseCenter/` |
| PC API | `frontend/kingcmaioa-web-monorepo-framework/apps/kingcmaioa-web-apps-main/src/api/kcg/purchaseCenter.ts` |
| 静态路由 | `/kcg/purchaseCenter/index`（兜底，防 404） |

## 使用步骤（必须）

1. 执行 SQL（列已存在可忽略 Duplicate）：
   - `sql/alter_purchase_full_fields.sql`
   - `sql/create_purchase_child_tables.sql`
   - **`sql/publish_purchase_menu_form_callback.sql`**（把菜单从零代码 type=3 改为自定义页 type=2）
   - 销售线索（今日）：`sql/create_sales_lead_table.sql` + `sql/publish_sales_lead_menu.sql`
2. 编译并重启后端（example 模块含 `KcgPurchaseController` / `KcgSalesLeadController`）
3. 前端刷新 / 重新登录
4. 验证菜单「采购管理 → 采购订单」打开的是自定义列表页（不是零代码表单）；「采购管理 → 销售线索」可新建 `SL-` 单号线索

## 主要接口

| 方法 | 路径 | 说明 |
|------|------|------|
| POST | `/getList` | 分页列表 |
| GET | `/kpi` | 状态卡片计数 |
| GET | `/{id}` | 详情（含子表） |
| POST | `/createFromCart` | 选品购物车建草稿 |
| POST | `/{id}/replenish` | 订单补货（原单不变） |
| POST | `/{id}/submitApprove` | 提交审批 |
| POST/PUT/DELETE | CRUD | 新建/修改/删除 |

## 说明

- 菜单 `f_type=2`（页面），地址 `kcg/purchaseCenter/index`，**不再走** `model/kcgPurchasea51c2` 零代码。
- 前端另有静态路由兜底：即使菜单 SQL 未执行，选品跳转也不会 404。
