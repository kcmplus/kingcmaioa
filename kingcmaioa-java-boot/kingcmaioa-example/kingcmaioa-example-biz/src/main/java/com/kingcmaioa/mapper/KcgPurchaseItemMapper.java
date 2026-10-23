package com.kingcmaioa.mapper;

import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.entity.KcgPurchaseItemEntity;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface KcgPurchaseItemMapper extends SuperMapper<KcgPurchaseItemEntity> {

    @Select("SELECT f_id AS id, f_foreign_id AS foreignId, productId, skuCode, productName, productNameEn, upcCode, " +
            "specModel, baseUnit, qty, intactQty, damageQty, lostQty, unitPrice, taxRate, lineAmount, receivedQty, batchNo, lineRemark, " +
            "targetWarehouse, suggestQty, availableQty, demandQty, f_tenant_id AS tenantId " +
            "FROM mt_kcg_purchase_item WHERE f_foreign_id = #{foreignId} ORDER BY f_id ASC")
    List<KcgPurchaseItemEntity> listByForeignId(@Param("foreignId") String foreignId);

    @Delete("DELETE FROM mt_kcg_purchase_item WHERE f_foreign_id = #{foreignId}")
    int deleteByForeignId(@Param("foreignId") String foreignId);
}
