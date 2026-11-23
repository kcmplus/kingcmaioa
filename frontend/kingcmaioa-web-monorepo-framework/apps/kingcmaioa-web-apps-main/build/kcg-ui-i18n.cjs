/**
 * Compile-time localization of legacy KCG UI literals. No DOM traversal and no
 * translation of runtime strings. Keep the matching rules deliberately explicit:
 * values, keys, model bindings, conditions and event arguments are not UI.
 */
const ts = require('typescript');
const { parse } = require('vue/compiler-sfc');

const han = /\p{Script=Han}/u;
const uiProperties = new Set([
  'label', 'title', 'placeholder', 'okText', 'cancelText', 'emptyText',
  'tipText', 'emptyTip', 'message', 'subtitle', 'subTitle', 'text',
  'desc', 'summary', 'footerNote',
  'showTotal',
]);
const uiAttributes = new Set([
  'label', 'title', 'placeholder', 'description', 'tip-text', 'ok-text',
  'cancel-text', 'checked-children', 'un-checked-children', 'empty-text',
  'search-placeholder', 'add-text', 'aria-label', 'alt',
  'tab', 'message', 'addon-after', 'addon-before', 'help', 'button-text',
]);
const uiVariable = /(?:title|label|hint|desc|tip|text|message|empty|summary|msg)$/i;
const labelMap = /(?:LABELS|_LABEL|_MAP|Map|_HINTS|_TEXT|Labels|TextMap|TypeLabel)$|^(?:tips|labels)$/;
const displayFunction = /(?:Label|Text|Desc|Summary|Hint|Title|Display|Tooltip|Caption|Tip|BlockReason)(?:Of)?$|^displayStatus$|^fmt(?:PriceSub|Shelf|Doc|DocSub|Order)$/i;
const runtimeImport = "import { kcgUi as __kcgUi } from '#/locales/kcg-ui';\n";

