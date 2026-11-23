package com.kingcmaioa.service.impl;

import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.kingcmaioa.entity.KcgArPaymentEntity;
import com.kingcmaioa.entity.KcgCreditMemoEntity;
import com.kingcmaioa.entity.KcgCreditMemoLineEntity;
import com.kingcmaioa.entity.KcgCustStatementEntity;
import com.kingcmaioa.entity.KcgCustStatementLineEntity;
import com.kingcmaioa.entity.KcgCustomerEntity;
import com.kingcmaioa.entity.KcgProductEntity;
import com.kingcmaioa.entity.KcgSalesInvoiceEntity;
import com.kingcmaioa.entity.KcgSalesInvoiceLineEntity;
import com.kingcmaioa.entity.KcgSmCompanyEntity;
import com.kingcmaioa.entity.KcgSmStoreEntity;
import com.kingcmaioa.entity.KcgStoreDeliveryEntity;
import com.kingcmaioa.entity.KcgStoreOutEntity;
import com.kingcmaioa.entity.KcgStoreOutLineEntity;
import com.kingcmaioa.entity.KcgStoreReturnEntity;
import com.kingcmaioa.entity.KcgStoreReturnLineEntity;
import com.kingcmaioa.entity.KcgStoreSoEntity;
import com.kingcmaioa.mapper.KcgArPaymentMapper;
import com.kingcmaioa.mapper.KcgCreditMemoLineMapper;
import com.kingcmaioa.mapper.KcgCreditMemoMapper;
import com.kingcmaioa.mapper.KcgCustStatementLineMapper;
import com.kingcmaioa.mapper.KcgCustStatementMapper;
import com.kingcmaioa.mapper.KcgCustomerMapper;
import com.kingcmaioa.mapper.KcgDocNoSeqMapper;
import com.kingcmaioa.mapper.KcgProductMapper;
import com.kingcmaioa.mapper.KcgSalesInvoiceLineMapper;
import com.kingcmaioa.mapper.KcgSalesInvoiceMapper;
import com.kingcmaioa.mapper.KcgSmCompanyMapper;
import com.kingcmaioa.mapper.KcgSmStoreMapper;
import com.kingcmaioa.mapper.KcgStoreDeliveryMapper;
import com.kingcmaioa.mapper.KcgStoreOutLineMapper;
import com.kingcmaioa.mapper.KcgStoreReturnLineMapper;
import com.kingcmaioa.mapper.KcgStoreSoMapper;
import com.kingcmaioa.model.kcgfinance.KcgFinancePagination;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.permission.service.UserService;
import com.kingcmaioa.service.KcgFinanceService;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Slf4j
@Service
@RequiredArgsConstructor
public class KcgFinanceServiceImpl implements KcgFinanceService {

    private static final Pattern NET_DAYS = Pattern.compile("(?i)net\\s*(\\d+)");

    private final KcgSalesInvoiceMapper invoiceMapper;
    private final KcgSalesInvoiceLineMapper invoiceLineMapper;
    private final KcgCreditMemoMapper cmMapper;
    private final KcgCreditMemoLineMapper cmLineMapper;
    private final KcgArPaymentMapper paymentMapper;
    private final KcgCustStatementMapper statementMapper;
    private final KcgCustStatementLineMapper statementLineMapper;
    private final KcgStoreOutLineMapper outLineMapper;
    private final KcgStoreReturnLineMapper returnLineMapper;
    private final KcgStoreSoMapper soMapper;
    private final KcgStoreDeliveryMapper deliveryMapper;
    private final KcgSmCompanyMapper companyMapper;
    private final KcgSmStoreMapper storeMapper;
    private final KcgCustomerMapper customerMapper;
    private final KcgProductMapper productMapper;
    private final KcgDocNoSeqMapper docNoSeqMapper;
    private final UserService userService;

    @Override
    @DSTransactional
    public KcgSalesInvoiceEntity createInvoiceFromOutbound(KcgStoreOutEntity out, String deliveryId, String deliveryNo) {
        if (out == null || StringUtil.isEmpty(out.getId())) {
            throw new IllegalArgumentException("出库单无效");
        }
        QueryWrapper<KcgSalesInvoiceEntity> existQw = new QueryWrapper<>();
        existQw.eq("outId", out.getId()).last("LIMIT 1");
        KcgSalesInvoiceEntity exist = invoiceMapper.selectOne(existQw);
        if (exist != null) {
            return exist;
        }
        Date now = new Date();
        String userId = UserProvider.getLoginUserId();
        KcgStoreSoEntity so = StringUtil.isNotEmpty(out.getSoId()) ? soMapper.selectById(out.getSoId()) : null;
        // 发票业务日期优先跟随门店订单下单日期
        Date bizDate = so != null && so.getCreatorTime() != null ? so.getCreatorTime() : now;
        KcgSalesInvoiceEntity inv = new KcgSalesInvoiceEntity();
        inv.setId(RandomUtil.uuId());
        inv.setInvoiceNo(nextNo("INV-", invoiceMapper.findMaxInvoiceNoByPrefix(
                "INV-" + new SimpleDateFormat("yyyyMM").format(now))));
        inv.setInvoiceDate(bizDate);
        inv.setSoId(out.getSoId());
        inv.setSoNo(out.getSoNo());
        inv.setDeliveryId(deliveryId);
        inv.setDeliveryNo(deliveryNo);
        inv.setOutId(out.getId());
        inv.setOutNo(out.getOutNo());
        inv.setCompanyId(out.getCompanyId());
        inv.setCompanyName(out.getCompanyName());
        inv.setStoreId(out.getStoreId());
        inv.setStoreName(out.getStoreName());
        inv.setCurrency("USD");
        inv.setTemplateCode("KCG-01");
        inv.setPaymentStatus("open");
        inv.setCreatorTime(bizDate);
        inv.setCreatorUserId(userId);
        inv.setLastModifyTime(now);
        inv.setLastModifyUserId(userId);

        if (so != null) {
            inv.setTradeMethod(so.getTradeMethod());
            inv.setPaymentTerm(so.getPaymentTerm());
            inv.setDueDate(calcDueDate(bizDate, so.getPaymentTerm()));
            if ("credit".equals(so.getTradeMethod()) && inv.getDueDate() != null && inv.getDueDate().after(bizDate)) {
                inv.setPaymentStatus("not_due");
            }
        }

        QueryWrapper<KcgStoreOutLineEntity> lqw = new QueryWrapper<>();
        lqw.eq("outId", out.getId()).orderByAsc("f_creator_time");
        List<KcgStoreOutLineEntity> outLines = outLineMapper.selectList(lqw);
        BigDecimal total = BigDecimal.ZERO;
        int seq = 0;
        for (KcgStoreOutLineEntity ol : outLines) {
            if (ol == null) {
                continue;
            }
            BigDecimal qty = nz(ol.getShipQty());
            if (qty.compareTo(BigDecimal.ZERO) <= 0) {
                continue;
            }
            BigDecimal amount = qty.multiply(nz(ol.getUnitPrice())).setScale(2, RoundingMode.HALF_UP);
            total = total.add(amount);
            KcgSalesInvoiceLineEntity line = new KcgSalesInvoiceLineEntity();
            line.setId(RandomUtil.uuId());
            line.setInvoiceId(inv.getId());
            line.setInvoiceNo(inv.getInvoiceNo());
            line.setProductId(ol.getProductId());
            line.setSkuCode(ol.getSkuCode());
            line.setProductName(ol.getProductName());
            line.setQty(qty);
            line.setBaseUnit(ol.getBaseUnit());
            line.setUnitPrice(nz(ol.getUnitPrice()));
            line.setAmount(amount);
            line.setTaxRemark("按交易规则");
            line.setCreatorTime(now);
            invoiceLineMapper.insert(line);
            seq++;
        }
        if (seq == 0) {
            throw new IllegalArgumentException("出库明细为空，无法开票");
        }
        inv.setTotalAmount(total);
        invoiceMapper.insert(inv);
        return inv;
    }

