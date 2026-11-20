package com.kingcmaioa.service.impl;

import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.entity.KcgDomesticInboundEntity;
import com.kingcmaioa.entity.KcgDomesticInboundLineEntity;
import com.kingcmaioa.entity.KcgInboundExceptionEntity;
import com.kingcmaioa.entity.KcgInboundExceptionLineEntity;
import com.kingcmaioa.entity.KcgProductEntity;
import com.kingcmaioa.entity.KcgPurchaseEntity;
import com.kingcmaioa.entity.KcgPurchaseItemEntity;
import com.kingcmaioa.entity.KcgWarehouseEntity;
import com.kingcmaioa.mapper.KcgDomesticInboundLineMapper;
import com.kingcmaioa.mapper.KcgDomesticInboundMapper;
import com.kingcmaioa.mapper.KcgProductMapper;
import com.kingcmaioa.mapper.KcgPurchaseItemMapper;
import com.kingcmaioa.mapper.KcgPurchaseMapper;
import com.kingcmaioa.mapper.KcgWarehouseMapper;
import com.kingcmaioa.model.kcgdomesticinbound.KcgDomesticInboundPagination;
import com.kingcmaioa.service.KcgDomesticInboundService;
import com.kingcmaioa.service.KcgDomesticStockService;
import com.kingcmaioa.service.KcgInboundExceptionService;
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
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 国内仓入库 + 按计费重分摊国内运费
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class KcgDomesticInboundServiceImpl
        extends SuperServiceImpl<KcgDomesticInboundMapper, KcgDomesticInboundEntity>
        implements KcgDomesticInboundService {

    private static final BigDecimal FEE_TOLERANCE = new BigDecimal("0.01");

    /** 可办理国内仓入库的采购单状态：待收货 */
    private static final String[] PENDING_PO_STATUS = {"toReceive", "partial", "domesticArrived"};

    private final KcgDomesticInboundLineMapper lineMapper;
    private final KcgPurchaseMapper purchaseMapper;
    private final KcgPurchaseItemMapper purchaseItemMapper;
    private final KcgWarehouseMapper warehouseMapper;
    private final KcgProductMapper productMapper;
    private final KcgDomesticStockService domesticStockService;
    private final KcgInboundExceptionService inboundExceptionService;

    @Override
    public List<KcgDomesticInboundEntity> getList(KcgDomesticInboundPagination pagination) {
        QueryWrapper<KcgDomesticInboundEntity> qw = new QueryWrapper<>();
        if (StringUtil.isNotEmpty(pagination.getKeyword())) {
            String kw = pagination.getKeyword().trim();
            qw.and(w -> w.like("inboundNo", kw).or().like("purchaseNo", kw));
        }
        if (StringUtil.isNotEmpty(pagination.getStatus())) {
            qw.eq("status", pagination.getStatus().trim());
        }
        if (StringUtil.isNotEmpty(pagination.getWarehouseCode())) {
            qw.eq("warehouseCode", pagination.getWarehouseCode().trim());
        }
        qw.orderByDesc("f_creator_time");
        Page<KcgDomesticInboundEntity> page = new Page<>(pagination.getCurrentPage(), pagination.getPageSize());
        IPage<KcgDomesticInboundEntity> result = this.page(page, qw);
        return pagination.setData(result.getRecords(), result.getTotal());
    }

    @Override
    public Map<String, Object> kpi() {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("all", this.count());
        m.put("pending_accept", countByStatus("pending_accept"));
        m.put("pending_alloc", countByStatus("pending_alloc"));
        m.put("inbounded", countByStatus("inbounded"));
        return m;
    }

    private long countByStatus(String status) {
        QueryWrapper<KcgDomesticInboundEntity> qw = new QueryWrapper<>();
        qw.eq("status", status);
        return this.count(qw);
    }

    @Override
    public Map<String, Object> getDetail(String id) {
        KcgDomesticInboundEntity entity = requireInbound(id);
        List<KcgDomesticInboundLineEntity> lines = lineMapper.listByInboundId(id);
        entity.setLines(lines);
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("inbound", entity);
        result.put("lines", lines);
        if (!"inbounded".equals(entity.getStatus()) && lines != null && !lines.isEmpty()) {
            result.put("allocPreview", computeAlloc(entity, lines));
        }
        return result;
    }

    @Override
    @DSTransactional
    public Map<String, Object> createFromPurchase(String purchaseId, String warehouseCode) {
        if (StringUtil.isEmpty(purchaseId)) {
            throw new IllegalArgumentException("采购单ID不能为空");
        }
        QueryWrapper<KcgDomesticInboundEntity> existQw = new QueryWrapper<>();
        existQw.eq("purchaseId", purchaseId.trim());
        existQw.last("LIMIT 1");
        KcgDomesticInboundEntity existed = this.getOne(existQw);
        if (existed != null) {
            Map<String, Object> r = new LinkedHashMap<>();
            r.put("id", existed.getId());
            r.put("inboundNo", existed.getInboundNo());
            r.put("existed", true);
            return r;
        }

        KcgPurchaseEntity purchase = purchaseMapper.selectById(purchaseId.trim());
        if (purchase == null) {
            throw new IllegalArgumentException("采购单不存在");
        }
        if (!isPendingReceive(purchase.getPoStatus())) {
            throw new IllegalArgumentException("仅待收货采购单可办理国内仓入库，当前：" + purchase.getPoStatus());
        }
        if (domesticStockService.hasReceived(purchase.getId())) {
            throw new IllegalArgumentException("该采购单已完成收货入库，无需重复入库");
        }
        KcgWarehouseEntity wh = resolveWarehouse(purchase, warehouseCode);

        List<KcgPurchaseItemEntity> items = purchaseItemMapper.listByForeignId(purchase.getId());
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("采购明细为空，无法生成入库单");
        }

        Map<String, AggLine> byProduct = new LinkedHashMap<>();
        for (KcgPurchaseItemEntity item : items) {
            if (item == null || StringUtil.isEmpty(item.getProductId())) {
                continue;
            }
            BigDecimal qty = nz(item.getQty());
            if (qty.compareTo(BigDecimal.ZERO) <= 0) {
                continue;
            }
            AggLine agg = byProduct.computeIfAbsent(item.getProductId(), k -> new AggLine());
            agg.qty = agg.qty.add(qty);
            if (StringUtil.isEmpty(agg.skuCode)) {
                agg.skuCode = item.getSkuCode();
            }
            if (StringUtil.isEmpty(agg.productName)) {
                agg.productName = item.getProductName();
            }
            if (agg.unitPrice == null && item.getUnitPrice() != null) {
                agg.unitPrice = item.getUnitPrice();
            }
        }
        if (byProduct.isEmpty()) {
            throw new IllegalArgumentException("采购明细汇总后无有效商品");
        }

        Date now = new Date();
        String userId = UserProvider.getLoginUserId();
        KcgDomesticInboundEntity inbound = new KcgDomesticInboundEntity();
        inbound.setId(RandomUtil.uuId());
        inbound.setInboundNo(nextInboundNo());
        inbound.setPurchaseId(purchase.getId());
        inbound.setPurchaseNo(purchase.getPoNo());
        inbound.setWarehouseCode(wh.getWhCode());
        inbound.setWarehouseName(wh.getWhName());
        inbound.setFreightFeeCny(nz(purchase.getDomesticShipFee()).add(nz(purchase.getDomesticPickupFee())));
        inbound.setAllocStatus("pending");
        inbound.setStatus("pending_accept");
        inbound.setCreatorTime(now);
        inbound.setCreatorUserId(userId);
        inbound.setLastModifyTime(now);
        inbound.setLastModifyUserId(userId);

        BigDecimal totalActual = BigDecimal.ZERO;
        long sort = 1;
        List<KcgDomesticInboundLineEntity> lines = new ArrayList<>();
        for (Map.Entry<String, AggLine> e : byProduct.entrySet()) {
            String productId = e.getKey();
            AggLine agg = e.getValue();
            KcgProductEntity product = productMapper.selectById(productId);
            BigDecimal unitWeight = BigDecimal.ZERO;
            BigDecimal priceCny = nz(agg.unitPrice);
            if (product != null) {
                if (product.getGrossWeight() != null) {
                    unitWeight = product.getGrossWeight();
                }
                if (priceCny.compareTo(BigDecimal.ZERO) <= 0 && product.getPurchasePrice() != null) {
                    priceCny = product.getPurchasePrice();
                }
                if (StringUtil.isEmpty(agg.skuCode)) {
                    agg.skuCode = product.getSkuCode();
                }
                if (StringUtil.isEmpty(agg.productName)) {
                    agg.productName = product.getProductName();
                }
            }

            KcgDomesticInboundLineEntity line = new KcgDomesticInboundLineEntity();
            line.setId(RandomUtil.uuId());
            line.setInboundId(inbound.getId());
            line.setProductId(productId);
            line.setSkuCode(agg.skuCode);
            line.setProductName(agg.productName);
            line.setExpectQty(agg.qty);
            line.setIntactQty(agg.qty);
            line.setDamageQty(BigDecimal.ZERO);
            line.setLostQty(BigDecimal.ZERO);
            line.setActualQty(agg.qty);
            line.setBatchNo("LOT-CN-" + new SimpleDateFormat("yyMMdd").format(now) + "-" + sort);
            line.setUnitGrossWeight(unitWeight);
            line.setChargeableWeight(unitWeight.multiply(agg.qty).setScale(4, RoundingMode.HALF_UP));
            line.setOriginUnitPriceCny(priceCny);
            line.setAcceptStatus("合格");
            line.setCreatorTime(now);
            line.setSortCode(sort++);
            lines.add(line);
            totalActual = totalActual.add(agg.qty);
        }
        inbound.setActualQtyTotal(totalActual);
        this.save(inbound);
        for (KcgDomesticInboundLineEntity line : lines) {
            lineMapper.insert(line);
        }

        Map<String, Object> r = new LinkedHashMap<>();
        r.put("id", inbound.getId());
        r.put("inboundNo", inbound.getInboundNo());
        r.put("existed", false);
        return r;
    }

    @Override
    @DSTransactional
    public void saveAccept(String id, Map<String, Object> body) {
        KcgDomesticInboundEntity entity = requireInbound(id);
        if ("inbounded".equals(entity.getStatus())) {
            throw new IllegalArgumentException("已入库不可修改");
        }
        if (body == null) {
            body = new HashMap<>();
        }
        if (body.containsKey("freightFeeCny")) {
            BigDecimal fee = toDecimal(body.get("freightFeeCny"));
            if (fee.compareTo(BigDecimal.ZERO) < 0) {
                throw new IllegalArgumentException("国内运费不能为负");
            }
            entity.setFreightFeeCny(fee);
        }
        if (body.containsKey("boxCount")) {
            Object bc = body.get("boxCount");
            if (bc != null && StringUtil.isNotEmpty(String.valueOf(bc))) {
                entity.setBoxCount(new BigDecimal(String.valueOf(bc)).intValue());
            }
        }
        if (body.containsKey("remark")) {
            entity.setRemark(body.get("remark") == null ? null : String.valueOf(body.get("remark")));
        }

        Object rowsObj = body.get("lines");
        List<KcgDomesticInboundLineEntity> lines = lineMapper.listByInboundId(id);
        if (rowsObj instanceof List && lines != null) {
            Map<String, Map<?, ?>> byId = new HashMap<>();
            for (Object o : (List<?>) rowsObj) {
                if (o instanceof Map) {
                    Map<?, ?> m = (Map<?, ?>) o;
                    Object lid = m.get("id");
                    if (lid != null) {
                        byId.put(String.valueOf(lid), m);
                    }
                }
            }
            BigDecimal total = BigDecimal.ZERO;
            for (KcgDomesticInboundLineEntity line : lines) {
                Map<?, ?> patch = byId.get(line.getId());
                if (patch != null) {
                    BigDecimal expect = nz(line.getExpectQty());
                    boolean hasTriple = patch.containsKey("intactQty")
                            || patch.containsKey("damageQty")
                            || patch.containsKey("lostQty");
                    if (hasTriple) {
                        BigDecimal intact = patch.containsKey("intactQty")
                                ? toDecimal(patch.get("intactQty")) : nz(line.getIntactQty());
                        BigDecimal damage = patch.containsKey("damageQty")
                                ? toDecimal(patch.get("damageQty")) : nz(line.getDamageQty());
                        BigDecimal lost = patch.containsKey("lostQty")
                                ? toDecimal(patch.get("lostQty")) : nz(line.getLostQty());
                        applyQtyTriple(line, expect, intact, damage, lost);
                    } else if (patch.containsKey("actualQty")) {
                        // 兼容旧前端：只改 actualQty 时视为全完好差额进丢件
                        BigDecimal aq = toDecimal(patch.get("actualQty"));
                        if (aq.compareTo(BigDecimal.ZERO) < 0) {
                            throw new IllegalArgumentException("实收数量不能为负：" + line.getProductName());
                        }
                        if (!isWholeQty(aq)) {
                            throw new IllegalArgumentException("实收数量必须为整数件：" + line.getProductName());
                        }
                        if (aq.compareTo(expect) > 0) {
                            throw new IllegalArgumentException("实收不能大于应收：" + line.getProductName());
                        }
                        applyQtyTriple(line, expect, aq, BigDecimal.ZERO, expect.subtract(aq));
                    }
                    if (patch.containsKey("batchNo")) {
                        line.setBatchNo(str(patch.get("batchNo")));
                    }
                    if (patch.containsKey("unitGrossWeight")) {
                        BigDecimal w = toDecimal(patch.get("unitGrossWeight"));
                        if (w.compareTo(BigDecimal.ZERO) < 0) {
                            throw new IllegalArgumentException("单件毛重不能为负：" + line.getProductName());
                        }
                        line.setUnitGrossWeight(w);
                    }
                    if (patch.containsKey("originUnitPriceCny")) {
                        line.setOriginUnitPriceCny(toDecimal(patch.get("originUnitPriceCny")));
                    }
                    if (patch.containsKey("acceptStatus")) {
                        line.setAcceptStatus(str(patch.get("acceptStatus")));
                    }
                }
                if (line.getIntactQty() == null) {
                    line.setIntactQty(nz(line.getActualQty()));
                    line.setDamageQty(nz(line.getDamageQty()));
                    line.setLostQty(nz(line.getLostQty()));
                }
                line.setActualQty(nz(line.getIntactQty()));
                BigDecimal uw = nz(line.getUnitGrossWeight());
                BigDecimal aq = nz(line.getIntactQty());
                line.setChargeableWeight(uw.multiply(aq).setScale(4, RoundingMode.HALF_UP));
                if (nz(line.getDamageQty()).compareTo(BigDecimal.ZERO) > 0
                        || nz(line.getLostQty()).compareTo(BigDecimal.ZERO) > 0) {
                    line.setAcceptStatus("异常");
                } else if (StringUtil.isEmpty(line.getAcceptStatus()) || "异常".equals(line.getAcceptStatus())) {
                    line.setAcceptStatus("合格");
                }
                lineMapper.updateById(line);
                total = total.add(aq);
            }
            entity.setActualQtyTotal(total);
        }

        lines = lineMapper.listByInboundId(id);
        computeAlloc(entity, lines);
        for (KcgDomesticInboundLineEntity line : lines) {
            lineMapper.updateById(line);
        }
        touch(entity);
        this.updateById(entity);
    }

    @Override
    @DSTransactional
    public void submitAccept(String id) {
        KcgDomesticInboundEntity entity = requireInbound(id);
        if (!"pending_accept".equals(entity.getStatus()) && !"pending_alloc".equals(entity.getStatus())) {
            throw new IllegalArgumentException("当前状态不可提交验收：" + entity.getStatus());
        }
        List<KcgDomesticInboundLineEntity> lines = lineMapper.listByInboundId(id);
        validateAcceptLines(lines);
        if (entity.getFreightFeeCny() == null || entity.getFreightFeeCny().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("请填写国内运费(CNY)");
        }
        computeAlloc(entity, lines);
        for (KcgDomesticInboundLineEntity line : lines) {
            lineMapper.updateById(line);
        }
        entity.setStatus("pending_alloc");
        entity.setAllocStatus("pending");
        touch(entity);
        this.updateById(entity);
    }

    @Override
    public Map<String, Object> previewAlloc(String id) {
        KcgDomesticInboundEntity entity = requireInbound(id);
        List<KcgDomesticInboundLineEntity> lines = lineMapper.listByInboundId(id);
        return computeAlloc(entity, lines);
    }

    @Override
    @DSTransactional
    public void confirmAlloc(String id) {
        KcgDomesticInboundEntity entity = requireInbound(id);
        if ("inbounded".equals(entity.getStatus())) {
            log.info("国内仓入库单已完成，跳过：id={}", id);
            return;
        }
        if (!"pending_alloc".equals(entity.getStatus()) && !"pending_accept".equals(entity.getStatus())) {
            throw new IllegalArgumentException("仅待分摊/待验收可确认分摊入库，当前：" + entity.getStatus());
        }
        List<KcgDomesticInboundLineEntity> lines = lineMapper.listByInboundId(id);
        validateAcceptLines(lines);

        List<Map<String, Object>> stockLines = new ArrayList<>();
        List<KcgInboundExceptionLineEntity> excLines = new ArrayList<>();
        BigDecimal intactTotal = BigDecimal.ZERO;
        BigDecimal damageTotal = BigDecimal.ZERO;
        BigDecimal lostTotal = BigDecimal.ZERO;
        for (KcgDomesticInboundLineEntity line : lines) {
            BigDecimal intact = resolveIntact(line);
            intactTotal = intactTotal.add(intact);
            damageTotal = damageTotal.add(nz(line.getDamageQty()));
            lostTotal = lostTotal.add(nz(line.getLostQty()));
            if (intact.compareTo(BigDecimal.ZERO) > 0) {
                Map<String, Object> row = new HashMap<>(2);
                row.put("productId", line.getProductId());
                row.put("qty", intact);
                stockLines.add(row);
            }
            if (nz(line.getDamageQty()).compareTo(BigDecimal.ZERO) > 0
                    || nz(line.getLostQty()).compareTo(BigDecimal.ZERO) > 0) {
                KcgInboundExceptionLineEntity el = new KcgInboundExceptionLineEntity();
                el.setProductId(line.getProductId());
                el.setSkuCode(line.getSkuCode());
                el.setProductName(line.getProductName());
                el.setExpectQty(nz(line.getExpectQty()));
                el.setIntactQty(intact);
                el.setDamageQty(nz(line.getDamageQty()));
                el.setLostQty(nz(line.getLostQty()));
                el.setResponsibility("unknown");
                excLines.add(el);
            }
        }
        if (stockLines.isEmpty() && excLines.isEmpty()) {
            throw new IllegalArgumentException("无有效验收数量，无法入库");
        }

        // 有完好才做运费分摊平衡校验；全破损/丢件仅建异常单
        if (intactTotal.compareTo(BigDecimal.ZERO) > 0) {
            Map<String, Object> preview = computeAlloc(entity, lines);
            BigDecimal fee = nz(entity.getFreightFeeCny()).setScale(2, RoundingMode.HALF_UP);
            BigDecimal allocTotal = toDecimal(preview.get("allocTotal")).setScale(2, RoundingMode.HALF_UP);
            if (fee.subtract(allocTotal).abs().compareTo(FEE_TOLERANCE) > 0) {
                throw new IllegalArgumentException("分摊合计未与国内运费平衡，禁止入库");
            }
            for (KcgDomesticInboundLineEntity line : lines) {
                lineMapper.updateById(line);
            }
            domesticStockService.receiveFromInbound(
                    entity.getId(), entity.getInboundNo(),
                    entity.getPurchaseId(), entity.getPurchaseNo(),
                    entity.getWarehouseCode(), entity.getWarehouseName(),
                    stockLines);
        } else {
            for (KcgDomesticInboundLineEntity line : lines) {
                line.setWeightRatio(BigDecimal.ZERO);
                line.setAllocAmountCny(BigDecimal.ZERO);
                line.setFreightUnitCny(BigDecimal.ZERO);
                lineMapper.updateById(line);
            }
        }

        entity.setStatus("inbounded");
        entity.setAllocStatus("done");
        touch(entity);
        this.updateById(entity);

        // 同步采购单收货结果，避免采购中心重复收货
        applyPurchaseReceived(entity, lines, intactTotal, damageTotal.add(lostTotal));

        if (!excLines.isEmpty()) {
            KcgInboundExceptionEntity exc = inboundExceptionService.createFromInbound(
                    "domestic_inbound", entity.getId(), entity.getInboundNo(),
                    entity.getId(), entity.getInboundNo(),
                    entity.getWarehouseCode(), entity.getWarehouseName(),
                    excLines, "国内仓入库验收异常");
            if (exc != null) {
                log.info("已生成入库异常单：{} purchaseId={}", exc.getExceptionNo(), entity.getPurchaseId());
            }
        }
    }

    @Override
    public List<Map<String, Object>> pendingPurchaseOptions() {
        QueryWrapper<KcgPurchaseEntity> qw = new QueryWrapper<>();
        qw.in("poStatus", (Object[]) PENDING_PO_STATUS);
        qw.orderByDesc("f_creator_time");
        qw.last("LIMIT 200");
        List<KcgPurchaseEntity> purchases = purchaseMapper.selectList(qw);
        List<Map<String, Object>> result = new ArrayList<>();
        if (purchases == null) {
            return result;
        }
        for (KcgPurchaseEntity po : purchases) {
            if (po == null) {
                continue;
            }
            if (this.baseMapper.countByPurchaseId(po.getId()) > 0) {
                continue;
            }
            if (domesticStockService.hasReceived(po.getId())) {
                continue;
            }
            Map<String, Object> m = new LinkedHashMap<>();
            m.put("id", po.getId());
            m.put("poNo", po.getPoNo());
            m.put("supplierName", po.getSupplierName());
            m.put("poStatus", po.getPoStatus());
            m.put("expectQty", po.getExpectQty() != null ? po.getExpectQty() : po.getTotalQty());
            m.put("itemCount", po.getItemCount());
            m.put("orderDate", po.getOrderDate());
            KcgWarehouseEntity wh = tryResolveWarehouse(po);
            if (wh != null) {
                m.put("warehouseCode", wh.getWhCode());
                m.put("warehouseName", wh.getWhName());
            }
            result.add(m);
        }
        return result;
    }

    // ---------- helpers ----------

    private void applyPurchaseReceived(KcgDomesticInboundEntity inbound,
                                       List<KcgDomesticInboundLineEntity> lines,
                                       BigDecimal intactTotal, BigDecimal diffQty) {
        if (StringUtil.isEmpty(inbound.getPurchaseId()) || lines == null) {
            return;
        }
        KcgPurchaseEntity po = purchaseMapper.selectById(inbound.getPurchaseId());
        if (po == null) {
            return;
        }
        Date now = new Date();
        String userId = UserProvider.getLoginUserId();
        po.setReceiveStatus("received");
        po.setPoStatus("done");
        po.setPoProgress("done");
        po.setReceivedQtyTotal(intactTotal);
        po.setDiffQty(diffQty);
        po.setQcStatus(diffQty.compareTo(BigDecimal.ZERO) > 0 ? "exception" : "passed");
        po.setCurrentNode("已完成");
        if (po.getActualArriveDate() == null) {
            po.setActualArriveDate(now);
        }
        po.setLastModifyTime(now);
        po.setLastModifyUserId(userId);
        purchaseMapper.updateById(po);

        List<KcgPurchaseItemEntity> items = purchaseItemMapper.listByForeignId(po.getId());
        if (items == null || items.isEmpty()) {
            return;
        }
        Map<String, KcgDomesticInboundLineEntity> byProduct = new HashMap<>();
        for (KcgDomesticInboundLineEntity line : lines) {
            if (StringUtil.isNotEmpty(line.getProductId())) {
                byProduct.put(line.getProductId(), line);
            }
        }
        for (KcgPurchaseItemEntity item : items) {
            if (item == null || StringUtil.isEmpty(item.getProductId())) {
                continue;
            }
            KcgDomesticInboundLineEntity line = byProduct.get(item.getProductId());
            if (line == null) {
                continue;
            }
            item.setIntactQty(nz(line.getIntactQty()));
            item.setDamageQty(nz(line.getDamageQty()));
            item.setLostQty(nz(line.getLostQty()));
            item.setReceivedQty(nz(line.getIntactQty()));
            purchaseItemMapper.updateById(item);
        }
    }

    private Map<String, Object> computeAlloc(KcgDomesticInboundEntity entity,
                                             List<KcgDomesticInboundLineEntity> lines) {
        Map<String, Object> result = new LinkedHashMap<>();
        BigDecimal fee = nz(entity.getFreightFeeCny());

        BigDecimal totalWeight = BigDecimal.ZERO;
        List<KcgDomesticInboundLineEntity> valid = new ArrayList<>();
        if (lines != null) {
            for (KcgDomesticInboundLineEntity line : lines) {
                if (line == null) {
                    continue;
                }
                // 分摊与计费重只按完好数量
                BigDecimal aq = resolveIntact(line);
                line.setActualQty(aq);
                BigDecimal uw = nz(line.getUnitGrossWeight());
                BigDecimal cw = uw.multiply(aq).setScale(4, RoundingMode.HALF_UP);
                line.setChargeableWeight(cw);
                if (aq.compareTo(BigDecimal.ZERO) > 0 && cw.compareTo(BigDecimal.ZERO) > 0) {
                    valid.add(line);
                    totalWeight = totalWeight.add(cw);
                } else {
                    line.setWeightRatio(BigDecimal.ZERO);
                    line.setAllocAmountCny(BigDecimal.ZERO);
                    line.setFreightUnitCny(BigDecimal.ZERO);
                    line.setLandedUnitCny(nz(line.getOriginUnitPriceCny()));
                }
            }
        }

        BigDecimal allocated = BigDecimal.ZERO;
        for (int i = 0; i < valid.size(); i++) {
            KcgDomesticInboundLineEntity line = valid.get(i);
            BigDecimal aq = resolveIntact(line);
            BigDecimal cw = nz(line.getChargeableWeight());
            BigDecimal ratio;
            BigDecimal alloc;
            if (i == valid.size() - 1) {
                // 末行轧差，确保合计与运费一致
                alloc = fee.subtract(allocated).setScale(4, RoundingMode.HALF_UP);
                ratio = totalWeight.compareTo(BigDecimal.ZERO) > 0
                        ? cw.divide(totalWeight, 6, RoundingMode.HALF_UP) : BigDecimal.ZERO;
            } else {
                ratio = totalWeight.compareTo(BigDecimal.ZERO) > 0
                        ? cw.divide(totalWeight, 6, RoundingMode.HALF_UP) : BigDecimal.ZERO;
                alloc = fee.multiply(ratio).setScale(4, RoundingMode.HALF_UP);
                allocated = allocated.add(alloc);
            }
            line.setWeightRatio(ratio);
            line.setAllocAmountCny(alloc);
            BigDecimal unitFreight = aq.compareTo(BigDecimal.ZERO) > 0
                    ? alloc.divide(aq, 6, RoundingMode.HALF_UP) : BigDecimal.ZERO;
            line.setFreightUnitCny(unitFreight);
            line.setLandedUnitCny(nz(line.getOriginUnitPriceCny()).add(unitFreight)
                    .setScale(6, RoundingMode.HALF_UP));
        }

        BigDecimal allocTotal = BigDecimal.ZERO;
        BigDecimal weightSum = BigDecimal.ZERO;
        if (lines != null) {
            for (KcgDomesticInboundLineEntity line : lines) {
                allocTotal = allocTotal.add(nz(line.getAllocAmountCny()));
                weightSum = weightSum.add(nz(line.getChargeableWeight()));
            }
        }
        result.put("freightFeeCny", fee);
        result.put("totalChargeableWeight", weightSum);
        result.put("allocTotal", allocTotal);
        result.put("lines", lines);
        return result;
    }

    private void validateAcceptLines(List<KcgDomesticInboundLineEntity> lines) {
        if (lines == null || lines.isEmpty()) {
            throw new IllegalArgumentException("入库明细为空");
        }
        boolean anyIntact = false;
        for (KcgDomesticInboundLineEntity line : lines) {
            BigDecimal expect = nz(line.getExpectQty());
            BigDecimal intact = resolveIntact(line);
            BigDecimal damage = nz(line.getDamageQty());
            BigDecimal lost = nz(line.getLostQty());
            if (line.getIntactQty() == null && line.getDamageQty() == null && line.getLostQty() == null) {
                intact = nz(line.getActualQty());
                damage = BigDecimal.ZERO;
                lost = expect.subtract(intact);
                if (lost.compareTo(BigDecimal.ZERO) < 0) {
                    throw new IllegalArgumentException("实收不能大于应收：" + line.getProductName());
                }
            }
            applyQtyTriple(line, expect, intact, damage, lost);
            if (intact.compareTo(BigDecimal.ZERO) > 0) {
                anyIntact = true;
                if (nz(line.getUnitGrossWeight()).compareTo(BigDecimal.ZERO) <= 0) {
                    throw new IllegalArgumentException("完好件数大于0时单件毛重必须大于0：" + line.getProductName());
                }
            } else if (damage.compareTo(BigDecimal.ZERO) > 0 || lost.compareTo(BigDecimal.ZERO) > 0) {
                // 整行异常也可提交，入库时仅建异常单
            } else {
                throw new IllegalArgumentException("数量无效：" + line.getProductName());
            }
        }
        if (!anyIntact) {
            boolean anyAbnormal = false;
            for (KcgDomesticInboundLineEntity line : lines) {
                if (nz(line.getDamageQty()).compareTo(BigDecimal.ZERO) > 0
                        || nz(line.getLostQty()).compareTo(BigDecimal.ZERO) > 0) {
                    anyAbnormal = true;
                    break;
                }
            }
            if (!anyAbnormal) {
                throw new IllegalArgumentException("至少一行完好数量大于0");
            }
        }
    }

    private void applyQtyTriple(KcgDomesticInboundLineEntity line, BigDecimal expect,
                                BigDecimal intact, BigDecimal damage, BigDecimal lost) {
        if (intact.compareTo(BigDecimal.ZERO) < 0 || damage.compareTo(BigDecimal.ZERO) < 0
                || lost.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("完好/破损/丢件数量不能为负：" + line.getProductName());
        }
        if (!isWholeQty(intact) || !isWholeQty(damage) || !isWholeQty(lost)) {
            throw new IllegalArgumentException("完好/破损/丢件数量必须为整数件：" + line.getProductName());
        }
        if (intact.add(damage).add(lost).compareTo(expect) != 0) {
            throw new IllegalArgumentException("完好+破损+丢件必须等于应收：" + line.getProductName()
                    + "（应收" + expect + "）");
        }
        line.setIntactQty(intact);
        line.setDamageQty(damage);
        line.setLostQty(lost);
        line.setActualQty(intact);
    }

    private BigDecimal resolveIntact(KcgDomesticInboundLineEntity line) {
        if (line == null) {
            return BigDecimal.ZERO;
        }
        if (line.getIntactQty() != null) {
            return nz(line.getIntactQty());
        }
        return nz(line.getActualQty());
    }

    private KcgDomesticInboundEntity requireInbound(String id) {
        if (StringUtil.isEmpty(id)) {
            throw new IllegalArgumentException("入库单ID不能为空");
        }
        KcgDomesticInboundEntity entity = this.getById(id);
        if (entity == null) {
            throw new IllegalArgumentException("入库单不存在");
        }
        return entity;
    }

    private KcgWarehouseEntity resolveWarehouse(KcgPurchaseEntity purchase, String warehouseCode) {
        if (StringUtil.isNotEmpty(warehouseCode)) {
            KcgWarehouseEntity wh = findDomesticWarehouseByCode(warehouseCode.trim());
            if (wh == null) {
                throw new IllegalArgumentException("国内仓库无效或未启用：" + warehouseCode);
            }
            return wh;
        }
        KcgWarehouseEntity fromPurchase = tryResolveWarehouse(purchase);
        if (fromPurchase == null) {
            throw new IllegalArgumentException("请选择国内入库仓");
        }
        return fromPurchase;
    }

    private KcgWarehouseEntity tryResolveWarehouse(KcgPurchaseEntity purchase) {
        if (purchase == null) {
            return null;
        }
        if (StringUtil.isNotEmpty(purchase.getDomesticWarehouseId())) {
            KcgWarehouseEntity byId = warehouseMapper.selectById(purchase.getDomesticWarehouseId());
            if (isDomestic(byId) && StringUtil.isNotEmpty(byId.getWhCode())) {
                return byId;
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
                return row;
            }
        }
        for (KcgWarehouseEntity row : list) {
            if (StringUtil.isNotEmpty(row.getWhName())
                    && (n.contains(row.getWhName()) || row.getWhName().contains(n))) {
                return row;
            }
        }
        return null;
    }

    private KcgWarehouseEntity findDomesticWarehouseByCode(String code) {
        QueryWrapper<KcgWarehouseEntity> qw = new QueryWrapper<>();
        qw.eq("whCode", code);
        qw.eq("regionType", "domestic");
        qw.eq("enabledMark", 1);
        qw.last("LIMIT 1");
        return warehouseMapper.selectOne(qw);
    }

    private static boolean isDomestic(KcgWarehouseEntity wh) {
        return wh != null && "domestic".equalsIgnoreCase(wh.getRegionType())
                && (wh.getEnabledMark() == null || wh.getEnabledMark() == 1);
    }

    private static boolean isPendingReceive(String poStatus) {
        if (StringUtil.isEmpty(poStatus)) {
            return false;
        }
        for (String s : PENDING_PO_STATUS) {
            if (s.equals(poStatus)) {
                return true;
            }
        }
        return false;
    }

    private String nextInboundNo() {
        String ym = new SimpleDateFormat("yyyyMM").format(new Date());
        String prefix = "RCV-CN-" + ym + "-";
        String max = this.baseMapper.findMaxInboundNoByPrefix(prefix);
        int seq = 1;
        if (StringUtil.isNotEmpty(max) && max.length() > prefix.length()) {
            try {
                seq = Integer.parseInt(max.substring(prefix.length())) + 1;
            } catch (NumberFormatException ignored) {
                seq = 1;
            }
        }
        return prefix + String.format("%04d", seq);
    }

    private void touch(KcgDomesticInboundEntity entity) {
        entity.setLastModifyTime(new Date());
        entity.setLastModifyUserId(UserProvider.getLoginUserId());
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

    private static String str(Object v) {
        return v == null ? null : String.valueOf(v);
    }

    private static class AggLine {
        BigDecimal qty = BigDecimal.ZERO;
        String skuCode;
        String productName;
        BigDecimal unitPrice;
    }

    @Override
    @DSTransactional
    public void delete(String id) {
        if (StringUtil.isEmpty(id)) {
            return;
        }
        lineMapper.delete(new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<KcgDomesticInboundLineEntity>()
                .eq(KcgDomesticInboundLineEntity::getInboundId, id));
        this.removeById(id);
    }

    @Override
    @DSTransactional
    public void batchDelete(List<String> ids) {
        if (ids == null || ids.isEmpty()) {
            return;
        }
        for (String id : ids) {
            delete(id);
        }
    }

}
