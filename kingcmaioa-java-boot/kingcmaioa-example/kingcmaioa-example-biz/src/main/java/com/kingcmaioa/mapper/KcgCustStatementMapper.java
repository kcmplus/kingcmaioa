package com.kingcmaioa.mapper;

import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.entity.KcgCustStatementEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface KcgCustStatementMapper extends SuperMapper<KcgCustStatementEntity> {

    @Select("SELECT statementNo FROM mt_kcg_cust_statement WHERE statementNo LIKE CONCAT(#{prefix}, '%') ORDER BY statementNo DESC LIMIT 1 FOR UPDATE")
    String findMaxStatementNoByPrefix(@Param("prefix") String prefix);
}
