package com.kingcmaioa.service.impl;

import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.entity.KcgDomesticStockEntity;
import com.kingcmaioa.entity.KcgDomesticStockLogEntity;
import com.kingcmaioa.entity.KcgProductEntity;
import com.kingcmaioa.entity.KcgPurchaseEntity;
import com.kingcmaioa.entity.KcgPurchaseItemEntity;
import com.kingcmaioa.entity.KcgWarehouseEntity;
import com.kingcmaioa.mapper.KcgDomesticStockLogMapper;
import com.kingcmaioa.mapper.KcgDomesticStockMapper;
import com.kingcmaioa.mapper.KcgProductMapper;
import com.kingcmaioa.mapper.KcgWarehouseMapper;
import com.kingcmaioa.model.kcgdomesticstock.KcgDomesticStockManualForm;
import com.kingcmaioa.model.kcgdomesticstock.KcgDomesticStockPagination;
import com.kingcmaioa.service.KcgDomesticStockService;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 国内仓库存
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class KcgDomesticStockServiceImpl extends SuperServiceImpl<KcgDomesticStockMapper, KcgDomesticStockEntity>
        implements KcgDomesticStockService {

    private final KcgDomesticStockLogMapper logMapper;
    private final KcgProductMapper productMapper;
    private final KcgWarehouseMapper warehouseMapper;

    @Override
    public List<KcgDomesticStockEntity> getList(KcgDomesticStockPagination pagination) {
        QueryWrapper<KcgDomesticStockEntity> qw = new QueryWrapper<>();
        if (StringUtil.isNotEmpty(pagination.getWarehouseCode())) {
            qw.eq("warehouseCode", pagination.getWarehouseCode().trim());
        }
        if (StringUtil.isNotEmpty(pagination.getKeyword())) {
            String kw = pagination.getKeyword().trim();
            qw.and(w -> w.like("skuCode", kw)
                    .or().like("productName", kw)
                    .or().like("productNameEn", kw)
                    .or().like("barcode", kw)
                    .or().like("brand", kw));
        }
        if (StringUtil.isNotEmpty(pagination.getCategory1())) {
            qw.eq("category1", pagination.getCategory1());
        }
        if (StringUtil.isNotEmpty(pagination.getBrand())) {
            qw.eq("brand", pagination.getBrand());
        }
        if (StringUtil.isNotEmpty(pagination.getStockStatus())) {
            String st = pagination.getStockStatus().trim();
            if ("in".equals(st)) {
                qw.gt("availableQty", 0);
            } else if ("low".equals(st)) {
                qw.gt("availableQty", 0).le("availableQty", 20);
            } else if ("out".equals(st)) {
                qw.and(w -> w.isNull("availableQty").or().le("availableQty", 0));
            }
        }
        if (StringUtil.isNotEmpty(pagination.getPoNo())) {
            List<String> productIds = logMapper.findProductIdsByPoNo(
                    pagination.getWarehouseCode(), pagination.getPoNo().trim());
            if (productIds == null || productIds.isEmpty()) {
                return pagination.setData(Collections.emptyList(), 0);
            }
            qw.in("productId", productIds);
        }
        qw.orderByDesc("availableQty").orderByDesc("f_last_modify_time");
        Page<KcgDomesticStockEntity> page = new Page<>(pagination.getCurrentPage(), pagination.getPageSize());
        IPage<KcgDomesticStockEntity> result = this.page(page, qw);
        List<KcgDomesticStockEntity> records = result.getRecords();
        enrichPoSummary(records, pagination.getWarehouseCode());
        return pagination.setData(records, result.getTotal());
    }

    @Override
    public List<Map<String, Object>> getListByPo(KcgDomesticStockPagination pagination) {
        QueryWrapper<KcgDomesticStockLogEntity> qw = new QueryWrapper<>();
        qw.in("changeType", "receive", "inbound");
        qw.isNotNull("bizNo");
        qw.ne("bizNo", "");
        if (StringUtil.isNotEmpty(pagination.getWarehouseCode())) {
            qw.eq("warehouseCode", pagination.getWarehouseCode().trim());
        }
        if (StringUtil.isNotEmpty(pagination.getPoNo())) {
            qw.like("bizNo", pagination.getPoNo().trim());
        }
        if (StringUtil.isNotEmpty(pagination.getKeyword())) {
            String kw = pagination.getKeyword().trim();
            qw.and(w -> w.like("bizNo", kw).or().like("remark", kw));
        }
        qw.orderByDesc("f_creator_time");
        List<KcgDomesticStockLogEntity> logs = logMapper.selectList(qw);
        if (logs == null || logs.isEmpty()) {
            return Collections.emptyList();
        }

        // 加载相关库存行，补充商品信息
        Set<String> productIds = new HashSet<>();
        Set<String> warehouseCodes = new HashSet<>();
        for (KcgDomesticStockLogEntity row : logs) {
            if (StringUtil.isNotEmpty(row.getProductId())) {
                productIds.add(row.getProductId());
            }
            if (StringUtil.isNotEmpty(row.getWarehouseCode())) {
                warehouseCodes.add(row.getWarehouseCode());
            }
        }
        Map<String, KcgDomesticStockEntity> stockMap = loadStockMap(warehouseCodes, productIds);

        // 按采购单聚合：仓+商品+单的净变动
        Map<String, Map<String, Object>> poGroups = new LinkedHashMap<>();
        Map<String, Map<String, BigDecimal>> poProductQty = new HashMap<>();
        Map<String, Map<String, BigDecimal>> poProductReceived = new HashMap<>();
        Map<String, Date> poReceiveTime = new HashMap<>();
        Map<String, String> poIdMap = new HashMap<>();

        // 再查同仓同商品相关所有流水，用于计算该单剩余
        QueryWrapper<KcgDomesticStockLogEntity> allQw = new QueryWrapper<>();
        if (StringUtil.isNotEmpty(pagination.getWarehouseCode())) {
            allQw.eq("warehouseCode", pagination.getWarehouseCode().trim());
        }
        if (!productIds.isEmpty()) {
            allQw.in("productId", productIds);
        }
        List<KcgDomesticStockLogEntity> allLogs = logMapper.selectList(allQw);
        if (allLogs == null) {
            allLogs = Collections.emptyList();
        }

        for (KcgDomesticStockLogEntity row : allLogs) {
            if (StringUtil.isEmpty(row.getBizNo())) {
                continue;
            }
            String poKey = row.getBizNo();
            String itemKey = nzStr(row.getWarehouseCode()) + "|" + nzStr(row.getProductId());
            BigDecimal delta = signedQty(row);
            poProductQty.computeIfAbsent(poKey, k -> new HashMap<>())
                    .merge(itemKey, delta, BigDecimal::add);
            if ("receive".equals(row.getChangeType()) || "manual_in".equals(row.getChangeType())
                    || "inbound".equals(row.getChangeType())) {
                BigDecimal inQty = nz(row.getChangeQty()).abs();
                poProductReceived.computeIfAbsent(poKey, k -> new HashMap<>())
                        .merge(itemKey, inQty, BigDecimal::add);
            }
            Date t = row.getCreatorTime();
            if (t != null) {
                Date old = poReceiveTime.get(poKey);
                if (old == null || t.after(old)) {
                    poReceiveTime.put(poKey, t);
                }
            }
            if (StringUtil.isNotEmpty(row.getBizId())) {
                poIdMap.put(poKey, row.getBizId());
            }
        }

        // 仅展示有 receive 的采购单（与筛选一致）
        Set<String> receivePoNos = logs.stream()
                .map(KcgDomesticStockLogEntity::getBizNo)
                .filter(StringUtil::isNotEmpty)
                .collect(Collectors.toCollection(HashSet::new));

        List<Map<String, Object>> result = new ArrayList<>();
        for (String poNo : receivePoNos) {
            Map<String, BigDecimal> items = poProductQty.getOrDefault(poNo, Collections.emptyMap());
            Map<String, BigDecimal> receivedMap = poProductReceived.getOrDefault(poNo, Collections.emptyMap());
            List<Map<String, Object>> itemRows = new ArrayList<>();
            BigDecimal totalQty = BigDecimal.ZERO;
            for (Map.Entry<String, BigDecimal> e : items.entrySet()) {
                BigDecimal remain = e.getValue();
                if (remain.compareTo(BigDecimal.ZERO) <= 0 && !receivedMap.containsKey(e.getKey())) {
                    continue;
                }
                String[] parts = e.getKey().split("\\|", 2);
                String wh = parts.length > 0 ? parts[0] : "";
                String pid = parts.length > 1 ? parts[1] : "";
                KcgDomesticStockEntity stock = stockMap.get(wh + "|" + pid);
                Map<String, Object> item = new LinkedHashMap<>();
                item.put("warehouseCode", wh);
                item.put("productId", pid);
                item.put("remainQty", remain);
                item.put("receivedQty", receivedMap.getOrDefault(e.getKey(), BigDecimal.ZERO));
                if (stock != null) {
                    item.put("skuCode", stock.getSkuCode());
                    item.put("productName", stock.getProductName());
                    item.put("productNameEn", stock.getProductNameEn());
                    item.put("barcode", stock.getBarcode());
                    item.put("brand", stock.getBrand());
                    item.put("baseUnit", stock.getBaseUnit());
                    item.put("productImages", stock.getProductImages());
                    item.put("availableQty", stock.getAvailableQty());
                    item.put("warehouseName", stock.getWarehouseName());
                }
                totalQty = totalQty.add(remain.max(BigDecimal.ZERO));
                itemRows.add(item);
            }
            if (itemRows.isEmpty()) {
                continue;
            }
            itemRows.sort(Comparator.comparing(m -> String.valueOf(m.getOrDefault("skuCode", ""))));
            Map<String, Object> group = new LinkedHashMap<>();
            group.put("poNo", poNo);
            group.put("poId", poIdMap.get(poNo));
            group.put("receiveTime", poReceiveTime.get(poNo));
            group.put("skuCount", itemRows.size());
            group.put("totalQty", totalQty);
            group.put("items", itemRows);
            result.add(group);
        }
        result.sort((a, b) -> {
            Date da = (Date) a.get("receiveTime");
            Date db = (Date) b.get("receiveTime");
            if (da == null && db == null) {
                return 0;
            }
            if (da == null) {
                return 1;
            }
            if (db == null) {
                return -1;
            }
            return db.compareTo(da);
        });

        // 简单内存分页
        long total = result.size();
        int page = (int) Math.max(1, pagination.getCurrentPage());
        int size = (int) Math.max(1, pagination.getPageSize());
        int from = (page - 1) * size;
        if (from >= result.size()) {
            return pagination.setData(Collections.emptyList(), total);
        }
        int to = Math.min(from + size, result.size());
        return pagination.setData(result.subList(from, to), total);
    }

    @Override
    public Map<String, Object> getProductDetail(String warehouseCode, String productId) {
        if (StringUtil.isEmpty(warehouseCode) || StringUtil.isEmpty(productId)) {
            throw new IllegalArgumentException("仓库与商品不能为空");
        }
        KcgDomesticStockEntity stock = this.baseMapper.findByWarehouseAndProduct(warehouseCode, productId);
        if (stock == null) {
            throw new IllegalArgumentException("库存记录不存在");
        }

        QueryWrapper<KcgDomesticStockLogEntity> qw = new QueryWrapper<>();
        qw.eq("warehouseCode", warehouseCode);
        qw.eq("productId", productId);
        qw.orderByDesc("f_creator_time");
        List<KcgDomesticStockLogEntity> logs = logMapper.selectList(qw);
        if (logs == null) {
            logs = Collections.emptyList();
        }

        Map<String, BigDecimal> remainByPo = new LinkedHashMap<>();
        Map<String, BigDecimal> receivedByPo = new LinkedHashMap<>();
        Map<String, String> poIdMap = new LinkedHashMap<>();
        Map<String, Date> timeByPo = new LinkedHashMap<>();
        for (KcgDomesticStockLogEntity row : logs) {
            if (StringUtil.isEmpty(row.getBizNo())) {
                continue;
            }
            String ct = row.getChangeType();
            // 头程 lock/unlock/outbound 不计入采购单追溯
            if ("lock".equals(ct) || "unlock".equals(ct) || "outbound".equals(ct)) {
                continue;
            }
            String poNo = row.getBizNo();
            remainByPo.merge(poNo, signedQty(row), BigDecimal::add);
            if ("receive".equals(ct) || "manual_in".equals(ct) || "inbound".equals(ct)) {
                receivedByPo.merge(poNo, nz(row.getChangeQty()).abs(), BigDecimal::add);
            }
            if (StringUtil.isNotEmpty(row.getBizId())) {
                poIdMap.put(poNo, row.getBizId());
            }
            if (row.getCreatorTime() != null) {
                Date old = timeByPo.get(poNo);
                if (old == null || row.getCreatorTime().after(old)) {
                    timeByPo.put(poNo, row.getCreatorTime());
                }
            }
        }

        List<Map<String, Object>> poList = new ArrayList<>();
        for (Map.Entry<String, BigDecimal> e : remainByPo.entrySet()) {
            Map<String, Object> row = new LinkedHashMap<>();
            row.put("poNo", e.getKey());
            row.put("poId", poIdMap.get(e.getKey()));
            row.put("receivedQty", receivedByPo.getOrDefault(e.getKey(), BigDecimal.ZERO));
            row.put("remainQty", e.getValue());
            row.put("receiveTime", timeByPo.get(e.getKey()));
            poList.add(row);
        }
        poList.sort((a, b) -> {
            Date da = (Date) a.get("receiveTime");
            Date db = (Date) b.get("receiveTime");
            if (da == null && db == null) {
                return 0;
            }
            if (da == null) {
                return 1;
            }
            if (db == null) {
                return -1;
            }
            return db.compareTo(da);
        });

        List<Map<String, Object>> inboundList = new ArrayList<>();
        List<Map<String, Object>> outboundList = new ArrayList<>();
        for (KcgDomesticStockLogEntity row : logs) {
            String ct = row.getChangeType();
            if ("outbound".equals(ct) || "lock".equals(ct) || "unlock".equals(ct)) {
                outboundList.add(toLogMap(row));
            } else if ("receive".equals(ct) || "inbound".equals(ct) || "manual_in".equals(ct)) {
                inboundList.add(toLogMap(row));
            }
        }

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("stock", stock);
        result.put("totalAvailable", stock.getAvailableQty());
        result.put("totalReceived", stock.getReceivedQty());
        result.put("totalLock", stock.getLockQty());
        result.put("poList", poList);
        result.put("inboundReady", true);
        result.put("inboundList", inboundList);
        result.put("outboundReady", true);
        result.put("outboundList", outboundList);
        result.put("outboundMessage", outboundList.isEmpty() ? "暂无出库/锁定记录" : null);
        return result;
    }

    @Override
    @DSTransactional
    public void manualAdjust(KcgDomesticStockManualForm form) {
        if (form == null || StringUtil.isEmpty(form.getWarehouseCode()) || StringUtil.isEmpty(form.getProductId())) {
            throw new IllegalArgumentException("仓库与商品不能为空");
        }
        if (form.getChangeQty() == null || form.getChangeQty().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("变动数量必须大于0");
        }
        String type = form.getChangeType();
        if (!"manual_in".equals(type) && !"manual_out".equals(type)) {
            throw new IllegalArgumentException("调整类型仅支持 manual_in / manual_out");
        }
        if (StringUtil.isEmpty(form.getRemark())) {
            throw new IllegalArgumentException("请填写调整备注");
        }
        String code = form.getWarehouseCode().trim();
        KcgWarehouseEntity wh = findDomesticWarehouseByCode(code);
        if (wh == null) {
            throw new IllegalArgumentException("不支持的国内仓库：" + code);
        }
        BigDecimal delta = form.getChangeQty();
        if ("manual_out".equals(type)) {
            delta = delta.negate();
        }
        applyDelta(code, wh.getWhName(), form.getProductId(), delta, type, null, null, form.getRemark());
    }

    @Override
    @DSTransactional
    public void receiveFromPurchase(KcgPurchaseEntity purchase, List<KcgPurchaseItemEntity> items) {
        if (purchase == null || StringUtil.isEmpty(purchase.getId())) {
            return;
        }
        if (logMapper.countByBizAndType(purchase.getId(), "receive") > 0
                || logMapper.countByBizAndType(purchase.getId(), "inbound") > 0) {
            log.info("国内仓收货已入账，跳过重复：poId={}", purchase.getId());
            return;
        }
        String[] wh = resolveDomesticWarehouse(purchase);
        if (wh == null) {
            log.info("采购单未解析到国内仓，跳过入账：poId={}, domesticWarehouseId={}, consolWarehouse={}",
                    purchase.getId(), purchase.getDomesticWarehouseId(), purchase.getConsolWarehouse());
            return;
        }
        if (items == null || items.isEmpty()) {
            return;
        }
        String code = wh[0];
        String name = wh[1];
        for (KcgPurchaseItemEntity item : items) {
            if (item == null || StringUtil.isEmpty(item.getProductId())) {
                continue;
            }
            // 仅完好入可售；未填 intactQty 时兼容旧数据按 qty
            BigDecimal qty = item.getIntactQty() != null ? item.getIntactQty()
                    : (item.getQty() != null ? item.getQty() : BigDecimal.ZERO);
            if (qty.compareTo(BigDecimal.ZERO) <= 0) {
                continue;
            }
            applyDelta(code, name, item.getProductId(), qty, "receive",
                    purchase.getId(), purchase.getPoNo(),
                    "采购收货入库 " + (purchase.getPoNo() != null ? purchase.getPoNo() : ""));
        }
    }

    @Override
    public boolean hasReceived(String purchaseId) {
        if (StringUtil.isEmpty(purchaseId)) {
            return false;
        }
        return logMapper.countByBizAndType(purchaseId, "receive") > 0
                || logMapper.countByBizAndType(purchaseId, "inbound") > 0;
    }

    @Override
    @DSTransactional
    public void receiveFromInbound(String inboundId, String inboundNo, String purchaseId, String purchaseNo,
                                   String warehouseCode, String warehouseName, List<Map<String, Object>> lines) {
        if (StringUtil.isEmpty(warehouseCode)) {
            throw new IllegalArgumentException("入库仓库不能为空");
        }
        if (lines == null || lines.isEmpty()) {
            return;
        }
        if (StringUtil.isNotEmpty(purchaseId) && hasReceived(purchaseId)) {
            log.info("国内仓入库已入账，跳过重复：purchaseId={}, inboundNo={}", purchaseId, inboundNo);
            return;
        }
        String remark = "国内仓验收入库 " + (inboundNo == null ? "" : inboundNo)
                + (StringUtil.isNotEmpty(purchaseNo) ? " / " + purchaseNo : "");
        for (Map<String, Object> line : lines) {
            if (line == null) {
                continue;
            }
            Object pid = line.get("productId");
            if (pid == null || StringUtil.isEmpty(String.valueOf(pid))) {
                continue;
            }
            BigDecimal qty = line.get("qty") == null ? BigDecimal.ZERO
                    : new BigDecimal(String.valueOf(line.get("qty")));
            if (qty.compareTo(BigDecimal.ZERO) <= 0) {
                continue;
            }
            applyDelta(warehouseCode, warehouseName, String.valueOf(pid), qty, "inbound",
                    StringUtil.isNotEmpty(purchaseId) ? purchaseId : inboundId,
                    StringUtil.isNotEmpty(purchaseNo) ? purchaseNo : inboundNo,
                    remark);
        }
    }

    @Override
    @DSTransactional
    public void lockForOutbound(String warehouseCode, String productId, BigDecimal qty,
                                String bizId, String bizNo, String remark) {
        if (StringUtil.isEmpty(warehouseCode) || StringUtil.isEmpty(productId)) {
            throw new IllegalArgumentException("仓库与商品不能为空");
        }
        if (qty == null || qty.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("锁定数量必须大于0");
        }
        if (logMapper.countByBizTypeProduct(bizId, "lock", productId, warehouseCode) > 0) {
            log.info("国内仓锁定已存在，跳过：bizId={}, warehouseCode={}, productId={}",
                    bizId, warehouseCode, productId);
            return;
        }
        this.baseMapper.findByWarehouseAndProductForUpdate(warehouseCode, productId);
        String userId = UserProvider.getLoginUserId();
        KcgDomesticStockEntity beforeRow = this.baseMapper.findByWarehouseAndProduct(warehouseCode, productId);
        if (beforeRow == null) {
            throw new IllegalArgumentException("库存不足，商品无库存记录");
        }
        BigDecimal beforeAvail = nz(beforeRow.getAvailableQty());
        int updated = this.baseMapper.lockQty(warehouseCode, productId, qty, userId);
        if (updated <= 0) {
            throw new IllegalArgumentException("库存不足，当前可用 " + beforeAvail);
        }
        KcgDomesticStockEntity afterRow = this.baseMapper.findByWarehouseAndProduct(warehouseCode, productId);
        insertLog(afterRow, warehouseCode, productId, "lock", qty.negate(), beforeAvail,
                nz(afterRow.getAvailableQty()), bizId, bizNo, remark);
    }

    @Override
    @DSTransactional
    public void unlockForOutbound(String warehouseCode, String productId, BigDecimal qty,
                                  String bizId, String bizNo, String remark) {
        if (StringUtil.isEmpty(warehouseCode) || StringUtil.isEmpty(productId)) {
            return;
        }
        if (qty == null || qty.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("解锁数量必须大于0");
        }
        if (logMapper.countByBizTypeProduct(bizId, "unlock", productId, warehouseCode) > 0) {
            log.info("国内仓解锁已存在，跳过：bizId={}, warehouseCode={}, productId={}",
                    bizId, warehouseCode, productId);
            return;
        }
        this.baseMapper.findByWarehouseAndProductForUpdate(warehouseCode, productId);
        String userId = UserProvider.getLoginUserId();
        KcgDomesticStockEntity beforeRow = this.baseMapper.findByWarehouseAndProduct(warehouseCode, productId);
        if (beforeRow == null) {
            throw new IllegalArgumentException("库存记录不存在，无法解锁");
        }
        BigDecimal beforeAvail = nz(beforeRow.getAvailableQty());
        int updated = this.baseMapper.unlockQty(warehouseCode, productId, qty, userId);
        if (updated <= 0) {
            throw new IllegalArgumentException("锁定数量不足，无法解锁，当前锁定 " + nz(beforeRow.getLockQty()));
        }
        KcgDomesticStockEntity afterRow = this.baseMapper.findByWarehouseAndProduct(warehouseCode, productId);
        insertLog(afterRow, warehouseCode, productId, "unlock", qty, beforeAvail,
                nz(afterRow.getAvailableQty()), bizId, bizNo, remark);
    }

    @Override
    @DSTransactional
    public void confirmOutbound(String warehouseCode, String productId, BigDecimal qty,
                                String bizId, String bizNo, String remark) {
        if (StringUtil.isEmpty(warehouseCode) || StringUtil.isEmpty(productId)) {
            return;
        }
        if (qty == null || qty.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("出库数量必须大于0");
        }
        if (logMapper.countByBizTypeProduct(bizId, "outbound", productId, warehouseCode) > 0) {
            log.info("国内仓出库已存在，跳过：bizId={}, warehouseCode={}, productId={}",
                    bizId, warehouseCode, productId);
            return;
        }
        this.baseMapper.findByWarehouseAndProductForUpdate(warehouseCode, productId);
        String userId = UserProvider.getLoginUserId();
        KcgDomesticStockEntity beforeRow = this.baseMapper.findByWarehouseAndProduct(warehouseCode, productId);
        if (beforeRow == null) {
            throw new IllegalArgumentException("库存记录不存在，无法出库");
        }
        BigDecimal beforeAvail = nz(beforeRow.getAvailableQty());
        int updated = this.baseMapper.confirmLockOut(warehouseCode, productId, qty, userId);
        if (updated <= 0) {
            throw new IllegalArgumentException("锁定数量不足，无法确认出库，当前锁定 " + nz(beforeRow.getLockQty()));
        }
        KcgDomesticStockEntity afterRow = this.baseMapper.findByWarehouseAndProduct(warehouseCode, productId);
        // available 已在 lock 时扣减，outbound 流水记录出库数量（负向），before/after 记 available
        insertLog(afterRow, warehouseCode, productId, "outbound", qty.negate(), beforeAvail,
                beforeAvail, bizId, bizNo, remark);
    }

    @Override
    public Map<String, Object> outboundStub(Map<String, Object> body) {
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("ok", false);
        result.put("placeholder", true);
        result.put("message", "请通过头程运输单发运出库");
        return result;
    }

    private void insertLog(KcgDomesticStockEntity stock, String warehouseCode, String productId,
                           String changeType, BigDecimal changeQty, BigDecimal beforeQty, BigDecimal afterQty,
                           String bizId, String bizNo, String remark) {
        KcgDomesticStockLogEntity logRow = new KcgDomesticStockLogEntity();
        logRow.setId(RandomUtil.uuId());
        logRow.setStockId(stock != null ? stock.getId() : null);
        logRow.setWarehouseCode(warehouseCode);
        logRow.setProductId(productId);
        logRow.setChangeType(changeType);
        logRow.setChangeQty(changeQty);
        logRow.setBeforeQty(beforeQty);
        logRow.setAfterQty(afterQty);
        logRow.setBizId(bizId);
        logRow.setBizNo(bizNo);
        logRow.setRemark(remark);
        logRow.setCreatorTime(new Date());
        logRow.setCreatorUserId(UserProvider.getLoginUserId());
        logMapper.insert(logRow);
    }

    /**
     * 优先 domesticWarehouseId，其次 consolWarehouse 名称匹配国内仓
     *
     * @return [code, name] 或 null
     */
    String[] resolveDomesticWarehouse(KcgPurchaseEntity purchase) {
        if (purchase == null) {
            return null;
        }
        if (StringUtil.isNotEmpty(purchase.getDomesticWarehouseId())) {
            KcgWarehouseEntity byId = warehouseMapper.selectById(purchase.getDomesticWarehouseId());
            if (byId != null && isDomestic(byId) && StringUtil.isNotEmpty(byId.getWhCode())) {
                return new String[]{byId.getWhCode(), byId.getWhName()};
            }
        }
        String name = purchase.getConsolWarehouse();
        if (StringUtil.isEmpty(name)) {
            return null;
        }
        String n = name.trim();
        QueryWrapper<KcgWarehouseEntity> qw = new QueryWrapper<>();
        qw.eq("regionType", "domestic");
        qw.eq("enabledMark", 1);
        List<KcgWarehouseEntity> list = warehouseMapper.selectList(qw);
        if (list == null || list.isEmpty()) {
            return null;
        }
        for (KcgWarehouseEntity row : list) {
            if (n.equals(row.getWhName()) || n.equals(row.getWhCode())) {
                return new String[]{row.getWhCode(), row.getWhName()};
            }
        }
        for (KcgWarehouseEntity row : list) {
            if (StringUtil.isNotEmpty(row.getWhName()) && (n.contains(row.getWhName()) || row.getWhName().contains(n))) {
                return new String[]{row.getWhCode(), row.getWhName()};
            }
        }
        return null;
    }

    private void enrichPoSummary(List<KcgDomesticStockEntity> records, String warehouseCode) {
        if (records == null || records.isEmpty()) {
            return;
        }
        List<String> productIds = records.stream()
                .map(KcgDomesticStockEntity::getProductId)
                .filter(StringUtil::isNotEmpty)
                .distinct()
                .collect(Collectors.toList());
        if (productIds.isEmpty()) {
            return;
        }
        QueryWrapper<KcgDomesticStockLogEntity> qw = new QueryWrapper<>();
        qw.in("changeType", "receive", "inbound");
        qw.in("productId", productIds);
        if (StringUtil.isNotEmpty(warehouseCode)) {
            qw.eq("warehouseCode", warehouseCode.trim());
        }
        qw.orderByDesc("f_creator_time");
        List<KcgDomesticStockLogEntity> logs = logMapper.selectList(qw);
        if (logs == null || logs.isEmpty()) {
            return;
        }
        Map<String, String> latest = new HashMap<>();
        Map<String, Set<String>> poSets = new HashMap<>();
        for (KcgDomesticStockLogEntity row : logs) {
            if (StringUtil.isEmpty(row.getProductId()) || StringUtil.isEmpty(row.getBizNo())) {
                continue;
            }
            String key = nzStr(row.getWarehouseCode()) + "|" + row.getProductId();
            latest.putIfAbsent(key, row.getBizNo());
            poSets.computeIfAbsent(key, k -> new HashSet<>()).add(row.getBizNo());
        }
        for (KcgDomesticStockEntity stock : records) {
            String key = nzStr(stock.getWarehouseCode()) + "|" + nzStr(stock.getProductId());
            stock.setLatestPoNo(latest.get(key));
            Set<String> set = poSets.get(key);
            stock.setPoCount(set == null ? 0 : set.size());
        }
    }

    private Map<String, KcgDomesticStockEntity> loadStockMap(Set<String> warehouseCodes, Set<String> productIds) {
        Map<String, KcgDomesticStockEntity> map = new HashMap<>();
        if (productIds == null || productIds.isEmpty()) {
            return map;
        }
        QueryWrapper<KcgDomesticStockEntity> qw = new QueryWrapper<>();
        qw.in("productId", productIds);
        if (warehouseCodes != null && !warehouseCodes.isEmpty()) {
            qw.in("warehouseCode", warehouseCodes);
        }
        List<KcgDomesticStockEntity> list = this.list(qw);
        if (list == null) {
            return map;
        }
        for (KcgDomesticStockEntity s : list) {
            map.put(nzStr(s.getWarehouseCode()) + "|" + nzStr(s.getProductId()), s);
        }
        return map;
    }

    private void applyDelta(String warehouseCode, String warehouseName, String productId,
                            BigDecimal delta, String changeType, String bizId, String bizNo, String remark) {
        KcgDomesticStockEntity stock = this.baseMapper.findByWarehouseAndProduct(warehouseCode, productId);
        Date now = new Date();
        String userId = UserProvider.getLoginUserId();
        BigDecimal before = BigDecimal.ZERO;
        if (stock == null) {
            if (delta.compareTo(BigDecimal.ZERO) < 0) {
                throw new IllegalArgumentException("库存不足，无法出库");
            }
            stock = newStockFromProduct(warehouseCode, warehouseName, productId);
            stock.setReceivedQty(delta);
            stock.setAvailableQty(delta);
            stock.setLockQty(BigDecimal.ZERO);
            stock.setCreatorTime(now);
            stock.setCreatorUserId(userId);
            stock.setLastModifyTime(now);
            stock.setLastModifyUserId(userId);
            this.save(stock);
        } else {
            before = nz(stock.getAvailableQty());
            BigDecimal after = before.add(delta);
            if (after.compareTo(BigDecimal.ZERO) < 0) {
                throw new IllegalArgumentException("库存不足，当前可用 " + before);
            }
            stock.setAvailableQty(after);
            if (delta.compareTo(BigDecimal.ZERO) > 0) {
                stock.setReceivedQty(nz(stock.getReceivedQty()).add(delta));
            }
            stock.setLastModifyTime(now);
            stock.setLastModifyUserId(userId);
            this.updateById(stock);
        }

        KcgDomesticStockLogEntity logRow = new KcgDomesticStockLogEntity();
        logRow.setId(RandomUtil.uuId());
        logRow.setStockId(stock.getId());
        logRow.setWarehouseCode(warehouseCode);
        logRow.setProductId(productId);
        logRow.setChangeType(changeType);
        logRow.setChangeQty(delta);
        logRow.setBeforeQty(before);
        logRow.setAfterQty(nz(stock.getAvailableQty()));
        logRow.setBizId(bizId);
        logRow.setBizNo(bizNo);
        logRow.setRemark(remark);
        logRow.setCreatorTime(now);
        logRow.setCreatorUserId(userId);
        logMapper.insert(logRow);
    }

    private KcgDomesticStockEntity newStockFromProduct(String warehouseCode, String warehouseName, String productId) {
        KcgDomesticStockEntity stock = new KcgDomesticStockEntity();
        stock.setId(RandomUtil.uuId());
        stock.setWarehouseCode(warehouseCode);
        stock.setWarehouseName(warehouseName);
        stock.setProductId(productId);
        KcgProductEntity product = productMapper.selectById(productId);
        if (product != null) {
            stock.setSkuCode(product.getSkuCode());
            stock.setProductName(product.getProductName());
            stock.setProductNameEn(product.getProductNameEn());
            stock.setBarcode(product.getBarcode());
            stock.setBrand(product.getBrand());
            stock.setCategory1(product.getCategory1());
            stock.setSpecModel(product.getSpecModel());
            stock.setBaseUnit(product.getBaseUnit());
            stock.setPackConvert(product.getPackConvert());
            stock.setProductImages(product.getProductImages());
            stock.setPurchasePrice(product.getPurchasePrice());
            stock.setSalePrice(product.getSalePrice() != null ? product.getSalePrice() : product.getWholesalePrice());
            stock.setMarketPrice(product.getMarketPrice());
        }
        return stock;
    }

    private KcgWarehouseEntity findDomesticWarehouseByCode(String code) {
        QueryWrapper<KcgWarehouseEntity> qw = new QueryWrapper<>();
        qw.eq("whCode", code);
        qw.eq("regionType", "domestic");
        qw.last("LIMIT 1");
        return warehouseMapper.selectOne(qw);
    }

    private static boolean isDomestic(KcgWarehouseEntity wh) {
        return wh != null && "domestic".equalsIgnoreCase(wh.getRegionType());
    }

    private static BigDecimal signedQty(KcgDomesticStockLogEntity row) {
        if (row == null) {
            return BigDecimal.ZERO;
        }
        BigDecimal q = nz(row.getChangeQty());
        String type = row.getChangeType();
        if ("manual_out".equals(type) || "outbound".equals(type)) {
            return q.compareTo(BigDecimal.ZERO) > 0 ? q.negate() : q;
        }
        if ("receive".equals(type) || "manual_in".equals(type) || "inbound".equals(type)) {
            return q.abs();
        }
        return q;
    }

    private static Map<String, Object> toLogMap(KcgDomesticStockLogEntity row) {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("changeType", row.getChangeType());
        m.put("changeQty", row.getChangeQty());
        m.put("beforeQty", row.getBeforeQty());
        m.put("afterQty", row.getAfterQty());
        m.put("bizId", row.getBizId());
        m.put("bizNo", row.getBizNo());
        m.put("remark", row.getRemark());
        m.put("creatorTime", row.getCreatorTime());
        return m;
    }

    private static BigDecimal nz(BigDecimal v) {
        return v == null ? BigDecimal.ZERO : v;
    }

    private static String nzStr(String v) {
        return v == null ? "" : v;
    }

    @Override
    @DSTransactional
    public void delete(String id) {
        if (StringUtil.isEmpty(id)) {
            return;
        }
        this.removeById(id);
    }

    @Override
    @DSTransactional
    public void batchDelete(List<String> ids) {
        if (ids == null || ids.isEmpty()) {
            return;
        }
        this.removeByIds(ids);
    }

}
