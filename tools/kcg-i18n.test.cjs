// Run from the repository root: node --test tools/kcg-i18n.test.cjs
const assert = require('node:assert/strict');
const fs = require('node:fs');
const path = require('node:path');
const vm = require('node:vm');
const { createRequire } = require('node:module');
const { test } = require('node:test');

const repo = path.resolve(__dirname, '..');
const frontend = path.join(repo, 'frontend/kingcmaioa-web-monorepo-framework');
const requireFrontend = createRequire(path.join(frontend, 'package.json'));
const ts = requireFrontend('typescript');
const vue = requireFrontend('vue');
const { parse, compileScript, compileTemplate } = requireFrontend('vue/compiler-sfc');
const src = path.join(frontend, 'apps/kingcmaioa-web-apps-main/src');
const languages = ['zh-CN', 'en-US', 'zh-TW'];
const dictionaries = Object.fromEntries(languages.map((language) => [
  language,
  JSON.parse(fs.readFileSync(path.join(src, 'locales/langs', `${language}.json`), 'utf8')),
]));
const pages = [
  'sellingProducts/index.vue',
  'sellingProducts/Detail.vue',
  'purchaseCenter/index.vue',
  'purchaseCenter/Detail.vue',
  'purchaseCenter/LogisticsFlowModal.vue',
  'purchaseCenter/ReceiveModal.vue',
  'purchaseCenter/ReplenishForm.vue',
  'storeMgmt/credit/form.vue',
  'storeMgmt/onboard/form.vue',
  'storeMgmt/store/form.vue',
  'customerCenter/index.vue',
  'customerCenter/Form.vue',
  'customerCenter/Detail.vue',
  'baseData/index.vue',
  '_shared/KcgListPager.vue',
];

function flatten(value, prefix = '') {
  return Object.fromEntries(Object.entries(value).flatMap(([key, child]) => {
    const name = prefix ? `${prefix}.${key}` : key;
    return typeof child === 'string' ? [[name, child]] : Object.entries(flatten(child, name));
  }));
}

function readPage(file) {
  return fs.readFileSync(path.join(src, 'views/kcg', file), 'utf8');
}

test('KCG dictionaries contain no duplicate keys or missing translations/placeholders', () => {
  const reference = flatten(dictionaries['zh-CN'].kcg);
  for (const language of languages) {
    const file = `${language}.json`;
    const ast = ts.parseJsonText(file, fs.readFileSync(path.join(src, 'locales/langs', file), 'utf8'));
    function check(node, prefix = '') {
      if (ts.isObjectLiteralExpression(node)) {
        const names = new Set();
        for (const property of node.properties) {
          const key = property.name.text;
          assert.ok(!names.has(key), `${language}: duplicate ${prefix}.${key}`);
          names.add(key);
          check(property.initializer, `${prefix}.${key}`);
        }
      } else {
        ts.forEachChild(node, (child) => { check(child, prefix); });
      }
    }
    check(ast);
    const values = flatten(dictionaries[language].kcg);
    assert.deepEqual(Object.keys(values).sort(), Object.keys(reference).sort(), language);
    for (const [key, message] of Object.entries(values)) {
      assert.ok(message.trim(), `${language}: empty ${key}`);
      const placeholders = (text) => [...text.matchAll(/\{(\w+)\}/g)].map((m) => m[1]).sort();
      assert.deepEqual(placeholders(message), placeholders(reference[key]), `${language}: ${key}`);
    }
  }
});

