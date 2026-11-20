package com.kingcmaioa.service;

import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.entity.KcgOverseasInboundEntity;

import java.util.List;
import java.util.Map;

public interface KcgOverseasInboundService extends SuperService<KcgOverseasInboundEntity> {
    List<KcgOverseasInboundEntity> getList(Object pagination);
    Map<String, Long> kpi();
    Map<String, Object> detail(String id);
    Map<String, Object> createFromFirstMile(String shipId);
    void saveAccept(String id, Map<String, Object> body);
    void submitAccept(String id);
    List<Map<String, Object>> previewAlloc(String id);
    void confirmAlloc(String id);
    List<Map<String, String>> arrivedShipOptions();
}
