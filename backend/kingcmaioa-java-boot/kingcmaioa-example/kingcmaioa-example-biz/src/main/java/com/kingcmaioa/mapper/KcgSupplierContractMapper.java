package com.kingcmaioa.mapper;

import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.entity.KcgSupplierContractEntity;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 供应商合同
 */
public interface KcgSupplierContractMapper extends SuperMapper<KcgSupplierContractEntity> {

    @Select("SELECT * FROM mt_kcg_supplier_contract WHERE f_foreign_id = #{foreignId} ORDER BY contractStart DESC, contractNo ASC")
    List<KcgSupplierContractEntity> listByForeignId(@Param("foreignId") String foreignId);

    @Delete("DELETE FROM mt_kcg_supplier_contract WHERE f_foreign_id = #{foreignId}")
    int deleteByForeignId(@Param("foreignId") String foreignId);
}
