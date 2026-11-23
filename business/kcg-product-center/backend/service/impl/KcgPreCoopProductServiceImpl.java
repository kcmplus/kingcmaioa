package com.kingcmaioa.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.entity.KcgPreCoopProductEntity;
import com.kingcmaioa.mapper.KcgPreCoopProductMapper;
import com.kingcmaioa.model.kcgprecoopproduct.KcgPreCoopProductPagination;
import com.kingcmaioa.service.KcgPreCoopProductService;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 预合作商品
 */
@Service
public class KcgPreCoopProductServiceImpl
        extends SuperServiceImpl<KcgPreCoopProductMapper, KcgPreCoopProductEntity>
        implements KcgPreCoopProductService {

    @Override
    public List<KcgPreCoopProductEntity> getList(KcgPreCoopProductPagination pagination) {
        QueryWrapper<KcgPreCoopProductEntity> qw = new QueryWrapper<>();
        String status = StringUtil.isNotEmpty(pagination.getStatus()) ? pagination.getStatus() : "valid";
        qw.eq("status", status);
        if (StringUtil.isNotEmpty(pagination.getProductId())) {
            qw.eq("productId", pagination.getProductId());
        }
        if (StringUtil.isNotEmpty(pagination.getSupplierId())) {
            qw.eq("supplierId", pagination.getSupplierId());
        }
        if (StringUtil.isNotEmpty(pagination.getSkuCode())) {
            qw.like("skuCode", pagination.getSkuCode());
        }
        if (StringUtil.isNotEmpty(pagination.getKeyword())) {
            String kw = pagination.getKeyword().trim();
            qw.and(w -> w.like("productName", kw)
                    .or().like("skuCode", kw)
                    .or().like("barcode", kw)
                    .or().like("supplierName", kw)
                    .or().like("supplierCode", kw));
        }
        qw.orderByDesc("enteredAt").orderByDesc("f_id");
        Page<KcgPreCoopProductEntity> page = new Page<>(pagination.getCurrentPage(), pagination.getPageSize());
        IPage<KcgPreCoopProductEntity> result = this.page(page, qw);
        return pagination.setData(result.getRecords(), result.getTotal());
    }

    @Override
    public KcgPreCoopProductEntity getInfo(String id) {
        return this.getById(id);
    }

    @Override
    public int trySyncPreCoopByProduct(String productId) {
        if (StringUtil.isEmpty(productId)) {
            return 0;
        }
        List<Map<String, Object>> rows = this.baseMapper.listEligibleByProduct(productId);
        return upsertRows(rows);
    }

    @Override
    public int trySyncPreCoopBySupplier(String supplierId) {
        if (StringUtil.isEmpty(supplierId)) {
            return 0;
        }
        List<Map<String, Object>> rows = this.baseMapper.listEligibleBySupplier(supplierId);
        return upsertRows(rows);
    }

    @Override
    public int invalidateByProduct(String productId) {
        if (StringUtil.isEmpty(productId)) {
            return 0;
        }
        return this.baseMapper.invalidateByProduct(productId);
    }

    @Override
    public int invalidateBySupplier(String supplierId) {
        if (StringUtil.isEmpty(supplierId)) {
            return 0;
        }
        return this.baseMapper.invalidateBySupplier(supplierId);
    }

    @Override
    public List<Map<String, Object>> listProductsBySupplier(
            String supplierId, com.kingcmaioa.model.kcgsupplier.KcgSupplierProductPagination pagination) {
        if (StringUtil.isEmpty(supplierId)) {
            if (pagination != null) {
                return pagination.setData(java.util.Collections.emptyList(), 0);
            }
            return java.util.Collections.emptyList();
        }
        if (pagination == null) {
            pagination = new com.kingcmaioa.model.kcgsupplier.KcgSupplierProductPagination();
            pagination.setCurrentPage(1);
            pagination.setPageSize(20);
        }
        Page<Map<String, Object>> page = new Page<>(pagination.getCurrentPage(), pagination.getPageSize());
        IPage<Map<String, Object>> result = this.baseMapper.listProductsBySupplier(
                page,
                supplierId,
                StringUtil.isNotEmpty(pagination.getKeyword()) ? pagination.getKeyword().trim() : null,
                pagination.getProductAuditStatus(),
                pagination.getSupplierAuditStatus(),
                pagination.getProductStatus(),
                pagination.getInPreCoop());
        return pagination.setData(result.getRecords(), result.getTotal());
    }

    private int upsertRows(List<Map<String, Object>> rows) {
        if (rows == null || rows.isEmpty()) {
            return 0;
        }
        String userId = UserProvider.getLoginUserId();
        Date now = new Date();
        int count = 0;
        for (Map<String, Object> row : rows) {
            String productId = str(row.get("productId"));
            String supplierId = str(row.get("supplierId"));
            if (StringUtil.isEmpty(productId) || StringUtil.isEmpty(supplierId)) {
                continue;
            }
            KcgPreCoopProductEntity exist = this.baseMapper.findByProductAndSupplier(productId, supplierId);
            if (exist == null) {
                exist = new KcgPreCoopProductEntity();
                exist.setId(RandomUtil.uuId());
                exist.setCreatorTime(now);
                exist.setCreatorUserId(userId);
                exist.setEnteredAt(now);
                exist.setEnteredBy(userId);
            }
            fillFromRow(exist, row);
            exist.setStatus("valid");
            exist.setLastModifyTime(now);
            exist.setLastModifyUserId(userId);
            if (exist.getEnteredAt() == null) {
                exist.setEnteredAt(now);
                exist.setEnteredBy(userId);
            }
            this.saveOrUpdate(exist);
            count++;
        }
        return count;
    }

    private void fillFromRow(KcgPreCoopProductEntity ent, Map<String, Object> row) {
        ent.setProductId(str(row.get("productId")));
        ent.setSupplierId(str(row.get("supplierId")));
        ent.setSourceProductSupplierId(str(row.get("sourceProductSupplierId")));
        ent.setSkuCode(str(row.get("skuCode")));
        ent.setSpuCode(str(row.get("spuCode")));
        ent.setProductName(str(row.get("productName")));
        ent.setBarcode(str(row.get("barcode")));
        ent.setBrand(str(row.get("brand")));
        ent.setProductStatus(str(row.get("productStatus")));
        ent.setProductAuditStatus(str(row.get("productAuditStatus")));
        String supplierCode = str(row.get("liveSupplierCode"));
        if (StringUtil.isEmpty(supplierCode)) {
            supplierCode = str(row.get("supplierCode"));
        }
        String supplierName = str(row.get("liveSupplierName"));
        if (StringUtil.isEmpty(supplierName)) {
            supplierName = str(row.get("supplierName"));
        }
        ent.setSupplierCode(supplierCode);
        ent.setSupplierName(supplierName);
        ent.setSupplierStatus(str(row.get("supplierStatus")));
        ent.setSupplierPurchasePrice(dec(row.get("supplierPurchasePrice")));
        ent.setPurchaseUnit(str(row.get("purchaseUnit")));
        ent.setMoq(dec(row.get("moq")));
        Object lead = row.get("leadTimeDays");
        if (lead instanceof Number) {
            ent.setLeadTimeDays(((Number) lead).intValue());
        } else if (lead != null && StringUtil.isNotEmpty(String.valueOf(lead))) {
            try {
                ent.setLeadTimeDays(Integer.parseInt(String.valueOf(lead)));
            } catch (NumberFormatException ignored) {
                // keep previous
            }
        }
        ent.setProductAuditBy(str(row.get("productAuditBy")));
        Object auditAt = row.get("productAuditAt");
        if (auditAt instanceof Date) {
            ent.setProductAuditAt((Date) auditAt);
        }
    }

    private static String str(Object o) {
        return o == null ? null : String.valueOf(o);
    }

    private static BigDecimal dec(Object o) {
        if (o == null) {
            return null;
        }
        if (o instanceof BigDecimal) {
            return (BigDecimal) o;
        }
        if (o instanceof Number) {
            return BigDecimal.valueOf(((Number) o).doubleValue());
        }
        try {
            return new BigDecimal(String.valueOf(o));
        } catch (Exception e) {
            return null;
        }
    }
}
