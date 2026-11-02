package com.kingcmaioa.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.kingcmaioa.entity.KcgClueOrderEntity;
import com.kingcmaioa.entity.KcgClueOrderLineEntity;
import com.kingcmaioa.mapper.KcgClueOrderLineMapper;
import com.kingcmaioa.mapper.KcgClueOrderMapper;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;

/**
 * 线索订单读写（MyBatis → MySQL master，与采购单同级；不再使用 JdbcTemplate / PG）
 */
@Component
@DS("master")
@RequiredArgsConstructor
public class KcgClueOrderHelper {

    private final KcgClueOrderMapper orderMapper;
    private final KcgClueOrderLineMapper lineMapper;

    @SuppressWarnings("unchecked")
    public Map<String, Object> create(Map<String, Object> body) {
        if (body == null) {
            throw new IllegalArgumentException("请求体不能为空");
        }
        List<Map<String, Object>> lines = (List<Map<String, Object>>) body.get("lines");
        if (lines == null || lines.isEmpty()) {
            throw new IllegalArgumentException("请至少添加一条商品需求");
        }

        String id = RandomUtil.uuId();
        String no = nextClueNo();
        String creatorName = str(body.get("creatorName"), "美国销售");
        String attachFiles = str(body.get("attachFiles"), "");
        if (attachFiles != null && attachFiles.length() > 500_000) {
            attachFiles = attachFiles.substring(0, 500_000);
        }

        KcgClueOrderEntity order = new KcgClueOrderEntity();
        order.setId(id);
        order.setOrderNo(no);
        order.setCreatorName(creatorName);
        order.setPurpose(str(body.get("purpose"), ""));
        order.setExpectArriveDate(parseDate(body.get("expectArriveDate")));
        order.setDomesticWarehouse(str(body.get("domesticWarehouse"), null));
        order.setDomesticWarehouseId(str(body.get("domesticWarehouseId"), null));
        order.setResearchNote(str(body.get("researchNote"), ""));
        order.setResearchSource(str(body.get("researchSource"), ""));
        order.setListReason(str(body.get("listReason"), ""));
        order.setTargetPriceRef(str(body.get("targetPriceRef"), ""));
        order.setAttachFiles(attachFiles);
        order.setAuditStatus("pending");
        order.setPurchaseLink("未合并");
        order.setAuditHistory(appendHistory(null, "提交", creatorName, "提交审批"));
        order.setCreatorTime(new Date());
        orderMapper.insert(order);

        for (Map<String, Object> l : lines) {
            if (l == null) {
                continue;
            }
            Object qtyObj = l.get("qty");
            BigDecimal qty = qtyObj == null ? BigDecimal.ONE : toDec(qtyObj);
            if (qty.compareTo(BigDecimal.ZERO) <= 0) {
                continue;
            }
            Object priceObj = l.get("refPrice");
            BigDecimal refPrice = priceObj == null || "".equals(String.valueOf(priceObj))
                    ? null : toDec(priceObj);

            KcgClueOrderLineEntity line = new KcgClueOrderLineEntity();
            line.setId(RandomUtil.uuId());
            line.setOrderId(id);
            line.setProductId(str(l.get("productId"), null));
            line.setSkuCode(str(l.get("skuCode"), null));
            line.setProductName(str(l.get("productName"), null));
            line.setPackSpec(str(l.get("packSpec"), null));
            line.setQty(qty);
            line.setRefPrice(refPrice);
            line.setCurrency(str(l.get("currency"), "CNY"));
            line.setMarketNote(str(l.get("marketNote"), null));
            line.setSupplierId(str(l.get("supplierId"), null));
            line.setSupplierName(str(l.get("supplierName"), null));
            line.setPurchaseUnit(str(l.get("purchaseUnit"), "盒"));
            line.setPurchasedQty(BigDecimal.ZERO);
            lineMapper.insert(line);
        }

        Map<String, Object> r = new LinkedHashMap<>();
        r.put("id", id);
        r.put("orderNo", no);
        r.put("auditStatus", "pending");
        return r;
    }

