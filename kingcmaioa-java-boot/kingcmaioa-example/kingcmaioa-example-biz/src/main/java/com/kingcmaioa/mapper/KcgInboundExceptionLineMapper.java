package com.kingcmaioa.mapper;

import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.entity.KcgInboundExceptionLineEntity;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface KcgInboundExceptionLineMapper extends SuperMapper<KcgInboundExceptionLineEntity> {

    @Select("SELECT f_id AS id, exceptionId, productId, skuCode, productName, expectQty, intactQty, damageQty, lostQty, " +
            "responsibility, reasonCode, reasonRemark, evidenceUrls, " +
            "f_tenant_id AS tenantId, f_creator_time AS creatorTime, f_sort_code AS sortCode " +
            "FROM mt_kcg_inbound_exception_line WHERE exceptionId = #{exceptionId} ORDER BY f_sort_code ASC, f_id ASC")
    List<KcgInboundExceptionLineEntity> listByExceptionId(@Param("exceptionId") String exceptionId);

    @Delete("DELETE FROM mt_kcg_inbound_exception_line WHERE exceptionId = #{exceptionId}")
    int deleteByExceptionId(@Param("exceptionId") String exceptionId);
}
