package com.kingcmaioa.service;

import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.entity.KcgFirstMileEntity;
import com.kingcmaioa.model.kcgfirstmile.KcgFirstMileCreateForm;
import com.kingcmaioa.model.kcgfirstmile.KcgFirstMilePagination;

import java.util.List;
import java.util.Map;

/**
 * 头程运输单
 */
public interface KcgFirstMileService extends SuperService<KcgFirstMileEntity> {

    List<KcgFirstMileEntity> getList(KcgFirstMilePagination pagination);

    Map<String, Object> kpi();

    KcgFirstMileEntity getDetail(String id);

    Map<String, Object> create(KcgFirstMileCreateForm form);

    void markPacked(String id, Map<String, Object> body);

    void markShip(String id, Map<String, Object> body);

    /** 完善物流信息（未作废/未入库完成前可改） */
    void updateLogistics(String id, Map<String, Object> body);

    void markArrive(String id);

    /**
     * 办理入库验收：生成国外入库单（不增加库存），返回 inboundId/inboundNo。
     * 库存在入库单确认分摊后增加。
     */
    Map<String, Object> confirmInbound(String id);

    void cancel(String id);

    /**
     * 指定国内仓下已收货可发货采购单及明细。
     * warehouseCodes 逗号分隔；空或 all 表示全部国内仓。
     */
    List<Map<String, Object>> poOptions(String warehouseCodes);

    /**
     * 指定国内仓可发商品。
     * warehouseCodes 逗号分隔；空或 all 表示全部国内仓。
     */
    List<Map<String, Object>> productOptions(String warehouseCodes, String keyword);

    void delete(String id);

    void batchDelete(List<String> ids);

}
