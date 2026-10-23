package com.kingcmaioa.mapper;

import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.entity.KcgArPaymentEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface KcgArPaymentMapper extends SuperMapper<KcgArPaymentEntity> {

    @Select("SELECT MAX(paymentNo) FROM mt_kcg_ar_payment WHERE paymentNo LIKE CONCAT(#{prefix}, '%')")
    String findMaxPaymentNoByPrefix(@Param("prefix") String prefix);
}
