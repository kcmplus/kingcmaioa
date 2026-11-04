<script lang="ts" setup>
import { computed, nextTick, reactive, ref } from 'vue';
import { useMessage } from '@kingcmaioa/hooks';
import { BasicPopup, usePopupInner } from '@kingcmaioa/ui/popup';
import { checkBarcode, create, getInfo, getSupplierOptions, update } from '#/api/kcg/productCenter';
import VxSelect from './VxSelect.vue';
import DictSelect from './DictSelect.vue';
import BrandSelect from './BrandSelect.vue';
import VxCascader from './VxCascader.vue';
import VxDatePicker from './VxDatePicker.vue';
import {
  CATEGORY1_OPTIONS,
  CURRENCY_OPTIONS,
  FORM_TABS,
  KCG_DICT_CODES,
  MATERIAL_TYPE_OPTIONS,
  PRODUCT_STATUS_OPTIONS,
  PURCHASE_UNIT_OPTIONS,
  UNIT_OPTIONS,
  VERIFY_PATH_OPTIONS,
  YES_NO_OPTIONS,
  fromCategoryPath,
  loadDictOptions,
  parseImages,
  parseJsonList,
  toCategoryPath,
  withStyleFallback,
  type DictOption,
} from './helper/options';

const emit = defineEmits(['register', 'reload', 'openChange', 'dup']);
function onPopupOpenChange(open: boolean) {
  emit('openChange', open);
}
const { createMessage } = useMessage();
const isEdit = ref(false);
const activeTab = ref('basic');
const loadingDetail = ref(false);
const imageList = ref<any[]>([]);
const packageImageList = ref<any[]>([]);
const ingredientFileList = ref<any[]>([]);
const showSupplierPicker = ref(false);
const pickId = ref<string | undefined>(undefined);
const curIdx = ref(0);
const supplierImportInput = ref<HTMLInputElement | null>(null);

const categoryOptions = ref<DictOption[]>(withStyleFallback(CATEGORY1_OPTIONS));
const materialTypeOptions = ref<DictOption[]>(withStyleFallback(MATERIAL_TYPE_OPTIONS));
const currencyOptions = ref<DictOption[]>(withStyleFallback(CURRENCY_OPTIONS));
const unitOptions = ref<DictOption[]>(withStyleFallback(UNIT_OPTIONS));
const purchaseUnitOptions = ref<DictOption[]>(withStyleFallback(PURCHASE_UNIT_OPTIONS));
const productStatusOptions = ref<DictOption[]>(withStyleFallback(PRODUCT_STATUS_OPTIONS));
const barcodeOptions = ref<DictOption[]>([]);
const verifyPathOptions = ref<DictOption[]>(withStyleFallback(VERIFY_PATH_OPTIONS));
const yesNoOptions = ref<DictOption[]>(withStyleFallback(YES_NO_OPTIONS));
const supOpts = ref<{ label: string; value: string; raw?: any }[]>([]);

const form = reactive<Recordable>({
  id: undefined,
  skuCode: undefined,
  kcgId: undefined,
  productName: undefined,
  productNameEn: undefined,
  shortName: undefined,
  barcode: undefined,
  brand: undefined,
  category1: undefined,
  category2: undefined,
  productDesc: undefined,
  productStatus: 'enabled',
  materialType: 'finished',
  specModel: undefined,
  colorSpec: undefined,
  salesUnit: '盒',
  netContent: undefined,
  netWeight: undefined,
  grossWeight: undefined,
  lengthCm: undefined,
  widthCm: undefined,
  heightCm: undefined,
  volumeCm3: undefined,
  unifiedIngredientStatus: 'auditing',
  suppliers: [] as any[],
});

const categoryPath = computed({
  get: () => toCategoryPath(form.category1, form.category2),
  set: (v) => {
    const { category1, category2 } = fromCategoryPath(v);
    form.category1 = category1;
    form.category2 = category2;
  },
});

const volumeText = computed(() => {
  const l = Number(form.lengthCm);
  const w = Number(form.widthCm);
  const h = Number(form.heightCm);
  if ([l, w, h].every((n) => Number.isFinite(n) && n > 0)) {
    return String(Number((l * w * h).toFixed(2)));
  }
  return form.volumeCm3 != null ? String(form.volumeCm3) : '';
});

const cur = computed(() => form.suppliers[curIdx.value] || null);
const title = computed(() => (isEdit.value ? '编辑商品主档' : '新建商品主档'));
const statusLabel = computed(() => {
  if (!isEdit.value) return '草稿（保存后可继续补齐资料）';
  return productStatusOptions.value.find((o) => o.value === form.productStatus)?.label || form.productStatus || '已启用';
});
const ingredientStatusLabel = computed(() => {
  if (ingredientFileList.value?.length) return '已上传';
  return '待上传';
});

/** 编辑时若历史条码不在字典中，临时并入下拉以保证回显 */
function ensureBarcodeOption(code?: string) {
  const v = String(code || '').trim();
  if (!v) return;
  if (barcodeOptions.value.some((o) => o.value === v)) return;
  barcodeOptions.value = [...barcodeOptions.value, { label: v, value: v }];
}

async function loadDictBundles() {
  await Promise.all([
    loadDictOptions(KCG_DICT_CODES.category, CATEGORY1_OPTIONS).then((d) => { categoryOptions.value = d; }),
    loadDictOptions(KCG_DICT_CODES.materialType, MATERIAL_TYPE_OPTIONS).then((d) => { materialTypeOptions.value = d; }),
    loadDictOptions(KCG_DICT_CODES.currency, CURRENCY_OPTIONS).then((d) => { currencyOptions.value = d; }),
    loadDictOptions(KCG_DICT_CODES.unit, UNIT_OPTIONS).then((d) => { unitOptions.value = d; }),
    loadDictOptions(KCG_DICT_CODES.purchaseUnit, PURCHASE_UNIT_OPTIONS).then((d) => { purchaseUnitOptions.value = d; }),
    loadDictOptions(KCG_DICT_CODES.productStatus, PRODUCT_STATUS_OPTIONS).then((d) => { productStatusOptions.value = d; }),
    loadDictOptions(KCG_DICT_CODES.productBarcode, []).then((d) => { barcodeOptions.value = d; }),
  ]);
}

