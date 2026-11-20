/** 商品中心字典 / 选项（与低代码字典编码对齐，前端可先本地兜底） */
export const PRODUCT_TYPE_OPTIONS = [
  { label: '标准商品', value: 'standard' },
  { label: '组合商品', value: 'combo' },
  { label: '服务商品', value: 'service' },
  { label: '称重商品', value: 'weigh' },
];

export const MATERIAL_TYPE_OPTIONS = [
  { label: '成品', value: 'finished' },
  { label: '半成品', value: 'semi' },
  { label: '原材料', value: 'raw' },
  { label: '包材', value: 'pack' },
];

export const BRAND_OPTIONS = [
  { label: 'KCG美味厨房', value: 'kcg' },
  { label: '三只松鼠', value: 'sanzhisongshu' },
  { label: '伊利', value: 'yili' },
  { label: '农夫山泉', value: 'nongfu' },
  { label: '乐事', value: 'lays' },
  { label: '康师傅', value: 'kangshifu' },
];

export const CATEGORY1_OPTIONS = [
  { label: '方便食品', value: 'instant' },
  { label: '休闲食品', value: 'snack' },
  { label: '乳制品', value: 'dairy' },
  { label: '饮料', value: 'beverage' },
];

export const SALE_STATUS_OPTIONS = [
  { label: '待上架', value: 'pending', color: 'warning' },
  { label: '在售', value: 'onsale', color: 'success' },
  { label: '暂停销售', value: 'paused', color: 'default' },
  { label: '已停用', value: 'disabled', color: 'error' },
];

export const CURRENCY_OPTIONS = [
  { label: 'CNY 人民币', value: 'CNY' },
  { label: 'USD 美元', value: 'USD' },
  { label: 'HKD 港币', value: 'HKD' },
];

export const VIRTUAL_CATEGORY_OPTIONS = [
  { label: '爆品专区', value: 'hot' },
  { label: '新品推荐', value: 'new' },
  { label: '高毛利', value: 'margin' },
  { label: '季节限定', value: 'season' },
];

export const TAG_OPTIONS = [
  { label: '新品', value: '新品' },
  { label: '高毛利', value: '高毛利' },
  { label: '适合送礼', value: '适合送礼' },
  { label: '爆款', value: '爆款' },
];

export function labelOf(options: { label: string; value: string }[], value?: string) {
  return options.find((o) => o.value === value)?.label || value || '-';
}

export function parseImages(raw: any): any[] {
  if (!raw) return [];
  if (Array.isArray(raw)) return raw;
  if (typeof raw === 'string') {
    try {
      const parsed = JSON.parse(raw);
      return Array.isArray(parsed) ? parsed : [];
    } catch {
      return [];
    }
  }
  return [];
}

export function firstImageUrl(raw: any): string {
  const list = parseImages(raw);
  const first = list[0];
  if (!first) return '';
  return first.url || first.thumbUrl || first.response?.url || '';
}
