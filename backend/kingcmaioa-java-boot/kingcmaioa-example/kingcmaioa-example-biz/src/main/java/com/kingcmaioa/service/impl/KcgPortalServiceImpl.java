package com.kingcmaioa.service.impl;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONArray;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.kingcmaioa.entity.KcgCreditMemoEntity;
import com.kingcmaioa.entity.KcgDomesticInboundEntity;
import com.kingcmaioa.entity.KcgFirstMileEntity;
import com.kingcmaioa.entity.KcgOverseasInboundEntity;
import com.kingcmaioa.entity.KcgProductEntity;
import com.kingcmaioa.entity.KcgPurchaseEntity;
import com.kingcmaioa.entity.KcgStoreSoEntity;
import com.kingcmaioa.entity.KcgSmStoreEntity;
import com.kingcmaioa.entity.KcgSupplierEntity;
import com.kingcmaioa.mapper.KcgCreditMemoMapper;
import com.kingcmaioa.mapper.KcgDomesticInboundMapper;
import com.kingcmaioa.mapper.KcgFirstMileMapper;
import com.kingcmaioa.mapper.KcgOverseasInboundMapper;
import com.kingcmaioa.mapper.KcgPortalMapper;
import com.kingcmaioa.mapper.KcgSalesFlowMapper;
import com.kingcmaioa.mapper.KcgProductMapper;
import com.kingcmaioa.mapper.KcgPurchaseMapper;
import com.kingcmaioa.mapper.KcgSmStoreMapper;
import com.kingcmaioa.mapper.KcgStoreSoMapper;
import com.kingcmaioa.mapper.KcgSupplierMapper;
import com.kingcmaioa.service.KcgPortalService;
import com.kingcmaioa.service.KcgDataScopeService;
import com.kingcmaioa.model.kcgportal.KcgSalesFlowQuery;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.permission.service.UserService;
import com.kingcmaioa.util.UserProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * KCG 供应链数据门户聚合实现
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class KcgPortalServiceImpl implements KcgPortalService {

    private final KcgSupplierMapper supplierMapper;
    private final KcgProductMapper productMapper;
    private final KcgPurchaseMapper purchaseMapper;
    private final KcgDomesticInboundMapper domesticInboundMapper;
    private final KcgFirstMileMapper firstMileMapper;
    private final KcgOverseasInboundMapper overseasInboundMapper;
    private final KcgSmStoreMapper storeMapper;
    private final KcgStoreSoMapper storeSoMapper;
    private final KcgCreditMemoMapper creditMemoMapper;
    private final KcgPortalMapper portalMapper;
    private final KcgSalesFlowMapper salesFlowMapper;
    private final KcgDataScopeService dataScopeService;
    private final UserService userService;

    @Override
    public Map<String, Object> overview(Long startMs, Long endMs, String view) {
        Date[] range = resolveRange(startMs, endMs);
        Date start = range[0];
        Date endExclusive = range[1];
        String v = view == null || view.trim().isEmpty() ? "all" : view.trim().toLowerCase();

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("start", start.getTime());
        result.put("end", endExclusive.getTime() - 1);
        result.put("view", v);

        Map<String, Long> counts = safeCounts(start, endExclusive);
        result.put("kpis", buildKpis(counts));
        result.put("todoBar", buildTodoBar(counts));
        result.put("statusPie", buildPie(v, start, endExclusive));
        result.put("trend", buildTrend(start, endExclusive));
        result.put("hotProducts", buildHotProducts(start, endExclusive));
        result.put("todos", buildTodos(counts));
        result.put("recentDocs", buildRecentDocs(start, endExclusive));
        return result;
    }

    @Override
    public Map<String, Object> salesFlow(KcgSalesFlowQuery request) {
        KcgSalesFlowQuery filter = request == null ? new KcgSalesFlowQuery() : request;
        Date[] range = resolveRange(filter.getStart(), filter.getEnd());
        int currentPage = Math.max(1, filter.getCurrentPage() == null ? 1 : filter.getCurrentPage());
        int pageSize = Math.max(1, Math.min(100, filter.getPageSize() == null ? 20 : filter.getPageSize()));
        String tenantId = currentTenantId();
        if (tenantId == null || tenantId.trim().isEmpty()) {
            log.warn("[KcgPortal] sales flow skipped because tenant context is unavailable");
            return emptySalesFlow(currentPage, pageSize);
        }
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("startDate", range[0]);
        query.put("endExclusive", range[1]);
        query.put("keyword", trimToNull(filter.getKeyword()));
        query.put("salesId", trimToNull(filter.getSalesId()));
        query.put("storeId", trimToNull(filter.getStoreId()));
        query.put("invoiceStatus", allowed(filter.getInvoiceStatus(),
                "not_invoiced", "partial", "invoiced"));
        query.put("paymentStatus", allowed(filter.getPaymentStatus(),
                "open", "not_due", "pending_clear", "cleared"));
        query.put("pageSize", pageSize);
        query.put("offset", (long) (currentPage - 1) * pageSize);

        List<String> scopeStoreIds = visibleStoreIds(tenantId);
        String requestedStoreId = (String) query.get("storeId");
        if (requestedStoreId != null && scopeStoreIds != null
                && !scopeStoreIds.contains(requestedStoreId)) {
            return emptySalesFlow(currentPage, pageSize);
        }

        Map<String, Object> summary = salesFlowMapper.summary(query, scopeStoreIds, tenantId);
        List<Map<String, Object>> currencies = salesFlowMapper.byCurrency(query, scopeStoreIds, tenantId);
        List<Map<String, Object>> units = salesFlowMapper.byUnit(query, scopeStoreIds, tenantId);
        List<Map<String, Object>> products = salesFlowMapper.byProduct(query, scopeStoreIds, tenantId);
        List<Map<String, Object>> sellers = salesFlowMapper.bySales(query, scopeStoreIds, tenantId);
        List<Map<String, Object>> stores = salesFlowMapper.byStore(query, scopeStoreIds, tenantId);
        long total = salesFlowMapper.count(query, scopeStoreIds, tenantId);
        List<Map<String, Object>> rows = salesFlowMapper.rows(query, scopeStoreIds, tenantId);
        Map<String, String> salesNameCache = new HashMap<>();
        for (Map<String, Object> row : rows) {
            resolveFlowSalesName(row, salesNameCache);
        }
        for (Map<String, Object> row : sellers) {
            resolveFlowSalesName(row, salesNameCache);
        }

        Map<String, Object> pagination = new LinkedHashMap<>();
        pagination.put("currentPage", currentPage);
        pagination.put("pageSize", pageSize);
        pagination.put("total", total);
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("start", range[0].getTime());
        result.put("end", range[1].getTime() - 1);
        result.put("summary", summary == null ? new LinkedHashMap<>() : summary);
        result.put("currencies", currencies == null ? Collections.emptyList() : currencies);
        result.put("units", units == null ? Collections.emptyList() : units);
        result.put("products", products == null ? Collections.emptyList() : products);
        result.put("sellers", sellers == null ? Collections.emptyList() : sellers);
        result.put("stores", stores == null ? Collections.emptyList() : stores);
        result.put("list", rows == null ? Collections.emptyList() : rows);
        result.put("pagination", pagination);
        return result;
    }

    private List<String> visibleStoreIds(String tenantId) {
        List<String> visibleOwners = dataScopeService.visibleOwnerIds();
        if (visibleOwners == null) {
            return null;
        }
        if (visibleOwners.isEmpty()) {
            return Collections.singletonList("__none__");
        }
        QueryWrapper<KcgSmStoreEntity> qw = new QueryWrapper<>();
        qw.select("f_id");
        qw.eq("f_tenant_id", tenantId);
        qw.and(w -> w.isNull("disabledMark").or().eq("disabledMark", 0));
        qw.in("f_creator_user_id", visibleOwners);
        List<KcgSmStoreEntity> stores = storeMapper.selectList(qw);
        List<String> ids = new ArrayList<>();
        if (stores != null) {
            for (KcgSmStoreEntity store : stores) {
                if (store != null && store.getId() != null && !store.getId().trim().isEmpty()) {
                    ids.add(store.getId());
                }
            }
        }
        return ids.isEmpty() ? Collections.singletonList("__none__") : ids;
    }

    private Map<String, Object> emptySalesFlow(int currentPage, int pageSize) {
        Map<String, Object> summary = new LinkedHashMap<>();
        summary.put("productCount", 0);
        summary.put("storeCount", 0);
        summary.put("orderCount", 0);
        summary.put("lineCount", 0);
        Map<String, Object> pagination = new LinkedHashMap<>();
        pagination.put("currentPage", currentPage);
        pagination.put("pageSize", pageSize);
        pagination.put("total", 0);
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("summary", summary);
        result.put("currencies", Collections.emptyList());
        result.put("units", Collections.emptyList());
        result.put("products", Collections.emptyList());
        result.put("sellers", Collections.emptyList());
        result.put("stores", Collections.emptyList());
        result.put("list", Collections.emptyList());
        result.put("pagination", pagination);
        return result;
    }

    private String currentTenantId() {
        try {
            return UserProvider.getUser() == null ? null : UserProvider.getUser().getTenantId();
        } catch (Exception e) {
            return null;
        }
    }

    private String trimToNull(String value) {
        return value == null || value.trim().isEmpty() ? null : value.trim();
    }

    private String allowed(String value, String... values) {
        String text = trimToNull(value);
        if (text == null) return null;
        for (String candidate : values) {
            if (candidate.equals(text)) return text;
        }
        return null;
    }

    private void resolveFlowSalesName(Map<String, Object> row, Map<String, String> cache) {
        if (row == null) return;
        Object idValue = row.get("salesId") == null ? row.get("id") : row.get("salesId");
        if (idValue == null) return;
        String id = String.valueOf(idValue);
        Object nameValue = row.get("salesName") == null ? row.get("name") : row.get("salesName");
        String name = nameValue == null ? "" : String.valueOf(nameValue).trim();
        if (name.isEmpty() || name.equals(id)) {
            if (!cache.containsKey(id)) {
                String resolved = id;
                try {
                    UserEntity user = userService.getInfo(id);
                    if (user != null && user.getRealName() != null && !user.getRealName().trim().isEmpty()) {
                        resolved = user.getRealName().trim();
                    }
                } catch (Exception ignore) {
                    // Retain the original owner identifier if the account is no longer available.
                }
                cache.put(id, resolved);
            }
            if (row.containsKey("salesId") || row.containsKey("salesName")) {
                row.put("salesName", cache.get(id));
            } else {
                row.put("name", cache.get(id));
            }
        }
    }

    private Date[] resolveRange(Long startMs, Long endMs) {
        Calendar cal = Calendar.getInstance();
        Date endExclusive;
        Date start;
        if (endMs != null && endMs > 0) {
            cal.setTimeInMillis(endMs);
            // 结束日次日 0 点，便于 < endExclusive
            cal.add(Calendar.DAY_OF_MONTH, 1);
            clearTime(cal);
            endExclusive = cal.getTime();
        } else {
            clearTime(cal);
            cal.add(Calendar.DAY_OF_MONTH, 1);
            endExclusive = cal.getTime();
        }
        if (startMs != null && startMs > 0) {
            cal.setTimeInMillis(startMs);
            clearTime(cal);
            start = cal.getTime();
        } else {
            cal.setTime(endExclusive);
            cal.add(Calendar.DAY_OF_MONTH, -30);
            start = cal.getTime();
        }
        if (!start.before(endExclusive)) {
            cal.setTime(endExclusive);
            cal.add(Calendar.DAY_OF_MONTH, -7);
            start = cal.getTime();
        }
        return new Date[]{start, endExclusive};
    }

    private void clearTime(Calendar cal) {
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
    }

    private Map<String, Long> safeCounts(Date start, Date end) {
        Map<String, Long> m = new LinkedHashMap<>();
        m.put("supplierActive", safeCount(() -> supplierMapper.selectCount(eqStatus(KcgSupplierEntity.class, "supplierStatus", "合作中"))));
        m.put("supplierPending", safeCount(() -> supplierMapper.selectCount(eqStatus(KcgSupplierEntity.class, "supplierStatus", "合作审核中"))));
        m.put("supplierInRange", safeCount(() -> supplierMapper.selectCount(between(KcgSupplierEntity.class, start, end))));
        m.put("skuTotal", safeCount(() -> productMapper.selectCount(new QueryWrapper<>())));
        m.put("skuInRange", safeCount(() -> productMapper.selectCount(between(KcgProductEntity.class, start, end))));
        m.put("purchasePending", safeCount(() -> purchaseMapper.selectCount(eqStatus(KcgPurchaseEntity.class, "poStatus", "approving"))));
        m.put("purchaseInRange", safeCount(() -> purchaseMapper.selectCount(between(KcgPurchaseEntity.class, start, end))));
        m.put("purchaseShipping", safeCount(() -> {
            QueryWrapper<KcgPurchaseEntity> qw = new QueryWrapper<>();
            qw.in("poStatus", "toShip", "shipping", "domesticToShip", "firstLegShipping", "firstLegToShip");
            return purchaseMapper.selectCount(qw);
        }));
        m.put("domesticPending", safeCount(() -> {
            QueryWrapper<KcgDomesticInboundEntity> qw = new QueryWrapper<>();
            qw.in("status", "pending_accept", "pending_alloc", "pendingAccept", "pendingAlloc");
            return domesticInboundMapper.selectCount(qw);
        }));
        m.put("domesticInRange", safeCount(() -> domesticInboundMapper.selectCount(between(KcgDomesticInboundEntity.class, start, end))));
        m.put("firstMileTransit", safeCount(() -> {
            QueryWrapper<KcgFirstMileEntity> qw = new QueryWrapper<>();
            qw.in("status", "in_transit", "pending_ship", "pending_pack");
            return firstMileMapper.selectCount(qw);
        }));
        m.put("firstMileInRange", safeCount(() -> firstMileMapper.selectCount(between(KcgFirstMileEntity.class, start, end))));
        m.put("overseasPending", safeCount(() -> {
            QueryWrapper<KcgOverseasInboundEntity> qw = new QueryWrapper<>();
            qw.in("status", "pending_accept", "pending_alloc", "pendingAccept", "pendingAlloc");
            return overseasInboundMapper.selectCount(qw);
        }));
        m.put("storeTotal", safeCount(() -> storeMapper.selectCount(new QueryWrapper<>())));
        m.put("salesPending", safeCount(() -> {
            QueryWrapper<KcgStoreSoEntity> qw = new QueryWrapper<>();
            qw.and(w -> w.eq("auditStatus", "pending").or().eq("status", "pending").or().eq("status", "draft"));
            return storeSoMapper.selectCount(qw);
        }));
        m.put("salesInRange", safeCount(() -> storeSoMapper.selectCount(between(KcgStoreSoEntity.class, start, end))));
        m.put("financePending", safeCount(() -> {
            QueryWrapper<KcgCreditMemoEntity> qw = new QueryWrapper<>();
            qw.and(w -> w.eq("status", "pending").or().eq("status", "draft").or().eq("status", "待确认"));
            return creditMemoMapper.selectCount(qw);
        }));
        return m;
    }

    private long safeCount(CountCall call) {
        try {
            Long n = call.get();
            return n == null ? 0L : n;
        } catch (Exception e) {
            log.warn("[KcgPortal] count failed: {}", e.getMessage());
            return 0L;
        }
    }

    @FunctionalInterface
    private interface CountCall {
        Long get();
    }

    private <T> QueryWrapper<T> between(Class<T> clazz, Date start, Date end) {
        QueryWrapper<T> qw = new QueryWrapper<>();
        qw.ge("f_creator_time", start).lt("f_creator_time", end);
        return qw;
    }

    private <T> QueryWrapper<T> eqStatus(Class<T> clazz, String col, String val) {
        QueryWrapper<T> qw = new QueryWrapper<>();
        qw.eq(col, val);
        return qw;
    }

    private List<Map<String, Object>> buildKpis(Map<String, Long> c) {
        List<Map<String, Object>> list = new ArrayList<>();
        list.add(kpi("supplierActive", "合作中供应商", c.get("supplierActive"), "master", "/kcg/supplierCenter/index"));
        list.add(kpi("supplierPending", "供应商待审", c.get("supplierPending"), "master", "/kcg/supplierCenter/index"));
        list.add(kpi("skuTotal", "商品 SKU", c.get("skuTotal"), "master", "/kcg/productCenter/index"));
        list.add(kpi("purchasePending", "采购待审", c.get("purchasePending"), "purchase", "/kcg/purchaseCenter/index"));
        list.add(kpi("purchaseShipping", "采购在途", c.get("purchaseShipping"), "purchase", "/kcg/purchaseCenter/index"));
        list.add(kpi("domesticPending", "国内待入库", c.get("domesticPending"), "warehouse", "/kcg/domesticInbound/index"));
        list.add(kpi("firstMileTransit", "头程在途", c.get("firstMileTransit"), "warehouse", "/kcg/firstMile/index"));
        list.add(kpi("overseasPending", "海外待入库", c.get("overseasPending"), "warehouse", "/kcg/inbound/index"));
        list.add(kpi("storeTotal", "门店数", c.get("storeTotal"), "sales", "/kcg/storeMgmt/store/index"));
        list.add(kpi("salesPending", "销售待审", c.get("salesPending"), "sales", "/kcg/salesOrder/index"));
        return list;
    }

    private Map<String, Object> kpi(String key, String label, Long value, String stage, String path) {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("key", key);
        m.put("label", label);
        m.put("value", value == null ? 0 : value);
        m.put("stage", stage);
        m.put("path", path);
        return m;
    }

    private Map<String, Object> buildTodoBar(Map<String, Long> c) {
        Map<String, Object> bar = new LinkedHashMap<>();
        bar.put("labels", Arrays.asList("供应商待审", "采购待审", "国内待入库", "头程在途", "海外待入库", "销售待审", "财务待办"));
        bar.put("values", Arrays.asList(
                nz(c.get("supplierPending")),
                nz(c.get("purchasePending")),
                nz(c.get("domesticPending")),
                nz(c.get("firstMileTransit")),
                nz(c.get("overseasPending")),
                nz(c.get("salesPending")),
                nz(c.get("financePending"))
        ));
        return bar;
    }

    private long nz(Long v) {
        return v == null ? 0L : v;
    }

    private List<Map<String, Object>> buildPie(String view, Date start, Date end) {
        try {
            List<Map<String, Object>> rows;
            if ("purchase".equals(view)) {
                rows = portalMapper.piePurchaseStatus(start, end);
            } else if ("warehouse".equals(view)) {
                rows = portalMapper.pieFirstMileStatus(start, end);
            } else if ("sales".equals(view)) {
                rows = portalMapper.pieSalesStatus(start, end);
            } else {
                rows = portalMapper.pieSupplierStatus(start, end);
            }
            return normalizePie(rows);
        } catch (Exception e) {
            log.warn("[KcgPortal] pie failed: {}", e.getMessage());
            return null;
        }
    }

    private List<Map<String, Object>> normalizePie(List<Map<String, Object>> rows) {
        List<Map<String, Object>> out = new ArrayList<>();
        if (rows == null) return out;
        for (Map<String, Object> row : rows) {
            Map<String, Object> item = new LinkedHashMap<>();
            item.put("name", String.valueOf(row.get("name")));
            Object val = row.get("value");
            item.put("value", val instanceof Number ? ((Number) val).longValue() : 0L);
            out.add(item);
        }
        return out;
    }

    private Map<String, Object> buildTrend(Date start, Date end) {
        Map<String, Long> purchase = toDayMap(safeTrend(() -> portalMapper.trendPurchase(start, end)));
        Map<String, Long> inbound = toDayMap(safeTrend(() -> portalMapper.trendDomesticInbound(start, end)));
        Map<String, Long> sales = toDayMap(safeTrend(() -> portalMapper.trendSales(start, end)));

        List<String> dates = new ArrayList<>();
        List<Long> purchaseSeries = new ArrayList<>();
        List<Long> inboundSeries = new ArrayList<>();
        List<Long> salesSeries = new ArrayList<>();

        Calendar cal = Calendar.getInstance();
        cal.setTime(start);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        SimpleDateFormat labelFmt = new SimpleDateFormat("M/d");
        while (cal.getTime().before(end)) {
            String key = sdf.format(cal.getTime());
            dates.add(labelFmt.format(cal.getTime()));
            purchaseSeries.add(purchase.getOrDefault(key, 0L));
            inboundSeries.add(inbound.getOrDefault(key, 0L));
            salesSeries.add(sales.getOrDefault(key, 0L));
            cal.add(Calendar.DAY_OF_MONTH, 1);
        }

        Map<String, Object> trend = new LinkedHashMap<>();
        trend.put("dates", dates);
        trend.put("purchase", purchaseSeries);
        trend.put("inbound", inboundSeries);
        trend.put("sales", salesSeries);
        return trend;
    }

    private List<Map<String, Object>> safeTrend(TrendCall call) {
        try {
            return call.get();
        } catch (Exception e) {
            log.warn("[KcgPortal] trend failed: {}", e.getMessage());
            return Collections.emptyList();
        }
    }

    @FunctionalInterface
    private interface TrendCall {
        List<Map<String, Object>> get();
    }

    private Map<String, Long> toDayMap(List<Map<String, Object>> rows) {
        Map<String, Long> map = new HashMap<>();
        if (rows == null) return map;
        for (Map<String, Object> row : rows) {
            Object d = row.get("d");
            Object cnt = row.get("cnt");
            if (d != null && cnt instanceof Number) {
                map.put(String.valueOf(d), ((Number) cnt).longValue());
            }
        }
        return map;
    }

    private List<Map<String, Object>> buildHotProducts(Date start, Date end) {
        List<Map<String, Object>> list = new ArrayList<>();
        try {
            QueryWrapper<KcgProductEntity> qw = new QueryWrapper<>();
            qw.ge("f_creator_time", start).lt("f_creator_time", end)
                    .orderByDesc("f_creator_time")
                    .last("LIMIT 12");
            List<KcgProductEntity> rows = productMapper.selectList(qw);
            if (rows == null || rows.isEmpty()) {
                QueryWrapper<KcgProductEntity> qw2 = new QueryWrapper<>();
                qw2.orderByDesc("f_creator_time").last("LIMIT 12");
                rows = productMapper.selectList(qw2);
            }
            if (rows == null) return list;
            for (KcgProductEntity p : rows) {
                Map<String, Object> item = new LinkedHashMap<>();
                item.put("id", p.getId());
                item.put("name", p.getProductName());
                item.put("skuCode", p.getSkuCode());
                item.put("salePrice", p.getSalePrice() == null ? BigDecimal.ZERO : p.getSalePrice());
                item.put("purchasePrice", p.getPurchasePrice() == null ? BigDecimal.ZERO : p.getPurchasePrice());
                item.put("image", firstImage(p.getProductImages()));
                item.put("path", "/kcg/productCenter/index");
                list.add(item);
            }
        } catch (Exception e) {
            log.warn("[KcgPortal] hotProducts failed: {}", e.getMessage());
        }
        return list;
    }

    private String firstImage(String productImages) {
        if (productImages == null || productImages.trim().isEmpty()) return "";
        String raw = productImages.trim();
        try {
            if (raw.startsWith("[")) {
                JSONArray arr = JSON.parseArray(raw);
                if (arr != null && !arr.isEmpty()) {
                    Object first = arr.get(0);
                    if (first instanceof String) return (String) first;
                    if (first instanceof Map) {
                        Object url = ((Map<?, ?>) first).get("url");
                        if (url == null) url = ((Map<?, ?>) first).get("fileUrl");
                        if (url == null) url = ((Map<?, ?>) first).get("thumbUrl");
                        return url == null ? "" : String.valueOf(url);
                    }
                }
            }
            if (raw.startsWith("{")) {
                Map<?, ?> obj = JSON.parseObject(raw);
                Object url = obj.get("url");
                if (url == null) url = obj.get("fileUrl");
                return url == null ? "" : String.valueOf(url);
            }
            if (raw.contains(",")) return raw.split(",")[0].trim();
            return raw;
        } catch (Exception e) {
            return raw.length() > 8 ? raw : "";
        }
    }

    private List<Map<String, Object>> buildTodos(Map<String, Long> c) {
        List<Map<String, Object>> list = new ArrayList<>();
        addTodo(list, "supplierPending", "供应商", nz(c.get("supplierPending")) + " 家待合作审核", "/kcg/supplierCenter/index", nz(c.get("supplierPending")));
        addTodo(list, "purchasePending", "采购", nz(c.get("purchasePending")) + " 笔采购待审", "/kcg/purchaseCenter/index", nz(c.get("purchasePending")));
        addTodo(list, "domesticPending", "仓储", nz(c.get("domesticPending")) + " 单国内待入库", "/kcg/domesticInbound/index", nz(c.get("domesticPending")));
        addTodo(list, "firstMileTransit", "仓储", nz(c.get("firstMileTransit")) + " 单头程在途", "/kcg/firstMile/index", nz(c.get("firstMileTransit")));
        addTodo(list, "overseasPending", "仓储", nz(c.get("overseasPending")) + " 单海外待入库", "/kcg/inbound/index", nz(c.get("overseasPending")));
        addTodo(list, "salesPending", "销售", nz(c.get("salesPending")) + " 笔销售待审", "/kcg/salesOrder/index", nz(c.get("salesPending")));
        addTodo(list, "financePending", "财务", nz(c.get("financePending")) + " 笔财务待办", "/kcg/finance/index", nz(c.get("financePending")));
        return list;
    }

    private void addTodo(List<Map<String, Object>> list, String id, String tag, String title, String path, long count) {
        if (count <= 0) return;
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("id", id);
        m.put("tag", tag);
        m.put("title", title);
        m.put("path", path);
        m.put("count", count);
        list.add(m);
    }

    private List<Map<String, Object>> buildRecentDocs(Date start, Date end) {
        List<Map<String, Object>> list = new ArrayList<>();
        try {
            QueryWrapper<KcgPurchaseEntity> pqw = new QueryWrapper<>();
            pqw.ge("f_creator_time", start).lt("f_creator_time", end)
                    .orderByDesc("f_creator_time").last("LIMIT 6");
            List<KcgPurchaseEntity> pos = purchaseMapper.selectList(pqw);
            if (pos != null) {
                for (KcgPurchaseEntity po : pos) {
                    Map<String, Object> row = new LinkedHashMap<>();
                    row.put("id", "po-" + po.getId());
                    row.put("billNo", po.getPoNo());
                    row.put("title", po.getSupplierName() == null ? "采购单" : po.getSupplierName());
                    row.put("status", po.getPoStatus() == null ? "-" : po.getPoStatus());
                    row.put("type", "采购");
                    row.put("path", "/kcg/purchaseCenter/index");
                    list.add(row);
                }
            }
        } catch (Exception e) {
            log.warn("[KcgPortal] recent purchase failed: {}", e.getMessage());
        }
        try {
            QueryWrapper<KcgStoreSoEntity> sqw = new QueryWrapper<>();
            sqw.ge("f_creator_time", start).lt("f_creator_time", end)
                    .orderByDesc("f_creator_time").last("LIMIT 6");
            List<KcgStoreSoEntity> sos = storeSoMapper.selectList(sqw);
            if (sos != null) {
                for (KcgStoreSoEntity so : sos) {
                    Map<String, Object> row = new LinkedHashMap<>();
                    row.put("id", "so-" + so.getId());
                    row.put("billNo", so.getSoNo());
                    row.put("title", so.getStoreName() == null ? "销售订单" : so.getStoreName());
                    row.put("status", so.getStatus() == null ? (so.getAuditStatus() == null ? "-" : so.getAuditStatus()) : so.getStatus());
                    row.put("type", "销售");
                    row.put("path", "/kcg/salesOrder/index");
                    list.add(row);
                }
            }
        } catch (Exception e) {
            log.warn("[KcgPortal] recent sales failed: {}", e.getMessage());
        }
        if (list.size() > 10) {
            return list.subList(0, 10);
        }
        return list;
    }
}
