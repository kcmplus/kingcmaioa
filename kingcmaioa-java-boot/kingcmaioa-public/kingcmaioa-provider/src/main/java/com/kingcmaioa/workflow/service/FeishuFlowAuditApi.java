/**
 *  Kingcmaioa License Agreement
 * Copyright (c) 2018-2099, http://www.kcm123.com. All rights reserved.
 * <p>
 * Use of this software is governed by the Kingcmaioa License Agreement
 * obtained after purchasing a license from Kingcmaioa.
 * <p>
 * 1. This software is for development use only under a valid license
 * from Kingcmaioa.
 * <p>
 * 2. Redistribution of this software's source code to any third party
 * without a commercial license is strictly prohibited.
 * <p>
 * 3. Licensees may copyright their own code but cannot use segments
 * from this software for such purposes. Copyright of this software
 * remains with Kingcmaioa.
 * <p>
 * Using this software signifies agreement to this License, and the software
 * must not be used for illegal purposes.
 * <p>
 * Author: 高玥贸易有限公司
 */
package com.kingcmaioa.workflow.service;

/**
 * 飞书卡片快捷审批 API（由 flowable 模块实现）。
 */
public interface FeishuFlowAuditApi {

    /**
     * 判断经办是否允许卡片内快捷同意/驳回（无需选候选人、无额外必填约束的简化场景）。
     */
    boolean canQuickAudit(String operatorId);

    /**
     * 飞书卡片回调审批。
     *
     * @param operatorId   经办主键
     * @param handleStatus 1 同意 / 0 驳回
     * @param sysUserId    系统用户 ID（已映射）
     * @return 提示文案
     */
    String auditFromCard(String operatorId, Integer handleStatus, String sysUserId) throws Exception;
}
