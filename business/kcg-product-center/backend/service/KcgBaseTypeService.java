package com.kingcmaioa.service;

import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.entity.KcgBaseTypeEntity;

import java.util.List;
import java.util.Map;

public interface KcgBaseTypeService extends SuperService<KcgBaseTypeEntity> {

    List<KcgBaseTypeEntity> listTree();

    KcgBaseTypeEntity getByEnCode(String enCode);

    void create(KcgBaseTypeEntity entity);

    void update(String id, KcgBaseTypeEntity entity);

    void delete(String id);

    List<Map<String, Object>> selector();
}
