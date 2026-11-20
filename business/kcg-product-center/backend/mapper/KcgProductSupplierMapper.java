package com.kingcmaioa.mapper;

import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.entity.KcgProductSupplierEntity;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

/**
 * 商品-供应商采购价格
 */
public interface KcgProductSupplierMapper extends SuperMapper<KcgProductSupplierEntity> {

    @Select("SELECT * FROM mt_kcg_product_supplier WHERE f_foreign_id = #{foreignId} ORDER BY f_sort_code ASC, priceEffectiveDate ASC")
    List<KcgProductSupplierEntity> listByForeignId(@Param("foreignId") String foreignId);

    @Delete("DELETE FROM mt_kcg_product_supplier WHERE f_foreign_id = #{foreignId}")
    int deleteByForeignId(@Param("foreignId") String foreignId);

    @Select("SELECT f_id AS id, supplierCode, supplierName, supplierShort, supplierType, creditCode, "
            + "mainCategory, bizScope, supplierStatus, partnerLevel, buyerOwner, supplierScore, evalResult, "
            + "settleType, settleMode, settleDays, settleCycle, prepaidRatio, currency, supplyCurrency, invoiceType, invoiceHeader, invoiceTaxNo, taxRate, taxIdNo, "
            + "contactName, contactPhone, contactEmail, contactTitle, financeContact, financePhone, "
            + "bankAccountName, bankName, bankAccountNo, bankBranchCode, bankAddress, payeeName, "
            + "provinceCityDistrict, detailAddress, contactAddress, regAddress, businessAddress, billingAddress, "
            + "leadTimeDays, leadTime, minOrderQty, minOrderAmount, supplyMethod, supplyRemark, priceValidDays, defaultWarehouse, "
            + "supplierRegion, countryCity, legalPerson, telephone, fax, zipCode, imAccount, "
            + "supplierSource, supplierRemark, riskRemark, onTimeRate, qualityRate, "
            + "tradeTerms, originPort, destinationPort, businessNotes, "
            + "supplierStatus, disabledMark FROM mt_kcg_supplier "
            + "WHERE (disabledMark IS NULL OR disabledMark = '' OR disabledMark = '0' OR disabledMark = 0) "
            + "AND (supplierStatus IS NULL OR supplierStatus NOT IN ('exit','paused')) "
            + "ORDER BY supplierName")
    List<Map<String, Object>> listSupplierOptions();

    @Select("SELECT f_id AS id, supplierCode, supplierName, supplierShort, supplierType, mainCategory, "
            + "settleType, currency, invoiceType, taxRate, "
            + "contactName, contactPhone, contactEmail, financeContact, financePhone, "
            + "partnerLevel, buyerOwner, supplyRemark, "
            + "bankAccountName, bankName, bankAccountNo, "
            + "legalPerson, regAddress, businessAddress, provinceCityDistrict, detailAddress, "
            + "supplierRegion, countryCity, "
            + "leadTimeDays, minOrderQty, priceValidDays, defaultWarehouse, "
            + "supplierStatus, disabledMark FROM mt_kcg_supplier WHERE f_id = #{id} LIMIT 1")
    Map<String, Object> getSupplierOptionById(@Param("id") String id);

    @Select("SELECT COUNT(1) FROM mt_kcg_product_supplier "
            + "WHERE f_foreign_id = #{productId} AND supplierId = #{supplierId}")
    int countByProductAndSupplier(@Param("productId") String productId, @Param("supplierId") String supplierId);

    /**
     * 供应商改名/改编码后，把商品供货子表与商品主档上的冗余快照同步为最新值。
     * 保留 supplierId 关联，历史单据快照不动。
     */
    @org.apache.ibatis.annotations.Update("UPDATE mt_kcg_product_supplier ps "
            + "INNER JOIN mt_kcg_supplier s ON s.f_id = ps.supplierId "
            + "SET ps.supplierName = s.supplierName, ps.supplierCode = s.supplierCode "
            + "WHERE ps.supplierId = #{supplierId}")
    int refreshSupplierSnapshot(@Param("supplierId") String supplierId);

    @org.apache.ibatis.annotations.Update("UPDATE mt_kcg_product p "
            + "INNER JOIN mt_kcg_supplier s ON s.f_id = p.defaultSupplierId "
            + "SET p.defaultSupplierName = s.supplierName, p.defaultSupplierCode = s.supplierCode "
            + "WHERE p.defaultSupplierId = #{supplierId}")
    int refreshProductDefaultSupplier(@Param("supplierId") String supplierId);

    @Select("<script>"
            + "SELECT f_id AS id, supplierName, supplierCode FROM mt_kcg_supplier WHERE f_id IN "
            + "<foreach collection='ids' item='id' open='(' separator=',' close=')'>#{id}</foreach>"
            + "</script>")
    List<Map<String, Object>> listSupplierNamesByIds(@Param("ids") List<String> ids);

    @Select("SELECT f_id AS id, supplierName, supplierCode FROM mt_kcg_supplier WHERE f_id = #{id} LIMIT 1")
    Map<String, Object> getSupplierNameById(@Param("id") String id);
}