    @Override
    @DSTransactional
    public KcgCreditMemoEntity createCreditMemoFromReturn(KcgStoreReturnEntity rtn) {
        if (rtn == null || StringUtil.isEmpty(rtn.getId())) {
            throw new IllegalArgumentException("退货单无效");
        }
        QueryWrapper<KcgCreditMemoEntity> existQw = new QueryWrapper<>();
        existQw.eq("sourceId", rtn.getId()).eq("sourceType", "return").last("LIMIT 1");
        KcgCreditMemoEntity exist = cmMapper.selectOne(existQw);
        if (exist != null) {
            return exist;
        }
        Date now = new Date();
        String userId = UserProvider.getLoginUserId();
        KcgCreditMemoEntity cm = new KcgCreditMemoEntity();
        cm.setId(RandomUtil.uuId());
        cm.setCmNo(nextNo("CM-", cmMapper.findMaxCmNoByPrefix(
                "CM-" + new SimpleDateFormat("yyyyMM").format(now))));
        cm.setCompanyId(rtn.getCompanyId());
        cm.setCompanyName(rtn.getCompanyName());
        cm.setStoreId(rtn.getStoreId());
        cm.setStoreName(rtn.getStoreName());
        cm.setSourceType("return");
        cm.setSourceId(rtn.getId());
        cm.setSourceNo(rtn.getRtnNo());
        cm.setInvoiceId(rtn.getInvoiceId());
        cm.setInvoiceNo(rtn.getInvoiceNo());
        cm.setCurrency("USD");
        cm.setStatus("confirmed");
        cm.setAccountingHandle("抵扣下期货款");
        cm.setConfirmTime(now);
        cm.setTemplateCode("KCG-05");
        cm.setCreatorTime(now);
        cm.setCreatorUserId(userId);
        cm.setLastModifyTime(now);
        cm.setLastModifyUserId(userId);

        QueryWrapper<KcgStoreReturnLineEntity> lqw = new QueryWrapper<>();
        lqw.eq("rtnId", rtn.getId());
        List<KcgStoreReturnLineEntity> lines = returnLineMapper.selectList(lqw);
        BigDecimal total = BigDecimal.ZERO;
        String invHandle = "sellable";
        for (KcgStoreReturnLineEntity rl : lines) {
            if (rl == null || nz(rl.getReturnQty()).compareTo(BigDecimal.ZERO) <= 0) {
                continue;
            }
            if ("damaged".equals(rl.getDisposition())) {
                invHandle = "damaged";
            }
            BigDecimal amount = nz(rl.getAmount());
            total = total.add(amount);
            KcgCreditMemoLineEntity cl = new KcgCreditMemoLineEntity();
            cl.setId(RandomUtil.uuId());
            cl.setCmId(cm.getId());
            cl.setCmNo(cm.getCmNo());
            cl.setProductId(rl.getProductId());
            cl.setSkuCode(rl.getSkuCode());
            cl.setProductName(rl.getProductName());
            cl.setShippedQty(rl.getShippedQty());
            cl.setCreditQty(rl.getReturnQty());
            cl.setUnitPrice(rl.getUnitPrice());
            cl.setAmount(amount);
            cl.setReason(rtn.getReason());
            cl.setCreatorTime(now);
            cmLineMapper.insert(cl);
        }
        cm.setInventoryHandle("damaged".equals(invHandle) ? "不可售·记损耗" : "可售回库");
        cm.setTotalAmount(total);
        cmMapper.insert(cm);
        return cm;
    }

    @Override
    public List<KcgSalesInvoiceEntity> listInvoice(KcgFinancePagination pagination) {
        QueryWrapper<KcgSalesInvoiceEntity> qw = new QueryWrapper<>();
        if (StringUtil.isNotEmpty(pagination.getKeyword())) {
            String kw = pagination.getKeyword().trim();
            qw.and(w -> w.like("invoiceNo", kw).or().like("soNo", kw).or().like("deliveryNo", kw));
        }
        if (StringUtil.isNotEmpty(pagination.getStatus())) {
            qw.eq("paymentStatus", pagination.getStatus().trim());
        }
        if (StringUtil.isNotEmpty(pagination.getCompanyId())) {
            qw.eq("companyId", pagination.getCompanyId().trim());
        }
        qw.orderByDesc("f_creator_time");
        Page<KcgSalesInvoiceEntity> page = new Page<>(pagination.getCurrentPage(), pagination.getPageSize());
        IPage<KcgSalesInvoiceEntity> result = invoiceMapper.selectPage(page, qw);
        return pagination.setData(result.getRecords(), result.getTotal());
    }

