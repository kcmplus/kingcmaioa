package com.kingcmaioa.mapper;

import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.entity.KcgFirstMileLineEntity;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.math.BigDecimal;
import java.util.List;

@Mapper
public interface KcgFirstMileLineMapper extends SuperMapper<KcgFirstMileLineEntity> {

    @Select("SELECT f_id AS id, shipId, productId, skuCode, productName, purchaseId, purchaseNo, qty, " +
            "fromWarehouseCode, f_tenant_id AS tenantId, f_creator_time AS creatorTime, f_sort_code AS sortCode " +
            "FROM mt_kcg_first_mile_line WHERE shipId = #{shipId} ORDER BY f_sort_code ASC, f_id ASC")
    List<KcgFirstMileLineEntity> listByShipId(@Param("shipId") String shipId);

    @Delete("DELETE FROM mt_kcg_first_mile_line WHERE shipId = #{shipId}")
    int deleteByShipId(@Param("shipId") String shipId);

    @Select("SELECT COALESCE(SUM(l.qty),0) FROM mt_kcg_first_mile_line l " +
            "INNER JOIN mt_kcg_first_mile m ON m.f_id = l.shipId " +
            "WHERE l.purchaseId = #{purchaseId} AND l.productId = #{productId} " +
            "AND m.status <> 'cancelled'")
    BigDecimal sumShippedQtyByPoProduct(@Param("purchaseId") String purchaseId,
                                        @Param("productId") String productId);
}
