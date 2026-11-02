export type RangePreset = 'today' | '7d' | '30d' | 'month' | 'quarter' | 'custom';
export type PortalView = 'all' | 'purchase' | 'warehouse' | 'sales';

export type KpiItem = {
  key: string;
  label: string;
  value: number | string;
  stage?: string;
  path?: string;
  tip?: string;
};

export type TodoItem = {
  id: string;
  title: string;
  tag: string;
  path?: string;
  count?: number;
};

export type RecentDoc = {
  id: string;
  billNo: string;
  title: string;
  status: string;
  type?: string;
  path?: string;
  creatorTime?: string;
};

export type HotProduct = {
  id: string;
  name?: string;
  skuCode?: string;
  salePrice?: number;
  purchasePrice?: number;
  image?: string;
  path?: string;
};

export type PortalOverview = {
  start?: number;
  end?: number;
  view?: string;
  kpis: KpiItem[];
  todoBar: { labels: string[]; values: number[] };
  statusPie: { name: string; value: number }[];
  trend: { dates: string[]; purchase: number[]; inbound: number[]; sales: number[] };
  hotProducts: HotProduct[];
  todos: TodoItem[];
  recentDocs: RecentDoc[];
};
