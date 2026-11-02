package com.kingcmaioa.mapper;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

/**
 * 单据号原子序列（NEW-20261027-01）：
 * 独立短事务递增，避免业务表 SELECT ... FOR UPDATE 与 INSERT 间隙锁死锁。
 */
@Mapper
public interface KcgDocNoSeqMapper {

    @Insert("INSERT IGNORE INTO mt_kcg_doc_no_seq(prefix, next_val) VALUES(#{prefix}, 0)")
    int ensurePrefix(@Param("prefix") String prefix);

    @Update("UPDATE mt_kcg_doc_no_seq SET next_val = LAST_INSERT_ID(next_val + 1) WHERE prefix = #{prefix}")
    int bump(@Param("prefix") String prefix);

    @Select("SELECT LAST_INSERT_ID()")
    long lastInsertId();

    @Select("SELECT next_val FROM mt_kcg_doc_no_seq WHERE prefix = #{prefix}")
    Long currentVal(@Param("prefix") String prefix);

    /** 序列落后于业务表最大号时抬升（首次接入防撞号） */
    @Update("UPDATE mt_kcg_doc_no_seq SET next_val = #{val} WHERE prefix = #{prefix} AND next_val < #{val}")
    int raiseTo(@Param("prefix") String prefix, @Param("val") long val);
}
