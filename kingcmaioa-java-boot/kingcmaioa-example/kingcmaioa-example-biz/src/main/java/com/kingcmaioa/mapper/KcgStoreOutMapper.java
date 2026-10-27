package com.kingcmaioa.mapper;

import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.entity.KcgStoreOutEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface KcgStoreOutMapper extends SuperMapper<KcgStoreOutEntity> {

    @Select("SELECT outNo FROM mt_kcg_store_out WHERE outNo LIKE CONCAT(#{prefix}, '%') ORDER BY outNo DESC LIMIT 1 FOR UPDATE")
    String findMaxOutNoByPrefix(@Param("prefix") String prefix);
}
