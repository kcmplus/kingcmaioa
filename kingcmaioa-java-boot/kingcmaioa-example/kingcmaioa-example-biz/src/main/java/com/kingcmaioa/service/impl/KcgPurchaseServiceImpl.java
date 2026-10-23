package com.kingcmaioa.service.impl;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONWriter;
import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.entity.KcgProductEntity;
import com.kingcmaioa.entity.KcgProductWarehouseEntity;
import com.kingcmaioa.entity.KcgPurchaseAttachEntity;
import com.kingcmaioa.entity.KcgPurchaseEntity;
import com.kingcmaioa.entity.KcgPurchaseItemEntity;
import com.kingcmaioa.entity.KcgPurchaseLogEntity;
import com.kingcmaioa.entity.KcgPurchasePayEntity;
import com.kingcmaioa.entity.KcgPurchaseStoreEntity;
import com.kingcmaioa.entity.KcgInboundExceptionEntity;
import com.kingcmaioa.entity.KcgInboundExceptionLineEntity;
import com.kingcmaioa.entity.KcgSupplierEntity;
import com.kingcmaioa.entity.KcgWarehouseEntity;
import com.kingcmaioa.mapper.KcgProductMapper;
import com.kingcmaioa.mapper.KcgProductWarehouseMapper;
import com.kingcmaioa.mapper.KcgPurchaseAttachMapper;
import com.kingcmaioa.mapper.KcgPurchaseItemMapper;
import com.kingcmaioa.mapper.KcgPurchaseLogMapper;
import com.kingcmaioa.mapper.KcgPurchaseMapper;
import com.kingcmaioa.mapper.KcgPurchasePayMapper;
import com.kingcmaioa.mapper.KcgPurchaseStoreMapper;
import com.kingcmaioa.mapper.KcgSupplierMapper;
import com.kingcmaioa.mapper.KcgWarehouseMapper;
import com.kingcmaioa.model.kcgpurchase.KcgPurchaseAttachModel;
import com.kingcmaioa.model.kcgpurchase.KcgPurchaseCartForm;
import com.kingcmaioa.model.kcgpurchase.KcgPurchaseForm;
import com.kingcmaioa.model.kcgpurchase.KcgPurchaseItemModel;
import com.kingcmaioa.model.kcgpurchase.KcgPurchaseLogModel;
import com.kingcmaioa.model.kcgpurchase.KcgPurchasePagination;
import com.kingcmaioa.model.kcgpurchase.KcgPurchasePayModel;
import com.kingcmaioa.model.kcgpurchase.KcgPurchaseStoreModel;
import com.kingcmaioa.service.KcgDomesticStockService;
import com.kingcmaioa.service.KcgInboundExceptionService;
import com.kingcmaioa.service.KcgOverseasStockService;
import com.kingcmaioa.service.KcgPurchaseService;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import lombok.RequiredArgsConstructor;
import lombok.var;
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
import java.util.concurrent.ThreadLocalRandom;

/**
 * 采购订单
 */
