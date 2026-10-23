package com.kingcmaioa.mapper;

import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.entity.KcgFirstMileEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface KcgFirstMileMapper extends SuperMapper<KcgFirstMileEntity> {

    @Select("SELECT shipNo FROM mt_kcg_first_mile WHERE shipNo LIKE CONCAT(#{prefix}, '%') ORDER BY shipNo DESC LIMIT 1")
    String findMaxShipNoByPrefix(@Param("prefix") String prefix);
}
