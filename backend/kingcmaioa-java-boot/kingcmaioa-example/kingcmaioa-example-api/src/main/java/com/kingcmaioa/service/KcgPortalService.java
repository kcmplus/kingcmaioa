package com.kingcmaioa.service;

import com.kingcmaioa.model.kcgportal.KcgSalesFlowQuery;

import java.util.Map;

/**
 * KCG 供应链数据门户聚合
 */
public interface KcgPortalService {

    /**
     * @param start 开始时间毫秒时间戳（含）
     * @param end   结束时间毫秒时间戳（含）
     * @param view  视角：all / purchase / warehouse / sales
     */
    Map<String, Object> overview(Long start, Long end, String view);

    /** Actual shipped product flow, scoped to the user's visible stores. */
    Map<String, Object> salesFlow(KcgSalesFlowQuery query);
}
