package com.kingcmaioa.mapper;

import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.entity.KcgSupplierCertEntity;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 供应商资质
 */
public interface KcgSupplierCertMapper extends SuperMapper<KcgSupplierCertEntity> {

    @Select("SELECT * FROM mt_kcg_supplier_cert WHERE f_foreign_id = #{foreignId} ORDER BY certEnd ASC, certType ASC")
    List<KcgSupplierCertEntity> listByForeignId(@Param("foreignId") String foreignId);

    @Delete("DELETE FROM mt_kcg_supplier_cert WHERE f_foreign_id = #{foreignId}")
    int deleteByForeignId(@Param("foreignId") String foreignId);
}
