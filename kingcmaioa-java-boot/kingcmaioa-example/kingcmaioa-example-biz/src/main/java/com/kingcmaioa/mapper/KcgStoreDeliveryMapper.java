package com.kingcmaioa.mapper;

import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.entity.KcgStoreDeliveryEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface KcgStoreDeliveryMapper extends SuperMapper<KcgStoreDeliveryEntity> {

    @Select("SELECT deliveryNo FROM mt_kcg_store_delivery WHERE deliveryNo LIKE CONCAT(#{prefix}, '%') ORDER BY deliveryNo DESC LIMIT 1 FOR UPDATE")
    String findMaxDeliveryNoByPrefix(@Param("prefix") String prefix);
}
