# KCG 门店管理 + 授信

淡紫色主题自定义模块：客户公司 → 门店建档 → 开户审核 → 信用授信。客户档案挂靠客户公司（1:1）。

## 已落地内容

| 层 | 说明 |
|----|------|
| 数据库 | `mt_kcg_sm_*` + 关联字段 `customerId` / `smCompanyId` / `smStoreId` |
| 菜单 | `base_module` 目录「门店管理」及子菜单（ID 段 `870270…`） |
| 后端 | `/api/example/KcgStoreMgmt`（含 createCustomer/linkCustomer） |
| 前端 | `views/kcg/storeMgmt/**` + `customerCenter` 互跳（apps-main + monorepo 已同步） |

## SQL（库 kingcmaioa_v7）

```bash
# 推荐用脚本一键执行
python business/kcg-store-mgmt/sql/_run_all.py
python business/kcg-store-mgmt/sql/_run_alter.py
python business/kcg-store-mgmt/sql/_fix_ship.py
```

或手动执行：

1. `sql/create_store_mgmt_tables.sql`
2. `sql/publish_store_mgmt_menu.sql`
3. `sql/alter_link_customer_store.sql`（客户公司/门店 ↔ 客户档案）
4. `sql/seed_store_mgmt_demo.sql`
5. `sql/seed_link_customer_demo.sql`（Sunrise 演示关联）

## 业务链路

1. **客户公司总表** 新建公司（仅建档）→ 可「创建客户档案」
2. **客户档案** 挂靠公司（1:1），门店行挂正式门店 `smStoreId`
3. **门店档案** 新建门店 + 门头照 → 状态「仅建档」
4. **开户申请** 补充主体/账单 → 提交审核 → 通过后可预付款交易
5. **信用申请**（可选）已开户门店申请额度/账期 → 财务审核通过后改为额度账期

## 上线检查

1. SQL 已执行，菜单可见「门店管理」
2. 编译重启后端（`kingcmaioa-example`）
3. 前端重新登录刷新菜单权限
4. 验证：公司列表 → 门店 → 开户审核 → 授信审核

## 页面路由

- `kcg/storeMgmt/company/index`
- `kcg/storeMgmt/store/index|form|detail`
- `kcg/storeMgmt/onboard/index|form|audit`
- `kcg/storeMgmt/credit/index|form|audit`
- `kcg/storeMgmt/placeholder/*`（进货/订单等占位）
