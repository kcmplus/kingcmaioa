package com.kingcmaioa.mapper;

import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.entity.KcgSmCreditRefEntity;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface KcgSmCreditRefMapper extends SuperMapper<KcgSmCreditRefEntity> {

    @Select("SELECT * FROM mt_kcg_sm_credit_ref WHERE f_foreign_id = #{foreignId} ORDER BY f_sort_code ASC, f_id ASC")
    List<KcgSmCreditRefEntity> listByForeignId(@Param("foreignId") String foreignId);

    @Delete("DELETE FROM mt_kcg_sm_credit_ref WHERE f_foreign_id = #{foreignId}")
    int deleteByForeignId(@Param("foreignId") String foreignId);
}
