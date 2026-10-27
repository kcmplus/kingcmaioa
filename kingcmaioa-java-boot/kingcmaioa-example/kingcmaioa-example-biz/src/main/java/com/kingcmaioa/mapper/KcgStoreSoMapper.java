package com.kingcmaioa.mapper;

import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.entity.KcgStoreSoEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface KcgStoreSoMapper extends SuperMapper<KcgStoreSoEntity> {

    @Select("SELECT soNo FROM mt_kcg_store_so WHERE soNo LIKE CONCAT(#{prefix}, '%') ORDER BY soNo DESC LIMIT 1 FOR UPDATE")
    String findMaxSoNoByPrefix(@Param("prefix") String prefix);
}
