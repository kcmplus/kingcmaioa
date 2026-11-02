package com.kingcmaioa.service.impl;

import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.entity.KcgOverseasStockEntity;
import com.kingcmaioa.entity.KcgOverseasStockLogEntity;
import com.kingcmaioa.entity.KcgProductEntity;
import com.kingcmaioa.entity.KcgPurchaseEntity;
import com.kingcmaioa.entity.KcgPurchaseItemEntity;
import com.kingcmaioa.entity.KcgWarehouseEntity;
import com.kingcmaioa.mapper.KcgOverseasStockLogMapper;
import com.kingcmaioa.mapper.KcgOverseasStockMapper;
import com.kingcmaioa.mapper.KcgProductMapper;
import com.kingcmaioa.mapper.KcgWarehouseMapper;
import com.kingcmaioa.model.kcgoverseasstock.KcgOverseasStockCartForm;
import com.kingcmaioa.model.kcgoverseasstock.KcgOverseasStockManualForm;
import com.kingcmaioa.model.kcgoverseasstock.KcgOverseasStockPagination;
import com.kingcmaioa.model.kcgoverseasstock.KcgOverseasStockSalePriceForm;
import com.kingcmaioa.service.KcgOverseasStockService;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 国外仓库存（与国内仓同库 kingcmaioa_v7，独立表 mt_kcg_overseas_stock / _log）
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class KcgOverseasStockServiceImpl extends SuperServiceImpl<KcgOverseasStockMapper, KcgOverseasStockEntity>
        implements KcgOverseasStockService {

    /** 采购仓名解析兜底（主路径以仓档案为准） */
    private static final Map<String, String> WAREHOUSE_FALLBACK = new LinkedHashMap<>();

    static {
        WAREHOUSE_FALLBACK.put("US-NJ", "美国新泽西仓");
        WAREHOUSE_FALLBACK.put("US-LA", "美国洛杉矶仓");
        WAREHOUSE_FALLBACK.put("US-NY", "KCG纽约中央仓");
    }

    private final KcgOverseasStockLogMapper logMapper;
    private final KcgProductMapper productMapper;
    private final KcgWarehouseMapper warehouseMapper;

    @Override
    public List<KcgOverseasStockEntity> getList(KcgOverseasStockPagination pagination) {
        QueryWrapper<KcgOverseasStockEntity> qw = new QueryWrapper<>();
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
        if (pagination.getStoreSyncStatus() != null) {
            if (Integer.valueOf(1).equals(pagination.getStoreSyncStatus())) {
                qw.eq("storeSyncStatus", 1);
            } else {
                qw.and(w -> w.eq("storeSyncStatus", 0).or().isNull("storeSyncStatus"));
            }
        }
        qw.orderByDesc("availableQty").orderByDesc("f_last_modify_time");
        Page<KcgOverseasStockEntity> page = new Page<>(pagination.getCurrentPage(), pagination.getPageSize());
        IPage<KcgOverseasStockEntity> result = this.page(page, qw);
        return pagination.setData(result.getRecords(), result.getTotal());
    }

    @Override
    public List<Map<String, String>> warehouseOptions() {
        QueryWrapper<KcgWarehouseEntity> qw = new QueryWrapper<>();
        qw.eq("regionType", "overseas");
        qw.eq("enabledMark", 1);
        qw.orderByAsc("sortCode");
        qw.orderByAsc("whCode");
        List<KcgWarehouseEntity> rows = warehouseMapper.selectList(qw);
        List<Map<String, String>> list = new ArrayList<>();
        if (rows != null) {
            for (KcgWarehouseEntity row : rows) {
                if (row == null || StringUtil.isEmpty(row.getWhCode())) {
                    continue;
                }
                Map<String, String> m = new HashMap<>(2);
                m.put("value", row.getWhCode());
                m.put("label", StringUtil.isNotEmpty(row.getWhName()) ? row.getWhName() : row.getWhCode());
                list.add(m);
            }
        }
        return list;
    }

    @Override
    @DSTransactional
    public void manualAdjust(KcgOverseasStockManualForm form) {
        if (form == null || StringUtil.isEmpty(form.getWarehouseCode()) || StringUtil.isEmpty(form.getProductId())) {
            throw new IllegalArgumentException("仓库与商品不能为空");
        }
        if (form.getChangeQty() == null || form.getChangeQty().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("变动数量必须大于0");
        }
        if (!isWholeQty(form.getChangeQty())) {
            throw new IllegalArgumentException("变动数量必须为整数件");
        }
        String type = form.getChangeType();
        if (!"manual_in".equals(type) && !"manual_out".equals(type)) {
            throw new IllegalArgumentException("调整类型仅支持 manual_in / manual_out");
        }
        String code = form.getWarehouseCode().trim();
        KcgWarehouseEntity wh = findOverseasWarehouse(code);
        if (wh == null) {
            throw new IllegalArgumentException("不支持的国外仓库：" + code);
        }
        if (StringUtil.isEmpty(form.getRemark())) {
            throw new IllegalArgumentException("请填写调整备注");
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
        if (logMapper.countByBizAndType(purchase.getId(), "receive") > 0) {
            log.info("国外仓收货已入账，跳过重复：poId={}", purchase.getId());
            return;
        }
        String[] wh = resolveWarehouse(purchase.getWarehouse());
        if (wh == null) {
            log.info("采购仓非国外仓，跳过入账：poId={}, warehouse={}", purchase.getId(), purchase.getWarehouse());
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
            if (!isWholeQty(qty)) {
                throw new IllegalArgumentException("采购入库数量必须为整数件：" + item.getProductId());
            }
            applyDelta(code, name, item.getProductId(), qty, "receive",
                    purchase.getId(), purchase.getPoNo(),
                    "采购收货入库 " + (purchase.getPoNo() != null ? purchase.getPoNo() : ""));
        }
    }

    @Override
    @DSTransactional
    public void receiveFromFirstMile(String warehouseCode, String warehouseName,
                                     String shipId, String shipNo,
                                     List<Map<String, Object>> lines) {
        if (StringUtil.isEmpty(shipId) || StringUtil.isEmpty(warehouseCode)) {
            throw new IllegalArgumentException("头程单与目的仓不能为空");
        }
        if (logMapper.countByBizAndType(shipId, "first_mile_in") > 0) {
            log.info("头程入库已入账，跳过重复：shipId={}", shipId);
            return;
        }
        if (lines == null || lines.isEmpty()) {
            throw new IllegalArgumentException("头程明细为空，无法入库");
        }
        String code = warehouseCode.trim();
        KcgWarehouseEntity wh = findOverseasWarehouse(code);
        if (wh == null) {
            throw new IllegalArgumentException("目的仓无效或不是启用中的国外仓：" + code);
        }
        String name = StringUtil.isNotEmpty(warehouseName) ? warehouseName.trim()
                : (StringUtil.isNotEmpty(wh.getWhName()) ? wh.getWhName() : code);

        int applied = 0;
        for (Map<String, Object> line : lines) {
            if (line == null) {
                continue;
            }
            Object pid = line.get("productId");
            if (pid == null || StringUtil.isEmpty(String.valueOf(pid))) {
                throw new IllegalArgumentException("头程入库明细缺少商品ID");
            }
            BigDecimal qty = toDecimal(line.get("qty"));
            if (qty.compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException("头程入库数量必须大于0：" + pid);
            }
            if (!isWholeQty(qty)) {
                throw new IllegalArgumentException("头程入库数量必须为整数件：" + pid);
            }
            applyDelta(code, name, String.valueOf(pid), qty, "first_mile_in",
                    shipId, shipNo,
                    "头程确认入库 " + (shipNo != null ? shipNo : ""));
            applied++;
        }
        if (applied == 0) {
            throw new IllegalArgumentException("头程明细无有效入库行");
        }
    }

    @Override
    @DSTransactional
    public void applyLandedCost(String warehouseCode, String productId,
                                BigDecimal originUnitPrice,
                                BigDecimal allocatedUnitCost,
                                BigDecimal landedUnitCost) {
        if (StringUtil.isEmpty(warehouseCode) || StringUtil.isEmpty(productId)) {
            return;
        }
        KcgOverseasStockEntity stock = this.baseMapper.findByWarehouseAndProduct(warehouseCode.trim(), productId);
        if (stock == null) {
            return;
        }
        stock.setOriginUnitPrice(originUnitPrice);
        stock.setAllocatedUnitCost(allocatedUnitCost);
        stock.setLandedUnitCost(landedUnitCost);
        stock.setCostStatus("locked");
        if (landedUnitCost != null) {
            stock.setPurchasePrice(landedUnitCost);
        }
        stock.setLastModifyTime(new Date());
        stock.setLastModifyUserId(UserProvider.getLoginUserId());
        this.updateById(stock);
    }

    private static BigDecimal toDecimal(Object v) {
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

    @Override
    public Map<String, Object> getProductDetail(String warehouseCode, String productId) {
        if (StringUtil.isEmpty(warehouseCode) || StringUtil.isEmpty(productId)) {
            throw new IllegalArgumentException("仓库与商品不能为空");
        }
        KcgOverseasStockEntity stock = this.baseMapper.findByWarehouseAndProduct(warehouseCode, productId);
        if (stock == null) {
            throw new IllegalArgumentException("库存记录不存在");
        }
        QueryWrapper<KcgOverseasStockLogEntity> qw = new QueryWrapper<>();
        qw.eq("warehouseCode", warehouseCode);
        qw.eq("productId", productId);
        qw.orderByDesc("f_creator_time");
        List<KcgOverseasStockLogEntity> logs = logMapper.selectList(qw);
        if (logs == null) {
            logs = new ArrayList<>();
        }

        // 采购单追溯：按采购单（bizNo）聚合入库与剩余
        Map<String, BigDecimal> remainByPo = new LinkedHashMap<>();
        Map<String, BigDecimal> receivedByPo = new LinkedHashMap<>();
        Map<String, String> poIdMap = new LinkedHashMap<>();
        Map<String, Date> timeByPo = new LinkedHashMap<>();

        List<Map<String, Object>> inboundList = new ArrayList<>();
        List<Map<String, Object>> outboundList = new ArrayList<>();
        for (KcgOverseasStockLogEntity row : logs) {
            String ct = row.getChangeType();
            if ("receive".equals(ct) || "first_mile_in".equals(ct) || "manual_in".equals(ct)
                    || "return_in".equals(ct)) {
                inboundList.add(toLogMap(row));
            } else {
                outboundList.add(toLogMap(row));
            }
            // 采购单追溯先按入库来源聚合；出库在后面 FIFO 扣减剩余（BUG-L07）
            if (StringUtil.isEmpty(row.getBizNo())) {
                continue;
            }
            if ("lock".equals(ct) || "unlock".equals(ct) || "outbound".equals(ct)
                    || "return_loss".equals(ct) || "manual_out".equals(ct)) {
                continue;
            }
            String poNo = row.getBizNo();
            remainByPo.merge(poNo, overseasSignedQty(row), BigDecimal::add);
            if ("receive".equals(ct) || "first_mile_in".equals(ct) || "manual_in".equals(ct)
                    || "return_in".equals(ct)) {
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

        // BUG-L07：出库总量按入库先后 FIFO 扣减各来源剩余
        // return_loss 仅记损耗流水（beforeQty=afterQty，不改可用库存），不得再参与 FIFO 扣减
        BigDecimal outboundTotal = BigDecimal.ZERO;
        for (KcgOverseasStockLogEntity row : logs) {
            String ct = row.getChangeType();
            if ("outbound".equals(ct) || "manual_out".equals(ct)) {
                outboundTotal = outboundTotal.add(nz(row.getChangeQty()).abs());
            }
        }
        List<Map.Entry<String, BigDecimal>> fifo = new ArrayList<>(remainByPo.entrySet());
        fifo.sort((a, b) -> {
            Date da = timeByPo.get(a.getKey());
            Date db = timeByPo.get(b.getKey());
            if (da == null && db == null) {
                return 0;
            }
            if (da == null) {
                return 1;
            }
            if (db == null) {
                return -1;
            }
            return da.compareTo(db);
        });
        BigDecimal leftOut = outboundTotal;
        for (Map.Entry<String, BigDecimal> e : fifo) {
            if (leftOut.compareTo(BigDecimal.ZERO) <= 0) {
                break;
            }
            BigDecimal remain = nz(e.getValue());
            BigDecimal take = remain.min(leftOut);
            remainByPo.put(e.getKey(), remain.subtract(take));
            leftOut = leftOut.subtract(take);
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

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("stock", stock);
        result.put("totalAvailable", stock.getAvailableQty());
        result.put("totalReceived", stock.getReceivedQty());
        result.put("totalLock", stock.getLockQty());
        result.put("poList", poList);
        result.put("inboundList", inboundList);
        result.put("outboundList", outboundList);
        return result;
    }

    @Override
    public Map<String, Object> createOrderFromCart(KcgOverseasStockCartForm form) {
        if (form == null || form.getItems() == null || form.getItems().isEmpty()) {
            throw new IllegalArgumentException("请先选择商品加入订单");
        }
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("ok", false);
        result.put("placeholder", true);
        result.put("message", "请使用门店进货单/门店订单建单");
        result.put("itemCount", form.getItems().size());
        result.put("warehouseCode", form.getWarehouseCode());
        return result;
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
            log.info("国外仓锁定已存在，跳过：bizId={}, warehouseCode={}, productId={}",
                    bizId, warehouseCode, productId);
            return;
        }
        this.baseMapper.findByWarehouseAndProductForUpdate(warehouseCode, productId);
        String userId = UserProvider.getLoginUserId();
        KcgOverseasStockEntity beforeRow = this.baseMapper.findByWarehouseAndProduct(warehouseCode, productId);
        if (beforeRow == null) {
            throw new IllegalArgumentException("库存不足，商品无库存记录");
        }
        BigDecimal beforeAvail = nz(beforeRow.getAvailableQty());
        int updated = this.baseMapper.lockQty(warehouseCode, productId, qty, userId);
        if (updated <= 0) {
            throw new IllegalArgumentException("库存不足，当前可用 " + beforeAvail);
        }
        KcgOverseasStockEntity afterRow = this.baseMapper.findByWarehouseAndProduct(warehouseCode, productId);
        insertStockLog(afterRow, warehouseCode, productId, "lock", qty.negate(), beforeAvail,
                nz(afterRow.getAvailableQty()), bizId, bizNo, remark);
    }

    @Override
    @DSTransactional
    public void unlockForOutbound(String warehouseCode, String productId, BigDecimal qty,
                                  String bizId, String bizNo, String remark) {
        if (StringUtil.isEmpty(warehouseCode) || StringUtil.isEmpty(productId)) {
            throw new IllegalArgumentException("仓库与商品不能为空");
        }
        if (qty == null || qty.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("解锁数量必须大于0");
        }
        if (logMapper.countByBizTypeProduct(bizId, "unlock", productId, warehouseCode) > 0) {
            log.info("国外仓解锁已存在，跳过：bizId={}, warehouseCode={}, productId={}",
                    bizId, warehouseCode, productId);
            return;
        }
        this.baseMapper.findByWarehouseAndProductForUpdate(warehouseCode, productId);
        String userId = UserProvider.getLoginUserId();
        KcgOverseasStockEntity beforeRow = this.baseMapper.findByWarehouseAndProduct(warehouseCode, productId);
        if (beforeRow == null) {
            throw new IllegalArgumentException("库存记录不存在，无法解锁");
        }
        BigDecimal beforeAvail = nz(beforeRow.getAvailableQty());
        int updated = this.baseMapper.unlockQty(warehouseCode, productId, qty, userId);
        if (updated <= 0) {
            throw new IllegalArgumentException("锁定数量不足，无法解锁，当前锁定 " + nz(beforeRow.getLockQty()));
        }
        KcgOverseasStockEntity afterRow = this.baseMapper.findByWarehouseAndProduct(warehouseCode, productId);
        insertStockLog(afterRow, warehouseCode, productId, "unlock", qty, beforeAvail,
                nz(afterRow.getAvailableQty()), bizId, bizNo, remark);
    }

    @Override
    @DSTransactional
    public void confirmOutbound(String warehouseCode, String productId, BigDecimal qty,
                                String bizId, String bizNo, String remark) {
        if (StringUtil.isEmpty(warehouseCode) || StringUtil.isEmpty(productId)) {
            throw new IllegalArgumentException("仓库与商品不能为空");
        }
        if (qty == null || qty.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("出库数量必须大于0");
        }
        if (logMapper.countByBizTypeProduct(bizId, "outbound", productId, warehouseCode) > 0) {
            log.info("国外仓出库已存在，跳过：bizId={}, warehouseCode={}, productId={}",
                    bizId, warehouseCode, productId);
            return;
        }
        this.baseMapper.findByWarehouseAndProductForUpdate(warehouseCode, productId);
        String userId = UserProvider.getLoginUserId();
        KcgOverseasStockEntity beforeRow = this.baseMapper.findByWarehouseAndProduct(warehouseCode, productId);
        if (beforeRow == null) {
            throw new IllegalArgumentException("库存记录不存在，无法出库");
        }
        BigDecimal beforeAvail = nz(beforeRow.getAvailableQty());
        int updated = this.baseMapper.confirmLockOut(warehouseCode, productId, qty, userId);
        if (updated <= 0) {
            throw new IllegalArgumentException("锁定数量不足，无法确认出库，当前锁定 " + nz(beforeRow.getLockQty()));
        }
        KcgOverseasStockEntity afterRow = this.baseMapper.findByWarehouseAndProduct(warehouseCode, productId);
        insertStockLog(afterRow, warehouseCode, productId, "outbound", qty.negate(), beforeAvail,
                beforeAvail, bizId, bizNo, remark);
    }

    @Override
    @DSTransactional
    public void returnIn(String warehouseCode, String productId, BigDecimal qty,
                         String bizId, String bizNo, String remark) {
        if (StringUtil.isEmpty(warehouseCode) || StringUtil.isEmpty(productId)) {
            throw new IllegalArgumentException("仓库与商品不能为空");
        }
        if (qty == null || qty.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("回库数量必须大于0");
        }
        if (logMapper.countByBizTypeProduct(bizId, "return_in", productId, warehouseCode) > 0) {
            log.info("国外仓退货回库已存在，跳过：bizId={}, productId={}", bizId, productId);
            return;
        }
        KcgWarehouseEntity wh = findOverseasWarehouse(warehouseCode);
        if (wh == null) {
            throw new IllegalArgumentException("目的仓无效或不是启用中的国外仓：" + warehouseCode);
        }
        applyDelta(warehouseCode.trim(), wh.getWhName(), productId, qty, "return_in", bizId, bizNo, remark);
    }

    @Override
    @DSTransactional
    public void returnLoss(String warehouseCode, String productId, BigDecimal qty,
                           String bizId, String bizNo, String remark) {
        if (StringUtil.isEmpty(warehouseCode) || StringUtil.isEmpty(productId)) {
            throw new IllegalArgumentException("仓库与商品不能为空");
        }
        if (qty == null || qty.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("损耗数量必须大于0");
        }
        if (logMapper.countByBizTypeProduct(bizId, "return_loss", productId, warehouseCode) > 0) {
            log.info("国外仓退货损耗已存在，跳过：bizId={}, productId={}", bizId, productId);
            return;
        }
        this.baseMapper.findByWarehouseAndProductForUpdate(warehouseCode, productId);
        KcgOverseasStockEntity row = this.baseMapper.findByWarehouseAndProduct(warehouseCode, productId);
        BigDecimal avail = row != null ? nz(row.getAvailableQty()) : BigDecimal.ZERO;
        insertStockLog(row, warehouseCode, productId, "return_loss", qty.negate(), avail, avail, bizId, bizNo, remark);
    }

    private void insertStockLog(KcgOverseasStockEntity stock, String warehouseCode, String productId,
                                String changeType, BigDecimal changeQty, BigDecimal beforeQty, BigDecimal afterQty,
                                String bizId, String bizNo, String remark) {
        KcgOverseasStockLogEntity logRow = new KcgOverseasStockLogEntity();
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
     * @return [code, name] 或 null（非国外仓）
     */
    String[] resolveWarehouse(String warehouseName) {
        if (StringUtil.isEmpty(warehouseName)) {
            return null;
        }
        String w = warehouseName.trim();
        if (w.contains("国内") || w.contains("上海") || w.contains("集货")) {
            return null;
        }
        // 先按仓档案匹配（编码或名称）
        QueryWrapper<KcgWarehouseEntity> qw = new QueryWrapper<>();
        qw.eq("regionType", "overseas");
        qw.eq("enabledMark", 1);
        List<KcgWarehouseEntity> rows = warehouseMapper.selectList(qw);
        if (rows != null) {
            for (KcgWarehouseEntity row : rows) {
                if (row == null) {
                    continue;
                }
                if (w.equals(row.getWhCode()) || w.equals(row.getWhName())
                        || (StringUtil.isNotEmpty(row.getWhName()) && w.contains(row.getWhName()))) {
                    return new String[]{row.getWhCode(), row.getWhName()};
                }
            }
        }
        for (Map.Entry<String, String> e : WAREHOUSE_FALLBACK.entrySet()) {
            if (e.getValue().equals(w) || w.contains(e.getValue()) || w.equalsIgnoreCase(e.getKey())) {
                return new String[]{e.getKey(), e.getValue()};
            }
        }
        if (w.contains("新泽西") || w.toUpperCase().contains("NJ")) {
            return new String[]{"US-NJ", WAREHOUSE_FALLBACK.get("US-NJ")};
        }
        if (w.contains("洛杉矶") || w.toUpperCase().contains("LA")) {
            return new String[]{"US-LA", WAREHOUSE_FALLBACK.get("US-LA")};
        }
        if (w.contains("纽约") || w.toUpperCase().contains("NY")) {
            return new String[]{"US-NY", WAREHOUSE_FALLBACK.get("US-NY")};
        }
        if (w.contains("美国") || w.toLowerCase().contains("us")) {
            return new String[]{"US-NJ", WAREHOUSE_FALLBACK.get("US-NJ")};
        }
        return null;
    }

    private KcgWarehouseEntity findOverseasWarehouse(String warehouseCode) {
        if (StringUtil.isEmpty(warehouseCode)) {
            return null;
        }
        QueryWrapper<KcgWarehouseEntity> qw = new QueryWrapper<>();
        qw.eq("whCode", warehouseCode.trim());
        qw.eq("regionType", "overseas");
        qw.eq("enabledMark", 1);
        qw.last("LIMIT 1");
        return warehouseMapper.selectOne(qw);
    }

    private void applyDelta(String warehouseCode, String warehouseName, String productId,
                            BigDecimal delta, String changeType, String bizId, String bizNo, String remark) {
        if (delta == null || delta.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("库存变动数量不能为0");
        }
        // 入库类变动必须为正
        if (("receive".equals(changeType) || "first_mile_in".equals(changeType)
                || "manual_in".equals(changeType) || "return_in".equals(changeType))
                && delta.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("入库数量必须大于0");
        }
        KcgOverseasStockEntity stock = this.baseMapper.findByWarehouseAndProduct(warehouseCode, productId);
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
                throw new IllegalArgumentException("库存不足，当前可售 " + before);
            }
            stock.setAvailableQty(after);
            if (delta.compareTo(BigDecimal.ZERO) > 0) {
                stock.setReceivedQty(nz(stock.getReceivedQty()).add(delta));
            }
            stock.setLastModifyTime(now);
            stock.setLastModifyUserId(userId);
            this.updateById(stock);
        }

        KcgOverseasStockLogEntity logRow = new KcgOverseasStockLogEntity();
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

    private KcgOverseasStockEntity newStockFromProduct(String warehouseCode, String warehouseName, String productId) {
        KcgOverseasStockEntity stock = new KcgOverseasStockEntity();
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
        stock.setStoreSyncStatus(0);
        return stock;
    }

    @Override
    @DSTransactional
    public Map<String, Object> batchUpdateSalePrice(KcgOverseasStockSalePriceForm form) {
        Map<String, Object> result = new LinkedHashMap<>();
        List<Map<String, Object>> fail = new ArrayList<>();
        int updated = 0;
        if (form == null) {
            result.put("success", false);
            result.put("updated", 0);
            result.put("fail", fail);
            result.put("message", "参数为空");
            return result;
        }
        List<KcgOverseasStockSalePriceForm.Item> items = form.getItems();
        if ((items == null || items.isEmpty())
                && form.getSalePrice() != null
                && form.getIds() != null
                && !form.getIds().isEmpty()) {
            items = new ArrayList<>();
            for (String id : form.getIds()) {
                KcgOverseasStockSalePriceForm.Item item = new KcgOverseasStockSalePriceForm.Item();
                item.setId(id);
                item.setSalePrice(form.getSalePrice());
                items.add(item);
            }
        }
        if (items == null || items.isEmpty()) {
            result.put("success", false);
            result.put("updated", 0);
            result.put("fail", fail);
            result.put("message", "请选择要改价的商品");
            return result;
        }
        Date now = new Date();
        String userId = UserProvider.getLoginUserId();
        for (KcgOverseasStockSalePriceForm.Item item : items) {
            if (item == null || StringUtil.isEmpty(item.getId())) {
                continue;
            }
            if (item.getSalePrice() == null || item.getSalePrice().compareTo(BigDecimal.ZERO) < 0) {
                Map<String, Object> f = new LinkedHashMap<>();
                f.put("id", item.getId());
                f.put("reason", "售卖价无效");
                fail.add(f);
                continue;
            }
            KcgOverseasStockEntity entity = this.getById(item.getId());
            if (entity == null) {
                Map<String, Object> f = new LinkedHashMap<>();
                f.put("id", item.getId());
                f.put("sku", item.getId());
                f.put("reason", "库存商品不存在");
                fail.add(f);
                continue;
            }
            entity.setSalePrice(item.getSalePrice());
            entity.setLastModifyTime(now);
            entity.setLastModifyUserId(userId);
            this.updateById(entity);
            updated++;
        }
        result.put("success", fail.isEmpty());
        result.put("updated", updated);
        result.put("fail", fail);
        result.put("message", "已更新 " + updated + " 件售卖价"
                + (fail.isEmpty() ? "" : "，失败 " + fail.size() + " 件"));
        return result;
    }

    @Override
    @DSTransactional
    public Map<String, Object> syncStorePool(List<String> ids) {
        Map<String, Object> result = new LinkedHashMap<>();
        List<Map<String, Object>> fail = new ArrayList<>();
        int synced = 0;
        int skipped = 0;
        if (ids == null || ids.isEmpty()) {
            result.put("success", false);
            result.put("synced", 0);
            result.put("skipped", 0);
            result.put("fail", fail);
            result.put("message", "请先勾选商品");
            return result;
        }
        Date now = new Date();
        String userId = UserProvider.getLoginUserId();
        for (String id : ids) {
            if (StringUtil.isEmpty(id)) {
                continue;
            }
            KcgOverseasStockEntity entity = this.getById(id);
            if (entity == null) {
                Map<String, Object> item = new LinkedHashMap<>();
                item.put("id", id);
                item.put("sku", id);
                item.put("reason", "库存商品不存在");
                fail.add(item);
                continue;
            }
            if (Integer.valueOf(1).equals(entity.getStoreSyncStatus())) {
                skipped++;
                continue;
            }
            entity.setStoreSyncStatus(1);
            entity.setStoreSyncTime(now);
            entity.setLastModifyTime(now);
            entity.setLastModifyUserId(userId);
            this.updateById(entity);
            synced++;
        }
        result.put("success", fail.isEmpty());
        result.put("synced", synced);
        result.put("skipped", skipped);
        result.put("fail", fail);
        result.put("message", "已同步 " + synced + " 件到门店进货"
                + (skipped > 0 ? "，跳过已同步 " + skipped + " 件" : "")
                + (fail.isEmpty() ? "" : "，失败 " + fail.size() + " 件"));
        return result;
    }

    /**
     * 影响可用库存的入库为正、出库为负；锁定/解锁/损耗本身不改变采购单剩余。
     */
    private static BigDecimal overseasSignedQty(KcgOverseasStockLogEntity row) {
        if (row == null) {
            return BigDecimal.ZERO;
        }
        BigDecimal q = nz(row.getChangeQty());
        String type = row.getChangeType();
        if ("manual_out".equals(type) || "outbound".equals(type)) {
            return q.compareTo(BigDecimal.ZERO) > 0 ? q.negate() : q;
        }
        if ("receive".equals(type) || "first_mile_in".equals(type)
                || "manual_in".equals(type) || "return_in".equals(type)) {
            return q.abs();
        }
        return q;
    }

    private static Map<String, Object> toLogMap(KcgOverseasStockLogEntity row) {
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

    private static boolean isWholeQty(BigDecimal v) {
        if (v == null) {
            return false;
        }
        return v.stripTrailingZeros().scale() <= 0;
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
