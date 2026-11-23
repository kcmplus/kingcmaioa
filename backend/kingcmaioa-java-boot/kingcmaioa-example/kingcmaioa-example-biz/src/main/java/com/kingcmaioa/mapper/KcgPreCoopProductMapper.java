package com.kingcmaioa.mapper;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.entity.KcgPreCoopProductEntity;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;
import java.util.Map;

/**
 * 预合作商品
 */
public interface KcgPreCoopProductMapper extends SuperMapper<KcgPreCoopProductEntity> {

    @Select("SELECT * FROM mt_kcg_pre_coop_product "
            + "WHERE productId = #{productId} AND supplierId = #{supplierId} LIMIT 1")
    KcgPreCoopProductEntity findByProductAndSupplier(
            @Param("productId") String productId,
            @Param("supplierId") String supplierId);

    /**
     * Atomic insert/update by the table's unique product-supplier key. This avoids a
     * read-then-insert race (or a stale replica read) creating a duplicate-key error.
     */
    @Insert("INSERT INTO mt_kcg_pre_coop_product "
            + "(f_id, productId, supplierId, sourceProductSupplierId, skuCode, spuCode, productName, barcode, brand, "
            + "productStatus, productAuditStatus, supplierCode, supplierName, supplierStatus, supplierPurchasePrice, "
            + "purchaseUnit, moq, leadTimeDays, status, enteredAt, enteredBy, productAuditBy, productAuditAt, "
            + "f_creator_time, f_creator_user_id, f_last_modify_time, f_last_modify_user_id, f_tenant_id) "
            + "VALUES (#{et.id}, #{et.productId}, #{et.supplierId}, #{et.sourceProductSupplierId}, #{et.skuCode}, "
            + "#{et.spuCode}, #{et.productName}, #{et.barcode}, #{et.brand}, #{et.productStatus}, "
            + "#{et.productAuditStatus}, #{et.supplierCode}, #{et.supplierName}, #{et.supplierStatus}, "
            + "#{et.supplierPurchasePrice}, #{et.purchaseUnit}, #{et.moq}, #{et.leadTimeDays}, #{et.status}, "
            + "#{et.enteredAt}, #{et.enteredBy}, #{et.productAuditBy}, #{et.productAuditAt}, "
            + "#{et.creatorTime}, #{et.creatorUserId}, #{et.lastModifyTime}, #{et.lastModifyUserId}, #{et.tenantId}) "
            + "ON DUPLICATE KEY UPDATE "
            + "sourceProductSupplierId=VALUES(sourceProductSupplierId), skuCode=VALUES(skuCode), "
            + "spuCode=VALUES(spuCode), productName=VALUES(productName), barcode=VALUES(barcode), brand=VALUES(brand), "
            + "productStatus=VALUES(productStatus), productAuditStatus=VALUES(productAuditStatus), "
            + "supplierCode=VALUES(supplierCode), supplierName=VALUES(supplierName), "
            + "supplierStatus=VALUES(supplierStatus), supplierPurchasePrice=VALUES(supplierPurchasePrice), "
            + "purchaseUnit=VALUES(purchaseUnit), moq=VALUES(moq), leadTimeDays=VALUES(leadTimeDays), "
            + "status='valid', enteredAt=COALESCE(enteredAt, VALUES(enteredAt)), "
            + "enteredBy=COALESCE(enteredBy, VALUES(enteredBy)), productAuditBy=VALUES(productAuditBy), "
            + "productAuditAt=VALUES(productAuditAt), f_last_modify_time=VALUES(f_last_modify_time), "
            + "f_last_modify_user_id=VALUES(f_last_modify_user_id)")
    int upsertByProductAndSupplier(@Param("et") KcgPreCoopProductEntity entity);

    @Update("UPDATE mt_kcg_pre_coop_product SET status = 'invalid', "
            + "f_last_modify_time = NOW() WHERE productId = #{productId} AND status = 'valid'")
    int invalidateByProduct(@Param("productId") String productId);

    @Update("UPDATE mt_kcg_pre_coop_product SET status = 'invalid', "
            + "f_last_modify_time = NOW() WHERE supplierId = #{supplierId} AND status = 'valid'")
    int invalidateBySupplier(@Param("supplierId") String supplierId);