function transformKcgUi(source, filename) {
  const edits = [];
  const messages = new Set();
  const isVue = filename.endsWith('.vue');
  const isPrint = /(?:kcgPrint|printOrder)\.ts$/.test(filename);
  const replace = (start, end, text) => edits.push({ start, end, text });
  function translation(text, values = []) {
    if (!han.test(text)) return null;
    messages.add(text);
    return `__kcgUi(${JSON.stringify(text)}${values.length ? `, [${values.join(', ')}]` : ''})`;
  }

  function expressions(code, offset, display = false, attribute = false) {
    const editsStart = edits.length;
    const ast = ts.createSourceFile('kcg.ts', code, ts.ScriptTarget.Latest, true, ts.ScriptKind.TS);
    const slice = (n) => code.slice(n.getStart(ast), n.end);
    function captureOutput(node) {
      const before = edits.length;
      output(node);
      const inner = edits.splice(before);
      let result = slice(node);
      for (const edit of inner.sort((a, b) => b.start - a.start)) {
        const start = edit.start - offset - node.getStart(ast);
        result = result.slice(0, start) + edit.text + result.slice(edit.end - offset - node.getStart(ast));
      }
      return result;
    }
    function output(node) {
      if (!node) return false;
      if (edits.some((edit) => edit.start <= offset + node.getStart(ast) && edit.end >= offset + node.end)) return false;
      if (ts.isStringLiteral(node) || ts.isNoSubstitutionTemplateLiteral(node)) {
        if (isPrint && /<[a-z][^>]*>/i.test(node.text)) return false;
        const result = translation(node.text);
        if (result) replace(offset + node.getStart(ast), offset + node.end, result);
        return !!result;
      }
      if (ts.isTemplateExpression(node)) {
        if (isPrint && /<[a-z][^>]*>/i.test(slice(node))) return false;
        let pattern = node.head.text;
        const values = node.templateSpans.map((span, index) => {
          pattern += `{${index}}${span.literal.text}`;
          return captureOutput(span.expression);
        });
        const result = translation(pattern, values);
        if (result) replace(offset + node.getStart(ast), offset + node.end, result);
        else {
          // `${condition ? '界面文字' : ''}` has no Chinese in its outer
          // literal, but its source-owned conditional still needs localization.
          let body = slice(node);
          let changed = false;
          for (let index = node.templateSpans.length - 1; index >= 0; index--) {
            const expression = node.templateSpans[index].expression;
            if (values[index] === slice(expression)) continue;
            const start = expression.getStart(ast) - node.getStart(ast);
            const end = expression.end - node.getStart(ast);
            body = body.slice(0, start) + values[index] + body.slice(end);
            changed = true;
          }
          if (changed) replace(offset + node.getStart(ast), offset + node.end, body);
        }
        return !!result;
      }
      if (ts.isConditionalExpression(node)) {
        return [output(node.whenTrue), output(node.whenFalse)].some(Boolean);
      }
      if (ts.isBinaryExpression(node) && [
        ts.SyntaxKind.BarBarToken, ts.SyntaxKind.QuestionQuestionToken, ts.SyntaxKind.PlusToken,
      ].includes(node.operatorToken.kind)) {
        return [output(node.left), output(node.right)].some(Boolean);
      }
      if (ts.isParenthesizedExpression(node) || ts.isAsExpression(node) || ts.isNonNullExpression(node)) {
        return output(node.expression);
      }
      if (ts.isArrayLiteralExpression(node)) return node.elements.map(output).some(Boolean);
      if (ts.isArrowFunction(node)) {
        const before = edits.length;
        outputReturns(node.body);
        return edits.length > before;
      }
      if (ts.isElementAccessExpression(node)) return output(node.expression);
      if (ts.isObjectLiteralExpression(node)) {
        return node.properties.map((prop) => ts.isPropertyAssignment(prop)
          && !/^(?:value|id|key|code|status)$/.test(prop.name.getText(ast).replace(/^['"]|['"]$/g, ''))
          && output(prop.initializer)).some(Boolean);
      }
      // Do not descend into calls: their string arguments may be enum codes,
      // dictionary identifiers or business values, even in an interpolation.
      return false;
    }
    function outputReturns(body) {
      if (!body) return;
      if (!ts.isBlock(body)) { output(body); return; }
      function visitReturn(node) {
        if (ts.isReturnStatement(node)) { output(node.expression); return; }
        // A nested callback may be a data mapper rather than a display function.
        if (ts.isFunctionLike(node)) return;
        ts.forEachChild(node, visitReturn);
      }
      ts.forEachChild(body, visitReturn);
    }
    function visit(node) {
      if (edits.some((edit) => edit.start <= offset + node.getStart(ast) && edit.end >= offset + node.end)) return;
      // Named people and warehouses are business records, including local fallbacks.
      if (ts.isVariableDeclaration(node) && /^(?:OWNER|WAREHOUSE)_OPTIONS$/.test(slice(node.name))) return;
      if (ts.isFunctionDeclaration(node) && node.name && displayFunction.test(slice(node.name))) {
        outputReturns(node.body);
      }
      if (ts.isPropertyAssignment(node)) {
        const name = node.name.getText(ast).replace(/^['"]|['"]$/g, '');
        const container = node.parent?.parent;
        const mapName = container && ts.isVariableDeclaration(container) ? slice(container.name) : '';
        const isChartName = ['name', 'tag', 'type', 'labels'].includes(name) && /\/dashboard\//.test(filename);
        const isNavName = name === 'name' && /QuickNav\.vue$/.test(filename);
        const isStoreField = ['l', 't', 'd', 'v'].includes(name) && /storeMgmt\/store\/detail\.vue$/.test(filename);
        const isDocumentType = name === 'type' && /storeMgmt\/storeOrder\/index\.vue$/.test(filename);
        const isContent = name === 'content' && /createConfirm|runBatchChangeStatus/.test(code.slice(Math.max(0, node.parent.getStart(ast) - 45), node.parent.getStart(ast)));
        if (uiProperties.has(name) || labelMap.test(mapName) || isChartName || isNavName || isStoreField || isDocumentType || isContent) {
          output(node.initializer);
          const innerEdits = edits.filter((edit) => edit.start >= offset + node.initializer.getStart(ast) && edit.end <= offset + node.initializer.end);
          if (innerEdits.length) {
            for (const edit of innerEdits) edits.splice(edits.indexOf(edit), 1);
            let body = slice(node.initializer);
            for (const edit of innerEdits.sort((a, b) => b.start - a.start)) {
              const start = edit.start - offset - node.initializer.getStart(ast);
              body = body.slice(0, start) + edit.text + body.slice(edit.end - offset - node.initializer.getStart(ast));
            }
            replace(offset + node.getStart(ast), offset + node.end, `get ${slice(node.name)}() { return ${body}; }`);
            return;
          }
        }
      }
      if (ts.isCallExpression(node)) {
        const callee = slice(node.expression);
        if (callee === 'kcgUi' || (callee === 'ui' && /\/components\/Kingcmaioa\/upload\/src\//.test(filename))) {
          const message = node.arguments[0];
          if (message && ts.isStringLiteralLike(message) && han.test(message.text)) messages.add(message.text);
          return;
        }
        if (/(?:createMessage|message|notification)\.(?:success|error|warning|info|loading)$/.test(callee)
          || /^(?:alert|confirm)$/.test(callee)) {
          output(node.arguments[0]);
          return;
        }
        const args = /(?:^|\.)runAction$/.test(callee) ? [0, 1, 3]
          : callee === 'changeStatus' ? [2]
          : callee === 'pickSelectedByStatus' ? [1]
            : isPrint && /^(?:openPrint|openHtmlPrint|openBusinessPrint|downloadWord|infoRow|kv)$/.test(callee) ? [0]
              : isPrint && callee === 'docHeader' ? [0, 1]
                : isPrint && callee === 'sectionTitle' ? [1] : [];
        for (const index of args) output(node.arguments[index]);
        if (args.length) return;
      }
      if (ts.isNewExpression(node) && slice(node.expression) === 'Error') {
        output(node.arguments?.[0]);
        return;
      }
      if (ts.isVariableDeclaration(node) && uiVariable.test(slice(node.name)) && node.initializer) {
        // Only computed display values; ordinary reactive form defaults are data.
        if (ts.isCallExpression(node.initializer) && slice(node.initializer.expression) === 'computed') {
          const callback = node.initializer.arguments[0];
          if (callback && ts.isArrowFunction(callback)) outputReturns(callback.body);
        } else output(node.initializer);
      }
      if (ts.isVariableDeclaration(node) && displayFunction.test(slice(node.name)) && node.initializer
        && ts.isArrowFunction(node.initializer)) outputReturns(node.initializer.body);
      ts.forEachChild(node, visit);
    }
    if (display) {
      const statement = ast.statements[0];
      if (statement && ts.isExpressionStatement(statement)) output(statement.expression);
    }
    visit(ast);
    if (isPrint) {
      // Parse only source literal segments. Interpolations are opaque markers,
      // so a product/customer name equal to a Chinese heading is never touched.
      function htmlTextRanges(html) {
        const ranges = [];
        const tokens = /<!--[\s\S]*?-->|<style\b[^>]*>[\s\S]*?<\/style>|<script\b[^>]*>[\s\S]*?<\/script>|<[^>]*>|[^<]+/gi;
        for (const token of html.matchAll(tokens)) {
          if (token[0].startsWith('<')) continue;
          for (const piece of token[0].matchAll(/[^\uE000\uE001]+/g)) {
            if (/^KCG\d+$/.test(piece[0])) continue;
            const text = piece[0].trim();
            if (!han.test(text)) continue;
            const start = token.index + piece.index + piece[0].indexOf(text);
            ranges.push({ start, end: start + text.length, text });
          }
        }
        return ranges;
      }
      function visitHtml(node) {
        if (edits.some((edit) => edit.start <= offset + node.getStart(ast) && edit.end >= offset + node.end)) return;
        if (ts.isTemplateExpression(node) || ts.isNoSubstitutionTemplateLiteral(node)) {
          const literals = ts.isTemplateExpression(node)
            ? [node.head, ...node.templateSpans.map((span) => span.literal)] : [node];
          const segments = [];
          let html = '';
          for (const literal of literals) {
            const start = literal.getStart(ast) + 1;
            const end = literal.end - (ts.isTemplateHead(literal) || ts.isTemplateMiddle(literal) ? 2 : 1);
            const raw = code.slice(start, end);
            segments.push({ start: html.length, end: html.length + raw.length, codeStart: start });
            html += raw + `\uE000KCG${segments.length}\uE001`;
          }
          if (/<[a-z][^>]*>/i.test(html)) {
            for (const range of htmlTextRanges(html)) {
              const segment = segments.find((item) => item.start <= range.start && item.end >= range.end);
              if (!segment || /\\/.test(range.text)) continue;
              const start = offset + segment.codeStart + range.start - segment.start;
              const end = offset + segment.codeStart + range.end - segment.start;
              if (edits.some((edit) => edit.start < end && edit.end > start)) continue;
              replace(start, end, '${' + translation(range.text) + '}');
            }
          }
        } else if (ts.isStringLiteral(node) && /<[a-z][^>]*>/i.test(node.text)) {
          const ranges = htmlTextRanges(node.text);
          if (ranges.length) {
            let end = 0;
            const parts = [];
            for (const range of ranges) {
              parts.push(JSON.stringify(node.text.slice(end, range.start)), translation(range.text));
              end = range.end;
            }
            parts.push(JSON.stringify(node.text.slice(end)));
            replace(offset + node.getStart(ast), offset + node.end, `(${parts.join(' + ')})`);
          }
        }
        ts.forEachChild(node, visitHtml);
      }
      visitHtml(ast);
    }
    if (attribute) {
      for (const edit of edits.slice(editsStart)) {
        edit.text = edit.text.replaceAll('&', '&amp;').replaceAll('"', '&quot;').replaceAll("'", '&#39;').replaceAll('<', '&lt;');
      }
    }
  }

  if (isVue) {
    const { descriptor, errors } = parse(source, { filename });
    if (errors.length) throw new Error(`Cannot parse ${filename}: ${errors.join(', ')}`);
    for (const block of [descriptor.script, descriptor.scriptSetup].filter(Boolean)) {
      expressions(block.content, block.loc.start.offset);
    }
    function visitTemplate(node) {
      if (node.type === 2) {
        const text = node.content.trim();
        const result = translation(text);
        if (result) {
          const original = source.slice(node.loc.start.offset, node.loc.end.offset);
          const leading = original.match(/^\s*/)[0];
          const trailing = original.match(/\s*$/)[0];
          replace(node.loc.start.offset, node.loc.end.offset, `${leading}{{ ${result} }}${trailing}`);
        }
      }
      if (node.type === 5) expressions(node.content.content, node.content.loc.start.offset, true);
      for (const prop of node.props || []) {
        if (prop.type === 6 && uiAttributes.has(prop.name) && prop.value) {
          const result = translation(prop.value.content);
          if (result) replace(prop.loc.start.offset, prop.loc.end.offset, `:${prop.name}='${result.replaceAll("'", '&#39;')}'`);
        }
        if (prop.type === 7 && prop.name === 'bind' && prop.exp) {
          const name = prop.arg?.content;
          if (uiAttributes.has(name) || ['options', 'columns', 'locale', 'rules'].includes(name)) {
            expressions(prop.exp.content, prop.exp.loc.start.offset, uiAttributes.has(name), true);
          }
        }
      }
      for (const child of node.children || []) visitTemplate(child);
    }
    if (descriptor.template?.ast) visitTemplate(descriptor.template.ast);
    if (edits.length) {
      const block = descriptor.scriptSetup || descriptor.script;
      if (block) replace(block.loc.start.offset, block.loc.start.offset, `\n${runtimeImport}`);
      else replace(0, 0, `<script setup lang="ts">\n${runtimeImport}</script>\n`);
    }
  } else {
    expressions(source, 0);
    if (edits.length) replace(0, 0, runtimeImport);
  }
  // A node may be identified by both the output rule and a property rule.
  const unique = [...new Map(edits.map((edit) => [`${edit.start}:${edit.end}`, edit])).values()];
  let code = source;
  let previous = source.length + 1;
  for (const edit of unique.sort((a, b) => b.start - a.start || b.end - a.end)) {
    if (edit.end > previous) throw new Error(`Overlapping KCG UI edits in ${filename}: ${edit.start}:${edit.end} overlaps ${previous}; ${source.slice(edit.start, edit.end)}`);
    code = code.slice(0, edit.start) + edit.text + code.slice(edit.end);
    previous = edit.start;
  }
  return { code, messages: [...messages] };
}

function kcgUiI18nPlugin() {
  return {
    name: 'kcg-ui-i18n',
    enforce: 'pre',
    transform(source, id) {
      if (id.includes('?')) return null;
      const filename = id.replaceAll('\\', '/');
      if (!/\/src\/views\/kcg\/.*\.(?:vue|ts)$/.test(filename)
        && !/\/src\/components\/Kingcmaioa\/upload\/src\/(?:UploadImg|LocalImgPickerModal)\.vue$/.test(filename)) return null;
      if (/\.test\.ts$/.test(filename)) return null;
      const result = transformKcgUi(source, filename);
      return result.code === source ? null : { code: result.code, map: null };
    },
  };
}

module.exports = { transformKcgUi, kcgUiI18nPlugin };
