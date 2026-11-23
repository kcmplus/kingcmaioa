const assert = require('node:assert/strict');
const fs = require('node:fs');
const path = require('node:path');
const vm = require('node:vm');
const { createRequire } = require('node:module');
const { test } = require('node:test');
const app = path.resolve(__dirname, '../frontend/kingcmaioa-web-monorepo-framework/apps/kingcmaioa-web-apps-main');
const frontendRequire = createRequire(path.resolve(app, '../../package.json'));
const ts = frontendRequire('typescript');
const vue = frontendRequire('vue');
const { parse, compileScript, compileTemplate } = frontendRequire('vue/compiler-sfc');
const { transformKcgUi, kcgUiI18nPlugin } = require(path.join(app, 'build/kcg-ui-i18n.cjs'));
const english = JSON.parse(fs.readFileSync(path.join(app, 'src/locales/kcg-ui.en.json'), 'utf8'));
const existingChinese = JSON.parse(fs.readFileSync(path.join(app, 'src/locales/langs/zh-CN.json'), 'utf8'));
const existingEnglish = JSON.parse(fs.readFileSync(path.join(app, 'src/locales/langs/en-US.json'), 'utf8'));

function runtime() {
  const locale = vue.ref('zh-CN');
  const source = fs.readFileSync(path.join(app, 'src/locales/kcg-ui.ts'), 'utf8')
    .replace(/^import .*;\r?$/gm, '');
  const compiled = ts.transpileModule(source, {
    compilerOptions: { target: ts.ScriptTarget.ES2022, module: ts.ModuleKind.CommonJS },
  }).outputText;
  const context = {
    exports: {}, english, existingChinese, existingEnglish,
    i18n: { global: { locale } },
  };
  vm.runInNewContext(compiled, context);
  return { kcgUi: context.exports.kcgUi, kcgMenuUi: context.exports.kcgMenuUi, locale };
}

function walk(directory) {
  return fs.readdirSync(directory, { withFileTypes: true }).flatMap((entry) => {
    const file = path.join(directory, entry.name);
    return entry.isDirectory() ? walk(file) : [file];
  });
}

const files = walk(path.join(app, 'src/views/kcg')).filter((file) => /\.(vue|ts)$/.test(file) && !/\.test\.ts$/.test(file));
files.push(...['UploadImg.vue', 'LocalImgPickerModal.vue'].map((name) =>
  path.join(app, 'src/components/Kingcmaioa/upload/src', name)));
const requiredMessages = new Set();
for (const file of files) {
  const relative = path.relative(app, file).replaceAll('\\', '/');
  test(`${relative}: scoped UI transform compiles`, () => {
    const source = fs.readFileSync(file, 'utf8');
    const result = transformKcgUi(source, file.replaceAll('\\', '/'));
    result.messages.forEach((message) => requiredMessages.add(message));
    if (!file.endsWith('.vue')) {
      const ast = ts.createSourceFile(relative, result.code, ts.ScriptTarget.Latest, true, ts.ScriptKind.TS);
      assert.deepEqual(ast.parseDiagnostics.map((d) => ({
        message: ts.flattenDiagnosticMessageText(d.messageText, ' '),
        line: ast.getLineAndCharacterOfPosition(d.start).line + 1,
      })), []);
      return;
    }
    const { descriptor, errors } = parse(result.code, { filename: relative });
    assert.deepEqual(errors.map((e) => String(e)), []);
    const script = descriptor.script || descriptor.scriptSetup
      ? compileScript(descriptor, { id: relative }) : null;
    if (descriptor.template) {
      const template = compileTemplate({
        source: descriptor.template.content,
        filename: relative, id: relative,
        compilerOptions: { bindingMetadata: script?.bindings || {}, expressionPlugins: ['typescript'] },
      });
      assert.deepEqual(template.errors.map((e) => String(e)), []);
    }
  });
}

test('every discovered source-owned UI message has a complete English translation', () => {
  const { kcgUi, locale } = runtime();
  locale.value = 'en-US';
  const missing = [...requiredMessages].filter((source) => /\p{Script=Han}/u.test(kcgUi(source)));
  assert.equal(missing.length, 0, `${missing.length} missing UI translations; first: ${missing.slice(0, 5).join(' | ')}`);
  for (const source of requiredMessages) {
    const translated = kcgUi(source);
    const params = (value) => [...value.matchAll(/\{(\d+)\}/g)].map((m) => m[1]).sort();
    assert.deepEqual(params(translated), params(source), source);
  }
});

