package com.kingcmaioa.service;

import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.entity.KcgDomesticInboundEntity;
import com.kingcmaioa.model.kcgdomesticinbound.KcgDomesticInboundPagination;

import java.util.List;
import java.util.Map;

/**
 * 国内仓入库 + 运费分摊
 */
public interface KcgDomesticInboundService extends SuperService<KcgDomesticInboundEntity> {

    List<KcgDomesticInboundEntity> getList(KcgDomesticInboundPagination pagination);

    Map<String, Object> kpi();

    Map<String, Object> getDetail(String id);

    /**
     * 从采购单生成国内仓入库单（幂等：已存在则返回已有）。
     * 采购单须处于待收货状态；不增加库存。
     */
    Map<String, Object> createFromPurchase(String purchaseId, String warehouseCode);

    void saveAccept(String id, Map<String, Object> body);

    void submitAccept(String id);

    /** 按当前验收数据预览运费分摊（不落库） */
    Map<String, Object> previewAlloc(String id);

    /** 确认分摊并入库：加国内仓库存 → 采购单收货完成 → 异常单 */
    void confirmAlloc(String id);

    /** 可选采购单：待收货且尚无入库单 */
    List<Map<String, Object>> pendingPurchaseOptions();

    void delete(String id);

    void batchDelete(List<String> ids);

}
