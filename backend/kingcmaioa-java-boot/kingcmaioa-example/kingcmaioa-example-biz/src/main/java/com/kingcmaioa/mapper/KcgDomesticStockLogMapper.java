package com.kingcmaioa.mapper;

import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.entity.KcgDomesticStockLogEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface KcgDomesticStockLogMapper extends SuperMapper<KcgDomesticStockLogEntity> {

    @Select("SELECT COUNT(1) FROM mt_kcg_domestic_stock_log " +
            "WHERE bizId = #{bizId} AND changeType = #{changeType}")
    int countByBizAndType(@Param("bizId") String bizId, @Param("changeType") String changeType);

    @Select("SELECT DISTINCT productId FROM mt_kcg_domestic_stock_log " +
            "WHERE changeType IN ('receive','inbound') AND bizNo LIKE CONCAT('%', #{poNo}, '%') " +
            "AND (#{warehouseCode} IS NULL OR #{warehouseCode} = '' OR warehouseCode = #{warehouseCode})")
    List<String> findProductIdsByPoNo(@Param("warehouseCode") String warehouseCode,
                                      @Param("poNo") String poNo);

    @Select("SELECT COUNT(1) FROM mt_kcg_domestic_stock_log " +
            "WHERE bizId = #{bizId} AND changeType = #{changeType} AND productId = #{productId} " +
            "AND warehouseCode = #{warehouseCode}")
    int countByBizTypeProduct(@Param("bizId") String bizId,
                              @Param("changeType") String changeType,
                              @Param("productId") String productId,
                              @Param("warehouseCode") String warehouseCode);

    @Select("SELECT DISTINCT bizId FROM mt_kcg_domestic_stock_log " +
            "WHERE changeType = 'receive' AND warehouseCode = #{warehouseCode} " +
            "AND bizId IS NOT NULL AND bizId <> ''")
    List<String> findReceiveBizIdsByWarehouse(@Param("warehouseCode") String warehouseCode);
}