test('KCG menu route labels are translated in English without changing Chinese fallbacks', () => {
  const menuCodes = [
    'kcgSupply', 'kcgSupplyPortal', 'kcgSupplyCockpit', 'kcg-storeMgmt', 'kcg-warehouseMgmt',
    'kcg-firstMileMgmt', 'kcg-finance', 'kcg-clue', 'kcg-replenish', 'kcgCluePool',
    'kcgClueOrder', 'kcgReceipt', 'kcgHeadship', 'kcgInbound', 'kcgAllocation',
    'kcgPurchasea51c2', 'kcgProducta51c2', 'kcgPreCoopProduct', 'kcgBaseDataa51c2',
    'kcgSuppliera51c2', 'kcgCustomera51c2', 'kcgStorePo', 'kcgStoreOrder',
    'kcgStoreSalesOut', 'kcgStoreDelivery', 'kcgStoreReturn', 'kcgStoreCompany',
    'kcgStoreProfile', 'kcgStoreOnboard', 'kcgStoreCredit', 'kcgSalesInvoice',
    'kcgCreditMemo', 'kcgSettlement', 'kcgOverseasInbound', 'kcgOverseasWarehouseGoods',
    'kcgInboundException', 'kcgDomesticWarehouse', 'kcgDomesticWarehouseGoods',
    'kcgOverseasWarehouseMaster', 'kcgFirstMile',
  ];
  for (const code of menuCodes) {
    const english = dictionaries['en-US'].routes[code];
    assert.equal(typeof english, 'string', `en-US: routes.${code}`);
    assert.ok(english.trim(), `en-US: empty routes.${code}`);
    assert.ok(!/\p{Script=Han}/u.test(english), `en-US: untranslated routes.${code}`);
  }

  const staticRoutes = fs.readFileSync(path.join(src, 'router/routes/static/kcg.ts'), 'utf8');
  for (const code of [
    'kcgStoreProfileDetail', 'kcgStoreCompany', 'kcgStoreProfileCreate',
    'kcgStoreOnboardForm', 'kcgStoreOnboardAudit', 'kcgStoreOnboardDetail',
    'kcgStoreCreditForm', 'kcgStoreCreditAudit', 'kcgStoreCreditDetail',
    'kcgCustomera51c2', 'kcgSupplyCockpit', 'kcgClueOrderCreate',
    'kcgCreateFromClue', 'kcgSalesLead',
  ]) {
    assert.ok(staticRoutes.includes(`routes.${code}`), `static KCG route uses routes.${code}`);
    assert.equal(typeof dictionaries['en-US'].routes[code], 'string', `en-US: routes.${code}`);
  }
});

test('KCG tab titles use the same translated menu label as the sidebar', () => {
  const tabbar = fs.readFileSync(
    path.join(frontend, 'packages/effects/layouts/src/basic/tabbar/use-tabbar.ts'),
    'utf8',
  );
  const layout = fs.readFileSync(path.join(src, 'layouts/basic.vue'), 'utf8');
  const menuTranslator = fs.readFileSync(path.join(src, 'locales/kcg-ui.ts'), 'utf8');

  assert.match(layout, /provide\('kcgMenuNameTranslator',\s*kcgMenuUi\)/);
  assert.match(tabbar, /const translateMenuName = inject</);
  assert.match(tabbar, /'kcgMenuNameTranslator'/);
  assert.match(tabbar, /title:\s*translateMenuName\(String\(translatedTitle\)\)/);
  assert.match(menuTranslator, /source === '需求池'/);
  assert.match(menuTranslator, /kcgUi\('补货商品库'\)/);
});

