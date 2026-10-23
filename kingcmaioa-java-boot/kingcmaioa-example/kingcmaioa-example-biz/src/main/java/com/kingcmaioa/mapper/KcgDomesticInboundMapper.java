package com.kingcmaioa.mapper;

import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.entity.KcgDomesticInboundEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface KcgDomesticInboundMapper extends SuperMapper<KcgDomesticInboundEntity> {

    @Select("SELECT inboundNo FROM mt_kcg_domestic_inbound WHERE inboundNo LIKE CONCAT(#{prefix}, '%') ORDER BY inboundNo DESC LIMIT 1")
    String findMaxInboundNoByPrefix(@Param("prefix") String prefix);

    @Select("SELECT COUNT(1) FROM mt_kcg_domestic_inbound WHERE purchaseId = #{purchaseId}")
    int countByPurchaseId(@Param("purchaseId") String purchaseId);
}
