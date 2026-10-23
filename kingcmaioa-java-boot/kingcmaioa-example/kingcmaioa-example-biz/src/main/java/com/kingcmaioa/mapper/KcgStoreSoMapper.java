package com.kingcmaioa.mapper;

import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.entity.KcgStoreSoEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface KcgStoreSoMapper extends SuperMapper<KcgStoreSoEntity> {

    @Select("SELECT MAX(soNo) FROM mt_kcg_store_so WHERE soNo LIKE CONCAT(#{prefix}, '%')")
    String findMaxSoNoByPrefix(@Param("prefix") String prefix);
}
