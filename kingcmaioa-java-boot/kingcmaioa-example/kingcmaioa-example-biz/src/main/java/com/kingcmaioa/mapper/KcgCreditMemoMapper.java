package com.kingcmaioa.mapper;

import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.entity.KcgCreditMemoEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface KcgCreditMemoMapper extends SuperMapper<KcgCreditMemoEntity> {

    @Select("SELECT cmNo FROM mt_kcg_credit_memo WHERE cmNo LIKE CONCAT(#{prefix}, '%') ORDER BY cmNo DESC LIMIT 1 FOR UPDATE")
    String findMaxCmNoByPrefix(@Param("prefix") String prefix);
}
