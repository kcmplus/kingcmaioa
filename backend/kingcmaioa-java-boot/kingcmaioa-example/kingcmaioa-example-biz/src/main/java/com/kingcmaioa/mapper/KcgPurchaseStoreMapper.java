package com.kingcmaioa.mapper;

import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.entity.KcgPurchaseStoreEntity;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface KcgPurchaseStoreMapper extends SuperMapper<KcgPurchaseStoreEntity> {

    @Select("SELECT f_id AS id, f_foreign_id AS foreignId, customerId, customerName, storeId, storeName, storeRegion, " +
            "demandType, relatedSoNo, demandQty, requireDate, allocWarehouse, lineRemark, " +
            "f_tenant_id AS tenantId, f_sort_code AS sortCode " +
            "FROM mt_kcg_purchase_store WHERE f_foreign_id = #{foreignId} ORDER BY f_sort_code ASC, f_id ASC")
    List<KcgPurchaseStoreEntity> listByForeignId(@Param("foreignId") String foreignId);

    @Delete("DELETE FROM mt_kcg_purchase_store WHERE f_foreign_id = #{foreignId}")
    int deleteByForeignId(@Param("foreignId") String foreignId);
}
