package com.kingcmaioa.mapper;

import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.entity.KcgPurchaseAttachEntity;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface KcgPurchaseAttachMapper extends SuperMapper<KcgPurchaseAttachEntity> {

    @Select("SELECT f_id AS id, f_foreign_id AS foreignId, fileName, fileType, fileUrl, uploader, uploadTime, " +
            "f_tenant_id AS tenantId, f_sort_code AS sortCode " +
            "FROM mt_kcg_purchase_attach WHERE f_foreign_id = #{foreignId} ORDER BY uploadTime ASC, f_id ASC")
    List<KcgPurchaseAttachEntity> listByForeignId(@Param("foreignId") String foreignId);

    @Delete("DELETE FROM mt_kcg_purchase_attach WHERE f_foreign_id = #{foreignId}")
    int deleteByForeignId(@Param("foreignId") String foreignId);
}