    @Select("SELECT ps.f_id AS sourceProductSupplierId, ps.f_foreign_id AS productId, ps.supplierId, "
            + "ps.supplierCode, ps.supplierName, ps.supplierPurchasePrice, ps.purchaseUnit, ps.moq, ps.leadTimeDays, "
            + "p.skuCode, p.spuCode, p.productName, p.barcode, p.brand, p.productStatus, "
            + "p.productAuditStatus, p.supplierAuditStatus, "
            + "p.lastAuditBy AS productAuditBy, p.lastAuditAt AS productAuditAt, "
            + "s.supplierStatus, s.supplierCode AS liveSupplierCode, s.supplierName AS liveSupplierName "
            + "FROM mt_kcg_product_supplier ps "
            + "INNER JOIN mt_kcg_product p ON p.f_id = ps.f_foreign_id "
            + "INNER JOIN mt_kcg_supplier s ON s.f_id = ps.supplierId "
            + "WHERE ps.f_foreign_id = #{productId} "
            + "AND p.productAuditStatus = 'passed' "
            + "AND IFNULL(p.supplierAuditStatus,'draft') = 'passed'")
    List<Map<String, Object>> listEligibleByProduct(@Param("productId") String productId);

    @Select("SELECT ps.f_id AS sourceProductSupplierId, ps.f_foreign_id AS productId, ps.supplierId, "
            + "ps.supplierCode, ps.supplierName, ps.supplierPurchasePrice, ps.purchaseUnit, ps.moq, ps.leadTimeDays, "
            + "p.skuCode, p.spuCode, p.productName, p.barcode, p.brand, p.productStatus, "
            + "p.productAuditStatus, p.supplierAuditStatus, "
            + "p.lastAuditBy AS productAuditBy, p.lastAuditAt AS productAuditAt, "
            + "s.supplierStatus, s.supplierCode AS liveSupplierCode, s.supplierName AS liveSupplierName "
            + "FROM mt_kcg_product_supplier ps "
            + "INNER JOIN mt_kcg_product p ON p.f_id = ps.f_foreign_id "
            + "INNER JOIN mt_kcg_supplier s ON s.f_id = ps.supplierId "
            + "WHERE ps.supplierId = #{supplierId} "
            + "AND p.productAuditStatus = 'passed' "
            + "AND IFNULL(p.supplierAuditStatus,'draft') = 'passed'")
    List<Map<String, Object>> listEligibleBySupplier(@Param("supplierId") String supplierId);

    @Select({"<script>",
            "SELECT p.f_id AS id, p.skuCode, p.spuCode, p.productName, p.barcode, p.brand, ",
            "p.productStatus, p.productAuditStatus, p.supplierAuditStatus, p.productImages, p.purchasePrice, p.salePrice, ",
            "p.defaultSupplierId, p.defaultSupplierName, ",
            "ps.f_id AS productSupplierId, ps.supplierPurchasePrice, ps.moq, ps.leadTimeDays, ",
            "ps.supplierProductCode, ",
            "CASE WHEN pc.f_id IS NOT NULL AND pc.status = 'valid' THEN 1 ELSE 0 END AS inPreCoop ",
            "FROM mt_kcg_product_supplier ps ",
            "INNER JOIN mt_kcg_product p ON p.f_id = ps.f_foreign_id ",
            "LEFT JOIN mt_kcg_pre_coop_product pc ON pc.productId = p.f_id AND pc.supplierId = ps.supplierId ",
            "AND pc.status = 'valid' ",
            "WHERE ps.supplierId = #{supplierId} ",
            "<if test='keyword != null and keyword != \"\"'>",
            "AND (p.productName LIKE CONCAT('%',#{keyword},'%') ",
            "OR p.skuCode LIKE CONCAT('%',#{keyword},'%') ",
            "OR p.barcode LIKE CONCAT('%',#{keyword},'%') ",
            "OR p.brand LIKE CONCAT('%',#{keyword},'%') ",
            "OR ps.supplierProductCode LIKE CONCAT('%',#{keyword},'%')) ",
            "</if>",
            "<if test='productAuditStatus != null and productAuditStatus != \"\"'>",
            "AND IFNULL(p.productAuditStatus,'draft') = #{productAuditStatus} ",
            "</if>",
            "<if test='supplierAuditStatus != null and supplierAuditStatus != \"\"'>",
            "AND IFNULL(p.supplierAuditStatus,'draft') = #{supplierAuditStatus} ",
            "</if>",
            "<if test='productStatus != null and productStatus != \"\"'>",
            "AND p.productStatus = #{productStatus} ",
            "</if>",
            "<if test='inPreCoop != null and inPreCoop == 1'>",
            "AND pc.f_id IS NOT NULL ",
            "</if>",
            "<if test='inPreCoop != null and inPreCoop == 0'>",
            "AND pc.f_id IS NULL ",
            "</if>",
            "ORDER BY p.f_creator_time DESC, p.f_id DESC",
            "</script>"})
    IPage<Map<String, Object>> listProductsBySupplier(
            Page<Map<String, Object>> page,
            @Param("supplierId") String supplierId,
            @Param("keyword") String keyword,
            @Param("productAuditStatus") String productAuditStatus,
            @Param("supplierAuditStatus") String supplierAuditStatus,
            @Param("productStatus") String productStatus,
            @Param("inPreCoop") Integer inPreCoop);
}
