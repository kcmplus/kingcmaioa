package com.kingcmaioa.mapper;

import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.entity.KcgDomesticInboundLineEntity;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface KcgDomesticInboundLineMapper extends SuperMapper<KcgDomesticInboundLineEntity> {

    @Select("SELECT f_id AS id, inboundId, productId, skuCode, productName, expectQty, intactQty, damageQty, lostQty, " +
            "actualQty, batchNo, unitGrossWeight, chargeableWeight, originUnitPriceCny, weightRatio, " +
            "allocAmountCny, freightUnitCny, landedUnitCny, acceptStatus, " +
            "f_tenant_id AS tenantId, f_creator_time AS creatorTime, f_sort_code AS sortCode " +
            "FROM mt_kcg_domestic_inbound_line WHERE inboundId = #{inboundId} ORDER BY f_sort_code ASC, f_id ASC")
    List<KcgDomesticInboundLineEntity> listByInboundId(@Param("inboundId") String inboundId);

    @Delete("DELETE FROM mt_kcg_domestic_inbound_line WHERE inboundId = #{inboundId}")
    int deleteByInboundId(@Param("inboundId") String inboundId);

    /** 取商品最近一次国内验收落地成本（含国内运费分摊），供美国仓到岸成本承接（BUG-L03） */
    @Select("SELECT landedUnitCny FROM mt_kcg_domestic_inbound_line "
            + "WHERE productId = #{productId} AND landedUnitCny IS NOT NULL AND landedUnitCny > 0 "
            + "ORDER BY f_creator_time DESC LIMIT 1")
    java.math.BigDecimal latestLandedUnitCny(@Param("productId") String productId);

    /** 按采购批次取国内落地成本，避免多批次串用最近一条（NEW-20261027-04） */
    @Select("SELECT l.landedUnitCny FROM mt_kcg_domestic_inbound_line l "
            + "INNER JOIN mt_kcg_domestic_inbound h ON h.f_id = l.inboundId "
            + "WHERE l.productId = #{productId} AND h.purchaseId = #{purchaseId} "
            + "AND l.landedUnitCny IS NOT NULL AND l.landedUnitCny > 0 "
            + "ORDER BY l.f_creator_time DESC LIMIT 1")
    java.math.BigDecimal landedUnitCnyByPurchase(@Param("productId") String productId,
                                                 @Param("purchaseId") String purchaseId);
}
