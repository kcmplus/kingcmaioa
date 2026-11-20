package com.kingcmaioa.service.impl;

import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.entity.*;
import com.kingcmaioa.mapper.*;
import com.kingcmaioa.model.kcgoverseasinbound.KcgOverseasInboundPagination;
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
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

@Slf4j
@Service
@RequiredArgsConstructor
public class KcgOverseasInboundServiceImpl extends SuperServiceImpl<KcgOverseasInboundMapper, KcgOverseasInboundEntity>
        implements KcgOverseasInboundService {

    private final KcgOverseasInboundLineMapper lineMapper;
    private final KcgOverseasStockService stockService;
    private final KcgOverseasStockMapper stockMapper;

    @Override
    public List<KcgOverseasInboundEntity> getList(Object o) {
        KcgOverseasInboundPagination p = (KcgOverseasInboundPagination) o;
        QueryWrapper<KcgOverseasInboundEntity> qw = new QueryWrapper<>();
        if (StringUtil.isNotEmpty(p.getWarehouseCode())) qw.eq("warehouseCode", p.getWarehouseCode().trim());
        if (StringUtil.isNotEmpty(p.getStatus())) qw.eq("status", p.getStatus().trim());
        if (StringUtil.isNotEmpty(p.getKeyword())) {
            String kw = p.getKeyword().trim();
            qw.and(w -> w.like("inboundNo", kw).or().like("shipNo", kw));
        }
        qw.orderByDesc("f_creator_time");
        Page<KcgOverseasInboundEntity> page = new Page<>(p.getCurrentPage(), p.getPageSize());
        IPage<KcgOverseasInboundEntity> r = this.page(page, qw);
        return p.setData(r.getRecords(), r.getTotal());
    }

    @Override
    public Map<String, Long> kpi() {
        Map<String, Long> m = new LinkedHashMap<>();
        m.put("all", this.count());
        m.put("pending_accept", this.count(new QueryWrapper<KcgOverseasInboundEntity>().eq("status", "pending_accept")));
        m.put("pending_alloc", this.count(new QueryWrapper<KcgOverseasInboundEntity>().eq("status", "pending_alloc")));
        m.put("inbounded", this.count(new QueryWrapper<KcgOverseasInboundEntity>().eq("status", "inbounded")));
        return m;
    }

    @Override
    public Map<String, Object> detail(String id) {
        KcgOverseasInboundEntity h = this.getById(id);
        if (h == null) throw new IllegalArgumentException("入库单不存在");
        List<KcgOverseasInboundLineEntity> lines = lineMapper.selectList(
                new QueryWrapper<KcgOverseasInboundLineEntity>().eq("inboundId", id).orderByAsc("f_sort_code"));
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("head", h);
        r.put("lines", lines);
        return r;
    }

    @Override
    @DSTransactional
    public Map<String, Object> createFromFirstMile(String shipId) {
        if (StringUtil.isEmpty(shipId)) throw new IllegalArgumentException("shipId不能为空");
        KcgOverseasInboundEntity ex = this.getOne(new QueryWrapper<KcgOverseasInboundEntity>().eq("shipId", shipId));
        if (ex != null) {
            Map<String, Object> r = new LinkedHashMap<>();
            r.put("id", ex.getId());
            r.put("inboundNo", ex.getInboundNo());
            return r;
        }
        KcgOverseasInboundEntity h = new KcgOverseasInboundEntity();
        h.setId(RandomUtil.uuId());
        h.setInboundNo("RCV-US-" + LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMM")) + "-"
                + String.valueOf(System.currentTimeMillis()).substring(9));
        h.setShipId(shipId);
        h.setStatus("pending_accept");
        h.setAllocStatus("pending");
        h.setCreatorTime(new Date());
        h.setCreatorUserId(UserProvider.getLoginUserId());
        this.save(h);
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("id", h.getId());
        r.put("inboundNo", h.getInboundNo());
        return r;
    }

    @Override
    @DSTransactional
    @SuppressWarnings("unchecked")
    public void saveAccept(String id, Map<String, Object> body) {
        KcgOverseasInboundEntity h = this.getById(id);
        if (h == null) throw new IllegalArgumentException("入库单不存在");
        if ("inbounded".equals(h.getStatus())) throw new IllegalArgumentException("已入库，不可修改");
        Object linesObj = body == null ? null : body.get("lines");
        if (linesObj instanceof List) {
            for (Object o : (List<Object>) linesObj) {
                if (!(o instanceof Map)) continue;
                Map<String, Object> m = (Map<String, Object>) o;
                Object lid = m.get("id");
                if (lid == null) continue;
                KcgOverseasInboundLineEntity line = lineMapper.selectById(String.valueOf(lid));
                if (line == null || !id.equals(line.getInboundId())) continue;
                line.setActualQty(toDec(m.get("actualQty")));
                line.setUnitGrossWeight(toDec(m.get("unitGrossWeight")));
                line.setBatchNo(m.get("batchNo") == null ? null : String.valueOf(m.get("batchNo")));
                if (m.get("acceptStatus") != null) line.setAcceptStatus(String.valueOf(m.get("acceptStatus")));
                if (m.get("originUnitPriceCny") != null) line.setOriginUnitPriceCny(toDec(m.get("originUnitPriceCny")));
                lineMapper.updateById(line);
            }
        }
        if (body != null && body.get("firstLegFeeUsd") != null) h.setFirstLegFeeUsd(toDec(body.get("firstLegFeeUsd")));
        if (body != null && body.get("exchangeRate") != null) h.setExchangeRate(toDec(body.get("exchangeRate")));
        if (body != null && body.get("boxCount") != null) {
            try { h.setBoxCount(Integer.parseInt(String.valueOf(body.get("boxCount")))); } catch (Exception ignored) {}
        }
        h.setLastModifyTime(new Date());
        h.setLastModifyUserId(UserProvider.getLoginUserId());
        this.updateById(h);
    }

    @Override
    @DSTransactional
    public void submitAccept(String id) {
        KcgOverseasInboundEntity h = this.getById(id);
        if (h == null) throw new IllegalArgumentException("入库单不存在");
        List<KcgOverseasInboundLineEntity> lines = lineMapper.selectList(
                new QueryWrapper<KcgOverseasInboundLineEntity>().eq("inboundId", id));
        if (lines.isEmpty()) throw new IllegalArgumentException("明细为空");
        BigDecimal total = BigDecimal.ZERO;
        for (KcgOverseasInboundLineEntity l : lines) {
            if (l.getActualQty() == null || l.getActualQty().compareTo(BigDecimal.ZERO) <= 0)
                throw new IllegalArgumentException("实收数量必须大于0");
            total = total.add(l.getActualQty());
        }
        h.setActualQtyTotal(total);
        h.setStatus("pending_alloc");
        h.setLastModifyTime(new Date());
        this.updateById(h);
    }

    @Override
    public List<Map<String, Object>> previewAlloc(String id) {
        KcgOverseasInboundEntity h = this.getById(id);
        if (h == null) throw new IllegalArgumentException("入库单不存在");
        List<KcgOverseasInboundLineEntity> lines = lineMapper.selectList(
                new QueryWrapper<KcgOverseasInboundLineEntity>().eq("inboundId", id));
        BigDecimal fee = h.getFirstLegFeeUsd() == null ? BigDecimal.ZERO : h.getFirstLegFeeUsd();
        BigDecimal rate = h.getExchangeRate() == null || h.getExchangeRate().compareTo(BigDecimal.ZERO) == 0
                ? new BigDecimal("7.1") : h.getExchangeRate();
        BigDecimal totalW = BigDecimal.ZERO;
        Map<String, BigDecimal> wMap = new LinkedHashMap<>();
        for (KcgOverseasInboundLineEntity l : lines) {
            BigDecimal w = (l.getUnitGrossWeight() == null ? BigDecimal.ZERO : l.getUnitGrossWeight())
                    .multiply(l.getActualQty() == null ? BigDecimal.ZERO : l.getActualQty());
            wMap.put(l.getId(), w);
            totalW = totalW.add(w);
        }
        List<Map<String, Object>> out = new ArrayList<>();
        BigDecimal acc = BigDecimal.ZERO;
        for (int i = 0; i < lines.size(); i++) {
            KcgOverseasInboundLineEntity l = lines.get(i);
            BigDecimal w = wMap.get(l.getId());
            BigDecimal ratio = totalW.compareTo(BigDecimal.ZERO) == 0 ? BigDecimal.ZERO :
                    w.divide(totalW, 6, RoundingMode.HALF_UP);
            BigDecimal alloc = (i == lines.size() - 1) ? fee.subtract(acc) :
                    fee.multiply(ratio).setScale(4, RoundingMode.HALF_UP);
            acc = acc.add(alloc);
            BigDecimal cny = l.getOriginUnitPriceCny() == null ? BigDecimal.ZERO : l.getOriginUnitPriceCny();
            BigDecimal originUsd = cny.divide(rate, 6, RoundingMode.HALF_UP);
            BigDecimal qty = l.getActualQty();
            BigDecimal unitFirst = qty.compareTo(BigDecimal.ZERO) == 0 ? BigDecimal.ZERO :
                    alloc.divide(qty, 6, RoundingMode.HALF_UP);
            Map<String, Object> m = new LinkedHashMap<>();
            m.put("lineId", l.getId());
            m.put("productId", l.getProductId());
            m.put("chargeableWeight", w);
            m.put("weightRatio", ratio);
            m.put("allocAmountUsd", alloc);
            m.put("originUnitPriceUsd", originUsd);
            m.put("firstMileUnitUsd", unitFirst);
            m.put("landedUnitUsd", originUsd.add(unitFirst));
            out.add(m);
        }
        return out;
    }

    @Override
    @DSTransactional
    public void confirmAlloc(String id) {
        KcgOverseasInboundEntity h = this.getById(id);
        if (h == null) throw new IllegalArgumentException("入库单不存在");
        if ("inbounded".equals(h.getStatus())) return;
        List<Map<String, Object>> preview = previewAlloc(id);
        for (Map<String, Object> m : preview) {
            KcgOverseasInboundLineEntity l = lineMapper.selectById(String.valueOf(m.get("lineId")));
            if (l == null) continue;
            l.setChargeableWeight((BigDecimal) m.get("chargeableWeight"));
            l.setWeightRatio((BigDecimal) m.get("weightRatio"));
            l.setAllocAmountUsd((BigDecimal) m.get("allocAmountUsd"));
            l.setOriginUnitPriceUsd((BigDecimal) m.get("originUnitPriceUsd"));
            l.setFirstMileUnitUsd((BigDecimal) m.get("firstMileUnitUsd"));
            l.setLandedUnitUsd((BigDecimal) m.get("landedUnitUsd"));
            lineMapper.updateById(l);
        }
        List<KcgOverseasInboundLineEntity> lines = lineMapper.selectList(
                new QueryWrapper<KcgOverseasInboundLineEntity>().eq("inboundId", id));
        List<Map<String, Object>> stockLines = new ArrayList<>();
        for (KcgOverseasInboundLineEntity l : lines) {
            Map<String, Object> s = new HashMap<>();
            s.put("productId", l.getProductId());
            s.put("qty", l.getActualQty());
            stockLines.add(s);
        }
        stockService.receiveFromFirstMile(h.getWarehouseCode(), h.getWarehouseName(), h.getShipId(),
                h.getShipNo() == null ? h.getInboundNo() : h.getShipNo(), stockLines);
        for (KcgOverseasInboundLineEntity l : lines) {
            KcgOverseasStockEntity st = stockMapper.findByWarehouseAndProduct(h.getWarehouseCode(), l.getProductId());
            if (st != null) {
                st.setOriginUnitPrice(l.getOriginUnitPriceCny());
                st.setAllocatedUnitCost(l.getFirstMileUnitUsd());
                st.setLandedUnitCost(l.getLandedUnitUsd());
                st.setCostStatus("locked");
                stockMapper.updateById(st);
            }
        }
        h.setAllocStatus("done");
        h.setStatus("inbounded");
        h.setLastModifyTime(new Date());
        this.updateById(h);
    }

    @Override
    public List<Map<String, String>> arrivedShipOptions() {
        return new ArrayList<>();
    }

    private static BigDecimal toDec(Object v) {
        if (v == null) return BigDecimal.ZERO;
        if (v instanceof BigDecimal) return (BigDecimal) v;
        if (v instanceof Number) return BigDecimal.valueOf(((Number) v).doubleValue());
        try { return new BigDecimal(String.valueOf(v)); } catch (Exception e) { return BigDecimal.ZERO; }
    }
}