    public Map<String, Object> list(Map<String, Object> query) {
        LambdaQueryWrapper<KcgClueOrderEntity> qw = buildListQuery(query);
        long current = parseLong(query, "currentPage", 1L);
        long size = parseLong(query, "pageSize", 20L);
        if (current <= 0) {
            current = 1;
        }
        if (size <= 0) {
            size = 20;
        }
        if (size > 200) {
            size = 200;
        }
        Long total = orderMapper.selectCount(qw);
        long offset = (current - 1) * size;
        qw.orderByDesc(KcgClueOrderEntity::getCreatorTime)
                .last("LIMIT " + offset + "," + size);
        List<KcgClueOrderEntity> orders = orderMapper.selectList(qw);
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("list", toListRows(orders));
        result.put("total", total == null ? 0L : total);
        return result;
    }

    private LambdaQueryWrapper<KcgClueOrderEntity> buildListQuery(Map<String, Object> query) {
        LambdaQueryWrapper<KcgClueOrderEntity> qw = new LambdaQueryWrapper<>();
        if (query == null) {
            return qw;
        }
        String kw = str(query.get("keyword"), null);
        if (StringUtil.isNotEmpty(kw)) {
            String like = "%" + kw + "%";
            qw.and(w -> w.like(KcgClueOrderEntity::getOrderNo, kw)
                    .or()
                    .apply("EXISTS (SELECT 1 FROM mt_kcg_clue_order_line l WHERE l.orderId=f_id "
                            + "AND (l.skuCode LIKE {0} OR l.productName LIKE {0}))", like));
        }
        String creator = str(query.get("creatorName"), null);
        if (StringUtil.isNotEmpty(creator)) {
            qw.like(KcgClueOrderEntity::getCreatorName, creator);
        }
        String status = str(query.get("auditStatus"), null);
        if (StringUtil.isNotEmpty(status) && !"all".equalsIgnoreCase(status)) {
            if ("pending".equalsIgnoreCase(status)) {
                qw.in(KcgClueOrderEntity::getAuditStatus, "pending", "sales_pending", "purchase_pending");
            } else if ("audited".equalsIgnoreCase(status) || "approved".equalsIgnoreCase(status)) {
                qw.in(KcgClueOrderEntity::getAuditStatus, "audited", "approved");
            } else if ("merged".equalsIgnoreCase(status)) {
                qw.eq(KcgClueOrderEntity::getAuditStatus, "merged");
            } else if ("rejected".equalsIgnoreCase(status)) {
                qw.eq(KcgClueOrderEntity::getAuditStatus, "rejected");
            } else {
                qw.eq(KcgClueOrderEntity::getAuditStatus, status);
            }
        }
        String purchaseLink = str(query.get("purchaseLink"), null);
        if (StringUtil.isNotEmpty(purchaseLink) && !"all".equalsIgnoreCase(purchaseLink)) {
            if ("merged".equalsIgnoreCase(purchaseLink) || "linked".equalsIgnoreCase(purchaseLink)) {
                qw.eq(KcgClueOrderEntity::getAuditStatus, "merged");
            } else if ("none".equalsIgnoreCase(purchaseLink) || "unmerged".equalsIgnoreCase(purchaseLink)
                    || "partial".equalsIgnoreCase(purchaseLink)) {
                qw.in(KcgClueOrderEntity::getAuditStatus, "audited", "approved")
                        .apply("EXISTS (SELECT 1 FROM mt_kcg_clue_order_line l WHERE l.orderId=f_id "
                                + "AND GREATEST(IFNULL(l.qty,0)-IFNULL(l.purchasedQty,0),0) > 0)");
            }
        }
        return qw;
    }

    private long parseLong(Map<String, Object> query, String key, long def) {
        if (query == null || query.get(key) == null) {
            return def;
        }
        try {
            return Long.parseLong(String.valueOf(query.get(key)).trim());
        } catch (Exception e) {
            return def;
        }
    }

