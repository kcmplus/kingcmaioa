const fs = require('node:fs');
const path = require('node:path');
const app = path.resolve(__dirname, '../frontend/kingcmaioa-web-monorepo-framework/apps/kingcmaioa-web-apps-main');
const { transformKcgUi } = require(path.join(app, 'build/kcg-ui-i18n.cjs'));
const { createRequire } = require('node:module');
const frontendRequire = createRequire(path.resolve(app, '../../package.json'));
const ts = frontendRequire('typescript');
const { parse } = frontendRequire('vue/compiler-sfc');
const english = JSON.parse(fs.readFileSync(path.join(app, 'src/locales/kcg-ui.en.json'), 'utf8'));
function collect(chinese, translated) {
  for (const [key, value] of Object.entries(chinese)) {
    if (typeof value === 'string' && typeof translated?.[key] === 'string') {
      if (!english[value]) english[value] = translated[key];
    } else if (value && typeof value === 'object') collect(value, translated?.[key] || {});
  }
}
const zh = JSON.parse(fs.readFileSync(path.join(app, 'src/locales/langs/zh-CN.json'), 'utf8'));
const en = JSON.parse(fs.readFileSync(path.join(app, 'src/locales/langs/en-US.json'), 'utf8'));
collect(zh.kcg, en.kcg);
collect(zh.routes, en.routes);
const messages = new Set();
const residual = [];
let files = 0;
function walk(directory) {
  for (const entry of fs.readdirSync(directory, { withFileTypes: true })) {
    const file = path.join(directory, entry.name);
    if (entry.isDirectory()) walk(file);
    else if (/\.(vue|ts)$/.test(file) && !/\.test\.ts$/.test(file)) {
      const result = transformKcgUi(fs.readFileSync(file, 'utf8'), file.replaceAll('\\', '/'));
      result.messages.forEach((text) => messages.add(text));
      if (process.argv.includes('--attributes') && file.endsWith('.vue')) {
        const { descriptor } = parse(result.code);
        function inspectTemplate(node) {
          for (const prop of node.props || []) {
            if (prop.type === 6 && /\p{Script=Han}/u.test(prop.value?.content || '')) residual.push(`${path.relative(app, file).replaceAll('\\', '/')}:${prop.loc.start.line} ${prop.name}=${prop.value.content}`);
          }
          for (const child of node.children || []) inspectTemplate(child);
        }
        if (descriptor.template?.ast) inspectTemplate(descriptor.template.ast);
      }
      if (process.argv.includes('--residual')) {
        const blocks = file.endsWith('.vue')
          ? (() => { const { descriptor } = parse(result.code); return [descriptor.script, descriptor.scriptSetup].filter(Boolean).map((b) => b.content); })()
          : [result.code];
        for (const code of blocks) {
          const ast = ts.createSourceFile(file, code, ts.ScriptTarget.Latest, true, ts.ScriptKind.TS);
          function inspect(node) {
            if ((ts.isStringLiteral(node) || ts.isNoSubstitutionTemplateLiteral(node) || ts.isTemplateExpression(node))
                && /\p{Script=Han}/u.test(node.getText(ast))) {
              if (ts.isCallExpression(node.parent) && node.parent.expression.getText(ast) === '__kcgUi') return;
              const line = ast.getLineAndCharacterOfPosition(node.getStart(ast)).line + 1;
              const parent = node.parent.getText(ast).replace(/\s+/g, ' ').slice(0, 190);
              const owners = [];
              for (let owner = node.parent; owner; owner = owner.parent) {
                if ((ts.isVariableDeclaration(owner) || ts.isFunctionDeclaration(owner)) && owner.name) owners.push(owner.name.getText(ast));
              }
              residual.push(`${path.relative(app, file).replaceAll('\\', '/')}:${line} [${owners.join('/')}] ${ts.SyntaxKind[node.parent.kind]} ${parent}`);
              if (ts.isTemplateExpression(node)) return;
            }
            ts.forEachChild(node, inspect);
          }
          inspect(ast);
        }
      }
      files++;
    }
  }
}
walk(path.join(app, 'src/views/kcg'));
const missing = [...messages].filter((text) => !english[text]).sort();
console.log(`${files} files; ${messages.size} UI messages; ${missing.length} missing English translations`);
const start = Number(process.argv.find((arg) => arg.startsWith('--start='))?.slice(8) || 0);
const limit = Number(process.argv.find((arg) => arg.startsWith('--limit='))?.slice(8) || missing.length);
if (process.argv.includes('--residual') || process.argv.includes('--attributes')) {
  const filter = process.argv.find((arg) => arg.startsWith('--filter='))?.slice(9);
  const entries = filter ? residual.filter((entry) => entry.includes(filter)) : residual;
  console.log(`${entries.length} residual script literals (includes intentional business values and comparisons)`);
  entries.slice(start, start + (limit || entries.length)).forEach((entry) => console.log(entry));
} else if (!process.argv.includes('--summary')) missing.slice(start, start + limit).forEach((text, index) => console.log(`${start + index + 1}\t${JSON.stringify(text)}`));
