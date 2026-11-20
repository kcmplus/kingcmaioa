-- ============================================================
-- 门店管理演示数据（可重复执行：先清演示 ID）
-- ============================================================

DELETE FROM mt_kcg_sm_credit_ref WHERE f_foreign_id IN ('smc-credit-001','smc-credit-002');
DELETE FROM mt_kcg_sm_credit WHERE f_id IN ('smc-credit-001','smc-credit-002');
DELETE FROM mt_kcg_sm_onboard WHERE f_id IN ('smc-onb-001','smc-onb-002','smc-onb-003');
DELETE FROM mt_kcg_sm_store_photo WHERE storeId IN ('smc-store-001','smc-store-002','smc-store-003','smc-store-004');
DELETE FROM mt_kcg_sm_store WHERE f_id IN ('smc-store-001','smc-store-002','smc-store-003','smc-store-004');
DELETE FROM mt_kcg_sm_company WHERE f_id IN ('smc-co-001','smc-co-002','smc-co-003','smc-co-004');

INSERT INTO mt_kcg_sm_company (
  f_id, accountNo, companyName, legalName, dbaName, companyType, ein,
  regAddress, billAddress, billSameAsReg, apName, apEmail,
  accountStatus, creditStatus, tradeMethod, creditLimit, paymentTerm,
  f_tenant_id, f_creator_time, f_creator_user_id
) VALUES
('smc-co-001','CUS-10028','Sunrise Trading Inc.','Sunrise Trading Inc.','Sunrise Market','Corporation','12-3456789',
 '100 Commerce Ave, Arcadia, CA 91007','100 Commerce Ave, Arcadia, CA 91007',1,'Linda Chen','ap@sunrise.example',
 'opened','none','prepaid',NULL,NULL,'0',NOW(),'349057407209541'),
('smc-co-002','CUS-10027','Golden Plaza LLC','Golden Plaza LLC','Golden Plaza','LLC','98-7654321',
 '200 Plaza Rd, Rowland Heights, CA 91748','200 Plaza Rd, Rowland Heights, CA 91748',1,'Amy Wang','ap@golden.example',
 'auditing','none','cannot_order',NULL,NULL,'0',NOW(),'349057407209541'),
('smc-co-003','CUS-10026','Pacific Fresh Foods','Pacific Fresh Foods Inc.','Pacific Fresh','Corporation','45-1122334',
 '88 Harbor Blvd, San Pedro, CA 90731','88 Harbor Blvd, San Pedro, CA 90731',1,'Mike Lee','ap@pacific.example',
 'profile','none','cannot_order',NULL,NULL,'0',NOW(),'349057407209541'),
('smc-co-004','CUS-10025','Evergreen Retail Group','Evergreen Retail Group','Evergreen','Corporation','55-9988776',
 '12 Oak St, Irvine, CA 92618','12 Oak St, Irvine, CA 92618',1,'Sara Kim','ap@evergreen.example',
 'opened','approved','credit',30000.00,'Net 30','0',NOW(),'349057407209541');

INSERT INTO mt_kcg_sm_store (
  f_id, storeNo, companyId, storeName, storeType, country, state, city, address, storePhone,
  bizStatus, contactName, contactPhone, contactEmail, photoCount,
  accountStatus, creditStatus, tradeMethod, creditLimit, paymentTerm,
  f_tenant_id, f_creator_time, f_creator_user_id
) VALUES
('smc-store-001','STR-00128','smc-co-001','Sunrise Market - Arcadia','超市','美国','CA','Arcadia','175 W Duarte Rd, Arcadia, CA 91007','+1 (626) 555-1234',
 'operating','Linda Chen','+1 (626) 555-1234','linda@sunrisemarket.com',3,
 'opened','none','prepaid',NULL,NULL,'0',NOW(),'349057407209541'),
