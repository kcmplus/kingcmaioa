# KCG 商品中心（销售选品）

面向采购选品：从**供应链商品库**浏览商品并加入购物车，一键**创建采购订单**草稿后跳转采购单列表。

## 数据来源

| UI | 来源 |
|----|------|
| 商品卡片 | 供应链商品库 `KcgProduct` |
| 创建采购单 | `/api/example/KcgPurchase/createFromCart` |

## 目录

| 路径 | 说明 |
|------|------|
| `business/kcg-selling-products/` | 源码套件 |
| `frontend/kingcmaioa-web-monorepo-framework/apps/kingcmaioa-web-apps-main/src/views/kcg/sellingProducts/` | 运行时前端 |

## 上线

```sql
-- business/kcg-selling-products/sql/publish_selling_products_menu.sql
```

菜单挂在 **销售与补货** 下，路径 `kcg/sellingProducts/index`。

## 本版范围

- 已去除顶部「客户账户 / 订购门店」前置选择，可直接选品加购
- 「去创建采购订单」：购物车商品生成一张采购草稿，并跳转 `kcg/purchaseCenter/index`
- 「保存草稿」：同样调创建接口，不跳转
- 客户/门店改在采购单「订单补货」弹窗中关联
