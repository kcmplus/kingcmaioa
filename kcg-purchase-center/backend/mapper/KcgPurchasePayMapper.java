package com.kingcmaioa.mapper;

import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.entity.KcgPurchasePayEntity;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface KcgPurchasePayMapper extends SuperMapper<KcgPurchasePayEntity> {

    @Select("SELECT f_id AS id, f_foreign_id AS foreignId, payNo, payDate, payType, payAmount, currency, payMethod, " +
            "payStatus, voucherFile, f_tenant_id AS tenantId, f_sort_code AS sortCode " +
            "FROM mt_kcg_purchase_pay WHERE f_foreign_id = #{foreignId} ORDER BY payDate ASC, f_id ASC")
    List<KcgPurchasePayEntity> listByForeignId(@Param("foreignId") String foreignId);

    @Delete("DELETE FROM mt_kcg_purchase_pay WHERE f_foreign_id = #{foreignId}")
    int deleteByForeignId(@Param("foreignId") String foreignId);
}
