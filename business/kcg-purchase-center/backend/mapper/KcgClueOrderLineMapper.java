package com.kingcmaioa.mapper;

import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.entity.KcgClueOrderLineEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.math.BigDecimal;
import java.util.List;

/**
 * 线索订单明细 Mapper
 */
@Mapper
public interface KcgClueOrderLineMapper extends SuperMapper<KcgClueOrderLineEntity> {

    @Select("SELECT f_id AS id, orderId, productId, skuCode, productName, packSpec, qty, refPrice, currency, "
            + "marketNote, supplierId, supplierName, purchaseUnit, IFNULL(purchasedQty,0) AS purchasedQty "
            + "FROM mt_kcg_clue_order_line WHERE orderId=#{orderId} ORDER BY skuCode")
    List<KcgClueOrderLineEntity> listByOrderId(@Param("orderId") String orderId);

    @Update("UPDATE mt_kcg_clue_order_line SET purchasedQty=IFNULL(purchasedQty,0)+#{qty} "
            + "WHERE orderId=#{orderId} AND productId=#{productId}")
    int addPurchasedQty(@Param("orderId") String orderId,
                        @Param("productId") String productId,
                        @Param("qty") BigDecimal qty);
}
