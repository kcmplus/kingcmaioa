package com.kingcmaioa.service.impl;

import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.dev33.satoken.stp.StpUtil;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.entity.KcgProductBarcodeEntity;
import com.kingcmaioa.entity.KcgProductEntity;
import com.kingcmaioa.entity.KcgProductSupplierEntity;
import com.kingcmaioa.entity.KcgProductSupplierTierEntity;
import com.kingcmaioa.entity.KcgProductWarehouseEntity;
import com.kingcmaioa.mapper.KcgProductBarcodeMapper;
import com.kingcmaioa.mapper.KcgProductMapper;
import com.kingcmaioa.mapper.KcgProductSupplierMapper;
import com.kingcmaioa.mapper.KcgProductSupplierTierMapper;
import com.kingcmaioa.mapper.KcgProductWarehouseMapper;
import com.kingcmaioa.model.kcgproduct.KcgProductBarcodeModel;
import com.kingcmaioa.model.kcgproduct.KcgProductBatchLinkSupplierForm;
import com.kingcmaioa.model.kcgproduct.KcgProductForm;
import com.kingcmaioa.model.kcgproduct.KcgProductPagination;
import com.kingcmaioa.model.kcgproduct.KcgProductSupplierModel;
import com.kingcmaioa.model.kcgproduct.KcgProductSupplierTierModel;
import com.kingcmaioa.model.kcgproduct.KcgProductWarehouseModel;
import com.kingcmaioa.service.KcgPreCoopProductService;
import com.kingcmaioa.service.KcgProductService;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

/**
 * 商品中心
 */
