package com.kingcmaioa.mapper;

import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.entity.KcgInboundExceptionEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface KcgInboundExceptionMapper extends SuperMapper<KcgInboundExceptionEntity> {

    @Select("SELECT exceptionNo FROM mt_kcg_inbound_exception WHERE exceptionNo LIKE CONCAT(#{prefix}, '%') ORDER BY exceptionNo DESC LIMIT 1")
    String findMaxExceptionNoByPrefix(@Param("prefix") String prefix);

    @Select("SELECT COUNT(1) FROM mt_kcg_inbound_exception WHERE bizType = #{bizType} AND bizId = #{bizId}")
    int countByBiz(@Param("bizType") String bizType, @Param("bizId") String bizId);
}
