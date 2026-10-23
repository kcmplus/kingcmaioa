package com.kingcmaioa.mapper;

import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.entity.KcgOverseasInboundLineEntity;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface KcgOverseasInboundLineMapper extends SuperMapper<KcgOverseasInboundLineEntity> {

    @Select("SELECT f_id AS id, inboundId, productId, skuCode, productName, expectQty, intactQty, damageQty, lostQty, " +
            "actualQty, batchNo, " +
            "unitGrossWeight, chargeableWeight, originUnitPriceCny, originUnitPriceUsd, weightRatio, " +
            "allocAmountUsd, firstMileUnitUsd, landedUnitUsd, acceptStatus, " +
            "f_tenant_id AS tenantId, f_creator_time AS creatorTime, f_sort_code AS sortCode " +
            "FROM mt_kcg_overseas_inbound_line WHERE inboundId = #{inboundId} ORDER BY f_sort_code ASC, f_id ASC")
    List<KcgOverseasInboundLineEntity> listByInboundId(@Param("inboundId") String inboundId);

    @Delete("DELETE FROM mt_kcg_overseas_inbound_line WHERE inboundId = #{inboundId}")
    int deleteByInboundId(@Param("inboundId") String inboundId);
}