for (const file of pages) {
  test(`${file}: Vue script/template compile and literal locale keys exist`, () => {
    const source = readPage(file);
    const { descriptor, errors } = parse(source, { filename: file });
    assert.deepEqual(errors, []);
    const script = compileScript(descriptor, { id: file });
    const template = compileTemplate({
      source: descriptor.template.content,
      filename: file,
      id: file,
      compilerOptions: { bindingMetadata: script.bindings, expressionPlugins: ['typescript'] },
    });
    assert.deepEqual(template.errors, []);
    for (const [, key] of source.matchAll(/\bt\(['"](kcg\.[\w.]+)['"]/g)) {
      for (const language of languages) {
        const value = key.split('.').reduce((object, part) => object?.[part], dictionaries[language]);
        assert.equal(typeof value, 'string', `${language}: ${file}: ${key}`);
      }
    }
    for (const [, key] of source.matchAll(/\bfield\(['"]([\w]+)['"]\)/g)) {
      for (const language of languages) {
        assert.equal(
          typeof dictionaries[language].kcg.customerCenter.form.fields[key],
          'string',
          `${language}: ${file}: customerCenter.form.fields.${key}`,
        );
      }
    }
    const untranslated = [];
    function checkText(node) {
      if (node.type === 2 && /\p{Script=Han}/u.test(node.content)) {
        untranslated.push(`L${node.loc?.start.line}: ${node.content.trim()}`);
      }
      if (node.type === 5 && /\p{Script=Han}/u.test(node.content.content)) {
        untranslated.push(`L${node.loc?.start.line}: ${node.content.content.trim()}`);
      }
      if (node.type === 6 && ['label', 'title', 'placeholder', 'tip-text'].includes(node.name)) {
        if (/\p{Script=Han}/u.test(node.value?.content || '')) {
          untranslated.push(`L${node.loc?.start.line}: ${node.name}=${node.value.content.trim()}`);
        }
      }
      for (const property of node.props || []) checkText(property);
      for (const child of node.children || []) checkText(child);
    }
    checkText(descriptor.template.ast);
    assert.deepEqual(untranslated, [], `${file}: untranslated UI text`);
  });
}

// Evaluate the actual <script setup> with Vue reactivity; external I/O and lifecycle
// callbacks are inert. This exercises live locale switching without a customer server.
function setup(file, exposed) {
  const { descriptor } = parse(readPage(file));
  const script = descriptor.scriptSetup.content;
  const ast = ts.createSourceFile(file + '.ts', script, ts.ScriptTarget.Latest, true, ts.ScriptKind.TS);
  const code = ast.statements.filter((node) => !ts.isImportDeclaration(node))
    .map((node) => node.getText(ast)).join('\n');
  const locale = vue.ref('zh-CN');
  const translate = (key, values = {}) => {
    const message = key.split('.').reduce((object, part) => object?.[part], dictionaries[locale.value]);
    assert.equal(typeof message, 'string', `${locale.value}: missing dynamic key ${key}`);
    return message.replace(/\{(\w+)\}/g, (_, name) => String(values[name] ?? `{${name}}`));
  };
  const noop = () => {};
  const popup = () => [noop, { openPopup: noop, changeLoading: noop }];
  const context = {
    ...vue,
    console,
    module: { exports: {} },
    onMounted: noop,
    onActivated: noop,
    useI18n: () => ({ t: translate, locale }),
    useMessage: () => ({ createMessage: { success: noop, error: noop, warning: noop, info: noop }, createConfirm: noop }),
    useGo: () => noop,
    useRoute: () => ({ query: {}, fullPath: '/kcg/purchaseCenter/index' }),
    useRouter: () => ({ push: noop, replace: noop }),
    usePopup: popup,
    usePopupInner: popup,
    useModal: popup,
    useKcgBtnAuth: () => ({ btn: () => true }),
    defineOptions: noop,
    defineExpose: noop,
    defineProps: () => ({ id: 'po-1' }),
    withDefaults: (props) => ({ current: 1, pageSize: 10, total: 0, ...props }),
    defineEmits: () => noop,
    dayjs: () => ({
      format: () => '2026-01-01',
      isValid: () => true,
    }),
    BRAND_OPTIONS: [],
    CATEGORY1_OPTIONS: [],
    CUSTOMER_SOURCE_OPTIONS: [],
    BIZ_REGION_OPTIONS: [],
    BUSINESS_TYPE_OPTIONS: [],
    OWNERSHIP_TYPE_OPTIONS: [],
    US_STATE_OPTIONS: [],
    YEARS_OPTIONS: [],
    EMPLOYEE_OPTIONS: [],
    RECV_METHOD_OPTIONS: [],
    OWNER_TYPE_OPTIONS: [],
    COOP_YEARS_OPTIONS: [],
    ACCOUNT_TYPE_OPTIONS: [],
    SETTLE_METHOD_OPTIONS: [],
    PAYMENT_TERM_OPTIONS: [],
    TAX_EXEMPT_OPTIONS: [],
    CUSTOMER_STATUS_OPTIONS: [],
    FORM_TABS: ['profile', 'apply', 'business', 'ap', 'owner', 'bank', 'tax'].map((key) => ({ key })),
    DETAIL_TABS: ['business', 'store', 'apply', 'ap', 'owner', 'bank', 'tax'].map((key) => ({ key })),
    FORM_TAB_HINTS: {},
    CREDIT_PER_STORE_USD: 5000,
    loadDictOptions: async (_code, fallback = []) => fallback,
    parseJsonList: () => [],
    KCG_DICT_CODES: {},
    VERIFY_STATUS_LABELS: {},
    WAREHOUSE_OPTIONS: [],
    PO_SCENE_OPTIONS: [
      { label: 'Demand-based purchase', value: 'clue' },
      { label: 'Regular replenishment', value: 'regular' },
    ],
    PO_STATUS_OPTIONS: [],
    PURCHASE_TYPE_OPTIONS: [
      { label: 'Domestic purchase', value: 'domestic' },
      { label: 'Overseas local purchase', value: 'usLocal' },
    ],
    PAY_METHOD_OPTIONS: [
      { label: 'Net 30', value: '月结30天' },
      { label: 'Net 60', value: '月结60天' },
    ],
    DEMAND_TYPE_OPTIONS: [],
    LOG_TYPE_LABELS: {},
    withStyleFallback: (value) => value,
    labelOf: (options, value) => options.find((item) => item.value === value)?.label || value || '-',
    displayStatus: (record) => ({
      label: record.poStatus || '-',
      color: 'default',
    }),
    firstImageUrl: () => '',
    packText: () => '',
    refPurchasePrice: (row) => row.salePrice,
    canCreateDirectPurchase: () => true,
    money: String,
    isInStock: () => true,
    isLowStock: () => false,
  };
  for (const icon of [
    'FileTextOutlined', 'FormOutlined', 'ShoppingOutlined', 'CarOutlined', 'CheckCircleOutlined',
  ]) context[icon] = {};
  const compiled = ts.transpileModule(code + `\nmodule.exports = { ${exposed.join(', ')} };`, {
    compilerOptions: { target: ts.ScriptTarget.ES2022, module: ts.ModuleKind.CommonJS },
  });
  vm.runInNewContext(compiled.outputText, context, { filename: file });
  return { ...context.module.exports, locale };
}

test('catalog options, cart names and stored business names react correctly across all languages', () => {
  const page = setup('sellingProducts/index.vue', [
    'stockStatusOptions', 'sortOptions', 'cart', 'addToCart', 'displayCartProductName', 'cartUnitSummary',
  ]);
  const product = { id: 'product-1', productName: '原商品名称', productNameEn: 'Original product', salePrice: 12 };
  page.addToCart(product);
  for (const language of languages) {
    page.locale.value = language;
    assert.equal(page.stockStatusOptions.value[0].label, dictionaries[language].kcg.sellingProducts.stockIn);
    assert.equal(page.sortOptions.value[0].label, dictionaries[language].kcg.sellingProducts.sortDefault);
    assert.equal(page.displayCartProductName(page.cart.value[0]), product.productName);
    assert.equal(page.cart.value[0].productName, product.productName);
    assert.ok(page.cartUnitSummary.value.includes(dictionaries[language].kcg.sellingProducts.unitFallback));
  }
});

test('product detail columns, enums and already-open image modal react to locale changes', () => {
  const page = setup('sellingProducts/Detail.vue', [
    'info', 'images', 'title', 'displayName', 'supplierColumns', 'docStatusOf', 'previewTitle', 'openPreview',
  ]);
  page.info.value = { productName: '原名称', productNameEn: 'English name', kcgId: 'SKU-1' };
  page.images.value = ['https://example.invalid/image.png'];
  page.openPreview('main');
  for (const language of languages) {
    page.locale.value = language;
    const messages = dictionaries[language].kcg.sellingProducts;
    assert.ok(page.title.value.startsWith(messages.detailTitle));
    assert.equal(page.supplierColumns.value[0].title, messages.supplier);
    assert.equal(page.docStatusOf({ verifyStatus: 'auditing' }), messages.statusAuditing);
    assert.equal(page.previewTitle.value, messages.mainImage);
    assert.equal(page.displayName.value, '原名称');
  }
});

test('purchase list KPI, headers, status options and actions react without changing enum codes', () => {
  const page = setup('purchaseCenter/index.vue', ['columns', 'kpiCards', 'rowActions', 'localizedEnumLabel', 'statusTranslationKeys']);
  for (const language of languages) {
    page.locale.value = language;
    const messages = dictionaries[language].kcg.purchaseCenter.list;
    assert.equal(page.columns.value[0].title, messages.columnPoNo);
    assert.equal(page.kpiCards.value[0].label, messages.kpiAll);
    assert.equal(page.rowActions({ poStatus: 'draft' }).primary[1].label, messages.edit);
    assert.equal(page.localizedEnumLabel('draft', [], page.statusTranslationKeys), messages.statusDraft);
  }
});

test('purchase detail headers, payment and receipt labels react; unknown values are preserved', () => {
  const page = setup('purchaseCenter/Detail.vue', [
    'info', 'title', 'itemColumns', 'purchaseStatus', 'payMethodText', 'payStatusLabel',
    'statusText', 'receivingStatusKeys',
  ]);
  page.info.value = { poNo: 'PO-1', poStatus: 'draft', payStatus: 'paid', payMethod: '月结30天' };
  for (const language of languages) {
    page.locale.value = language;
    const messages = dictionaries[language].kcg.purchaseCenter;
    assert.ok(page.title.value.startsWith(messages.detail.title));
    assert.equal(page.itemColumns.value[2].title, messages.detail.productName);
    assert.equal(page.purchaseStatus.value.label, messages.list.statusDraft);
    assert.equal(page.payMethodText('月结30天'), messages.detail.payMonthly30);
    assert.equal(page.payMethodText('Customer-specific payment terms'), 'Customer-specific payment terms');
    assert.equal(page.payStatusLabel(), messages.detail.paid);
    assert.equal(page.statusText('pending', page.receivingStatusKeys), messages.detail.receivePending);
    assert.equal(page.statusText('custom-status', page.receivingStatusKeys), 'custom-status');
    assert.equal(page.info.value.payMethod, '月结30天');
  }
});

test('purchase shipment, receiving and replenishment dialogs use reactive localized labels', () => {
  const receive = setup('purchaseCenter/ReceiveModal.vue', ['columns']);
  const replenish = setup('purchaseCenter/ReplenishForm.vue', ['itemColumns', 'sceneOptions', 'purchaseTypeOptions', 'payMethodOptions']);
  for (const language of languages) {
    receive.locale.value = language;
    replenish.locale.value = language;
    const messages = dictionaries[language].kcg.purchaseCenter;
    assert.equal(receive.columns.value[0].title, messages.dialogs.receive.product);
    assert.equal(receive.columns.value[3].title, messages.dialogs.receive.intact);
    assert.equal(replenish.itemColumns.value[0].title, messages.dialogs.replenish.product);
    assert.equal(replenish.itemColumns.value[4].title, messages.dialogs.replenish.suggest);
    assert.equal(replenish.sceneOptions.value[0].label, messages.list.sceneClue);
    assert.equal(replenish.purchaseTypeOptions.value[0].label, messages.list.purchaseDomestic);
    assert.equal(replenish.payMethodOptions.value[0].label, messages.detail.payMonthly30);
    assert.equal(replenish.payMethodOptions.value[0].value, '月结30天');
  }
});

test('credit application labels follow the selected locale while form defaults remain untouched', () => {
  const page = setup('storeMgmt/credit/form.vue', ['form', 't']);
  for (const language of languages) {
    page.locale.value = language;
    assert.equal(
      page.t('kcg.storeMgmt.credit.submitReview'),
      dictionaries[language].kcg.storeMgmt.credit.submitReview,
    );
    assert.equal(
      page.t('kcg.storeMgmt.credit.applyLimit'),
      dictionaries[language].kcg.storeMgmt.credit.applyLimit,
    );
  }
  assert.equal(page.form.bankInfo, '可后补');
  assert.equal(page.form.applyLimit, 50000);
  assert.equal(page.form.applyTerm, 'Net 30');
});

test('store onboarding and profile forms localize interface text without translating stored defaults', () => {
  const onboarding = setup('storeMgmt/onboard/form.vue', ['form', 't']);
  const store = setup('storeMgmt/store/form.vue', ['form', 't']);
  for (const language of languages) {
    onboarding.locale.value = language;
    store.locale.value = language;
    assert.equal(
      onboarding.t('kcg.storeMgmt.onboard.submitReview'),
      dictionaries[language].kcg.storeMgmt.onboard.submitReview,
    );
    assert.equal(
      store.t('kcg.storeMgmt.store.saveProfile'),
      dictionaries[language].kcg.storeMgmt.store.saveProfile,
    );
  }
  assert.equal(onboarding.form.companyType, 'Corporation');
  assert.equal(store.form.storeType, '超市');
  assert.equal(store.form.country, '美国');
});

test('customer list headers and pagination text react to locale changes', () => {
  const page = setup('customerCenter/index.vue', ['allColumnDefs', 'rangeText', 'showTotalText', 'total']);
  for (const language of languages) {
    page.locale.value = language;
    const messages = dictionaries[language].kcg.customerCenter.list;
    assert.equal(page.allColumnDefs.value[0].title, messages.columnCustomer);
    assert.equal(page.allColumnDefs.value.at(-1).title, messages.columnActions);
    page.total.value = 0;
    assert.equal(page.rangeText.value, messages.rangeEmpty);
    assert.equal(page.showTotalText(5), messages.total.replace('{total}', '5'));
  }
});

test('customer form and detail labels switch languages while business data stays unchanged', () => {
  const form = setup('customerCenter/Form.vue', ['form', 'formTabs', 'title', 'isEdit']);
  const detail = setup('customerCenter/Detail.vue', ['info', 'detailTabs', 'title', 'field', 'yesNo']);
  form.form.legalName = 'Original Customer Name';
  detail.info.value = { legalName: 'Original Customer Name' };

  for (const language of languages) {
    form.locale.value = language;
    detail.locale.value = language;
    const customerForm = dictionaries[language].kcg.customerCenter.form;
    const customerDetail = dictionaries[language].kcg.customerCenter.detail;
    assert.equal(form.title.value, customerForm.titleCreate);
    assert.deepEqual(
      form.formTabs.value.map((tab) => tab.label),
      ['profile', 'apply', 'business', 'ap', 'owner', 'bank', 'tax']
        .map((key) => customerForm.tabs[key]),
    );
    assert.equal(detail.title.value, customerDetail.titleNamed.replace('{name}', 'Original Customer Name'));
    assert.deepEqual(
      detail.detailTabs.value.map((tab) => tab.label),
      ['business', 'store', 'apply', 'ap', 'owner', 'bank', 'tax'].map((key) => customerForm.tabs[key]),
    );
    assert.equal(detail.field('customerName'), customerForm.fields.customerName);
    assert.equal(detail.yesNo(1), customerForm.fields.yes);
    assert.equal(detail.yesNo(0), customerForm.fields.no);
  }

  form.isEdit.value = true;
  form.locale.value = 'en-US';
  assert.equal(form.title.value, dictionaries['en-US'].kcg.customerCenter.form.titleEdit);
  assert.equal(form.form.legalName, 'Original Customer Name');
  assert.equal(detail.info.value.legalName, 'Original Customer Name');
});
