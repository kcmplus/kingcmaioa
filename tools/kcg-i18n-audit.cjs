const fs = require('node:fs');
const path = require('node:path');
const { createRequire } = require('node:module');

const repo = path.resolve(__dirname, '..');
const frontend = path.join(repo, 'frontend/kingcmaioa-web-monorepo-framework');
const requireFrontend = createRequire(path.join(frontend, 'package.json'));
const { parse } = requireFrontend('vue/compiler-sfc');
const root = path.join(frontend, 'apps/kingcmaioa-web-apps-main/src/views/kcg');
const han = /\p{Script=Han}/u;
const findingsByArea = new Map();
const summaryOnly = process.argv.includes('--summary');

function visit(directory) {
  for (const entry of fs.readdirSync(directory, { withFileTypes: true })) {
    const file = path.join(directory, entry.name);
    if (entry.isDirectory()) {
      visit(file);
      continue;
    }
    if (!entry.isFile() || !entry.name.endsWith('.vue')) continue;

    const relative = path.relative(root, file).replaceAll(path.sep, '/');
    const area = relative.split('/')[0];
    const source = fs.readFileSync(file, 'utf8');
    const { descriptor, errors } = parse(source, { filename: relative });
    if (errors.length || !descriptor.template?.ast) continue;
    const findings = [];

    function inspect(node) {
      if (node.type === 2 && han.test(node.content)) {
        findings.push({ line: node.loc?.start.line, kind: 'text', value: node.content.trim() });
      }
      if (node.type === 5 && han.test(node.content.content)) {
        findings.push({ line: node.loc?.start.line, kind: 'expression', value: node.content.content.trim() });
      }
      if (node.type === 6 && ['label', 'title', 'placeholder', 'tip-text', 'description'].includes(node.name)) {
        const value = node.value?.content || '';
        if (han.test(value)) findings.push({ line: node.loc?.start.line, kind: node.name, value: value.trim() });
      }
      for (const property of node.props || []) inspect(property);
      for (const child of node.children || []) inspect(child);
    }

    inspect(descriptor.template.ast);
    if (!findings.length) continue;
    const areaFindings = findingsByArea.get(area) || [];
    areaFindings.push(...findings.map((finding) => ({ file: relative, ...finding })));
    findingsByArea.set(area, areaFindings);
  }
}

visit(root);
for (const [area, findings] of [...findingsByArea].sort(([a], [b]) => a.localeCompare(b))) {
  const unique = [...new Set(findings.map(({ value }) => value))];
  console.log(`\n[${area}] ${findings.length} UI candidates, ${unique.length} unique strings`);
  if (summaryOnly) continue;
  for (const value of unique) console.log(`  ${value}`);
}
