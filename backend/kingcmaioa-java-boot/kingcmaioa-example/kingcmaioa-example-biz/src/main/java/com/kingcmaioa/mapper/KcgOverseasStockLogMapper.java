package com.kingcmaioa.mapper;

import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.entity.KcgOverseasStockLogEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface KcgOverseasStockLogMapper extends SuperMapper<KcgOverseasStockLogEntity> {

    @Select("SELECT COUNT(1) FROM mt_kcg_overseas_stock_log " +
            "WHERE bizId = #{bizId} AND changeType = #{changeType}")
    int countByBizAndType(@Param("bizId") String bizId, @Param("changeType") String changeType);

    @Select("SELECT COUNT(1) FROM mt_kcg_overseas_stock_log " +
            "WHERE bizId = #{bizId} AND changeType = #{changeType} AND productId = #{productId} " +
            "AND warehouseCode = #{warehouseCode}")
    int countByBizTypeProduct(@Param("bizId") String bizId,
                              @Param("changeType") String changeType,
                              @Param("productId") String productId,
                              @Param("warehouseCode") String warehouseCode);
}
