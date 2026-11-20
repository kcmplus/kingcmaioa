# KCG 供应商中心（自定义前后端，对齐商品中心 Vuexy UI）

与「商品中心」相同模式：低代码菜单改为**表单回传**，打开自定义 Vue 页，接口走 `/api/example/KcgSupplier`。

## 目录

| 路径 | 说明 |
|------|------|
| `business/kcg-supplier-center/` | 源码套件（backend + pc + sql） |
| `backend/kingcmaioa-java-boot/.../KcgSupplier*` | 运行时 Java |
| `frontend/kingcmaioa-web-monorepo-framework/apps/kingcmaioa-web-apps-main/src/views/kcg/supplierCenter/` | 运行时前端 |
| `frontend/kingcmaioa-web-monorepo-framework/apps/kingcmaioa-web-apps-main/src/api/kcg/supplierCenter.ts` | 前端 API |

## 上线步骤

### 1. 数据库加字段

在 `kingcmaioa_v7` 执行：

```sql
-- business/kcg-supplier-center/sql/alter_supplier_full_fields.sql
```

### 2. 菜单切到自定义页

```sql
-- business/kcg-supplier-center/sql/publish_supplier_menu_form_callback.sql
```

效果：菜单 `kcgSuppliera51c2` → `kcg/supplierCenter/index`，接口 `/api/example/KcgSupplier`。

### 3. 重启后端 + 刷新前端

- 编译/重启 `kingcmaioa-example`（含 `KcgSupplierController`）
- 前端确保已包含 `views/kcg/supplierCenter/`

## 表单分区（与设计稿截图一致）

1. 基础信息：供应商名称/编码/分类/分级、助记符、发展日期、简称、来源、区域、内部负责人  
2. 业务信息：采购周期、交货方式、起订金额/数量、默认仓库、价格有效期、合同附件、业务权限、业务备注  
3. 联系方式：负责人、手机、电话、传真、邮箱、旺旺、地址、邮编、职务  
4. 绩效信息：评分方案、评价周期、评分/等级（只读同步）、历史绩效、下次评价日期  
5. 资质信息：工商/成立日期/注册资本/税号/信用代码/企业类型/地址/经营范围 + 证照表（到期提醒天）  
6. 银行信息：开户行联行号、开户地址 + 最多5个收款账户  
7. 财务信息：付款方式、账期天数、税率、币种、发票、结算方式、开票信息、预付比例、信用额度  
8. 其他：备注1/2/3、合作标签、创建/更新人时

## 接口

| 方法 | 路径 |
|------|------|
| POST | `/api/example/KcgSupplier/getList` |
| GET | `/api/example/KcgSupplier/{id}` |
| POST | `/api/example/KcgSupplier` |
| PUT | `/api/example/KcgSupplier/{id}` |
| DELETE | `/api/example/KcgSupplier/{id}` |
| DELETE | `/api/example/KcgSupplier/batchRemove` |

## 业务表

- `mt_kcg_supplier` 主表  
- `mt_kcg_supplier_cert` 资质  
- `mt_kcg_supplier_contract` 合同  

商品中心下拉供应商仍读 `mt_kcg_supplier`，无需改表名。
