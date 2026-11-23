package com.kingcmaioa.mapper;

import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.entity.KcgSalesLeadEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * 销售线索 Mapper
 */
@Mapper
public interface KcgSalesLeadMapper extends SuperMapper<KcgSalesLeadEntity> {

    @Select("SELECT MAX(leadNo) FROM mt_kcg_sales_lead WHERE leadNo LIKE CONCAT(#{prefix}, '%')")
    String findMaxLeadNoByPrefix(@Param("prefix") String prefix);
}
