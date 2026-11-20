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
 * THIS KingcmaioaSofttware IS PROVIDED "AS IS", WITHOUT WARRANTY. The author is
 * not liable for any claims arising from Kingcmaioa or illegal development.
 * <p>
 * Author: 高玥贸易有限公司
 */
package com.kingcmaioa.flowable.enums;

import com.google.common.collect.ImmutableList;
import lombok.Getter;

import java.util.List;

@Getter
public enum NodeEnum {
    /**
     * 开始
     */
    START("start"),
    /**
     * 结束
     */
    END("end"),
    /**
     * 全局
     */
    GLOBAL("global"),
    /**
     * 子流程
     */
    SUB_FLOW("subFlow"),
    /**
     * 线
     */
    CONNECT("connect"),
    /**
     * 审批
     */
    APPROVER("approver"),
    /**
     * 办理
     */
    PROCESSING("processing"),
    /**
     * 外部
     */
    OUTSIDE("outside"),
    /**
     * 触发事件
     */
    TRIGGER("trigger"),
    /**
     * 事件触发
     */
    EVENT_TRIGGER("eventTrigger"),
    /**
     * 定时触发
     */
    TIME_TRIGGER("timeTrigger"),
    /**
     * 通知触发
     */
    NOTICE_TRIGGER("noticeTrigger"),
    /**
     * webhook触发
     */
    WEBHOOK_TRIGGER("webhookTrigger"),
    /**
     * 获取数据
     */
    GET_DATA("getData"),
    /**
     * 新增数据
     */
    ADD_DATA("addData"),
    /**
     * 更新数据
     */
    UPDATE_DATA("updateData"),
    /**
     * 删除数据
     */
    DELETE_DATA("deleteData"),
    /**
     * 数据接口
     */
    DATA_INTERFACE("dataInterface"),
    /**
     * 消息通知
     */
    MESSAGE("message"),
    /**
     * 发起审批
     */
    LAUNCH_FLOW("launchFlow"),
    /**
     * 创建日程
     */
    SCHEDULE("schedule"),
    /**
     * 决策开始
     */
    DECISION_START("decisionStart"),
    /**
     * 条件分支
     */
    DECISION_CONDITIONS("decisionCondition"),
    /**
     * 规则集
     */
    RULES("rules"),
    /**
     * 赋值节点
     */
    ASSIGNMENT("assignment"),
    /**
     * 多元计算
     */
    MULTI_COMPUTE("multiCompute"),
    /**
     * 调用
     */
    DECISION("decision"),
    /**
     * 交叉决策
     */
    CROSS_TABLE("crossTable"),
    /**
     * 简单评分卡
     */
    RATING("rating"),
    /**
     * 决策结束
     */
    DECISION_END("decisionEnd");
    
    /**
     * 决策流
     */
    public static final List<String> DECISION_PROCESS = ImmutableList.of(NodeEnum.DECISION_START.getType(),
            NodeEnum.CROSS_TABLE.getType(), NodeEnum.RATING.getType(), NodeEnum.DECISION_CONDITIONS.getType(),
            NodeEnum.RULES.getType(), NodeEnum.ASSIGNMENT.getType(), NodeEnum.MULTI_COMPUTE.getType(),
            NodeEnum.DECISION_END.getType(), NodeEnum.DECISION.getType());
    
    /**
     * 任务流
     */
    public static final List<String> QUEST_PROCESS = ImmutableList.of(NodeEnum.GET_DATA.getType(),
            NodeEnum.ADD_DATA.getType(), NodeEnum.UPDATE_DATA.getType(), NodeEnum.DELETE_DATA.getType(),
            NodeEnum.TRIGGER.getType(), NodeEnum.EVENT_TRIGGER.getType(), NodeEnum.TIME_TRIGGER.getType(),
            NodeEnum.NOTICE_TRIGGER.getType(), NodeEnum.WEBHOOK_TRIGGER.getType(), NodeEnum.DATA_INTERFACE.getType(),
            NodeEnum.MESSAGE.getType(), NodeEnum.LAUNCH_FLOW.getType(), NodeEnum.SCHEDULE.getType());
    
    private final String type;
    
    NodeEnum(String type) {
        this.type = type;
    }
    
    /**
     * 根据状态code获取枚举名称
     *
     */
    public static NodeEnum getNode(String code) {
        for (NodeEnum status : NodeEnum.values()) {
            if (status.getType().equals(code)) {
                return status;
            }
        }
        return NodeEnum.START;
    }
    
}