test('only UI is translated; models, values, conditions, business records and interpolated data stay unchanged', () => {
  const source = [
    '<script setup lang="ts">',
    "const form = { name: '保存', country: '中国', storageCond: '常温' };",
    "const options = [{ label: '常温', value: '常温' }];",
    "const columns = [{ title: '仓库名称', dataIndex: 'whName' }];",
    "const row = { whName: '仓库名称', supplierStatus: '合作中' };",
    "const condition = row.supplierStatus === '合作中';",
    '</script>',
    '<template>',
    '<a-input v-model:value="form.name" placeholder="请输入商品名称" />',
    '<a-button @click="save(\'合作中\')">保存</a-button>',
    '<span>{{ row.whName }}</span>',
    '<span>{{ row.supplierStatus === \'合作中\' ? \'已通过\' : \'待提交\' }}</span>',
    '<span>{{ `供应商详情 · ${row.whName}` }}</span>',
    '</template>',
  ].join('\n');
  const result = transformKcgUi(source, '/src/views/kcg/test.vue').code;
  assert.ok(result.includes("name: '保存', country: '中国', storageCond: '常温'"));
  assert.ok(result.includes("value: '常温'"));
  assert.ok(result.includes("whName: '仓库名称', supplierStatus: '合作中'"));
  assert.ok(result.includes("row.supplierStatus === '合作中'"));
  assert.ok(result.includes('@click="save(\'合作中\')"'));
  assert.ok(result.includes('{{ row.whName }}'));
  const { kcgUi, locale } = runtime();
  const { descriptor } = parse(result);
  const code = descriptor.scriptSetup.content.replace(/^import .*;\r?$/gm, '');
  const context = { __kcgUi: kcgUi, module: { exports: {} } };
  vm.runInNewContext(code + '\nmodule.exports = { form, options, columns, row };', context);
  const page = context.module.exports;
  const payloadBefore = JSON.stringify({ form: page.form, row: page.row, optionValue: page.options[0].value });
  const columnTitle = vue.computed(() => page.columns[0].title);
  const optionLabel = vue.computed(() => page.options[0].label);
  assert.equal(columnTitle.value, '仓库名称');
  assert.equal(optionLabel.value, '常温');
  locale.value = 'en-US';
  assert.equal(columnTitle.value, 'Warehouse Name');
  assert.equal(optionLabel.value, 'Ambient');
  assert.equal(kcgUi('供应商详情 · {0}', ['保存']), 'Supplier Details · 保存');
  assert.equal(JSON.stringify({ form: page.form, row: page.row, optionValue: page.options[0].value }), payloadBefore);
  locale.value = 'zh-CN';
  assert.equal(columnTitle.value, '仓库名称');
});

test('the Vite plugin cannot translate another app, API module or Vue subrequest', () => {
  const plugin = kcgUiI18nPlugin();
  const source = '<template><button>保存</button></template>';
  for (const file of [
    '/src/views/customer/index.vue', '/src/api/kcg/orders.ts',
    '/src/views/kcg/index.vue?vue&type=style&index=0&lang.css',
    '/src/views/kcg/salesOrder/index.vue?vue&type=script&setup=true&lang.ts',
  ]) assert.equal(plugin.transform(source, file), null, file);
  assert.ok(plugin.transform(source, '/src/views/kcg/index.vue').code.includes('__kcgUi'));
});

test('nested display maps are localized once and getters remain reactive after styling and caching', () => {
  const source = `
    function statusLabel(code) { return ({ inbounded: '已入库', pending: '待入库' })[code] || code; }
    const STATUS_OPTIONS = [{ label: '常温', value: '常温' }];
    const WAREHOUSE_OPTIONS = [{ label: '深圳集货仓', value: '深圳集货仓' }];
    const OWNER_OPTIONS = [{ label: '张三', value: '张三' }];
    function withStyleFallback(list) {
      return list.map(o => ({ ...o, get label() { return o.label; }, color: 'blue' }));
    }
    const cache = withStyleFallback(STATUS_OPTIONS);
  `;
  const result = transformKcgUi(source, '/src/views/kcg/helper/options.ts').code.replace(/^import .*;\r?$/gm, '');
  const { kcgUi, locale } = runtime();
  const context = { __kcgUi: kcgUi, module: { exports: {} } };
  vm.runInNewContext(result + '\nmodule.exports = { statusLabel, cache, WAREHOUSE_OPTIONS, OWNER_OPTIONS };', context);
  const page = context.module.exports;
  const label = vue.computed(() => page.cache[0].label);
  assert.equal(label.value, '常温');
  locale.value = 'en-US';
  assert.equal(label.value, 'Ambient');
  assert.equal(page.cache[0].value, '常温');
  assert.equal(page.statusLabel('pending'), 'Awaiting receipt');
  assert.equal(page.WAREHOUSE_OPTIONS[0].label, '深圳集货仓');
  assert.equal(page.OWNER_OPTIONS[0].label, '张三');
});