@Service
@RequiredArgsConstructor
public class KcgProductServiceImpl extends SuperServiceImpl<KcgProductMapper, KcgProductEntity>
        implements KcgProductService {

    private final KcgProductSupplierMapper productSupplierMapper;
    private final KcgProductSupplierTierMapper productSupplierTierMapper;
    private final KcgProductBarcodeMapper productBarcodeMapper;
    private final KcgProductWarehouseMapper productWarehouseMapper;
    private final KcgPreCoopProductService kcgPreCoopProductService;

    @Override
    public List<KcgProductEntity> getList(KcgProductPagination pagination) {
        QueryWrapper<KcgProductEntity> qw = new QueryWrapper<>();
        qw.eq("recycleStatus", Integer.valueOf(1).equals(pagination.getRecycleStatus()) ? 1 : 0);
        if (StringUtil.isNotEmpty(pagination.getKeyword())) {
            String kw = pagination.getKeyword().trim();
            qw.and(w -> w.like("productName", kw)
                    .or().like("skuCode", kw)
                    .or().like("spuCode", kw)
                    .or().like("barcode", kw)
                    .or().like("shortName", kw)
                    .or().like("defaultSupplierName", kw));
        }
        if (StringUtil.isNotEmpty(pagination.getProductName())) {
            qw.like("productName", pagination.getProductName());
        }
        if (StringUtil.isNotEmpty(pagination.getSkuCode())) {
            qw.like("skuCode", pagination.getSkuCode());
        }
        if (StringUtil.isNotEmpty(pagination.getBarcode())) {
            qw.like("barcode", pagination.getBarcode());
        }
        if (StringUtil.isNotEmpty(pagination.getBrand())) {
            qw.eq("brand", pagination.getBrand());
        }
        String category1 = StringUtil.isNotEmpty(pagination.getCategory1())
                ? pagination.getCategory1() : pagination.getCategory();
        if (StringUtil.isNotEmpty(category1)) {
            qw.eq("category1", category1);
        }
        if (StringUtil.isNotEmpty(pagination.getSaleStatus())) {
            qw.eq("saleStatus", pagination.getSaleStatus());
        }
        if (StringUtil.isNotEmpty(pagination.getProductType())) {
            qw.eq("productType", pagination.getProductType());
        }
        if (StringUtil.isNotEmpty(pagination.getMaterialType())) {
            qw.eq("materialType", pagination.getMaterialType());
        }
        String productStatus = StringUtil.isNotEmpty(pagination.getProductStatus())
                ? pagination.getProductStatus() : pagination.getStatus();
        if (StringUtil.isNotEmpty(productStatus)) {
            qw.eq("productStatus", productStatus);
        }
        if (StringUtil.isNotEmpty(pagination.getProductAuditStatus())) {
            qw.eq("productAuditStatus", pagination.getProductAuditStatus());
        }
        if (StringUtil.isNotEmpty(pagination.getSupplierAuditStatus())) {
            qw.eq("supplierAuditStatus", pagination.getSupplierAuditStatus());
        }
        String ingredient = StringUtil.isNotEmpty(pagination.getUnifiedIngredientStatus())
                ? pagination.getUnifiedIngredientStatus() : pagination.getIngredient();
        if (StringUtil.isNotEmpty(ingredient)) {
            qw.eq("unifiedIngredientStatus", ingredient);
        }
        if (pagination.getClueSyncStatus() != null) {
            qw.eq("clueSyncStatus", pagination.getClueSyncStatus());
        } else if (StringUtil.isNotEmpty(pagination.getClue())) {
            String clue = pagination.getClue().trim().toLowerCase();
            if ("1".equals(clue) || "synced".equals(clue) || "yes".equals(clue) || "已同步".equals(pagination.getClue())) {
                qw.eq("clueSyncStatus", 1);
            } else if ("0".equals(clue) || "unsynced".equals(clue) || "no".equals(clue) || "未同步".equals(pagination.getClue())) {
                qw.and(w -> w.eq("clueSyncStatus", 0).or().isNull("clueSyncStatus"));
            }
        }
        if (pagination.getSalePriceMin() != null) {
            qw.ge("salePrice", pagination.getSalePriceMin());
        }
        if (pagination.getSalePriceMax() != null) {
            qw.le("salePrice", pagination.getSalePriceMax());
        }
        if (StringUtil.isNotEmpty(pagination.getCreatorTimeStart())) {
            qw.ge("f_creator_time", pagination.getCreatorTimeStart());
        }
        if (StringUtil.isNotEmpty(pagination.getCreatorTimeEnd())) {
            String end = pagination.getCreatorTimeEnd();
            if (end.length() <= 10) {
                end = end + " 23:59:59";
            }
            qw.le("f_creator_time", end);
        }
        String sidx = pagination.getSidx();
        String sort = pagination.getSort();
        java.util.Map<String, String> orderCols = new java.util.HashMap<>();
        orderCols.put("productName", "productName");
        orderCols.put("category1", "category1");
        orderCols.put("brand", "brand");
        orderCols.put("skuCode", "skuCode");
        orderCols.put("barcode", "barcode");
        orderCols.put("salePrice", "salePrice");
        orderCols.put("costPrice", "costPrice");
        orderCols.put("availableStock", "availableStock");
        orderCols.put("saleStatus", "saleStatus");
        orderCols.put("purchasePrice", "purchasePrice");
        orderCols.put("grossMargin", "grossMargin");
        orderCols.put("defaultSupplierName", "defaultSupplierName");
        orderCols.put("productStatus", "productStatus");
        orderCols.put("productType", "productType");
        orderCols.put("materialType", "materialType");
        orderCols.put("spuCode", "spuCode");
        orderCols.put("creatorTime", "f_creator_time");
        orderCols.put("f_creator_time", "f_creator_time");
        String orderCol = StringUtil.isNotEmpty(sidx) ? orderCols.get(sidx) : null;
        if (StringUtil.isNotEmpty(orderCol)) {
            boolean asc = !"desc".equalsIgnoreCase(sort);
            qw.orderBy(true, asc, orderCol);
        } else {
            qw.orderByDesc("f_creator_time");
        }
        // 同秒创建时保证新记录仍靠前
        qw.orderByDesc("f_id");

        Page<KcgProductEntity> page = new Page<>(pagination.getCurrentPage(), pagination.getPageSize());
        IPage<KcgProductEntity> result = this.page(page, qw);
        List<KcgProductEntity> records = result.getRecords();
        fillRuntimeAggregates(records);
        return pagination.setData(records, result.getTotal());
    }

    @Override
    public KcgProductEntity getInfo(String id) {
        KcgProductEntity entity = this.getById(id);
        if (entity != null) {
            List<KcgProductSupplierEntity> suppliers = productSupplierMapper.listByForeignId(id);
            if (suppliers != null) {
                refreshSupplierNames(suppliers);
                for (KcgProductSupplierEntity supplier : suppliers) {
                    if (supplier != null && StringUtil.isNotEmpty(supplier.getId())) {
                        supplier.setTiers(productSupplierTierMapper.listByForeignId(supplier.getId()));
                    }
                }
            }
            entity.setTableSupplier(suppliers);
            entity.setTableBarcode(productBarcodeMapper.listByForeignId(id));
            entity.setTableWarehouse(productWarehouseMapper.listByForeignId(id));
            fillRuntimeAggregates(java.util.Collections.singletonList(entity));
        }
        return entity;
    }

    @Override
    @DSTransactional
    public void create(KcgProductForm form) {
        validateSupplierCaseQty(form.getTableSupplier());
        syncDefaultFromSuppliers(form);
        KcgProductEntity entity = JsonUtil.getJsonToBean(form, KcgProductEntity.class);
        entity.setId(RandomUtil.uuId());
        if (StringUtil.isEmpty(entity.getSkuCode())) {
            entity.setSkuCode(nextSku());
        }
        if (StringUtil.isEmpty(entity.getCurrency())) {
            entity.setCurrency("CNY");
        }
        if (StringUtil.isEmpty(entity.getProductType())) {
            entity.setProductType(StringUtil.isNotEmpty(entity.getMaterialType()) ? entity.getMaterialType() : "finished");
        }
        if (StringUtil.isEmpty(entity.getSaleStatus())) {
            entity.setSaleStatus("pending");
        }
        if (StringUtil.isEmpty(entity.getMaterialType())) {
            entity.setMaterialType("finished");
        }
        if (StringUtil.isEmpty(entity.getProductStatus())) {
            entity.setProductStatus("enabled");
        }
        if (StringUtil.isEmpty(entity.getProductAuditStatus())) {
            entity.setProductAuditStatus("draft");
        }
        if (StringUtil.isEmpty(entity.getSupplierAuditStatus())) {
            entity.setSupplierAuditStatus("draft");
        }
        if (StringUtil.isEmpty(entity.getPurchaseStatus())) {
            entity.setPurchaseStatus("enabled");
        }
        if (entity.getSalePrice() == null) {
            entity.setSalePrice(BigDecimal.ZERO);
        }
        if (StringUtil.isEmpty(entity.getCategory2()) && StringUtil.isNotEmpty(entity.getCategory1())) {
            entity.setCategory2(entity.getCategory1());
        }
        if (StringUtil.isEmpty(entity.getKcgId()) && StringUtil.isNotEmpty(entity.getSkuCode())) {
            entity.setKcgId(entity.getSkuCode());
        }
        if (entity.getClueSyncStatus() == null) {
            entity.setClueSyncStatus(0);
        }
        if (entity.getDisabledMark() == null) {
            entity.setDisabledMark(0);
        }
        entity.setRecycleStatus(0);
        calcMargin(entity);
        Date now = new Date();
        entity.setCreatorTime(now);
        entity.setCreatorUserId(UserProvider.getLoginUserId());
        this.save(entity);
        saveSuppliers(entity.getId(), form.getTableSupplier());
        saveBarcodes(entity.getId(), form.getTableBarcode());
        saveWarehouses(entity.getId(), form.getTableWarehouse());
    }

    @Override
    @DSTransactional
    public void update(String id, KcgProductForm form) {
        KcgProductEntity db = this.getById(id);
        if (db == null) {
            return;
        }
        if (Integer.valueOf(1).equals(db.getRecycleStatus())) {
            throw new RuntimeException("回收站中的商品不能直接编辑，请先恢复商品");
        }
        validateSupplierCaseQty(form.getTableSupplier());
        syncDefaultFromSuppliers(form);
        String keepSku = db.getSkuCode();
        KcgProductEntity entity = JsonUtil.getJsonToBean(form, KcgProductEntity.class);
        entity.setId(id);
        entity.setSkuCode(keepSku);
        // 同步状态由 syncCluePool 单独维护，普通编辑不得把它重置成未同步（表单不携带该字段）
        entity.setClueSyncStatus(db.getClueSyncStatus());
        entity.setClueSyncTime(db.getClueSyncTime());
        // 双审核字段由 submitAudit/audit 维护，普通编辑保留原值
        entity.setProductAuditStatus(db.getProductAuditStatus());
        entity.setLastSubmitBy(db.getLastSubmitBy());
        entity.setLastSubmitAt(db.getLastSubmitAt());
        entity.setLastAuditBy(db.getLastAuditBy());
        entity.setLastAuditAt(db.getLastAuditAt());
        entity.setAuditComment(db.getAuditComment());
        entity.setSupplierAuditStatus(db.getSupplierAuditStatus());
        entity.setSupplierLastSubmitBy(db.getSupplierLastSubmitBy());
        entity.setSupplierLastSubmitAt(db.getSupplierLastSubmitAt());
        entity.setSupplierLastAuditBy(db.getSupplierLastAuditBy());
        entity.setSupplierLastAuditAt(db.getSupplierLastAuditAt());
        entity.setSupplierAuditComment(db.getSupplierAuditComment());
        calcMargin(entity);
        entity.setLastModifyTime(new Date());
        entity.setLastModifyUserId(UserProvider.getLoginUserId());
        this.updateById(entity);
        saveSuppliers(id, form.getTableSupplier());
        saveBarcodes(id, form.getTableBarcode());
        saveWarehouses(id, form.getTableWarehouse());
        // 已同步商品改资料后，池内快照同步刷新，避免需求池仍显示旧名称/旧报价
        if (Integer.valueOf(1).equals(entity.getClueSyncStatus())) {
            upsertCluePool(this.getById(id));
        }
    }

    @Override
    @DSTransactional
    public void delete(String id) {
        requirePermission("btn_remove");
        KcgProductEntity product = this.getById(id);
        if (product == null) {
            return;
        }
        if (!Integer.valueOf(1).equals(product.getRecycleStatus())) {
            throw new RuntimeException("请先将商品放入回收站，再执行永久删除");
        }
        deleteChildren(id);
        this.removeById(id);
    }

    @Override
    @DSTransactional
    public void batchDelete(List<String> ids) {
        requirePermission("btn_batchRemove");
        if (ids != null && !ids.isEmpty()) {
            for (String id : ids) {
                KcgProductEntity product = this.getById(id);
                if (product != null && !Integer.valueOf(1).equals(product.getRecycleStatus())) {
                    throw new RuntimeException("请先将商品放入回收站，再执行永久删除");
                }
                deleteChildren(id);
            }
            this.removeByIds(ids);
        }
    }

    @Override
    @DSTransactional
    public void moveToRecycleBin(List<String> ids) {
        if (ids == null || ids.isEmpty()) {
            throw new RuntimeException("请先选择商品");
        }
        Date now = new Date();
        String userId = UserProvider.getLoginUserId();
        for (String id : ids) {
            if (StringUtil.isEmpty(id)) {
                continue;
            }
            KcgProductEntity product = this.getById(id);
            if (product == null || Integer.valueOf(1).equals(product.getRecycleStatus())) {
                continue;
            }
            com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper<KcgProductEntity> update =
                    new com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper<>();
            update.eq(KcgProductEntity::getId, id)
                    .set(KcgProductEntity::getRecycleStatus, 1)
                    .set(KcgProductEntity::getLastModifyTime, now)
                    .set(KcgProductEntity::getLastModifyUserId, userId);
            this.update(update);
            baseMapper.removeCluePool(id);
            kcgPreCoopProductService.invalidateByProduct(id);
        }
    }

    @Override
    @DSTransactional
    public void restoreFromRecycleBin(List<String> ids) {
        if (ids == null || ids.isEmpty()) {
            throw new RuntimeException("请先选择商品");
        }
        Date now = new Date();
        String userId = UserProvider.getLoginUserId();
        for (String id : ids) {
            if (StringUtil.isEmpty(id)) {
                continue;
            }
            KcgProductEntity product = this.getById(id);
            if (product == null || !Integer.valueOf(1).equals(product.getRecycleStatus())) {
                continue;
            }
            com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper<KcgProductEntity> update =
                    new com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper<>();
            update.eq(KcgProductEntity::getId, id)
                    .set(KcgProductEntity::getRecycleStatus, 0)
                    .set(KcgProductEntity::getLastModifyTime, now)
                    .set(KcgProductEntity::getLastModifyUserId, userId);
            this.update(update);
            if (Integer.valueOf(1).equals(product.getClueSyncStatus())) {
                upsertCluePool(product);
            }
            if ("passed".equals(product.getProductAuditStatus())
                    && "passed".equals(product.getSupplierAuditStatus())) {
                kcgPreCoopProductService.trySyncPreCoopByProduct(id);
            }
        }
    }

    private static void requirePermission(String permissionCode) {
        if (!Boolean.TRUE.equals(UserProvider.getUser().getIsAdministrator())) {
            throw new cn.dev33.satoken.exception.NotPermissionException(permissionCode);
        }
        StpUtil.checkPermission(permissionCode);
    }

    @Override
    @DSTransactional
    public Map<String, Object> syncCluePool(List<String> ids) {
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
            KcgProductEntity entity = this.getById(id);
            if (entity == null) {
                Map<String, Object> item = new LinkedHashMap<>();
                item.put("id", id);
                item.put("sku", id);
                item.put("reason", "商品不存在");
                fail.add(item);
                continue;
            }
            if (Integer.valueOf(1).equals(entity.getRecycleStatus())) {
                Map<String, Object> item = new LinkedHashMap<>();
                item.put("id", id);
                item.put("sku", entity.getSkuCode());
                item.put("reason", "商品已在回收站中");
                fail.add(item);
                continue;
            }
            if (Integer.valueOf(1).equals(entity.getClueSyncStatus())) {
                // 主档已标记同步但池内缺记录（历史数据/批量同步丢失），本次补齐而不是直接跳过
                upsertCluePool(entity);
                skipped++;
                continue;
            }
            entity.setClueSyncStatus(1);
            entity.setClueSyncTime(now);
            entity.setLastModifyTime(now);
            entity.setLastModifyUserId(userId);
            this.updateById(entity);
            upsertCluePool(entity);
            synced++;
        }
        result.put("success", fail.isEmpty());
        result.put("synced", synced);
        result.put("skipped", skipped);
        result.put("fail", fail);
        result.put("message", "已同步 " + synced + " 件到补货商品库"
                + (skipped > 0 ? "，跳过已同步 " + skipped + " 件" : "")
                + (fail.isEmpty() ? "" : "，失败 " + fail.size() + " 件"));
        return result;
    }

    /**
     * 同步到采购需求池（mt_kcg_clue_pool）。需求池按 productId 唯一，
     * 重复同步按主档最新资料覆盖，保证“提示已同步”与池内实际可查一致。
     */
    private void upsertCluePool(KcgProductEntity p) {
        if (p == null || StringUtil.isEmpty(p.getId())) {
            return;
        }
        baseMapper.upsertCluePool(p.getId(), p.getSkuCode(), p.getProductName(), p.getBrand(),
                p.getDefaultSupplierName(), p.getPurchasePrice(), p.getSpecModel(), p.getMainImage());
    }

    @Override
    public Map<String, Object> findByBarcode(String barcode, String excludeId) {
        Map<String, Object> result = new LinkedHashMap<>();
        String code = barcode == null ? "" : barcode.trim();
        if (StringUtil.isEmpty(code)) {
            result.put("exists", false);
            return result;
        }
        QueryWrapper<KcgProductEntity> qw = new QueryWrapper<>();
        qw.eq("barcode", code);
        if (StringUtil.isNotEmpty(excludeId)) {
            qw.ne("f_id", excludeId);
        }
        qw.orderByAsc("f_creator_time").last("LIMIT 1");
        List<KcgProductEntity> found = this.list(qw);
        if (found == null || found.isEmpty()) {
            result.put("exists", false);
            return result;
        }
        KcgProductEntity p = found.get(0);
        result.put("exists", true);
        result.put("id", p.getId());
        result.put("productName", p.getProductName());
        result.put("skuCode", p.getSkuCode());
        result.put("supplierCount", productSupplierMapper.listByForeignId(p.getId()).size());
        return result;
    }

    @Override
    public List<Map<String, Object>> listSupplierOptions() {
        List<Map<String, Object>> list = productSupplierMapper.listSupplierOptions();
        return list != null ? list : new ArrayList<>();
    }

    @Override
    @DSTransactional
    public Map<String, Object> batchLinkSupplier(KcgProductBatchLinkSupplierForm form) {
        Map<String, Object> result = new LinkedHashMap<>();
        List<Map<String, Object>> details = new ArrayList<>();
        int linked = 0;
        int skipped = 0;
        int failed = 0;

        if (form == null || form.getProductIds() == null || form.getProductIds().isEmpty()) {
            result.put("linked", 0);
            result.put("skipped", 0);
            result.put("failed", 0);
            result.put("message", "请先勾选商品");
            result.put("details", details);
            return result;
        }
        if (StringUtil.isEmpty(form.getSupplierId())) {
            result.put("linked", 0);
            result.put("skipped", 0);
            result.put("failed", form.getProductIds().size());
            result.put("message", "请选择供应商");
            result.put("details", details);
            return result;
        }

        Map<String, Object> supplier = productSupplierMapper.getSupplierOptionById(form.getSupplierId());
        if (supplier == null || supplier.isEmpty()) {
            result.put("linked", 0);
            result.put("skipped", 0);
            result.put("failed", form.getProductIds().size());
            result.put("message", "供应商不存在或已停用");
            result.put("details", details);
            return result;
        }

        String supplierCode = str(supplier.get("supplierCode"));
        String supplierName = str(supplier.get("supplierName"));
        String currency = str(supplier.get("currency"));
        if (StringUtil.isEmpty(currency)) {
            currency = "CNY";
        }
        boolean forceDefault = Boolean.TRUE.equals(form.getSetAsDefault());

        for (String productId : form.getProductIds()) {
            Map<String, Object> row = new HashMap<>();
            row.put("productId", productId);
            if (StringUtil.isEmpty(productId)) {
                failed++;
                row.put("status", "failed");
                row.put("reason", "商品ID为空");
                details.add(row);
                continue;
            }
            KcgProductEntity product = this.getById(productId);
            if (product == null) {
                failed++;
                row.put("status", "failed");
                row.put("reason", "商品不存在");
                details.add(row);
                continue;
            }
            row.put("productName", product.getProductName());
            row.put("skuCode", product.getSkuCode());

            if (productSupplierMapper.countByProductAndSupplier(productId, form.getSupplierId()) > 0) {
                skipped++;
                row.put("status", "skipped");
                row.put("reason", "已关联该供应商");
                details.add(row);
                continue;
            }

            try {
                List<KcgProductSupplierEntity> existing = productSupplierMapper.listByForeignId(productId);
                boolean hasDefault = false;
                long maxSort = -1;
                if (existing != null) {
                    for (KcgProductSupplierEntity e : existing) {
                        if (e == null) {
                            continue;
                        }
                        if (e.getIsDefaultSupplier() != null && e.getIsDefaultSupplier() == 1) {
                            hasDefault = true;
                        }
                        if (e.getSortCode() != null && e.getSortCode() > maxSort) {
                            maxSort = e.getSortCode();
                        }
                    }
                }
                boolean asDefault = forceDefault || !hasDefault;

                if (asDefault && existing != null) {
                    for (KcgProductSupplierEntity e : existing) {
                        if (e != null && e.getIsDefaultSupplier() != null && e.getIsDefaultSupplier() == 1) {
                            e.setIsDefaultSupplier(0);
                            productSupplierMapper.updateById(e);
                        }
                    }
                }

                KcgProductSupplierEntity ent = new KcgProductSupplierEntity();
                ent.setId(RandomUtil.uuId());
                ent.setForeignId(productId);
                ent.setSupplierId(form.getSupplierId());
                fillSupplierSnapshot(ent, supplier);
                ent.setPurchaseUnit(StringUtil.isNotEmpty(product.getPurchaseUnit()) ? product.getPurchaseUnit() : product.getSalesUnit());
                ent.setIsDefaultSupplier(asDefault ? 1 : 0);
                if (StringUtil.isEmpty(ent.getTaxInclusive())) {
                    ent.setTaxInclusive("含税");
                }
                if (StringUtil.isEmpty(ent.getVerifyPath())) {
                    ent.setVerifyPath("cn_audit");
                }
                if (StringUtil.isEmpty(ent.getVerifyStatus())) {
                    ent.setVerifyStatus("pending");
                }
                ent.setSortCode(maxSort + 1);
                productSupplierMapper.insert(ent);

                if (asDefault) {
                    product.setDefaultSupplierId(form.getSupplierId());
                    product.setDefaultSupplierCode(supplierCode);
                    product.setDefaultSupplierName(supplierName);
                    this.updateById(product);
                }

                linked++;
                row.put("status", "linked");
                row.put("reason", asDefault ? "已关联并设为默认" : "已关联");
                details.add(row);
            } catch (Exception ex) {
                failed++;
                row.put("status", "failed");
                row.put("reason", ex.getMessage() != null ? ex.getMessage() : "关联失败");
                details.add(row);
            }
        }

        result.put("linked", linked);
        result.put("skipped", skipped);
        result.put("failed", failed);
        result.put("supplierId", form.getSupplierId());
        result.put("supplierName", supplierName);
        result.put("message", "成功关联 " + linked + " 件，跳过 " + skipped + " 件，失败 " + failed + " 件");
        result.put("details", details);
        return result;
    }

    /**
     * 从供应商管理主档自动带入可映射字段到商品-供应商子表
     */
    private void fillSupplierSnapshot(KcgProductSupplierEntity ent, Map<String, Object> supplier) {
        if (ent == null || supplier == null) {
            return;
        }
        ent.setSupplierCode(str(supplier.get("supplierCode")));
        ent.setSupplierName(str(supplier.get("supplierName")));
        ent.setSupplierType(str(supplier.get("supplierType")));
        ent.setMainCategory(str(supplier.get("mainCategory")));
        ent.setSettleType(str(supplier.get("settleType")));
        ent.setInvoiceType(str(supplier.get("invoiceType")));
        String currency = str(supplier.get("currency"));
        ent.setCurrency(StringUtil.isNotEmpty(currency) ? currency : "CNY");
        ent.setTaxRate(toBigDecimal(supplier.get("taxRate")));
        ent.setContactName(str(supplier.get("contactName")));
        ent.setContactPhone(str(supplier.get("contactPhone")));
        ent.setContactEmail(str(supplier.get("contactEmail")));
        ent.setPartnerLevel(str(supplier.get("partnerLevel")));
        ent.setBuyerOwner(str(supplier.get("buyerOwner")));
        ent.setBankName(str(supplier.get("bankName")));
        ent.setBankAccountNo(str(supplier.get("bankAccountNo")));
        ent.setLeadTimeDays(toInt(supplier.get("leadTimeDays")));
        ent.setMoq(toBigDecimal(supplier.get("minOrderQty")));
        ent.setSupplierRegion(str(supplier.get("supplierRegion")));
        String city = str(supplier.get("countryCity"));
        if (StringUtil.isEmpty(city)) {
            city = str(supplier.get("provinceCityDistrict"));
        }
        ent.setCountryCity(city);
        ent.setLegalPerson(str(supplier.get("legalPerson")));
        ent.setRegAddress(str(supplier.get("regAddress")));
        String bizAddr = str(supplier.get("businessAddress"));
        if (StringUtil.isEmpty(bizAddr)) {
            bizAddr = str(supplier.get("detailAddress"));
        }
        ent.setBusinessAddress(bizAddr);

        Integer priceValidDays = toInt(supplier.get("priceValidDays"));
        if (priceValidDays != null && priceValidDays > 0) {
            LocalDate expiry = LocalDate.now().plusDays(priceValidDays);
            ent.setPriceExpiryDate(Date.from(expiry.atStartOfDay(ZoneId.systemDefault()).toInstant()));
            ent.setPriceEffectiveDate(new Date());
        }

        StringBuilder remark = new StringBuilder();
        if (StringUtil.isNotEmpty(ent.getCurrency())) {
            remark.append("结算币种:").append(ent.getCurrency());
        }
        if (StringUtil.isNotEmpty(ent.getSettleType())) {
            if (remark.length() > 0) remark.append("；");
            remark.append("结算方式:").append(ent.getSettleType());
        }
        String warehouse = str(supplier.get("defaultWarehouse"));
        if (StringUtil.isNotEmpty(warehouse)) {
            if (remark.length() > 0) remark.append("；");
            remark.append("默认仓:").append(warehouse);
        }
        String supplyRemark = str(supplier.get("supplyRemark"));
        if (StringUtil.isNotEmpty(supplyRemark)) {
            if (remark.length() > 0) remark.append("；");
            remark.append(supplyRemark);
        }
        if (remark.length() > 0) {
            ent.setPurchaseRemark(remark.toString());
        }
    }

    private static String str(Object v) {
        return v == null ? null : String.valueOf(v);
    }

    private static Integer toInt(Object v) {
        if (v == null || "".equals(v)) {
            return null;
        }
        try {
            return Integer.valueOf(String.valueOf(v).trim());
        } catch (Exception e) {
            try {
                return new BigDecimal(String.valueOf(v).trim()).intValue();
            } catch (Exception ex) {
                return null;
            }
        }
    }

    private static BigDecimal toBigDecimal(Object v) {
        if (v == null || "".equals(v)) {
            return null;
        }
        try {
            return new BigDecimal(String.valueOf(v).trim());
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * 供货子表里的 supplierName/supplierCode 是关联当时的快照。
     * 供应商改名后详情页要显示最新名称，这里按 supplierId 实时取供应商主档覆盖。
     */
    private void refreshSupplierNames(List<KcgProductSupplierEntity> suppliers) {
        if (suppliers == null || suppliers.isEmpty()) {
            return;
        }
        List<String> ids = new ArrayList<>();
        for (KcgProductSupplierEntity s : suppliers) {
            if (s != null && StringUtil.isNotEmpty(s.getSupplierId())) {
                ids.add(s.getSupplierId());
            }
        }
        if (ids.isEmpty()) {
            return;
        }
        List<Map<String, Object>> latest = productSupplierMapper.listSupplierNamesByIds(ids);
        if (latest == null || latest.isEmpty()) {
            return;
        }
        Map<String, Map<String, Object>> byId = new HashMap<>();
        for (Map<String, Object> m : latest) {
            byId.put(String.valueOf(m.get("id")), m);
        }
        for (KcgProductSupplierEntity s : suppliers) {
            if (s == null) {
                continue;
            }
            Map<String, Object> m = byId.get(s.getSupplierId());
            if (m == null) {
                continue;
            }
            Object name = m.get("supplierName");
            Object code = m.get("supplierCode");
            if (name != null && StringUtil.isNotEmpty(String.valueOf(name))) {
                s.setSupplierName(String.valueOf(name));
            }
            if (code != null && StringUtil.isNotEmpty(String.valueOf(code))) {
                s.setSupplierCode(String.valueOf(code));
            }
        }
    }

    /**
     * 装箱数按“箱/盒”这类不可拆分单位换算，必须是正整数；0.5 之类的半箱会导致后续换算错乱。
     */
    private void validateSupplierCaseQty(List<KcgProductSupplierModel> rows) {
        if (rows == null) {
            return;
        }
        for (KcgProductSupplierModel r : rows) {
            if (r == null || r.getSupplierCaseQty() == null) {
                continue;
            }
            BigDecimal qty = r.getSupplierCaseQty();
            if (qty.compareTo(BigDecimal.ZERO) <= 0 || qty.stripTrailingZeros().scale() > 0) {
                String who = StringUtil.isNotEmpty(r.getSupplierName()) ? r.getSupplierName() : "供应商";
                throw new RuntimeException("「" + who + "」的装箱数必须为正整数，当前为 " + qty.stripTrailingZeros().toPlainString());
            }
        }
    }

    private void deleteChildren(String productId) {
        baseMapper.removeCluePool(productId);
        productSupplierTierMapper.deleteByProductId(productId);
        productBarcodeMapper.deleteByForeignId(productId);
        productWarehouseMapper.deleteByForeignId(productId);
        productSupplierMapper.deleteByForeignId(productId);
    }

    private void saveSuppliers(String productId, List<KcgProductSupplierModel> rows) {
        List<KcgProductSupplierEntity> oldRows = productSupplierMapper.listByForeignId(productId);
        if (oldRows != null) {
            for (KcgProductSupplierEntity old : oldRows) {
                if (old != null && StringUtil.isNotEmpty(old.getId())) {
                    productSupplierTierMapper.deleteByForeignId(old.getId());
                }
            }
        }
        productSupplierTierMapper.deleteByProductId(productId);
        productSupplierMapper.deleteByForeignId(productId);
        if (rows == null || rows.isEmpty()) {
            return;
        }
        long sort = 0;
        for (KcgProductSupplierModel row : rows) {
            if (row == null || StringUtil.isEmpty(row.getSupplierId())) {
                continue;
            }
            KcgProductSupplierEntity ent = JsonUtil.getJsonToBean(row, KcgProductSupplierEntity.class);
            ent.setId(RandomUtil.uuId());
            ent.setForeignId(productId);
            if (ent.getIsDefaultSupplier() == null) {
                ent.setIsDefaultSupplier(0);
            }
            if (StringUtil.isEmpty(ent.getTaxInclusive())) {
                ent.setTaxInclusive("含税");
            }
            ent.setSortCode(sort++);
            productSupplierMapper.insert(ent);
            saveTiers(ent.getId(), productId, row.getTiers());
        }
    }

    private void saveTiers(String supplierRowId, String productId, List<KcgProductSupplierTierModel> tiers) {
        if (tiers == null || tiers.isEmpty()) {
            return;
        }
        long sort = 0;
        for (KcgProductSupplierTierModel tier : tiers) {
            if (tier == null) {
                continue;
            }
            KcgProductSupplierTierEntity ent = JsonUtil.getJsonToBean(tier, KcgProductSupplierTierEntity.class);
            ent.setId(RandomUtil.uuId());
            ent.setForeignId(supplierRowId);
            ent.setProductId(productId);
            ent.setSortCode(sort++);
            productSupplierTierMapper.insert(ent);
        }
    }

    private void saveBarcodes(String productId, List<KcgProductBarcodeModel> rows) {
        productBarcodeMapper.deleteByForeignId(productId);
        if (rows == null || rows.isEmpty()) {
            return;
        }
        for (KcgProductBarcodeModel row : rows) {
            if (row == null || StringUtil.isEmpty(row.getBarcodeValue())) {
                continue;
            }
            KcgProductBarcodeEntity ent = JsonUtil.getJsonToBean(row, KcgProductBarcodeEntity.class);
            ent.setId(RandomUtil.uuId());
            ent.setForeignId(productId);
            if (ent.getIsPrimaryBarcode() == null) {
                ent.setIsPrimaryBarcode(0);
            }
            if (ent.getBarcodeStatus() == null) {
                ent.setBarcodeStatus(1);
            }
            productBarcodeMapper.insert(ent);
        }
    }

    private void saveWarehouses(String productId, List<KcgProductWarehouseModel> rows) {
        productWarehouseMapper.deleteByForeignId(productId);
        if (rows == null || rows.isEmpty()) {
            return;
        }
        long sort = 0;
        for (KcgProductWarehouseModel row : rows) {
            if (row == null || StringUtil.isEmpty(row.getWarehouseId())) {
                continue;
            }
            KcgProductWarehouseEntity ent = JsonUtil.getJsonToBean(row, KcgProductWarehouseEntity.class);
            ent.setId(RandomUtil.uuId());
            ent.setForeignId(productId);
            ent.setSortCode(sort++);
            productWarehouseMapper.insert(ent);
        }
    }

    /**
     * 从子表回写主表默认供应商与当前有效采购价
     */
    private void syncDefaultFromSuppliers(KcgProductForm form) {
        List<KcgProductSupplierModel> rows = form.getTableSupplier();
        if (rows == null || rows.isEmpty()) {
            return;
        }
        KcgProductSupplierModel def = null;
        for (KcgProductSupplierModel r : rows) {
            if (r != null && r.getIsDefaultSupplier() != null && r.getIsDefaultSupplier() == 1) {
                def = r;
                break;
            }
        }
        if (def == null) {
            def = rows.get(0);
            if (def != null) {
                def.setIsDefaultSupplier(1);
            }
        }
        if (def != null && StringUtil.isNotEmpty(def.getSupplierId())) {
            form.setDefaultSupplierId(def.getSupplierId());
            form.setDefaultSupplierCode(def.getSupplierCode());
            form.setDefaultSupplierName(def.getSupplierName());
        }
        KcgProductSupplierModel active = findActivePrice(rows);
        if (active != null && active.getSupplierPurchasePrice() != null) {
            form.setPurchasePrice(active.getSupplierPurchasePrice());
            if (active.getTaxRate() != null) {
                form.setTaxRate(active.getTaxRate().stripTrailingZeros().toPlainString());
            }
        }
    }

    private KcgProductSupplierModel findActivePrice(List<KcgProductSupplierModel> rows) {
        LocalDate today = LocalDate.now();
        KcgProductSupplierModel best = null;
        for (KcgProductSupplierModel r : rows) {
            if (r == null || r.getSupplierPurchasePrice() == null) {
                continue;
            }
            LocalDate start = toLocalDate(r.getPriceEffectiveDate());
            LocalDate end = toLocalDate(r.getPriceExpiryDate());
            boolean started = start == null || !start.isAfter(today);
            boolean notExpired = end == null || !end.isBefore(today);
            if (started && notExpired) {
                if (best == null) {
                    best = r;
                } else if (r.getIsDefaultSupplier() != null && r.getIsDefaultSupplier() == 1) {
                    best = r;
                }
            }
        }
        if (best == null) {
            for (KcgProductSupplierModel r : rows) {
                if (r != null && r.getSupplierPurchasePrice() != null) {
                    return r;
                }
            }
        }
        return best;
    }

    private LocalDate toLocalDate(Date d) {
        if (d == null) {
            return null;
        }
        return d.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
    }

    private String nextSku() {
        String day = new SimpleDateFormat("yyyyMMdd").format(new Date());
        int rnd = ThreadLocalRandom.current().nextInt(1000, 9999);
        return "KCG" + day + rnd;
    }

    private void calcMargin(KcgProductEntity entity) {
        BigDecimal sale = entity.getSalePrice();
        BigDecimal buy = entity.getPurchasePrice();
        if (sale != null && buy != null && sale.compareTo(BigDecimal.ZERO) > 0) {
            BigDecimal margin = sale.subtract(buy)
                    .multiply(BigDecimal.valueOf(100))
                    .divide(sale, 2, RoundingMode.HALF_UP);
            entity.setGrossMargin(margin);
        }
    }

    /**
     * 列表实时汇总：库存 / 线索单 / 门店单 / 供应商数 / 报价区间
     */
    private void fillRuntimeAggregates(List<KcgProductEntity> records) {
        if (records == null || records.isEmpty()) {
            return;
        }
        List<String> ids = new ArrayList<>();
        for (KcgProductEntity e : records) {
            if (e != null && StringUtil.isNotEmpty(e.getId())) {
                ids.add(e.getId());
            }
        }
        if (ids.isEmpty()) {
            return;
        }
        try {
            Map<String, Integer> supplierCnt = toIntMap(queryAgg(() -> baseMapper.countSuppliersByProductIds(ids)), "productId", "cnt");
            Map<String, BigDecimal> domestic = new HashMap<>();
            Map<String, BigDecimal> usFromWh = new HashMap<>();
            for (Map<String, Object> row : queryAgg(() -> baseMapper.sumWarehouseStockByProductIds(ids))) {
                String pid = str(row.get("productId"));
                domestic.put(pid, nz(toBigDecimal(row.get("domesticQty"))));
                usFromWh.put(pid, nz(toBigDecimal(row.get("usQty"))));
            }
            Map<String, BigDecimal> overseas = toDecimalMap(queryAgg(() -> baseMapper.sumOverseasStockByProductIds(ids)), "productId", "qty");
            Map<String, BigDecimal> transit = toDecimalMap(queryAgg(() -> baseMapper.sumTransitStockByProductIds(ids)), "productId", "qty");
            Map<String, Object[]> clue = toCountQtyMap(queryAgg(() -> baseMapper.sumClueOrdersByProductIds(ids)));
            Map<String, Object[]> store = toCountQtyMap(queryAgg(() -> baseMapper.sumStoreOrdersByProductIds(ids)));
            Map<String, Map<String, Object>> price = new HashMap<>();
            for (Map<String, Object> row : queryAgg(() -> baseMapper.sumPriceRangeByProductIds(ids))) {
                price.put(str(row.get("productId")), row);
            }

            for (KcgProductEntity e : records) {
                if (e == null || StringUtil.isEmpty(e.getId())) {
                    continue;
                }
                String id = e.getId();
                e.setSupplierCount(supplierCnt.getOrDefault(id, 0));
                BigDecimal d = domestic.get(id);
                if (d == null && e.getAvailableStock() != null) {
                    d = e.getAvailableStock();
                }
                e.setDomesticStock(d != null ? d : BigDecimal.ZERO);
                e.setTransitStock(transit.getOrDefault(id, BigDecimal.ZERO));
                BigDecimal us = overseas.get(id);
                if (us == null) {
                    us = usFromWh.get(id);
                }
                e.setUsStock(us != null ? us : BigDecimal.ZERO);

                Object[] c = clue.get(id);
                e.setClueOrderCount(c != null ? (Integer) c[0] : 0);
                e.setClueOrderQty(c != null ? (BigDecimal) c[1] : BigDecimal.ZERO);
                Object[] s = store.get(id);
                e.setStoreOrderCount(s != null ? (Integer) s[0] : 0);
                e.setStoreOrderQty(s != null ? (BigDecimal) s[1] : BigDecimal.ZERO);

                Map<String, Object> pr = price.get(id);
                if (pr != null) {
                    e.setPriceRangeCny(formatRange(pr.get("minCny"), pr.get("maxCny"), "CNY"));
                    e.setPriceRangeUsd(formatRange(pr.get("minUsd"), pr.get("maxUsd"), "USD"));
                }
            }
        } catch (Exception ignore) {
            // 汇总表缺失时不影响主列表
        }
    }

    private List<Map<String, Object>> queryAgg(java.util.concurrent.Callable<List<Map<String, Object>>> call) {
        try {
            return safeList(call.call());
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    private static BigDecimal nz(BigDecimal v) {
        return v != null ? v : BigDecimal.ZERO;
    }

    private static List<Map<String, Object>> safeList(List<Map<String, Object>> list) {
        return list != null ? list : new ArrayList<>();
    }

    private static Map<String, Integer> toIntMap(List<Map<String, Object>> rows, String key, String val) {
        Map<String, Integer> map = new HashMap<>();
        for (Map<String, Object> row : safeList(rows)) {
            map.put(str(row.get(key)), toInt(row.get(val)) != null ? toInt(row.get(val)) : 0);
        }
        return map;
    }

    private static Map<String, BigDecimal> toDecimalMap(List<Map<String, Object>> rows, String key, String val) {
        Map<String, BigDecimal> map = new HashMap<>();
        for (Map<String, Object> row : safeList(rows)) {
            BigDecimal v = toBigDecimal(row.get(val));
            map.put(str(row.get(key)), v != null ? v : BigDecimal.ZERO);
        }
        return map;
    }

    private static Map<String, Object[]> toCountQtyMap(List<Map<String, Object>> rows) {
        Map<String, Object[]> map = new HashMap<>();
        for (Map<String, Object> row : safeList(rows)) {
            Integer cnt = toInt(row.get("cnt"));
            BigDecimal qty = toBigDecimal(row.get("qty"));
            map.put(str(row.get("productId")), new Object[]{
                    cnt != null ? cnt : 0,
                    qty != null ? qty : BigDecimal.ZERO
            });
        }
        return map;
    }

    private static String formatRange(Object min, Object max, String currency) {
        BigDecimal a = toBigDecimal(min);
        BigDecimal b = toBigDecimal(max);
        if (a == null && b == null) {
            return null;
        }
        if (a == null) {
            a = b;
        }
        if (b == null) {
            b = a;
        }
        if (a.compareTo(b) == 0) {
            return currency + " " + a.stripTrailingZeros().toPlainString();
        }
        return currency + " " + a.stripTrailingZeros().toPlainString() + " ~ " + b.stripTrailingZeros().toPlainString();
    }

    @Override
    public Map<String, Object> exportTemplate() {
        String csv = "商品名称,商品条码,品牌,一级类目,二级类目,规格型号,销售单位,商品状态,备注\n"
                + "示例商品,6900000000000,示例品牌,食品,休闲食品,250g,盒,enabled,\n";
        return filePayload("商品导入模板.csv", csv);
    }

    @Override
    public Map<String, Object> exportData(KcgProductPagination pagination, List<String> ids) {
        List<KcgProductEntity> rows;
        if (ids != null && !ids.isEmpty()) {
            rows = this.listByIds(ids);
            fillRuntimeAggregates(rows);
        } else {
            if (pagination == null) {
                pagination = new KcgProductPagination();
            }
            if (pagination.getPageSize() <= 0 || pagination.getPageSize() > 5000) {
                pagination.setPageSize(5000);
            }
            if (pagination.getCurrentPage() <= 0) {
                pagination.setCurrentPage(1);
            }
            rows = getList(pagination);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("系统商品ID,SKU,商品名称,商品条码,品牌,一级类目,二级类目,规格型号,默认供应商,采购价,国内仓,头程在途,美国仓,线索单数,线索数量,门店单数,门店数量,商品状态,线索同步\n");
        if (rows != null) {
            for (KcgProductEntity e : rows) {
                if (e == null) continue;
                sb.append(csv(e.getKcgId())).append(',')
                        .append(csv(e.getSkuCode())).append(',')
                        .append(csv(e.getProductName())).append(',')
                        .append(csv(e.getBarcode())).append(',')
                        .append(csv(e.getBrand())).append(',')
                        .append(csv(e.getCategory1())).append(',')
                        .append(csv(e.getCategory2())).append(',')
                        .append(csv(e.getSpecModel())).append(',')
                        .append(csv(e.getDefaultSupplierName())).append(',')
                        .append(csv(e.getPurchasePrice())).append(',')
                        .append(csv(e.getDomesticStock())).append(',')
                        .append(csv(e.getTransitStock())).append(',')
                        .append(csv(e.getUsStock())).append(',')
                        .append(csv(e.getClueOrderCount())).append(',')
                        .append(csv(e.getClueOrderQty())).append(',')
                        .append(csv(e.getStoreOrderCount())).append(',')
                        .append(csv(e.getStoreOrderQty())).append(',')
                        .append(csv(e.getProductStatus())).append(',')
                        .append(e.getClueSyncStatus() != null && e.getClueSyncStatus() == 1 ? "已同步" : "未同步")
                        .append('\n');
            }
        }
        return filePayload("商品导出_" + new SimpleDateFormat("yyyyMMddHHmmss").format(new Date()) + ".csv", sb.toString());
    }

    @Override
    @DSTransactional
    public Map<String, Object> importData(MultipartFile file) {
        Map<String, Object> result = new LinkedHashMap<>();
        List<Map<String, Object>> fails = new ArrayList<>();
        int success = 0;
        if (file == null || file.isEmpty()) {
            result.put("success", 0);
            result.put("failed", 0);
            result.put("message", "请上传文件");
            result.put("fails", fails);
            return result;
        }
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(file.getInputStream(), StandardCharsets.UTF_8))) {
            String line;
            int lineNo = 0;
            boolean headerSkipped = false;
            while ((line = reader.readLine()) != null) {
                lineNo++;
                if (line.startsWith("\uFEFF")) {
                    line = line.substring(1);
                }
                if (!headerSkipped) {
                    headerSkipped = true;
                    continue;
                }
                if (StringUtil.isEmpty(line.trim())) {
                    continue;
                }
                String[] cols = splitCsv(line);
                try {
                    KcgProductForm form = new KcgProductForm();
                    form.setProductName(cell(cols, 0));
                    form.setBarcode(cell(cols, 1));
                    form.setBrand(cell(cols, 2));
                    form.setCategory1(cell(cols, 3));
                    form.setCategory2(StringUtil.isNotEmpty(cell(cols, 4)) ? cell(cols, 4) : form.getCategory1());
                    form.setSpecModel(cell(cols, 5));
                    form.setSalesUnit(StringUtil.isNotEmpty(cell(cols, 6)) ? cell(cols, 6) : "盒");
                    form.setProductStatus(StringUtil.isNotEmpty(cell(cols, 7)) ? cell(cols, 7) : "enabled");
                    form.setInternalRemark(cell(cols, 8));
                    form.setMaterialType("finished");
                    form.setProductType("finished");
                    form.setSalePrice(BigDecimal.ZERO);
                    form.setCurrency("CNY");
                    if (StringUtil.isEmpty(form.getProductName())) {
                        throw new IllegalArgumentException("商品名称不能为空");
                    }
                    if (StringUtil.isEmpty(form.getBrand()) || StringUtil.isEmpty(form.getCategory1())) {
                        throw new IllegalArgumentException("品牌/一级类目不能为空");
                    }
                    create(form);
                    success++;
                } catch (Exception ex) {
                    Map<String, Object> fail = new HashMap<>();
                    fail.put("line", lineNo);
                    fail.put("reason", ex.getMessage() != null ? ex.getMessage() : "导入失败");
                    fails.add(fail);
                }
            }
        } catch (Exception e) {
            result.put("success", success);
            result.put("failed", fails.size() + 1);
            result.put("message", "读取文件失败: " + e.getMessage());
            result.put("fails", fails);
            return result;
        }
        result.put("success", success);
        result.put("failed", fails.size());
        result.put("message", "成功导入 " + success + " 条，失败 " + fails.size() + " 条");
        result.put("fails", fails);
        return result;
    }

    @Override
    public List<Map<String, Object>> listSupplierQuotes(String productId) {
        List<Map<String, Object>> list = new ArrayList<>();
        if (StringUtil.isEmpty(productId)) {
            return list;
        }
        List<KcgProductSupplierEntity> rows = productSupplierMapper.listByForeignId(productId);
        if (rows == null) {
            return list;
        }
        for (KcgProductSupplierEntity e : rows) {
            if (e == null) continue;
            Map<String, Object> m = new LinkedHashMap<>();
            m.put("id", e.getId());
            m.put("supplierId", e.getSupplierId());
            m.put("supplierCode", e.getSupplierCode());
            m.put("supplierName", e.getSupplierName());
            m.put("isDefaultSupplier", e.getIsDefaultSupplier());
            m.put("supplierPurchasePrice", e.getSupplierPurchasePrice());
            m.put("currency", e.getCurrency());
            m.put("taxInclusive", e.getTaxInclusive());
            m.put("taxRate", e.getTaxRate());
            m.put("moq", e.getMoq());
            m.put("leadTimeDays", e.getLeadTimeDays());
            m.put("purchaseUnit", e.getPurchaseUnit());
            m.put("priceEffectiveDate", e.getPriceEffectiveDate());
            m.put("priceExpiryDate", e.getPriceExpiryDate());
            m.put("supplierProductCode", e.getSupplierProductCode());
            m.put("outerBoxSize", e.getOuterBoxSize());
            m.put("shelfLifeMonths", e.getShelfLifeMonths());
            m.put("verifyStatus", e.getVerifyStatus());
            m.put("purchaseRemark", e.getPurchaseRemark());
            if (StringUtil.isNotEmpty(e.getSupplierId())) {
                Map<String, Object> live = productSupplierMapper.getSupplierNameById(e.getSupplierId());
                Map<String, Object> opt = productSupplierMapper.getSupplierOptionById(e.getSupplierId());
                if (live != null) {
                    if (live.get("supplierName") != null) {
                        m.put("supplierName", live.get("supplierName"));
                    }
                    if (live.get("supplierCode") != null) {
                        m.put("supplierCode", live.get("supplierCode"));
                    }
                }
                if (opt != null && opt.get("supplierStatus") != null) {
                    m.put("supplierStatus", opt.get("supplierStatus"));
                }
            }
            list.add(m);
        }
        return list;
    }

    @Override
    public List<Map<String, Object>> listClueOrders(String productId) {
        if (StringUtil.isEmpty(productId)) {
            return new ArrayList<>();
        }
        List<Map<String, Object>> list = baseMapper.listClueOrdersByProductId(productId);
        return list != null ? list : new ArrayList<>();
    }

    @Override
    public List<Map<String, Object>> listStoreOrders(String productId) {
        if (StringUtil.isEmpty(productId)) {
            return new ArrayList<>();
        }
        List<Map<String, Object>> list = baseMapper.listStoreOrdersByProductId(productId);
        return list != null ? list : new ArrayList<>();
    }

    private static Map<String, Object> filePayload(String name, String csv) {
        byte[] bom = {(byte) 0xEF, (byte) 0xBB, (byte) 0xBF};
        byte[] body = csv.getBytes(StandardCharsets.UTF_8);
        byte[] all = new byte[bom.length + body.length];
        System.arraycopy(bom, 0, all, 0, bom.length);
        System.arraycopy(body, 0, all, bom.length, body.length);
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("name", name);
        map.put("base64", Base64.getEncoder().encodeToString(all));
        map.put("contentType", "text/csv;charset=utf-8");
        return map;
    }

    @Override
    @DSTransactional
    public void submitAudit(String id, String type) {
        KcgProductEntity db = this.getById(id);
        if (db == null) {
            throw new RuntimeException("商品不存在");
        }
        boolean supplier = isSupplierAuditType(type);
        if (supplier) {
            assertHasLinkedSupplier(id);
        }
        String status = supplier
                ? (StringUtil.isNotEmpty(db.getSupplierAuditStatus()) ? db.getSupplierAuditStatus() : "draft")
                : (StringUtil.isNotEmpty(db.getProductAuditStatus()) ? db.getProductAuditStatus() : "draft");
        if ("auditing".equals(status) || "passed".equals(status)) {
            throw new RuntimeException((supplier ? "供应商审核" : "内部审核") + "当前状态不可再次提交");
        }
        Date now = new Date();
        String userId = UserProvider.getLoginUserId();
        com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper<KcgProductEntity> uw =
                new com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper<>();
        uw.eq(KcgProductEntity::getId, id)
                .set(KcgProductEntity::getLastModifyTime, now)
                .set(KcgProductEntity::getLastModifyUserId, userId);
        if (supplier) {
            uw.set(KcgProductEntity::getSupplierAuditStatus, "auditing")
                    .set(KcgProductEntity::getSupplierLastSubmitBy, userId)
                    .set(KcgProductEntity::getSupplierLastSubmitAt, now);
        } else {
            uw.set(KcgProductEntity::getProductAuditStatus, "auditing")
                    .set(KcgProductEntity::getLastSubmitBy, userId)
                    .set(KcgProductEntity::getLastSubmitAt, now);
        }
        this.update(uw);
    }

    @Override
    @DSTransactional
    public void audit(String id, String type, boolean pass, String comment) {
        KcgProductEntity db = this.getById(id);
        if (db == null) {
            throw new RuntimeException("商品不存在");
        }
        boolean supplier = isSupplierAuditType(type);
        String current = supplier ? db.getSupplierAuditStatus() : db.getProductAuditStatus();
        if (!"auditing".equals(current)) {
            throw new RuntimeException("仅【审核中】的" + (supplier ? "供应商审核" : "内部审核") + "可以操作");
        }
        // 供应商审核通过时再次校验，避免提交后关联被清空仍通过
        if (supplier && pass) {
            assertHasLinkedSupplier(id);
        }
        String next = pass ? "passed" : "rejected";
        Date now = new Date();
        String userId = UserProvider.getLoginUserId();
        com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper<KcgProductEntity> uw =
                new com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper<>();
        uw.eq(KcgProductEntity::getId, id)
                .set(KcgProductEntity::getLastModifyTime, now)
                .set(KcgProductEntity::getLastModifyUserId, userId);
        if (supplier) {
            uw.set(KcgProductEntity::getSupplierAuditStatus, next)
                    .set(KcgProductEntity::getSupplierLastAuditBy, userId)
                    .set(KcgProductEntity::getSupplierLastAuditAt, now)
                    .set(KcgProductEntity::getSupplierAuditComment, comment);
        } else {
            uw.set(KcgProductEntity::getProductAuditStatus, next)
                    .set(KcgProductEntity::getLastAuditBy, userId)
                    .set(KcgProductEntity::getLastAuditAt, now)
                    .set(KcgProductEntity::getAuditComment, comment);
        }
        this.update(uw);
        if (pass) {
            // 双方都通过才入预合作池
            KcgProductEntity latest = this.getById(id);
            if (latest != null
                    && "passed".equals(latest.getProductAuditStatus())
                    && "passed".equals(latest.getSupplierAuditStatus())) {
                kcgPreCoopProductService.trySyncPreCoopByProduct(id);
            }
        } else {
            kcgPreCoopProductService.invalidateByProduct(id);
        }
    }

    /** 供应商审核要求商品至少关联 1 家供应商 */
    private void assertHasLinkedSupplier(String productId) {
        List<KcgProductSupplierEntity> rows = productSupplierMapper.listByForeignId(productId);
        boolean has = false;
        if (rows != null) {
            for (KcgProductSupplierEntity e : rows) {
                if (e != null && StringUtil.isNotEmpty(e.getSupplierId())) {
                    has = true;
                    break;
                }
            }
        }
        if (!has) {
            throw new RuntimeException("请先关联供应商后再提交供应商审核");
        }
    }

    private static boolean isSupplierAuditType(String type) {
        return "supplier".equalsIgnoreCase(type) || "供应商".equals(type) || "供应商审核".equals(type);
    }

    private static String csv(Object v) {
        if (v == null) {
            return "";
        }
        String s = String.valueOf(v).replace("\"", "\"\"");
        if (s.contains(",") || s.contains("\"") || s.contains("\n")) {
            return "\"" + s + "\"";
        }
        return s;
    }

    private static String cell(String[] cols, int i) {
        if (cols == null || i >= cols.length) {
            return null;
        }
        String v = cols[i];
        return v != null ? v.trim() : null;
    }

    private static String[] splitCsv(String line) {
        List<String> out = new ArrayList<>();
        StringBuilder cur = new StringBuilder();
        boolean inQuote = false;
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (c == '"') {
                if (inQuote && i + 1 < line.length() && line.charAt(i + 1) == '"') {
                    cur.append('"');
                    i++;
                } else {
                    inQuote = !inQuote;
                }
            } else if (c == ',' && !inQuote) {
                out.add(cur.toString());
                cur.setLength(0);
            } else {
                cur.append(c);
            }
        }
        out.add(cur.toString());
        return out.toArray(new String[0]);
    }
}
