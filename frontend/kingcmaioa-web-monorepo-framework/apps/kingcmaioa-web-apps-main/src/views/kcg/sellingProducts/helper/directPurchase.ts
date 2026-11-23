type SupplierSelection = {
  supplierId?: null | string;
};

export function canCreateDirectPurchase(items: SupplierSelection[]) {
  // Supplier selection happens in the confirmation step, so an unset or mixed
  // product default must not prevent the user from starting a direct purchase.
  return items.length > 0;
}

export function commonDefaultSupplierId(items: SupplierSelection[]) {
  if (!items.length) return undefined;
  const defaults = items.map((item) => String(item.supplierId || '').trim());
  if (defaults.some((supplierId) => !supplierId)) return undefined;
  const uniqueDefaults = new Set(defaults);
  return uniqueDefaults.size === 1 ? defaults[0] : undefined;
}