test('print HTML headings translate but embedded business values and CSS do not', () => {
  const source = [
    'function render(row) {',
    'return `<style>.x { color: red; }</style><table><tr><th>商品名称</th><td>${row.name}</td></tr></table><div>备注</div>`;',
    '}',
    "const empty = '<div>暂无附件</div>';",
    "const companyName = '高玥贸易有限公司';",
  ].join('\n');
  const result = transformKcgUi(source, '/src/views/kcg/_shared/kcgPrint.ts').code.replace(/^import .*;\r?$/gm, '');
  const { kcgUi, locale } = runtime();
  locale.value = 'en-US';
  const context = { __kcgUi: kcgUi, module: { exports: {} } };
  vm.runInNewContext(result + '\nmodule.exports = { render, empty, companyName };', context);
  assert.equal(context.module.exports.render({ name: '商品名称' }),
    '<style>.x { color: red; }</style><table><tr><th>Product name</th><td>商品名称</td></tr></table><div>Notes</div>');
  assert.equal(context.module.exports.companyName, '高玥贸易有限公司');
  assert.ok(!/\p{Script=Han}/u.test(context.module.exports.empty));
});

test('nested source UI conditionals translate even when the outer template contains no Chinese', () => {
  const source = "const title = `${passed ? '已通过' : '待提交'} · ${row.name}`;";
  const code = transformKcgUi(source, '/src/views/kcg/example.ts').code.replace(/^import .*;\r?$/gm, '');
  const { kcgUi, locale } = runtime();
  locale.value = 'en-US';
  const context = { __kcgUi: kcgUi, passed: true, row: { name: '待提交' }, module: { exports: {} } };
  vm.runInNewContext(code + '\nmodule.exports = title;', context);
  assert.equal(context.module.exports, `${kcgUi('已通过')} · 待提交`);
});

test('the reviewed KCG English catalog contains no duplicate source keys', () => {
  const text = fs.readFileSync(path.join(app, 'src/locales/kcg-ui.en.json'), 'utf8');
  const keys = [];
  for (const line of text.split(/\r?\n/)) {
    const match = line.match(/^\s*("(?:\\.|[^"\\])*")\s*:/);
    if (match) keys.push(JSON.parse(match[1]));
  }
  const duplicates = [...new Set(keys.filter((key, index) => keys.indexOf(key) !== index))];
  const duplicateLines = duplicates.map((key) =>
    `${key}: ${text.split(/\r?\n/).flatMap((line, index) => line.trimStart().startsWith(`${JSON.stringify(key)}:`) ? [index + 1] : []).join(',')}`);
  assert.deepEqual(duplicates, [], `JSON keys should not be silently shadowed: ${duplicateLines.join(' | ')}`);
});

test('dashboard labels localize by stable UI keys while unknown business titles remain untouched', () => {
  const source = fs.readFileSync(path.join(app, 'src/views/kcg/dashboard/helper/presentation.ts'), 'utf8')
    .replace(/^import .*;\r?$/gm, '');
  const compiled = ts.transpileModule(source, {
    compilerOptions: { target: ts.ScriptTarget.ES2022, module: ts.ModuleKind.CommonJS },
  }).outputText;
  const { kcgUi, locale } = runtime();
  locale.value = 'en-US';
  const context = { exports: {}, __kcgUi: kcgUi, kcgUi };
  vm.runInNewContext(compiled, context);
  const api = context.exports;
  assert.equal(api.kpiLabel({ key: 'supplierActive', label: '合作中供应商' }), 'Active Suppliers');
  assert.equal(api.systemLabel('采购'), 'Purchasing');
  assert.equal(api.todoTitle({ id: 'purchasePending', count: 3, title: '3 笔采购待审', tag: '采购' }), '3 purchase orders awaiting review');
  assert.equal(api.todoTitle({ id: 'unknown', count: 1, title: '中文客户名称', tag: '客户' }), '中文客户名称');
});

test('all KCG route/menu locale keys have complete English translations', () => {
  const source = Object.keys(existingChinese.routes).filter((key) => key.startsWith('kcg'));
  const missing = source.filter((key) =>
    typeof existingEnglish.routes[key] !== 'string'
      || !existingEnglish.routes[key].trim()
      || /\p{Script=Han}/u.test(existingEnglish.routes[key]));
  assert.deepEqual(missing, []);
});

test('backend KCG menu source names resolve to English route labels', () => {
  const { kcgMenuUi, locale } = runtime();
  locale.value = 'en-US';
  for (const [key, chineseName] of Object.entries(existingChinese.routes)) {
    if (!key.startsWith('kcg')) continue;
    assert.equal(kcgMenuUi(chineseName), existingEnglish.routes[key], key);
  }
});

test('unregistered KCG menu titles have explicit English labels', () => {
  const { kcgMenuUi, locale } = runtime();
  locale.value = 'en-US';
  for (const [source, expected] of [
    ['商品流向看板', 'Product Sales Flow Dashboard'],
    ['供应链', 'Supply Chain'],
    ['需求池', 'Replenishment Product Library'],
    ['国内仓库管理', 'Domestic Warehouse Management'],
    ['国外仓库管理', 'Overseas Warehouse Management'],
    ['门店单据', 'Store Documents'],
  ]) {
    assert.equal(kcgMenuUi(source), expected, source);
  }
  locale.value = 'zh-CN';
  assert.equal(kcgMenuUi('需求池'), '补货商品库');
});