    public Map<String, Object> counts() {
        Map<String, Object> m = new LinkedHashMap<>();
        Long all = orderMapper.countAll();
        Long pending = orderMapper.countPending();
        Long audited = orderMapper.countAudited();
        Long merged = orderMapper.countMerged();
        m.put("all", all == null ? 0 : all);
        m.put("pending", pending == null ? 0 : pending);
        m.put("audited", audited == null ? 0 : audited);
        m.put("merged", merged == null ? 0 : merged);
        return m;
    }

    public Map<String, Object> detail(String id) {
        if (StringUtil.isEmpty(id)) {
            throw new IllegalArgumentException("缺少线索单ID");
        }
        KcgClueOrderEntity order = orderMapper.selectById(id);
        if (order == null) {
            throw new IllegalArgumentException("线索单不存在");
        }
        Map<String, Object> row = orderToMap(order);
        List<KcgClueOrderLineEntity> lines = lineMapper.listByOrderId(id);
        List<Map<String, Object>> lineMaps = new ArrayList<>();
        for (KcgClueOrderLineEntity l : lines) {
            lineMaps.add(lineToMap(l));
        }
        row.put("lines", lineMaps);
        return row;
    }

    public void audit(String id, boolean pass, String opinion, String auditor) {
        if (StringUtil.isEmpty(id)) {
            throw new IllegalArgumentException("请选择线索单");
        }
        KcgClueOrderEntity order = orderMapper.selectById(id);
        if (order == null) {
            throw new IllegalArgumentException("线索单不存在");
        }
        String status = order.getAuditStatus();
        if ("merged".equals(status)) {
            throw new IllegalArgumentException("已合并采购，不可再审");
        }
        if (("audited".equals(status) || "approved".equals(status)) && pass) {
            return;
        }
        order.setAuditStatus(pass ? "audited" : "rejected");
        order.setAuditHistory(appendHistory(order.getAuditHistory(),
                pass ? "审核通过" : "驳回",
                StringUtil.isNotEmpty(auditor) ? auditor : "审核人",
                opinion));
        orderMapper.updateById(order);
    }

    public List<Map<String, Object>> selectApprovedLines(List<String> orderIds) {
        if (orderIds == null || orderIds.isEmpty()) {
            return new ArrayList<>();
        }
        List<KcgClueOrderEntity> orders = orderMapper.selectList(new LambdaQueryWrapper<KcgClueOrderEntity>()
                .in(KcgClueOrderEntity::getId, orderIds)
                .in(KcgClueOrderEntity::getAuditStatus, "audited", "approved"));
        if (orders.isEmpty()) {
            return new ArrayList<>();
        }
        Map<String, KcgClueOrderEntity> orderMap = new LinkedHashMap<>();
        List<String> approvedIds = new ArrayList<>();
        for (KcgClueOrderEntity o : orders) {
            orderMap.put(o.getId(), o);
            approvedIds.add(o.getId());
        }
        List<KcgClueOrderLineEntity> lines = lineMapper.selectList(new LambdaQueryWrapper<KcgClueOrderLineEntity>()
                .in(KcgClueOrderLineEntity::getOrderId, approvedIds));
        List<Map<String, Object>> result = new ArrayList<>();
        for (KcgClueOrderLineEntity l : lines) {
            KcgClueOrderEntity o = orderMap.get(l.getOrderId());
            if (o == null) {
                continue;
            }
            Map<String, Object> row = new LinkedHashMap<>();
            row.put("orderId", l.getOrderId());
            row.put("orderNo", o.getOrderNo());
            row.put("creatorName", o.getCreatorName());
            row.put("purpose", o.getPurpose());
            row.put("expectArriveDate", o.getExpectArriveDate());
            row.put("domesticWarehouse", o.getDomesticWarehouse());
            row.put("domesticWarehouseId", o.getDomesticWarehouseId());
            row.put("researchNote", o.getResearchNote());
            row.put("researchSource", o.getResearchSource());
            row.put("listReason", o.getListReason());
            row.put("targetPriceRef", o.getTargetPriceRef());
            row.put("attachFiles", o.getAttachFiles());
            row.put("productId", l.getProductId());
            row.put("skuCode", l.getSkuCode());
            row.put("productName", l.getProductName());
            row.put("packSpec", l.getPackSpec());
            row.put("qty", l.getQty());
            row.put("refPrice", l.getRefPrice());
            row.put("currency", l.getCurrency());
            row.put("marketNote", l.getMarketNote());
            row.put("supplierId", l.getSupplierId());
            row.put("supplierName", l.getSupplierName());
            row.put("purchaseUnit", l.getPurchaseUnit());
            row.put("purchasedQty", l.getPurchasedQty() == null ? BigDecimal.ZERO : l.getPurchasedQty());
            result.add(row);
        }
        return result;
    }

