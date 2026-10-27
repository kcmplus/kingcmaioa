package com.kingcmaioa.mapper;

import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.entity.KcgStoreReturnEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface KcgStoreReturnMapper extends SuperMapper<KcgStoreReturnEntity> {

    @Select("SELECT rtnNo FROM mt_kcg_store_return WHERE rtnNo LIKE CONCAT(#{prefix}, '%') ORDER BY rtnNo DESC LIMIT 1 FOR UPDATE")
    String findMaxRtnNoByPrefix(@Param("prefix") String prefix);
}
