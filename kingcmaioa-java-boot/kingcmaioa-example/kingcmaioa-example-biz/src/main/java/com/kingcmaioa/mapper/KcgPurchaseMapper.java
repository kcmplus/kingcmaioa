package com.kingcmaioa.mapper;

import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.entity.KcgPurchaseEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

@Mapper
public interface KcgPurchaseMapper extends SuperMapper<KcgPurchaseEntity> {

    @Select("SELECT IFNULL(poStatus,'draft') AS status, COUNT(1) AS cnt FROM mt_kcg_purchase GROUP BY IFNULL(poStatus,'draft')")
    List<Map<String, Object>> countByStatus();
}
