package com.kingcmaioa.mapper;

import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.entity.KcgDomesticStockEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface KcgDomesticStockMapper extends SuperMapper<KcgDomesticStockEntity> {

    @Select("SELECT f_id AS id, warehouseCode, warehouseName, productId, skuCode, productName, productNameEn, " +
            "barcode, brand, category1, specModel, baseUnit, packConvert, productImages, purchasePrice, " +
            "salePrice, marketPrice, receivedQty, availableQty, lockQty, f_tenant_id AS tenantId, " +
            "f_creator_time AS creatorTime, f_creator_user_id AS creatorUserId, " +
            "f_last_modify_time AS lastModifyTime, f_last_modify_user_id AS lastModifyUserId " +
            "FROM mt_kcg_domestic_stock WHERE warehouseCode = #{warehouseCode} AND productId = #{productId} LIMIT 1")
    KcgDomesticStockEntity findByWarehouseAndProduct(@Param("warehouseCode") String warehouseCode,
                                                     @Param("productId") String productId);
}
