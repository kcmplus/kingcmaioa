/**
 * 商品中心冒烟：admin 登录 → 新增10条 → 编辑1条 → 列表/库校验
 */
const path = require('path');
const CryptoJS = require(path.join(process.env.TEMP, 'cjstest', 'node_modules', 'crypto-js'));
const mysql = require(path.join(process.env.TEMP, 'cjstest', 'node_modules', 'mysql2/promise'));

const BASE = 'http://localhost:30000';
const CIPHER = 'EY8WePvjM5GGwQzn';
const ACCOUNT = 'admin';
const PASSWORD = 'Akon815520';

function md5(s) {
  return CryptoJS.MD5(s).toString();
}

function encPwd(plain) {
  const key = CryptoJS.enc.Utf8.parse(md5(CIPHER));
  const md5p = md5(plain);
  const enc = CryptoJS.AES.encrypt(md5p, key, {
    mode: CryptoJS.mode.ECB,
    padding: CryptoJS.pad.Pkcs7,
  }).toString();
  return CryptoJS.enc.Hex.stringify(CryptoJS.enc.Base64.parse(enc));
}

async function api(method, url, token, data) {
  const opts = {
    method,
    headers: {
      Authorization: token,
      'Content-Type': 'application/json',
    },
  };
  if (data !== undefined) opts.body = JSON.stringify(data);
  const res = await fetch(BASE + url, opts);
  return res.json();
}

const samples = [
  { productName: '测试-三只松鼠坚果礼盒', barcode: '6901003000011', brand: 'sanzhisongshu', category1: 'snack', category2: '坚果', productType: 'standard', materialType: 'finished', salePrice: 89.9, purchasePrice: 52, saleStatus: 'onsale' },
  { productName: '测试-伊利纯牛奶250ml*12', barcode: '6901003000028', brand: 'yili', category1: 'dairy', category2: '牛奶', productType: 'standard', materialType: 'finished', salePrice: 45.5, purchasePrice: 28, saleStatus: 'onsale' },
  { productName: '测试-农夫山泉550ml*24', barcode: '6901003000035', brand: 'nongfu', category1: 'beverage', category2: '饮用水', productType: 'standard', materialType: 'finished', salePrice: 36, purchasePrice: 22, saleStatus: 'onsale' },
  { productName: '测试-乐事薯片原味104g', barcode: '6901003000042', brand: 'lays', category1: 'snack', category2: '膨化', productType: 'standard', materialType: 'finished', salePrice: 9.9, purchasePrice: 5.5, saleStatus: 'pending' },
  { productName: '测试-康师傅红烧牛肉面*5', barcode: '6901003000059', brand: 'kangshifu', category1: 'instant', category2: '方便面', productType: 'combo', materialType: 'finished', salePrice: 14.5, purchasePrice: 8.8, saleStatus: 'onsale' },
  { productName: '测试-KCG招牌卤味组合', barcode: '6901003000066', brand: 'kcg', category1: 'snack', category2: '熟食', productType: 'combo', materialType: 'finished', salePrice: 128, purchasePrice: 72, saleStatus: 'onsale' },
  { productName: '测试-KCG称重散装糖果', barcode: '6901003000073', brand: 'kcg', category1: 'snack', category2: '糖果', productType: 'weigh', materialType: 'finished', salePrice: 39.9, purchasePrice: 18, saleStatus: 'onsale', weightedProduct: 1 },
  { productName: '测试-配送服务费', barcode: '6901003000080', brand: 'kcg', category1: 'instant', category2: '服务', productType: 'service', materialType: 'finished', salePrice: 6, purchasePrice: 0, saleStatus: 'onsale' },
  { productName: '测试-半成品饺子皮500g', barcode: '6901003000097', brand: 'kcg', category1: 'instant', category2: '半成品', productType: 'standard', materialType: 'semi', salePrice: 12.8, purchasePrice: 6.5, saleStatus: 'paused' },
  { productName: '测试-纸箱包材中号', barcode: '6901003000103', brand: 'kcg', category1: 'snack', category2: '包材', productType: 'standard', materialType: 'pack', salePrice: 2.5, purchasePrice: 1.2, saleStatus: 'onsale' },
];