    public void markMerged(List<String> orderIds, String poNos) {
        if (orderIds == null || orderIds.isEmpty()) {
            return;
        }
        String linkBase = StringUtil.isNotEmpty(poNos) ? poNos : "";
        for (String id : orderIds) {
            BigDecimal remain = orderMapper.sumRemainQty(id);
            if (remain == null) {
                remain = BigDecimal.ZERO;
            }
            if (remain.compareTo(BigDecimal.ZERO) <= 0) {
                String link = StringUtil.isNotEmpty(linkBase) ? ("已入 " + linkBase) : "已采购";
                orderMapper.updateStatusAndLink(id, "merged", link);
            } else {
                String link = StringUtil.isNotEmpty(linkBase) ? ("部分已入 " + linkBase) : "部分采购";
                orderMapper.updateLinkIfApproved(id, link);
            }
        }
    }

    public void addPurchasedQty(String orderId, String productId, BigDecimal qty) {
        if (StringUtil.isEmpty(orderId) || StringUtil.isEmpty(productId) || qty == null) {
            return;
        }
        lineMapper.addPurchasedQty(orderId, productId, qty);
    }

    public Map<String, Object> previewBySupplier(List<String> orderIds) {
        List<Map<String, Object>> lines = selectApprovedLines(orderIds);
        if (lines == null || lines.isEmpty()) {
            throw new IllegalArgumentException("所选线索订单无可采购行（须为已通过且未完全采购）");
        }
        List<Map<String, Object>> remain = new ArrayList<>();
        for (Map<String, Object> l : lines) {
            BigDecimal qty = toDec(l.get("qty"));
            BigDecimal bought = toDec(l.get("purchasedQty"));
            BigDecimal left = qty.subtract(bought);
            if (left.compareTo(BigDecimal.ZERO) <= 0) {
                continue;
            }
            Map<String, Object> copy = new LinkedHashMap<>(l);
            copy.put("remainQty", left);
            remain.add(copy);
        }
        if (remain.isEmpty()) {
            throw new IllegalArgumentException("所选线索订单已无未采购数量");
        }

        Map<String, List<Map<String, Object>>> bySupplier = new LinkedHashMap<>();
        for (Map<String, Object> l : remain) {
            String sid = String.valueOf(l.get("supplierId") == null || "".equals(String.valueOf(l.get("supplierId")))
                    ? "unknown" : l.get("supplierId"));
            bySupplier.computeIfAbsent(sid, k -> new ArrayList<>()).add(l);
        }

        List<String> sourceNos = new ArrayList<>();
        for (Map<String, Object> l : remain) {
            String ono = str(l.get("orderNo"), null);
            if (StringUtil.isNotEmpty(ono) && !sourceNos.contains(ono)) {
                sourceNos.add(ono);
            }
        }

        List<Map<String, Object>> groups = new ArrayList<>();
        int idx = 0;
        BigDecimal totalRemain = BigDecimal.ZERO;
        for (Map.Entry<String, List<Map<String, Object>>> e : bySupplier.entrySet()) {
            Map<String, Map<String, Object>> productMap = new LinkedHashMap<>();
            for (Map<String, Object> l : e.getValue()) {
                String pid = String.valueOf(l.get("productId"));
                BigDecimal left = toDec(l.get("remainQty"));
                totalRemain = totalRemain.add(left);
                Map<String, Object> row = productMap.get(pid);
                if (row == null) {
                    row = new LinkedHashMap<>();
                    row.put("productId", pid);
                    row.put("skuCode", l.get("skuCode"));
                    row.put("productName", l.get("productName"));
                    row.put("packSpec", l.get("packSpec"));
                    row.put("purchaseUnit", str(l.get("purchaseUnit"), "盒"));
                    row.put("currency", str(l.get("currency"), "CNY"));
                    row.put("unitPrice", l.get("refPrice") == null ? BigDecimal.ZERO : toDec(l.get("refPrice")));
                    row.put("marketNote", str(l.get("marketNote"), ""));
                    row.put("qty", BigDecimal.ZERO);
                    row.put("sources", new ArrayList<Map<String, Object>>());
                    productMap.put(pid, row);
                } else {
                    String note = str(l.get("marketNote"), null);
                    if (StringUtil.isNotEmpty(note)) {
                        String old = str(row.get("marketNote"), "");
                        if (StringUtil.isEmpty(old)) {
                            row.put("marketNote", note);
                        } else if (!old.contains(note)) {
                            row.put("marketNote", old + "；" + note);
                        }
                    }
                    if (row.get("productName") == null && l.get("productName") != null) {
                        row.put("productName", l.get("productName"));
                    }
                    if (row.get("packSpec") == null && l.get("packSpec") != null) {
                        row.put("packSpec", l.get("packSpec"));
                    }
                }
                row.put("qty", toDec(row.get("qty")).add(left));
                @SuppressWarnings("unchecked")
                List<Map<String, Object>> sources = (List<Map<String, Object>>) row.get("sources");
                Map<String, Object> src = new LinkedHashMap<>();
                src.put("orderId", l.get("orderId"));
                src.put("orderNo", l.get("orderNo"));
                src.put("qty", left);
                src.put("creatorName", l.get("creatorName"));
                src.put("purpose", l.get("purpose"));
                src.put("expectArriveDate", l.get("expectArriveDate"));
                src.put("domesticWarehouse", l.get("domesticWarehouse"));
                src.put("domesticWarehouseId", l.get("domesticWarehouseId"));
                src.put("researchNote", l.get("researchNote"));
                src.put("researchSource", l.get("researchSource"));
                src.put("listReason", l.get("listReason"));
                src.put("targetPriceRef", l.get("targetPriceRef"));
                src.put("attachFiles", l.get("attachFiles"));
                src.put("marketNote", l.get("marketNote"));
                sources.add(src);
            }
            List<Map<String, Object>> items = new ArrayList<>(productMap.values());
            for (Map<String, Object> item : items) {
                BigDecimal q = toDec(item.get("qty"));
                BigDecimal p = toDec(item.get("unitPrice"));
                item.put("lineAmount", q.multiply(p).setScale(2, RoundingMode.HALF_UP));
            }
            Map<String, Object> g = new LinkedHashMap<>();
            String supplierName = str(e.getValue().get(0).get("supplierName"), "未指定供应商");
            g.put("supplierId", "unknown".equals(e.getKey()) ? null : e.getKey());
            g.put("supplierName", supplierName);
            g.put("currency", str(e.getValue().get(0).get("currency"), "CNY"));
            List<String> purposes = new ArrayList<>();
            List<String> creators = new ArrayList<>();
            List<String> attachList = new ArrayList<>();
            List<String> researchNotes = new ArrayList<>();
            List<String> researchSources = new ArrayList<>();
            List<String> listReasons = new ArrayList<>();
            List<String> targetPriceRefs = new ArrayList<>();
            String earliestArrive = null;
            String domesticWarehouse = null;
            String domesticWarehouseId = null;
            for (Map<String, Object> l : e.getValue()) {
                String purpose = str(l.get("purpose"), null);
                if (StringUtil.isNotEmpty(purpose) && !purposes.contains(purpose)) {
                    purposes.add(purpose);
                }
                String creator = str(l.get("creatorName"), null);
                if (StringUtil.isNotEmpty(creator) && !creators.contains(creator)) {
                    creators.add(creator);
                }
                String arrive = formatDate(l.get("expectArriveDate"));
                if (StringUtil.isNotEmpty(arrive)
                        && (earliestArrive == null || arrive.compareTo(earliestArrive) < 0)) {
                    earliestArrive = arrive;
                }
                if (StringUtil.isEmpty(domesticWarehouse)) {
                    String dw = str(l.get("domesticWarehouse"), null);
                    if (StringUtil.isNotEmpty(dw)) {
                        domesticWarehouse = dw;
                        domesticWarehouseId = str(l.get("domesticWarehouseId"), null);
                    }
                }
                String att = str(l.get("attachFiles"), null);
                if (StringUtil.isNotEmpty(att) && !attachList.contains(att)) {
                    attachList.add(att);
                }
                String rn = str(l.get("researchNote"), null);
                if (StringUtil.isNotEmpty(rn) && !researchNotes.contains(rn)) {
                    researchNotes.add(rn);
                }
                String rs = str(l.get("researchSource"), null);
                if (StringUtil.isNotEmpty(rs) && !researchSources.contains(rs)) {
                    researchSources.add(rs);
                }
                String lr = str(l.get("listReason"), null);
                if (StringUtil.isNotEmpty(lr) && !listReasons.contains(lr)) {
                    listReasons.add(lr);
                }
                String tpr = str(l.get("targetPriceRef"), null);
                if (StringUtil.isNotEmpty(tpr) && !targetPriceRefs.contains(tpr)) {
                    targetPriceRefs.add(tpr);
                }
            }
            g.put("purpose", String.join("；", purposes));
            g.put("creatorNames", String.join("、", creators));
            g.put("expectArriveDate", earliestArrive);
            g.put("domesticWarehouse", domesticWarehouse);
            g.put("domesticWarehouseId", domesticWarehouseId);
            g.put("attachFiles", attachList);
            g.put("researchNote", String.join("；", researchNotes));
            g.put("researchSource", String.join("；", researchSources));
            g.put("listReason", String.join("；", listReasons));
            g.put("targetPriceRef", String.join("；", targetPriceRefs));
            g.put("draftPoNo", nextDraftPoNo(++idx));
            g.put("itemCount", items.size());
            BigDecimal sub = BigDecimal.ZERO;
            for (Map<String, Object> item : items) {
                sub = sub.add(toDec(item.get("lineAmount")));
            }
            g.put("subtotal", sub);
            g.put("lines", items);
            groups.add(g);
        }

        Set<String> skus = new LinkedHashSet<>();
        for (Map<String, Object> g : groups) {
            @SuppressWarnings("unchecked")
            List<Map<String, Object>> ls = (List<Map<String, Object>>) g.get("lines");
            for (Map<String, Object> l : ls) {
                skus.add(String.valueOf(l.get("productId")));
            }
        }

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("clueOrderIds", orderIds);
        result.put("sourceOrderNos", sourceNos);
        result.put("totalQty", totalRemain);
        result.put("supplierCount", groups.size());
        result.put("poCount", groups.size());
        result.put("skuCount", skus.size());
        result.put("groups", groups);
        return result;
    }

