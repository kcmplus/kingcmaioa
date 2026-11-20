package com.kingcmaioa.service;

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
}
