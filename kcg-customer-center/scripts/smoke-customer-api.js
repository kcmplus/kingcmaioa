/**
 * 客户与门店冒烟：admin 登录 → 新增 2 条 → 编辑 1 条 → 列表校验
 */
const path = require('path');
const deps = path.join(__dirname, '..', '..', 'kcg-product-center', 'scripts', '_deps', 'node_modules');
const CryptoJS = require(path.join(deps, 'crypto-js'));

const BASE = process.env.KCG_API || 'http://localhost:30001';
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
  const text = await res.text();
  try {
    return JSON.parse(text);
  } catch {
    return { code: res.status, msg: text.slice(0, 300) };
  }
}

function today() {
  return new Date().toISOString().slice(0, 10);
}

function sample(i, salesOwner, salesOwnerName) {
  const n = String(i).padStart(2, '0');
  return {
    applyDate: today(),
    customerSource: 'self',
    bizRegion: 'west',
    salesOwner,
    salesOwnerName,
    legalName: `测试客户Legal-${n} LLC`,
    dbaName: `测试DBA Store ${n}`,
    federalTaxId: `12-34567${n}`,
    businessType: 'llc',
    ownershipType: 'private',
    regState: 'CA',
    foundDate: '2020-01-15',
    companyPhone: '626-555-010' + n.slice(-1),
    fax: '',
    companyEmail: `ap${n}@test-customer.example`,
    yearsInBusiness: 'y3_5',
    employeeCount: 'e11_50',
    leasedPremises: 1,
    monthlyRent: 3500,
    regStreet: `${100 + i} Main St`,
    regCity: 'Los Angeles',
    regStateAddr: 'CA',
    regZip: '90012',
    shipSameAsReg: 1,
    shipStreet: `${100 + i} Main St`,
    shipCity: 'Los Angeles',
    shipState: 'CA',
    shipZip: '90012',
    apName: `AP Contact ${n}`,
    apTitle: 'AP Manager',
    apPhone: '626-555-020' + n.slice(-1),
    apEmail: `ap${n}@test-customer.example`,
    invoiceRecvMethod: 'email',
    statementRecvMethod: 'email',
    bankName: 'Chase Bank',
    bankBranch: 'LA Downtown',
    bankContact: 'Bank Officer',
    bankPhone: '213-555-1000',
    accountType: 'checking',
    bankAccountNo: `ACCT${n}998877`,
    settleMethod: 'credit',
    applyCreditLimit: 25000,
    applyPaymentTerm: 'net30',
    estMonthlyPurchase: 8000,
    creditRemark: 'smoke test credit remark',
    taxExempt: 'yes',
    resaleCertNo: `RC-TEST-${n}`,
    taxEffectiveDate: '2024-01-01',
    taxExpireDate: '2027-12-31',
    authRepName: `Auth Rep ${n}`,
    authRepTitle: 'Owner',
    signDate: today(),
    needPersonalGuarantee: 0,
    customerStatus: 'pending',
    tableOwner: [
      { ownerType: 'owner', name: `Owner ${n}`, title: 'CEO', phone: '626-555-0300', email: `owner${n}@test.example`, address: 'LA' },
    ],
    tableTradeRef: [
      { companyName: `Trade Ref Co ${n}`, contactName: 'Buyer', phone: '626-555-0400', email: `ref${n}@test.example`, coopYears: 'y1_3' },
    ],
    tableStore: [
      {
        storeName: `测试门店 ${n}-A`,
        storePhone: '626-555-0500',
        shipContact: 'Receiver A',
        shipPhone: '626-555-0501',
        shipTime: 'Mon-Fri 9:00-17:00',
        shipRemark: 'front door',
        billToName: `测试客户Legal-${n} LLC`,
        billToAddress: `${100 + i} Main St, Los Angeles, CA 90012`,
        billToSameAsReg: 1,
        shipToName: `测试门店 ${n}-A`,
        shipToAddress: `${100 + i} Main St, Los Angeles, CA 90012`,
        shipToSameAsShip: 1,
      },
      {
        storeName: `测试门店 ${n}-B`,
        storePhone: '626-555-0600',
        shipContact: 'Receiver B',
        shipPhone: '626-555-0601',
        billToName: `测试客户Legal-${n} LLC`,
        billToAddress: `${100 + i} Main St, Los Angeles, CA 90012`,
        billToSameAsReg: 1,
        shipToName: `测试门店 ${n}-B`,
        shipToAddress: `${200 + i} Market St, Los Angeles, CA 90013`,
        shipToSameAsShip: 0,
      },
    ],
  };
}

(async () => {
  console.log('BASE', BASE);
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
  const userId = login.data?.userId || login.data?.id || '';
  const userName = login.data?.userName || login.data?.realName || 'admin';
  if (!token) {
    console.log(JSON.stringify(login).slice(0, 1200));
    process.exit(1);
  }
  console.log(' token ok, userId=', userId || '(empty, will use admin string)');

  const salesOwner = userId || 'admin';
  const salesOwnerName = userName;

  console.log('2) create 2 customers...');
  const createdIds = [];
  for (let i = 1; i <= 2; i++) {
    const payload = sample(i, salesOwner, salesOwnerName);
    const res = await api('POST', '/api/example/KcgCustomer', token, payload);
    console.log(` create#${i}`, res.code, res.msg);
    if (res.code !== 200) {
      console.log(JSON.stringify(res).slice(0, 800));
      process.exit(1);
    }
  }

  console.log('3) list...');
  const listRes = await api('POST', '/api/example/KcgCustomer/getList', token, {
    keyword: '测试客户Legal',
    currentPage: 1,
    pageSize: 20,
  });
  const rows = listRes.data?.list || [];
  console.log(' list code', listRes.code, 'count', rows.length);
  if (!rows.length) {
    console.log(JSON.stringify(listRes).slice(0, 800));
    process.exit(1);
  }
  rows.slice(0, 2).forEach((r) => {
    createdIds.push(r.id);
    console.log('  -', r.applyNo, r.legalName, r.customerStatus);
  });

  const editId = createdIds[0];
  console.log('4) getInfo', editId);
  const infoRes = await api('GET', `/api/example/KcgCustomer/${editId}`, token);
  console.log(' info', infoRes.code, 'stores', (infoRes.data?.tableStore || []).length, 'owners', (infoRes.data?.tableOwner || []).length);
  if (infoRes.code !== 200 || !infoRes.data) {
    console.log(JSON.stringify(infoRes).slice(0, 800));
    process.exit(1);
  }

  console.log('5) update...');
  const upd = {
    ...infoRes.data,
    dbaName: (infoRes.data.dbaName || '') + ' (已编辑)',
    customerStatus: 'approved',
    applyCreditLimit: 30000,
    tableOwner: infoRes.data.tableOwner || [],
    tableTradeRef: infoRes.data.tableTradeRef || [],
    tableStore: infoRes.data.tableStore || [],
  };
  const updRes = await api('PUT', `/api/example/KcgCustomer/${editId}`, token, upd);
  console.log(' update', updRes.code, updRes.msg);
  if (updRes.code !== 200) {
    console.log(JSON.stringify(updRes).slice(0, 800));
    process.exit(1);
  }

  const after = await api('GET', `/api/example/KcgCustomer/${editId}`, token);
  console.log(' after edit dba=', after.data?.dbaName, 'status=', after.data?.customerStatus);
  console.log(' store codes=', (after.data?.tableStore || []).map((s) => s.storeCode || '(empty)').join(', '));
  console.log('SMOKE OK');
})().catch((e) => {
  console.error(e);
  process.exit(1);
});
