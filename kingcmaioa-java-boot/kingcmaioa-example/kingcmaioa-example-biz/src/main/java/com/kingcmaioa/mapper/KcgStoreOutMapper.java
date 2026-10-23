package com.kingcmaioa.mapper;

import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.entity.KcgStoreOutEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface KcgStoreOutMapper extends SuperMapper<KcgStoreOutEntity> {

    @Select("SELECT MAX(outNo) FROM mt_kcg_store_out WHERE outNo LIKE CONCAT(#{prefix}, '%')")
    String findMaxOutNoByPrefix(@Param("prefix") String prefix);
}