    private List<Map<String, Object>> toListRows(List<KcgClueOrderEntity> orders) {
        List<Map<String, Object>> rows = new ArrayList<>();
        if (orders == null || orders.isEmpty()) {
            return rows;
        }
        List<String> orderIds = new ArrayList<>();
        for (KcgClueOrderEntity o : orders) {
            orderIds.add(o.getId());
        }
        List<KcgClueOrderLineEntity> allLines = lineMapper.selectList(
                new LambdaQueryWrapper<KcgClueOrderLineEntity>()
                        .in(KcgClueOrderLineEntity::getOrderId, orderIds)
                        .orderByAsc(KcgClueOrderLineEntity::getSkuCode));
        Map<String, List<KcgClueOrderLineEntity>> byOrder = new LinkedHashMap<>();
        for (KcgClueOrderLineEntity l : allLines) {
            byOrder.computeIfAbsent(l.getOrderId(), k -> new ArrayList<>()).add(l);
        }

        for (KcgClueOrderEntity o : orders) {
            Map<String, Object> row = orderToMap(o);
            List<KcgClueOrderLineEntity> lines = byOrder.getOrDefault(o.getId(), new ArrayList<>());
            int skuCount = 0;
            BigDecimal totalQty = BigDecimal.ZERO;
            BigDecimal remainQty = BigDecimal.ZERO;
            Set<String> suppliers = new LinkedHashSet<>();
            List<Map<String, Object>> products = new ArrayList<>();
            Set<String> seenPid = new LinkedHashSet<>();
            StringBuilder summary = new StringBuilder();

            for (KcgClueOrderLineEntity l : lines) {
                skuCount++;
                BigDecimal qty = l.getQty() == null ? BigDecimal.ZERO : l.getQty();
                BigDecimal bought = l.getPurchasedQty() == null ? BigDecimal.ZERO : l.getPurchasedQty();
                totalQty = totalQty.add(qty);
                BigDecimal left = qty.subtract(bought);
                if (left.compareTo(BigDecimal.ZERO) > 0) {
                    remainQty = remainQty.add(left);
                }
                if (StringUtil.isNotEmpty(l.getSupplierId())) {
                    suppliers.add(l.getSupplierId());
                } else {
                    suppliers.add("");
                }
                String pid = str(l.getProductId(), null);
                String name = str(l.getProductName(), null);
                if (StringUtil.isEmpty(name)) {
                    name = str(l.getSkuCode(), pid);
                }
                String key = pid != null ? pid : ("sku:" + name);
                if (!seenPid.contains(key) && (StringUtil.isNotEmpty(pid) || StringUtil.isNotEmpty(name))) {
                    seenPid.add(key);
                    Map<String, Object> p = new LinkedHashMap<>();
                    p.put("productId", pid);
                    p.put("skuCode", l.getSkuCode());
                    p.put("productName", name);
                    products.add(p);
                    if (summary.length() > 0) {
                        summary.append('、');
                    }
                    summary.append(name == null ? "-" : name);
                }
            }
            row.put("skuCount", skuCount);
            row.put("totalQty", totalQty);
            row.put("remainQty", remainQty);
            row.put("supplierCount", suppliers.size());
            row.put("productSummary", summary.toString());
            row.put("products", products);
            rows.add(row);
        }
        return rows;
    }

