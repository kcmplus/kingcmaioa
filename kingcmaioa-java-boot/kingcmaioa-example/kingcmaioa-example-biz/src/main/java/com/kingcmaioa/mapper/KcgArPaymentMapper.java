package com.kingcmaioa.mapper;

import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.entity.KcgArPaymentEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface KcgArPaymentMapper extends SuperMapper<KcgArPaymentEntity> {

    @Select("SELECT paymentNo FROM mt_kcg_ar_payment WHERE paymentNo LIKE CONCAT(#{prefix}, '%') ORDER BY paymentNo DESC LIMIT 1 FOR UPDATE")
    String findMaxPaymentNoByPrefix(@Param("prefix") String prefix);
}
