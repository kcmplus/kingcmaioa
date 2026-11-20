# KCG 客户与门店（自定义前后端，对齐供应商/商品中心 Vuexy UI）

与「供应商中心」「商品中心」相同模式：低代码菜单改为**表单回传**，打开自定义 Vue 页，接口走 `/api/example/KcgCustomer`。

## 目录

| 路径 | 说明 |
|------|------|
| `business/kcg-customer-center/` | 源码套件（backend + pc + sql） |
| `backend/kingcmaioa-java-boot/.../KcgCustomer*` | 运行时 Java |
| `frontend/kingcmaioa-web-monorepo-framework/apps/kingcmaioa-web-apps-main/src/views/kcg/customerCenter/` | 运行时前端 |
| `frontend/kingcmaioa-web-monorepo-framework/apps/kingcmaioa-web-apps-main/src/api/kcg/customerCenter.ts` | 前端 API |

## 上线步骤

### 1. 建表

在 `kingcmaioa_v7` 执行：

```sql
-- business/kcg-customer-center/sql/create_mt_kcg_customer.sql
```

### 2. 基础数据字典

```sql
-- business/kcg-customer-center/sql/seed_customer_base_data.sql
```

### 3. 菜单切到自定义页

```sql
-- business/kcg-customer-center/sql/publish_customer_menu_form_callback.sql
```

效果：菜单 `kcgCustomera51c2` → `kcg/customerCenter/index`，接口 `/api/example/KcgCustomer`。

### 4. 重启后端 + 刷新前端

- 编译/重启 `kingcmaioa-example`（含 `KcgCustomerController`）
- 前端确保已包含 `views/kcg/customerCenter/`

## 表单分区

1. 申请信息：申请号/日期、来源、区域、负责销售、客户状态  
2. 企业与地址：法律名/DBA/EIN、企业类型、注册/收货地址  
3. 财务联系人：AP 联系人及 Invoice/Statement 接收方式  
4. 负责人与贸易参考：可添加多行子表  
5. 银行与信用：银行账户、结算方式、账期、额度  
6. 门店与收货：可添加多个门店（Bill To / Ship To）  
7. 税务授权与附件：免税、签署、个人担保、证照上传  

## 接口

| 方法 | 路径 |
|------|------|
| POST | `/api/example/KcgCustomer/getList` |
| GET | `/api/example/KcgCustomer/{id}` |
| POST | `/api/example/KcgCustomer` |
| PUT | `/api/example/KcgCustomer/{id}` |
| DELETE | `/api/example/KcgCustomer/{id}` |
| DELETE | `/api/example/KcgCustomer/batchRemove` |

## 业务表

- `mt_kcg_customer` 主表  
- `mt_kcg_customer_owner` 负责人  
- `mt_kcg_customer_trade_ref` 贸易参考  
- `mt_kcg_customer_store` 门店与结算收货  

下拉选项走 KCG 基础数据（`mt_kcg_base_type` / `mt_kcg_base_data`），编码见 `seed_customer_base_data.sql`。