@Service
@RequiredArgsConstructor
public class KcgPurchaseServiceImpl extends SuperServiceImpl<KcgPurchaseMapper, KcgPurchaseEntity>
        implements KcgPurchaseService {

    private final KcgPurchaseItemMapper itemMapper;
    private final KcgPurchaseLogMapper logMapper;
    private final KcgPurchaseStoreMapper storeMapper;
    private final KcgPurchasePayMapper payMapper;
    private final KcgPurchaseAttachMapper attachMapper;
    private final KcgProductMapper productMapper;
    private final KcgProductWarehouseMapper warehouseMapper;
    private final KcgWarehouseMapper kcgWarehouseMapper;
    private final KcgSupplierMapper supplierMapper;
    private final KcgClueOrderHelper clueOrderHelper;
    private final KcgOverseasStockService kcgOverseasStockService;
    private final KcgDomesticStockService kcgDomesticStockService;
    private final KcgInboundExceptionService kcgInboundExceptionService;

    @Override
    public List<KcgPurchaseEntity> getList(KcgPurchasePagination pagination) {
        QueryWrapper<KcgPurchaseEntity> qw = new QueryWrapper<>();
        if (StringUtil.isNotEmpty(pagination.getKeyword())) {
            String kw = pagination.getKeyword().trim();
            qw.and(w -> w.like("poNo", kw)
                    .or().like("sourceNo", kw)
                    .or().like("supplierName", kw)
                    .or().like("productSummary", kw)
                    .or().like("customerStoreSummary", kw)
                    .or().like("buyerName", kw));
        }
        if (StringUtil.isNotEmpty(pagination.getPoScene())) {
            qw.eq("poScene", pagination.getPoScene());
        }
        if (StringUtil.isNotEmpty(pagination.getSourceType())) {
            qw.eq("sourceType", pagination.getSourceType());
        }
        if (StringUtil.isNotEmpty(pagination.getPurchaseType())) {
            qw.eq("purchaseType", pagination.getPurchaseType());
        }
        if (StringUtil.isNotEmpty(pagination.getSupplierId())) {
            qw.eq("supplierId", pagination.getSupplierId());
        }
        if (StringUtil.isNotEmpty(pagination.getSupplierName())) {
            qw.like("supplierName", pagination.getSupplierName());
        }
        if (StringUtil.isNotEmpty(pagination.getWarehouse())) {
            qw.eq("warehouse", pagination.getWarehouse());
        }
        if (StringUtil.isNotEmpty(pagination.getPoStatusIn())) {
            String[] arr = pagination.getPoStatusIn().split(",");
            List<String> statuses = new ArrayList<>();
            for (String s : arr) {
                if (StringUtil.isNotEmpty(s)) {
                    statuses.add(s.trim());
                }
            }
            if (!statuses.isEmpty()) {
                qw.in("poStatus", statuses);
            }
        } else if (StringUtil.isNotEmpty(pagination.getPoStatus())) {
            qw.eq("poStatus", pagination.getPoStatus());
        }
        if (StringUtil.isNotEmpty(pagination.getBuyerName())) {
            qw.like("buyerName", pagination.getBuyerName());
        }
        if (StringUtil.isNotEmpty(pagination.getCustomerStore())) {
            qw.like("customerStoreSummary", pagination.getCustomerStore());
        }
        if (StringUtil.isNotEmpty(pagination.getStartDate())) {
            qw.ge("orderDate", pagination.getStartDate());
        }
        if (StringUtil.isNotEmpty(pagination.getEndDate())) {
            qw.le("orderDate", pagination.getEndDate() + " 23:59:59");
        }
        String sidx = pagination.getSidx();
        String sort = pagination.getSort();
        Map<String, String> orderCols = new HashMap<>();
        orderCols.put("poNo", "poNo");
        orderCols.put("orderDate", "orderDate");
        orderCols.put("expectArriveDate", "expectArriveDate");
        orderCols.put("totalAmount", "totalAmount");
        orderCols.put("poStatus", "poStatus");
        orderCols.put("creatorTime", "f_creator_time");
        String orderCol = StringUtil.isNotEmpty(sidx) ? orderCols.get(sidx) : null;
        if (StringUtil.isNotEmpty(orderCol)) {
            qw.orderBy(true, !"desc".equalsIgnoreCase(sort), orderCol);
        } else {
            qw.orderByDesc("f_creator_time");
        }
        qw.orderByDesc("f_id");

        Page<KcgPurchaseEntity> page = new Page<>(pagination.getCurrentPage(), pagination.getPageSize());
        IPage<KcgPurchaseEntity> result = this.page(page, qw);
        // 自愈脏数据：历史坏单缺单号/状态/场景/类型/数量金额时补上，保证列表不再整行横线
        for (KcgPurchaseEntity r : result.getRecords()) {
            if (r == null) {
                continue;
            }
            boolean patch = false;
            if (StringUtil.isEmpty(r.getPoNo())) {
                r.setPoNo(nextPoNo());
                patch = true;
            }
            if (StringUtil.isEmpty(r.getPoStatus())) {
                r.setPoStatus("draft");
                patch = true;
            }
            if (StringUtil.isEmpty(r.getPoScene())) {
                r.setPoScene("direct");
                patch = true;
            }
            if (StringUtil.isEmpty(r.getPurchaseType())) {
                r.setPurchaseType("domestic");
                patch = true;
            }
            // 建单后被 saveChildren 误清空的数量/金额/商品摘要，按明细重算回填
            if (healTotalsIfMissing(r)) {
                patch = true;
            }
            if (patch) {
                this.updateById(r);
            }
        }
        return pagination.setData(result.getRecords(), result.getTotal());
    }

    @Override
    public KcgPurchaseEntity getInfo(String id) {
        KcgPurchaseEntity entity = this.getById(id);
        if (entity != null) {
            entity.setTableItem(itemMapper.listByForeignId(id));
            entity.setTableLog(logMapper.listByForeignId(id));
            entity.setTableStore(storeMapper.listByForeignId(id));
            entity.setTablePay(payMapper.listByForeignId(id));
            entity.setTableAttach(attachMapper.listByForeignId(id));
            // 规则：详情必须关联供应商主档，补齐编码/名称/合作状态等展示字段
            enrichSupplierFromMaster(entity);
            if (entity.getTableItem() != null && !entity.getTableItem().isEmpty()) {
                for (KcgPurchaseItemEntity it : entity.getTableItem()) {
                    if (it == null || StringUtil.isEmpty(it.getProductId())) continue;
                    boolean hasRecipe = StringUtil.isNotEmpty(it.getUnifiedRecipe())
                            || StringUtil.isNotEmpty(it.getUnifiedRecipeUrl());
                    if (hasRecipe) continue;
                    try {
                        KcgProductEntity p = productMapper.selectById(it.getProductId());
                        String file = p == null ? null : p.getUnifiedIngredientFile();
                        if (StringUtil.isNotEmpty(file) && !"null".equalsIgnoreCase(file.trim())) {
                            it.setUnifiedRecipe(file.trim());
                            it.setUnifiedRecipeUrl(extractFirstUrl(file.trim()));
                            itemMapper.updateById(it);
                        }
                    } catch (Exception ignored) {
                    }
                }
            }
            // 详情也自愈数量/金额，避免草稿打开仍为空
            if (healTotalsIfMissing(entity)) {
                this.updateById(entity);
            }
        }
        return entity;
    }

    /**
     * 按供应商主档补齐采购单上的供应商信息（只影响返回对象，不在此处落库）。
     * 优先级：supplierId → 商品默认供应商 → 供应商名称匹配。
     */
    private void enrichSupplierFromMaster(KcgPurchaseEntity entity) {
        if (entity == null) {
            return;
        }
        // 采购单未挂供应商时，尝试用明细商品的默认供应商回填
        if (StringUtil.isEmpty(entity.getSupplierId()) && entity.getTableItem() != null) {
            for (KcgPurchaseItemEntity item : entity.getTableItem()) {
                if (item == null || StringUtil.isEmpty(item.getProductId())) {
                    continue;
                }
                KcgProductEntity product = productMapper.selectById(item.getProductId());
                if (product != null && StringUtil.isNotEmpty(product.getDefaultSupplierId())) {
                    entity.setSupplierId(product.getDefaultSupplierId());
                    if (StringUtil.isEmpty(entity.getSupplierCode())) {
                        entity.setSupplierCode(product.getDefaultSupplierCode());
                    }
                    if (StringUtil.isEmpty(entity.getSupplierName())
                            || "未指定供应商".equals(entity.getSupplierName())) {
                        entity.setSupplierName(product.getDefaultSupplierName());
                    }
                    break;
                }
            }
        }
        KcgSupplierEntity supplier = findSupplier(entity.getSupplierId(), entity.getSupplierName());
        if (supplier == null) {
            return;
        }
        entity.setSupplierId(supplier.getId());
        if (StringUtil.isEmpty(entity.getSupplierCode())) {
            entity.setSupplierCode(supplier.getSupplierCode());
        }
        if (StringUtil.isEmpty(entity.getSupplierName()) || "未指定供应商".equals(entity.getSupplierName())) {
            entity.setSupplierName(supplier.getSupplierName());
        }
        if (StringUtil.isEmpty(entity.getContractFiles()) && StringUtil.isNotEmpty(supplier.getContractAttach())) {
            entity.setContractFiles(supplier.getContractAttach());
        }
        if (StringUtil.isEmpty(entity.getPayMethod()) && StringUtil.isNotEmpty(supplier.getSettleType())) {
            entity.setPayMethod(supplier.getSettleType());
        }
        entity.setSupplierStatus(supplier.getSupplierStatus());
        entity.setSupplierContactName(supplier.getContactName());
        entity.setSupplierContactPhone(supplier.getContactPhone());
        entity.setSupplierSettleType(supplier.getSettleType());
    }

    /** 创建/更新落库前，把供应商主档编码/名称写回表单 */
    private void applySupplierMaster(KcgPurchaseForm form) {
        if (form == null) {
            return;
        }
        KcgSupplierEntity supplier = findSupplier(form.getSupplierId(), form.getSupplierName());
        if (supplier == null) {
            return;
        }
        form.setSupplierId(supplier.getId());
        form.setSupplierCode(supplier.getSupplierCode());
        form.setSupplierName(supplier.getSupplierName());
        if (StringUtil.isEmpty(form.getPayMethod()) && StringUtil.isNotEmpty(supplier.getSettleType())) {
            form.setPayMethod(supplier.getSettleType());
        }
        if (StringUtil.isEmpty(form.getCurrency()) && StringUtil.isNotEmpty(supplier.getCurrency())) {
            form.setCurrency(supplier.getCurrency());
        }
        if (StringUtil.isEmpty(form.getContractFiles()) && StringUtil.isNotEmpty(supplier.getContractAttach())) {
            form.setContractFiles(supplier.getContractAttach());
        }
    }

    private KcgSupplierEntity findSupplier(String supplierId, String supplierName) {
        if (StringUtil.isNotEmpty(supplierId)
                && !"unknown".equals(supplierId)
                && !"null".equalsIgnoreCase(supplierId)) {
            KcgSupplierEntity byId = supplierMapper.selectById(supplierId);
            if (byId != null) {
                return byId;
            }
        }
        if (StringUtil.isNotEmpty(supplierName)
                && !"未指定供应商".equals(supplierName)
                && !"null".equalsIgnoreCase(supplierName)) {
            QueryWrapper<KcgSupplierEntity> qw = new QueryWrapper<>();
            qw.eq("supplierName", supplierName).last("LIMIT 1");
            return supplierMapper.selectOne(qw);
        }
        return null;
    }

    private static <T> T copyBean(Object source, Class<T> clazz) {
        String json = JSON.toJSONString(source, "yyyy-MM-dd HH:mm:ss", JSONWriter.Feature.WriteMapNullValue);
        return JSON.parseObject(json, clazz, "yyyy-MM-dd HH:mm:ss");
    }

    @Override
    @DSTransactional
    public void create(KcgPurchaseForm form) {
        applySupplierMaster(form);
        // 建单即回填缺失单价，保证生成后就有采购数量/金额
        backfillMissingPricesOnModels(form.getTableItem());
        KcgPurchaseEntity entity = copyBean(form, KcgPurchaseEntity.class);
        entity.setId(RandomUtil.uuId());
        fillDefaults(entity, true);
        recalcTotals(entity, form.getTableItem());
        Date now = new Date();
        entity.setCreatorTime(now);
        entity.setCreatorUserId(UserProvider.getLoginUserId());
        deductLines(form.getTableItem(), form.getWarehouse());
        this.save(entity);
        saveChildren(entity.getId(), form, false);
        addLog(entity.getId(), "draft", "创建采购草稿", null);
    }

    @Override
    @DSTransactional
    public void update(String id, KcgPurchaseForm form) {
        KcgPurchaseEntity db = this.getById(id);
        if (db == null) {
            return;
        }
        // 草稿与待审批允许编辑业务字段（待审批编辑后退回草稿重新提交）
        if (!"draft".equals(db.getPoStatus()) && !"approving".equals(db.getPoStatus())) {
            throw new IllegalArgumentException("仅草稿/待审批状态的采购单可编辑");
        }
        String keepPoNo = db.getPoNo();
        // 保存草稿时同样回填缺失单价，保证数量/金额始终有值
        backfillMissingPricesOnModels(form.getTableItem());
        KcgPurchaseEntity entity = copyBean(form, KcgPurchaseEntity.class);
        entity.setId(id);
        entity.setPoNo(keepPoNo);
        entity.setPoStatus("draft");
        entity.setPoProgress("draft");
        fillDefaults(entity, false);
        recalcTotals(entity, form.getTableItem());
        entity.setLastModifyTime(new Date());
        entity.setLastModifyUserId(UserProvider.getLoginUserId());
        this.updateById(entity);
        // 更新时保留审批日志，不覆盖 tableLog；先归还旧明细库存再按新明细扣减
        restoreOrderStock(id);
        saveChildren(id, form, true);
        deductLines(form.getTableItem(), form.getWarehouse());
        addLog(id, "other", "更新采购草稿", entity.getBuyerName());
    }

    @Override
    @DSTransactional
    public void delete(String id) {
        restoreOrderStock(id);
        deleteChildren(id, false);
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

    /**
     * 原子扣减商品可售库存（mt_kcg_product.availableStock，前端展示与下单门禁同一来源）。
     * UPDATE 带 availableStock >= qty 条件，并发下只有一行能扣减成功，其余回滚抛错，不会超卖。
     * allowNegativeStock=1 的商品不做门禁，直接扣减（可为负）。
     * 同一事务内同步扣减仓库实物库存（尽力而为，不卡单）。
     */
    private void deductStock(String productId, String productName, String warehouse, BigDecimal qty) {
        if (StringUtil.isEmpty(productId) || qty == null || qty.compareTo(BigDecimal.ZERO) <= 0) {
            return;
        }
        String name = StringUtil.isEmpty(productName) ? productId : productName;
        KcgProductEntity p = productMapper.selectById(productId);
        if (p == null) {
            throw new IllegalArgumentException("商品[" + name + "]不存在");
        }
        boolean allowNeg = p.getAllowNegativeStock() != null && p.getAllowNegativeStock() == 1;
        String num = qty.stripTrailingZeros().toPlainString();
        LambdaUpdateWrapper<KcgProductEntity> uw = new LambdaUpdateWrapper<>();
        uw.eq(KcgProductEntity::getId, productId);
        if (!allowNeg) {
            uw.ge(KcgProductEntity::getAvailableStock, qty);
        }
        uw.setSql("availableStock = availableStock - " + num);
        int n = productMapper.update(null, uw);
        if (n == 0 && !allowNeg) {
            throw new IllegalArgumentException("商品[" + name + "]库存不足，无法下单");
        }
        if (n == 0) {
            throw new IllegalArgumentException("商品[" + name + "]库存不足（多人同时下单），请刷新后重试");
        }
        adjustWarehouseStock(productId, warehouse, qty.negate());
    }

    private void deductLines(List<KcgPurchaseItemModel> lines, String defaultWarehouse) {
        if (lines == null) {
            return;
        }
        for (KcgPurchaseItemModel l : lines) {
            if (l == null || StringUtil.isEmpty(l.getProductId())) {
                continue;
            }
            BigDecimal qty = l.getQty() == null ? BigDecimal.ZERO : l.getQty();
            if (qty.compareTo(BigDecimal.ZERO) <= 0) {
                continue;
            }
            String wh = StringUtil.isNotEmpty(l.getTargetWarehouse()) ? l.getTargetWarehouse() : defaultWarehouse;
            deductStock(l.getProductId(), l.getProductName(), wh, qty);
        }
    }

    /** 同步增减仓库实物库存（尽力而为：无仓库行则跳过，异常不抛，不影响主单据） */
    private void adjustWarehouseStock(String productId, String warehouse, BigDecimal delta) {
        try {
            if (StringUtil.isEmpty(productId) || delta == null || delta.compareTo(BigDecimal.ZERO) == 0) {
                return;
            }
            QueryWrapper<KcgProductWarehouseEntity> qw = new QueryWrapper<>();
            qw.eq("f_foreign_id", productId);
            if (StringUtil.isNotEmpty(warehouse)) {
                qw.eq("warehouseName", warehouse);
            }
            qw.orderByDesc("actualStock").last("limit 1");
            KcgProductWarehouseEntity row = warehouseMapper.selectOne(qw);
            if (row == null) {
                return;
            }
            UpdateWrapper<KcgProductWarehouseEntity> uw = new UpdateWrapper<>();
            uw.eq("f_id", row.getId());
            String op = delta.compareTo(BigDecimal.ZERO) > 0 ? "+" : "-";
            uw.setSql("actualStock = actualStock " + op + " " + delta.abs().stripTrailingZeros().toPlainString());
            warehouseMapper.update(null, uw);
        } catch (Exception ignored) {
            // 仓库同步失败不阻断主流程
        }
    }

    private void restoreStock(String productId, String warehouse, BigDecimal qty) {
        if (StringUtil.isEmpty(productId) || qty == null || qty.compareTo(BigDecimal.ZERO) <= 0) {
            return;
        }
        LambdaUpdateWrapper<KcgProductEntity> uw = new LambdaUpdateWrapper<>();
        uw.eq(KcgProductEntity::getId, productId);
        uw.setSql("availableStock = availableStock + " + qty.stripTrailingZeros().toPlainString());
        productMapper.update(null, uw);
        adjustWarehouseStock(productId, warehouse, qty);
    }

        /**
     * 回填缺失单价：明细单价为 null/0 时按商品档案价格链
     * （采购价→售价→批发价→成本价）回填并持久化，老坏单也能继续提交。
     */
    private void backfillMissingPrices(List<KcgPurchaseItemEntity> lines) {
        if (lines == null) {
            return;
        }
        for (KcgPurchaseItemEntity l : lines) {
            if (l == null || StringUtil.isEmpty(l.getProductId())) {
                continue;
            }
            if (l.getUnitPrice() != null && l.getUnitPrice().compareTo(BigDecimal.ZERO) > 0) {
                continue;
            }
            KcgProductEntity product = productMapper.selectById(l.getProductId());
            if (product == null) {
                continue;
            }
            BigDecimal price = firstPositive(product.getPurchasePrice(), product.getSalePrice(),
                    product.getWholesalePrice(), product.getCostPrice());
            if (price == null) {
                continue;
            }
            BigDecimal qty = l.getQty() == null ? BigDecimal.ZERO : l.getQty();
            l.setUnitPrice(price);
            l.setLineAmount(qty.multiply(price).setScale(2, RoundingMode.HALF_UP));
            itemMapper.updateById(l);
        }
    }

    /**
     * 建单阶段回填明细单价（尚未入库，只改内存中的 Model）。
     */
    private void backfillMissingPricesOnModels(List<KcgPurchaseItemModel> lines) {
        if (lines == null) {
            return;
        }
        for (KcgPurchaseItemModel l : lines) {
            if (l == null || StringUtil.isEmpty(l.getProductId())) {
                continue;
            }
            if (l.getUnitPrice() != null && l.getUnitPrice().compareTo(BigDecimal.ZERO) > 0) {
                continue;
            }
            KcgProductEntity product = productMapper.selectById(l.getProductId());
            if (product == null) {
                continue;
            }
            BigDecimal price = firstPositive(product.getPurchasePrice(), product.getSalePrice(),
                    product.getWholesalePrice(), product.getCostPrice());
            if (price == null) {
                continue;
            }
            BigDecimal qty = l.getQty() == null ? BigDecimal.ZERO : l.getQty();
            l.setUnitPrice(price);
            l.setLineAmount(qty.multiply(price).setScale(2, RoundingMode.HALF_UP));
        }
    }

    /**
     * 主表数量/金额/商品摘要缺失时，按明细重算并写回实体（调用方负责落库）。
     * @return 是否发生了回填
     */
    private boolean healTotalsIfMissing(KcgPurchaseEntity entity) {
        if (entity == null || StringUtil.isEmpty(entity.getId())) {
            return false;
        }
        boolean needHeal = entity.getTotalQty() == null
                || entity.getTotalAmount() == null
                || entity.getGoodsAmount() == null
                || StringUtil.isEmpty(entity.getProductSummary());
        if (!needHeal) {
            return false;
        }
        List<KcgPurchaseItemEntity> lines = entity.getTableItem();
        if (lines == null) {
            lines = itemMapper.listByForeignId(entity.getId());
        }
        if (lines == null || lines.isEmpty()) {
            return false;
        }
        List<KcgPurchaseItemModel> models = new ArrayList<>(lines.size());
        for (KcgPurchaseItemEntity line : lines) {
            if (line != null) {
                models.add(copyBean(line, KcgPurchaseItemModel.class));
            }
        }
        backfillMissingPricesOnModels(models);
        recalcTotals(entity, models);
        return true;
    }

    private BigDecimal firstPositive(BigDecimal... vals) {
        if (vals == null) {
            return null;
        }
        for (BigDecimal v : vals) {
            if (v != null && v.compareTo(BigDecimal.ZERO) > 0) {
                return v;
            }
        }
        return null;
    }

    /** 整单库存归还：删除 / 作废 / 改单前先把旧明细占用的库存加回去 */
    private void restoreOrderStock(String poId) {
        if (StringUtil.isEmpty(poId)) {
            return;
        }
        QueryWrapper<KcgPurchaseItemEntity> qw = new QueryWrapper<>();
        qw.eq("f_foreign_id", poId);
        List<KcgPurchaseItemEntity> olds = itemMapper.selectList(qw);
        if (olds == null) {
            return;
        }
        for (KcgPurchaseItemEntity l : olds) {
            if (l == null || l.getQty() == null || l.getQty().compareTo(BigDecimal.ZERO) <= 0) {
                continue;
            }
            restoreStock(l.getProductId(), l.getTargetWarehouse(), l.getQty());
        }
    }

    @Override
    @DSTransactional
    public Map<String, Object> createFromCart(KcgPurchaseCartForm form) {
        if (form == null || form.getItems() == null || form.getItems().isEmpty()) {
            throw new IllegalArgumentException("请先选择商品");
        }
        List<KcgPurchaseItemModel> items = new ArrayList<>();
        String supplierId = null;
        String supplierCode = null;
        String supplierName = null;
        for (KcgPurchaseCartForm.CartItem cartItem : form.getItems()) {
            if (cartItem == null || StringUtil.isEmpty(cartItem.getProductId())) {
                continue;
            }
            BigDecimal qty = cartItem.getQty() == null ? BigDecimal.ZERO : cartItem.getQty();
            if (qty.compareTo(BigDecimal.ZERO) <= 0) {
                continue;
            }
            KcgProductEntity product = productMapper.selectById(cartItem.getProductId());
            if (product == null) {
                continue;
            }
            if (supplierId == null && StringUtil.isNotEmpty(product.getDefaultSupplierId())) {
                supplierId = product.getDefaultSupplierId();
                supplierCode = product.getDefaultSupplierCode();
                supplierName = product.getDefaultSupplierName();
            }
            BigDecimal price = product.getPurchasePrice();
            if (price == null && cartItem.getSalePrice() != null) {
                price = cartItem.getSalePrice();
            }
            if (price == null) {
                price = product.getSalePrice();
            }
            if (price == null) {
                price = product.getWholesalePrice();
            }
            if (price == null) {
                price = product.getCostPrice();
            }
            if (price == null) {
                price = BigDecimal.ZERO;
            }
            KcgPurchaseItemModel line = new KcgPurchaseItemModel();
            line.setProductId(product.getId());
            line.setSkuCode(product.getSkuCode());
            line.setProductName(product.getProductName());
            line.setProductNameEn(product.getProductNameEn());
            line.setUpcCode(product.getBarcode());
            line.setSpecModel(product.getSpecModel());
            line.setBaseUnit(StringUtil.isNotEmpty(product.getPurchaseUnit()) ? product.getPurchaseUnit()
                    : (StringUtil.isNotEmpty(product.getSalesUnit()) ? product.getSalesUnit() : "箱"));
            line.setQty(qty);
            line.setUnitPrice(price);
            line.setTaxRate(product.getTaxRate());
            line.setLineAmount(qty.multiply(price).setScale(2, RoundingMode.HALF_UP));
            line.setReceivedQty(BigDecimal.ZERO);
            line.setSuggestQty(qty);
            line.setDemandQty(qty);
            items.add(line);
        }
        if (items.isEmpty()) {
            throw new IllegalArgumentException("有效商品明细为空");
        }
        deductLines(items, null);

        KcgPurchaseForm poForm = new KcgPurchaseForm();
        poForm.setPoOrg("KCG供应链");
        poForm.setPoType("normal");
        poForm.setPoScene("direct");
        poForm.setPurchaseType("domestic");
        poForm.setSourceType("cart");
        poForm.setSupplierId(supplierId);
        poForm.setSupplierCode(supplierCode);
        poForm.setSupplierName(supplierName);
        // 规则：购物车建单后从供应商主档补齐编码/名称/账期
        applySupplierMaster(poForm);
        try {
            var user = UserProvider.getUser();
            if (user != null && StringUtil.isNotEmpty(user.getUserName())) {
                poForm.setBuyerName(user.getUserName());
            }
        } catch (Exception ignored) {
            // ignore
        }
        poForm.setOrderDate(new Date());
        // 默认交货日：+14 天；默认目标仓与选品页一致
        poForm.setExpectArriveDate(new Date(System.currentTimeMillis() + 14L * 24 * 60 * 60 * 1000));
        poForm.setWarehouse("美国新泽西仓");
        poForm.setCurrency("CNY");
        poForm.setPayMethod("月结30天");
        poForm.setWarehouse("美国新泽西仓");
        poForm.setPoStatus("draft");
        poForm.setPoProgress("draft");
        poForm.setApproveThreshold(new BigDecimal("50000"));
        poForm.setNeedApprove(0);
        poForm.setApproveResult("pending");
        poForm.setSettleStatus("unsettle");
        poForm.setPayStatus("unpaid");
        poForm.setReceiveStatus("pending");
        poForm.setQcStatus("pending");
        poForm.setShipStatus("unshipped");
        poForm.setRemark("选品购物车创建，待补齐客户门店与费用后提交审批");
        poForm.setTableItem(items);

        // 建单即回填缺失单价并汇总，生成后列表即可显示数量/金额
        backfillMissingPricesOnModels(items);
        KcgPurchaseEntity entity = copyBean(poForm, KcgPurchaseEntity.class);
        entity.setId(RandomUtil.uuId());
        fillDefaults(entity, true);
        recalcTotals(entity, items);
        Date now = new Date();
        entity.setCreatorTime(now);
        entity.setCreatorUserId(UserProvider.getLoginUserId());
        this.save(entity);
        saveChildren(entity.getId(), poForm, false);
        addLog(entity.getId(), "draft", "选品创建采购草稿", entity.getBuyerName());

        Map<String, Object> result = new HashMap<>(4);
        result.put("id", entity.getId());
        result.put("poNo", entity.getPoNo());
        return result;
    }

    @Override
    @DSTransactional
    public Map<String, Object> replenish(String id, KcgPurchaseForm form) {
        KcgPurchaseEntity origin = getInfo(id);
        if (origin == null) {
            throw new IllegalArgumentException("原采购单不存在");
        }
        KcgPurchaseForm poForm = form != null ? form : new KcgPurchaseForm();
        if (poForm.getTableItem() == null || poForm.getTableItem().isEmpty()) {
            List<KcgPurchaseItemModel> copied = new ArrayList<>();
            if (origin.getTableItem() != null) {
                for (KcgPurchaseItemEntity item : origin.getTableItem()) {
                    copied.add(copyBean(item, KcgPurchaseItemModel.class));
                }
            }
            poForm.setTableItem(copied);
        }
        if (StringUtil.isEmpty(poForm.getSupplierId())) {
            poForm.setSupplierId(origin.getSupplierId());
            poForm.setSupplierCode(origin.getSupplierCode());
            poForm.setSupplierName(origin.getSupplierName());
        }
        if (StringUtil.isEmpty(poForm.getWarehouse())) {
            poForm.setWarehouse(origin.getWarehouse());
        }
        if (StringUtil.isEmpty(poForm.getCurrency())) {
            poForm.setCurrency(origin.getCurrency());
        }
        if (StringUtil.isEmpty(poForm.getPayMethod())) {
            poForm.setPayMethod(origin.getPayMethod());
        }
        if (StringUtil.isEmpty(poForm.getBuyerName())) {
            poForm.setBuyerName(origin.getBuyerName());
        }
        if (StringUtil.isEmpty(poForm.getPurchaseType())) {
            poForm.setPurchaseType(StringUtil.isNotEmpty(origin.getPurchaseType()) ? origin.getPurchaseType() : "domestic");
        }
        poForm.setPoOrg(StringUtil.isNotEmpty(poForm.getPoOrg()) ? poForm.getPoOrg() : origin.getPoOrg());
        poForm.setPoType("replenish");
        poForm.setPoScene(StringUtil.isNotEmpty(poForm.getPoScene()) ? poForm.getPoScene() : "safety");
        poForm.setSourceType("replenish");
        poForm.setSourceNo(origin.getPoNo());
        poForm.setOriginPoId(origin.getId());
        poForm.setOriginPoNo(origin.getPoNo());
        poForm.setOrderDate(new Date());
        // 校验明细数量
        boolean hasQty = false;
        if (poForm.getTableItem() != null) {
            for (KcgPurchaseItemModel it : poForm.getTableItem()) {
                if (it != null && it.getQty() != null && it.getQty().compareTo(BigDecimal.ZERO) > 0) {
                    hasQty = true;
                    break;
                }
            }
        }
        if (!hasQty) {
            throw new IllegalArgumentException("补货商品数量必须大于 0");
        }
        deductLines(poForm.getTableItem(), poForm.getWarehouse());
        boolean submit = "approving".equals(poForm.getPoStatus());
        poForm.setPoStatus(submit ? "approving" : "draft");
        poForm.setPoProgress(poForm.getPoStatus());
        poForm.setNeedApprove(submit ? 1 : 0);
        poForm.setApproveResult("pending");
        poForm.setSettleStatus("unsettle");
        poForm.setPayStatus("unpaid");
        poForm.setReceiveStatus("pending");
        poForm.setQcStatus("pending");
        poForm.setShipStatus("unshipped");
        poForm.setPaidAmount(BigDecimal.ZERO);
        poForm.setShipDate(null);
        poForm.setTrackingNo(null);
        poForm.setFirstLegNo(null);
        poForm.setCurrentNode(null);
        // 补货单不继承原单付款/附件日志，由前端显式传入门店与明细
        poForm.setTablePay(null);
        poForm.setTableAttach(null);
        poForm.setTableLog(null);

        // 补货建单同样回填单价后再汇总
        backfillMissingPricesOnModels(poForm.getTableItem());
        KcgPurchaseEntity entity = copyBean(poForm, KcgPurchaseEntity.class);
        entity.setId(RandomUtil.uuId());
        entity.setPoNo(null);
        fillDefaults(entity, true);
        recalcTotals(entity, poForm.getTableItem());
        // 超过阈值自动标记需审批
        if (entity.getTotalAmount() != null && entity.getApproveThreshold() != null
                && entity.getTotalAmount().compareTo(entity.getApproveThreshold()) >= 0) {
            entity.setNeedApprove(1);
        }
        Date now = new Date();
        entity.setCreatorTime(now);
        entity.setCreatorUserId(UserProvider.getLoginUserId());
        this.save(entity);
        saveChildren(entity.getId(), poForm, false);
        addLog(entity.getId(), "draft", "由订单补货生成，原单 " + origin.getPoNo() + " 不变", entity.getBuyerName());
        if (submit) {
            addLog(entity.getId(), "submit", "确认并提交审批", entity.getBuyerName());
        }

        Map<String, Object> result = new HashMap<>(4);
        result.put("id", entity.getId());
        result.put("poNo", entity.getPoNo());
        return result;
    }

    @Override
    @DSTransactional
    public void submitApprove(String id) {
        KcgPurchaseEntity entity = getInfo(id);
        if (entity == null) {
            throw new IllegalArgumentException("采购单不存在");
        }
        if (!"draft".equals(entity.getPoStatus())) {
            throw new IllegalArgumentException("仅草稿可提交审批");
        }
        if (entity.getTableItem() == null || entity.getTableItem().isEmpty()) {
            throw new IllegalArgumentException("采购明细为空，无法提交审批");
        }
        // 提交前按明细重算金额，并把单价为 0 的行按商品档案回填，避免脏数据卡死
        backfillMissingPrices(entity.getTableItem());
        List<KcgPurchaseItemModel> models = new ArrayList<>();
        for (KcgPurchaseItemEntity l : entity.getTableItem()) {
            if (l != null) {
                models.add(copyBean(l, KcgPurchaseItemModel.class));
            }
        }
        // 与建单口径一致：货款 + 费用写入 totalAmount，同时带上商品摘要等汇总字段
        recalcTotals(entity, models);
        if (entity.getGoodsAmount() == null || entity.getGoodsAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("采购金额为 0，请先在商品档案中维护采购单价");
        }
        entity.setPoStatus("approving");
        entity.setPoProgress("approving");
        entity.setNeedApprove(1);
        entity.setApproveResult("pending");
        entity.setLastModifyTime(new Date());
        entity.setLastModifyUserId(UserProvider.getLoginUserId());
        this.updateById(entity);
        addLog(id, "submit", "提交审批", entity.getBuyerName());
    }

    @Override
    @DSTransactional
    public void approvePass(String id) {
        KcgPurchaseEntity entity = this.getById(id);
        if (entity == null) {
            throw new IllegalArgumentException("采购单不存在");
        }
        if (!"approving".equals(entity.getPoStatus())) {
            throw new IllegalArgumentException("仅待审批状态可通过审批");
        }
        String buyer = entity.getBuyerName();
        try {
            var user = UserProvider.getUser();
            if (user != null && StringUtil.isNotEmpty(user.getUserName())) {
                buyer = user.getUserName();
            }
        } catch (Exception ignored) {
            // ignore
        }
        entity.setPoStatus("toShip");
        entity.setPoProgress("toShip");
        entity.setApproveResult("passed");
        entity.setApproverName(buyer);
        entity.setApproveDate(new Date());
        entity.setLastModifyTime(new Date());
        entity.setLastModifyUserId(UserProvider.getLoginUserId());
        this.updateById(entity);
        addLog(id, "approve_sup", "审批通过，进入待发货", buyer);
        addLog(id, "place", "采购下单", buyer);
    }

    @Override
    @DSTransactional
    public void invalidate(String id) {
        KcgPurchaseEntity entity = this.getById(id);
        if (entity == null) {
            throw new IllegalArgumentException("采购单不存在");
        }
        if (!"draft".equals(entity.getPoStatus()) && !"approving".equals(entity.getPoStatus())) {
            throw new IllegalArgumentException("仅草稿或待审批可作废");
        }
        entity.setPoStatus("closed");
        entity.setPoProgress("closed");
        entity.setLastModifyTime(new Date());
        entity.setLastModifyUserId(UserProvider.getLoginUserId());
        restoreOrderStock(id);
        this.updateById(entity);
        addLog(id, "close", "作废采购单", entity.getBuyerName());
    }

    @Override
    @DSTransactional
    public void markShip(String id, Map<String, Object> body) {
        KcgPurchaseEntity entity = this.getById(id);
        if (entity == null) {
            throw new IllegalArgumentException("采购单不存在");
        }
        if (!"toShip".equals(entity.getPoStatus())) {
            throw new IllegalArgumentException("仅待发货状态可确认发货");
        }
        String shipNo = mapStr(body, "trackingNo", "domesticTrackingNo", "shipNo");
        if (StringUtil.isEmpty(shipNo)) {
            throw new IllegalArgumentException("请填写发货单号");
        }
        String carrier = mapStr(body, "carrier");
        Date now = new Date();
        entity.setPoStatus("shipping");
        entity.setPoProgress("shipping");
        entity.setShipStatus("shipped");
        entity.setShipDate(now);
        entity.setTrackingNo(shipNo);
        entity.setDomesticTrackingNo(shipNo);
        if (StringUtil.isNotEmpty(carrier)) {
            entity.setCarrier(carrier);
        }
        entity.setCurrentNode("国内在途");
        entity.setLastModifyTime(now);
        entity.setLastModifyUserId(UserProvider.getLoginUserId());
        this.updateById(entity);
        addLog(id, "ship", "供应商发货，发货单号 " + shipNo + "，进入国内在途", operatorName(entity));
    }

    @Override
    @DSTransactional
    public void markArriveDomestic(String id) {
        KcgPurchaseEntity entity = this.getById(id);
        if (entity == null) {
            throw new IllegalArgumentException("采购单不存在");
        }
        if (!"shipping".equals(entity.getPoStatus())) {
            throw new IllegalArgumentException("仅国内在途状态可确认到达国内仓库");
        }
        Date now = new Date();
        // 国内采购：到达国内仓后直接进入待收货（不再走头程/国外仓）
        entity.setPoStatus("toReceive");
        entity.setPoProgress("toReceive");
        entity.setReceiveStatus("pending");
        entity.setCurrentNode("已到国内仓");
        entity.setActualArriveDate(now);
        entity.setLastModifyTime(now);
        entity.setLastModifyUserId(UserProvider.getLoginUserId());
        this.updateById(entity);
        addLog(id, "arrive_cn", "货物到达国内仓库，进入待收货", operatorName(entity));
    }

    @Override
    @DSTransactional
    public void markFirstLeg(String id, Map<String, Object> body) {
        KcgPurchaseEntity entity = this.getById(id);
        if (entity == null) {
            throw new IllegalArgumentException("采购单不存在");
        }
        if (!"domesticArrived".equals(entity.getPoStatus())) {
            throw new IllegalArgumentException("仅已到国内仓状态可填写头程并发运");
        }
        String firstLegNo = mapStr(body, "firstLegNo");
        String waybillNo = mapStr(body, "waybillNo", "blNo");
        String shipMethod = mapStr(body, "shipMethod");
        String overseasWh = mapStr(body, "warehouse", "overseasWarehouse");
        String overseasWhId = mapStr(body, "overseasWarehouseId");
        BigDecimal fee = mapDecimal(body, "firstLegFee");
        if (StringUtil.isEmpty(firstLegNo)) {
            throw new IllegalArgumentException("请填写头程单号");
        }
        if (StringUtil.isEmpty(waybillNo)) {
            throw new IllegalArgumentException("请填写运单号");
        }
        if (StringUtil.isEmpty(shipMethod)) {
            throw new IllegalArgumentException("请选择运输方式");
        }
        if (StringUtil.isEmpty(overseasWh)) {
            throw new IllegalArgumentException("请选择国外仓库");
        }
        if (fee == null) {
            throw new IllegalArgumentException("请填写头程费用");
        }
        if (fee.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("头程费用不能为负数");
        }
        Date now = new Date();
        entity.setPoStatus("firstLeg");
        entity.setPoProgress("firstLeg");
        entity.setFirstLegStatus("transit");
        entity.setFirstLegNo(firstLegNo);
        entity.setBlNo(waybillNo);
        entity.setShipMethod(shipMethod);
        entity.setWarehouse(overseasWh);
        if (StringUtil.isNotEmpty(overseasWhId)) {
            entity.setOverseasWarehouseId(overseasWhId);
        } else {
            try {
                QueryWrapper<KcgWarehouseEntity> qw = new QueryWrapper<>();
                qw.eq("whName", overseasWh).eq("regionType", "overseas").last("limit 1");
                KcgWarehouseEntity wh = kcgWarehouseMapper.selectOne(qw);
                if (wh != null) {
                    entity.setOverseasWarehouseId(wh.getId());
                }
            } catch (Exception ignored) {
                // ignore
            }
        }
        entity.setFirstLegFee(fee.setScale(2, RoundingMode.HALF_UP));
        entity.setCurrentNode("头程运输中");
        entity.setLastModifyTime(now);
        entity.setLastModifyUserId(UserProvider.getLoginUserId());
        this.updateById(entity);
        addLog(id, "first_leg",
                "头程发运，头程单号 " + firstLegNo + "，运单号 " + waybillNo
                        + "，运输方式 " + shipMethod + "，国外仓 " + overseasWh
                        + "，费用 " + fee.setScale(2, RoundingMode.HALF_UP),
                operatorName(entity));
    }

    @Override
    @DSTransactional
    public void markArrive(String id) {
        KcgPurchaseEntity entity = this.getById(id);
        if (entity == null) {
            throw new IllegalArgumentException("采购单不存在");
        }
        if (!"firstLeg".equals(entity.getPoStatus())) {
            throw new IllegalArgumentException("仅头程运输中可确认到达国外仓库");
        }
        Date now = new Date();
        entity.setPoStatus("toReceive");
        entity.setPoProgress("toReceive");
        entity.setReceiveStatus("pending");
        entity.setFirstLegStatus("arrived");
        entity.setCurrentNode("已到国外仓");
        entity.setActualArriveDate(now);
        entity.setLastModifyTime(now);
        entity.setLastModifyUserId(UserProvider.getLoginUserId());
        this.updateById(entity);
        addLog(id, "arrive_us", "货物到达国外仓库，进入待收货", operatorName(entity));
    }

    @Override
    @DSTransactional
    public Map<String, Object> markReceive(String id, Map<String, Object> body) {
        KcgPurchaseEntity entity = getInfo(id);
        if (entity == null) {
            throw new IllegalArgumentException("采购单不存在");
        }
        // domesticArrived：历史「已到国内仓」状态，国内流程下等同待收货
        if (!"toReceive".equals(entity.getPoStatus())
                && !"partial".equals(entity.getPoStatus())
                && !"domesticArrived".equals(entity.getPoStatus())) {
            throw new IllegalArgumentException("仅待收货状态可确认收货完成");
        }
        List<KcgPurchaseItemEntity> items = entity.getTableItem();
        if (items == null || items.isEmpty()) {
            items = itemMapper.listByForeignId(id);
            entity.setTableItem(items);
        }
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("采购明细为空，无法收货");
        }

        applyReceiveQtyPatches(items, body);

        BigDecimal intactTotal = BigDecimal.ZERO;
        BigDecimal damageTotal = BigDecimal.ZERO;
        BigDecimal lostTotal = BigDecimal.ZERO;
        List<KcgInboundExceptionLineEntity> excLines = new ArrayList<>();
        for (KcgPurchaseItemEntity item : items) {
            BigDecimal expect = item.getQty() != null ? item.getQty() : BigDecimal.ZERO;
            BigDecimal intact = item.getIntactQty() != null ? item.getIntactQty() : expect;
            BigDecimal damage = item.getDamageQty() != null ? item.getDamageQty() : BigDecimal.ZERO;
            BigDecimal lost = item.getLostQty() != null ? item.getLostQty() : BigDecimal.ZERO;
            validateQtyTriple(expect, intact, damage, lost, item.getProductName());
            item.setIntactQty(intact);
            item.setDamageQty(damage);
            item.setLostQty(lost);
            item.setReceivedQty(intact);
            itemMapper.updateById(item);
            intactTotal = intactTotal.add(intact);
            damageTotal = damageTotal.add(damage);
            lostTotal = lostTotal.add(lost);
            if (damage.compareTo(BigDecimal.ZERO) > 0 || lost.compareTo(BigDecimal.ZERO) > 0) {
                KcgInboundExceptionLineEntity el = new KcgInboundExceptionLineEntity();
                el.setProductId(item.getProductId());
                el.setSkuCode(item.getSkuCode());
                el.setProductName(item.getProductName());
                el.setExpectQty(expect);
                el.setIntactQty(intact);
                el.setDamageQty(damage);
                el.setLostQty(lost);
                el.setResponsibility(extractLineResponsibility(body, item.getId()));
                el.setReasonRemark(extractLineReason(body, item.getId()));
                excLines.add(el);
            }
        }

        Date now = new Date();
        BigDecimal diff = damageTotal.add(lostTotal);
        entity.setPoStatus("done");
        entity.setPoProgress("done");
        entity.setReceiveStatus("received");
        entity.setReceivedQtyTotal(intactTotal);
        entity.setDiffQty(diff);
        entity.setQcStatus(diff.compareTo(BigDecimal.ZERO) > 0 ? "exception" : "passed");
        entity.setCurrentNode("已完成");
        entity.setLastModifyTime(now);
        entity.setLastModifyUserId(UserProvider.getLoginUserId());
        this.updateById(entity);
        String receiveMsg = diff.compareTo(BigDecimal.ZERO) > 0
                ? "仓库收货完成（完好" + intactTotal + "，破损" + damageTotal + "，丢件" + lostTotal + "）"
                : "仓库收货完成";
        addLog(id, "receive", receiveMsg, entity.getBuyerName());
        addLog(id, "done", "采购单已完成", entity.getBuyerName());

        // 仅完好入可售库存
        kcgOverseasStockService.receiveFromPurchase(entity, items);
        kcgDomesticStockService.receiveFromPurchase(entity, items);

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("id", entity.getId());
        result.put("poNo", entity.getPoNo());
        result.put("intactQtyTotal", intactTotal);
        result.put("damageQtyTotal", damageTotal);
        result.put("lostQtyTotal", lostTotal);
        result.put("diffQty", diff);

        if (!excLines.isEmpty()) {
            String whCode = StringUtil.isNotEmpty(entity.getDomesticWarehouseId())
                    ? entity.getDomesticWarehouseId() : entity.getConsolWarehouse();
            String whName = entity.getWarehouse();
            KcgInboundExceptionEntity exc = kcgInboundExceptionService.createFromInbound(
                    "purchase", entity.getId(), entity.getPoNo(),
                    null, null, whCode, whName, excLines, "采购收货异常");
            if (exc != null) {
                result.put("exceptionId", exc.getId());
                result.put("exceptionNo", exc.getExceptionNo());
                addLog(id, "exception", "已生成入库异常单 " + exc.getExceptionNo(), entity.getBuyerName());
            }
        }
        return result;
    }

    private void applyReceiveQtyPatches(List<KcgPurchaseItemEntity> items, Map<String, Object> body) {
        Map<String, Map<?, ?>> byId = new HashMap<>();
        if (body != null && body.get("lines") instanceof List) {
            for (Object o : (List<?>) body.get("lines")) {
                if (o instanceof Map) {
                    Map<?, ?> m = (Map<?, ?>) o;
                    Object lid = m.get("id");
                    if (lid != null) {
                        byId.put(String.valueOf(lid), m);
                    }
                }
            }
        }
        for (KcgPurchaseItemEntity item : items) {
            Map<?, ?> patch = byId.get(item.getId());
            BigDecimal expect = item.getQty() != null ? item.getQty() : BigDecimal.ZERO;
            if (patch != null) {
                if (patch.containsKey("intactQty")) {
                    item.setIntactQty(toBd(patch.get("intactQty")));
                }
                if (patch.containsKey("damageQty")) {
                    item.setDamageQty(toBd(patch.get("damageQty")));
                }
                if (patch.containsKey("lostQty")) {
                    item.setLostQty(toBd(patch.get("lostQty")));
                }
            }
            if (item.getIntactQty() == null && item.getDamageQty() == null && item.getLostQty() == null) {
                item.setIntactQty(expect);
                item.setDamageQty(BigDecimal.ZERO);
                item.setLostQty(BigDecimal.ZERO);
            } else {
                if (item.getIntactQty() == null) {
                    item.setIntactQty(BigDecimal.ZERO);
                }
                if (item.getDamageQty() == null) {
                    item.setDamageQty(BigDecimal.ZERO);
                }
                if (item.getLostQty() == null) {
                    item.setLostQty(BigDecimal.ZERO);
                }
            }
        }
    }

    private static void validateQtyTriple(BigDecimal expect, BigDecimal intact, BigDecimal damage, BigDecimal lost,
                                          String name) {
        if (intact.compareTo(BigDecimal.ZERO) < 0 || damage.compareTo(BigDecimal.ZERO) < 0
                || lost.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("完好/破损/丢件数量不能为负：" + name);
        }
        if (!isWhole(intact) || !isWhole(damage) || !isWhole(lost)) {
            throw new IllegalArgumentException("完好/破损/丢件数量必须为整数件：" + name);
        }
        if (intact.add(damage).add(lost).compareTo(expect) != 0) {
            throw new IllegalArgumentException("完好+破损+丢件必须等于应收数量：" + name
                    + "（应收" + expect + "）");
        }
    }

    private static boolean isWhole(BigDecimal v) {
        return v != null && v.stripTrailingZeros().scale() <= 0;
    }

    private static String extractLineResponsibility(Map<String, Object> body, String itemId) {
        Map<?, ?> patch = findLinePatch(body, itemId);
        if (patch != null && patch.get("responsibility") != null) {
            return String.valueOf(patch.get("responsibility"));
        }
        return "unknown";
    }

    private static String extractLineReason(Map<String, Object> body, String itemId) {
        Map<?, ?> patch = findLinePatch(body, itemId);
        if (patch != null && patch.get("reasonRemark") != null) {
            return String.valueOf(patch.get("reasonRemark"));
        }
        return null;
    }

    private static Map<?, ?> findLinePatch(Map<String, Object> body, String itemId) {
        if (body == null || itemId == null || !(body.get("lines") instanceof List)) {
            return null;
        }
        for (Object o : (List<?>) body.get("lines")) {
            if (o instanceof Map) {
                Map<?, ?> m = (Map<?, ?>) o;
                if (itemId.equals(String.valueOf(m.get("id")))) {
                    return m;
                }
            }
        }
        return null;
    }

    @Override
    public Map<String, Object> kpi() {
        Map<String, Object> result = new LinkedHashMap<>();
        long all = this.count();
        result.put("all", all);
        result.put("draft", 0L);
        result.put("domesticToShip", 0L);
        result.put("firstLegToShip", 0L);
        result.put("firstLegShipping", 0L);
        result.put("done", 0L);
        result.put("approving", 0L);
        result.put("ordered", 0L);
        result.put("toShip", 0L);
        result.put("shipping", 0L);
        result.put("toReceive", 0L);
        List<Map<String, Object>> rows = this.baseMapper.countByStatus();
        if (rows != null) {
            for (Map<String, Object> row : rows) {
                String status = String.valueOf(row.get("status"));
                long cnt = ((Number) row.get("cnt")).longValue();
                if ("draft".equals(status)) {
                    result.put("draft", cnt);
                } else if ("approving".equals(status)) {
                    result.put("approving", cnt);
                } else if ("toShip".equals(status)) {
                    result.put("domesticToShip", cnt);
                    result.put("toShip", cnt);
                    result.put("ordered", ((Number) result.get("ordered")).longValue() + cnt);
                } else if ("shipping".equals(status)) {
                    result.put("firstLegShipping", ((Number) result.get("firstLegShipping")).longValue() + cnt);
                    result.put("shipping", cnt);
                    result.put("ordered", ((Number) result.get("ordered")).longValue() + cnt);
                } else if ("firstLeg".equals(status)) {
                    result.put("firstLegShipping", ((Number) result.get("firstLegShipping")).longValue() + cnt);
                    result.put("shipping", ((Number) result.get("shipping")).longValue() + cnt);
                    result.put("ordered", ((Number) result.get("ordered")).longValue() + cnt);
                } else if ("toReceive".equals(status) || "partial".equals(status) || "domesticArrived".equals(status)) {
                    result.put("toReceive", ((Number) result.get("toReceive")).longValue() + cnt);
                } else if ("done".equals(status)) {
                    result.put("done", cnt);
                }
            }
        }
        return result;
    }

    /** 按名称回填仓库档案 ID；名称空时写入默认仓 */
    private void bindWarehouseRefs(KcgPurchaseEntity entity) {
        if (StringUtil.isEmpty(entity.getConsolWarehouse())) {
            entity.setConsolWarehouse("国内集货仓-上海");
        }
        if (StringUtil.isEmpty(entity.getWarehouse())) {
            entity.setWarehouse("美国新泽西仓");
        }
        try {
            if (StringUtil.isEmpty(entity.getDomesticWarehouseId()) && StringUtil.isNotEmpty(entity.getConsolWarehouse())) {
                QueryWrapper<KcgWarehouseEntity> qw = new QueryWrapper<>();
                qw.eq("whName", entity.getConsolWarehouse()).last("limit 1");
                KcgWarehouseEntity wh = kcgWarehouseMapper.selectOne(qw);
                if (wh != null) {
                    entity.setDomesticWarehouseId(wh.getId());
                }
            }
            if (StringUtil.isEmpty(entity.getOverseasWarehouseId()) && StringUtil.isNotEmpty(entity.getWarehouse())) {
                QueryWrapper<KcgWarehouseEntity> qw = new QueryWrapper<>();
                qw.eq("whName", entity.getWarehouse()).last("limit 1");
                KcgWarehouseEntity wh = kcgWarehouseMapper.selectOne(qw);
                if (wh != null) {
                    entity.setOverseasWarehouseId(wh.getId());
                }
            }
        } catch (Exception ignored) {
            // 表未升级时不影响建单
        }
    }

    private void fillDefaults(KcgPurchaseEntity entity, boolean isCreate) {
        if (isCreate && StringUtil.isEmpty(entity.getPoNo())) {
            entity.setPoNo(nextPoNo());
        }
        if (StringUtil.isEmpty(entity.getPoOrg())) {
            entity.setPoOrg("KCG供应链");
        }
        bindWarehouseRefs(entity);
        if (StringUtil.isEmpty(entity.getPoType())) {
            entity.setPoType("normal");
        }
        if (StringUtil.isEmpty(entity.getPoScene())) {
            entity.setPoScene("direct");
        }
        if (StringUtil.isEmpty(entity.getPurchaseType())) {
            entity.setPurchaseType("domestic");
        }
        if (StringUtil.isEmpty(entity.getCurrency())) {
            entity.setCurrency("CNY");
        }
        if (StringUtil.isEmpty(entity.getPoStatus())) {
            entity.setPoStatus("draft");
        }
        if (StringUtil.isEmpty(entity.getPoProgress())) {
            entity.setPoProgress(entity.getPoStatus());
        }
        if (entity.getApproveThreshold() == null) {
            entity.setApproveThreshold(new BigDecimal("50000"));
        }
        if (entity.getNeedApprove() == null) {
            entity.setNeedApprove(0);
        }
        if (StringUtil.isEmpty(entity.getApproveResult())) {
            entity.setApproveResult("pending");
        }
        if (StringUtil.isEmpty(entity.getSettleStatus())) {
            entity.setSettleStatus("unsettle");
        }
        if (entity.getPostedMark() == null) {
            entity.setPostedMark(0);
        }
        if (entity.getOrderDate() == null) {
            entity.setOrderDate(new Date());
        }
        if (StringUtil.isEmpty(entity.getPayStatus())) {
            entity.setPayStatus("unpaid");
        }
    }

    private void recalcTotals(KcgPurchaseEntity entity, List<KcgPurchaseItemModel> items) {
        if (items != null) {
            for (KcgPurchaseItemModel item : items) {
                if (item == null || StringUtil.isEmpty(item.getProductId())) {
                    continue;
                }
                if (item.getUnitPrice() == null || item.getUnitPrice().compareTo(BigDecimal.ZERO) <= 0) {
                    try {
                        KcgProductEntity p = productMapper.selectById(item.getProductId());
                        if (p != null) {
                            BigDecimal price = firstPositive(p.getPurchasePrice(), p.getSalePrice(),
                                    p.getWholesalePrice(), p.getCostPrice());
                            if (price != null) {
                                item.setUnitPrice(price);
                            }
                        }
                    } catch (Exception ignored) {
                    }
                }
                if ((StringUtil.isEmpty(entity.getSupplierId()) || StringUtil.isEmpty(entity.getSupplierName()))) {
                    try {
                        KcgProductEntity p = productMapper.selectById(item.getProductId());
                        if (p != null) {
                            if (StringUtil.isEmpty(entity.getSupplierId()) && StringUtil.isNotEmpty(p.getDefaultSupplierId())) {
                                entity.setSupplierId(p.getDefaultSupplierId());
                            }
                            if (StringUtil.isEmpty(entity.getSupplierCode()) && StringUtil.isNotEmpty(p.getDefaultSupplierCode())) {
                                entity.setSupplierCode(p.getDefaultSupplierCode());
                            }
                            if (StringUtil.isEmpty(entity.getSupplierName()) && StringUtil.isNotEmpty(p.getDefaultSupplierName())) {
                                entity.setSupplierName(p.getDefaultSupplierName());
                            }
                        }
                    } catch (Exception ignored) {
                    }
                    if (StringUtil.isEmpty(entity.getSupplierId()) && StringUtil.isEmpty(entity.getSupplierName())) {
                        break;
                    }
                }
            }
        }
        BigDecimal totalAmt = BigDecimal.ZERO;
        BigDecimal totalQty = BigDecimal.ZERO;
        int count = 0;
        if (items != null) {
            for (KcgPurchaseItemModel item : items) {
                if (item == null) {
                    continue;
                }
                BigDecimal qty = item.getQty() == null ? BigDecimal.ZERO : item.getQty();
                BigDecimal price = item.getUnitPrice() == null ? BigDecimal.ZERO : item.getUnitPrice();
                BigDecimal line = qty.multiply(price).setScale(2, RoundingMode.HALF_UP);
                item.setLineAmount(line);
                totalAmt = totalAmt.add(line);
                totalQty = totalQty.add(qty);
                count++;
            }
        }
        entity.setItemCount(count);
        entity.setTotalAmount(totalAmt);
        entity.setTotalQty(totalQty);
        entity.setGoodsAmount(totalAmt);
        entity.setExpectQty(totalQty);
        if (entity.getReceivedQtyTotal() == null) {
            entity.setReceivedQtyTotal(BigDecimal.ZERO);
        }
        if (entity.getDiffQty() == null) {
            entity.setDiffQty(BigDecimal.ZERO);
        }
        entity.setProductSummary(count + "种商品");
        if (entity.getTableStore() != null && !entity.getTableStore().isEmpty()) {
            // filled after stores saved via summary from form
        }
        BigDecimal fees = nvl(entity.getDomesticPickupFee())
                .add(nvl(entity.getDomesticShipFee()))
                .add(nvl(entity.getFirstLegFee()))
                .add(nvl(entity.getInsuranceFee()))
                .add(nvl(entity.getOtherFee()))
                .subtract(nvl(entity.getSupplierDiscount()));
        entity.setTotalAmount(totalAmt.add(fees).setScale(2, RoundingMode.HALF_UP));
    }

    private BigDecimal nvl(BigDecimal v) {
        return v == null ? BigDecimal.ZERO : v;
    }

    private void saveChildren(String poId, KcgPurchaseForm form, boolean keepLogs) {
        deleteChildren(poId, keepLogs);
        saveItems(poId, form.getTableItem());
        saveStores(poId, form.getTableStore());
        savePays(poId, form.getTablePay());
        saveAttaches(poId, form.getTableAttach());
        if (!keepLogs) {
            saveLogs(poId, form.getTableLog());
        }
        // 仅更新门店摘要，避免 updateById 空实体把 totalQty/totalAmount 等 ALWAYS 字段写成 null
        List<KcgPurchaseStoreEntity> stores = storeMapper.listByForeignId(poId);
        String summary = "";
        if (stores != null && !stores.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < stores.size(); i++) {
                if (i > 0) {
                    sb.append("、");
                }
                sb.append(StringUtil.isNotEmpty(stores.get(i).getStoreName())
                        ? stores.get(i).getStoreName() : stores.get(i).getCustomerName());
            }
            summary = sb.toString();
        }
        this.update(new LambdaUpdateWrapper<KcgPurchaseEntity>()
                .eq(KcgPurchaseEntity::getId, poId)
                .set(KcgPurchaseEntity::getCustomerStoreSummary, summary));
    }

    /** keepLogs=true 时不删审批日志，避免更新草稿冲掉历史 */
    private void deleteChildren(String poId, boolean keepLogs) {
        itemMapper.deleteByForeignId(poId);
        storeMapper.deleteByForeignId(poId);
        payMapper.deleteByForeignId(poId);
        attachMapper.deleteByForeignId(poId);
        if (!keepLogs) {
            logMapper.deleteByForeignId(poId);
        }
    }

    private void saveItems(String poId, List<KcgPurchaseItemModel> rows) {
        if (rows == null || rows.isEmpty()) {
            return;
        }
        int i = 0;
        for (KcgPurchaseItemModel row : rows) {
            KcgPurchaseItemEntity entity = copyBean(row, KcgPurchaseItemEntity.class);
            entity.setId(RandomUtil.uuId());
            entity.setForeignId(poId);
            if (entity.getLineAmount() == null && entity.getQty() != null && entity.getUnitPrice() != null) {
                entity.setLineAmount(entity.getQty().multiply(entity.getUnitPrice()).setScale(2, RoundingMode.HALF_UP));
            }
            itemMapper.insert(entity);
            i++;
        }
    }

    private void saveStores(String poId, List<KcgPurchaseStoreModel> rows) {
        if (rows == null || rows.isEmpty()) {
            return;
        }
        long sort = 1;
        for (KcgPurchaseStoreModel row : rows) {
            KcgPurchaseStoreEntity entity = copyBean(row, KcgPurchaseStoreEntity.class);
            entity.setId(RandomUtil.uuId());
            entity.setForeignId(poId);
            entity.setSortCode(sort++);
            storeMapper.insert(entity);
        }
    }

    private void savePays(String poId, List<KcgPurchasePayModel> rows) {
        if (rows == null || rows.isEmpty()) {
            return;
        }
        long sort = 1;
        for (KcgPurchasePayModel row : rows) {
            KcgPurchasePayEntity entity = copyBean(row, KcgPurchasePayEntity.class);
            entity.setId(RandomUtil.uuId());
            entity.setForeignId(poId);
            entity.setSortCode(sort++);
            payMapper.insert(entity);
        }
    }

    private void saveAttaches(String poId, List<KcgPurchaseAttachModel> rows) {
        if (rows == null || rows.isEmpty()) {
            return;
        }
        long sort = 1;
        for (KcgPurchaseAttachModel row : rows) {
            KcgPurchaseAttachEntity entity = copyBean(row, KcgPurchaseAttachEntity.class);
            entity.setId(RandomUtil.uuId());
            entity.setForeignId(poId);
            entity.setSortCode(sort++);
            if (entity.getUploadTime() == null) {
                entity.setUploadTime(new Date());
            }
            attachMapper.insert(entity);
        }
    }

    private void saveLogs(String poId, List<KcgPurchaseLogModel> rows) {
        if (rows == null || rows.isEmpty()) {
            return;
        }
        for (KcgPurchaseLogModel row : rows) {
            KcgPurchaseLogEntity entity = copyBean(row, KcgPurchaseLogEntity.class);
            entity.setId(RandomUtil.uuId());
            entity.setForeignId(poId);
            if (entity.getLogDate() == null) {
                entity.setLogDate(new Date());
            }
            logMapper.insert(entity);
        }
    }

    private String operatorName(KcgPurchaseEntity entity) {
        try {
            var user = UserProvider.getUser();
            if (user != null && StringUtil.isNotEmpty(user.getUserName())) {
                return user.getUserName();
            }
        } catch (Exception ignored) {
            // ignore
        }
        return entity.getBuyerName();
    }

    private String mapStr(Map<String, Object> body, String... keys) {
        if (body == null || keys == null) {
            return "";
        }
        for (String key : keys) {
            Object v = body.get(key);
            if (v == null) {
                continue;
            }
            String s = String.valueOf(v).trim();
            if (StringUtil.isNotEmpty(s) && !"null".equalsIgnoreCase(s)) {
                return s;
            }
        }
        return "";
    }

    private BigDecimal mapDecimal(Map<String, Object> body, String key) {
        if (body == null || body.get(key) == null) {
            return null;
        }
        Object v = body.get(key);
        if (v instanceof BigDecimal) {
            return (BigDecimal) v;
        }
        if (v instanceof Number) {
            return new BigDecimal(v.toString());
        }
        String s = String.valueOf(v).trim();
        if (s.isEmpty() || "null".equalsIgnoreCase(s)) {
            return null;
        }
        try {
            return new BigDecimal(s);
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("头程费用格式不正确");
        }
    }

    private void addLog(String poId, String type, String remark, String user) {
        KcgPurchaseLogEntity log = new KcgPurchaseLogEntity();
        log.setId(RandomUtil.uuId());
        log.setForeignId(poId);
        log.setLogType(type);
        log.setLogDate(new Date());
        log.setLogUser(user);
        log.setLogRemark(remark);
        logMapper.insert(log);
    }

    private String nextPoNo() {
        String day = new SimpleDateFormat("yyyyMM").format(new Date());
        int rnd = ThreadLocalRandom.current().nextInt(1000, 9999);
        return "PO-CN-" + day + "-" + String.format("%04d", rnd % 10000);
    }

    @Override
    public Map<String, Object> createClueOrder(Map<String, Object> body) {
        return clueOrderHelper.create(body);
    }

    @Override
    public Map<String, Object> listClueOrders(Map<String, Object> query) {
        return clueOrderHelper.list(query);
    }

    @Override
    public Map<String, Object> clueCounts() {
        return clueOrderHelper.counts();
    }

    @Override
    public Map<String, Object> getClueOrder(String id) {
        return clueOrderHelper.detail(id);
    }

    @Override
    public void auditClueOrder(String id, boolean pass, int level, String opinion) {
        String auditor = null;
        try {
            var user = UserProvider.getUser();
            if (user != null) {
                auditor = user.getUserName();
            }
        } catch (Exception ignored) {
            // ignore
        }
        clueOrderHelper.audit(id, pass, opinion, auditor);
    }

    @Override
    public Map<String, Object> previewFromClueOrders(List<String> clueOrderIds) {
        if (clueOrderIds == null || clueOrderIds.isEmpty()) {
            throw new IllegalArgumentException("请勾选已通过线索订单");
        }
        return clueOrderHelper.previewBySupplier(clueOrderIds);
    }

    @Override
    @DSTransactional
    public Map<String, Object> createFromClueOrders(List<String> clueOrderIds) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("clueOrderIds", clueOrderIds);
        return createFromClueOrders(body);
    }

    @Override
    @DSTransactional
    @SuppressWarnings("unchecked")
    public Map<String, Object> createFromClueOrders(Map<String, Object> body) {
        if (body == null) {
            throw new IllegalArgumentException("请求体不能为空");
        }
        List<String> clueOrderIds = toStringList(body.get("clueOrderIds"));
        if (clueOrderIds.isEmpty()) {
            clueOrderIds = toStringList(body.get("ids"));
        }
        if (clueOrderIds.isEmpty()) {
            throw new IllegalArgumentException("请勾选已通过线索订单");
        }

        Map<String, Object> preview = clueOrderHelper.previewBySupplier(clueOrderIds);
        List<Map<String, Object>> groups = (List<Map<String, Object>>) body.get("groups");
        if (groups == null || groups.isEmpty()) {
            groups = (List<Map<String, Object>>) preview.get("groups");
        }
        if (groups == null || groups.isEmpty()) {
            throw new IllegalArgumentException("无可生成的采购单分组");
        }

        List<String> poIds = new ArrayList<>();
        List<String> poNos = new ArrayList<>();
        // productId -> sources for purchasedQty
        List<Map<String, Object>> purchaseTraces = new ArrayList<>();

        for (Map<String, Object> g : groups) {
            List<Map<String, Object>> lines = (List<Map<String, Object>>) g.get("lines");
            if (lines == null || lines.isEmpty()) {
                continue;
            }
            List<KcgPurchaseItemModel> items = new ArrayList<>();
            StringBuilder sourceNos = new StringBuilder();
            String currency = String.valueOf(g.getOrDefault("currency", "CNY"));
            String supplierCodeFromProduct = null;
            String warehouseFromProduct = null;
            for (Map<String, Object> l : lines) {
                BigDecimal qty = toBd(l.get("qty"));
                if (qty.compareTo(BigDecimal.ZERO) <= 0) {
                    continue;
                }
                String productId = l.get("productId") == null ? null : String.valueOf(l.get("productId"));
                KcgProductEntity product = StringUtil.isEmpty(productId) ? null : productMapper.selectById(productId);

                BigDecimal price = toBd(l.get("unitPrice") != null ? l.get("unitPrice") : l.get("refPrice"));
                if (price.compareTo(BigDecimal.ZERO) <= 0 && product != null) {
                    if (product.getPurchasePrice() != null) {
                        price = product.getPurchasePrice();
                    } else if (product.getWholesalePrice() != null) {
                        price = product.getWholesalePrice();
                    } else if (product.getCostPrice() != null) {
                        price = product.getCostPrice();
                    } else if (product.getSalePrice() != null) {
                        price = product.getSalePrice();
                    }
                }

                KcgPurchaseItemModel line = new KcgPurchaseItemModel();
                line.setProductId(productId);
                // 线索优先，缺失时用商品主数据补齐
                line.setSkuCode(firstNonEmpty(strOrNull(l.get("skuCode")),
                        product == null ? null : product.getSkuCode()));
                line.setProductName(firstNonEmpty(strOrNull(l.get("productName")),
                        product == null ? null : product.getProductName()));
                line.setProductNameEn(product == null ? null : product.getProductNameEn());
                line.setUpcCode(product == null ? null : product.getBarcode());
                line.setSpecModel(firstNonEmpty(strOrNull(l.get("packSpec")),
                        product == null ? null : product.getSpecModel()));
                String unit = firstNonEmpty(strOrNull(l.get("purchaseUnit")),
                        product == null ? null : product.getPurchaseUnit(),
                        product == null ? null : product.getSalesUnit(),
                        product == null ? null : product.getBaseUnit(),
                        "盒");
                line.setBaseUnit(unit);
                line.setQty(qty);
                line.setUnitPrice(price);
                if (product != null && StringUtil.isNotEmpty(product.getTaxRate())) {
                    line.setTaxRate(product.getTaxRate());
                }
                line.setLineAmount(qty.multiply(price).setScale(2, RoundingMode.HALF_UP));
                line.setReceivedQty(BigDecimal.ZERO);
                line.setDemandQty(qty);
                line.setSuggestQty(qty);
                // 商品统一配料表带入采购明细：优先线索行自带，其次商品档案
                String clueFile = firstNonEmpty(strOrNull(l.get("unifiedIngredientFile")), strOrNull(l.get("unifiedRecipe")),
                        strOrNull(l.get("ingredientFile")), strOrNull(l.get("unifiedRecipeUrl")));
                String prodFile = null;
                if (product != null) {
                    try {
                        prodFile = product.getUnifiedIngredientFile();
                    } catch (Exception ignored) {
                    }
                    if (prodFile == null) {
                        try {
                            Object f = product.getClass().getMethod("getUnifiedIngredientFile").invoke(product);
                            prodFile = f == null ? null : String.valueOf(f);
                        } catch (Exception ignored) {
                        }
                    }
                }
                String ingFile = firstNonEmpty(clueFile, prodFile);
                if (StringUtil.isNotEmpty(ingFile) && !"null".equalsIgnoreCase(ingFile.trim())) {
                    line.setUnifiedRecipe(ingFile.trim());
                    line.setUnifiedIngredientFile(ingFile.trim());
                    String url = firstNonEmpty(extractFirstUrl(ingFile.trim()), strOrNull(l.get("unifiedRecipeUrl")));
                    if (url != null) line.setUnifiedRecipeUrl(url);
                }
                String marketNote = strOrNull(l.get("marketNote"));
                if (StringUtil.isNotEmpty(marketNote)) {
                    line.setLineRemark(marketNote);
                }
                if (product != null && StringUtil.isNotEmpty(product.getDefaultWarehouse())) {
                    line.setTargetWarehouse(product.getDefaultWarehouse());
                    if (warehouseFromProduct == null) {
                        warehouseFromProduct = product.getDefaultWarehouse();
                    }
                }
                if (product != null && StringUtil.isEmpty(supplierCodeFromProduct)
                        && StringUtil.isNotEmpty(product.getDefaultSupplierCode())) {
                    supplierCodeFromProduct = product.getDefaultSupplierCode();
                }
                // 币种：线索行 > 商品主数据 > 分组币种
                if ((currency == null || "null".equals(currency) || "CNY".equals(currency))
                        && product != null && StringUtil.isNotEmpty(product.getCurrency())) {
                    currency = product.getCurrency();
                }
                items.add(line);

                List<Map<String, Object>> sources = (List<Map<String, Object>>) l.get("sources");
                if (sources != null) {
                    for (Map<String, Object> src : sources) {
                        Map<String, Object> trace = new LinkedHashMap<>();
                        trace.put("orderId", src.get("orderId"));
                        trace.put("productId", l.get("productId"));
                        trace.put("qty", src.get("qty"));
                        purchaseTraces.add(trace);
                        String ono = src.get("orderNo") == null ? "" : String.valueOf(src.get("orderNo"));
                        if (StringUtil.isNotEmpty(ono) && sourceNos.indexOf(ono) < 0) {
                            if (sourceNos.length() > 0) {
                                sourceNos.append(',');
                            }
                            sourceNos.append(ono);
                        }
                    }
                }
            }
            if (items.isEmpty()) {
                continue;
            }

            String supplierId = g.get("supplierId") == null ? null : String.valueOf(g.get("supplierId"));
            if ("unknown".equals(supplierId) || "null".equalsIgnoreCase(supplierId)) {
                supplierId = null;
            }
            String supplierName = String.valueOf(g.getOrDefault("supplierName", ""));
            // 供应商为空时用商品默认供应商补齐
            if (StringUtil.isEmpty(supplierId) || StringUtil.isEmpty(supplierName)
                    || "未指定供应商".equals(supplierName)) {
                for (Map<String, Object> l : lines) {
                    String pid = l.get("productId") == null ? null : String.valueOf(l.get("productId"));
                    if (StringUtil.isEmpty(pid)) {
                        continue;
                    }
                    KcgProductEntity p = productMapper.selectById(pid);
                    if (p != null && StringUtil.isNotEmpty(p.getDefaultSupplierId())) {
                        if (StringUtil.isEmpty(supplierId)) {
                            supplierId = p.getDefaultSupplierId();
                        }
                        if (StringUtil.isEmpty(supplierName) || "未指定供应商".equals(supplierName)) {
                            supplierName = p.getDefaultSupplierName();
                        }
                        if (StringUtil.isEmpty(supplierCodeFromProduct)) {
                            supplierCodeFromProduct = p.getDefaultSupplierCode();
                        }
                        break;
                    }
                }
            }

            String purpose = strOrNull(g.get("purpose"));
            String creators = strOrNull(g.get("creatorNames"));
            String researchNote = strOrNull(g.get("researchNote"));
            String researchSource = strOrNull(g.get("researchSource"));
            String listReason = strOrNull(g.get("listReason"));
            String targetPriceRef = strOrNull(g.get("targetPriceRef"));
            StringBuilder remark = new StringBuilder("由需求订单按供应商拆单生成：" + sourceNos);
            if (StringUtil.isNotEmpty(purpose)) {
                remark.append("；用途：").append(purpose);
            }
            if (StringUtil.isNotEmpty(creators)) {
                remark.append("；申请人：").append(creators);
            }
            if (StringUtil.isNotEmpty(listReason)) {
                remark.append("；上架原因：").append(listReason);
            }
            if (StringUtil.isNotEmpty(researchNote)) {
                remark.append("；调研备注：").append(researchNote);
            }
            if (StringUtil.isNotEmpty(researchSource)) {
                remark.append("；调研来源：").append(researchSource);
            }
            if (StringUtil.isNotEmpty(targetPriceRef)) {
                remark.append("；目标价参考：").append(targetPriceRef);
            }

            KcgPurchaseForm poForm = new KcgPurchaseForm();
            poForm.setPoOrg("KCG供应链");
            poForm.setPoType("normal");
            poForm.setPoScene("clue");
            poForm.setPurchaseType("domestic");
            poForm.setSourceType("clue");
            poForm.setSourceNo(sourceNos.toString());
            poForm.setSupplierId(supplierId);
            poForm.setSupplierCode(supplierCodeFromProduct);
            poForm.setSupplierName(supplierName);
            // 规则：线索拆单后必须关联供应商主档（补齐编码/名称等）
            applySupplierMaster(poForm);
            poForm.setOrderDate(new Date());
            poForm.setExpectArriveDate(parseDate(g.get("expectArriveDate")));
            if (poForm.getExpectArriveDate() == null) {
                poForm.setExpectArriveDate(new Date(System.currentTimeMillis() + 14L * 24 * 60 * 60 * 1000));
            }
            poForm.setWarehouse(StringUtil.isNotEmpty(warehouseFromProduct) ? warehouseFromProduct : "美国新泽西仓");
            String clueDomesticWh = strOrNull(g.get("domesticWarehouse"));
            String clueDomesticWhId = strOrNull(g.get("domesticWarehouseId"));
            poForm.setConsolWarehouse(StringUtil.isNotEmpty(clueDomesticWh) ? clueDomesticWh : "国内集货仓-上海");
            if (StringUtil.isNotEmpty(clueDomesticWhId)) {
                poForm.setDomesticWarehouseId(clueDomesticWhId);
            }
            poForm.setCurrency(currency == null || "null".equals(currency) || currency.isEmpty() ? "CNY" : currency);
            poForm.setPayMethod("月结30天");
            poForm.setPoStatus("approving");
            poForm.setPoProgress("approving");
            poForm.setApproveResult("pending");
            poForm.setSettleStatus("unsettle");
            poForm.setPayStatus("unpaid");
            poForm.setReceiveStatus("pending");
            poForm.setQcStatus("pending");
            poForm.setShipStatus("unshipped");
            poForm.setRemark(remark.toString());
            try {
                var user = UserProvider.getUser();
                if (user != null && StringUtil.isNotEmpty(user.getUserName())) {
                    poForm.setBuyerName(user.getUserName());
                }
            } catch (Exception ignored) {
                // ignore
            }
            // 无采购员时回填线索申请人
            if (StringUtil.isEmpty(poForm.getBuyerName()) && StringUtil.isNotEmpty(creators)) {
                poForm.setBuyerName(creators.split("、")[0]);
            }
            poForm.setTableItem(items);
            poForm.setTableAttach(parseClueAttaches(g.get("attachFiles")));

            KcgPurchaseEntity entity = copyBean(poForm, KcgPurchaseEntity.class);
            entity.setId(RandomUtil.uuId());
            fillDefaults(entity, true);
            entity.setPoStatus("approving");
            entity.setPoProgress("approving");
            entity.setApproveResult("pending");
            if (StringUtil.isNotEmpty(poForm.getSourceNo())) {
                entity.setSourceNo(poForm.getSourceNo());
            }
            if (StringUtil.isNotEmpty(poForm.getSupplierCode())) {
                entity.setSupplierCode(poForm.getSupplierCode());
            }
            if (poForm.getExpectArriveDate() != null) {
                entity.setExpectArriveDate(poForm.getExpectArriveDate());
            }
            if (StringUtil.isNotEmpty(poForm.getWarehouse())) {
                entity.setWarehouse(poForm.getWarehouse());
            }
            if (StringUtil.isNotEmpty(poForm.getConsolWarehouse())) {
                entity.setConsolWarehouse(poForm.getConsolWarehouse());
            }
            if (StringUtil.isNotEmpty(poForm.getDomesticWarehouseId())) {
                entity.setDomesticWarehouseId(poForm.getDomesticWarehouseId());
            }
            if (StringUtil.isNotEmpty(poForm.getBuyerName())) {
                entity.setBuyerName(poForm.getBuyerName());
            }
            // 线索拆单生成时即回填单价并汇总，无需等提交审批才有数量/金额
            backfillMissingPricesOnModels(items);
            recalcTotals(entity, items);
            Date now = new Date();
            entity.setCreatorTime(now);
            entity.setCreatorUserId(UserProvider.getLoginUserId());
            this.save(entity);
            saveChildren(entity.getId(), poForm, false);
            addLog(entity.getId(), "create",
                    "由需求订单按供应商拆单生成（待审核），来源：" + sourceNos, poForm.getBuyerName());
            poIds.add(entity.getId());
            poNos.add(entity.getPoNo());
        }

        if (poIds.isEmpty()) {
            throw new IllegalArgumentException("未生成任何采购单（数量可能均为 0）");
        }

        for (Map<String, Object> t : purchaseTraces) {
            clueOrderHelper.addPurchasedQty(
                    String.valueOf(t.get("orderId")),
                    String.valueOf(t.get("productId")),
                    toBd(t.get("qty")));
        }
        clueOrderHelper.markMerged(clueOrderIds, String.join("、", poNos));

        Map<String, Object> r = new LinkedHashMap<>();
        r.put("poIds", poIds);
        r.put("poNos", poNos);
        r.put("count", poIds.size());
        r.put("supplierCount", poIds.size());
        return r;
    }

    private static List<String> toStringList(Object raw) {
        List<String> out = new ArrayList<>();
        if (raw instanceof List) {
            for (Object o : (List<?>) raw) {
                if (o != null && StringUtil.isNotEmpty(String.valueOf(o))) {
                    out.add(String.valueOf(o));
                }
            }
        }
        return out;
    }

    private static BigDecimal toBd(Object v) {
        if (v == null || "".equals(String.valueOf(v))) {
            return BigDecimal.ZERO;
        }
        try {
            return new BigDecimal(String.valueOf(v));
        } catch (Exception e) {
            return BigDecimal.ZERO;
        }
    }

    private static String strOrNull(Object v) {
        if (v == null) {
            return null;
        }
        String s = String.valueOf(v).trim();
        return s.isEmpty() || "null".equalsIgnoreCase(s) ? null : s;
    }

    private static String firstNonEmpty(String... vals) {
        if (vals == null) {
            return null;
        }
        for (String v : vals) {
            if (StringUtil.isNotEmpty(v)) {
                return v;
            }
        }
        return null;
    }

    /** 配料表文件 JSON/URL 中提取首个可预览 URL */
    private static String extractFirstUrl(String file) {
        if (file == null) return null;
        String s = file.trim();
        if (s.isEmpty() || "null".equalsIgnoreCase(s)) return null;
        try {
            if (s.startsWith("[")) {
                List<Map> arr = JSON.parseArray(s, Map.class);
                if (arr != null && !arr.isEmpty() && arr.get(0) != null) {
                    Map m0 = arr.get(0);
                    String u = firstNonEmpty(strOrNull(m0.get("url")), strOrNull(m0.get("fileUrl")));
                    if (StringUtil.isNotEmpty(u)) return u;
                }
            } else if (s.startsWith("{")) {
                Map m = JSON.parseObject(s, Map.class);
                String u = firstNonEmpty(strOrNull(m.get("url")), strOrNull(m.get("fileUrl")));
                if (StringUtil.isNotEmpty(u)) return u;
            } else if (s.startsWith("http")) {
                return s.split("[,;\\s]+")[0];
            }
        } catch (Exception ignored) {
        }
        return null;
    }

    private static Date parseDate(Object v) {
        String s = strOrNull(v);
        if (s == null) {
            return null;
        }
        try {
            if (s.length() >= 19) {
                return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(s.substring(0, 19));
            }
            if (s.length() >= 10) {
                return new SimpleDateFormat("yyyy-MM-dd").parse(s.substring(0, 10));
            }
        } catch (Exception ignored) {
            // ignore
        }
        return null;
    }

    /** 线索附件 JSON（上传组件列表）转采购附件 */
    @SuppressWarnings("unchecked")
    private static List<KcgPurchaseAttachModel> parseClueAttaches(Object raw) {
        List<KcgPurchaseAttachModel> out = new ArrayList<>();
        if (raw == null) {
            return out;
        }
        List<Object> chunks = new ArrayList<>();
        if (raw instanceof List) {
            chunks.addAll((List<?>) raw);
        } else {
            chunks.add(raw);
        }
        for (Object chunk : chunks) {
            if (chunk == null) {
                continue;
            }
            try {
                List<Map> files;
                if (chunk instanceof List) {
                    files = (List<Map>) chunk;
                } else {
                    String s = String.valueOf(chunk).trim();
                    if (s.isEmpty()) {
                        continue;
                    }
                    if (s.startsWith("[")) {
                        files = JSON.parseArray(s, Map.class);
                    } else if (s.startsWith("{")) {
                        files = new ArrayList<>();
                        files.add(JSON.parseObject(s, Map.class));
                    } else {
                        // 纯 URL / 逗号分隔
                        for (String url : s.split("[,;\\s]+")) {
                            if (StringUtil.isEmpty(url)) {
                                continue;
                            }
                            KcgPurchaseAttachModel a = new KcgPurchaseAttachModel();
                            a.setFileUrl(url);
                            a.setFileName(url.contains("/") ? url.substring(url.lastIndexOf('/') + 1) : url);
                            a.setFileType("file");
                            out.add(a);
                        }
                        continue;
                    }
                }
                if (files == null) {
                    continue;
                }
                for (Map f : files) {
                    if (f == null) {
                        continue;
                    }
                    String url = firstNonEmpty(strOrNull(f.get("url")), strOrNull(f.get("fileUrl")),
                            strOrNull(f.get("fileId")), strOrNull(f.get("name")));
                    if (StringUtil.isEmpty(url) && f.get("response") instanceof Map) {
                        Map resp = (Map) f.get("response");
                        url = firstNonEmpty(strOrNull(resp.get("url")), strOrNull(resp.get("fileUrl")));
                    }
                    if (StringUtil.isEmpty(url)) {
                        continue;
                    }
                    KcgPurchaseAttachModel a = new KcgPurchaseAttachModel();
                    a.setFileUrl(url);
                    a.setFileName(firstNonEmpty(strOrNull(f.get("name")), strOrNull(f.get("fileName")),
                            url.contains("/") ? url.substring(url.lastIndexOf('/') + 1) : url));
                    a.setFileType(firstNonEmpty(strOrNull(f.get("fileExtension")), strOrNull(f.get("fileType")),
                            strOrNull(f.get("type")), "file"));
                    a.setUploader(strOrNull(f.get("uploader")));
                    out.add(a);
                }
            } catch (Exception ignored) {
                // ignore bad attach payload
            }
        }
        return out;
    }
}
