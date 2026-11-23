const assert = require('node:assert/strict');
const fs = require('node:fs');
const path = require('node:path');
const vm = require('node:vm');
const { createRequire } = require('node:module');
const { test } = require('node:test');

const root = path.resolve(__dirname, '..');
const app = path.join(root, 'frontend/kingcmaioa-web-monorepo-framework/apps/kingcmaioa-web-apps-main');
const backend = path.join(root, 'backend/kingcmaioa-java-boot/kingcmaioa-example/kingcmaioa-example-biz/src/main/java/com/kingcmaioa');
const ts = createRequire(path.join(root, 'frontend/kingcmaioa-web-monorepo-framework/package.json'))('typescript');

function loadNormalize() {
  const file = path.join(app, 'src/views/kcg/storeMgmt/salesFlow/helper/normalize.ts');
  const source = fs.readFileSync(file, 'utf8');
  const compiled = ts.transpileModule(source, {
    compilerOptions: { target: ts.ScriptTarget.ES2022, module: ts.ModuleKind.CommonJS },
  }).outputText;
  const context = { exports: {} };
  vm.runInNewContext(compiled, context);
  return context.exports.normalizeSalesFlowResponse;
}

test('sales flow response normalization preserves Chinese business values and numeric aggregates', () => {
  const normalize = loadNormalize();
  const result = normalize({
    summary: { orderCount: '4', productCount: '2', storeCount: '1', lineCount: '5' },
    currencies: [{ currency: 'USD', invoiceAmount: '30.75', pendingInvoiceAmount: '6.50' }],
    units: [{ unit: '箱', shippedQty: '12.5', returnedQty: '1', netSoldQty: '11.5' }],
    list: [{ productName: '中文商品', storeName: '上海门店', salesName: '张三', paymentStatus: 'open' }],
    pagination: { currentPage: 2, pageSize: 20, total: 21 },
  });

  assert.equal(result.summary.orderCount, 4);
  assert.equal(result.currencies[0].invoiceAmount, 30.75);
  assert.equal(result.units[0].shippedQty, 12.5);
  assert.equal(result.units[0].returnedQty, 1);
  assert.equal(result.list[0].productName, '中文商品');
  assert.equal(result.list[0].storeName, '上海门店');
  assert.equal(result.list[0].salesName, '张三');
  assert.equal(result.pagination.total, 21);
});

test('sales flow SQL constrains tenant and store scope and counts shipped outbound lines', () => {
  const file = path.join(
    backend,
    'mapper/KcgSalesFlowSqlProvider.java',
  );
  const source = fs.readFileSync(file, 'utf8');
  assert.match(source, /mt_kcg_store_out_line/);
  assert.match(source, /status\s*=\s*'shipped'/);
  assert.match(source, /f_tenant_id/);
  assert.match(source, /scopeStoreIds/);
  assert.match(source, /mt_kcg_sales_invoice_line/);
  assert.match(source, /GROUP BY outId, productId/);
  assert.match(source, /GROUP BY invoice_lines\.outId, invoice_lines\.productId/);
  assert.match(source, /r\.status = 'confirmed'/);
  assert.match(source, /SUM\(rl\.returnQty\)/);
  assert.match(source, /shipDate/);
});

test('sales flow page, API route, dashboard link, and menu SQL use the same local route', () => {
  const route = '/kcg/storeMgmt/salesFlow/index';
  const page = path.join(app, 'src/views/kcg/storeMgmt/salesFlow/index.vue');
  const api = fs.readFileSync(path.join(app, 'src/api/kcg/portal.ts'), 'utf8');
  const quickNav = fs.readFileSync(
    path.join(app, 'src/views/kcg/dashboard/components/QuickNav.vue'),
    'utf8',
  );
  const menu = fs.readFileSync(path.join(root, 'business/kcg-store-mgmt/sql/publish_sales_flow_menu.sql'), 'utf8');
  const indexes = fs.readFileSync(path.join(root, 'business/kcg-store-mgmt/sql/add_sales_flow_indexes.sql'), 'utf8');
  assert.equal(fs.existsSync(page), true);
  assert.match(api, /const Prefix = '\/api\/example\/KcgPortal'/);
  assert.match(api, /url: `\$\{Prefix\}\/sales-flow`/);
  assert.ok(quickNav.includes(route));
  assert.ok(menu.includes(route.slice(1)));
  assert.match(indexes, /idx_kcg_flow_out_tenant_status_ship/);
});
