package com.kingcmaioa.service.impl;

import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.entity.KcgFirstMileEntity;
import com.kingcmaioa.entity.KcgFirstMileLineEntity;
import com.kingcmaioa.mapper.KcgFirstMileLineMapper;
import com.kingcmaioa.mapper.KcgFirstMileMapper;
import com.kingcmaioa.model.kcgfirstmile.KcgFirstMilePagination;
import com.kingcmaioa.service.KcgFirstMileService;
import com.kingcmaioa.service.KcgOverseasInboundService;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

@Slf4j
@Service
@RequiredArgsConstructor
public class KcgFirstMileServiceImpl extends SuperServiceImpl<KcgFirstMileMapper, KcgFirstMileEntity>
        implements KcgFirstMileService {

    private final KcgFirstMileLineMapper lineMapper;
    private final KcgOverseasInboundService overseasInboundService;

    @Override
    public List<KcgFirstMileEntity> getList(Object o) {
        KcgFirstMilePagination p = (KcgFirstMilePagination) o;
        QueryWrapper<KcgFirstMileEntity> qw = new QueryWrapper<>();
        if (StringUtil.isNotEmpty(p.getStatus())) qw.eq("status", p.getStatus().trim());
        if (StringUtil.isNotEmpty(p.getToWarehouseCode())) qw.eq("toWarehouseCode", p.getToWarehouseCode().trim());
        if (StringUtil.isNotEmpty(p.getKeyword())) {
            String kw = p.getKeyword().trim();
            qw.and(w -> w.like("shipNo", kw).or().like("blNo", kw).or().like("forwarder", kw));
        }
        qw.orderByDesc("f_creator_time");
        Page<KcgFirstMileEntity> page = new Page<>(p.getCurrentPage(), p.getPageSize());
        IPage<KcgFirstMileEntity> r = this.page(page, qw);
        return p.setData(r.getRecords(), r.getTotal());
    }

    @Override
    public Map<String, Long> kpi() {
        Map<String, Long> m = new LinkedHashMap<>();
        m.put("all", this.count());
        m.put("pending_pack", this.count(new QueryWrapper<KcgFirstMileEntity>().eq("status", "pending_pack")));
        m.put("pending_ship", this.count(new QueryWrapper<KcgFirstMileEntity>().eq("status", "pending_ship")));
        m.put("in_transit", this.count(new QueryWrapper<KcgFirstMileEntity>().eq("status", "in_transit")));
        m.put("arrived", this.count(new QueryWrapper<KcgFirstMileEntity>().eq("status", "arrived")));
        m.put("inbounded", this.count(new QueryWrapper<KcgFirstMileEntity>().eq("status", "inbounded")));
        return m;
    }

    @Override
    public Map<String, Object> detail(String id) {
        KcgFirstMileEntity h = this.getById(id);
        if (h == null) throw new IllegalArgumentException("头程单不存在");
        List<KcgFirstMileLineEntity> lines = lineMapper.selectList(
                new QueryWrapper<KcgFirstMileLineEntity>().eq("shipId", id).orderByAsc("f_sort_code"));
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("head", h);
        r.put("lines", lines);
        return r;
    }

    @Override
    @DSTransactional
    @SuppressWarnings("unchecked")
    public Map<String, Object> create(Map<String, Object> body) {
        KcgFirstMileEntity h = new KcgFirstMileEntity();
        h.setId(RandomUtil.uuId());
        h.setShipNo("FM-" + LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMM")) + "-"
                + String.valueOf(System.currentTimeMillis()).substring(9));
        applyHead(h, body);
        h.setStatus("pending_pack");
        h.setInboundStatus("none");
        h.setCreatorTime(new Date());
        h.setCreatorUserId(UserProvider.getLoginUserId());
        this.save(h);
        saveLines(h.getId(), h.getFromWarehouseCode(), body == null ? null : (List<Map<String, Object>>) body.get("lines"));
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("id", h.getId());
        r.put("shipNo", h.getShipNo());
        return r;
    }

    @Override
    @DSTransactional
    public void markPacked(String id) {
        transition(id, "pending_pack", "pending_ship");
    }

    @Override
    @DSTransactional
    public void markShip(String id) {
        KcgFirstMileEntity h = mustGet(id);
        if ("pending_pack".equals(h.getStatus())) transition(id, "pending_pack", "pending_ship");
        else transition(id, "pending_ship", "in_transit");
    }

    @Override
    @DSTransactional
    public void updateLogistics(String id, Map<String, Object> body) {
        KcgFirstMileEntity h = mustGet(id);
        applyHead(h, body);
        h.setLastModifyTime(new Date());
        h.setLastModifyUserId(UserProvider.getLoginUserId());
        this.updateById(h);
    }

    @Override
    @DSTransactional
    public void markArrive(String id) {
        transition(id, "in_transit", "arrived");
    }

    /**
     * 联调点：头程确认入库 → 自动生成国外仓 RCV 入库单（幂等）。
     * 1. 仅 arrived 可确认；已 inbounded 直接返回已有 RCV（重复点不重复建单）；
     * 2. 调 KcgOverseasInboundService.createFromFirstMile(shipId)，按 uk_oi_ship 幂等；
     * 3. 头程 inboundStatus=done, status=inbounded。
     */
    @Override
    @DSTransactional
    public Map<String, Object> confirmInbound(String id) {
        KcgFirstMileEntity h = mustGet(id);
        if ("inbounded".equals(h.getStatus()) || "done".equals(h.getInboundStatus())) {
            Map<String, Object> existed = overseasInboundService.createFromFirstMile(id);
            Map<String, Object> r = new LinkedHashMap<>(existed);
            r.put("shipId", id);
            r.put("shipNo", h.getShipNo());
            r.put("already", true);
            return r;
        }
        if (!"arrived".equals(h.getStatus()))
            throw new IllegalArgumentException("仅已到仓(arrived)可确认入库");
        List<KcgFirstMileLineEntity> lines = lineMapper.selectList(
                new QueryWrapper<KcgFirstMileLineEntity>().eq("shipId", id));
        if (lines.isEmpty()) throw new IllegalArgumentException("头程明细为空");
        Map<String, Object> rcv;
        try {
            rcv = overseasInboundService.createFromFirstMile(id);
        } catch (Exception e) {
            log.error("生成RCV入库单失败 shipId={}", id, e);
            throw new IllegalArgumentException("生成入库单失败：" + e.getMessage());
        }
        h.setInboundStatus("done");
        h.setStatus("inbounded");
        h.setLastModifyTime(new Date());
        h.setLastModifyUserId(UserProvider.getLoginUserId());
        this.updateById(h);
        Map<String, Object> r = new LinkedHashMap<>(rcv);
        r.put("shipId", id);
        r.put("shipNo", h.getShipNo());
        r.put("already", false);
        return r;
    }

    @Override
    @DSTransactional
    public void cancel(String id) {
        KcgFirstMileEntity h = mustGet(id);
        if ("inbounded".equals(h.getStatus())) throw new IllegalArgumentException("已入库不可作废");
        if (!"pending_pack".equals(h.getStatus()) && !"pending_ship".equals(h.getStatus()))
            throw new IllegalArgumentException("仅待装箱/待发运可作废");
        h.setStatus("cancelled");
        h.setLastModifyTime(new Date());
        this.updateById(h);
    }

    @Override
    public List<Map<String, String>> poOptions(String warehouseCodes) {
        return new ArrayList<>();
    }

    @Override
    public List<Map<String, Object>> productOptions(String warehouseCodes, String keyword) {
        return new ArrayList<>();
    }

    private KcgFirstMileEntity mustGet(String id) {
        KcgFirstMileEntity h = this.getById(id);
        if (h == null) throw new IllegalArgumentException("头程单不存在");
        return h;
    }

    private void transition(String id, String expect, String next) {
        KcgFirstMileEntity h = mustGet(id);
        if (!expect.equals(h.getStatus()))
            throw new IllegalArgumentException("状态必须为 " + expect + " 才可操作");
        h.setStatus(next);
        h.setLastModifyTime(new Date());
        this.updateById(h);
    }

    private void applyHead(KcgFirstMileEntity h, Map<String, Object> b) {
        if (b == null) return;
        if (b.get("fromWarehouseCode") != null) h.setFromWarehouseCode(String.valueOf(b.get("fromWarehouseCode")));
        if (b.get("toWarehouseCode") != null) h.setToWarehouseCode(String.valueOf(b.get("toWarehouseCode")));
        if (b.get("fromWarehouse") != null) h.setFromWarehouse(String.valueOf(b.get("fromWarehouse")));
        if (b.get("toWarehouse") != null) h.setToWarehouse(String.valueOf(b.get("toWarehouse")));
        if (b.get("shipMethod") != null) h.setShipMethod(String.valueOf(b.get("shipMethod")));
        if (b.get("forwarder") != null) h.setForwarder(String.valueOf(b.get("forwarder")));
        if (b.get("pol") != null) h.setPol(String.valueOf(b.get("pol")));
        if (b.get("pod") != null) h.setPod(String.valueOf(b.get("pod")));
        if (b.get("blNo") != null) h.setBlNo(String.valueOf(b.get("blNo")));
        if (b.get("boxCount") != null) {
            try { h.setBoxCount(Integer.parseInt(String.valueOf(b.get("boxCount")))); } catch (Exception ignored) {}
        }
        if (b.get("packingRemark") != null) h.setPackingRemark(String.valueOf(b.get("packingRemark")));
        if (b.get("logisticsRemark") != null) h.setLogisticsRemark(String.valueOf(b.get("logisticsRemark")));
    }

    private void saveLines(String shipId, String fromWh, List<Map<String, Object>> lines) {
        if (lines == null) return;
        long sort = 0;
        for (Map<String, Object> m : lines) {
            if (m == null || m.get("productId") == null) continue;
            KcgFirstMileLineEntity l = new KcgFirstMileLineEntity();
            l.setId(RandomUtil.uuId());
            l.setShipId(shipId);
            l.setProductId(String.valueOf(m.get("productId")));
            if (m.get("skuCode") != null) l.setSkuCode(String.valueOf(m.get("skuCode")));
            if (m.get("productName") != null) l.setProductName(String.valueOf(m.get("productName")));
            if (m.get("purchaseId") != null) l.setPurchaseId(String.valueOf(m.get("purchaseId")));
            if (m.get("purchaseNo") != null) l.setPurchaseNo(String.valueOf(m.get("purchaseNo")));
            l.setQty(toDec(m.get("qty")));
            l.setFromWarehouseCode(fromWh);
            l.setCreatorTime(new Date());
            l.setSortCode(++sort);
            lineMapper.insert(l);
        }
    }

    private static BigDecimal toDec(Object v) {
        if (v == null) return BigDecimal.ZERO;
        if (v instanceof BigDecimal) return (BigDecimal) v;
        if (v instanceof Number) return BigDecimal.valueOf(((Number) v).doubleValue());
        try { return new BigDecimal(String.valueOf(v)); } catch (Exception e) { return BigDecimal.ZERO; }
    }
}