function emptySupplier(raw: any = {}) {
  const priceValidDays = Number(raw.priceValidDays);
  let priceExpiryDate: string | undefined;
  let priceEffectiveDate: string | undefined;
  if (Number.isFinite(priceValidDays) && priceValidDays > 0) {
    const start = new Date();
    const end = new Date(start.getTime() + priceValidDays * 86400000);
    priceEffectiveDate = start.toISOString().slice(0, 10);
    priceExpiryDate = end.toISOString().slice(0, 10);
  }
  const currency = raw.currency || 'CNY';
  const remarkParts = [
    currency ? `结算币种:${currency}` : '',
    raw.settleType ? `结算方式:${raw.settleType}` : '',
    raw.defaultWarehouse ? `默认仓:${raw.defaultWarehouse}` : '',
    raw.supplyRemark || '',
  ].filter(Boolean);
  return {
    supplierId: raw.id || raw.supplierId || '',
    supplierName: raw.supplierName || '',
    supplierCode: raw.supplierCode || '',
    supplierType: raw.supplierType || '',
    mainCategory: raw.mainCategory || '',
    settleType: raw.settleType || '',
    invoiceType: raw.invoiceType || '',
    contactName: raw.contactName || '',
    contactPhone: raw.contactPhone || '',
    contactEmail: raw.contactEmail || '',
    partnerLevel: raw.partnerLevel || '',
    buyerOwner: raw.buyerOwner || '',
    bankName: raw.bankName || '',
    bankAccountNo: raw.bankAccountNo || '',
    legalPerson: raw.legalPerson || '',
    regAddress: raw.regAddress || '',
    businessAddress: raw.businessAddress || raw.detailAddress || '',
    supplierRegion: raw.supplierRegion || '',
    countryCity: raw.countryCity || raw.provinceCityDistrict || '',
    supplierProductCode: '',
    isDefaultSupplier: 0,
    isDefault: 0,
    purchaseUnit: form.salesUnit || '盒',
    supplierPurchasePrice: undefined,
    currency,
    taxRate: raw.taxRate != null && raw.taxRate !== '' ? Number(raw.taxRate) : undefined,
    priceEffectiveDate,
    priceExpiryDate,
    leadTimeDays: raw.leadTimeDays,
    moq: raw.minOrderQty,
    supplierCaseQty: undefined,
    outerBoxSize: '',
    outerBoxWeight: undefined,
    shelfLifeMonths: undefined,
    remainMonths: undefined,
    verifyPath: 'cn_audit',
    verifyStatus: 'pending',
    purchaseRemark: remarkParts.join('；') || undefined,
    quoteFile: [],
    ingredientFile: [],
    certFile: [],
  };
}

function ensureFileArrays(row: any) {
  row.quoteFile = parseJsonList(row.quoteFile);
  row.ingredientFile = parseJsonList(row.ingredientFile);
  row.certFile = parseJsonList(row.certFile);
  if (row.isDefaultSupplier == null && row.isDefault != null) row.isDefaultSupplier = row.isDefault;
  if (row.isDefault == null && row.isDefaultSupplier != null) row.isDefault = row.isDefaultSupplier;
  return row;
}

function resetForm() {
  Object.keys(form).forEach((k) => { form[k] = undefined; });
  form.productStatus = 'enabled';
  form.materialType = 'finished';
  form.salesUnit = '盒';
  form.unifiedIngredientStatus = 'auditing';
  form.suppliers = [];
  imageList.value = [];
  packageImageList.value = [];
  ingredientFileList.value = [];
  curIdx.value = 0;
  pickId.value = undefined;
  activeTab.value = 'basic';
  showSupplierPicker.value = false;
}

const [registerPopup, { closePopup, changeLoading, changeOkLoading }] = usePopupInner(init);

async function init(data: { id?: string; record?: Recordable } = {}) {
  resetForm();
  isEdit.value = !!(data.id || data.record?.id);
  changeLoading(true);
  loadingDetail.value = true;
  try {
    await loadDictBundles();
    try {
      const r: any = await getSupplierOptions();
      // 名称优先展示，编码放括号里，避免下拉被截断后只看到 SUP 编码
      supOpts.value = (r?.data || r || []).map((s: any) => {
        const id = String(s?.id || s?.f_id || '').trim();
        const name = String(s?.supplierName || s?.suppliername || '').trim();
        const code = String(s?.supplierCode || s?.suppliercode || '').trim();
        return {
          label: name ? (code ? `${name}（${code}）` : name) : (code || id),
          value: id,
          raw: s,
        };
      }).filter((o: any) => o.value);
    } catch { /* ignore */ }

    const id = data?.id || data?.record?.id;
    if (id) {
      const res = await getInfo(id);
      const info = (res as any)?.data || res || data.record || {};
      Object.keys(form).forEach((k) => {
        if (k === 'suppliers') return;
        if (info[k] !== undefined) form[k] = info[k];
      });
      form.id = info.id || info.f_id || id;
      form.suppliers = (info.tableSupplier || info.suppliers || []).map((s: any) => ensureFileArrays({ ...s }));
      imageList.value = parseImages(info.productImages || info.mainImage);
      packageImageList.value = parseImages(info.packageImage);
      ingredientFileList.value = parseImages(info.unifiedIngredientFile);
      ensureBarcodeOption(form.barcode);
    }
  } finally {
    loadingDetail.value = false;
    changeLoading(false);
  }
}

function scrollTo(key: string) {
  activeTab.value = key;
  const tab = FORM_TABS.find((t) => t.key === key);
  nextTick(() => {
    const el = document.getElementById(tab?.sec || '');
    el?.scrollIntoView({ behavior: 'smooth', block: 'start' });
  });
}

function openPickSupplier() {
  showSupplierPicker.value = true;
  pickId.value = undefined;
}

function confirmPickSupplier() {
  if (!pickId.value) {
    createMessage.warning('请选择供应商');
    return;
  }
  const hit = supOpts.value.find((o) => o.value === pickId.value);
  if (!hit) return;
  if (form.suppliers.find((s: any) => s.supplierId === pickId.value)) {
    createMessage.warning('该供应商已关联');
    return;
  }
  const row = emptySupplier(hit.raw || {});
  row.isDefaultSupplier = form.suppliers.length === 0 ? 1 : 0;
  row.isDefault = row.isDefaultSupplier;
  form.suppliers.push(row);
  curIdx.value = form.suppliers.length - 1;
  showSupplierPicker.value = false;
  pickId.value = undefined;
}

/** 关联供应商 CSV 模板（可用 Excel 打开编辑；下载为 UTF-8 BOM，Excel 另存请选「CSV UTF-8」） */
const SUPPLIER_IMPORT_HEADER =
  '供应商名称,供应商编码,供应商商品编码,采购单位,采购单价（数值）,装箱数,MOQ,产品保质期';

