const assert = require('node:assert/strict');
const fs = require('node:fs');
const path = require('node:path');
const test = require('node:test');

const repo = path.resolve(__dirname, '..');
const app = path.join(
  repo,
  'frontend/kingcmaioa-web-monorepo-framework/apps/kingcmaioa-web-apps-main',
);

function loadCanCreateDirectPurchase() {
  const helperPath = path.join(
    app,
    'src/views/kcg/sellingProducts/helper/directPurchase.ts',
  );
  const javascript = fs
    .readFileSync(helperPath, 'utf8')
    .replace(/type SupplierSelection\s*=\s*\{[\s\S]*?\};\s*/, '')
    .replace('export function canCreateDirectPurchase(items: SupplierSelection[])', 'function canCreateDirectPurchase(items)')
    .replace('export function commonDefaultSupplierId(items: SupplierSelection[])', 'function commonDefaultSupplierId(items)');
  return new Function(`${javascript}\nreturn { canCreateDirectPurchase, commonDefaultSupplierId };`)();
}

test('direct purchase can start when supplier defaults are missing or mixed', () => {
  const { canCreateDirectPurchase } = loadCanCreateDirectPurchase();

  assert.equal(canCreateDirectPurchase([]), false);
  assert.equal(canCreateDirectPurchase([{ supplierId: '' }]), true);
  assert.equal(
    canCreateDirectPurchase([{ supplierId: 'supplier-a' }, { supplierId: 'supplier-b' }]),
    true,
  );
  assert.equal(canCreateDirectPurchase([{ supplierId: 'supplier-a' }]), true);
});

test('a default supplier is preselected only when every cart item has the same default', () => {
  const { commonDefaultSupplierId } = loadCanCreateDirectPurchase();

  assert.equal(commonDefaultSupplierId([{ supplierId: 'supplier-a' }]), 'supplier-a');
  assert.equal(
    commonDefaultSupplierId([{ supplierId: 'supplier-a' }, { supplierId: 'supplier-a' }]),
    'supplier-a',
  );
  assert.equal(commonDefaultSupplierId([{ supplierId: 'supplier-a' }, { supplierId: '' }]), undefined);
  assert.equal(
    commonDefaultSupplierId([{ supplierId: 'supplier-a' }, { supplierId: 'supplier-b' }]),
    undefined,
  );
  assert.equal(commonDefaultSupplierId([]), undefined);
});

test('direct purchase exposes a supplier selector beside the cart action', () => {
  const page = fs.readFileSync(
    path.join(app, 'src/views/kcg/sellingProducts/index.vue'),
    'utf8',
  );
  const purchaseService = fs.readFileSync(
    path.join(
      repo,
      'backend/kingcmaioa-java-boot/kingcmaioa-example/kingcmaioa-example-biz/src/main/java/com/kingcmaioa/service/impl/KcgPurchaseServiceImpl.java',
    ),
    'utf8',
  );
  const english = JSON.parse(
    fs.readFileSync(path.join(app, 'src/locales/langs/en-US.json'), 'utf8'),
  );

  assert.match(page, /class="sp-direct-supplier"/);
  assert.match(page, /v-if="supplierSelectionOpen"/);
  assert.match(page, /v-model:value="selectedSupplierId"/);
  assert.match(page, /nextCreatePurchaseOrder/);
  assert.match(page, /supplierId:\s*selectedSupplierId\.value/);
  assert.match(page, /:disabled="!cart\.length \|\| !selectedSupplierId \|\| submitting \|\| supplierLoading"/);
  assert.match(page, /manageSuppliers/);
  assert.match(english.kcg.directPurchase.supplierSelectionHint, /does not change the default supplier/i);
  assert.match(purchaseService, /form\.getSupplierId\(\)/);
  assert.match(purchaseService, /selectedSupplier == null && StringUtil\.isEmpty\(product\.getDefaultSupplierId\(\)\)/);
});

test('supplier selection prompt is localized in supported locales', () => {
  for (const locale of ['zh-CN', 'zh-TW', 'en-US']) {
    const catalog = JSON.parse(
      fs.readFileSync(path.join(app, `src/locales/langs/${locale}.json`), 'utf8'),
    );
    assert.ok(catalog.kcg?.directPurchase?.selectSupplierTitle, `${locale} title`);
    assert.ok(catalog.kcg?.directPurchase?.supplierSelectionHint, `${locale} hint`);
    assert.ok(catalog.kcg?.directPurchase?.supplierRequired, `${locale} validation`);
  }
});