    private Map<String, Object> orderToMap(KcgClueOrderEntity o) {
        Map<String, Object> row = new LinkedHashMap<>();
        row.put("id", o.getId());
        row.put("orderNo", o.getOrderNo());
        row.put("creatorName", o.getCreatorName());
        row.put("purpose", o.getPurpose());
        row.put("expectArriveDate", o.getExpectArriveDate());
        row.put("domesticWarehouse", o.getDomesticWarehouse());
        row.put("domesticWarehouseId", o.getDomesticWarehouseId());
        row.put("researchNote", o.getResearchNote());
        row.put("researchSource", o.getResearchSource());
        row.put("listReason", o.getListReason());
        row.put("targetPriceRef", o.getTargetPriceRef());
        row.put("attachFiles", o.getAttachFiles());
        row.put("auditStatus", o.getAuditStatus());
        row.put("purchaseLink", StringUtil.isEmpty(o.getPurchaseLink()) ? "未合并" : o.getPurchaseLink());
        row.put("auditHistory", o.getAuditHistory());
        row.put("creatorTime", o.getCreatorTime());
        return row;
    }

    private Map<String, Object> lineToMap(KcgClueOrderLineEntity l) {
        Map<String, Object> row = new LinkedHashMap<>();
        row.put("id", l.getId());
        row.put("orderId", l.getOrderId());
        row.put("productId", l.getProductId());
        row.put("skuCode", l.getSkuCode());
        row.put("productName", l.getProductName());
        row.put("packSpec", l.getPackSpec());
        row.put("qty", l.getQty());
        row.put("refPrice", l.getRefPrice());
        row.put("currency", l.getCurrency());
        row.put("marketNote", l.getMarketNote());
        row.put("supplierId", l.getSupplierId());
        row.put("supplierName", l.getSupplierName());
        row.put("purchaseUnit", l.getPurchaseUnit());
        row.put("purchasedQty", l.getPurchasedQty() == null ? BigDecimal.ZERO : l.getPurchasedQty());
        return row;
    }

