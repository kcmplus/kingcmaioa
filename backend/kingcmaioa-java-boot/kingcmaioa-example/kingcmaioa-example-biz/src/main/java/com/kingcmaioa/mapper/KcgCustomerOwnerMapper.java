package com.kingcmaioa.mapper;

import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.entity.KcgCustomerOwnerEntity;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 客户负责人
 */
public interface KcgCustomerOwnerMapper extends SuperMapper<KcgCustomerOwnerEntity> {

    @Select("SELECT * FROM mt_kcg_customer_owner WHERE f_foreign_id = #{foreignId} ORDER BY f_sort_code ASC, f_id ASC")
    List<KcgCustomerOwnerEntity> listByForeignId(@Param("foreignId") String foreignId);

    @Delete("DELETE FROM mt_kcg_customer_owner WHERE f_foreign_id = #{foreignId}")
    int deleteByForeignId(@Param("foreignId") String foreignId);
}