    @Override
    public Map<String, Object> invoiceDetail(String id) {
        KcgSalesInvoiceEntity inv = invoiceMapper.selectById(id);
        if (inv == null) {
            throw new IllegalArgumentException("发票不存在");
        }
        QueryWrapper<KcgSalesInvoiceLineEntity> qw = new QueryWrapper<>();
        qw.eq("invoiceId", id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("invoice", inv);
        List<KcgSalesInvoiceLineEntity> invLines = invoiceLineMapper.selectList(qw);
        m.put("lines", enrichInvoiceLinesForPrint(invLines));
        if (StringUtil.isNotEmpty(inv.getCompanyId())) {
            KcgSmCompanyEntity company = companyMapper.selectById(inv.getCompanyId());
            if (company != null) {
                // Bill To：客户管理注册地址 + 公司电话；名称优先客户档案（公司表常为空）
                KcgCustomerEntity customer = findCustomerByCompany(company);
                String regAddress = resolveCustomerRegAddress(company, customer);
                String companyPhone = "";
                if (customer != null && StringUtil.isNotEmpty(customer.getCompanyPhone())) {
                    companyPhone = customer.getCompanyPhone().trim();
                } else if (StringUtil.isNotEmpty(company.getContactPhone())) {
                    companyPhone = company.getContactPhone().trim();
                }
                String legalName = firstNonEmpty(
                        company.getLegalName(),
                        customer != null ? customer.getLegalName() : null,
                        inv.getCompanyName());
                String companyName = firstNonEmpty(
                        company.getCompanyName(),
                        customer != null ? customer.getDbaName() : null,
                        legalName,
                        inv.getCompanyName());
                String dbaName = firstNonEmpty(
                        company.getDbaName(),
                        customer != null ? customer.getDbaName() : null,
                        companyName);
                Map<String, Object> c = new LinkedHashMap<>();
                c.put("companyName", companyName);
                c.put("legalName", legalName);
                c.put("dbaName", dbaName);
                c.put("accountNo", company.getAccountNo());
                c.put("ein", company.getEin());
                c.put("regAddress", regAddress);
                c.put("billAddress", regAddress);
                c.put("shipAddress", company.getShipAddress());
                c.put("contactName", company.getContactName());
                c.put("companyPhone", companyPhone);
                c.put("contactPhone", companyPhone);
                c.put("contactEmail", company.getContactEmail());
                c.put("paymentTerm", company.getPaymentTerm());
                m.put("company", c);
            }
        }
        if (StringUtil.isNotEmpty(inv.getStoreId())) {
            KcgSmStoreEntity store = storeMapper.selectById(inv.getStoreId());
            if (store != null) {
                Map<String, Object> s = new LinkedHashMap<>();
                s.put("storeNo", store.getStoreNo());
                s.put("storeName", store.getStoreName());
                s.put("address", store.getAddress());
                s.put("city", store.getCity());
                s.put("state", store.getState());
                s.put("storePhone", store.getStorePhone());
                m.put("store", s);
            }
        }
        // 门店销售员：关联订单下单人；历史数据可能存了用户 ID，这里解析成真实姓名
        if (StringUtil.isNotEmpty(inv.getSoId())) {
            KcgStoreSoEntity so = soMapper.selectById(inv.getSoId());
            if (so != null) {
                String ordererId = StringUtil.isNotEmpty(so.getOrdererId()) ? so.getOrdererId() : so.getCreatorUserId();
                String salesRep = resolveSalesRepName(so.getOrdererName(), ordererId);
                Map<String, Object> soInfo = new LinkedHashMap<>();
                soInfo.put("id", so.getId());
                soInfo.put("soNo", so.getSoNo());
                soInfo.put("ordererId", ordererId);
                soInfo.put("ordererName", salesRep);
                m.put("so", soInfo);
                m.put("salesRep", salesRep);
            }
        }
        // 发货日期：优先送货单 shipDate
        if (StringUtil.isNotEmpty(inv.getDeliveryId())) {
            KcgStoreDeliveryEntity delivery = deliveryMapper.selectById(inv.getDeliveryId());
            if (delivery != null) {
                Map<String, Object> d = new LinkedHashMap<>();
                d.put("id", delivery.getId());
                d.put("deliveryNo", delivery.getDeliveryNo());
                d.put("shipDate", delivery.getShipDate());
                d.put("shipAddress", delivery.getShipAddress());
                m.put("delivery", d);
                m.put("shipDate", delivery.getShipDate());
            }
        }
        return m;
    }

    /** 发票打印明细：补齐英文品名 / 规格 / 装箱，供 Description 列拼接 */
    private List<Map<String, Object>> enrichInvoiceLinesForPrint(List<KcgSalesInvoiceLineEntity> lines) {
        List<Map<String, Object>> out = new ArrayList<>();
        if (lines == null || lines.isEmpty()) {
            return out;
        }
        for (KcgSalesInvoiceLineEntity line : lines) {
            Map<String, Object> row = new LinkedHashMap<>();
            row.put("id", line.getId());
            row.put("invoiceId", line.getInvoiceId());
            row.put("invoiceNo", line.getInvoiceNo());
            row.put("productId", line.getProductId());
            row.put("skuCode", line.getSkuCode());
            row.put("productName", line.getProductName());
            row.put("qty", line.getQty());
            row.put("baseUnit", line.getBaseUnit());
            row.put("unitPrice", line.getUnitPrice());
            row.put("amount", line.getAmount());
            row.put("taxRemark", line.getTaxRemark());
            if (StringUtil.isNotEmpty(line.getProductId())) {
                try {
                    KcgProductEntity product = productMapper.selectById(line.getProductId());
                    if (product != null) {
                        if (StringUtil.isEmpty(line.getProductName()) && StringUtil.isNotEmpty(product.getProductName())) {
                            row.put("productName", product.getProductName());
                        }
                        row.put("productNameEn", product.getProductNameEn());
                        row.put("specModel", product.getSpecModel());
                        row.put("packConvert", product.getPackConvert());
                        row.put("salesUnit", product.getSalesUnit());
                    }
                } catch (Exception e) {
                    log.warn("enrich invoice line product failed: {}", e.getMessage());
                }
            }
            out.add(row);
        }
        return out;
    }

    private static String firstNonEmpty(String... vals) {
        if (vals == null) {
            return null;
        }
        for (String v : vals) {
            if (StringUtil.isNotEmpty(v) && StringUtil.isNotEmpty(v.trim())) {
                return v.trim();
            }
        }
        return null;
    }

    private KcgCustomerEntity findCustomerByCompany(KcgSmCompanyEntity company) {
        if (company == null) {
            return null;
        }
        try {
            if (StringUtil.isNotEmpty(company.getCustomerId())) {
                KcgCustomerEntity byId = customerMapper.selectById(company.getCustomerId());
                if (byId != null) {
                    return byId;
                }
            }
            if (StringUtil.isNotEmpty(company.getId())) {
                QueryWrapper<KcgCustomerEntity> qw = new QueryWrapper<>();
                qw.eq("smCompanyId", company.getId()).last("LIMIT 1");
                return customerMapper.selectOne(qw);
            }
        } catch (Exception e) {
            log.warn("findCustomerByCompany failed: {}", e.getMessage());
        }
        return null;
    }

    /**
     * 发票 Bill To 用客户管理「注册地址」：
     * 优先拼客户档案 regStreet/City/State/Zip，其次公司表 regAddress。
     */
    private String resolveCustomerRegAddress(KcgSmCompanyEntity company, KcgCustomerEntity customer) {
        if (company == null) {
            return "";
        }
        if (customer != null) {
            String fromCustomer = joinAddrParts(
                    customer.getRegStreet(), customer.getRegCity(),
                    customer.getRegStateAddr(), customer.getRegZip());
            if (StringUtil.isNotEmpty(fromCustomer)) {
                return fromCustomer;
            }
        }
        if (StringUtil.isNotEmpty(company.getRegAddress())) {
            return company.getRegAddress().trim();
        }
        return "";
    }

    private static String joinAddrParts(String street, String city, String state, String zip) {
        // 街道里若已含市/州/邮编（整段地址填在 Street），不再重复拼接
        String base = StringUtil.isNotEmpty(street) ? street.trim().replaceAll("[,\\s]+$", "") : "";
        String lower = base.toLowerCase();
        StringBuilder sb = new StringBuilder(base);
        if (StringUtil.isNotEmpty(city) && !containsIgnoreCase(lower, city.trim())) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(city.trim());
            lower = sb.toString().toLowerCase();
        }
        if (StringUtil.isNotEmpty(state) && !containsIgnoreCase(lower, state.trim())) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(state.trim());
            lower = sb.toString().toLowerCase();
        }
        if (StringUtil.isNotEmpty(zip) && !containsIgnoreCase(lower, zip.trim())) {
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(zip.trim());
        }
        return sb.toString();
    }

    private static boolean containsIgnoreCase(String haystackLower, String needle) {
        return StringUtil.isNotEmpty(haystackLower)
                && StringUtil.isNotEmpty(needle)
                && haystackLower.contains(needle.toLowerCase());
    }

    /** 销售员姓名：已是姓名则直接用；为空或等于用户 ID 时查用户真实姓名 */
    private String resolveSalesRepName(String ordererName, String ordererId) {
        if (StringUtil.isNotEmpty(ordererName)
                && (StringUtil.isEmpty(ordererId) || !ordererName.equals(ordererId))
                && !looksLikeUserId(ordererName)) {
            return ordererName.trim();
        }
        String uid = StringUtil.isNotEmpty(ordererId) ? ordererId : ordererName;
        if (StringUtil.isEmpty(uid)) {
            return "";
        }
        try {
            UserEntity user = userService.getInfo(uid);
            if (user != null && StringUtil.isNotEmpty(user.getRealName())) {
                return user.getRealName();
            }
        } catch (Exception ignore) {
            // ignore
        }
        return looksLikeUserId(uid) ? "" : uid;
    }

    private boolean looksLikeUserId(String v) {
        if (StringUtil.isEmpty(v)) {
            return false;
        }
        String s = v.trim();
        // UUID / 纯数字长 ID / 系统用户 ID 形态
        if (s.matches("(?i)^[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}$")) {
            return true;
        }
        if (s.matches("^\\d{10,}$")) {
            return true;
        }
        return s.length() >= 20 && s.matches("^[0-9a-zA-Z_-]+$") && !s.matches(".*[\\u4e00-\\u9fff].*");
    }

    @Override
    public List<KcgCreditMemoEntity> listCreditMemo(KcgFinancePagination pagination) {
        QueryWrapper<KcgCreditMemoEntity> qw = new QueryWrapper<>();
        if (StringUtil.isNotEmpty(pagination.getKeyword())) {
            String kw = pagination.getKeyword().trim();
            qw.and(w -> w.like("cmNo", kw).or().like("invoiceNo", kw).or().like("sourceNo", kw));
        }
        if (StringUtil.isNotEmpty(pagination.getStatus())) {
            qw.eq("status", pagination.getStatus().trim());
        }
        if (StringUtil.isNotEmpty(pagination.getCompanyId())) {
            qw.eq("companyId", pagination.getCompanyId().trim());
        }
        if (StringUtil.isNotEmpty(pagination.getSourceType())) {
            qw.eq("sourceType", pagination.getSourceType().trim());
        }
        qw.orderByDesc("f_creator_time");
        Page<KcgCreditMemoEntity> page = new Page<>(pagination.getCurrentPage(), pagination.getPageSize());
        IPage<KcgCreditMemoEntity> result = cmMapper.selectPage(page, qw);
        return pagination.setData(result.getRecords(), result.getTotal());
    }

    @Override
    public Map<String, Object> creditMemoDetail(String id) {
        KcgCreditMemoEntity cm = cmMapper.selectById(id);
        if (cm == null) {
            throw new IllegalArgumentException("Credit Memo不存在");
        }
        QueryWrapper<KcgCreditMemoLineEntity> qw = new QueryWrapper<>();
        qw.eq("cmId", id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("creditMemo", cm);
        m.put("lines", cmLineMapper.selectList(qw));
        if (StringUtil.isNotEmpty(cm.getCompanyId())) {
            KcgSmCompanyEntity company = companyMapper.selectById(cm.getCompanyId());
            if (company != null) {
                Map<String, Object> c = new LinkedHashMap<>();
                c.put("companyName", company.getCompanyName());
                c.put("legalName", company.getLegalName());
                c.put("dbaName", company.getDbaName());
                c.put("accountNo", company.getAccountNo());
                c.put("ein", company.getEin());
                c.put("billAddress", company.getBillAddress());
                c.put("shipAddress", company.getShipAddress());
                c.put("contactName", company.getContactName());
                c.put("contactPhone", company.getContactPhone());
                c.put("contactEmail", company.getContactEmail());
                m.put("company", c);
            }
        }
        if (StringUtil.isNotEmpty(cm.getStoreId())) {
            KcgSmStoreEntity store = storeMapper.selectById(cm.getStoreId());
            if (store != null) {
                Map<String, Object> s = new LinkedHashMap<>();
                s.put("storeNo", store.getStoreNo());
                s.put("storeName", store.getStoreName());
                s.put("address", store.getAddress());
                s.put("city", store.getCity());
                s.put("state", store.getState());
                s.put("storePhone", store.getStorePhone());
                m.put("store", s);
            }
        }
        return m;
    }

    @Override
    @DSTransactional
    public void confirmCreditMemo(String id) {
        KcgCreditMemoEntity cm = cmMapper.selectById(id);
        if (cm == null) {
            throw new IllegalArgumentException("Credit Memo不存在");
        }
        if ("confirmed".equals(cm.getStatus())) {
            return;
        }
        cm.setStatus("confirmed");
        cm.setConfirmTime(new Date());
        cm.setLastModifyTime(new Date());
        cm.setLastModifyUserId(UserProvider.getLoginUserId());
        cmMapper.updateById(cm);
    }

    @Override
    @DSTransactional
    public Map<String, Object> createPayment(Map<String, Object> body) {
        if (body == null) {
            throw new IllegalArgumentException("参数为空");
        }
        String companyId = str(body.get("companyId"));
        BigDecimal amount = toDec(body.get("amount"));
        if (StringUtil.isEmpty(companyId) || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("客户公司与收款金额必填");
        }
        KcgSmCompanyEntity company = companyMapper.selectById(companyId);
        if (company == null) {
            throw new IllegalArgumentException("客户公司不存在");
        }
        Date now = new Date();
        String userId = UserProvider.getLoginUserId();
        KcgArPaymentEntity pay = new KcgArPaymentEntity();
        pay.setId(RandomUtil.uuId());
        pay.setPaymentNo(nextNo("PAY-", paymentMapper.findMaxPaymentNoByPrefix(
                "PAY-" + new SimpleDateFormat("yyyyMM").format(now))));
        pay.setCompanyId(companyId);
        pay.setCompanyName(company.getCompanyName());
        pay.setCurrency("USD");
        pay.setAmount(amount.setScale(2, RoundingMode.HALF_UP));
        pay.setPayDate(parsePayDate(body.get("payDate"), now));
        String invoiceId = str(body.get("invoiceId"));
        KcgSalesInvoiceEntity inv = null;
        if (StringUtil.isNotEmpty(invoiceId)) {
            inv = invoiceMapper.selectById(invoiceId);
            if (inv == null) {
                throw new IllegalArgumentException("关联发票不存在");
            }
            // BUG-L13：写入前校验发票归属，禁止跨客户核销
            if (StringUtil.isNotEmpty(inv.getCompanyId()) && !inv.getCompanyId().equals(companyId)) {
                throw new IllegalArgumentException("收款客户与发票归属客户不一致，禁止跨客户核销");
            }
        }
        pay.setInvoiceId(invoiceId);
        pay.setInvoiceNo(inv != null && StringUtil.isNotEmpty(inv.getInvoiceNo())
                ? inv.getInvoiceNo() : str(body.get("invoiceNo")));
        pay.setStatus("recorded");
        pay.setRemark(str(body.get("remark")));
        pay.setCreatorTime(now);
        pay.setCreatorUserId(userId);
        pay.setLastModifyTime(now);
        pay.setLastModifyUserId(userId);
        paymentMapper.insert(pay);

        if (inv != null) {
            // BUG-L04：按发票累计收款判断结清，而非单笔金额
            QueryWrapper<KcgArPaymentEntity> paidQw = new QueryWrapper<>();
            paidQw.eq("invoiceId", inv.getId());
            BigDecimal paid = BigDecimal.ZERO;
            for (KcgArPaymentEntity hist : paymentMapper.selectList(paidQw)) {
                paid = paid.add(nz(hist.getAmount()));
            }
            inv.setPaymentId(pay.getId());
            inv.setPaymentNo(pay.getPaymentNo());
            if (nz(inv.getTotalAmount()).compareTo(paid) <= 0) {
                inv.setPaymentStatus("cleared");
            } else {
                inv.setPaymentStatus("pending_clear");
            }
            inv.setLastModifyTime(now);
            inv.setLastModifyUserId(userId);
            invoiceMapper.updateById(inv);
        }
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("payment", pay);
        return m;
    }

    @Override
    public List<KcgArPaymentEntity> listPayment(KcgFinancePagination pagination) {
        QueryWrapper<KcgArPaymentEntity> qw = new QueryWrapper<>();
        if (StringUtil.isNotEmpty(pagination.getKeyword())) {
            String kw = pagination.getKeyword().trim();
            qw.and(w -> w.like("paymentNo", kw).or().like("invoiceNo", kw).or().like("companyName", kw));
        }
        if (StringUtil.isNotEmpty(pagination.getCompanyId())) {
            qw.eq("companyId", pagination.getCompanyId().trim());
        }
        qw.orderByDesc("f_creator_time");
        Page<KcgArPaymentEntity> page = new Page<>(pagination.getCurrentPage(), pagination.getPageSize());
        IPage<KcgArPaymentEntity> result = paymentMapper.selectPage(page, qw);
        return pagination.setData(result.getRecords(), result.getTotal());
    }

    @Override
    @DSTransactional
    public Map<String, Object> generateStatement(Map<String, Object> body) {
        if (body == null) {
            throw new IllegalArgumentException("参数为空");
        }
        String companyId = str(body.get("companyId"));
        String billPeriod = str(body.get("billPeriod"));
        if (StringUtil.isEmpty(companyId) || StringUtil.isEmpty(billPeriod)) {
            throw new IllegalArgumentException("客户公司与账期必填（yyyy-MM）");
        }
        KcgSmCompanyEntity company = companyMapper.selectById(companyId);
        if (company == null) {
            throw new IllegalArgumentException("客户公司不存在");
        }
        QueryWrapper<KcgCustStatementEntity> existQw = new QueryWrapper<>();
        existQw.eq("companyId", companyId).eq("billPeriod", billPeriod).last("LIMIT 1");
        KcgCustStatementEntity exist = statementMapper.selectOne(existQw);
        if (exist != null) {
            String st = exist.getStatus() == null ? "" : exist.getStatus().toLowerCase();
            // BUG-L08：待发送对账单允许重算，纳入退货贷项；已确认保持快照
            if (!("pending".equals(st) || "draft".equals(st) || "to_send".equals(st)
                    || "pending_send".equals(st) || "pending_confirm".equals(st)
                    || "待发送".equals(exist.getStatus()) || "草稿".equals(exist.getStatus()))) {
                return statementDetail(exist.getId());
            }
        }

        // 先校验可汇总单据，避免空账期误删已有待发送结算单
        PeriodDocs docs = loadPeriodDocs(companyId, billPeriod);
        if (docs.invoices.isEmpty() && docs.cms.isEmpty() && docs.pays.isEmpty()) {
            throw new IllegalArgumentException("该客户在账期 " + billPeriod + " 无可汇总单据（发票/贷项/收款均为空）");
        }

        if (exist != null) {
            // 删除旧头+明细后按当前账期数据重建（BUG-L08）
            QueryWrapper<KcgCustStatementLineEntity> delLines = new QueryWrapper<>();
            delLines.eq("statementId", exist.getId());
            statementLineMapper.delete(delLines);
            QueryWrapper<KcgSalesInvoiceEntity> clearInv = new QueryWrapper<>();
            clearInv.eq("statementId", exist.getId());
            List<KcgSalesInvoiceEntity> linkedInvs = invoiceMapper.selectList(clearInv);
            for (KcgSalesInvoiceEntity li : linkedInvs) {
                li.setStatementId(null);
                invoiceMapper.updateById(li);
            }
            QueryWrapper<KcgCreditMemoEntity> clearCm = new QueryWrapper<>();
            clearCm.eq("statementId", exist.getId());
            List<KcgCreditMemoEntity> linkedCms = cmMapper.selectList(clearCm);
            for (KcgCreditMemoEntity lc : linkedCms) {
                lc.setStatementId(null);
                cmMapper.updateById(lc);
            }
            statementMapper.deleteById(exist.getId());
        }

        Date now = new Date();
        String userId = UserProvider.getLoginUserId();
        BigDecimal opening = resolveOpeningBalance(companyId, billPeriod);

        KcgCustStatementEntity st = new KcgCustStatementEntity();
        st.setId(RandomUtil.uuId());
        st.setStatementNo(nextNo("ST-", statementMapper.findMaxStatementNoByPrefix(
                "ST-" + new SimpleDateFormat("yyyyMM").format(now))));
        st.setCompanyId(companyId);
        st.setCompanyName(company.getCompanyName());
        st.setBillPeriod(billPeriod);
        st.setStatementDate(now);
        st.setStatus("pending_send");
        st.setTemplateCode("KCG-03");
        st.setOpeningBalance(opening);
        st.setCreatorTime(now);
        st.setCreatorUserId(userId);
        st.setLastModifyTime(now);
        st.setLastModifyUserId(userId);

        List<Map<String, Object>> events = new ArrayList<>();
        Set<String> storeNames = new LinkedHashSet<>();
        BigDecimal invAmt = BigDecimal.ZERO;
        BigDecimal cmAmt = BigDecimal.ZERO;
        BigDecimal payAmt = BigDecimal.ZERO;

        for (KcgSalesInvoiceEntity inv : docs.invoices) {
            invAmt = invAmt.add(nz(inv.getTotalAmount()));
            if (StringUtil.isNotEmpty(inv.getStoreName())) {
                storeNames.add(inv.getStoreName());
            }
            Map<String, Object> e = new LinkedHashMap<>();
            e.put("date", inv.getInvoiceDate());
            e.put("docType", "invoice");
            e.put("docId", inv.getId());
            e.put("docNo", inv.getInvoiceNo());
            e.put("storeName", inv.getStoreName());
            e.put("debit", nz(inv.getTotalAmount()));
            e.put("credit", BigDecimal.ZERO);
            events.add(e);
        }
        for (KcgCreditMemoEntity cm : docs.cms) {
            cmAmt = cmAmt.add(nz(cm.getTotalAmount()));
            if (StringUtil.isNotEmpty(cm.getStoreName())) {
                storeNames.add(cm.getStoreName());
            }
            Map<String, Object> e = new LinkedHashMap<>();
            e.put("date", cm.getConfirmTime() != null ? cm.getConfirmTime() : cm.getCreatorTime());
            e.put("docType", "credit_memo");
            e.put("docId", cm.getId());
            e.put("docNo", cm.getCmNo());
            e.put("storeName", cm.getStoreName());
            e.put("debit", BigDecimal.ZERO);
            e.put("credit", nz(cm.getTotalAmount()));
            events.add(e);
        }
        for (KcgArPaymentEntity pay : docs.pays) {
            payAmt = payAmt.add(nz(pay.getAmount()));
            Map<String, Object> e = new LinkedHashMap<>();
            e.put("date", pay.getPayDate() != null ? pay.getPayDate() : pay.getCreatorTime());
            e.put("docType", "payment");
            e.put("docId", pay.getId());
            e.put("docNo", pay.getPaymentNo());
            e.put("storeName", "");
            e.put("debit", BigDecimal.ZERO);
            e.put("credit", nz(pay.getAmount()));
            events.add(e);
        }
        events.sort(Comparator.comparing(a -> (Date) a.get("date"), Comparator.nullsLast(Date::compareTo)));

        // 滚动余额从期初起算
        BigDecimal balance = opening;
        for (Map<String, Object> e : events) {
            BigDecimal debit = (BigDecimal) e.get("debit");
            BigDecimal credit = (BigDecimal) e.get("credit");
            balance = balance.add(debit).subtract(credit);
            KcgCustStatementLineEntity line = new KcgCustStatementLineEntity();
            line.setId(RandomUtil.uuId());
            line.setStatementId(st.getId());
            line.setStatementNo(st.getStatementNo());
            line.setLineDate((Date) e.get("date"));
            line.setDocType(str(e.get("docType")));
            line.setDocId(str(e.get("docId")));
            line.setDocNo(str(e.get("docNo")));
            line.setStoreName(str(e.get("storeName")));
            line.setDebitAmount(debit);
            line.setCreditAmount(credit);
            line.setBalance(balance);
            line.setCreatorTime(now);
            statementLineMapper.insert(line);
        }

        st.setStoreNames(String.join(" / ", storeNames));
        st.setInvoiceCount(docs.invoices.size());
        st.setCmCount(docs.cms.size());
        st.setInvoiceAmount(invAmt);
        st.setCmAmount(cmAmt);
        st.setPaymentAmount(payAmt);
        st.setClosingBalance(balance);
        statementMapper.insert(st);

        for (KcgSalesInvoiceEntity inv : docs.invoices) {
            inv.setStatementId(st.getId());
            invoiceMapper.updateById(inv);
        }
        for (KcgCreditMemoEntity cm : docs.cms) {
            cm.setStatementId(st.getId());
            cmMapper.updateById(cm);
        }
        return statementDetail(st.getId());
    }

    @Override
    public Map<String, Object> previewStatement(Map<String, Object> body) {
        if (body == null) {
            throw new IllegalArgumentException("参数为空");
        }
        String companyId = str(body.get("companyId"));
        String billPeriod = str(body.get("billPeriod"));
        if (StringUtil.isEmpty(companyId) || StringUtil.isEmpty(billPeriod)) {
            throw new IllegalArgumentException("客户公司与账期必填（yyyy-MM）");
        }
        // 校验账期格式
        periodRange(billPeriod);
        KcgSmCompanyEntity company = companyMapper.selectById(companyId);
        if (company == null) {
            throw new IllegalArgumentException("客户公司不存在");
        }
        PeriodDocs docs = loadPeriodDocs(companyId, billPeriod);
        BigDecimal invAmt = BigDecimal.ZERO;
        BigDecimal cmAmt = BigDecimal.ZERO;
        BigDecimal payAmt = BigDecimal.ZERO;
        for (KcgSalesInvoiceEntity inv : docs.invoices) {
            invAmt = invAmt.add(nz(inv.getTotalAmount()));
        }
        for (KcgCreditMemoEntity cm : docs.cms) {
            cmAmt = cmAmt.add(nz(cm.getTotalAmount()));
        }
        for (KcgArPaymentEntity pay : docs.pays) {
            payAmt = payAmt.add(nz(pay.getAmount()));
        }
        BigDecimal opening = resolveOpeningBalance(companyId, billPeriod);
        BigDecimal closing = opening.add(invAmt).subtract(cmAmt).subtract(payAmt);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("companyId", companyId);
        m.put("companyName", company.getCompanyName());
        m.put("billPeriod", billPeriod);
        m.put("invoiceCount", docs.invoices.size());
        m.put("cmCount", docs.cms.size());
        m.put("paymentCount", docs.pays.size());
        m.put("invoiceAmount", invAmt);
        m.put("cmAmount", cmAmt);
        m.put("paymentAmount", payAmt);
        m.put("openingBalance", opening);
        m.put("closingBalance", closing);
        m.put("empty", docs.invoices.isEmpty() && docs.cms.isEmpty() && docs.pays.isEmpty());
        return m;
    }

    @Override
    public List<KcgCustStatementEntity> listStatement(KcgFinancePagination pagination) {
        QueryWrapper<KcgCustStatementEntity> qw = new QueryWrapper<>();
        if (StringUtil.isNotEmpty(pagination.getKeyword())) {
            String kw = pagination.getKeyword().trim();
            qw.and(w -> w.like("statementNo", kw).or().like("companyName", kw)
                    .or().apply("EXISTS (SELECT 1 FROM mt_kcg_sales_invoice i "
                            + "WHERE i.statementId = mt_kcg_cust_statement.f_id AND i.soNo LIKE {0})",
                            "%" + kw + "%"));
        }
        if (StringUtil.isNotEmpty(pagination.getStatus())) {
            qw.eq("status", pagination.getStatus().trim());
        }
        if (StringUtil.isNotEmpty(pagination.getCompanyId())) {
            qw.eq("companyId", pagination.getCompanyId().trim());
        }
        if (StringUtil.isNotEmpty(pagination.getBillPeriod())) {
            qw.eq("billPeriod", pagination.getBillPeriod().trim());
        }
        qw.orderByDesc("f_creator_time");
        Page<KcgCustStatementEntity> page = new Page<>(pagination.getCurrentPage(), pagination.getPageSize());
        IPage<KcgCustStatementEntity> result = statementMapper.selectPage(page, qw);
        return pagination.setData(result.getRecords(), result.getTotal());
    }

    @Override
    public Map<String, Object> statementDetail(String id) {
        KcgCustStatementEntity st = statementMapper.selectById(id);
        if (st == null) {
            throw new IllegalArgumentException("结算单不存在");
        }
        QueryWrapper<KcgCustStatementLineEntity> qw = new QueryWrapper<>();
        qw.eq("statementId", id).orderByAsc("lineDate").orderByAsc("f_creator_time");
        List<KcgCustStatementLineEntity> lines = statementLineMapper.selectList(qw);
        // 结算明细关联门店订单：按发票反查 soId / soNo，便于从结算单穿透到门店订单
        Set<String> invoiceIds = new LinkedHashSet<>();
        for (KcgCustStatementLineEntity line : lines) {
            if ("invoice".equals(line.getDocType()) && StringUtil.isNotEmpty(line.getDocId())) {
                invoiceIds.add(line.getDocId());
            }
        }
        Map<String, Map<String, Object>> invoiceSoMap = new LinkedHashMap<>();
        if (!invoiceIds.isEmpty()) {
            List<KcgSalesInvoiceEntity> invoices = invoiceMapper.selectBatchIds(invoiceIds);
            for (KcgSalesInvoiceEntity inv : invoices) {
                Map<String, Object> soRef = new LinkedHashMap<>();
                soRef.put("soId", inv.getSoId());
                soRef.put("soNo", inv.getSoNo());
                invoiceSoMap.put(inv.getId(), soRef);
            }
        }
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("statement", st);
        m.put("lines", lines);
        m.put("invoiceSoMap", invoiceSoMap);
        return m;
    }

    @Override
    public Map<String, Object> statementByInvoice(String invoiceId) {
        if (StringUtil.isEmpty(invoiceId)) {
            return null;
        }
        KcgSalesInvoiceEntity inv = invoiceMapper.selectById(invoiceId);
        if (inv == null || StringUtil.isEmpty(inv.getStatementId())) {
            return null;
        }
        try {
            return statementDetail(inv.getStatementId());
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public Map<String, Object> statementBySoId(String soId) {
        if (StringUtil.isEmpty(soId)) {
            return null;
        }
        QueryWrapper<KcgSalesInvoiceEntity> qw = new QueryWrapper<>();
        qw.eq("soId", soId).isNotNull("statementId").ne("statementId", "");
        qw.orderByDesc("f_creator_time").last("LIMIT 1");
        KcgSalesInvoiceEntity inv = invoiceMapper.selectOne(qw);
        if (inv == null) {
            return null;
        }
        try {
            return statementDetail(inv.getStatementId());
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    @DSTransactional
    public void syncOrderDateBySoId(String soId, Date orderDate) {
        if (StringUtil.isEmpty(soId) || orderDate == null) {
            return;
        }
        Date now = new Date();
        String userId = UserProvider.getLoginUserId();
        QueryWrapper<KcgSalesInvoiceEntity> qw = new QueryWrapper<>();
        qw.eq("soId", soId);
        List<KcgSalesInvoiceEntity> invoices = invoiceMapper.selectList(qw);
        if (invoices == null || invoices.isEmpty()) {
            return;
        }
        for (KcgSalesInvoiceEntity inv : invoices) {
            if (inv == null || StringUtil.isEmpty(inv.getId())) {
                continue;
            }
            inv.setInvoiceDate(orderDate);
            inv.setCreatorTime(orderDate);
            Date due = calcDueDate(orderDate, inv.getPaymentTerm());
            inv.setDueDate(due);
            if ("credit".equals(inv.getTradeMethod()) && due != null && due.after(orderDate)
                    && !"paid".equals(inv.getPaymentStatus()) && !"cleared".equals(inv.getPaymentStatus())) {
                inv.setPaymentStatus("not_due");
            } else if (due != null && !due.after(orderDate)
                    && "not_due".equals(inv.getPaymentStatus())) {
                inv.setPaymentStatus("open");
            }
            inv.setLastModifyTime(now);
            inv.setLastModifyUserId(userId);
            invoiceMapper.updateById(inv);

            // 结算明细行日期跟随发票日期
            QueryWrapper<KcgCustStatementLineEntity> lqw = new QueryWrapper<>();
            lqw.eq("docId", inv.getId()).eq("docType", "invoice");
            List<KcgCustStatementLineEntity> lines = statementLineMapper.selectList(lqw);
            if (lines == null) {
                continue;
            }
            for (KcgCustStatementLineEntity line : lines) {
                if (line == null) {
                    continue;
                }
                line.setLineDate(orderDate);
                line.setCreatorTime(orderDate);
                statementLineMapper.updateById(line);
            }
        }
    }

    @Override
    @DSTransactional
    public void updateStatementStatus(String id, String status) {
        KcgCustStatementEntity st = statementMapper.selectById(id);
        if (st == null) {
            throw new IllegalArgumentException("结算单不存在");
        }
        if (!"pending_send".equals(status) && !"pending_confirm".equals(status) && !"confirmed".equals(status)) {
            throw new IllegalArgumentException("无效状态");
        }
        st.setStatus(status);
        st.setLastModifyTime(new Date());
        st.setLastModifyUserId(UserProvider.getLoginUserId());
        statementMapper.updateById(st);
    }

    @Override
    public BigDecimal calcCreditExposure(String companyId) {
        if (StringUtil.isEmpty(companyId)) {
            return BigDecimal.ZERO;
        }
        // BUG-L12：敞口=全部发票-贷项-收款；排除已结清后再扣全部收款会少算欠款
        BigDecimal inv = BigDecimal.ZERO;
        QueryWrapper<KcgSalesInvoiceEntity> iqw = new QueryWrapper<>();
        iqw.eq("companyId", companyId);
        List<KcgSalesInvoiceEntity> invoices = invoiceMapper.selectList(iqw);
        for (KcgSalesInvoiceEntity i : invoices) {
            inv = inv.add(nz(i.getTotalAmount()));
        }
        BigDecimal cm = BigDecimal.ZERO;
        QueryWrapper<KcgCreditMemoEntity> cqw = new QueryWrapper<>();
        cqw.eq("companyId", companyId).eq("status", "confirmed");
        List<KcgCreditMemoEntity> cms = cmMapper.selectList(cqw);
        for (KcgCreditMemoEntity c : cms) {
            cm = cm.add(nz(c.getTotalAmount()));
        }
        BigDecimal pay = BigDecimal.ZERO;
        QueryWrapper<KcgArPaymentEntity> pqw = new QueryWrapper<>();
        pqw.eq("companyId", companyId);
        List<KcgArPaymentEntity> pays = paymentMapper.selectList(pqw);
        for (KcgArPaymentEntity p : pays) {
            pay = pay.add(nz(p.getAmount()));
        }
        BigDecimal exposure = inv.subtract(cm).subtract(pay);
        return exposure.compareTo(BigDecimal.ZERO) < 0 ? BigDecimal.ZERO : exposure;
    }

    private Date calcDueDate(Date from, String paymentTerm) {
        if (from == null || StringUtil.isEmpty(paymentTerm)) {
            return null;
        }
        Matcher m = NET_DAYS.matcher(paymentTerm);
        if (!m.find()) {
            return null;
        }
        int days = Integer.parseInt(m.group(1));
        Calendar cal = Calendar.getInstance();
        cal.setTime(from);
        cal.add(Calendar.DAY_OF_MONTH, days);
        return cal.getTime();
    }

    private Date[] periodRange(String billPeriod) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM");
            sdf.setLenient(false);
            Date start = sdf.parse(billPeriod);
            Calendar cal = Calendar.getInstance();
            cal.setTime(start);
            cal.add(Calendar.MONTH, 1);
            return new Date[]{start, cal.getTime()};
        } catch (Exception e) {
            throw new IllegalArgumentException("账期格式应为 yyyy-MM");
        }
    }

    /** 账期内可汇总的发票 / 已确认贷项 / 收款 */
    private static final class PeriodDocs {
        final List<KcgSalesInvoiceEntity> invoices;
        final List<KcgCreditMemoEntity> cms;
        final List<KcgArPaymentEntity> pays;

        PeriodDocs(List<KcgSalesInvoiceEntity> invoices, List<KcgCreditMemoEntity> cms,
                   List<KcgArPaymentEntity> pays) {
            this.invoices = invoices != null ? invoices : new ArrayList<>();
            this.cms = cms != null ? cms : new ArrayList<>();
            this.pays = pays != null ? pays : new ArrayList<>();
        }
    }

    private PeriodDocs loadPeriodDocs(String companyId, String billPeriod) {
        Date[] range = periodRange(billPeriod);
        QueryWrapper<KcgSalesInvoiceEntity> iqw = new QueryWrapper<>();
        iqw.eq("companyId", companyId).ge("invoiceDate", range[0]).lt("invoiceDate", range[1]);
        List<KcgSalesInvoiceEntity> invoices = invoiceMapper.selectList(iqw);

        QueryWrapper<KcgCreditMemoEntity> cqw = new QueryWrapper<>();
        cqw.eq("companyId", companyId).eq("status", "confirmed")
                .ge("confirmTime", range[0]).lt("confirmTime", range[1]);
        List<KcgCreditMemoEntity> cms = cmMapper.selectList(cqw);

        QueryWrapper<KcgArPaymentEntity> pqw = new QueryWrapper<>();
        pqw.eq("companyId", companyId).ge("payDate", range[0]).lt("payDate", range[1]);
        List<KcgArPaymentEntity> pays = paymentMapper.selectList(pqw);
        return new PeriodDocs(invoices, cms, pays);
    }

    /** 取同公司上一账期结算单期末作为本期期初 */
    private BigDecimal resolveOpeningBalance(String companyId, String billPeriod) {
        QueryWrapper<KcgCustStatementEntity> qw = new QueryWrapper<>();
        qw.eq("companyId", companyId)
                .lt("billPeriod", billPeriod)
                .orderByDesc("billPeriod")
                .last("LIMIT 1");
        KcgCustStatementEntity prev = statementMapper.selectOne(qw);
        return prev == null ? BigDecimal.ZERO : nz(prev.getClosingBalance());
    }

    private static Date parsePayDate(Object raw, Date fallback) {
        String s = str(raw);
        if (StringUtil.isEmpty(s)) {
            return fallback;
        }
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            sdf.setLenient(false);
            return sdf.parse(s.length() >= 10 ? s.substring(0, 10) : s);
        } catch (Exception e) {
            throw new IllegalArgumentException("到账日期格式应为 yyyy-MM-dd");
        }
    }

    /**
     * NEW-20261027-01：序列表原子递增；失败回退同步 MAX（不加 FOR UPDATE，避免死锁）。
     */
    private String nextNo(String prefixHead, String maxNo) {
        String ym = new SimpleDateFormat("yyyyMM").format(new Date());
        String prefix = prefixHead + ym + "-";
        int hintSeq = parseDocSeq(maxNo, prefix);
        try {
            docNoSeqMapper.ensurePrefix(prefix);
            if (hintSeq > 0) {
                docNoSeqMapper.raiseTo(prefix, hintSeq);
            }
            String freshMax = null;
            if ("INV-".equals(prefixHead)) {
                freshMax = invoiceMapper.findMaxInvoiceNoByPrefix(prefix);
            } else if ("CM-".equals(prefixHead)) {
                freshMax = cmMapper.findMaxCmNoByPrefix(prefix);
            } else if ("ST-".equals(prefixHead)) {
                freshMax = statementMapper.findMaxStatementNoByPrefix(prefix);
            } else if ("PAY-".equals(prefixHead)) {
                freshMax = paymentMapper.findMaxPaymentNoByPrefix(prefix);
            }
            int freshSeq = parseDocSeq(freshMax, prefix);
            if (freshSeq > 0) {
                docNoSeqMapper.raiseTo(prefix, freshSeq);
            }
            int bumped = docNoSeqMapper.bump(prefix);
            if (bumped > 0) {
                long seq = docNoSeqMapper.lastInsertId();
                if (seq > 0) {
                    return prefix + String.format("%04d", seq);
                }
            }
        } catch (Exception ex) {
            log.warn("[KcgDocNo] 序列表不可用，回退同步分配 prefix={}: {}", prefix, ex.getMessage());
        }
        synchronized (("KCG-DOCNO-" + prefix).intern()) {
            String max = maxNo;
            if ("INV-".equals(prefixHead)) {
                max = invoiceMapper.findMaxInvoiceNoByPrefix(prefix);
            } else if ("CM-".equals(prefixHead)) {
                max = cmMapper.findMaxCmNoByPrefix(prefix);
            } else if ("ST-".equals(prefixHead)) {
                max = statementMapper.findMaxStatementNoByPrefix(prefix);
            } else if ("PAY-".equals(prefixHead)) {
                max = paymentMapper.findMaxPaymentNoByPrefix(prefix);
            }
            int seq = parseDocSeq(max, prefix) + 1;
            if (seq <= 0) {
                seq = 1;
            }
            return prefix + String.format("%04d", seq);
        }
    }

    private static int parseDocSeq(String max, String prefix) {
        if (StringUtil.isEmpty(max) || !max.startsWith(prefix)) {
            return 0;
        }
        try {
            return Integer.parseInt(max.substring(prefix.length()));
        } catch (Exception ignored) {
            return 0;
        }
    }

    private static BigDecimal nz(BigDecimal v) {
        return v == null ? BigDecimal.ZERO : v;
    }

    private static BigDecimal toDec(Object v) {
        if (v == null) {
            return BigDecimal.ZERO;
        }
        if (v instanceof BigDecimal) {
            return (BigDecimal) v;
        }
        if (v instanceof Number) {
            return BigDecimal.valueOf(((Number) v).doubleValue());
        }
        try {
            return new BigDecimal(String.valueOf(v));
        } catch (Exception e) {
            return BigDecimal.ZERO;
        }
    }

    private static String str(Object v) {
        return v == null ? null : String.valueOf(v).trim();
    }

    @Override
    @DSTransactional
    public void deleteInvoice(String id) {
        if (StringUtil.isEmpty(id)) {
            return;
        }
        invoiceLineMapper.delete(new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<KcgSalesInvoiceLineEntity>().eq("invoiceId", id));
        invoiceMapper.deleteById(id);
    }

    @Override
    @DSTransactional
    public void batchDeleteInvoice(List<String> ids) {
        if (ids == null || ids.isEmpty()) {
            return;
        }
        for (String id : ids) {
            deleteInvoice(id);
        }
    }

    @Override
    @DSTransactional
    public void deleteCreditMemo(String id) {
        if (StringUtil.isEmpty(id)) {
            return;
        }
        cmLineMapper.delete(new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<KcgCreditMemoLineEntity>().eq("cmId", id));
        cmMapper.deleteById(id);
    }

    @Override
    @DSTransactional
    public void batchDeleteCreditMemo(List<String> ids) {
        if (ids == null || ids.isEmpty()) {
            return;
        }
        for (String id : ids) {
            deleteCreditMemo(id);
        }
    }

    @Override
    @DSTransactional
    public void deleteStatement(String id) {
        if (StringUtil.isEmpty(id)) {
            return;
        }
        statementLineMapper.delete(new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<KcgCustStatementLineEntity>().eq("statementId", id));
        statementMapper.deleteById(id);
    }

    @Override
    @DSTransactional
    public void batchDeleteStatement(List<String> ids) {
        if (ids == null || ids.isEmpty()) {
            return;
        }
        for (String id : ids) {
            deleteStatement(id);
        }
    }

}
