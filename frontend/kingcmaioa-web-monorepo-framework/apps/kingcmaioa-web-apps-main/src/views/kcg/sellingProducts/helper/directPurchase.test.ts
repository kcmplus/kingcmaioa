import { describe, expect, it } from 'vitest';

import { canCreateDirectPurchase } from './directPurchase';

describe('canCreateDirectPurchase', () => {
  it('allows only a non-empty selection with one known default supplier', () => {
    expect(canCreateDirectPurchase([])).toBe(false);
    expect(canCreateDirectPurchase([{ supplierId: 'supplier-a' }])).toBe(true);
    expect(canCreateDirectPurchase([{ supplierId: 'supplier-a' }, { supplierId: 'supplier-a' }])).toBe(true);
    expect(canCreateDirectPurchase([{ supplierId: 'supplier-a' }, { supplierId: 'supplier-b' }])).toBe(false);
    expect(canCreateDirectPurchase([{ supplierId: '' }])).toBe(false);
  });
});
