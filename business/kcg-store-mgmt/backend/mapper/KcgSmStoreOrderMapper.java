package com.kingcmaioa.mapper;

import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

public interface KcgSmStoreOrderMapper {

    @Select("SELECT COUNT(1) FROM mt_kcg_sm_store_order WHERE storeId = #{storeId} AND (orderStatus IS NULL OR orderStatus <> 'cancel')")
    Long countByStoreId(@Param("storeId") String storeId);
}
