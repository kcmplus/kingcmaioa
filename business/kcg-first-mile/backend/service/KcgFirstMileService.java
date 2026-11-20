package com.kingcmaioa.service;

import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.entity.KcgFirstMileEntity;
import java.util.List;
import java.util.Map;

public interface KcgFirstMileService extends SuperService<KcgFirstMileEntity> {
    List<KcgFirstMileEntity> getList(Object pagination);
    Map<String, Long> kpi();
    Map<String, Object> detail(String id);
    Map<String, Object> create(Map<String, Object> body);
    void markPacked(String id);
    void markShip(String id);
    void updateLogistics(String id, Map<String, Object> body);
    void markArrive(String id);
    Map<String, Object> confirmInbound(String id);
    void cancel(String id);
    List<Map<String, String>> poOptions(String warehouseCodes);
    List<Map<String, Object>> productOptions(String warehouseCodes, String keyword);
}
