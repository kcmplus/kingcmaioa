package com.kingcmaioa.mapper;

import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.entity.KcgOverseasStockEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.math.BigDecimal;

@Mapper
public interface KcgOverseasStockMapper extends SuperMapper<KcgOverseasStockEntity> {

    @Select("SELECT f_id AS id, warehouseCode, warehouseName, productId, skuCode, productName, productNameEn, " +
            "barcode, brand, category1, specModel, baseUnit, packConvert, productImages, purchasePrice, " +
            "salePrice, marketPrice, receivedQty, availableQty, lockQty, storeSyncStatus, storeSyncTime, " +
            "f_tenant_id AS tenantId, " +
            "f_creator_time AS creatorTime, f_creator_user_id AS creatorUserId, " +
            "f_last_modify_time AS lastModifyTime, f_last_modify_user_id AS lastModifyUserId " +
            "FROM mt_kcg_overseas_stock WHERE warehouseCode = #{warehouseCode} AND productId = #{productId} LIMIT 1")
    KcgOverseasStockEntity findByWarehouseAndProduct(@Param("warehouseCode") String warehouseCode,
                                                     @Param("productId") String productId);

    @Select("SELECT f_id AS id, warehouseCode, warehouseName, productId, skuCode, productName, productNameEn, " +
            "barcode, brand, category1, specModel, baseUnit, packConvert, productImages, purchasePrice, " +
            "salePrice, marketPrice, receivedQty, availableQty, lockQty, storeSyncStatus, storeSyncTime, " +
            "f_tenant_id AS tenantId, " +
            "f_creator_time AS creatorTime, f_creator_user_id AS creatorUserId, " +
            "f_last_modify_time AS lastModifyTime, f_last_modify_user_id AS lastModifyUserId " +
            "FROM mt_kcg_overseas_stock WHERE warehouseCode = #{warehouseCode} AND productId = #{productId} " +
            "LIMIT 1 FOR UPDATE")
    KcgOverseasStockEntity findByWarehouseAndProductForUpdate(@Param("warehouseCode") String warehouseCode,
                                                              @Param("productId") String productId);

    @Update("UPDATE mt_kcg_overseas_stock SET availableQty = availableQty - #{qty}, " +
            "lockQty = COALESCE(lockQty,0) + #{qty}, f_last_modify_time = NOW(), f_last_modify_user_id = #{userId} " +
            "WHERE warehouseCode = #{warehouseCode} AND productId = #{productId} AND availableQty >= #{qty}")
    int lockQty(@Param("warehouseCode") String warehouseCode,
                @Param("productId") String productId,
                @Param("qty") BigDecimal qty,
                @Param("userId") String userId);

    @Update("UPDATE mt_kcg_overseas_stock SET availableQty = availableQty + #{qty}, " +
            "lockQty = COALESCE(lockQty,0) - #{qty}, f_last_modify_time = NOW(), f_last_modify_user_id = #{userId} " +
            "WHERE warehouseCode = #{warehouseCode} AND productId = #{productId} AND COALESCE(lockQty,0) >= #{qty}")
    int unlockQty(@Param("warehouseCode") String warehouseCode,
                  @Param("productId") String productId,
                  @Param("qty") BigDecimal qty,
                  @Param("userId") String userId);

    @Update("UPDATE mt_kcg_overseas_stock SET lockQty = COALESCE(lockQty,0) - #{qty}, " +
            "f_last_modify_time = NOW(), f_last_modify_user_id = #{userId} " +
            "WHERE warehouseCode = #{warehouseCode} AND productId = #{productId} AND COALESCE(lockQty,0) >= #{qty}")
    int confirmLockOut(@Param("warehouseCode") String warehouseCode,
                       @Param("productId") String productId,
                       @Param("qty") BigDecimal qty,
                       @Param("userId") String userId);
}