const SUPPLIER_IMPORT_COL_ALIASES: Record<string, string[]> = {
  supplierName: ['供应商名称', '供应商名', '名称'],
  supplierCode: ['供应商编码', '供应商编号', '编码'],
  supplierProductCode: ['供应商商品编码', '供应商SKU', '供应商货号', '货号'],
  purchaseUnit: ['采购单位', '单位'],
  supplierPurchasePrice: ['采购单价（数值）', '采购单价', '单价', '价格'],
  supplierCaseQty: ['装箱数', '箱规', '每箱数量'],
  moq: ['MOQ', 'moq', '最低起订量', '起订量'],
  shelfLifeMonths: ['产品保质期', '保质期', '保质期(月)', '保质期月'],
};

function downloadSupplierImportTemplate() {
  const sample = `${SUPPLIER_IMPORT_HEADER}\n示例供应商,SUP001,SP-001,盒,16.80,24,10,12\n`;
  const bom = '\uFEFF';
  const blob = new Blob([bom + sample], { type: 'text/csv;charset=utf-8;' });
  const url = URL.createObjectURL(blob);
  const a = document.createElement('a');
  a.href = url;
  a.download = '关联供应商导入模板.csv';
  a.click();
  URL.revokeObjectURL(url);
}

function onSupplierImportClick() {
  supplierImportInput.value?.click();
}

/** Excel 中文版常存 GBK；模板下载为 UTF-8。按表头关键字择优解码 */
function decodeCsvBuffer(buf: ArrayBuffer): string {
  const tryDecode = (label: string) => {
    try {
      return new TextDecoder(label as any, { fatal: false }).decode(buf);
    } catch {
      return '';
    }
  };
  const score = (text: string) => {
    if (!text) return -1;
    let s = 0;
    if (text.includes('供应商') || text.includes('采购') || text.includes('保质')) s += 10;
    if (text.includes('\uFFFD')) s -= 20;
    const bad = (text.match(/�/g) || []).length;
    s -= bad * 3;
    return s;
  };
  const utf8 = tryDecode('utf-8').replace(/^\uFEFF/, '');
  const gbk = tryDecode('gbk').replace(/^\uFEFF/, '');
  const gb18030 = tryDecode('gb18030').replace(/^\uFEFF/, '');
  const candidates = [
    { text: utf8, s: score(utf8) },
    { text: gbk, s: score(gbk) },
    { text: gb18030, s: score(gb18030) },
  ].sort((a, b) => b.s - a.s);
  return candidates[0]?.text || utf8;
}

