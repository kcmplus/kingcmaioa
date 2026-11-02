package com.kingcmaioa.service;

import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.entity.KcgOverseasInboundEntity;
import com.kingcmaioa.model.kcgoverseasinbound.KcgOverseasInboundPagination;

import java.util.List;
import java.util.Map;

/**
 * 国外仓入库 + 成本分摊
 */
public interface KcgOverseasInboundService extends SuperService<KcgOverseasInboundEntity> {

    List<KcgOverseasInboundEntity> getList(KcgOverseasInboundPagination pagination);

    Map<String, Object> kpi();

    Map<String, Object> getDetail(String id);

    /**
     * 从头程生成入库单（幂等：已存在则返回已有）。
     * 头程须为 arrived；不增加库存。
     */
    Map<String, Object> createFromFirstMile(String shipId);

    void saveAccept(String id, Map<String, Object> body);

    void submitAccept(String id);

    /** 按当前验收数据预览分摊（不强制落库） */
    Map<String, Object> previewAlloc(String id);

    /** 确认分摊并入库：写分摊 → 加库存 → 头程 inbounded */
    void confirmAlloc(String id);

    /** 可选头程：已到仓且尚无入库单 */
    List<Map<String, Object>> arrivedShipOptions();

    void delete(String id);

    void batchDelete(List<String> ids);

}
