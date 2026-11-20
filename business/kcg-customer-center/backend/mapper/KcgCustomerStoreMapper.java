package com.kingcmaioa.mapper;

import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.entity.KcgCustomerStoreEntity;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 客户门店
 */
public interface KcgCustomerStoreMapper extends SuperMapper<KcgCustomerStoreEntity> {

    /** 显式别名：避免 SELECT * 时 f_id 无法映射到实体 id，导致前端门店 value 为空 */
    @Select("SELECT f_id AS id, f_foreign_id AS foreignId, smStoreId, storeName, storeCode, storePhone, " +
            "shipContact, shipPhone, shipTime, shipRemark, billToName, billToAddress, billToSameAsReg, " +
            "shipToName, shipToAddress, shipToSameAsShip, f_tenant_id AS tenantId, f_sort_code AS sortCode " +
            "FROM mt_kcg_customer_store WHERE f_foreign_id = #{foreignId} ORDER BY f_sort_code ASC, f_id ASC")
    List<KcgCustomerStoreEntity> listByForeignId(@Param("foreignId") String foreignId);

    @Delete("DELETE FROM mt_kcg_customer_store WHERE f_foreign_id = #{foreignId}")
    int deleteByForeignId(@Param("foreignId") String foreignId);

    @Delete("DELETE FROM mt_kcg_customer_store WHERE smStoreId = #{smStoreId}")
    int deleteBySmStoreId(@Param("smStoreId") String smStoreId);
}
