package com.kingcmaioa.service.impl;

import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.entity.KcgDomesticStockEntity;
import com.kingcmaioa.entity.KcgFirstMileAttachEntity;
import com.kingcmaioa.entity.KcgFirstMileEntity;
import com.kingcmaioa.entity.KcgFirstMileLineEntity;
import com.kingcmaioa.entity.KcgPurchaseEntity;
import com.kingcmaioa.entity.KcgPurchaseItemEntity;
import com.kingcmaioa.entity.KcgWarehouseEntity;
import com.kingcmaioa.mapper.KcgDomesticStockLogMapper;
import com.kingcmaioa.mapper.KcgDomesticStockMapper;
import com.kingcmaioa.mapper.KcgFirstMileAttachMapper;
import com.kingcmaioa.mapper.KcgFirstMileLineMapper;
import com.kingcmaioa.mapper.KcgFirstMileMapper;
import com.kingcmaioa.mapper.KcgPurchaseItemMapper;
import com.kingcmaioa.mapper.KcgPurchaseMapper;
import com.kingcmaioa.mapper.KcgWarehouseMapper;
import com.kingcmaioa.model.kcgfirstmile.KcgFirstMileCreateForm;
import com.kingcmaioa.model.kcgfirstmile.KcgFirstMilePagination;
import com.kingcmaioa.service.KcgDomesticStockService;
import com.kingcmaioa.service.KcgFirstMileService;
import com.kingcmaioa.service.KcgOverseasInboundService;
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
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 头程运输单
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class KcgFirstMileServiceImpl extends SuperServiceImpl<KcgFirstMileMapper, KcgFirstMileEntity>
        implements KcgFirstMileService {

    private final KcgFirstMileLineMapper lineMapper;
    private final KcgFirstMileAttachMapper attachMapper;
    private final KcgWarehouseMapper warehouseMapper;
    private final KcgPurchaseMapper purchaseMapper;
    private final KcgPurchaseItemMapper purchaseItemMapper;
    private final KcgDomesticStockMapper domesticStockMapper;
    private final KcgDomesticStockLogMapper domesticStockLogMapper;
    private final KcgDomesticStockService domesticStockService;
    private final KcgOverseasInboundService overseasInboundService;

    @Override
    public List<KcgFirstMileEntity> getList(KcgFirstMilePagination pagination) {
        QueryWrapper<KcgFirstMileEntity> qw = buildQuery(pagination);
        qw.orderByDesc("f_creator_time");
        Page<KcgFirstMileEntity> page = new Page<>(pagination.getCurrentPage(), pagination.getPageSize());
        IPage<KcgFirstMileEntity> result = this.page(page, qw);
        return pagination.setData(result.getRecords(), result.getTotal());
    }

    private QueryWrapper<KcgFirstMileEntity> buildQuery(KcgFirstMilePagination pagination) {
        QueryWrapper<KcgFirstMileEntity> qw = new QueryWrapper<>();
        if (StringUtil.isNotEmpty(pagination.getKeyword())) {
            String kw = pagination.getKeyword().trim();
            qw.and(w -> w.like("shipNo", kw).or().like("poSummary", kw).or().like("blNo", kw));
        }
        if (StringUtil.isNotEmpty(pagination.getStatus())) {
            String st = pagination.getStatus().trim();
            if ("arrived".equals(st)) {
                qw.in("status", "arrived", "inbounded");
            } else {
                qw.eq("status", st);
            }
        }
        if (StringUtil.isNotEmpty(pagination.getToWarehouseCode())) {
            qw.eq("toWarehouseCode", pagination.getToWarehouseCode().trim());
        }
        if (StringUtil.isNotEmpty(pagination.getFromWarehouseCode())) {
            qw.eq("fromWarehouseCode", pagination.getFromWarehouseCode().trim());
        }
        if (StringUtil.isNotEmpty(pagination.getShipMethod())) {
            qw.eq("shipMethod", pagination.getShipMethod().trim());
        }
        return qw;
    }

    @Override
    public Map<String, Object> kpi() {
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("all", countByStatus(null));
        result.put("pending_pack", countByStatus("pending_pack"));
        result.put("pending_ship", countByStatus("pending_ship"));
        result.put("in_transit", countByStatus("in_transit"));
        long arrived = countByStatus("arrived") + countByStatus("inbounded");
        result.put("arrived", arrived);
        return result;
    }

    private long countByStatus(String status) {
        QueryWrapper<KcgFirstMileEntity> qw = new QueryWrapper<>();
        if (StringUtil.isNotEmpty(status)) {
            qw.eq("status", status);
        } else {
            qw.ne("status", "cancelled");
        }
        return this.count(qw);
    }

    @Override
    public KcgFirstMileEntity getDetail(String id) {
        if (StringUtil.isEmpty(id)) {
            throw new IllegalArgumentException("头程单ID不能为空");
        }
        KcgFirstMileEntity entity = this.getById(id);
        if (entity == null) {
            throw new IllegalArgumentException("头程单不存在");
        }
        entity.setTableItem(lineMapper.listByShipId(id));
        entity.setTableAttach(attachMapper.listByForeignId(id));
        return entity;
    }

    @Override
    @DSTransactional
    public Map<String, Object> create(KcgFirstMileCreateForm form) {
        if (form == null) {
            throw new IllegalArgumentException("请求体不能为空");
        }
        if (StringUtil.isEmpty(form.getFromWarehouseCode()) || StringUtil.isEmpty(form.getToWarehouseCode())) {
            throw new IllegalArgumentException("请选择发货国内仓与目的国外仓");
        }
        if (StringUtil.isEmpty(form.getShipMethod())) {
            throw new IllegalArgumentException("请选择运输方式");
        }
        if (form.getLines() == null || form.getLines().isEmpty()) {
            throw new IllegalArgumentException("请至少添加一行商品");
        }

        List<KcgWarehouseEntity> fromWhs = resolveDomesticWarehouses(form.getFromWarehouseCode());
        if (fromWhs.isEmpty()) {
            throw new IllegalArgumentException("发货仓无效或不是国内仓：" + form.getFromWarehouseCode());
        }
        Map<String, KcgWarehouseEntity> fromWhMap = new LinkedHashMap<>();
        for (KcgWarehouseEntity wh : fromWhs) {
            fromWhMap.put(wh.getWhCode(), wh);
        }
        KcgWarehouseEntity toWh = findWarehouseByCode(form.getToWarehouseCode(), "overseas");
        if (toWh == null) {
            throw new IllegalArgumentException("目的仓无效或不是国外仓：" + form.getToWarehouseCode());
        }

        // 按仓+商品汇总锁定数量（多采购单同商品合并锁）
        Map<String, BigDecimal> lockByWhProduct = new LinkedHashMap<>();
        List<KcgFirstMileCreateForm.Line> validLines = new ArrayList<>();
        String defaultFromCode = fromWhs.get(0).getWhCode();
        for (KcgFirstMileCreateForm.Line line : form.getLines()) {
            if (line == null || StringUtil.isEmpty(line.getProductId())) {
                continue;
            }
            BigDecimal qty = line.getQty() != null ? line.getQty() : BigDecimal.ZERO;
            if (qty.compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException("商品数量必须大于0：" + nzStr(line.getProductName(), line.getProductId()));
            }
            if (!isWholeQty(qty)) {
                throw new IllegalArgumentException("发货数量必须为整数件：" + nzStr(line.getProductName(), line.getProductId()));
            }
            String lineWh = StringUtil.isNotEmpty(line.getFromWarehouseCode())
                    ? line.getFromWarehouseCode().trim() : defaultFromCode;
            if (!fromWhMap.containsKey(lineWh)) {
                throw new IllegalArgumentException("明细发货仓不在所选国内仓范围内：" + lineWh);
            }
            line.setFromWarehouseCode(lineWh);
            validLines.add(line);
            lockByWhProduct.merge(lineWh + "\0" + line.getProductId(), qty, BigDecimal::add);
        }
        if (validLines.isEmpty()) {
            throw new IllegalArgumentException("请至少添加一行有效商品");
        }

        Date now = new Date();
        String userId = UserProvider.getLoginUserId();
        String id = RandomUtil.uuId();
        String shipNo = nextShipNo();

        Set<String> poNos = new LinkedHashSet<>();
        Set<String> usedFromCodes = new LinkedHashSet<>();
        for (KcgFirstMileCreateForm.Line line : validLines) {
            if (StringUtil.isNotEmpty(line.getPurchaseNo())) {
                poNos.add(line.getPurchaseNo().trim());
            }
            if (StringUtil.isNotEmpty(line.getFromWarehouseCode())) {
                usedFromCodes.add(line.getFromWarehouseCode().trim());
            }
        }
        if (usedFromCodes.isEmpty()) {
            usedFromCodes.addAll(fromWhMap.keySet());
        }

        KcgFirstMileEntity entity = new KcgFirstMileEntity();
        entity.setId(id);
        entity.setShipNo(shipNo);
        entity.setFromWarehouseCode(String.join(",", usedFromCodes));
        entity.setFromWarehouse(usedFromCodes.stream()
                .map(c -> fromWhMap.get(c).getWhName())
                .collect(Collectors.joining(",")));
        entity.setToWarehouseCode(toWh.getWhCode());
        entity.setToWarehouse(toWh.getWhName());
        entity.setShipMethod(form.getShipMethod().trim());
        entity.setForwarder(form.getForwarder());
        entity.setBlNo(form.getBlNo());
        entity.setPol(form.getPol());
        entity.setPod(form.getPod());
        entity.setEta(parseDate(form.getEta()));
        entity.setEtd(parseDate(form.getEtd()));
        entity.setBoxCount(form.getBoxCount());
        entity.setGrossWeight(form.getGrossWeight());
        entity.setFirstLegFee(form.getFirstLegFee());
        entity.setEstFee(form.getFirstLegFee());
        entity.setPackingRemark(form.getPackingRemark());
        entity.setLogisticsRemark(form.getLogisticsRemark());
        entity.setStatus("pending_pack");
        entity.setInboundStatus("none");
        entity.setPoSummary(String.join("/", poNos));
        entity.setCreatorTime(now);
        entity.setCreatorUserId(userId);
        entity.setLastModifyTime(now);
        entity.setLastModifyUserId(userId);
        this.save(entity);

        long sort = 1;
        for (KcgFirstMileCreateForm.Line line : validLines) {
            KcgFirstMileLineEntity row = new KcgFirstMileLineEntity();
            row.setId(RandomUtil.uuId());
            row.setShipId(id);
            row.setProductId(line.getProductId());
            row.setSkuCode(line.getSkuCode());
            row.setProductName(line.getProductName());
            row.setPurchaseId(StringUtil.isNotEmpty(line.getPurchaseId()) ? line.getPurchaseId() : "");
            row.setPurchaseNo(line.getPurchaseNo());
            row.setQty(line.getQty());
            row.setFromWarehouseCode(line.getFromWarehouseCode());
            row.setCreatorTime(now);
            row.setSortCode(sort++);
            lineMapper.insert(row);
        }

        if (form.getAttaches() != null) {
            long aSort = 1;
            for (KcgFirstMileCreateForm.Attach a : form.getAttaches()) {
                if (a == null || StringUtil.isEmpty(a.getFileUrl())) {
                    continue;
                }
                KcgFirstMileAttachEntity att = new KcgFirstMileAttachEntity();
                att.setId(RandomUtil.uuId());
                att.setForeignId(id);
                att.setFileName(a.getFileName());
                att.setFileType(a.getFileType());
                att.setFileUrl(a.getFileUrl());
                att.setUploader(a.getUploader());
                att.setUploadTime(a.getUploadTime() != null ? a.getUploadTime() : now);
                att.setSortCode(aSort++);
                attachMapper.insert(att);
            }
        }

        // 锁定库存（按仓+商品汇总）
        for (Map.Entry<String, BigDecimal> e : lockByWhProduct.entrySet()) {
            String[] parts = e.getKey().split("\0", 2);
            domesticStockService.lockForOutbound(
                    parts[0], parts[1], e.getValue(),
                    id, shipNo, "头程创建锁定 " + shipNo);
        }

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("id", id);
        result.put("shipNo", shipNo);
        return result;
    }

    @Override
    @DSTransactional
    public void markPacked(String id, Map<String, Object> body) {
        KcgFirstMileEntity entity = requireStatus(id, "pending_pack");
        applyLogisticsBody(entity, body);
        entity.setStatus("pending_ship");
        touch(entity);
        this.updateById(entity);
    }

    @Override
    @DSTransactional
    public void markShip(String id, Map<String, Object> body) {
        KcgFirstMileEntity entity = requireStatus(id, "pending_ship");
        applyLogisticsBody(entity, body);
        List<KcgFirstMileLineEntity> lines = lineMapper.listByShipId(id);
        Map<String, BigDecimal> byWhProduct = aggregateByWarehouseProduct(lines, entity.getFromWarehouseCode());
        for (Map.Entry<String, BigDecimal> e : byWhProduct.entrySet()) {
            String[] parts = e.getKey().split("\0", 2);
            domesticStockService.confirmOutbound(
                    parts[0], parts[1], e.getValue(),
                    id, entity.getShipNo(), "头程发运出库 " + entity.getShipNo());
        }

        // 回写关联采购单头程信息
        Set<String> poIds = lines.stream()
                .map(KcgFirstMileLineEntity::getPurchaseId)
                .filter(StringUtil::isNotEmpty)
                .collect(Collectors.toCollection(HashSet::new));
        for (String poId : poIds) {
            KcgPurchaseEntity po = purchaseMapper.selectById(poId);
            if (po == null) {
                continue;
            }
            po.setFirstLegNo(entity.getShipNo());
            if (StringUtil.isNotEmpty(entity.getShipMethod())) {
                po.setShipMethod(entity.getShipMethod());
            }
            if (entity.getFirstLegFee() != null) {
                po.setFirstLegFee(entity.getFirstLegFee());
            }
            if (StringUtil.isNotEmpty(entity.getBlNo())) {
                po.setBlNo(entity.getBlNo());
            }
            if (StringUtil.isNotEmpty(entity.getToWarehouse())) {
                po.setOverseasWarehouseId(entity.getToWarehouseCode());
            }
            purchaseMapper.updateById(po);
        }

        entity.setStatus("in_transit");
        touch(entity);
        this.updateById(entity);
    }

    @Override
    @DSTransactional
    public void updateLogistics(String id, Map<String, Object> body) {
        KcgFirstMileEntity entity = this.getById(id);
        if (entity == null) {
            throw new IllegalArgumentException("头程单不存在");
        }
        String st = entity.getStatus();
        if ("cancelled".equals(st) || "inbounded".equals(st)) {
            throw new IllegalArgumentException("当前状态不可修改物流信息：" + st);
        }
        if (body == null || body.isEmpty()) {
            throw new IllegalArgumentException("请填写物流信息");
        }
        applyLogisticsBody(entity, body);
        touch(entity);
        this.updateById(entity);
    }

    @Override
    @DSTransactional
    public void markArrive(String id) {
        KcgFirstMileEntity entity = requireStatus(id, "in_transit");
        entity.setStatus("arrived");
        entity.setInboundStatus("pending");
        touch(entity);
        this.updateById(entity);
    }

    @Override
    @DSTransactional
    public Map<String, Object> confirmInbound(String id) {
        // 不再直接加库存：生成国外入库单，确认分摊后才入库
        return overseasInboundService.createFromFirstMile(id);
    }

    @Override
    @DSTransactional
    public void cancel(String id) {
        KcgFirstMileEntity entity = this.getById(id);
        if (entity == null) {
            throw new IllegalArgumentException("头程单不存在");
        }
        String st = entity.getStatus();
        if (!"pending_pack".equals(st) && !"pending_ship".equals(st)) {
            throw new IllegalArgumentException("仅待装箱/待发运可作废，当前：" + st);
        }
        List<KcgFirstMileLineEntity> lines = lineMapper.listByShipId(id);
        Map<String, BigDecimal> byWhProduct = aggregateByWarehouseProduct(lines, entity.getFromWarehouseCode());
        for (Map.Entry<String, BigDecimal> e : byWhProduct.entrySet()) {
            String[] parts = e.getKey().split("\0", 2);
            domesticStockService.unlockForOutbound(
                    parts[0], parts[1], e.getValue(),
                    id, entity.getShipNo(), "头程作废解锁 " + entity.getShipNo());
        }
        entity.setStatus("cancelled");
        touch(entity);
        this.updateById(entity);
    }

    @Override
    public List<Map<String, Object>> poOptions(String warehouseCodes) {
        List<KcgWarehouseEntity> warehouses = resolveDomesticWarehouses(warehouseCodes);
        if (warehouses.isEmpty()) {
            throw new IllegalArgumentException("请先选择发货国内仓");
        }
        Map<String, Map<String, Object>> poMap = new LinkedHashMap<>();
        for (KcgWarehouseEntity wh : warehouses) {
            String warehouseCode = wh.getWhCode();
            List<String> poIds = domesticStockLogMapper.findReceiveBizIdsByWarehouse(warehouseCode);
            if (poIds == null || poIds.isEmpty()) {
                continue;
            }
            for (String poId : poIds) {
                if (StringUtil.isEmpty(poId)) {
                    continue;
                }
                KcgPurchaseEntity po = purchaseMapper.selectById(poId);
                if (po == null) {
                    continue;
                }
                // 仅已收货/完成类可发
                String ps = po.getPoStatus();
                if (!"done".equals(ps) && !"domesticArrived".equals(ps) && !"toReceive".equals(ps)
                        && !"partial".equals(ps) && !"firstLeg".equals(ps)) {
                    continue;
                }
                @SuppressWarnings("unchecked")
                List<Map<String, Object>> itemRows = (List<Map<String, Object>>) poMap
                        .computeIfAbsent(poId, k -> {
                            Map<String, Object> row = new LinkedHashMap<>();
                            row.put("id", po.getId());
                            row.put("poNo", po.getPoNo());
                            row.put("supplierName", po.getSupplierName());
                            row.put("poStatus", po.getPoStatus());
                            row.put("items", new ArrayList<Map<String, Object>>());
                            return row;
                        }).get("items");
                Set<String> existKeys = new HashSet<>();
                for (Map<String, Object> ir : itemRows) {
                    existKeys.add(String.valueOf(ir.get("productId")) + "\0" + String.valueOf(ir.get("warehouseCode")));
                }
                List<KcgPurchaseItemEntity> items = purchaseItemMapper.listByForeignId(poId);
                for (KcgPurchaseItemEntity item : items) {
                    if (item == null || StringUtil.isEmpty(item.getProductId())) {
                        continue;
                    }
                    String itemKey = item.getProductId() + "\0" + warehouseCode;
                    if (existKeys.contains(itemKey)) {
                        continue;
                    }
                    BigDecimal received = item.getReceivedQty() != null ? item.getReceivedQty()
                            : (item.getQty() != null ? item.getQty() : BigDecimal.ZERO);
                    if (received.compareTo(BigDecimal.ZERO) <= 0) {
                        received = item.getQty() != null ? item.getQty() : BigDecimal.ZERO;
                    }
                    BigDecimal shipped = nz(lineMapper.sumShippedQtyByPoProduct(poId, item.getProductId()));
                    BigDecimal remainPo = floorQty(received.subtract(shipped));
                    if (remainPo.compareTo(BigDecimal.ZERO) <= 0) {
                        continue;
                    }
                    KcgDomesticStockEntity stock = domesticStockMapper.findByWarehouseAndProduct(
                            warehouseCode, item.getProductId());
                    BigDecimal available = floorQty(stock != null ? nz(stock.getAvailableQty()) : BigDecimal.ZERO);
                    BigDecimal maxQty = remainPo.min(available);
                    // 不足 1 件视为无库存，不展示小数残留（如 0.5）
                    if (maxQty.compareTo(BigDecimal.ONE) < 0) {
                        continue;
                    }
                    Map<String, Object> ir = new LinkedHashMap<>();
                    ir.put("productId", item.getProductId());
                    ir.put("skuCode", item.getSkuCode());
                    ir.put("productName", item.getProductName());
                    ir.put("qty", item.getQty());
                    ir.put("receivedQty", received);
                    ir.put("shippedQty", shipped);
                    ir.put("remainQty", remainPo);
                    ir.put("availableQty", available);
                    ir.put("maxQty", maxQty);
                    ir.put("warehouseCode", warehouseCode);
                    ir.put("warehouseName", wh.getWhName());
                    itemRows.add(ir);
                    existKeys.add(itemKey);
                }
            }
        }
        List<Map<String, Object>> result = new ArrayList<>();
        for (Map<String, Object> row : poMap.values()) {
            @SuppressWarnings("unchecked")
            List<Map<String, Object>> items = (List<Map<String, Object>>) row.get("items");
            if (items != null && !items.isEmpty()) {
                result.add(row);
            }
        }
        return result;
    }

    @Override
    public List<Map<String, Object>> productOptions(String warehouseCodes, String keyword) {
        List<KcgWarehouseEntity> warehouses = resolveDomesticWarehouses(warehouseCodes);
        if (warehouses.isEmpty()) {
            throw new IllegalArgumentException("请先选择发货国内仓");
        }
        List<String> codes = warehouses.stream().map(KcgWarehouseEntity::getWhCode).collect(Collectors.toList());
        Map<String, String> nameMap = warehouses.stream()
                .collect(Collectors.toMap(KcgWarehouseEntity::getWhCode, KcgWarehouseEntity::getWhName, (a, b) -> a));
        QueryWrapper<KcgDomesticStockEntity> qw = new QueryWrapper<>();
        qw.in("warehouseCode", codes);
        qw.ge("availableQty", 1);
        if (StringUtil.isNotEmpty(keyword)) {
            String kw = keyword.trim();
            qw.and(w -> w.like("skuCode", kw).or().like("productName", kw).or().like("barcode", kw));
        }
        qw.orderByDesc("availableQty");
        qw.last("LIMIT 200");
        List<KcgDomesticStockEntity> list = domesticStockMapper.selectList(qw);
        List<Map<String, Object>> result = new ArrayList<>();
        if (list == null) {
            return result;
        }
        for (KcgDomesticStockEntity s : list) {
            BigDecimal maxQty = floorQty(nz(s.getAvailableQty()));
            if (maxQty.compareTo(BigDecimal.ONE) < 0) {
                continue;
            }
            Map<String, Object> row = new LinkedHashMap<>();
            row.put("productId", s.getProductId());
            row.put("skuCode", s.getSkuCode());
            row.put("productName", s.getProductName());
            row.put("availableQty", maxQty);
            row.put("lockQty", s.getLockQty());
            row.put("maxQty", maxQty);
            row.put("warehouseCode", s.getWarehouseCode());
            row.put("warehouseName", nameMap.getOrDefault(s.getWarehouseCode(), s.getWarehouseName()));
            result.add(row);
        }
        return result;
    }

    private KcgFirstMileEntity requireStatus(String id, String expect) {
        KcgFirstMileEntity entity = this.getById(id);
        if (entity == null) {
            throw new IllegalArgumentException("头程单不存在");
        }
        if (!expect.equals(entity.getStatus())) {
            throw new IllegalArgumentException("状态不允许，期望 " + expect + "，当前 " + entity.getStatus());
        }
        return entity;
    }

    /** 解析国内仓：空/all=全部启用国内仓；否则按逗号分隔编码（兼容传仓名） */
    private List<KcgWarehouseEntity> resolveDomesticWarehouses(String warehouseCodes) {
        QueryWrapper<KcgWarehouseEntity> qw = new QueryWrapper<>();
        qw.eq("regionType", "domestic");
        qw.and(w -> w.eq("enabledMark", 1).or().isNull("enabledMark"));
        if (StringUtil.isNotEmpty(warehouseCodes) && !"all".equalsIgnoreCase(warehouseCodes.trim())) {
            List<String> tokens = Arrays.stream(warehouseCodes.split(","))
                    .map(String::trim)
                    .filter(StringUtil::isNotEmpty)
                    .distinct()
                    .collect(Collectors.toList());
            if (tokens.isEmpty()) {
                return new ArrayList<>();
            }
            qw.and(w -> w.in("whCode", tokens).or().in("whName", tokens));
        }
        qw.orderByAsc("whCode");
        List<KcgWarehouseEntity> list = warehouseMapper.selectList(qw);
        return list != null ? list : new ArrayList<>();
    }

    private static Map<String, BigDecimal> aggregateByWarehouseProduct(List<KcgFirstMileLineEntity> lines,
                                                                        String fallbackWarehouseCode) {
        Map<String, BigDecimal> map = new LinkedHashMap<>();
        if (lines == null) {
            return map;
        }
        String fallback = "";
        if (StringUtil.isNotEmpty(fallbackWarehouseCode)) {
            fallback = fallbackWarehouseCode.split(",")[0].trim();
        }
        for (KcgFirstMileLineEntity line : lines) {
            if (line == null || StringUtil.isEmpty(line.getProductId())) {
                continue;
            }
            String wh = StringUtil.isNotEmpty(line.getFromWarehouseCode())
                    ? line.getFromWarehouseCode().trim() : fallback;
            if (StringUtil.isEmpty(wh)) {
                continue;
            }
            map.merge(wh + "\0" + line.getProductId(), nz(line.getQty()), BigDecimal::add);
        }
        return map;
    }

    private KcgWarehouseEntity findWarehouseByCode(String code, String regionType) {
        if (StringUtil.isEmpty(code)) {
            return null;
        }
        QueryWrapper<KcgWarehouseEntity> qw = new QueryWrapper<>();
        qw.eq("whCode", code.trim());
        if (StringUtil.isNotEmpty(regionType)) {
            qw.eq("regionType", regionType);
        }
        qw.last("LIMIT 1");
        return warehouseMapper.selectOne(qw);
    }

    private String nextShipNo() {
        String ym = new SimpleDateFormat("yyyyMM").format(new Date());
        String prefix = "FM-" + ym + "-";
        String max = this.baseMapper.findMaxShipNoByPrefix(prefix);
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

    private static Map<String, BigDecimal> aggregateByProduct(List<KcgFirstMileLineEntity> lines) {
        Map<String, BigDecimal> map = new LinkedHashMap<>();
        if (lines == null) {
            return map;
        }
        for (KcgFirstMileLineEntity line : lines) {
            if (line == null || StringUtil.isEmpty(line.getProductId())) {
                continue;
            }
            map.merge(line.getProductId(), nz(line.getQty()), BigDecimal::add);
        }
        return map;
    }

    private void touch(KcgFirstMileEntity entity) {
        entity.setLastModifyTime(new Date());
        entity.setLastModifyUserId(UserProvider.getLoginUserId());
    }

    private static BigDecimal nz(BigDecimal v) {
        return v == null ? BigDecimal.ZERO : v;
    }

    /** 件数向下取整；不足 1 记为 0，避免半件残留可发 */
    private static BigDecimal floorQty(BigDecimal v) {
        if (v == null || v.compareTo(BigDecimal.ZERO) <= 0) {
            return BigDecimal.ZERO;
        }
        return v.setScale(0, RoundingMode.DOWN);
    }

    private static boolean isWholeQty(BigDecimal v) {
        if (v == null) {
            return false;
        }
        return v.stripTrailingZeros().scale() <= 0;
    }

    private static String nzStr(String a, String b) {
        return StringUtil.isNotEmpty(a) ? a : b;
    }

    private static BigDecimal toDecimal(Object v) {
        if (v == null) {
            return null;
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
            return null;
        }
    }

    private static Integer toInt(Object v) {
        if (v == null) {
            return null;
        }
        if (v instanceof Number) {
            return ((Number) v).intValue();
        }
        try {
            return Integer.parseInt(String.valueOf(v));
        } catch (Exception e) {
            return null;
        }
    }

    /** 装箱/发运/完善物流共用：写入物流与装箱相关字段 */
    private void applyLogisticsBody(KcgFirstMileEntity entity, Map<String, Object> body) {
        if (entity == null || body == null) {
            return;
        }
        if (body.containsKey("boxCount")) {
            entity.setBoxCount(toInt(body.get("boxCount")));
        }
        if (body.containsKey("grossWeight")) {
            entity.setGrossWeight(toDecimal(body.get("grossWeight")));
        }
        if (body.containsKey("firstLegFee")) {
            entity.setFirstLegFee(toDecimal(body.get("firstLegFee")));
            entity.setEstFee(entity.getFirstLegFee());
        }
        if (body.containsKey("blNo")) {
            Object v = body.get("blNo");
            entity.setBlNo(v == null ? null : String.valueOf(v).trim());
        }
        if (body.containsKey("forwarder")) {
            Object v = body.get("forwarder");
            entity.setForwarder(v == null ? null : String.valueOf(v).trim());
        }
        if (body.containsKey("pol")) {
            Object v = body.get("pol");
            entity.setPol(v == null ? null : String.valueOf(v).trim());
        }
        if (body.containsKey("pod")) {
            Object v = body.get("pod");
            entity.setPod(v == null ? null : String.valueOf(v).trim());
        }
        if (body.containsKey("etd")) {
            entity.setEtd(parseDateObj(body.get("etd")));
        }
        if (body.containsKey("eta")) {
            entity.setEta(parseDateObj(body.get("eta")));
        }
        if (body.containsKey("packingRemark")) {
            Object v = body.get("packingRemark");
            entity.setPackingRemark(v == null ? null : String.valueOf(v));
        }
        if (body.containsKey("logisticsRemark")) {
            Object v = body.get("logisticsRemark");
            entity.setLogisticsRemark(v == null ? null : String.valueOf(v));
        }
        if (body.containsKey("shipMethod")) {
            Object v = body.get("shipMethod");
            if (v != null && StringUtil.isNotEmpty(String.valueOf(v).trim())) {
                entity.setShipMethod(String.valueOf(v).trim());
            }
        }
    }

    private static Date parseDateObj(Object v) {
        if (v == null) {
            return null;
        }
        if (v instanceof Date) {
            return (Date) v;
        }
        return parseDate(String.valueOf(v));
    }

    private static Date parseDate(String s) {
        if (StringUtil.isEmpty(s)) {
            return null;
        }
        String v = s.trim();
        try {
            if (v.length() >= 10) {
                return new SimpleDateFormat("yyyy-MM-dd").parse(v.substring(0, 10));
            }
            return new SimpleDateFormat("yyyy-MM-dd").parse(v);
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    @DSTransactional
    public void delete(String id) {
        if (StringUtil.isEmpty(id)) {
            return;
        }
        attachMapper.deleteByForeignId(id);
        lineMapper.delete(new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<KcgFirstMileLineEntity>()
                .eq(KcgFirstMileLineEntity::getShipId, id));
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
