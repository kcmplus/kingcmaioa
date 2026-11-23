package com.kingcmaioa.service.impl;

import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.kingcmaioa.entity.KcgOverseasStockEntity;
import com.kingcmaioa.entity.KcgProductEntity;
import com.kingcmaioa.entity.KcgSalesInvoiceEntity;
import com.kingcmaioa.entity.KcgSmCompanyEntity;
import com.kingcmaioa.entity.KcgSmStoreEntity;
import com.kingcmaioa.entity.KcgStoreDeliveryEntity;
import com.kingcmaioa.entity.KcgStoreDeliveryLineEntity;
import com.kingcmaioa.entity.KcgStoreOutEntity;
import com.kingcmaioa.entity.KcgStoreOutLineEntity;
import com.kingcmaioa.entity.KcgStoreReturnEntity;
import com.kingcmaioa.entity.KcgStoreReturnLineEntity;
import com.kingcmaioa.entity.KcgStoreSoEntity;
import com.kingcmaioa.entity.KcgStoreSoLineEntity;
import com.kingcmaioa.entity.KcgWarehouseEntity;
import com.kingcmaioa.entity.KcgCreditMemoEntity;
import com.kingcmaioa.mapper.KcgDocNoSeqMapper;
import com.kingcmaioa.mapper.KcgOverseasStockMapper;
import com.kingcmaioa.mapper.KcgProductMapper;
import com.kingcmaioa.mapper.KcgSmCompanyMapper;
import com.kingcmaioa.mapper.KcgSmStoreMapper;
import com.kingcmaioa.mapper.KcgSmStorePhotoMapper;
import com.kingcmaioa.mapper.KcgStoreDeliveryLineMapper;
import com.kingcmaioa.mapper.KcgStoreDeliveryMapper;
import com.kingcmaioa.mapper.KcgStoreOutLineMapper;
import com.kingcmaioa.mapper.KcgStoreOutMapper;
import com.kingcmaioa.mapper.KcgStoreReturnLineMapper;
import com.kingcmaioa.mapper.KcgStoreReturnMapper;
import com.kingcmaioa.mapper.KcgStoreSoLineMapper;
import com.kingcmaioa.mapper.KcgStoreSoMapper;
import com.kingcmaioa.mapper.KcgWarehouseMapper;
import com.kingcmaioa.model.kcgstoresales.KcgStoreSalesPagination;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.permission.service.UserService;
import com.kingcmaioa.service.KcgDataScopeService;
import com.kingcmaioa.service.KcgFinanceService;
import com.kingcmaioa.service.KcgOverseasStockService;
import com.kingcmaioa.service.KcgStoreSalesService;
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
import java.util.Collections;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class KcgStoreSalesServiceImpl implements KcgStoreSalesService {

    private final KcgStoreSoMapper soMapper;
    private final KcgStoreSoLineMapper soLineMapper;
    private final KcgStoreOutMapper outMapper;
    private final KcgStoreOutLineMapper outLineMapper;
    private final KcgStoreDeliveryMapper deliveryMapper;
    private final KcgStoreDeliveryLineMapper deliveryLineMapper;
    private final KcgStoreReturnMapper returnMapper;
    private final KcgStoreReturnLineMapper returnLineMapper;
    private final KcgSmCompanyMapper companyMapper;
    private final KcgSmStoreMapper storeMapper;
    private final KcgSmStorePhotoMapper storePhotoMapper;
    private final KcgOverseasStockMapper overseasStockMapper;
    private final KcgOverseasStockService overseasStockService;
    private final KcgWarehouseMapper warehouseMapper;
    private final KcgProductMapper productMapper;
    private final KcgFinanceService financeService;
    private final UserService userService;
    private final KcgDataScopeService dataScopeService;
    private final KcgDocNoSeqMapper docNoSeqMapper;

    @Override
    public List<Map<String, Object>> myStores(boolean onlyMine, String ownerId) {
        QueryWrapper<KcgSmStoreEntity> qw = new QueryWrapper<>();
        qw.and(w -> w.isNull("disabledMark").or().eq("disabledMark", 0));
        qw.and(w -> w.eq("accountStatus", "opened").or().eq("bizStatus", "operating"));
        List<String> visible = dataScopeService.visibleOwnerIds();
        String uid = UserProvider.getLoginUserId();
        String owner = StringUtil.isNotEmpty(ownerId) ? ownerId.trim() : null;
        if (owner == null && onlyMine) {
            owner = uid;
        }
        if (owner != null) {
            if (visible != null && !visible.contains(owner)) {
                owner = uid;
            }
            qw.eq("f_creator_user_id", owner);
        } else if (visible != null) {
            qw.in("f_creator_user_id", visible.isEmpty() ? Collections.singletonList("__none__") : visible);
        }
        qw.orderByAsc("storeName");
        List<KcgSmStoreEntity> stores = storeMapper.selectList(qw);
        List<Map<String, Object>> list = new ArrayList<>();
        for (KcgSmStoreEntity s : stores) {
            Map<String, Object> m = new LinkedHashMap<>();
            m.put("id", s.getId());
            m.put("storeId", s.getId());
            m.put("storeNo", s.getStoreNo());
            m.put("storeName", s.getStoreName());
            m.put("companyId", s.getCompanyId());
            m.put("address", s.getAddress());
            m.put("city", s.getCity());
            m.put("state", s.getState());
            try {
                m.put("storefrontUrl", storePhotoMapper.storefrontUrl(s.getId()));
            } catch (Exception ignore) {
                m.put("storefrontUrl", null);
            }
            m.put("tradeMethod", s.getTradeMethod());
            m.put("paymentTerm", s.getPaymentTerm());
            m.put("creditLimit", s.getCreditLimit());
            m.put("ownerId", s.getCreatorUserId());
            m.put("creatorUserId", s.getCreatorUserId());
            if (StringUtil.isNotEmpty(s.getCompanyId())) {
                KcgSmCompanyEntity c = companyMapper.selectById(s.getCompanyId());
                if (c != null) {
                    m.put("companyName", c.getCompanyName());
                    m.put("tradeMethod", c.getTradeMethod() != null ? c.getTradeMethod() : s.getTradeMethod());
                    m.put("paymentTerm", c.getPaymentTerm() != null ? c.getPaymentTerm() : s.getPaymentTerm());
                    m.put("creditLimit", c.getCreditLimit() != null ? c.getCreditLimit() : s.getCreditLimit());
                }
            }
            QueryWrapper<KcgStoreSoEntity> sq = new QueryWrapper<>();
            sq.eq("storeId", s.getId()).ne("status", "cancelled");
            m.put("orderCount", soMapper.selectCount(sq));
            list.add(m);
        }
        return list;
    }

    @Override
    public List<Map<String, Object>> salesStaff() {
        return dataScopeService.visibleStaff();
    }

    @Override
    public List<Map<String, Object>> productPool(Map<String, Object> query) {
        String warehouseCode = str(query != null ? query.get("warehouseCode") : null);
        String keyword = str(query != null ? query.get("keyword") : null);
        String category1 = str(query != null ? query.get("category1") : null);
        QueryWrapper<KcgOverseasStockEntity> qw = new QueryWrapper<>();
        if (StringUtil.isNotEmpty(warehouseCode)) {
            qw.eq("warehouseCode", warehouseCode.trim());
        }
        // 仅展示国外仓库商品中已「同步门店进货」的商品
        qw.eq("storeSyncStatus", 1);
        qw.gt("availableQty", 0);
        if (StringUtil.isNotEmpty(keyword)) {
            String kw = keyword.trim();
            qw.and(w -> w.like("skuCode", kw).or().like("productName", kw).or().like("productNameEn", kw));
        }
        if (StringUtil.isNotEmpty(category1)) {
            qw.eq("category1", category1.trim());
        }
        qw.orderByDesc("availableQty");
        qw.last("LIMIT 200");
        List<KcgOverseasStockEntity> rows = overseasStockMapper.selectList(qw);
        Map<String, KcgProductEntity> productMap = loadProductsByStock(rows);
        List<Map<String, Object>> list = new ArrayList<>();
        for (KcgOverseasStockEntity s : rows) {
            KcgProductEntity product = StringUtil.isNotEmpty(s.getProductId())
                    ? productMap.get(s.getProductId()) : null;
            BigDecimal storePrice = resolveStorePrice(s, product, null);
            Map<String, Object> m = new LinkedHashMap<>();
            m.put("productId", s.getProductId());
            m.put("skuCode", s.getSkuCode());
            m.put("productName", s.getProductName());
            m.put("productNameEn", s.getProductNameEn());
            m.put("productImages", s.getProductImages());
            m.put("barcode", s.getBarcode());
            m.put("brand", s.getBrand());
            m.put("specModel", s.getSpecModel());
            m.put("baseUnit", s.getBaseUnit());
            m.put("packConvert", s.getPackConvert());
            m.put("category1", s.getCategory1());
            m.put("salePrice", storePrice);
            m.put("priced", storePrice.compareTo(BigDecimal.ZERO) > 0);
            m.put("availableQty", s.getAvailableQty());
            m.put("warehouseCode", s.getWarehouseCode());
            m.put("warehouseName", s.getWarehouseName());
            list.add(m);
        }
        return list;
    }

    @Override
    @DSTransactional
    @SuppressWarnings("unchecked")
    public Map<String, Object> createSo(Map<String, Object> body) {
        if (body == null) {
            throw new IllegalArgumentException("参数为空");
        }
        String storeId = str(body.get("storeId"));
        String warehouseCode = str(body.get("warehouseCode"));
        List<Map<String, Object>> items = (List<Map<String, Object>>) body.get("items");
        if (StringUtil.isEmpty(storeId) || StringUtil.isEmpty(warehouseCode) || items == null || items.isEmpty()) {
            throw new IllegalArgumentException("请选择门店、出库仓并添加商品");
        }
        KcgSmStoreEntity store = storeMapper.selectById(storeId);
        if (store == null || (store.getDisabledMark() != null && store.getDisabledMark() == 1)) {
            throw new IllegalArgumentException("门店不存在或已停用");
        }
        KcgSmCompanyEntity company = StringUtil.isNotEmpty(store.getCompanyId())
                ? companyMapper.selectById(store.getCompanyId()) : null;
        if (company == null) {
            throw new IllegalArgumentException("门店未关联客户公司");
        }
        if (!"opened".equals(company.getAccountStatus()) && !"opened".equals(store.getAccountStatus())) {
            throw new IllegalArgumentException("客户尚未开户通过，无法下单");
        }
        String tradeMethod = company.getTradeMethod() != null ? company.getTradeMethod() : store.getTradeMethod();
        if (StringUtil.isEmpty(tradeMethod) || "cannot_order".equals(tradeMethod)) {
            throw new IllegalArgumentException("当前交易方式不可下单，请先完成授信/交易方式设置");
        }
        KcgWarehouseEntity wh = findOverseasWarehouse(warehouseCode);
        if (wh == null) {
            throw new IllegalArgumentException("出库仓无效或不是启用中的国外仓");
        }

        Date now = new Date();
        Date orderDate = parseOrderDate(body.get("orderDate"));
        if (orderDate == null) {
            orderDate = parseOrderDate(body.get("creatorTime"));
        }
        if (orderDate == null) {
            orderDate = now;
        }
        String userId = UserProvider.getLoginUserId();
        String userName = resolveUserName(userId);
        String soNo = nextNo("SO-", soMapper.findMaxSoNoByPrefix("SO-" + new SimpleDateFormat("yyyyMM").format(now) + "-"));
        KcgStoreSoEntity so = new KcgStoreSoEntity();
        so.setId(RandomUtil.uuId());
        so.setSoNo(soNo);
        so.setCompanyId(company.getId());
        so.setCompanyName(company.getCompanyName());
        so.setStoreId(store.getId());
        so.setStoreNo(store.getStoreNo());
        so.setStoreName(store.getStoreName());
        so.setShipAddress(buildShipAddress(store));
        so.setWarehouseCode(wh.getWhCode());
        so.setWarehouseName(wh.getWhName());
        so.setTradeMethod(tradeMethod);
        so.setPaymentTerm(company.getPaymentTerm() != null ? company.getPaymentTerm() : store.getPaymentTerm());
        so.setCurrency("USD");
        so.setStatus("pending_audit");
        so.setAuditStatus("pending");
        so.setOrdererId(userId);
        so.setOrdererName(userName);
        so.setRemark(str(body.get("remark")));
        // 下单日期为业务日期，允许自定义；系统创建时刻仍体现在 lastModifyTime
        so.setCreatorTime(orderDate);
        so.setCreatorUserId(userId);
        so.setLastModifyTime(now);
        so.setLastModifyUserId(userId);

        BigDecimal totalQty = BigDecimal.ZERO;
        BigDecimal totalAmount = BigDecimal.ZERO;
        int lineNo = 0;
        List<KcgStoreSoLineEntity> lines = new ArrayList<>();
        String firstName = null;
        for (Map<String, Object> item : items) {
            if (item == null) {
                continue;
            }
            String productId = str(item.get("productId"));
            BigDecimal qty = toDec(item.get("qty"));
            if (StringUtil.isEmpty(productId) || qty.compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException("商品与数量无效");
            }
            KcgOverseasStockEntity stock = overseasStockMapper.findByWarehouseAndProduct(wh.getWhCode(), productId);
            if (stock == null || nz(stock.getAvailableQty()).compareTo(qty) < 0) {
                throw new IllegalArgumentException("库存不足：" + (stock != null ? stock.getSkuCode() : productId));
            }
            if (!Integer.valueOf(1).equals(stock.getStoreSyncStatus())) {
                throw new IllegalArgumentException("商品未同步到门店进货：" + stock.getSkuCode()
                        + "（请先在国外仓库商品中点击「同步门店进货」）");
            }
            BigDecimal price = resolveStorePrice(stock, null, item.get("unitPrice"));
            if (price.compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException("商品未设置门店进货价：" + stock.getSkuCode()
                        + "（请在国外仓库商品中维护售卖价，或在清单中填写进货价）");
            }
            BigDecimal amount = qty.multiply(price).setScale(2, RoundingMode.HALF_UP);
            lineNo++;
            KcgStoreSoLineEntity line = new KcgStoreSoLineEntity();
            line.setId(RandomUtil.uuId());
            line.setSoId(so.getId());
            line.setSoNo(soNo);
            line.setLineNo(lineNo);
            line.setProductId(productId);
            line.setSkuCode(stock.getSkuCode());
            line.setProductName(stock.getProductName());
            line.setProductNameEn(stock.getProductNameEn());
            line.setBaseUnit(stock.getBaseUnit());
            line.setPackConvert(stock.getPackConvert());
            line.setOrderQty(qty);
            line.setUnitPrice(price);
            line.setAmount(amount);
            line.setShippedQty(BigDecimal.ZERO);
            line.setReturnedQty(BigDecimal.ZERO);
            line.setAvailableQtySnapshot(stock.getAvailableQty());
            line.setCreatorTime(orderDate);
            lines.add(line);
            totalQty = totalQty.add(qty);
            totalAmount = totalAmount.add(amount);
            if (firstName == null) {
                firstName = stock.getProductName();
            }
        }
        if (lines.isEmpty()) {
            throw new IllegalArgumentException("请至少添加一行商品");
        }
        if ("credit".equals(tradeMethod)) {
            BigDecimal limit = company.getCreditLimit() != null ? company.getCreditLimit() : store.getCreditLimit();
            if (limit != null) {
                BigDecimal exposure = financeService.calcCreditExposure(company.getId());
                if (exposure.add(totalAmount).compareTo(limit) > 0) {
                    throw new IllegalArgumentException("超出授信额度，当前敞口 " + exposure + "，本单 " + totalAmount
                            + "，额度 " + limit);
                }
            }
        }

        so.setTotalQty(totalQty);
        so.setTotalAmount(totalAmount);
        so.setSkuCount(lines.size());
        so.setProductSummary(firstName + (lines.size() > 1 ? " 等 " + lines.size() + " 款" : ""));
        soMapper.insert(so);
        for (KcgStoreSoLineEntity line : lines) {
            soLineMapper.insert(line);
            String lockBizId = so.getId() + ":" + line.getProductId();
            overseasStockService.lockForOutbound(wh.getWhCode(), line.getProductId(), line.getOrderQty(),
                    lockBizId, soNo, "门店订单锁定 " + soNo);
        }
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("so", so);
        result.put("lines", lines);
        return result;
    }

    @Override
    @DSTransactional
    public void updateSoOrderDate(String id, Map<String, Object> body) {
        KcgStoreSoEntity so = requireSo(id);
        if ("cancelled".equals(so.getStatus())) {
            throw new IllegalArgumentException("已取消订单不可修改下单日期");
        }
        Object raw = body != null ? body.get("orderDate") : null;
        if (raw == null && body != null) {
            raw = body.get("creatorTime");
        }
        Date orderDate = parseOrderDate(raw);
        if (orderDate == null) {
            throw new IllegalArgumentException("请选择有效的下单日期");
        }
        Date now = new Date();
        String userId = UserProvider.getLoginUserId();
        so.setCreatorTime(orderDate);
        so.setLastModifyTime(now);
        so.setLastModifyUserId(userId);
        soMapper.updateById(so);

        // 同步订单明细
        UpdateWrapper<KcgStoreSoLineEntity> soLineUw = new UpdateWrapper<>();
        soLineUw.eq("soId", so.getId()).set("f_creator_time", orderDate);
        soLineMapper.update(null, soLineUw);

        // 同步关联出库单（含已出库的出库日期）
        QueryWrapper<KcgStoreOutEntity> outQw = new QueryWrapper<>();
        outQw.eq("soId", so.getId()).ne("status", "cancelled");
        List<KcgStoreOutEntity> outs = outMapper.selectList(outQw);
        if (outs != null) {
            for (KcgStoreOutEntity out : outs) {
                if (out == null || StringUtil.isEmpty(out.getId())) {
                    continue;
                }
                out.setCreatorTime(orderDate);
                if (out.getShipDate() != null) {
                    out.setShipDate(orderDate);
                }
                out.setLastModifyTime(now);
                out.setLastModifyUserId(userId);
                outMapper.updateById(out);

                UpdateWrapper<KcgStoreOutLineEntity> olUw = new UpdateWrapper<>();
                olUw.eq("outId", out.getId()).set("f_creator_time", orderDate);
                outLineMapper.update(null, olUw);
            }
        }

        // 同步关联送货单（含发货日期）
        QueryWrapper<KcgStoreDeliveryEntity> dlQw = new QueryWrapper<>();
        dlQw.eq("soId", so.getId()).ne("status", "cancelled");
        List<KcgStoreDeliveryEntity> deliveries = deliveryMapper.selectList(dlQw);
        if (deliveries != null) {
            for (KcgStoreDeliveryEntity dl : deliveries) {
                if (dl == null || StringUtil.isEmpty(dl.getId())) {
                    continue;
                }
                dl.setCreatorTime(orderDate);
                if (dl.getShipDate() != null) {
                    dl.setShipDate(orderDate);
                }
                dl.setLastModifyTime(now);
                dl.setLastModifyUserId(userId);
                deliveryMapper.updateById(dl);

                UpdateWrapper<KcgStoreDeliveryLineEntity> dllUw = new UpdateWrapper<>();
                dllUw.eq("deliveryId", dl.getId()).set("f_creator_time", orderDate);
                deliveryLineMapper.update(null, dllUw);
            }
        }

        // 同步发票日期 / 到期日 / 结算明细行日期
        financeService.syncOrderDateBySoId(so.getId(), orderDate);
    }

    @Override
    public List<KcgStoreSoEntity> listSo(KcgStoreSalesPagination pagination) {
        QueryWrapper<KcgStoreSoEntity> qw = buildBaseQw(pagination);
        if (StringUtil.isNotEmpty(pagination.getKeyword())) {
            String kw = pagination.getKeyword().trim();
            qw.and(w -> w.like("soNo", kw).or().like("productSummary", kw).or().like("storeName", kw));
        }
        qw.orderByDesc("f_creator_time");
        Page<KcgStoreSoEntity> page = new Page<>(pagination.getCurrentPage(), pagination.getPageSize());
        IPage<KcgStoreSoEntity> result = soMapper.selectPage(page, qw);
        List<KcgStoreSoEntity> records = result.getRecords();
        Map<String, String> nameCache = new LinkedHashMap<>();
        for (KcgStoreSoEntity so : records) {
            String cid = StringUtil.isNotEmpty(so.getOrdererId()) ? so.getOrdererId() : so.getCreatorUserId();
            if (StringUtil.isEmpty(cid)) {
                continue;
            }
            if (StringUtil.isEmpty(so.getOrdererName()) || so.getOrdererName().equals(cid)) {
                if (!nameCache.containsKey(cid)) {
                    nameCache.put(cid, resolveUserName(cid));
                }
                so.setOrdererName(nameCache.get(cid));
            }
        }
        return pagination.setData(records, result.getTotal());
    }

    @Override
    public Map<String, Object> soKpi(String storeId, Boolean onlyMine, String ownerId) {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("all", countSo(storeId, onlyMine, ownerId, null));
        m.put("pending_audit", countSo(storeId, onlyMine, ownerId, "pending_audit"));
        m.put("pending_ship", countSo(storeId, onlyMine, ownerId, "pending_ship"));
        m.put("shipped", countSo(storeId, onlyMine, ownerId, "shipped"));
        m.put("completed", countSo(storeId, onlyMine, ownerId, "completed"));
        return m;
    }

    private long countSo(String storeId, Boolean onlyMine, String ownerId, String status) {
        QueryWrapper<KcgStoreSoEntity> qw = new QueryWrapper<>();
        applyStoreOwnerScope(qw, storeId, onlyMine, ownerId);
        if (StringUtil.isNotEmpty(status)) {
            qw.eq("status", status);
        } else {
            qw.ne("status", "cancelled");
        }
        return soMapper.selectCount(qw);
    }

    /**
     * 按「关联门店权限」收窄订单：
     * - 有某门店权限（门店负责人在数据范围内 / 全部权限）→ 可看该店全部订单（不看谁下的单）
     * - 已选 storeId：校验权限后只按门店取数
     * - 未选 storeId：落在有权限的门店集合上；ownerId/onlyMine 仅用于可选缩小门店集合
     */
    private void applyStoreOwnerScope(QueryWrapper<KcgStoreSoEntity> qw, String storeId,
                                      Boolean onlyMine, String ownerId) {
        if (StringUtil.isNotEmpty(storeId)) {
            String sid = storeId.trim();
            if (!canAccessStore(sid)) {
                qw.eq("storeId", "__none__");
                return;
            }
            qw.eq("storeId", sid);
            return;
        }
        List<String> ownedStoreIds = resolveOwnedStoreIds(onlyMine, ownerId);
        if (ownedStoreIds != null) {
            qw.in("storeId", ownedStoreIds);
        }
    }

    /** 当前用户是否有该门店权限（按门店负责人 + 数据范围） */
    private boolean canAccessStore(String storeId) {
        if (StringUtil.isEmpty(storeId)) {
            return false;
        }
        KcgSmStoreEntity store = storeMapper.selectById(storeId);
        if (store == null || (store.getDisabledMark() != null && store.getDisabledMark() == 1)) {
            return false;
        }
        List<String> visible = dataScopeService.visibleOwnerIds();
        if (visible == null) {
            return true;
        }
        String owner = store.getCreatorUserId();
        return StringUtil.isNotEmpty(owner) && visible.contains(owner);
    }

    /**
     * @return 有权限的门店 ID；null 表示不限制（全部数据权限且未指定负责人）
     */
    private List<String> resolveOwnedStoreIds(Boolean onlyMine, String ownerId) {
        List<String> visible = dataScopeService.visibleOwnerIds();
        String uid = UserProvider.getLoginUserId();
        String owner = StringUtil.isNotEmpty(ownerId) ? ownerId.trim() : null;
        if (owner == null && Boolean.TRUE.equals(onlyMine)) {
            owner = uid;
        }
        if (owner != null) {
            if (visible != null && !visible.contains(owner)) {
                owner = uid;
            }
        }
        QueryWrapper<KcgSmStoreEntity> sq = new QueryWrapper<>();
        sq.select("f_id");
        sq.and(w -> w.isNull("disabledMark").or().eq("disabledMark", 0));
        if (owner != null) {
            sq.eq("f_creator_user_id", owner);
        } else if (visible != null) {
            if (visible.isEmpty()) {
                return Collections.singletonList("__none__");
            }
            sq.in("f_creator_user_id", visible);
        } else {
            return null;
        }
        List<KcgSmStoreEntity> rows = storeMapper.selectList(sq);
        List<String> ids = new ArrayList<>();
        if (rows != null) {
            for (KcgSmStoreEntity row : rows) {
                if (row != null && StringUtil.isNotEmpty(row.getId())) {
                    ids.add(row.getId());
                }
            }
        }
        if (ids.isEmpty()) {
            ids.add("__none__");
        }
        return ids;
    }

    private String resolveUserName(String uid) {
        if (StringUtil.isEmpty(uid)) {
            return null;
        }
        try {
            UserEntity user = userService.getInfo(uid);
            if (user != null && StringUtil.isNotEmpty(user.getRealName())) {
                return user.getRealName();
            }
        } catch (Exception ignore) {
            // ignore
        }
        return uid;
    }

    @Override
    public Map<String, Object> soDetail(String id) {
        KcgStoreSoEntity so = requireSo(id);
        // 详情也解析销售员真实姓名，避免页面/打印仍显示用户 ID
        String ordererId = StringUtil.isNotEmpty(so.getOrdererId()) ? so.getOrdererId() : so.getCreatorUserId();
        if (StringUtil.isNotEmpty(ordererId)
                && (StringUtil.isEmpty(so.getOrdererName()) || so.getOrdererName().equals(ordererId))) {
            so.setOrdererName(resolveUserName(ordererId));
        }
        QueryWrapper<KcgStoreSoLineEntity> qw = new QueryWrapper<>();
        qw.eq("soId", id).orderByAsc("lineNo");
        List<KcgStoreSoLineEntity> lines = soLineMapper.selectList(qw);
        List<Map<String, Object>> lineViews = new ArrayList<>();
        for (KcgStoreSoLineEntity line : lines) {
            Map<String, Object> lv = new LinkedHashMap<>();
            lv.put("line", line);
            KcgOverseasStockEntity stock = overseasStockMapper.findByWarehouseAndProduct(
                    so.getWarehouseCode(), line.getProductId());
            lv.put("availableQty", stock != null ? stock.getAvailableQty() : BigDecimal.ZERO);
            lv.put("lockQty", stock != null ? stock.getLockQty() : BigDecimal.ZERO);
            lineViews.add(lv);
        }
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("so", so);
        m.put("lines", lines);
        m.put("lineViews", lineViews);
        m.put("docs", buildOrderDocs(so));
        return m;
    }

    private Map<String, Object> buildOrderDocs(KcgStoreSoEntity so) {
        Map<String, Object> docs = new LinkedHashMap<>();
        if (StringUtil.isNotEmpty(so.getOutId())) {
            try {
                docs.put("out", outDetail(so.getOutId()));
            } catch (Exception ignored) {
                // 历史数据可能已删除出库单，不影响订单详情展示
            }
        }
        if (StringUtil.isNotEmpty(so.getDeliveryId())) {
            try {
                docs.put("delivery", deliveryDetail(so.getDeliveryId()));
            } catch (Exception ignored) {
            }
        }
        if (StringUtil.isNotEmpty(so.getInvoiceId())) {
            try {
                docs.put("invoice", financeService.invoiceDetail(so.getInvoiceId()));
            } catch (Exception ignored) {
            }
        }
        try {
            Map<String, Object> statement = financeService.statementBySoId(so.getId());
            if (statement != null) {
                docs.put("statement", statement);
            }
        } catch (Exception ignored) {
            // 发票未结算时不展示结算单
        }
        if (StringUtil.isNotEmpty(so.getCompanyId())) {
            KcgSmCompanyEntity company = companyMapper.selectById(so.getCompanyId());
            if (company != null) {
                Map<String, Object> c = new LinkedHashMap<>();
                c.put("id", company.getId());
                c.put("companyName", company.getCompanyName());
                c.put("legalName", company.getLegalName());
                c.put("dbaName", company.getDbaName());
                c.put("ein", company.getEin());
                c.put("billAddress", company.getBillAddress());
                c.put("shipAddress", company.getShipAddress());
                c.put("contactName", company.getContactName());
                c.put("contactPhone", company.getContactPhone());
                c.put("contactEmail", company.getContactEmail());
                c.put("paymentTerm", company.getPaymentTerm());
                docs.put("company", c);
            }
        }
        if (StringUtil.isNotEmpty(so.getStoreId())) {
            KcgSmStoreEntity store = storeMapper.selectById(so.getStoreId());
            if (store != null) {
                Map<String, Object> s = new LinkedHashMap<>();
                s.put("id", store.getId());
                s.put("storeNo", store.getStoreNo());
                s.put("storeName", store.getStoreName());
                s.put("address", store.getAddress());
                s.put("city", store.getCity());
                s.put("state", store.getState());
                s.put("storePhone", store.getStorePhone());
                docs.put("store", s);
            }
        }

        QueryWrapper<KcgStoreReturnEntity> rqw = new QueryWrapper<>();
        rqw.eq("soId", so.getId()).orderByDesc("f_creator_time");
        List<KcgStoreReturnEntity> returns = returnMapper.selectList(rqw);
        List<Map<String, Object>> returnViews = new ArrayList<>();
        for (KcgStoreReturnEntity rtn : returns) {
            Map<String, Object> rv = new LinkedHashMap<>();
            rv.put("rtn", rtn);
            QueryWrapper<KcgStoreReturnLineEntity> rlqw = new QueryWrapper<>();
            rlqw.eq("rtnId", rtn.getId());
            rv.put("lines", returnLineMapper.selectList(rlqw));
            returnViews.add(rv);
        }
        docs.put("returns", returnViews);
        return docs;
    }

    @Override
    @DSTransactional
    public void auditSo(String id, Map<String, Object> body) {
        KcgStoreSoEntity so = requireSo(id);
        if (!"pending_audit".equals(so.getStatus())) {
            throw new IllegalArgumentException("仅待审核订单可审核");
        }
        boolean pass = body == null || !"reject".equalsIgnoreCase(str(body.get("action")));
        String opinion = body != null ? str(body.get("opinion")) : null;
        Date now = new Date();
        String userId = UserProvider.getLoginUserId();
        so.setAuditUser(userId);
        so.setAuditUserId(userId);
        so.setAuditTime(now);
        so.setAuditOpinion(opinion);
        so.setLastModifyTime(now);
        so.setLastModifyUserId(userId);
        if (pass) {
            so.setStatus("pending_ship");
            so.setAuditStatus("passed");
            soMapper.updateById(so);
            // 审核通过即生成仓库拣货单与送货单草稿，订单详情中立即可见
            doCreateOut(so);
        } else {
            so.setStatus("cancelled");
            so.setAuditStatus("rejected");
            soMapper.updateById(so);
            unlockSoLines(so);
        }
    }

    @Override
    @DSTransactional
    public void cancelSo(String id, String reason) {
        KcgStoreSoEntity so = requireSo(id);
        if ("shipped".equals(so.getStatus()) || "completed".equals(so.getStatus())) {
            throw new IllegalArgumentException("已发货/已完成订单不可取消");
        }
        if ("cancelled".equals(so.getStatus())) {
            return;
        }
        String prev = so.getStatus();
        so.setStatus("cancelled");
        so.setRemark(StringUtil.isNotEmpty(reason) ? reason : so.getRemark());
        so.setLastModifyTime(new Date());
        so.setLastModifyUserId(UserProvider.getLoginUserId());
        soMapper.updateById(so);
        if ("pending_audit".equals(prev) || "pending_ship".equals(prev) || "draft".equals(prev)) {
            cancelDocs(so);
            unlockSoLines(so);
        }
    }

    private void cancelDocs(KcgStoreSoEntity so) {
        KcgStoreOutEntity out = findActiveOutBySo(so.getId());
        if (out != null && !"shipped".equals(out.getStatus())) {
            out.setStatus("cancelled");
            out.setLastModifyTime(new Date());
            out.setLastModifyUserId(UserProvider.getLoginUserId());
            outMapper.updateById(out);
            KcgStoreDeliveryEntity delivery = findDeliveryByOutId(out.getId());
            if (delivery != null && !"signed".equals(delivery.getStatus())) {
                delivery.setStatus("cancelled");
                delivery.setLastModifyTime(new Date());
                delivery.setLastModifyUserId(UserProvider.getLoginUserId());
                deliveryMapper.updateById(delivery);
            }
        }
    }

    private void unlockSoLines(KcgStoreSoEntity so) {
        QueryWrapper<KcgStoreSoLineEntity> qw = new QueryWrapper<>();
        qw.eq("soId", so.getId());
        List<KcgStoreSoLineEntity> lines = soLineMapper.selectList(qw);
        for (KcgStoreSoLineEntity line : lines) {
            BigDecimal unlockQty = nz(line.getOrderQty()).subtract(nz(line.getShippedQty()));
            if (unlockQty.compareTo(BigDecimal.ZERO) <= 0) {
                continue;
            }
            String lockBizId = so.getId() + ":" + line.getProductId();
            overseasStockService.unlockForOutbound(so.getWarehouseCode(), line.getProductId(), unlockQty,
                    lockBizId + ":unlock", so.getSoNo(), "门店订单释放 " + so.getSoNo());
        }
    }

    @Override
    @DSTransactional
    public Map<String, Object> createOut(Map<String, Object> body) {
        if (body == null || StringUtil.isEmpty(str(body.get("soId")))) {
            throw new IllegalArgumentException("请选择来源门店订单");
        }
        KcgStoreSoEntity so = requireSo(str(body.get("soId")));
        if (!"pending_ship".equals(so.getStatus())) {
            throw new IllegalArgumentException("仅待发货订单可创建出库单");
        }
        return doCreateOut(so);
    }

    private Map<String, Object> doCreateOut(KcgStoreSoEntity so) {
        KcgStoreOutEntity exist = findActiveOutBySo(so.getId());
        if (exist != null) {
            KcgStoreDeliveryEntity delivery = ensureDeliveryDraft(exist, so);
            if (!delivery.getId().equals(exist.getDeliveryId())
                    || !delivery.getId().equals(so.getDeliveryId())) {
                Date now = new Date();
                String userId = UserProvider.getLoginUserId();
                exist.setDeliveryId(delivery.getId());
                exist.setDeliveryNo(delivery.getDeliveryNo());
                exist.setLastModifyTime(now);
                exist.setLastModifyUserId(userId);
                outMapper.updateById(exist);
                so.setOutId(exist.getId());
                so.setOutNo(exist.getOutNo());
                so.setDeliveryId(delivery.getId());
                so.setDeliveryNo(delivery.getDeliveryNo());
                so.setLastModifyTime(now);
                so.setLastModifyUserId(userId);
                soMapper.updateById(so);
            }
            Map<String, Object> m = outDetail(exist.getId());
            m.put("delivery", delivery);
            return m;
        }
        Date now = new Date();
        Date bizDate = so.getCreatorTime() != null ? so.getCreatorTime() : now;
        String userId = UserProvider.getLoginUserId();
        String outNo = nextNo("OUT-", outMapper.findMaxOutNoByPrefix(
                "OUT-" + new SimpleDateFormat("yyyyMM").format(now) + "-"));
        KcgStoreOutEntity out = new KcgStoreOutEntity();
        out.setId(RandomUtil.uuId());
        out.setOutNo(outNo);
        out.setSoId(so.getId());
        out.setSoNo(so.getSoNo());
        out.setCompanyId(so.getCompanyId());
        out.setCompanyName(so.getCompanyName());
        out.setStoreId(so.getStoreId());
        out.setStoreName(so.getStoreName());
        out.setWarehouseCode(so.getWarehouseCode());
        out.setWarehouseName(so.getWarehouseName());
        out.setShipAddress(so.getShipAddress());
        out.setStatus("pending_pick");
        out.setTotalQty(so.getTotalQty());
        out.setSkuCount(so.getSkuCount());
        out.setBoxCount(0);
        // 业务日期跟随门店订单下单日期
        out.setCreatorTime(bizDate);
        out.setCreatorUserId(userId);
        out.setLastModifyTime(now);
        out.setLastModifyUserId(userId);
        outMapper.insert(out);

        QueryWrapper<KcgStoreSoLineEntity> lqw = new QueryWrapper<>();
        lqw.eq("soId", so.getId()).orderByAsc("lineNo");
        List<KcgStoreSoLineEntity> soLines = soLineMapper.selectList(lqw);
        for (KcgStoreSoLineEntity sl : soLines) {
            KcgStoreOutLineEntity ol = new KcgStoreOutLineEntity();
            ol.setId(RandomUtil.uuId());
            ol.setOutId(out.getId());
            ol.setOutNo(outNo);
            ol.setSoLineId(sl.getId());
            ol.setProductId(sl.getProductId());
            ol.setSkuCode(sl.getSkuCode());
            ol.setProductName(sl.getProductName());
            ol.setBaseUnit(sl.getBaseUnit());
            ol.setOrderQty(sl.getOrderQty());
            ol.setPickQty(sl.getOrderQty());
            ol.setShipQty(sl.getOrderQty());
            ol.setUnitPrice(sl.getUnitPrice());
            ol.setAmount(sl.getAmount());
            ol.setCreatorTime(bizDate);
            outLineMapper.insert(ol);
        }

        KcgStoreDeliveryEntity delivery = ensureDeliveryDraft(out, so);
        out.setDeliveryId(delivery.getId());
        out.setDeliveryNo(delivery.getDeliveryNo());
        out.setLastModifyTime(now);
        out.setLastModifyUserId(userId);
        outMapper.updateById(out);

        so.setOutId(out.getId());
        so.setOutNo(outNo);
        so.setDeliveryId(delivery.getId());
        so.setDeliveryNo(delivery.getDeliveryNo());
        so.setLastModifyTime(now);
        so.setLastModifyUserId(userId);
        soMapper.updateById(so);

        Map<String, Object> m = outDetail(out.getId());
        m.put("delivery", delivery);
        return m;
    }

    private KcgStoreOutEntity findActiveOutBySo(String soId) {
        if (StringUtil.isEmpty(soId)) {
            return null;
        }
        QueryWrapper<KcgStoreOutEntity> qw = new QueryWrapper<>();
        qw.eq("soId", soId).ne("status", "cancelled").last("LIMIT 1");
        return outMapper.selectOne(qw);
    }

    private KcgStoreDeliveryEntity findDeliveryByOutId(String outId) {
        if (StringUtil.isEmpty(outId)) {
            return null;
        }
        QueryWrapper<KcgStoreDeliveryEntity> qw = new QueryWrapper<>();
        qw.eq("outId", outId).last("LIMIT 1");
        return deliveryMapper.selectOne(qw);
    }

    private KcgStoreDeliveryEntity ensureDeliveryDraft(KcgStoreOutEntity out, KcgStoreSoEntity so) {
        KcgStoreDeliveryEntity exist = findDeliveryByOutId(out.getId());
        if (exist != null) {
            return exist;
        }
        Date now = new Date();
        Date bizDate = so != null && so.getCreatorTime() != null
                ? so.getCreatorTime()
                : (out.getCreatorTime() != null ? out.getCreatorTime() : now);
        String userId = UserProvider.getLoginUserId();
        String plNo = nextNo("PL-", deliveryMapper.findMaxDeliveryNoByPrefix(
                "PL-" + new SimpleDateFormat("yyyyMM").format(now) + "-"));
        KcgStoreDeliveryEntity pl = new KcgStoreDeliveryEntity();
        pl.setId(RandomUtil.uuId());
        pl.setDeliveryNo(plNo);
        pl.setOutId(out.getId());
        pl.setOutNo(out.getOutNo());
        pl.setSoId(out.getSoId());
        pl.setSoNo(out.getSoNo());
        pl.setCompanyId(out.getCompanyId());
        pl.setCompanyName(out.getCompanyName());
        pl.setStoreId(out.getStoreId());
        pl.setStoreName(out.getStoreName());
        pl.setWarehouseCode(out.getWarehouseCode());
        pl.setWarehouseName(out.getWarehouseName());
        pl.setShipAddress(out.getShipAddress());
        pl.setStatus("draft");
        pl.setBoxCount(0);
        pl.setTotalQty(so != null ? so.getTotalQty() : out.getTotalQty());
        pl.setTemplateCode("KCG-04");
        // 业务日期跟随门店订单下单日期
        pl.setCreatorTime(bizDate);
        pl.setCreatorUserId(userId);
        pl.setLastModifyTime(now);
        pl.setLastModifyUserId(userId);
        deliveryMapper.insert(pl);

        QueryWrapper<KcgStoreOutLineEntity> lqw = new QueryWrapper<>();
        lqw.eq("outId", out.getId()).orderByAsc("f_creator_time");
        List<KcgStoreOutLineEntity> outLines = outLineMapper.selectList(lqw);
        for (KcgStoreOutLineEntity ol : outLines) {
            KcgStoreDeliveryLineEntity dl = new KcgStoreDeliveryLineEntity();
            dl.setId(RandomUtil.uuId());
            dl.setDeliveryId(pl.getId());
            dl.setDeliveryNo(plNo);
            dl.setOutLineId(ol.getId());
            dl.setProductId(ol.getProductId());
            dl.setSkuCode(ol.getSkuCode());
            dl.setProductName(ol.getProductName());
            dl.setBatchNo(ol.getBatchNo());
            dl.setExpiryDate(ol.getExpiryDate());
            dl.setBoxCount(0);
            dl.setShipQty(ol.getOrderQty());
            dl.setUnitPrice(ol.getUnitPrice());
            dl.setCreatorTime(bizDate);
            deliveryLineMapper.insert(dl);
        }
        return pl;
    }

    @Override
    public List<KcgStoreOutEntity> listOut(KcgStoreSalesPagination pagination) {
        QueryWrapper<KcgStoreOutEntity> qw = new QueryWrapper<>();
        if (StringUtil.isNotEmpty(pagination.getKeyword())) {
            String kw = pagination.getKeyword().trim();
            qw.and(w -> w.like("outNo", kw).or().like("soNo", kw).or().like("storeName", kw));
        }
        if (StringUtil.isNotEmpty(pagination.getStatus())) {
            qw.eq("status", pagination.getStatus().trim());
        }
        if (StringUtil.isNotEmpty(pagination.getCompanyId())) {
            qw.eq("companyId", pagination.getCompanyId().trim());
        }
        if (StringUtil.isNotEmpty(pagination.getStoreId())) {
            qw.eq("storeId", pagination.getStoreId().trim());
        }
        qw.orderByDesc("f_creator_time");
        Page<KcgStoreOutEntity> page = new Page<>(pagination.getCurrentPage(), pagination.getPageSize());
        IPage<KcgStoreOutEntity> result = outMapper.selectPage(page, qw);
        return pagination.setData(result.getRecords(), result.getTotal());
    }

    @Override
    public Map<String, Object> outDetail(String id) {
        KcgStoreOutEntity out = outMapper.selectById(id);
        if (out == null) {
            throw new IllegalArgumentException("出库单不存在");
        }
        QueryWrapper<KcgStoreOutLineEntity> qw = new QueryWrapper<>();
        qw.eq("outId", id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("out", out);
        m.put("lines", outLineMapper.selectList(qw));
        return m;
    }

    @Override
    @DSTransactional
    @SuppressWarnings("unchecked")
    public Map<String, Object> confirmOut(String id, Map<String, Object> body) {
        KcgStoreOutEntity out = outMapper.selectById(id);
        if (out == null) {
            throw new IllegalArgumentException("出库单不存在");
        }
        if (!"pending_pick".equals(out.getStatus())) {
            throw new IllegalArgumentException("仅待拣货出库单可确认");
        }
        // NEW-20261027-01：状态原子抢占，避免同一出库单并发确认撞发票号
        // 注意：实体字段多为 FieldStrategy.ALWAYS，禁止用空实体 update()，否则会把 outNo/仓/门店等刷成 null
        Date now = new Date();
        String userId = UserProvider.getLoginUserId();
        UpdateWrapper<KcgStoreOutEntity> claimUw = new UpdateWrapper<>();
        claimUw.eq("f_id", id).eq("status", "pending_pick")
                .set("status", "shipping")
                .set("f_last_modify_time", now)
                .set("f_last_modify_user_id", userId);
        int claimed = outMapper.update(null, claimUw);
        if (claimed <= 0) {
            throw new IllegalArgumentException("出库单已被确认或状态已变更，请刷新后重试");
        }
        out = outMapper.selectById(id);
        if (out == null || StringUtil.isEmpty(out.getOutNo())) {
            throw new IllegalArgumentException("出库单数据异常，请刷新后重试");
        }
        QueryWrapper<KcgStoreOutLineEntity> qw = new QueryWrapper<>();
        qw.eq("outId", id);
        List<KcgStoreOutLineEntity> lines = outLineMapper.selectList(qw);
        Map<String, Map<String, Object>> lineUpdates = new LinkedHashMap<>();
        if (body != null && body.get("lines") instanceof List) {
            for (Map<String, Object> lu : (List<Map<String, Object>>) body.get("lines")) {
                if (lu != null && StringUtil.isNotEmpty(str(lu.get("id")))) {
                    lineUpdates.put(str(lu.get("id")), lu);
                }
            }
        }
        BigDecimal totalShip = BigDecimal.ZERO;
        int boxCount = body != null && body.get("boxCount") != null
                ? toDec(body.get("boxCount")).intValue() : 0;
        for (KcgStoreOutLineEntity ol : lines) {
            Map<String, Object> upd = lineUpdates.get(ol.getId());
            if (upd != null) {
                if (upd.get("shipQty") != null) {
                    ol.setShipQty(toDec(upd.get("shipQty")));
                }
                if (upd.get("pickQty") != null) {
                    ol.setPickQty(toDec(upd.get("pickQty")));
                }
                if (upd.get("batchNo") != null) {
                    ol.setBatchNo(str(upd.get("batchNo")));
                }
                if (upd.get("expiryDate") != null) {
                    ol.setExpiryDate(str(upd.get("expiryDate")));
                }
            }
            if (ol.getShipQty() == null) {
                ol.setShipQty(ol.getOrderQty());
            }
            if (nz(ol.getShipQty()).compareTo(nz(ol.getOrderQty())) > 0) {
                throw new IllegalArgumentException("实发数量不能大于订购数量：" + ol.getSkuCode());
            }
            ol.setAmount(nz(ol.getShipQty()).multiply(nz(ol.getUnitPrice())).setScale(2, RoundingMode.HALF_UP));
            outLineMapper.updateById(ol);
            totalShip = totalShip.add(nz(ol.getShipQty()));

            if (nz(ol.getShipQty()).compareTo(BigDecimal.ZERO) > 0) {
                // BUG-L10：bizId 列 varchar(50)，使用短幂等键
                String lockBizId = shortBizId(out.getOutNo(), ol.getProductId(), "O");
                overseasStockService.confirmOutbound(out.getWarehouseCode(), ol.getProductId(), ol.getShipQty(),
                        lockBizId, out.getOutNo(), "门店销售出库 " + out.getOutNo());
            }
            BigDecimal remainLock = nz(ol.getOrderQty()).subtract(nz(ol.getShipQty()));
            if (remainLock.compareTo(BigDecimal.ZERO) > 0) {
                String unlockBizId = shortBizId(out.getOutNo(), ol.getProductId(), "U");
                overseasStockService.unlockForOutbound(out.getWarehouseCode(), ol.getProductId(), remainLock,
                        unlockBizId, out.getOutNo(), "出库差异释放 " + out.getOutNo());
            }
            if (StringUtil.isNotEmpty(ol.getSoLineId())) {
                KcgStoreSoLineEntity sl = soLineMapper.selectById(ol.getSoLineId());
                if (sl != null) {
                    sl.setShippedQty(nz(sl.getShippedQty()).add(nz(ol.getShipQty())));
                    soLineMapper.updateById(sl);
                }
            }
        }
        if (boxCount <= 0) {
            boxCount = Math.max(1, totalShip.divide(new BigDecimal("14"), 0, RoundingMode.UP).intValue());
        }

        // 送货单：审核通过时已生成草稿，确认出库时按实发数量更新并转待签收
        KcgStoreSoEntity soForDate = soMapper.selectById(out.getSoId());
        Date bizDate = soForDate != null && soForDate.getCreatorTime() != null
                ? soForDate.getCreatorTime() : now;
        KcgStoreDeliveryEntity pl = findDeliveryByOutId(out.getId());
        if (pl == null) {
            pl = ensureDeliveryDraft(out, soForDate);
        }
        String plNo = pl.getDeliveryNo();
        QueryWrapper<KcgStoreDeliveryLineEntity> dlDel = new QueryWrapper<>();
        dlDel.eq("deliveryId", pl.getId());
        deliveryLineMapper.delete(dlDel);
        // 发货/出库业务日期跟随门店订单下单日期
        pl.setShipDate(bizDate);
        pl.setStatus("pending_sign");
        pl.setBoxCount(boxCount);
        pl.setTotalQty(totalShip);
        pl.setLastModifyTime(now);
        pl.setLastModifyUserId(userId);
        deliveryMapper.updateById(pl);
        for (KcgStoreOutLineEntity ol : lines) {
            if (nz(ol.getShipQty()).compareTo(BigDecimal.ZERO) <= 0) {
                continue;
            }
            KcgStoreDeliveryLineEntity dl = new KcgStoreDeliveryLineEntity();
            dl.setId(RandomUtil.uuId());
            dl.setDeliveryId(pl.getId());
            dl.setDeliveryNo(plNo);
            dl.setOutLineId(ol.getId());
            dl.setProductId(ol.getProductId());
            dl.setSkuCode(ol.getSkuCode());
            dl.setProductName(ol.getProductName());
            dl.setBatchNo(ol.getBatchNo());
            dl.setExpiryDate(ol.getExpiryDate());
            dl.setBoxCount(0);
            dl.setShipQty(ol.getShipQty());
            dl.setUnitPrice(ol.getUnitPrice());
            dl.setCreatorTime(bizDate);
            deliveryLineMapper.insert(dl);
        }

        out.setStatus("shipped");
        out.setShipDate(bizDate);
        out.setBoxCount(boxCount);
        out.setTotalQty(totalShip);
        out.setDeliveryId(pl.getId());
        out.setDeliveryNo(plNo);
        out.setLastModifyTime(now);
        out.setLastModifyUserId(userId);
        outMapper.updateById(out);

        KcgSalesInvoiceEntity inv = financeService.createInvoiceFromOutbound(out, pl.getId(), plNo);
        pl.setInvoiceId(inv.getId());
        pl.setInvoiceNo(inv.getInvoiceNo());
        deliveryMapper.updateById(pl);

        KcgStoreSoEntity so = soMapper.selectById(out.getSoId());
        if (so != null) {
            so.setStatus("shipped");
            so.setOutId(out.getId());
            so.setOutNo(out.getOutNo());
            so.setDeliveryId(pl.getId());
            so.setDeliveryNo(plNo);
            so.setInvoiceId(inv.getId());
            so.setInvoiceNo(inv.getInvoiceNo());
            so.setLastModifyTime(now);
            soMapper.updateById(so);
        }

        Map<String, Object> m = outDetail(out.getId());
        m.put("delivery", pl);
        m.put("invoice", inv);
        return m;
    }

    @Override
    public List<KcgStoreDeliveryEntity> listDelivery(KcgStoreSalesPagination pagination) {
        QueryWrapper<KcgStoreDeliveryEntity> qw = new QueryWrapper<>();
        if (StringUtil.isNotEmpty(pagination.getKeyword())) {
            String kw = pagination.getKeyword().trim();
            qw.and(w -> w.like("deliveryNo", kw).or().like("soNo", kw).or().like("outNo", kw));
        }
        if (StringUtil.isNotEmpty(pagination.getStatus())) {
            qw.eq("status", pagination.getStatus().trim());
        }
        if (StringUtil.isNotEmpty(pagination.getCompanyId())) {
            qw.eq("companyId", pagination.getCompanyId().trim());
        }
        qw.orderByDesc("f_creator_time");
        Page<KcgStoreDeliveryEntity> page = new Page<>(pagination.getCurrentPage(), pagination.getPageSize());
        IPage<KcgStoreDeliveryEntity> result = deliveryMapper.selectPage(page, qw);
        return pagination.setData(result.getRecords(), result.getTotal());
    }

    @Override
    public Map<String, Object> deliveryDetail(String id) {
        KcgStoreDeliveryEntity d = deliveryMapper.selectById(id);
        if (d == null) {
            throw new IllegalArgumentException("送货单不存在");
        }
        QueryWrapper<KcgStoreDeliveryLineEntity> qw = new QueryWrapper<>();
        qw.eq("deliveryId", id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("delivery", d);
        m.put("lines", deliveryLineMapper.selectList(qw));
        return m;
    }

    @Override
    @DSTransactional
    public void signDelivery(String id, Map<String, Object> body) {
        KcgStoreDeliveryEntity d = deliveryMapper.selectById(id);
        if (d == null) {
            throw new IllegalArgumentException("送货单不存在");
        }
        if ("signed".equals(d.getStatus())) {
            return;
        }
        if (!"pending_sign".equals(d.getStatus())) {
            throw new IllegalArgumentException("送货单尚未出库，不能签收");
        }
        Date now = new Date();
        BigDecimal signedQty = body != null && body.get("signedQty") != null
                ? toDec(body.get("signedQty")) : nz(d.getTotalQty());
        BigDecimal maxQty = nz(d.getTotalQty());
        // BUG-L11：签收数量须满足 0 ≤ 签收 ≤ 实发
        if (signedQty.compareTo(BigDecimal.ZERO) < 0 || signedQty.compareTo(maxQty) > 0) {
            throw new IllegalArgumentException("签收数量须在 0 与实发数量(" + maxQty + ")之间");
        }
        d.setStatus("signed");
        d.setSignerName(body != null ? str(body.get("signerName")) : null);
        d.setSignPhoto(body != null ? str(body.get("signPhoto")) : null);
        d.setSignedQty(signedQty);
        d.setSignTime(now);
        d.setLastModifyTime(now);
        d.setLastModifyUserId(UserProvider.getLoginUserId());
        deliveryMapper.updateById(d);
        if (StringUtil.isNotEmpty(d.getSoId())) {
            KcgStoreSoEntity so = soMapper.selectById(d.getSoId());
            if (so != null && !"completed".equals(so.getStatus())) {
                so.setStatus("completed");
                so.setLastModifyTime(now);
                soMapper.updateById(so);
            }
        }
    }

    @Override
    @DSTransactional
    @SuppressWarnings("unchecked")
    public Map<String, Object> createReturn(Map<String, Object> body) {
        if (body == null || StringUtil.isEmpty(str(body.get("soId")))) {
            throw new IllegalArgumentException("请选择原销售订单");
        }
        KcgStoreSoEntity so = requireSo(str(body.get("soId")));
        if (!"shipped".equals(so.getStatus()) && !"completed".equals(so.getStatus())) {
            throw new IllegalArgumentException("仅已发货/已完成订单可发起售后");
        }
        List<Map<String, Object>> items = (List<Map<String, Object>>) body.get("items");
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("请填写退货明细");
        }
        Date now = new Date();
        String userId = UserProvider.getLoginUserId();
        String rtnNo = nextNo("RTN-", returnMapper.findMaxRtnNoByPrefix(
                "RTN-" + new SimpleDateFormat("yyyyMM").format(now) + "-"));
        KcgStoreReturnEntity rtn = new KcgStoreReturnEntity();
        rtn.setId(RandomUtil.uuId());
        rtn.setRtnNo(rtnNo);
        rtn.setSoId(so.getId());
        rtn.setSoNo(so.getSoNo());
        rtn.setDeliveryId(so.getDeliveryId());
        rtn.setDeliveryNo(so.getDeliveryNo());
        rtn.setInvoiceId(so.getInvoiceId());
        rtn.setInvoiceNo(so.getInvoiceNo());
        rtn.setCompanyId(so.getCompanyId());
        rtn.setCompanyName(so.getCompanyName());
        rtn.setStoreId(so.getStoreId());
        rtn.setStoreName(so.getStoreName());
        rtn.setWarehouseCode(so.getWarehouseCode());
        rtn.setWarehouseName(so.getWarehouseName());
        rtn.setReason(str(body.get("reason")));
        rtn.setPhotoUrls(str(body.get("photoUrls")));
        rtn.setRemark(str(body.get("remark")));
        rtn.setStatus("pending_inspect");
        rtn.setTemplateCode("KCG-02");
        rtn.setCreatorTime(now);
        rtn.setCreatorUserId(userId);
        rtn.setLastModifyTime(now);
        rtn.setLastModifyUserId(userId);

        // NEW-20261027-02：同一请求内按 soLineId 合并数量后再校验，拒绝合计超退
        Map<String, BigDecimal> qtyBySoLine = new LinkedHashMap<>();
        for (Map<String, Object> item : items) {
            String soLineId = str(item.get("soLineId"));
            BigDecimal returnQty = toDec(item.get("returnQty"));
            if (StringUtil.isEmpty(soLineId) || returnQty.compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException("退货明细无效");
            }
            qtyBySoLine.merge(soLineId, returnQty, BigDecimal::add);
        }
        BigDecimal totalQty = BigDecimal.ZERO;
        BigDecimal totalAmount = BigDecimal.ZERO;
        for (Map.Entry<String, BigDecimal> entry : qtyBySoLine.entrySet()) {
            String soLineId = entry.getKey();
            BigDecimal returnQty = entry.getValue();
            KcgStoreSoLineEntity sl = soLineMapper.selectById(soLineId);
            if (sl == null || !so.getId().equals(sl.getSoId())) {
                throw new IllegalArgumentException("订单明细不存在");
            }
            // BUG-L09：已退 + 待验收占用一并扣减，防止重叠退货超退
            BigDecimal pendingOccupy = sumPendingReturnQty(soLineId, null);
            BigDecimal canReturn = nz(sl.getShippedQty()).subtract(nz(sl.getReturnedQty())).subtract(pendingOccupy);
            if (returnQty.compareTo(canReturn) > 0) {
                throw new IllegalArgumentException("退货数量超过可退数量：" + sl.getSkuCode() + " 可退 " + canReturn);
            }
            BigDecimal amount = returnQty.multiply(nz(sl.getUnitPrice())).setScale(2, RoundingMode.HALF_UP);
            KcgStoreReturnLineEntity rl = new KcgStoreReturnLineEntity();
            rl.setId(RandomUtil.uuId());
            rl.setRtnId(rtn.getId());
            rl.setRtnNo(rtnNo);
            rl.setSoLineId(sl.getId());
            rl.setProductId(sl.getProductId());
            rl.setSkuCode(sl.getSkuCode());
            rl.setProductName(sl.getProductName());
            rl.setShippedQty(sl.getShippedQty());
            rl.setReturnQty(returnQty);
            rl.setUnitPrice(sl.getUnitPrice());
            rl.setAmount(amount);
            rl.setDisposition("pending");
            rl.setCreatorTime(now);
            returnLineMapper.insert(rl);
            totalQty = totalQty.add(returnQty);
            totalAmount = totalAmount.add(amount);
        }
        rtn.setTotalQty(totalQty);
        rtn.setTotalAmount(totalAmount);
        returnMapper.insert(rtn);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("rtn", rtn);
        return returnDetail(rtn.getId());
    }

    @Override
    public List<KcgStoreReturnEntity> listReturn(KcgStoreSalesPagination pagination) {
        QueryWrapper<KcgStoreReturnEntity> qw = new QueryWrapper<>();
        if (StringUtil.isNotEmpty(pagination.getKeyword())) {
            String kw = pagination.getKeyword().trim();
            qw.and(w -> w.like("rtnNo", kw).or().like("soNo", kw).or().like("storeName", kw));
        }
        if (StringUtil.isNotEmpty(pagination.getStatus())) {
            qw.eq("status", pagination.getStatus().trim());
        }
        if (StringUtil.isNotEmpty(pagination.getCompanyId())) {
            qw.eq("companyId", pagination.getCompanyId().trim());
        }
        qw.orderByDesc("f_creator_time");
        Page<KcgStoreReturnEntity> page = new Page<>(pagination.getCurrentPage(), pagination.getPageSize());
        IPage<KcgStoreReturnEntity> result = returnMapper.selectPage(page, qw);
        return pagination.setData(result.getRecords(), result.getTotal());
    }

    @Override
    public Map<String, Object> returnDetail(String id) {
        KcgStoreReturnEntity rtn = returnMapper.selectById(id);
        if (rtn == null) {
            throw new IllegalArgumentException("退货单不存在");
        }
        QueryWrapper<KcgStoreReturnLineEntity> qw = new QueryWrapper<>();
        qw.eq("rtnId", id);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("rtn", rtn);
        m.put("lines", returnLineMapper.selectList(qw));
        return m;
    }

    @Override
    @DSTransactional
    @SuppressWarnings("unchecked")
    public Map<String, Object> inspectReturn(String id, Map<String, Object> body) {
        KcgStoreReturnEntity rtn = returnMapper.selectById(id);
        if (rtn == null) {
            throw new IllegalArgumentException("退货单不存在");
        }
        if (!"pending_inspect".equals(rtn.getStatus())) {
            throw new IllegalArgumentException("仅待验收退货单可提交验收");
        }
        boolean reject = body != null && "reject".equalsIgnoreCase(str(body.get("action")));
        Date now = new Date();
        String userId = UserProvider.getLoginUserId();
        // NEW-20261027-01：验收状态原子抢占，避免并发验收撞贷项号
        // 注意：实体字段多为 FieldStrategy.ALWAYS，禁止用空实体 update()，否则会把单号/门店等刷成 null
        UpdateWrapper<KcgStoreReturnEntity> claimUw = new UpdateWrapper<>();
        claimUw.eq("f_id", id).eq("status", "pending_inspect")
                .set("status", reject ? "rejected" : "inspecting")
                .set("inspectUser", userId)
                .set("inspectUserId", userId)
                .set("inspectTime", now)
                .set("inspectResult", body != null ? str(body.get("inspectResult")) : null)
                .set("f_last_modify_time", now)
                .set("f_last_modify_user_id", userId);
        int claimed = returnMapper.update(null, claimUw);
        if (claimed <= 0) {
            throw new IllegalArgumentException("退货单已被验收或状态已变更，请刷新后重试");
        }
        rtn = returnMapper.selectById(id);
        if (reject) {
            return returnDetail(id);
        }

        QueryWrapper<KcgStoreReturnLineEntity> qw = new QueryWrapper<>();
        qw.eq("rtnId", id);
        List<KcgStoreReturnLineEntity> lines = returnLineMapper.selectList(qw);
        Map<String, Map<String, Object>> updates = new LinkedHashMap<>();
        if (body != null && body.get("lines") instanceof List) {
            for (Map<String, Object> lu : (List<Map<String, Object>>) body.get("lines")) {
                if (lu != null && StringUtil.isNotEmpty(str(lu.get("id")))) {
                    updates.put(str(lu.get("id")), lu);
                }
            }
        }
        for (KcgStoreReturnLineEntity rl : lines) {
            Map<String, Object> upd = updates.get(rl.getId());
            String disposition = upd != null && StringUtil.isNotEmpty(str(upd.get("disposition")))
                    ? str(upd.get("disposition")) : "sellable";
            if (!"sellable".equals(disposition) && !"damaged".equals(disposition)) {
                throw new IllegalArgumentException("请指定验收处置：sellable / damaged");
            }
            // BUG-L09：验收前再次校验剩余可退
            if (StringUtil.isNotEmpty(rl.getSoLineId())) {
                KcgStoreSoLineEntity slChk = soLineMapper.selectById(rl.getSoLineId());
                if (slChk != null) {
                    BigDecimal pendingOccupy = sumPendingReturnQty(rl.getSoLineId(), rtn.getId());
                    BigDecimal canReturn = nz(slChk.getShippedQty()).subtract(nz(slChk.getReturnedQty())).subtract(pendingOccupy);
                    if (nz(rl.getReturnQty()).compareTo(canReturn) > 0) {
                        throw new IllegalArgumentException("验收失败：超过可退数量 " + slChk.getSkuCode()
                                + " 可退 " + canReturn);
                    }
                }
            }
            rl.setDisposition(disposition);
            returnLineMapper.updateById(rl);

            // NEW-20261027-03：幂等键按退货明细行，避免同单同商品第二行被当成重试跳过
            String bizId = shortBizId(rtn.getRtnNo(), rl.getId(), "R");
            if ("sellable".equals(disposition)) {
                overseasStockService.returnIn(rtn.getWarehouseCode(), rl.getProductId(), rl.getReturnQty(),
                        bizId, rtn.getRtnNo(), "退货可售回库 " + rtn.getRtnNo());
            } else {
                overseasStockService.returnLoss(rtn.getWarehouseCode(), rl.getProductId(), rl.getReturnQty(),
                        bizId, rtn.getRtnNo(), "退货不可售损耗 " + rtn.getRtnNo());
            }
            if (StringUtil.isNotEmpty(rl.getSoLineId())) {
                KcgStoreSoLineEntity sl = soLineMapper.selectById(rl.getSoLineId());
                if (sl != null) {
                    sl.setReturnedQty(nz(sl.getReturnedQty()).add(nz(rl.getReturnQty())));
                    soLineMapper.updateById(sl);
                }
            }
        }
        rtn.setStatus("confirmed");
        returnMapper.updateById(rtn);

        KcgCreditMemoEntity cm = financeService.createCreditMemoFromReturn(rtn);
        rtn.setCreditMemoId(cm.getId());
        rtn.setCreditMemoNo(cm.getCmNo());
        returnMapper.updateById(rtn);

        Map<String, Object> m = returnDetail(id);
        m.put("creditMemo", cm);
        return m;
    }

    private QueryWrapper<KcgStoreSoEntity> buildBaseQw(KcgStoreSalesPagination pagination) {
        QueryWrapper<KcgStoreSoEntity> qw = new QueryWrapper<>();
        if (StringUtil.isNotEmpty(pagination.getStatus())) {
            qw.eq("status", pagination.getStatus().trim());
        }
        if (StringUtil.isNotEmpty(pagination.getCompanyId())) {
            qw.eq("companyId", pagination.getCompanyId().trim());
        }
        applyStoreOwnerScope(qw, pagination.getStoreId(), pagination.getOnlyMine(), pagination.getOwnerId());
        return qw;
    }

    private KcgStoreSoEntity requireSo(String id) {
        if (StringUtil.isEmpty(id)) {
            throw new IllegalArgumentException("订单ID不能为空");
        }
        KcgStoreSoEntity so = soMapper.selectById(id);
        if (so == null) {
            throw new IllegalArgumentException("门店订单不存在");
        }
        return so;
    }

    private KcgWarehouseEntity findOverseasWarehouse(String warehouseCode) {
        QueryWrapper<KcgWarehouseEntity> qw = new QueryWrapper<>();
        qw.eq("whCode", warehouseCode.trim());
        qw.eq("regionType", "overseas");
        qw.eq("enabledMark", 1);
        qw.last("LIMIT 1");
        return warehouseMapper.selectOne(qw);
    }

    private String buildShipAddress(KcgSmStoreEntity store) {
        // address 若已含 city/state（如 "478 Plainview Rd, Hicksville, NY 11801"），不再重复拼接
        String base = StringUtil.isNotEmpty(store.getAddress()) ? store.getAddress().trim() : "";
        String lower = base.toLowerCase();
        StringBuilder sb = new StringBuilder(base);
        if (StringUtil.isNotEmpty(store.getCity())
                && (lower.isEmpty() || !lower.contains(store.getCity().trim().toLowerCase()))) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(store.getCity().trim());
            lower = sb.toString().toLowerCase();
        }
        if (StringUtil.isNotEmpty(store.getState())
                && (lower.isEmpty() || !lower.contains(store.getState().trim().toLowerCase()))) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(store.getState().trim());
        }
        return sb.toString();
    }

    /**
     * NEW-20261027-01：优先用序列表原子递增；失败时回退 JVM 同步 + 业务表 MAX（不加 FOR UPDATE，避免死锁）。
     */
    private String nextNo(String prefixHead, String maxHintPrefix) {
        String ym = new SimpleDateFormat("yyyyMM").format(new Date());
        String prefix = prefixHead + ym + "-";
        int hintSeq = parseDocSeq(maxHintPrefix, prefix, prefixHead, ym);
        try {
            docNoSeqMapper.ensurePrefix(prefix);
            if (hintSeq > 0) {
                docNoSeqMapper.raiseTo(prefix, hintSeq);
            }
            // 锁内再读业务表最大号，防止序列落后
            String freshMax = null;
            if ("SO-".equals(prefixHead)) {
                freshMax = soMapper.findMaxSoNoByPrefix(prefix);
            } else if ("OUT-".equals(prefixHead)) {
                freshMax = outMapper.findMaxOutNoByPrefix(prefix);
            } else if ("PL-".equals(prefixHead)) {
                freshMax = deliveryMapper.findMaxDeliveryNoByPrefix(prefix);
            } else if ("RTN-".equals(prefixHead)) {
                freshMax = returnMapper.findMaxRtnNoByPrefix(prefix);
            }
            int freshSeq = parseDocSeq(freshMax, prefix, prefixHead, ym);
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
            String max = maxHintPrefix;
            if ("SO-".equals(prefixHead)) {
                max = soMapper.findMaxSoNoByPrefix(prefix);
            } else if ("OUT-".equals(prefixHead)) {
                max = outMapper.findMaxOutNoByPrefix(prefix);
            } else if ("PL-".equals(prefixHead)) {
                max = deliveryMapper.findMaxDeliveryNoByPrefix(prefix);
            } else if ("RTN-".equals(prefixHead)) {
                max = returnMapper.findMaxRtnNoByPrefix(prefix);
            }
            int seq = parseDocSeq(max, prefix, prefixHead, ym) + 1;
            if (seq <= 0) {
                seq = 1;
            }
            return prefix + String.format("%04d", seq);
        }
    }

    private static int parseDocSeq(String max, String prefix, String prefixHead, String ym) {
        if (StringUtil.isEmpty(max)) {
            return 0;
        }
        try {
            if (max.startsWith(prefix)) {
                return Integer.parseInt(max.substring(prefix.length()));
            }
            if (max.startsWith(prefixHead + ym)) {
                int idx = max.lastIndexOf('-');
                if (idx > 0) {
                    return Integer.parseInt(max.substring(idx + 1));
                }
            }
        } catch (Exception ignored) {
            return 0;
        }
        return 0;
    }

    private Map<String, KcgProductEntity> loadProductsByStock(List<KcgOverseasStockEntity> rows) {
        Map<String, KcgProductEntity> map = new LinkedHashMap<>();
        if (rows == null || rows.isEmpty()) {
            return map;
        }
        List<String> ids = new ArrayList<>();
        for (KcgOverseasStockEntity s : rows) {
            if (s != null && StringUtil.isNotEmpty(s.getProductId()) && !ids.contains(s.getProductId())) {
                ids.add(s.getProductId());
            }
        }
        if (ids.isEmpty()) {
            return map;
        }
        List<KcgProductEntity> products = productMapper.selectBatchIds(ids);
        if (products != null) {
            for (KcgProductEntity p : products) {
                if (p != null && StringUtil.isNotEmpty(p.getId())) {
                    map.put(p.getId(), p);
                }
            }
        }
        return map;
    }

    /**
     * 门店进货价：优先用前端传入单价；否则库存 salePrice → 商品售价/批发价 → 市场价 → 到岸成本/采购价。
     */
    private BigDecimal resolveStorePrice(KcgOverseasStockEntity stock, KcgProductEntity productHint, Object unitPriceRaw) {
        BigDecimal fromItem = unitPriceRaw != null ? toDec(unitPriceRaw) : null;
        if (fromItem != null && fromItem.compareTo(BigDecimal.ZERO) > 0) {
            return fromItem;
        }
        if (stock == null) {
            return BigDecimal.ZERO;
        }
        if (nz(stock.getSalePrice()).compareTo(BigDecimal.ZERO) > 0) {
            return stock.getSalePrice();
        }
        KcgProductEntity product = productHint;
        if (product == null && StringUtil.isNotEmpty(stock.getProductId())) {
            product = productMapper.selectById(stock.getProductId());
        }
        if (product != null) {
            if (nz(product.getSalePrice()).compareTo(BigDecimal.ZERO) > 0) {
                return product.getSalePrice();
            }
            if (nz(product.getWholesalePrice()).compareTo(BigDecimal.ZERO) > 0) {
                return product.getWholesalePrice();
            }
            if (nz(product.getMarketPrice()).compareTo(BigDecimal.ZERO) > 0) {
                return product.getMarketPrice();
            }
            if (nz(product.getPurchasePrice()).compareTo(BigDecimal.ZERO) > 0) {
                return product.getPurchasePrice();
            }
        }
        if (nz(stock.getMarketPrice()).compareTo(BigDecimal.ZERO) > 0) {
            return stock.getMarketPrice();
        }
        if (nz(stock.getLandedUnitCost()).compareTo(BigDecimal.ZERO) > 0) {
            return stock.getLandedUnitCost();
        }
        if (nz(stock.getPurchasePrice()).compareTo(BigDecimal.ZERO) > 0) {
            return stock.getPurchasePrice();
        }
        return BigDecimal.ZERO;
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

    /** 解析业务下单日期；支持 Date / 毫秒时间戳 / yyyy-MM-dd[ HH:mm:ss] */
    private static Date parseOrderDate(Object v) {
        if (v == null) {
            return null;
        }
        if (v instanceof Date) {
            return (Date) v;
        }
        if (v instanceof Number) {
            long n = ((Number) v).longValue();
            // 秒级时间戳兼容
            if (n > 0 && n < 100_000_000_000L) {
                n = n * 1000L;
            }
            return n > 0 ? new Date(n) : null;
        }
        String s = String.valueOf(v).trim();
        if (s.isEmpty() || "null".equalsIgnoreCase(s)) {
            return null;
        }
        try {
            if (s.matches("^\\d{10,13}$")) {
                long n = Long.parseLong(s);
                if (n < 100_000_000_000L) {
                    n = n * 1000L;
                }
                return new Date(n);
            }
            if (s.length() >= 19) {
                return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(s.substring(0, 19).replace('T', ' '));
            }
            if (s.length() >= 10) {
                return new SimpleDateFormat("yyyy-MM-dd").parse(s.substring(0, 10));
            }
        } catch (Exception ignored) {
            // ignore
        }
        return null;
    }

    /** 库存流水 bizId 短键，保证 ≤50 字符（BUG-L10） */
    private String shortBizId(String docNo, String productId, String tag) {
        String a = docNo == null ? "" : docNo;
        String b = productId == null ? "" : productId;
        String raw = a + ":" + b + ":" + tag;
        if (raw.length() <= 50) {
            return raw;
        }
        String ha = Integer.toHexString(a.hashCode());
        String hb = Integer.toHexString(b.hashCode());
        String out = tag + "-" + ha + "-" + hb;
        return out.length() <= 50 ? out : out.substring(0, 50);
    }

    /** 统计同明细上待验收退货占用（不含已驳回），excludeRtnId 用于验收时排除自身 */
    private BigDecimal sumPendingReturnQty(String soLineId, String excludeRtnId) {
        if (StringUtil.isEmpty(soLineId)) {
            return BigDecimal.ZERO;
        }
        QueryWrapper<KcgStoreReturnLineEntity> qw = new QueryWrapper<>();
        qw.eq("soLineId", soLineId);
        List<KcgStoreReturnLineEntity> lines = returnLineMapper.selectList(qw);
        BigDecimal sum = BigDecimal.ZERO;
        for (KcgStoreReturnLineEntity rl : lines) {
            if (rl == null || StringUtil.isEmpty(rl.getRtnId())) {
                continue;
            }
            if (excludeRtnId != null && excludeRtnId.equals(rl.getRtnId())) {
                continue;
            }
            KcgStoreReturnEntity rtn = returnMapper.selectById(rl.getRtnId());
            if (rtn == null) {
                continue;
            }
            String st = rtn.getStatus();
            if ("rejected".equals(st) || "cancelled".equals(st) || "canceled".equals(st)) {
                continue;
            }
            // 已确认验收的数量已写入 returnedQty，这里只累计待验收占用
            if ("pending_inspect".equals(st) || "draft".equals(st) || "pending".equals(st)) {
                sum = sum.add(nz(rl.getReturnQty()));
            }
        }
        return sum;
    }

    @Override
    @DSTransactional
    public void deleteSo(String id) {
        if (StringUtil.isEmpty(id)) {
            return;
        }
        soLineMapper.delete(new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<KcgStoreSoLineEntity>().eq("soId", id));
        soMapper.deleteById(id);
    }

    @Override
    @DSTransactional
    public void batchDeleteSo(List<String> ids) {
        if (ids == null || ids.isEmpty()) {
            return;
        }
        for (String id : ids) {
            deleteSo(id);
        }
    }

    @Override
    @DSTransactional
    public void deleteOut(String id) {
        if (StringUtil.isEmpty(id)) {
            return;
        }
        outLineMapper.delete(new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<KcgStoreOutLineEntity>().eq("outId", id));
        outMapper.deleteById(id);
    }

    @Override
    @DSTransactional
    public void batchDeleteOut(List<String> ids) {
        if (ids == null || ids.isEmpty()) {
            return;
        }
        for (String id : ids) {
            deleteOut(id);
        }
    }

    @Override
    @DSTransactional
    public void deleteDelivery(String id) {
        if (StringUtil.isEmpty(id)) {
            return;
        }
        deliveryLineMapper.delete(new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<KcgStoreDeliveryLineEntity>().eq("deliveryId", id));
        deliveryMapper.deleteById(id);
    }

    @Override
    @DSTransactional
    public void batchDeleteDelivery(List<String> ids) {
        if (ids == null || ids.isEmpty()) {
            return;
        }
        for (String id : ids) {
            deleteDelivery(id);
        }
    }

    @Override
    @DSTransactional
    public void deleteReturn(String id) {
        if (StringUtil.isEmpty(id)) {
            return;
        }
        returnLineMapper.delete(new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<KcgStoreReturnLineEntity>().eq("rtnId", id));
        returnMapper.deleteById(id);
    }

    @Override
    @DSTransactional
    public void batchDeleteReturn(List<String> ids) {
        if (ids == null || ids.isEmpty()) {
            return;
        }
        for (String id : ids) {
            deleteReturn(id);
        }
    }

}
