package com.kingcmaioa.mapper;

import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.entity.KcgStoreSoEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface KcgStoreSoMapper extends SuperMapper<KcgStoreSoEntity> {

    /** 不加 FOR UPDATE：与 INSERT 同事务下易触发间隙锁死锁（NEW-20261027-01）；由业务层同步+唯一约束重试保障 */
    @Select("SELECT soNo FROM mt_kcg_store_so WHERE soNo LIKE CONCAT(#{prefix}, '%') ORDER BY soNo DESC LIMIT 1")
    String findMaxSoNoByPrefix(@Param("prefix") String prefix);
}
