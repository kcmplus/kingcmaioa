package com.kingcmaioa.mapper;

import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.entity.KcgPurchaseLogEntity;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface KcgPurchaseLogMapper extends SuperMapper<KcgPurchaseLogEntity> {

    @Select("SELECT f_id AS id, f_foreign_id AS foreignId, logType, logDate, logUser, logRemark, logAttachNote, " +
            "f_tenant_id AS tenantId FROM mt_kcg_purchase_log WHERE f_foreign_id = #{foreignId} ORDER BY logDate ASC, f_id ASC")
    List<KcgPurchaseLogEntity> listByForeignId(@Param("foreignId") String foreignId);

    @Delete("DELETE FROM mt_kcg_purchase_log WHERE f_foreign_id = #{foreignId}")
    int deleteByForeignId(@Param("foreignId") String foreignId);
}