('smc-store-002','STR-00127','smc-co-001','Sunrise Market - Temple City','超市','美国','CA','Temple City','9200 Las Tunas Dr, Temple City, CA 91780','+1 (626) 555-2234',
 'operating','Linda Chen','+1 (626) 555-2234','linda@sunrisemarket.com',2,
 'opened','none','prepaid',NULL,NULL,'0',NOW(),'349057407209541'),
('smc-store-003','STR-00126','smc-co-002','Golden Plaza Market','超市','美国','CA','Rowland Heights','18414 Colima Rd, Rowland Heights, CA 91748','+1 (626) 555-3344',
 'operating','Amy Wang','+1 (626) 555-3344','amy@golden.example',1,
 'auditing','none','cannot_order',NULL,NULL,'0',NOW(),'349057407209541'),
('smc-store-004','STR-00125','smc-co-003','Pacific Fresh - San Pedro','超市','美国','CA','San Pedro','88 Harbor Blvd, San Pedro, CA 90731','+1 (310) 555-4455',
 'operating','Mike Lee','+1 (310) 555-4455','mike@pacific.example',0,
 'profile','none','cannot_order',NULL,NULL,'0',NOW(),'349057407209541');

INSERT INTO mt_kcg_sm_store_photo (f_id, storeId, photoType, fileUrl, fileName, f_sort_code, f_creator_time) VALUES
('smc-photo-001','smc-store-001','storefront','https://via.placeholder.com/400x240/E8E0FF/6B5CE7?text=Storefront','storefront.jpg',1,NOW()),
('smc-photo-002','smc-store-001','exterior','https://via.placeholder.com/400x240/DFF5E8/2E8B57?text=Exterior','exterior.jpg',2,NOW()),
('smc-photo-003','smc-store-001','display','https://via.placeholder.com/400x240/F5F0FF/8B7CF6?text=Display','display.jpg',3,NOW()),
('smc-photo-004','smc-store-002','storefront','https://via.placeholder.com/400x240/E8E0FF/6B5CE7?text=Storefront','storefront2.jpg',1,NOW()),
('smc-photo-005','smc-store-002','exterior','https://via.placeholder.com/400x240/DFF5E8/2E8B57?text=Exterior','exterior2.jpg',2,NOW()),
('smc-photo-006','smc-store-003','storefront','https://via.placeholder.com/400x240/E8E0FF/6B5CE7?text=Storefront','storefront3.jpg',1,NOW());

INSERT INTO mt_kcg_sm_onboard (
  f_id, applyNo, storeId, companyId, status,
  legalName, dbaName, companyType, ein, regAddress, billAddress, billSameAsReg,
  shipAddress, shipSameAsStore, apName, apEmail,
  attCompanyCert, attEinCert, applicant, applicantId, applyTime,
  f_tenant_id, f_creator_time, f_creator_user_id
) VALUES
('smc-onb-001','ONB-202610-0025','smc-store-001','smc-co-001','approved',
 'Sunrise Trading Inc.','Sunrise Market','Corporation','12-3456789',
 '100 Commerce Ave, Arcadia, CA 91007','100 Commerce Ave, Arcadia, CA 91007',1,
 '175 W Duarte Rd, Arcadia, CA 91007',1,'Linda Chen','ap@sunrise.example',
 '[{"name":"Certificate.pdf"}]','[{"name":"EIN.pdf"}]','Linda Chen','349057407209541',DATE_SUB(NOW(), INTERVAL 10 DAY),
 '0',DATE_SUB(NOW(), INTERVAL 10 DAY),'349057407209541'),
('smc-onb-002','ONB-202610-0026','smc-store-003','smc-co-002','pending',
 'Golden Plaza LLC','Golden Plaza','LLC','98-7654321',
 '200 Plaza Rd, Rowland Heights, CA 91748','200 Plaza Rd, Rowland Heights, CA 91748',1,
 '18414 Colima Rd, Rowland Heights, CA 91748',1,'Amy Wang','ap@golden.example',
 '[{"name":"Certificate.pdf"}]','[{"name":"EIN.pdf"}]','Amy Wang','349057407209541',DATE_SUB(NOW(), INTERVAL 2 DAY),
 '0',DATE_SUB(NOW(), INTERVAL 2 DAY),'349057407209541'),
