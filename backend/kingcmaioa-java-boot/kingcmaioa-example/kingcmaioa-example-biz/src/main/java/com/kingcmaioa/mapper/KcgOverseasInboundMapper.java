package com.kingcmaioa.mapper;

import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.entity.KcgOverseasInboundEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface KcgOverseasInboundMapper extends SuperMapper<KcgOverseasInboundEntity> {

    @Select("SELECT inboundNo FROM mt_kcg_overseas_inbound WHERE inboundNo LIKE CONCAT(#{prefix}, '%') ORDER BY inboundNo DESC LIMIT 1")
    String findMaxInboundNoByPrefix(@Param("prefix") String prefix);

    @Select("SELECT COUNT(1) FROM mt_kcg_overseas_inbound WHERE shipId = #{shipId}")
    int countByShipId(@Param("shipId") String shipId);
}
