package com.kingcmaioa.service;

import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.entity.KcgWarehouseEntity;
import com.kingcmaioa.model.kcgwarehouse.KcgWarehouseForm;
import com.kingcmaioa.model.kcgwarehouse.KcgWarehousePagination;

import java.util.List;
import java.util.Map;

/**
 * 仓库档案
 */
public interface KcgWarehouseService extends SuperService<KcgWarehouseEntity> {

    List<KcgWarehouseEntity> getList(KcgWarehousePagination pagination);

    KcgWarehouseEntity getInfo(String id);

    void create(KcgWarehouseForm form);

    void update(String id, KcgWarehouseForm form);

    void delete(String id);

    void batchDelete(List<String> ids);

    /** 下拉选项：regionType=domestic|overseas，仅启用 */
    List<Map<String, Object>> options(String regionType);
}
