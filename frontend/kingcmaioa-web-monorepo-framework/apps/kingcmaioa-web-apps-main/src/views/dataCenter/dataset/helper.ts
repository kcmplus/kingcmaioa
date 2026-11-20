import { globalSysField } from '#/utils/constants/organize';

const dataTypeOptions = [
  { fullName: '字符串', id: 'varchar' },
  { fullName: '整型', id: 'int' },
  { fullName: '日期时间', id: 'datetime' },
  { fullName: '浮点', id: 'decimal' },
  { fullName: '对象', id: 'object' },
  { fullName: '数组', id: 'list' },
];
const methodOptions = [
  { fullName: 'GET', id: 1 },
  { fullName: 'POST', id: 2 },
];
const tabList = [
  { title: 'Header', key: 0 },
  { title: 'Query', key: 1 },
  { title: 'Body', key: 2 },
];
const bodyTypeOptions = [
  { fullName: 'none', id: 0 },
  { fullName: 'form-data', id: 1 },
  { fullName: 'x-www-form-urlencoded', id: 2 },
  { fullName: 'json', id: 3 },
  { fullName: 'xml', id: 4 },
];
const jsonBodyExample = `{
  /*1.字符串: 用 "" 包裹, 如 "name": "Alice" */
   "key1": "value1",

  /*2.数字: 直接写, 如 "age": 20 */
  "key2": 123,

  /*3.布尔值true/false */
  "key3": true,

  /*4.对象: 嵌套结构, 如 "address": { "city": "Beijing" } */
  "key4": { "nested": "object" },

  /*5.数组: 有序列表, 如 "tags": ["api", "json"] */
 "key5": ["array", "of", "values"],

  /*6.null空值 */
  "key6": null
}`;
const defaultDataJsJson = '(data) => {\r\n    // 处理数据逻辑\r\n\r\n    // 返回所需的数据\r\n    return data\r\n}';
const defaultDataExceptionJson = '(data) => {\r\n    // 返回true表示接口验证成功！\r\n\r\n    // 返回false表示接口验证失败！\r\n    return true\r\n}';
const defaultJson = {
  staticData: '',
  sqlData: {
    dbLinkId: '0',
    sql: '',
    sqlType: 1,
    configSql: [],
  },
  apiData: {
    method: 1,
    url: '',
    header: [],
    query: [],
    body: '',
    bodyType: 0,
  },
};
const defaultFieldJson = {
  dataKey: '',
  totalKey: '',
  fields: [],
  formatFields: [],
};
const sysVariableList = [{ id: '@lotSnowID', fullName: '批量生成不同雪花ID' }, { id: '@snowFlakeID', fullName: '系统生成雪花ID' }, ...globalSysField];
const dataEchoSysVariableList = [
  { id: '@showKey', fullName: '回显字段查询key' },
  { id: '@showValue', fullName: '回显字段值' },
];

// 校验数据集api操作的基本信息必填
function handleValidateApiInfo(apiData) {
  const headerList = apiData.header || [];
  const queryList = apiData.query || [];
  for (const element of headerList) {
    if (!element.field) throw new Error('参数名称不能为空');
  }
  for (const element of queryList) {
    if (!element.field) throw new Error('参数名称不能为空');
  }
  if ((apiData.bodyType === 1 || apiData.bodyType === 2) && Array.isArray(apiData.body) && apiData.body?.length) {
    for (let i = 0; i < apiData.body.length; i++) {
      if (!apiData.body[i].field) throw new Error('参数名称不能为空');
    }
  }
}

export {
  bodyTypeOptions,
  dataEchoSysVariableList,
  dataTypeOptions,
  defaultDataExceptionJson,
  defaultDataJsJson,
  defaultFieldJson,
  defaultJson,
  handleValidateApiInfo,
  jsonBodyExample,
  methodOptions,
  sysVariableList,
  tabList,
};
