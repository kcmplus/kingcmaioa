function numberOrZero(value: unknown): number {
  const valueAsNumber = Number(value);
  return Number.isFinite(valueAsNumber) ? valueAsNumber : 0;
}

function rowsOrEmpty(value: unknown): Recordable[] {
  return Array.isArray(value) ? value.filter((row) => row && typeof row === 'object') : [];
}

/**
 * Normalize API transport numbers and pagination only. Product, store, and
 * salesperson names are business data and intentionally remain unchanged.
 */
export function normalizeSalesFlowResponse(raw: any) {
  const response = raw?.data ?? raw ?? {};
  const summary = response.summary ?? {};
  const pagination = response.pagination ?? {};
  const numberFields = ['productCount', 'storeCount', 'orderCount', 'lineCount'];
  const normalizedSummary = Object.fromEntries(
    numberFields.map((field) => [field, numberOrZero(summary[field])]),
  );

  const normalizeRows = (rows: unknown, fields: string[]) =>
    rowsOrEmpty(rows).map((row) => ({
      ...row,
      ...Object.fromEntries(fields.map((field) => [field, numberOrZero(row[field])])),
    }));

  return {
    start: response.start,
    end: response.end,
    summary: normalizedSummary,
    currencies: normalizeRows(response.currencies, ['salesAmount', 'invoiceAmount', 'pendingInvoiceAmount']),
    units: normalizeRows(response.units, ['shippedQty', 'returnedQty', 'netSoldQty']),
    products: normalizeRows(response.products, ['shippedQty', 'netSoldQty']),
    sellers: normalizeRows(response.sellers, ['orderCount']),
    stores: normalizeRows(response.stores, ['orderCount']),
    list: normalizeRows(response.list, [
      'shippedQty',
      'signedQty',
      'returnedQty',
      'netSoldQty',
      'invoicedQty',
      'invoiceAmount',
      'salesAmount',
      'pendingInvoiceAmount',
    ]),
    pagination: {
      currentPage: numberOrZero(pagination.currentPage) || 1,
      pageSize: numberOrZero(pagination.pageSize) || 20,
      total: numberOrZero(pagination.total),
    },
  };
}