    private String nextDraftPoNo(int seq) {
        String ym = new SimpleDateFormat("yyyyMM").format(new Date());
        return "PO-CN-" + ym + "-" + String.format("%04d", 30 + seq);
    }

    private static BigDecimal toDec(Object v) {
        if (v == null || "".equals(String.valueOf(v))) {
            return BigDecimal.ZERO;
        }
        try {
            return new BigDecimal(String.valueOf(v));
        } catch (Exception e) {
            return BigDecimal.ZERO;
        }
    }

    private String nextClueNo() {
        String ym = new SimpleDateFormat("yyyyMM").format(new Date());
        int rnd = ThreadLocalRandom.current().nextInt(1000, 9999);
        return "CL-" + ym + "-" + String.format("%04d", rnd);
    }

    private static String str(Object v, String def) {
        if (v == null) {
            return def;
        }
        String s = String.valueOf(v).trim();
        return s.isEmpty() || "null".equalsIgnoreCase(s) ? def : s;
    }

    private static Date parseDate(Object v) {
        if (v == null) {
            return null;
        }
        if (v instanceof Date) {
            return (Date) v;
        }
        String s = String.valueOf(v).trim();
        if (s.isEmpty() || "null".equalsIgnoreCase(s)) {
            return null;
        }
        if (s.length() >= 10) {
            s = s.substring(0, 10).replace('/', '-');
        }
        try {
            return new SimpleDateFormat("yyyy-MM-dd").parse(s);
        } catch (ParseException e) {
            return null;
        }
    }

    private static String formatDate(Object v) {
        if (v == null) {
            return null;
        }
        if (v instanceof Date) {
            return new SimpleDateFormat("yyyy-MM-dd").format((Date) v);
        }
        String s = String.valueOf(v).trim();
        return s.isEmpty() || "null".equalsIgnoreCase(s) ? null : (s.length() >= 10 ? s.substring(0, 10) : s);
    }

    private static String appendHistory(String old, String action, String user, String opinion) {
        String ts = new SimpleDateFormat("MM-dd HH:mm").format(new Date());
        String line = action + " · " + user + " · " + ts
                + (StringUtil.isNotEmpty(opinion) ? (" · " + opinion) : "");
        if (StringUtil.isEmpty(old)) {
            return line;
        }
        return old + "\n" + line;
    }

    public void delete(String id) {
        if (StringUtil.isEmpty(id)) {
            return;
        }
        lineMapper.delete(new LambdaQueryWrapper<KcgClueOrderLineEntity>().eq(KcgClueOrderLineEntity::getOrderId, id));
        orderMapper.deleteById(id);
    }

    public void batchDelete(List<String> ids) {
        if (ids == null || ids.isEmpty()) {
            return;
        }
        for (String id : ids) {
            delete(id);
        }
    }

}
