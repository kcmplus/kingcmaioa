package com.kingcmaioa.service;

import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.entity.KcgBaseDataEntity;

import java.util.List;
import java.util.Map;

public interface KcgBaseDataService extends SuperService<KcgBaseDataEntity> {

    List<KcgBaseDataEntity> listByTypeId(String typeId, String keyword);

    List<Map<String, Object>> selectorByTypeCode(String typeCode);

    List<Map<String, Object>> selectorByTypeId(String typeId);

    void create(KcgBaseDataEntity entity);

    void update(String id, KcgBaseDataEntity entity);

    void delete(String id);
}
