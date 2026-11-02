package com.kingcmaioa.service.impl;

import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.entity.KcgFirstMileEntity;
import com.kingcmaioa.entity.KcgFirstMileLineEntity;
import com.kingcmaioa.entity.KcgInboundExceptionEntity;
import com.kingcmaioa.entity.KcgInboundExceptionLineEntity;
import com.kingcmaioa.entity.KcgOverseasInboundEntity;
import com.kingcmaioa.entity.KcgOverseasInboundLineEntity;
import com.kingcmaioa.entity.KcgProductEntity;
import com.kingcmaioa.entity.KcgPurchaseItemEntity;
import com.kingcmaioa.entity.KcgWarehouseEntity;
import com.kingcmaioa.mapper.KcgDomesticInboundLineMapper;
import com.kingcmaioa.mapper.KcgFirstMileLineMapper;
import com.kingcmaioa.mapper.KcgFirstMileMapper;
import com.kingcmaioa.mapper.KcgOverseasInboundLineMapper;
import com.kingcmaioa.mapper.KcgOverseasInboundMapper;
import com.kingcmaioa.mapper.KcgProductMapper;
import com.kingcmaioa.mapper.KcgPurchaseItemMapper;
import com.kingcmaioa.mapper.KcgWarehouseMapper;
import com.kingcmaioa.model.kcgoverseasinbound.KcgOverseasInboundPagination;
import com.kingcmaioa.service.KcgInboundExceptionService;
import com.kingcmaioa.service.KcgOverseasInboundService;
import com.kingcmaioa.service.KcgOverseasStockService;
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
 * 国外仓入库 + 按计费重成本分摊
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class KcgOverseasInboundServiceImpl
        extends SuperServiceImpl<KcgOverseasInboundMapper, KcgOverseasInboundEntity>
        implements KcgOverseasInboundService {

    private static final BigDecimal FEE_TOLERANCE = new BigDecimal("0.01");
    private static final BigDecimal DEFAULT_RATE = new BigDecimal("7.20");

    private final KcgOverseasInboundLineMapper lineMapper;
    private final KcgFirstMileMapper firstMileMapper;
    private final KcgFirstMileLineMapper firstMileLineMapper;
    private final KcgWarehouseMapper warehouseMapper;
    private final KcgProductMapper productMapper;
    private final KcgPurchaseItemMapper purchaseItemMapper;
    private final KcgDomesticInboundLineMapper domesticInboundLineMapper;
    private final KcgOverseasStockService overseasStockService;
    private final KcgInboundExceptionService inboundExceptionService;

    @Override
    public List<KcgOverseasInboundEntity> getList(KcgOverseasInboundPagination pagination) {
        QueryWrapper<KcgOverseasInboundEntity> qw = new QueryWrapper<>();
        if (StringUtil.isNotEmpty(pagination.getKeyword())) {
            String kw = pagination.getKeyword().trim();
            qw.and(w -> w.like("inboundNo", kw).or().like("shipNo", kw));
        }
        if (StringUtil.isNotEmpty(pagination.getStatus())) {
            qw.eq("status", pagination.getStatus().trim());
        }
        if (StringUtil.isNotEmpty(pagination.getWarehouseCode())) {
            qw.eq("warehouseCode", pagination.getWarehouseCode().trim());
        }
        qw.orderByDesc("f_creator_time");
        Page<KcgOverseasInboundEntity> page = new Page<>(pagination.getCurrentPage(), pagination.getPageSize());
        IPage<KcgOverseasInboundEntity> result = this.page(page, qw);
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
        QueryWrapper<KcgOverseasInboundEntity> qw = new QueryWrapper<>();
        qw.eq("status", status);
        return this.count(qw);
    }

    @Override
    public Map<String, Object> getDetail(String id) {
        KcgOverseasInboundEntity entity = requireInbound(id);
        List<KcgOverseasInboundLineEntity> lines = lineMapper.listByInboundId(id);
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
    public Map<String, Object> createFromFirstMile(String shipId) {
        if (StringUtil.isEmpty(shipId)) {
            throw new IllegalArgumentException("头程单ID不能为空");
        }
        QueryWrapper<KcgOverseasInboundEntity> existQw = new QueryWrapper<>();
        existQw.eq("shipId", shipId.trim());
        existQw.last("LIMIT 1");
        KcgOverseasInboundEntity existed = this.getOne(existQw);
        if (existed != null) {
            Map<String, Object> r = new LinkedHashMap<>();
            r.put("id", existed.getId());
            r.put("inboundNo", existed.getInboundNo());
            r.put("existed", true);
            return r;
        }

        KcgFirstMileEntity ship = firstMileMapper.selectById(shipId.trim());
        if (ship == null) {
            throw new IllegalArgumentException("头程单不存在");
        }
        if (!"arrived".equals(ship.getStatus()) && !"inbounded".equals(ship.getStatus())) {
            throw new IllegalArgumentException("仅已到仓的头程可办理入库验收，当前：" + ship.getStatus());
        }
        if (StringUtil.isEmpty(ship.getToWarehouseCode())) {
            throw new IllegalArgumentException("目的国外仓编码不能为空");
        }
        KcgWarehouseEntity toWh = findOverseasWarehouse(ship.getToWarehouseCode());
        if (toWh == null) {
            throw new IllegalArgumentException("目的仓无效或未启用：" + ship.getToWarehouseCode());
        }

        List<KcgFirstMileLineEntity> fmLines = firstMileLineMapper.listByShipId(ship.getId());
        if (fmLines == null || fmLines.isEmpty()) {
            throw new IllegalArgumentException("头程明细为空，无法生成入库单");
        }

        // NEW-20261027-04：按「商品 + 采购来源」汇总，避免同 SKU 不同采购批次成本被首条覆盖
        Map<String, AggLine> bySource = new LinkedHashMap<>();
        for (KcgFirstMileLineEntity fl : fmLines) {
            if (fl == null || StringUtil.isEmpty(fl.getProductId())) {
                continue;
            }
            BigDecimal qty = nz(fl.getQty());
            if (qty.compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException("头程明细数量必须大于0："
                        + nzStr(fl.getProductName(), fl.getProductId()));
            }
            String purchaseId = StringUtil.isNotEmpty(fl.getPurchaseId()) ? fl.getPurchaseId().trim() : "";
            String aggKey = fl.getProductId() + "\0" + purchaseId;
            AggLine agg = bySource.computeIfAbsent(aggKey, k -> new AggLine());
            agg.productId = fl.getProductId();
            agg.qty = agg.qty.add(qty);
            if (StringUtil.isEmpty(agg.skuCode)) {
                agg.skuCode = fl.getSkuCode();
            }
            if (StringUtil.isEmpty(agg.productName)) {
                agg.productName = fl.getProductName();
            }
            if (StringUtil.isEmpty(agg.purchaseId) && StringUtil.isNotEmpty(purchaseId)) {
                agg.purchaseId = purchaseId;
            }
            if (StringUtil.isEmpty(agg.batchNo) && StringUtil.isNotEmpty(fl.getPurchaseNo())) {
                agg.batchNo = fl.getPurchaseNo();
            }
        }
        if (bySource.isEmpty()) {
            throw new IllegalArgumentException("头程明细汇总后无有效商品");
        }

        Date now = new Date();
        String userId = UserProvider.getLoginUserId();
        KcgOverseasInboundEntity inbound = new KcgOverseasInboundEntity();
        inbound.setId(RandomUtil.uuId());
        inbound.setInboundNo(nextInboundNo());
        inbound.setShipId(ship.getId());
        inbound.setShipNo(ship.getShipNo());
        inbound.setWarehouseCode(ship.getToWarehouseCode().trim());
        inbound.setWarehouseName(StringUtil.isNotEmpty(ship.getToWarehouse())
                ? ship.getToWarehouse() : toWh.getWhName());
        inbound.setBoxCount(ship.getBoxCount());
        inbound.setFirstLegFeeUsd(ship.getFirstLegFee());
        inbound.setExchangeRate(DEFAULT_RATE);
        inbound.setAllocStatus("pending");
        inbound.setStatus("pending_accept");
        inbound.setCreatorTime(now);
        inbound.setCreatorUserId(userId);
        inbound.setLastModifyTime(now);
        inbound.setLastModifyUserId(userId);

        BigDecimal totalActual = BigDecimal.ZERO;
        long sort = 1;
        List<KcgOverseasInboundLineEntity> lines = new ArrayList<>();
        for (AggLine agg : bySource.values()) {
            String productId = agg.productId;
            KcgProductEntity product = productMapper.selectById(productId);
            BigDecimal unitWeight = BigDecimal.ZERO;
            BigDecimal priceCny = BigDecimal.ZERO;
            if (product != null) {
                if (product.getGrossWeight() != null) {
                    unitWeight = product.getGrossWeight();
                }
                if (product.getPurchasePrice() != null) {
                    priceCny = product.getPurchasePrice();
                }
                if (StringUtil.isEmpty(agg.skuCode)) {
                    agg.skuCode = product.getSkuCode();
                }
                if (StringUtil.isEmpty(agg.productName)) {
                    agg.productName = product.getProductName();
                }
            }
            // 采购明细单价优先
            if (StringUtil.isNotEmpty(agg.purchaseId)) {
                BigDecimal poPrice = findPoUnitPrice(agg.purchaseId, productId);
                if (poPrice != null) {
                    priceCny = poPrice;
                }
            }
            // BUG-L03 / NEW-20261027-04：按头程绑定的采购批次取国内落地成本，避免串用最近一条
            try {
                BigDecimal domesticLanded = null;
                if (StringUtil.isNotEmpty(agg.purchaseId)) {
                    domesticLanded = domesticInboundLineMapper.landedUnitCnyByPurchase(productId, agg.purchaseId);
                } else {
                    // 无采购来源时才允许按商品取最近落地成本
                    domesticLanded = domesticInboundLineMapper.latestLandedUnitCny(productId);
                }
                if (domesticLanded != null && domesticLanded.compareTo(BigDecimal.ZERO) > 0) {
                    priceCny = domesticLanded;
                }
            } catch (Exception ignore) {
                // 无国内落地成本时保留采购价
            }

            KcgOverseasInboundLineEntity line = new KcgOverseasInboundLineEntity();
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
            line.setBatchNo("LOT-" + new SimpleDateFormat("yyMMdd").format(now) + "-" + sort);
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
        for (KcgOverseasInboundLineEntity line : lines) {
            lineMapper.insert(line);
        }

        // 头程标记入库进行中，不改 status=arrived
        ship.setInboundStatus("pending");
        ship.setLastModifyTime(now);
        ship.setLastModifyUserId(userId);
        firstMileMapper.updateById(ship);

        Map<String, Object> r = new LinkedHashMap<>();
        r.put("id", inbound.getId());
        r.put("inboundNo", inbound.getInboundNo());
        r.put("existed", false);
        return r;
    }

    @Override
    @DSTransactional
    public void saveAccept(String id, Map<String, Object> body) {
        KcgOverseasInboundEntity entity = requireInbound(id);
        if ("inbounded".equals(entity.getStatus())) {
            throw new IllegalArgumentException("已入库不可修改");
        }
        if (body == null) {
            body = new HashMap<>();
        }
        if (body.containsKey("firstLegFeeUsd")) {
            entity.setFirstLegFeeUsd(toDecimal(body.get("firstLegFeeUsd")));
        }
        if (body.containsKey("exchangeRate")) {
            BigDecimal rate = toDecimal(body.get("exchangeRate"));
            if (rate.compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException("采购汇率必须大于0");
            }
            entity.setExchangeRate(rate);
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
        List<KcgOverseasInboundLineEntity> lines = lineMapper.listByInboundId(id);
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
            for (KcgOverseasInboundLineEntity line : lines) {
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
                // 历史数据兜底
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

        // 预计算分摊字段（草稿）
        lines = lineMapper.listByInboundId(id);
        computeAlloc(entity, lines);
        for (KcgOverseasInboundLineEntity line : lines) {
            lineMapper.updateById(line);
        }
        touch(entity);
        this.updateById(entity);
    }

    @Override
    @DSTransactional
    public void submitAccept(String id) {
        KcgOverseasInboundEntity entity = requireInbound(id);
        if (!"pending_accept".equals(entity.getStatus()) && !"pending_alloc".equals(entity.getStatus())) {
            throw new IllegalArgumentException("当前状态不可提交验收：" + entity.getStatus());
        }
        List<KcgOverseasInboundLineEntity> lines = lineMapper.listByInboundId(id);
        validateAcceptLines(lines);
        if (entity.getFirstLegFeeUsd() == null || entity.getFirstLegFeeUsd().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("请填写头程实际费用(USD)");
        }
        if (entity.getExchangeRate() == null || entity.getExchangeRate().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("请填写有效采购汇率");
        }
        computeAlloc(entity, lines);
        for (KcgOverseasInboundLineEntity line : lines) {
            lineMapper.updateById(line);
        }
        entity.setStatus("pending_alloc");
        entity.setAllocStatus("pending");
        touch(entity);
        this.updateById(entity);
    }

    @Override
    public Map<String, Object> previewAlloc(String id) {
        KcgOverseasInboundEntity entity = requireInbound(id);
        List<KcgOverseasInboundLineEntity> lines = lineMapper.listByInboundId(id);
        return computeAlloc(entity, lines);
    }

    @Override
    @DSTransactional
    public void confirmAlloc(String id) {
        KcgOverseasInboundEntity entity = requireInbound(id);
        if ("inbounded".equals(entity.getStatus())) {
            log.info("入库单已完成，跳过：id={}", id);
            return;
        }
        if (!"pending_alloc".equals(entity.getStatus()) && !"pending_accept".equals(entity.getStatus())) {
            throw new IllegalArgumentException("仅待分摊/待验收可确认分摊入库，当前：" + entity.getStatus());
        }
        List<KcgOverseasInboundLineEntity> lines = lineMapper.listByInboundId(id);
        validateAcceptLines(lines);
        if (entity.getFirstLegFeeUsd() == null || entity.getFirstLegFeeUsd().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("头程实际费用不能为空");
        }
        if (entity.getExchangeRate() == null || entity.getExchangeRate().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("采购汇率必须大于0");
        }

        List<Map<String, Object>> stockLines = new ArrayList<>();
        List<KcgInboundExceptionLineEntity> excLines = new ArrayList<>();
        BigDecimal intactTotal = BigDecimal.ZERO;
        for (KcgOverseasInboundLineEntity line : lines) {
            BigDecimal intact = resolveIntact(line);
            intactTotal = intactTotal.add(intact);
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

        // 有完好才做费用分摊平衡校验；全破损/丢件仅建异常单
        if (intactTotal.compareTo(BigDecimal.ZERO) > 0) {
            Map<String, Object> preview = computeAlloc(entity, lines);
            BigDecimal fee = nz(entity.getFirstLegFeeUsd()).setScale(2, RoundingMode.HALF_UP);
            BigDecimal allocTotal = toDecimal(preview.get("allocTotal")).setScale(2, RoundingMode.HALF_UP);
            if (fee.subtract(allocTotal).abs().compareTo(FEE_TOLERANCE) > 0) {
                throw new IllegalArgumentException("分摊合计未与头程费用平衡，禁止入库");
            }
            for (KcgOverseasInboundLineEntity line : lines) {
                lineMapper.updateById(line);
            }
            overseasStockService.receiveFromFirstMile(
                    entity.getWarehouseCode(),
                    entity.getWarehouseName(),
                    entity.getShipId(),
                    entity.getShipNo(),
                    stockLines);
            for (KcgOverseasInboundLineEntity line : lines) {
                if (resolveIntact(line).compareTo(BigDecimal.ZERO) <= 0) {
                    continue;
                }
                overseasStockService.applyLandedCost(
                        entity.getWarehouseCode(),
                        line.getProductId(),
                        line.getOriginUnitPriceUsd(),
                        line.getFirstMileUnitUsd(),
                        line.getLandedUnitUsd());
            }
        } else {
            for (KcgOverseasInboundLineEntity line : lines) {
                line.setWeightRatio(BigDecimal.ZERO);
                line.setAllocAmountUsd(BigDecimal.ZERO);
                line.setFirstMileUnitUsd(BigDecimal.ZERO);
                lineMapper.updateById(line);
            }
        }

        entity.setStatus("inbounded");
        entity.setAllocStatus("done");
        touch(entity);
        this.updateById(entity);

        KcgFirstMileEntity ship = firstMileMapper.selectById(entity.getShipId());
        if (ship != null) {
            ship.setStatus("inbounded");
            ship.setInboundStatus("done");
            ship.setLastModifyTime(new Date());
            ship.setLastModifyUserId(UserProvider.getLoginUserId());
            firstMileMapper.updateById(ship);
        }

        if (!excLines.isEmpty()) {
            KcgInboundExceptionEntity exc = inboundExceptionService.createFromInbound(
                    "first_mile", entity.getShipId(), entity.getShipNo(),
                    entity.getId(), entity.getInboundNo(),
                    entity.getWarehouseCode(), entity.getWarehouseName(),
                    excLines, "头程入库验收异常");
            if (exc != null) {
                log.info("已生成入库异常单：{} shipId={}", exc.getExceptionNo(), entity.getShipId());
            }
        }
    }

    @Override
    public List<Map<String, Object>> arrivedShipOptions() {
        QueryWrapper<KcgFirstMileEntity> qw = new QueryWrapper<>();
        qw.eq("status", "arrived");
        qw.orderByDesc("f_creator_time");
        qw.last("LIMIT 200");
        List<KcgFirstMileEntity> ships = firstMileMapper.selectList(qw);
        List<Map<String, Object>> result = new ArrayList<>();
        if (ships == null) {
            return result;
        }
        for (KcgFirstMileEntity ship : ships) {
            if (ship == null) {
                continue;
            }
            if (this.baseMapper.countByShipId(ship.getId()) > 0) {
                continue;
            }
            Map<String, Object> m = new LinkedHashMap<>();
            m.put("id", ship.getId());
            m.put("shipNo", ship.getShipNo());
            m.put("toWarehouse", ship.getToWarehouse());
            m.put("toWarehouseCode", ship.getToWarehouseCode());
            m.put("boxCount", ship.getBoxCount());
            m.put("firstLegFee", ship.getFirstLegFee());
            result.add(m);
        }
        return result;
    }

    // ---------- helpers ----------

    private Map<String, Object> computeAlloc(KcgOverseasInboundEntity entity,
                                             List<KcgOverseasInboundLineEntity> lines) {
        Map<String, Object> result = new LinkedHashMap<>();
        BigDecimal fee = nz(entity.getFirstLegFeeUsd());
        BigDecimal rate = entity.getExchangeRate() != null && entity.getExchangeRate().compareTo(BigDecimal.ZERO) > 0
                ? entity.getExchangeRate() : DEFAULT_RATE;

        BigDecimal totalWeight = BigDecimal.ZERO;
        List<KcgOverseasInboundLineEntity> valid = new ArrayList<>();
        if (lines != null) {
            for (KcgOverseasInboundLineEntity line : lines) {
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
                    line.setAllocAmountUsd(BigDecimal.ZERO);
                    line.setFirstMileUnitUsd(BigDecimal.ZERO);
                    BigDecimal originUsd = BigDecimal.ZERO;
                    if (nz(line.getOriginUnitPriceCny()).compareTo(BigDecimal.ZERO) > 0) {
                        originUsd = line.getOriginUnitPriceCny().divide(rate, 6, RoundingMode.HALF_UP);
                    }
                    line.setOriginUnitPriceUsd(originUsd);
                    line.setLandedUnitUsd(originUsd);
                }
            }
        }

        BigDecimal allocated = BigDecimal.ZERO;
        for (int i = 0; i < valid.size(); i++) {
            KcgOverseasInboundLineEntity line = valid.get(i);
            BigDecimal aq = resolveIntact(line);
            BigDecimal cw = nz(line.getChargeableWeight());
            BigDecimal ratio;
            BigDecimal alloc;
            if (i == valid.size() - 1) {
                // 末行轧差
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
            line.setAllocAmountUsd(alloc);
            BigDecimal originUsd = BigDecimal.ZERO;
            if (nz(line.getOriginUnitPriceCny()).compareTo(BigDecimal.ZERO) > 0) {
                originUsd = line.getOriginUnitPriceCny().divide(rate, 6, RoundingMode.HALF_UP);
            }
            line.setOriginUnitPriceUsd(originUsd);
            BigDecimal unitFm = aq.compareTo(BigDecimal.ZERO) > 0
                    ? alloc.divide(aq, 6, RoundingMode.HALF_UP) : BigDecimal.ZERO;
            line.setFirstMileUnitUsd(unitFm);
            line.setLandedUnitUsd(originUsd.add(unitFm).setScale(6, RoundingMode.HALF_UP));
        }

        BigDecimal allocTotal = BigDecimal.ZERO;
        BigDecimal weightSum = BigDecimal.ZERO;
        if (lines != null) {
            for (KcgOverseasInboundLineEntity line : lines) {
                allocTotal = allocTotal.add(nz(line.getAllocAmountUsd()));
                weightSum = weightSum.add(nz(line.getChargeableWeight()));
            }
        }
        result.put("firstLegFeeUsd", fee);
        result.put("exchangeRate", rate);
        result.put("totalChargeableWeight", weightSum);
        result.put("allocTotal", allocTotal);
        result.put("lines", lines);
        return result;
    }

    private void validateAcceptLines(List<KcgOverseasInboundLineEntity> lines) {
        if (lines == null || lines.isEmpty()) {
            throw new IllegalArgumentException("入库明细为空");
        }
        boolean anyIntact = false;
        for (KcgOverseasInboundLineEntity line : lines) {
            BigDecimal expect = nz(line.getExpectQty());
            BigDecimal intact = resolveIntact(line);
            BigDecimal damage = nz(line.getDamageQty());
            BigDecimal lost = nz(line.getLostQty());
            // 若三字段未齐，按 actualQty 兼容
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
                // 整行异常也可提交，分摊阶段会拦截无完好入库
            } else {
                throw new IllegalArgumentException("数量无效：" + line.getProductName());
            }
        }
        if (!anyIntact) {
            // 允许全丢件/破损提交验收，但 confirmAlloc 会要求至少有完好；此处仅校验等式
            boolean anyAbnormal = false;
            for (KcgOverseasInboundLineEntity line : lines) {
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

    private void applyQtyTriple(KcgOverseasInboundLineEntity line, BigDecimal expect,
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

    private BigDecimal resolveIntact(KcgOverseasInboundLineEntity line) {
        if (line == null) {
            return BigDecimal.ZERO;
        }
        if (line.getIntactQty() != null) {
            return nz(line.getIntactQty());
        }
        return nz(line.getActualQty());
    }

    private KcgOverseasInboundEntity requireInbound(String id) {
        if (StringUtil.isEmpty(id)) {
            throw new IllegalArgumentException("入库单ID不能为空");
        }
        KcgOverseasInboundEntity entity = this.getById(id);
        if (entity == null) {
            throw new IllegalArgumentException("入库单不存在");
        }
        return entity;
    }

    private KcgWarehouseEntity findOverseasWarehouse(String code) {
        QueryWrapper<KcgWarehouseEntity> qw = new QueryWrapper<>();
        qw.eq("whCode", code.trim());
        qw.eq("regionType", "overseas");
        qw.eq("enabledMark", 1);
        qw.last("LIMIT 1");
        return warehouseMapper.selectOne(qw);
    }

    private BigDecimal findPoUnitPrice(String purchaseId, String productId) {
        List<KcgPurchaseItemEntity> items = purchaseItemMapper.listByForeignId(purchaseId);
        if (items == null) {
            return null;
        }
        for (KcgPurchaseItemEntity item : items) {
            if (item != null && productId.equals(item.getProductId()) && item.getUnitPrice() != null) {
                return item.getUnitPrice();
            }
        }
        return null;
    }

    private String nextInboundNo() {
        String ym = new SimpleDateFormat("yyyyMM").format(new Date());
        String prefix = "RCV-US-" + ym + "-";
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

    private void touch(KcgOverseasInboundEntity entity) {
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

    private static String nzStr(String a, String b) {
        return StringUtil.isNotEmpty(a) ? a : b;
    }

    private static class AggLine {
        String productId;
        BigDecimal qty = BigDecimal.ZERO;
        String skuCode;
        String productName;
        String purchaseId;
        String batchNo;
    }

    @Override
    @DSTransactional
    public void delete(String id) {
        if (StringUtil.isEmpty(id)) {
            return;
        }
        lineMapper.delete(new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<KcgOverseasInboundLineEntity>()
                .eq(KcgOverseasInboundLineEntity::getInboundId, id));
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