(async () => {
  console.log('1) login...');
  const body = new URLSearchParams({
    account: ACCOUNT,
    password: encPwd(PASSWORD),
    grant_type: 'password',
    origin: 'password',
  });
  const login = await (
    await fetch(BASE + '/api/oauth/Login', {
      method: 'POST',
      headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
      body,
    })
  ).json();
  console.log(' login', login.code, login.msg);
  const token = login.data?.token || login.data?.accessToken || '';
  if (!token) {
    console.log(JSON.stringify(login).slice(0, 1000));
    process.exit(1);
  }
  console.log(' token ok');

  console.log('2) create 10...');
  let ok = 0;
  for (const s of samples) {
    const payload = {
      ...s,
      currency: 'CNY',
      category3: '测试类',
      productStatus: 'enabled',
      purchaseStatus: 'enabled',
      baseUnit: '盒',
      salesUnit: '盒',
      purchaseUnit: '箱',
      shelfLifeDays: 180,
      shelfLifeUnit: 'day',
      expireWarnDays: 30,
      costPrice: s.purchasePrice,
      tableSupplier: [],
      tableBarcode: [],
      tableWarehouse: [],
    };
    const r = await api('POST', '/api/example/KcgProduct', token, payload);
    console.log(' ', s.productName, '=>', r.code, r.msg || '');
    if (r.code === 200) ok += 1;
  }

  console.log('3) list...');
  const listRes = await api('POST', '/api/example/KcgProduct/getList', token, {
    currentPage: 1,
    pageSize: 50,
    keyword: '测试-',
  });
  const list = listRes.data?.list || [];
  console.log(' list', listRes.code, 'hits', list.length, 'total', listRes.data?.pagination?.total);

  const target = list.find((x) => x.barcode === '6901003000011') || list[0];
  if (!target?.id) throw new Error('no product for edit');

  console.log('4) getInfo', target.id);
  const info = await api('GET', `/api/example/KcgProduct/${target.id}`, token);
  console.log(' info', info.code, info.data?.productName, 'sku', info.data?.skuCode);

  console.log('5) update...');
  const updPayload = {
    ...info.data,
    id: target.id,
    productName: `${info.data?.productName || target.productName}（已编辑）`,
    salePrice: Number(info.data?.salePrice || 89.9) + 1,
    shortName: '编辑验证OK',
    barcode: info.data?.barcode || target.barcode,
    productType: info.data?.productType || 'standard',
    materialType: info.data?.materialType || 'finished',
    brand: info.data?.brand || 'sanzhisongshu',
    category1: info.data?.category1 || 'snack',
    category2: info.data?.category2 || '坚果',
    currency: 'CNY',
  };
  const upd = await api('PUT', `/api/example/KcgProduct/${target.id}`, token, updPayload);
  console.log(' update', upd.code, upd.msg);

  const info2 = await api('GET', `/api/example/KcgProduct/${target.id}`, token);
  console.log(' after', info2.data?.productName, 'price', info2.data?.salePrice, 'sku', info2.data?.skuCode);

  const db = await mysql.createConnection({
    host: '1.117.204.44',
    port: 3309,
    user: 'kingcmaioa_v7',
    password: 'DeDekW8ccw3kCbNm',
    database: 'kingcmaioa_v7',
    connectTimeout: 12000,
  });
  const [rows] = await db.query(
    "SELECT skuCode, productName, salePrice, barcode FROM mt_kcg_product WHERE productName LIKE ? ORDER BY f_creator_time DESC LIMIT 12",
    ['测试-%'],
  );
  const [[{ c }]] = await db.query('SELECT COUNT(*) c FROM mt_kcg_product');
  await db.end();

  console.log('6) db test rows', rows.length, 'all products', c);
  rows.forEach((r) => console.log(' -', r.skuCode, r.productName, r.salePrice));

  const editOk = upd.code === 200 && String(info2.data?.productName || '').includes('已编辑');
  console.log('\n==== RESULT ====');
  console.log('create_ok:', `${ok}/10`);
  console.log('edit_ok:', editOk);
  if (ok < 10 || !editOk) process.exit(2);
})().catch((e) => {
  console.error('FATAL', e);
  process.exit(1);
});
