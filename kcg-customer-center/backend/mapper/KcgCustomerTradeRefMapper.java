package com.kingcmaioa.mapper;

import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.entity.KcgCustomerTradeRefEntity;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 客户贸易参考
 */
public interface KcgCustomerTradeRefMapper extends SuperMapper<KcgCustomerTradeRefEntity> {

    @Select("SELECT * FROM mt_kcg_customer_trade_ref WHERE f_foreign_id = #{foreignId} ORDER BY f_sort_code ASC, f_id ASC")
    List<KcgCustomerTradeRefEntity> listByForeignId(@Param("foreignId") String foreignId);

    @Delete("DELETE FROM mt_kcg_customer_trade_ref WHERE f_foreign_id = #{foreignId}")
    int deleteByForeignId(@Param("foreignId") String foreignId);
}