function splitCsvLine(line: string, delimiter = ','): string[] {
  const out: string[] = [];
  let cur = '';
  let inQuote = false;
  for (let i = 0; i < line.length; i++) {
    const c = line[i];
    if (c === '"') {
      if (inQuote && line[i + 1] === '"') {
        cur += '"';
        i++;
      } else {
        inQuote = !inQuote;
      }
    } else if (c === delimiter && !inQuote) {
      out.push(cur);
      cur = '';
    } else {
      cur += c;
    }
  }
  out.push(cur);
  return out.map((s) => s.trim().replace(/^["']|["']$/g, ''));
}

function detectCsvDelimiter(headerLine: string): string {
  const commas = (headerLine.match(/,/g) || []).length;
  const semis = (headerLine.match(/;/g) || []).length;
  const tabs = (headerLine.match(/\t/g) || []).length;
  if (tabs >= commas && tabs >= semis && tabs > 0) return '\t';
  if (semis > commas) return ';';
  return ',';
}

function parseNum(v?: string): number | undefined {
  if (v == null || v === '') return undefined;
  const n = Number(String(v).replace(/,/g, '').trim());
  return Number.isFinite(n) ? n : undefined;
}

function normalizeHeaderCell(h: string) {
  return String(h || '')
    .replace(/^\uFEFF/, '')
    .replace(/\s+/g, '')
    .toLowerCase();
}

function buildColIndex(headerCells: string[]): Record<string, number> {
  const index: Record<string, number> = {};
  const normalized = headerCells.map(normalizeHeaderCell);
  for (const [field, aliases] of Object.entries(SUPPLIER_IMPORT_COL_ALIASES)) {
    for (const alias of aliases) {
      const key = normalizeHeaderCell(alias);
      const i = normalized.findIndex((h) => h === key || h.includes(key));
      if (i >= 0) {
        index[field] = i;
        break;
      }
    }
  }
  return index;
}

function cellBy(cols: string[], index: Record<string, number>, field: string) {
  const i = index[field];
  if (i == null || i < 0 || i >= cols.length) return '';
  return cols[i] || '';
}

function findSupplierOpt(name?: string, code?: string) {
  const codeKey = String(code || '').trim();
  const nameKey = String(name || '').trim();
  if (codeKey) {
    const byCode = supOpts.value.find((o) => String(o.raw?.supplierCode || '').trim() === codeKey);
    if (byCode) return byCode;
  }
  if (nameKey) {
    const byName = supOpts.value.find((o) => String(o.raw?.supplierName || '').trim() === nameKey);
    if (byName) return byName;
  }
  return undefined;
}

/** 采购单位：优先匹配字典 label/value，避免乱码或别名写不进下拉 */
function resolvePurchaseUnit(raw?: string) {
  const v = String(raw || '').trim();
  if (!v) return '';
  const opts = purchaseUnitOptions.value || [];
  const hit = opts.find(
    (o) => String(o.value) === v || String(o.label) === v || String(o.label).includes(v) || String(o.value).includes(v),
  );
  return hit ? String(hit.value) : v;
}

function applySupplierImportRow(cols: string[], colIndex: Record<string, number>) {
  const supplierName = cellBy(cols, colIndex, 'supplierName');
  const supplierCode = cellBy(cols, colIndex, 'supplierCode');
  const supplierProductCode = cellBy(cols, colIndex, 'supplierProductCode');
  const purchaseUnit = cellBy(cols, colIndex, 'purchaseUnit');
  const price = parseNum(cellBy(cols, colIndex, 'supplierPurchasePrice'));
  const caseQty = parseNum(cellBy(cols, colIndex, 'supplierCaseQty'));
  const moq = parseNum(cellBy(cols, colIndex, 'moq'));
  const shelfLife = parseNum(cellBy(cols, colIndex, 'shelfLifeMonths'));

  if (!String(supplierName).trim() && !String(supplierCode).trim()) {
    throw new Error('供应商名称/编码不能为空');
  }
  const hit = findSupplierOpt(supplierName, supplierCode);
  if (!hit) {
    throw new Error(`未找到供应商：${supplierCode || supplierName}`);
  }

  let row = form.suppliers.find((s: any) => s.supplierId === hit.value);
  const isNew = !row;
  if (isNew) {
    row = emptySupplier(hit.raw || {});
    row.isDefaultSupplier = form.suppliers.length === 0 ? 1 : 0;
    row.isDefault = row.isDefaultSupplier;
    form.suppliers.push(row);
  }
  // 名称/编码一律取供应商主档，避免 Excel 编码乱码覆盖
  row.supplierId = hit.value;
  row.supplierName = hit.raw?.supplierName || row.supplierName || supplierName;
  row.supplierCode = hit.raw?.supplierCode || row.supplierCode || supplierCode;

  const unit = resolvePurchaseUnit(purchaseUnit);
  if (unit) row.purchaseUnit = unit;
  // 仅当模板含「供应商商品编码」列时写入，避免旧模板把采购单位错写进来
  if (colIndex.supplierProductCode != null) {
    row.supplierProductCode = supplierProductCode || '';
  }
  if (price != null) row.supplierPurchasePrice = price;
  if (caseQty != null) row.supplierCaseQty = caseQty;
  if (moq != null) row.moq = moq;
  if (shelfLife != null) row.shelfLifeMonths = Math.round(shelfLife);
  return isNew ? 'linked' : 'updated';
}

async function onSupplierImportFile(ev: Event) {
  const input = ev.target as HTMLInputElement;
  const file = input.files?.[0];
  input.value = '';
  if (!file) return;
  if (!/\.(csv|txt)$/i.test(file.name) && !/text\/csv|text\/plain/i.test(file.type || '')) {
    createMessage.warning('请上传 CSV 模板文件（Excel 请另存为「CSV UTF-8」后再导入）');
    return;
  }
  try {
    const buf = await file.arrayBuffer();
    const text = decodeCsvBuffer(buf);
    const lines: string[] = text.split(/\r?\n/).filter((l) => l.trim() !== '');
    if (lines.length < 2) {
      createMessage.warning('文件无有效数据行');
      return;
    }
    const headerLine = lines[0] ?? '';
    const delimiter = detectCsvDelimiter(headerLine);
    const headerCells = splitCsvLine(headerLine, delimiter);
    const colIndex = buildColIndex(headerCells);
    // 无表头关键字时按「是否含供应商商品编码」回退固定列序
    const hasMapped = Object.keys(colIndex).length > 0;
    if (!hasMapped) {
      const headerJoined = headerCells.join(',');
      const hasProductCodeCol = /供应商商品编码|供应商SKU|供应商货号/.test(headerJoined);
      if (hasProductCodeCol) {
        colIndex.supplierName = 0;
        colIndex.supplierCode = 1;
        colIndex.supplierProductCode = 2;
        colIndex.purchaseUnit = 3;
        colIndex.supplierPurchasePrice = 4;
        colIndex.supplierCaseQty = 5;
        colIndex.moq = 6;
        colIndex.shelfLifeMonths = 7;
      } else {
        // 旧模板：名称,编码,采购单位,单价,装箱,MOQ,保质期
        colIndex.supplierName = 0;
        colIndex.supplierCode = 1;
        colIndex.purchaseUnit = 2;
        colIndex.supplierPurchasePrice = 3;
        colIndex.supplierCaseQty = 4;
        colIndex.moq = 5;
        colIndex.shelfLifeMonths = 6;
      }
    }

    let success = 0;
    let updated = 0;
    const fails: string[] = [];
    for (let i = 1; i < lines.length; i++) {
      try {
        const cols = splitCsvLine(lines[i] ?? '', delimiter);
        const action = applySupplierImportRow(cols, colIndex);
        if (action === 'linked') success++;
        else updated++;
      } catch (ex: any) {
        fails.push(`第${i + 1}行：${ex?.message || '导入失败'}`);
      }
    }
    if (form.suppliers.length) {
      curIdx.value = Math.min(curIdx.value, form.suppliers.length - 1);
    }
    const msg = `成功关联 ${success} 家，更新 ${updated} 家${fails.length ? `，失败 ${fails.length} 家` : ''}`;
    if (fails.length) createMessage.warning(`${msg}；${fails.slice(0, 3).join('；')}`);
    else createMessage.success(msg);
  } catch (e: any) {
    createMessage.error(e?.message || '导入失败');
  }
}

function setDefaultSupplier(index: number) {
  form.suppliers.forEach((s: any, i: number) => {
    s.isDefaultSupplier = i === index ? 1 : 0;
    s.isDefault = s.isDefaultSupplier;
  });
}

function onDefaultChange(val: any) {
  if (!cur.value) return;
  if (String(val) === '1') setDefaultSupplier(curIdx.value);
  else {
    cur.value.isDefaultSupplier = 0;
    cur.value.isDefault = 0;
  }
}

function removeSupplier(index: number) {
  form.suppliers.splice(index, 1);
  if (curIdx.value >= form.suppliers.length) curIdx.value = Math.max(0, form.suppliers.length - 1);
  if (form.suppliers.length && !form.suppliers.some((s: any) => Number(s.isDefaultSupplier) === 1)) {
    form.suppliers[0].isDefaultSupplier = 1;
    form.suppliers[0].isDefault = 1;
  }
}

function toJson(list: any[]) {
  return JSON.stringify(list || []);
}

/** 装箱数必须是正整数；空值不算错误（留空由后续补充） */
function isFractionCaseQty(v: any) {
  if (v === null || v === undefined || v === '') return false;
  const n = Number(v);
  if (!Number.isFinite(n)) return true;
  return n <= 0 || !Number.isInteger(n);
}

/** 选择已存在条码时查重，引导去该商品关联供应商，避免重复建品 */
const barcodeDup = ref<Recordable | null>(null);
async function onBarcodeChange(val: any) {
  const code = String(val ?? '').trim();
  barcodeDup.value = null;
  if (!code) return;
  try {
    const res: any = await checkBarcode(code, isEdit.value ? form.id : undefined);
    const data = res?.data || res;
    if (data?.exists) {
      barcodeDup.value = data;
      createMessage.warning(`条码 ${code} 已被商品 ${data.skuCode || ''} 使用`);
    }
  } catch {
    // 查重接口异常时不阻断录入
  }
}

function openDupProduct() {
  if (barcodeDup.value?.id) emit('dup', { id: barcodeDup.value.id });
}

async function handleSubmit(_asDraft = false) {
  if (!form.productName) {
    createMessage.warning('请填写商品名称');
    scrollTo('basic');
    return;
  }
  // 整箱/整盒为不可拆分单位：装箱数必须是正整数，避免半箱参与换算
  const badCase = (form.suppliers || []).find((s: any) => isFractionCaseQty(s?.supplierCaseQty));
  if (badCase) {
    createMessage.warning(
      `供应商「${badCase.supplierName || '未命名'}」的装箱数必须为正整数，不能填写 ${badCase.supplierCaseQty}`,
    );
    scrollTo('supplier');
    return;
  }
  // 尺寸为正式保存的必填项；草稿允许留空，但需在界面上明确提示是草稿例外
  const dimsMissing = [form.lengthCm, form.widthCm, form.heightCm].some(
    (v) => v === null || v === undefined || v === '' || Number(v) <= 0,
  );
  if (dimsMissing && !_asDraft) {
    createMessage.warning('单件商品的长、宽、高为必填项；如需稍后补齐请使用「保存草稿」');
    scrollTo('barcode');
    return;
  }
  changeOkLoading(true);
  try {
    const suppliers = (form.suppliers || []).map((s: any) => ({
      ...s,
      isDefault: Number(s.isDefaultSupplier) === 1 ? 1 : 0,
      isDefaultSupplier: Number(s.isDefaultSupplier) === 1 ? 1 : 0,
      quoteFile: toJson(parseJsonList(s.quoteFile)),
      ingredientFile: toJson(parseJsonList(s.ingredientFile)),
      certFile: toJson(parseJsonList(s.certFile)),
    }));
    const l = Number(form.lengthCm);
    const w = Number(form.widthCm);
    const h = Number(form.heightCm);
    const volumeCm3 = [l, w, h].every((n) => Number.isFinite(n) && n > 0)
      ? Number((l * w * h).toFixed(2))
      : form.volumeCm3;
    const payload = {
      ...form,
      // 草稿保持 draft 状态，不再默认写成“已启用”，避免列表显示与表单语义不一致
      productStatus: _asDraft ? 'draft' : form.productStatus || 'enabled',
      volumeCm3,
      productImages: toJson(imageList.value),
      packageImage: toJson(packageImageList.value),
      unifiedIngredientFile: toJson(ingredientFileList.value),
      unifiedIngredientStatus: ingredientFileList.value?.length ? (form.unifiedIngredientStatus || 'auditing') : 'auditing',
      tableSupplier: suppliers,
    };
    if (isEdit.value) {
      await update(payload);
      createMessage.success('保存成功');
    } else {
      await create(payload);
      createMessage.success('创建成功');
    }
    closePopup();
    emit('reload');
  } finally {
    changeOkLoading(false);
  }
}
</script>

<template>
  <BasicPopup
    class="full-popup"
    v-bind="$attrs"
    @register="registerPopup"
    @open-change="onPopupOpenChange"
    :title="title"
    :show-ok-btn="false"
    destroy-on-close
  >
    <template #insertToolbar>
      <a-button @click="handleSubmit(true)">保存草稿</a-button>
      <a-button type="primary" class="ml-[10px] kcg-primary-btn" @click="handleSubmit(false)">保存并关联供应商</a-button>
    </template>

    <div class="kcg-form" v-loading="loadingDetail">
      <div class="kcg-banner">
        <b>先查重，再建立主档</b>
        录入商品条码时自动查重：若系统已存在，打开既有商品点关联供应商，不要重复建品。
      </div>

      <div class="kcg-shell">
        <aside class="kcg-nav">
          <div class="kcg-nav-label">表单分区</div>
          <button
            v-for="(tab, i) in FORM_TABS"
            :key="tab.key"
            type="button"
            class="kcg-step"
            :class="{ on: activeTab === tab.key }"
            @click="scrollTo(tab.key)"
          >
            <span class="no">{{ i + 1 }}</span>{{ tab.label }}
          </button>
        </aside>

        <div class="kcg-body">
          <!-- 01 基础信息 -->
          <section id="s-basic" class="kcg-card" @mouseenter="activeTab = 'basic'">
            <div class="kcg-sec-head">
              <div class="kcg-sec-title">01 基础信息与商品主图</div>
              <div class="kcg-sec-hint">红色 * 为建立商品主档的必填项；主图可先保存后补齐</div>
            </div>
            <div class="kcg-grid c3">
              <div class="kcg-field">
                <label><span class="req">*</span>商品名称</label>
                <a-input v-model:value="form.productName" placeholder="请输入中文商品名称" />
              </div>
              <div class="kcg-field">
                <label>商品条码 / UPC</label>
                <DictSelect
                  v-model="form.barcode"
                  :options="barcodeOptions"
                  code="kcg_product_barcode"
                  dict-name="商品条码/UPC"
                  placeholder="请选择条码（基础数据维护）"
                  allow-clear
                  @change="onBarcodeChange"
                />
                <div v-if="barcodeDup" class="kcg-dup-tip">
                  该条码已被商品 <b>{{ barcodeDup.productName || barcodeDup.skuCode }}</b>（{{ barcodeDup.skuCode }}）使用，
                  <a class="kcg-link" @click="openDupProduct">去该商品关联供应商</a>
                </div>
              </div>
              <div class="kcg-field">
                <label>系统商品ID</label>
                <a-input :value="form.kcgId || form.skuCode || ''" disabled placeholder="保存后自动生成，例如 kcg013" />
              </div>
              <div class="kcg-field">
                <label>英文名称</label>
                <a-input v-model:value="form.productNameEn" placeholder="选填" />
              </div>
              <div class="kcg-field">
                <label><span class="req">*</span>品牌</label>
                <BrandSelect v-model="form.brand" placeholder="请选择品牌（与供应商共用品牌库）" allow-clear />
              </div>
              <div class="kcg-field">
                <label><span class="req">*</span>商品分类</label>
                <VxCascader v-model="categoryPath" :options="categoryOptions" placeholder="请选择一级 / 二级分类" change-on-select />
              </div>
              <div class="kcg-field">
                <label>商品简称</label>
                <a-input v-model:value="form.shortName" placeholder="选填" />
              </div>
              <div class="kcg-field">
                <label>商品状态</label>
                <a-input :value="statusLabel" disabled />
              </div>
              <div class="kcg-field">
                <label>商品描述</label>
                <a-input v-model:value="form.productDesc" placeholder="简要说明，不进入比价展示" />
              </div>
            </div>
            <div class="kcg-upload-block">
              <div class="kcg-upload-meta">
                <label>商品主图</label>
                <span>最多 5 张；支持 JPG / PNG</span>
              </div>
              <kingcmaioa-upload-img
                v-model:value="imageList"
                show-type="dragger"
                :limit="5"
                tip-text="拖拽图片到此处，或点击上传；支持 JPG / PNG，最多 5 张"
              />
            </div>
          </section>

          <!-- 02 条码与包装 -->
          <section id="s-barcode" class="kcg-card" @mouseenter="activeTab = 'barcode'">
            <div class="kcg-sec-head">
              <div class="kcg-sec-title">02 条码与包装</div>
              <div class="kcg-sec-hint">按最小销售单位维护重量和尺寸；外箱数据请在供货报价分区维护</div>
            </div>
            <div class="kcg-grid c4">
              <div class="kcg-field">
                <label><span class="req">*</span>规格型号</label>
                <a-input v-model:value="form.specModel" placeholder="例如 280g / 盒" />
              </div>
              <div class="kcg-field">
                <label>颜色及规格</label>
                <a-input v-model:value="form.colorSpec" placeholder="例如 原味 / 280g" />
              </div>
              <div class="kcg-field">
                <label><span class="req">*</span>基本销售单位</label>
                <DictSelect v-model="form.salesUnit" :options="unitOptions" code="kcg_unit" dict-name="销售单位" placeholder="请选择" allow-clear />
              </div>
              <div class="kcg-field">
                <label>净含量</label>
                <a-input v-model:value="form.netContent" placeholder="例如 280 g" />
              </div>
              <div class="kcg-field">
                <label>净重</label>
                <a-input-number v-model:value="form.netWeight" :min="0" :precision="3" style="width: 100%" addon-after="kg" />
              </div>
              <div class="kcg-field">
                <label>毛重</label>
                <a-input-number v-model:value="form.grossWeight" :min="0" :precision="3" style="width: 100%" addon-after="kg" />
              </div>
              <div class="kcg-field">
                <label>长</label>
                <a-input-number v-model:value="form.lengthCm" :min="0" :precision="2" style="width: 100%" addon-after="cm" />
              </div>
              <div class="kcg-field">
                <label>宽</label>
                <a-input-number v-model:value="form.widthCm" :min="0" :precision="2" style="width: 100%" addon-after="cm" />
              </div>
              <div class="kcg-field">
                <label>高</label>
                <a-input-number v-model:value="form.heightCm" :min="0" :precision="2" style="width: 100%" addon-after="cm" />
              </div>
              <div class="kcg-field">
                <label>体积</label>
                <a-input :value="volumeText" disabled placeholder="长 × 宽 × 高，系统计算" />
              </div>
              <div class="kcg-field">
                <label>商品属性</label>
                <DictSelect v-model="form.materialType" :options="materialTypeOptions" code="kcg_material_type" dict-name="商品属性" placeholder="成品 / 组合商品" allow-clear />
              </div>
            </div>
            <div class="kcg-note">单件商品尺寸为必填项；各供应商的装箱数、外箱尺寸和箱毛重在供货记录中分别维护。</div>
            <div class="kcg-upload-block">
              <div class="kcg-upload-meta">
                <label>外包装图 / 条码图</label>
                <span>产品正反面、外包装和条码照片</span>
              </div>
              <kingcmaioa-upload-img v-model:value="packageImageList" :limit="5" tip-text="↑ 上传包装图片；支持 JPG / PNG" />
            </div>
          </section>

          <!-- 03 统一配料表 -->
          <section id="s-ingredient" class="kcg-card" @mouseenter="activeTab = 'ingredient'">
            <div class="kcg-sec-head">
              <div class="kcg-sec-title">03 商品统一配料表</div>
              <div class="kcg-sec-hint">同一商品只维护一份当前版本；国内供货路径完成配料审核</div>
            </div>
            <div class="kcg-ingredient">
              <div class="kcg-ingredient-upload">
                <kingcmaioa-upload-file
                  v-model:value="ingredientFileList"
                  show-type="dragger"
                  :limit="3"
                  accept=".pdf,.jpg,.jpeg,.png"
                  tip-text="上传配料表照片或 PDF"
                />
              </div>
              <div class="kcg-ingredient-status">
                <div class="ib-t">当前审核状态</div>
                <span class="kcg-badge" :class="ingredientFileList.length ? 'ok' : 'warn'">{{ ingredientStatusLabel }}</span>
                <div class="ib-line">审核标示可用于对应国内供货路径</div>
                <div class="ib-line">美国当地供货另核验英文标签资料</div>
              </div>
            </div>
            <div class="kcg-note">若同一商品出现不同配方，先按对应供应商或不同包装区分；不要用供应商记录覆盖已审核的统一配料表。</div>
          </section>

          <!-- 04 关联供应商 -->
          <section id="s-supplier" class="kcg-card" @mouseenter="activeTab = 'supplier'">
            <div class="kcg-sec-head">
              <div class="kcg-sec-title">04 关联供应商与供货报价</div>
              <div class="kcg-sec-hint">选中 Tab 即填写该家的报价与供货资料</div>
            </div>

            <div class="kcg-sup-head">
              <div class="kcg-sup-title">已关联供应商（{{ form.suppliers.length }} 家）</div>
              <div class="kcg-sup-actions">
                <a-button @click="downloadSupplierImportTemplate">导入模板下载</a-button>
                <a-button @click="onSupplierImportClick">⇧ 导入</a-button>
                <a-button type="primary" class="kcg-primary-btn" @click="openPickSupplier">＋ 关联供应商</a-button>
                <input
                  ref="supplierImportInput"
                  type="file"
                  accept=".csv,text/csv,.txt"
                  style="display: none"
                  @change="onSupplierImportFile"
                />
              </div>
            </div>

            <div v-if="showSupplierPicker" class="kcg-pick-row">
              <VxSelect
                v-model="pickId"
                :options="supOpts"
                placeholder="请选择要关联的供应商"
                allow-clear
                style="flex: 1"
                :dropdown-match-select-width="false"
                :dropdown-style="{ minWidth: '360px' }"
              />
              <a-button type="primary" class="kcg-primary-btn" @click="confirmPickSupplier">确定</a-button>
              <a-button @click="showSupplierPicker = false">取消</a-button>
            </div>

            <div v-if="!form.suppliers.length" class="kcg-empty-sup">暂无关联供应商，可点击「关联供应商」添加，或下载模板后导入。</div>
            <template v-else>
              <div class="kcg-sup-tabs">
                <button
                  v-for="(s, i) in form.suppliers"
                  :key="i"
                  type="button"
                  class="kcg-sup-tab"
                  :class="{ on: i === curIdx }"
                  @click="curIdx = i"
                >
                  {{ s.supplierName || s.supplierCode || `供应商${i + 1}` }}
                  <span v-if="Number(s.isDefaultSupplier) === 1" class="tag">默认</span>
                </button>
                <span class="kcg-sup-count">{{ curIdx + 1 }} / {{ form.suppliers.length }}</span>
              </div>

              <div class="kcg-sup-edit-head">
                <div>当前编辑：{{ cur?.supplierName || '-' }}</div>
                <a class="kcg-danger" @click="removeSupplier(curIdx)">移除该供应商</a>
              </div>

              <div v-if="cur" class="kcg-grid c3">
                <!-- 与截图一致：左→右、上→下三列 -->
                <div class="kcg-field">
                  <label>供应商商品编码</label>
                  <a-input v-model:value="cur.supplierProductCode" placeholder="请输入供应商商品编码" />
                </div>
                <div class="kcg-field">
                  <label>默认供货商</label>
                  <VxSelect
                    :model-value="String(Number(cur.isDefaultSupplier) === 1 ? 1 : 0)"
                    :options="yesNoOptions"
                    @update:model-value="onDefaultChange"
                  />
                </div>
                <div class="kcg-field">
                  <label>采购单位</label>
                  <DictSelect v-model="cur.purchaseUnit" :options="purchaseUnitOptions" code="kcg_purchase_unit" dict-name="采购单位" placeholder="盒" allow-clear />
                </div>

                <div class="kcg-field">
                  <label>采购单价（数值）</label>
                  <a-input-number v-model:value="cur.supplierPurchasePrice" :min="0" :precision="2" style="width: 100%" placeholder="例如 16.80" />
                </div>
                <div class="kcg-field">
                  <label>币种</label>
                  <DictSelect v-model="cur.currency" :options="currencyOptions" code="kcg_currency" dict-name="结算币种" placeholder="CNY" allow-clear />
                </div>
                <div class="kcg-field">
                  <label>采购周期</label>
                  <a-input-number v-model:value="cur.leadTimeDays" :min="0" style="width: 100%" addon-after="天" placeholder="天" />
                </div>

                <div class="kcg-field">
                  <label>装箱数</label>
                  <a-input-number v-model:value="cur.supplierCaseQty" :min="1" :precision="0" :step="1" style="width: 100%" placeholder="每箱数量（正整数）" />
                  <div v-if="isFractionCaseQty(cur.supplierCaseQty)" class="kcg-err">装箱数必须为正整数，不可填写半箱</div>
                </div>
                <div class="kcg-field">
                  <label>MOQ</label>
                  <a-input-number v-model:value="cur.moq" :min="0" style="width: 100%" addon-after="箱" placeholder="最低起订量" />
                </div>
                <div class="kcg-field">
                  <label>报价有效期</label>
                  <VxDatePicker v-model="cur.priceExpiryDate" placeholder="请选择报价截止日期" />
                </div>
                <div class="kcg-field">
                  <label>产品保质期</label>
                  <a-input-number v-model:value="cur.shelfLifeMonths" :min="0" style="width: 100%" addon-after="月" placeholder="例如 12 个月" />
                </div>

                <div class="kcg-field">
                  <label>到货剩余效期要求</label>
                  <a-input-number v-model:value="cur.remainMonths" :min="0" style="width: 100%" addon-after="月" placeholder="例如不少于 9 个月" />
                </div>
                <div class="kcg-field">
                  <label>外箱尺寸与毛重</label>
                  <a-input v-model:value="cur.outerBoxSize" placeholder="长 × 宽 × 高 cm；kg" />
                </div>
                <div class="kcg-field">
                  <label>资料核验路径</label>
                  <VxSelect v-model="cur.verifyPath" :options="verifyPathOptions" placeholder="国内审批审核 / 美国标签核验" allow-clear />
                </div>

                <div class="kcg-field">
                  <label>供应商报价单</label>
                  <kingcmaioa-upload-file v-model:value="cur.quoteFile" :limit="3" tip-text="上传附件后补齐" />
                </div>
              </div>

              <div class="kcg-half">
                <div class="kcg-half-card">
                  <div class="kcg-half-t">供应商配料表 / 英文标签原件</div>
                  <div class="kcg-half-d">仅用于当前选择的供应商，照片或 PDF 均可稍后</div>
                  <kingcmaioa-upload-file v-model:value="cur.ingredientFile" show-type="dragger" :limit="3" accept=".pdf,.jpg,.jpeg,.png" tip-text="↑ 上传 JPG / PNG / PDF" />
                </div>
                <div class="kcg-half-card">
                  <div class="kcg-half-t">商品合格证 / 供货证明</div>
                  <div class="kcg-half-d">检测报告、规格书等也可保存后追加</div>
                  <kingcmaioa-upload-file v-model:value="cur.certFile" show-type="dragger" :limit="3" accept=".pdf,.jpg,.jpeg,.png" tip-text="↑ 上传 JPG / PNG / PDF" />
                </div>
              </div>
            </template>

            <div class="kcg-note">每次实际到期日由采购记录产生，不在商品主档中填写；每家供应商的原件和效期系统独立保存。</div>
          </section>

          <div class="kcg-footer">
            <div class="kcg-footer-note">国内仓、头程在途、美国仓库存及关联订单在创建后由业务条线自动汇总，不必在此录入。</div>
            <div class="kcg-footer-btns">
              <a-button @click="handleSubmit(true)">保存草稿</a-button>
              <a-button type="primary" class="kcg-primary-btn" @click="handleSubmit(false)">保存并关联供应商</a-button>
            </div>
          </div>
        </div>
      </div>
    </div>
  </BasicPopup>
</template>

<style scoped lang="scss">
@import './helper/vx-select.scss';

$purple: #6d5ef0;
$purple-soft: #efeafb;
$purple-border: #e3ddf7;
$bg: #f4f2fb;

.kcg-form { background: $bg; padding: 14px 18px 20px; min-height: 100%; }
.kcg-primary-btn { background: $purple !important; border-color: $purple !important; }
.kcg-banner {
  background: $purple-soft; border: 1px solid $purple-border; border-radius: 10px;
  padding: 12px 16px; font-size: 12.5px; color: #4c4763; margin-bottom: 14px;
  b { display: block; color: $purple; font-size: 13.5px; margin-bottom: 4px; }
}
.kcg-shell { display: grid; grid-template-columns: 190px 1fr; gap: 14px; align-items: start; }
.kcg-nav {
  background: #fff; border: 1px solid $purple-border; border-radius: 10px; padding: 14px 12px;
  position: sticky; top: 0; max-height: calc(100vh - 160px); overflow-y: auto;
}
.kcg-nav-label { font-size: 12px; color: #a5a3b8; padding: 2px 8px 10px; font-weight: 600; }
.kcg-step {
  width: 100%; display: flex; align-items: center; gap: 8px; padding: 9px 10px; border: 0;
  border-radius: 7px; background: transparent; color: #52657d; font-size: 13px; font-weight: 600; cursor: pointer; text-align: left;
}
.kcg-step .no {
  width: 18px; height: 18px; border-radius: 50%; border: 1px solid #c3ccda; color: #a5a3b8;
  font-size: 11px; display: inline-flex; align-items: center; justify-content: center; flex-shrink: 0;
}
.kcg-step.on { background: $purple-soft; color: $purple; }
.kcg-step.on .no { background: $purple; border-color: $purple; color: #fff; }

.kcg-body { min-width: 0; }
.kcg-card {
  background: #fff; border: 1px solid $purple-border; border-radius: 10px;
  padding: 18px 20px; margin-bottom: 14px;
}
.kcg-sec-head { display: flex; justify-content: space-between; align-items: baseline; margin-bottom: 16px; gap: 12px; }
.kcg-sec-title {
  display: flex; align-items: center; gap: 8px; font-size: 15px; font-weight: 700; color: #2f2b3d;
  &::before { content: ""; width: 3px; height: 15px; background: $purple; border-radius: 2px; }
}
.kcg-sec-hint { font-size: 11.5px; color: #a5a3b8; white-space: nowrap; }
.kcg-grid { display: grid; gap: 14px 18px; }
.kcg-grid.c3 { grid-template-columns: repeat(3, minmax(0, 1fr)); }
.kcg-grid.c4 { grid-template-columns: repeat(4, minmax(0, 1fr)); }
.kcg-field { min-width: 0; display: flex; flex-direction: column; gap: 6px; }
.kcg-field.full { grid-column: 1 / -1; }
.kcg-field > label { font-size: 12px; color: #52657d; font-weight: 600; }
.kcg-field .req { color: #ea5455; margin-right: 2px; }
.kcg-note { font-size: 11.5px; color: #a5a3b8; margin-top: 12px; }
.kcg-upload-block { margin-top: 16px; }
.kcg-upload-meta { display: flex; flex-direction: column; gap: 4px; margin-bottom: 8px; }
.kcg-upload-meta label { font-size: 12px; color: #52657d; font-weight: 600; }
.kcg-upload-meta span { font-size: 11.5px; color: #a5a3b8; }

.kcg-ingredient { display: grid; grid-template-columns: 1.4fr 1fr; gap: 16px; }
.kcg-ingredient-status {
  background: #f8f6ff; border: 1px solid $purple-border; border-radius: 10px; padding: 16px 18px; font-size: 12.5px;
}
.kcg-ingredient-status .ib-t { color: #52657d; margin-bottom: 10px; font-weight: 600; }
.kcg-ingredient-status .ib-line { color: #52657d; margin-top: 8px; }
.kcg-badge {
  display: inline-block; border-radius: 6px; padding: 3px 10px; font-size: 12px; font-weight: 700;
  &.warn { background: #fff0dd; color: #ae5b00; }
  &.ok { background: #e9f8ee; color: #157f48; }
}

.kcg-sup-head { display: flex; align-items: center; justify-content: space-between; margin-bottom: 12px; gap: 12px; flex-wrap: wrap; }
.kcg-sup-title { font-weight: 700; font-size: 13.5px; color: #2f2b3d; }
.kcg-sup-actions { display: flex; align-items: center; gap: 8px; flex-wrap: wrap; }
.kcg-pick-row { display: flex; gap: 10px; align-items: center; margin-bottom: 12px; }
.kcg-empty-sup {
  padding: 28px; text-align: center; color: #a5a3b8; background: #faf8ff;
  border: 1px dashed $purple-border; border-radius: 8px;
}
.kcg-sup-tabs { display: flex; gap: 8px; align-items: center; flex-wrap: wrap; margin-bottom: 12px; }
.kcg-sup-tab {
  border: 1px solid #dde3ec; background: #fff; border-radius: 7px; padding: 8px 14px;
  font-size: 12.5px; color: #52657d; cursor: pointer; display: inline-flex; align-items: center; gap: 8px;
}
.kcg-sup-tab.on { background: $purple-soft; border-color: #c8c6fb; color: $purple; font-weight: 600; }
.kcg-sup-tab .tag { font-size: 11px; color: $purple; }
.kcg-sup-count { margin-left: auto; color: #a5a3b8; font-size: 12px; }
.kcg-sup-edit-head {
  display: flex; justify-content: space-between; align-items: center;
  font-weight: 700; font-size: 13.5px; margin-bottom: 14px; color: #2f2b3d;
}
.kcg-danger { color: #ea5455; cursor: pointer; font-size: 12px; font-weight: 600; }

.kcg-half { display: grid; grid-template-columns: 1fr 1fr; gap: 16px; margin-top: 16px; }
.kcg-half-card {
  border: 1px solid $purple-border; border-radius: 10px; padding: 14px 16px; background: #faf8ff;
}
.kcg-half-t { font-weight: 700; font-size: 13px; color: #2f2b3d; }
.kcg-half-d { font-size: 11.5px; color: #a5a3b8; margin: 5px 0 10px; }

.kcg-footer {
  background: #fff; border: 1px solid $purple-border; border-radius: 10px;
  padding: 14px 20px; display: flex; justify-content: space-between; align-items: center; gap: 16px;
}
.kcg-footer-note { font-size: 11.5px; color: #a5a3b8; }
.kcg-err { margin-top: 4px; font-size: 11.5px; color: #e5484d; }
.kcg-link { color: #6d5ef0; cursor: pointer; text-decoration: underline; }
.kcg-dup-tip {
  margin-top: 6px; padding: 8px 10px; border-radius: 8px; font-size: 12px; line-height: 1.6;
  color: #8a5a00; background: #fff8e6; border: 1px solid #ffe1a3;
}
.kcg-dup-tip b { color: #2f2b3d; }
.kcg-footer-btns { display: flex; gap: 10px; flex-shrink: 0; }

@media (max-width: 1100px) {
  .kcg-shell { grid-template-columns: 1fr; }
  .kcg-nav { position: static; display: flex; flex-wrap: wrap; gap: 6px; max-height: none; }
  .kcg-nav-label { width: 100%; }
  .kcg-grid.c3, .kcg-grid.c4, .kcg-ingredient, .kcg-half { grid-template-columns: 1fr 1fr; }
}
</style>