('smc-onb-003','ONB-202610-0027','smc-store-002','smc-co-001','approved',
 'Sunrise Trading Inc.','Sunrise Market','Corporation','12-3456789',
 '100 Commerce Ave, Arcadia, CA 91007','100 Commerce Ave, Arcadia, CA 91007',1,
 '9200 Las Tunas Dr, Temple City, CA 91780',1,'Linda Chen','ap@sunrise.example',
 '[{"name":"Certificate.pdf"}]','[{"name":"EIN.pdf"}]','Linda Chen','349057407209541',DATE_SUB(NOW(), INTERVAL 8 DAY),
 '0',DATE_SUB(NOW(), INTERVAL 8 DAY),'349057407209541');

UPDATE mt_kcg_sm_onboard SET
  auditOpinion='资料齐全，审核通过，可预付款下单',
  auditUser='财务审核员', auditUserId='349057407209541', auditTime=DATE_SUB(NOW(), INTERVAL 9 DAY)
WHERE f_id='smc-onb-001';
UPDATE mt_kcg_sm_onboard SET
  auditOpinion='资料齐全，审核通过，可预付款下单',
  auditUser='财务审核员', auditUserId='349057407209541', auditTime=DATE_SUB(NOW(), INTERVAL 7 DAY)
WHERE f_id='smc-onb-003';

INSERT INTO mt_kcg_sm_credit (
  f_id, applyNo, storeId, companyId, status,
  applyLimit, applyTerm, estMonthly, reason,
  attCreditForm, bankInfo, signedAuth,
  applicant, applicantId, applyTime,
  f_tenant_id, f_creator_time, f_creator_user_id
) VALUES
('smc-credit-001','CR-202610-0019','smc-store-001','smc-co-001','pending',
 50000.00,'Net 30',15000.00,'计划稳定补货，申请月结',
 '[{"name":"CreditApplication.pdf"}]','可后补',1,
 'Linda Chen','349057407209541',DATE_SUB(NOW(), INTERVAL 1 DAY),
 '0',DATE_SUB(NOW(), INTERVAL 1 DAY),'349057407209541'),
('smc-credit-002','CR-202610-0018','smc-store-004','smc-co-004','approved',
 40000.00,'Net 30',12000.00,'长期合作申请授信',
 '[{"name":"CreditApplication.pdf"}]','可后补',1,
 'Sara Kim','349057407209541',DATE_SUB(NOW(), INTERVAL 20 DAY),
 '0',DATE_SUB(NOW(), INTERVAL 20 DAY),'349057407209541');

UPDATE mt_kcg_sm_credit SET
  approvedLimit=30000.00, approvedTerm='Net 30',
  effectiveDate='2026-10-20', expireDate='2027-10-19',
  auditOpinion='同意有限授信，超额需预付款',
  overLimitHandle='限制提交账期订单',
  auditUser='财务审核员', auditUserId='349057407209541', auditTime=DATE_SUB(NOW(), INTERVAL 15 DAY)
WHERE f_id='smc-credit-002';

INSERT INTO mt_kcg_sm_credit_ref (f_id, f_foreign_id, companyName, contactName, phone, email, coopYears, f_sort_code) VALUES
('smc-cref-001','smc-credit-001','Pacific Wholesale','Mike Lee','+1 (626) 555-3301','mike@pacific.example','3年',1),
('smc-cref-002','smc-credit-001','West Coast Distributors','Jenny Park','+1 (213) 555-8802','jenny@westcoast.example','2年',2),
('smc-cref-003','smc-credit-002','Metro Supply Co','Tom Chen','+1 (949) 555-1100','tom@metro.example','5年',1);

-- 客户档案关联（详见 seed_link_customer_demo.sql，可单独执行）
-- Sunrise 公司 smc-co-001 ↔ 客户档案 smc-cust-001 ↔ 门店 smc-store-001/002
