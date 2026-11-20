-- ============================================================
-- 演示：客户公司 <-> 客户档案 <-> 门店 关联（可重复执行）
-- ============================================================

DELETE FROM mt_kcg_customer_store WHERE f_foreign_id = 'smc-cust-001';
DELETE FROM mt_kcg_customer_owner WHERE f_foreign_id = 'smc-cust-001';
DELETE FROM mt_kcg_customer_trade_ref WHERE f_foreign_id = 'smc-cust-001';
DELETE FROM mt_kcg_customer WHERE f_id = 'smc-cust-001';

UPDATE mt_kcg_sm_company SET customerId = NULL WHERE f_id IN ('smc-co-001','smc-co-002','smc-co-003','smc-co-004');
UPDATE mt_kcg_sm_store SET customerId = NULL WHERE f_id IN ('smc-store-001','smc-store-002','smc-store-003','smc-store-004');

INSERT INTO mt_kcg_customer (
  f_id, applyNo, smCompanyId, applyDate, customerSource, bizRegion,
  salesOwner, salesOwnerName, legalName, dbaName, federalTaxId,
  businessType, ownershipType, regState, foundDate,
  companyPhone, companyEmail, yearsInBusiness, employeeCount,
  leasedPremises, regStreet, regCity, regStateAddr, regZip,
  shipSameAsReg, apName, apPhone, apEmail,
  bankName, bankBranch, bankContact, bankPhone, bankAccountNo,
  settleMethod, applyCreditLimit, applyPaymentTerm, estMonthlyPurchase,
  taxExempt, resaleCertNo, taxEffectiveDate, taxExpireDate, signDate,
  customerStatus, disabledMark, f_tenant_id, f_creator_time, f_creator_user_id
) VALUES (
  'smc-cust-001', 'CUS202610070001', 'smc-co-001', CURDATE(), '展会', '西区',
  '349057407209541', '演示销售', 'Sunrise Trading Inc.', 'Sunrise Market', '12-3456789',
  'Corporation', 'Private', 'CA', '2018-05-01',
  '+1 (626) 555-1000', 'info@sunrise.example', '5-10年', '11-50',
  0, '100 Commerce Ave', 'Arcadia', 'CA', '91007',
  1, 'Linda Chen', '+1 (626) 555-1001', 'ap@sunrise.example',
  'Bank of America', 'Arcadia Branch', 'Teller', '+1 (626) 555-2000', '****1234',
  'Credit', 50000.00, 'Net 30', 15000.00,
  'No', 'RC-SUN-001', '2025-01-01', '2027-12-31', CURDATE(),
  'pending', 0, '0', NOW(), '349057407209541'
);

INSERT INTO mt_kcg_customer_store (
  f_id, f_foreign_id, smStoreId, storeName, storeCode, storePhone,
  shipContact, shipPhone, billToName, billToAddress, billToSameAsReg,
  shipToName, shipToAddress, shipToSameAsShip, f_sort_code, f_tenant_id
) VALUES
('smc-cstore-001', 'smc-cust-001', 'smc-store-001', 'Sunrise Market - Arcadia', 'STR-00128', '+1 (626) 555-1234',
 'Linda Chen', '+1 (626) 555-1234', 'Sunrise Trading Inc.', '100 Commerce Ave, Arcadia, CA 91007', 1,
 'Sunrise Market - Arcadia', '175 W Duarte Rd, Arcadia, CA 91007', 0, 1, '0'),
('smc-cstore-002', 'smc-cust-001', 'smc-store-002', 'Sunrise Market - Temple City', 'STR-00127', '+1 (626) 555-2234',
 'Linda Chen', '+1 (626) 555-2234', 'Sunrise Trading Inc.', '100 Commerce Ave, Arcadia, CA 91007', 1,
 'Sunrise Market - Temple City', '9200 Las Tunas Dr, Temple City, CA 91780', 0, 2, '0');

UPDATE mt_kcg_sm_company SET customerId = 'smc-cust-001' WHERE f_id = 'smc-co-001';
UPDATE mt_kcg_sm_store SET customerId = 'smc-cust-001' WHERE f_id IN ('smc-store-001', 'smc-store-002');
