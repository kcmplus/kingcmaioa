# KCG 供应链商品库（Vuexy 风格自定义版）

独立交付包：后端 + PC + 手机端。复用现网表 `mt_kcg_product`（低代码已建字段保留），缺失字段用 SQL 补齐。

样式参考：[Vuexy Admin](https://pixinvent.com/vuexy-bootstrap-html-admin-template/)（主色 `#7367F0`，商品图+名称列、软色徽章、分页条）。

## 目录

```
business/kcg-product-center/
  sql/          字段补齐脚本
  backend/      Java 源码镜像
  pc/           PC Vue 页面镜像
  mobile/       手机端页面镜像
  README.md
```

## 已落地到平台的位置

| 层 | 路径 |
|----|------|
| 后端 Entity/Model | `backend/kingcmaioa-java-boot/kingcmaioa-example/.../entity/KcgProduct*`、`model/kcgproduct/` |
| 后端 Mapper/Service | `.../mapper/KcgProductMapper`、`service/KcgProductService*` |
| 后端 Controller | `.../controller/KcgProductController` → `/api/example/KcgProduct` |
| PC | `frontend/kingcmaioa-web-monorepo-framework/apps/kingcmaioa-web-apps-main/src/views/kcg/productCenter/` |
| PC API | `frontend/kingcmaioa-web-monorepo-framework/apps/kingcmaioa-web-apps-main/src/api/kcg/productCenter.ts` |
| 手机 | `frontend/kingcmaioa-app-vue3/pages/kcg/productCenter/` |
| 手机 API | `frontend/kingcmaioa-app-vue3/api/kcg/productCenter.js` |
| 手机路由 | `pages.json` → `pages/kcg/productCenter/*` |

## 字段策略

**复用现网列：** `skuCode`、`spuCode`、`productName`、`barcode`、`salePrice`、`purchasePrice`、`defaultSupplier*` 等。

**清单补齐：** 见 `sql/alter_product_full_fields.sql`（包装/附件/食品/预售/仓位开关等）。

**子表：**
- `mt_kcg_product_supplier` + `mt_kcg_product_supplier_tier`（供应商关系与阶梯价）
- `mt_kcg_product_barcode`（多条码）
- `mt_kcg_product_warehouse`（分仓安全库存）

**表单 UI：** 左侧 7 分区标签切换（基础信息 / 供应商 / 条码包装 / 图片附件 / 类目食品 / 库存预售 / 仓位其他），非超长单页滚动。

## 使用步骤

1. **执行字段 SQL**  
   `sql/alter_mt_kcg_product_fields.sql`  
   `sql/alter_product_full_fields.sql`（或已由脚本幂等执行）
   `sql/create_mt_kcg_product_supplier.sql`（若尚未建）

2. **执行菜单发布 SQL（表单回传）**  
   `sql/publish_product_menu_form_callback.sql`

3. **编译后端**（example 模块）并重启 admin。

4. **前端必须带上页面文件再构建/启动**（否则菜单打开是 404）  
   页面需存在于实际运行的前端工程：
   - 开发：`frontend/kingcmaioa-web-monorepo-framework/apps/kingcmaioa-web-apps-main/src/views/kcg/productCenter/`
   - 同步源：`business/kcg-product-center/pc/productCenter/`
   - 正式发布：执行 `3.Run.BuildWeb.bat`（会从 npm 源复制进 monorepo；若没有 npm 源目录，请先把 `views/kcg`、`api/kcg` 拷进 monorepo 再构建）

5. **重新登录**（或清浏览器缓存）后再点「供应链商品库」。

### 404 排查

| 现象 | 原因 | 处理 |
|------|------|------|
| 菜单能进但整页 Not Found | 前端未包含 `views/kcg/productCenter` | 同步文件后重启 dev / 重新 BuildWeb |
| 接口 404 | 后端未编译 `KcgProductController` | 重启 Java 服务 |

## API

| 方法 | 路径 | 说明 |
|------|------|------|
| POST | `/api/example/KcgProduct/getList` | 分页列表 |
| GET | `/api/example/KcgProduct/{id}` | 详情 |
| POST | `/api/example/KcgProduct` | 新建（SKU 空则单据规则 `kcgProductSku`） |
| PUT | `/api/example/KcgProduct/{id}` | 修改（SKU 不可改） |
| DELETE | `/api/example/KcgProduct/{id}` | 删除 |
| DELETE | `/api/example/KcgProduct/batchRemove` | 批量删除 |

## 说明

- 低代码「供应链商品库」菜单仍可继续使用；本包是 **Vuexy 风格自定义页**，接口独立为 `KcgProduct`，读写同一张表。
- 列表展示：图片 + 名称/简称、类目、SKU、基本售价、库存、状态徽章、操作。
- 新增/编辑：分组抽屉（图片 / 标识 / 分类品牌 / 价格说明）。
