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

import lombok.Getter;

@Getter
public enum TaskMsgEnum {
    
    PENDING_SIGNATURE("PZLC001", "流程待签提醒"),
    SIGNATURE_REMINDER("PZLC002", "流程签收提醒"),
    PROCESS_HANDLE("PZLC003", "流程办理提醒"),
    PROCESS_URGE("PZLC004", "流程催办提醒"),
    PENDING_TASK("PZLC005", "流程待办提醒"),
    CARBON_COPY("PZLC006", "流程抄送提醒"),
    TRANSFER_APPROVAL("PZLC007", "流程转审提醒"),
    ASSIST_HANDLE("PZLC008", "流程协办提醒"),
    TASK_ASSIGN("PZLC009", "流程指派提醒"),
    PROCESS_RETURN("PZLC010", "流程退回提醒"),
    PROCESS_CANCEL("PZLC011", "流程撤销提醒"),
    ABOUT_TIMEOUT("PZLC012", "流程即将超时提醒"),
    PROCESS_TIMEOUT("PZLC013", "流程超时提醒"),
    PROCESS_EXCEPTION("PZLC014", "流程异常提醒"),
    COMMENT_MENTION_REPLY("PZLC015", "评论@或回复提醒"),
    PROCESS_APPROVED("PZLC016", "流程同意提醒"),
    PROCESS_FINISHED("PZLC017", "流程结束提醒"),
    PROCESS_REJECTED("PZLC018", "流程拒绝提醒"),
    SUB_PROCESS_START("PZLC019", "子流程发起提醒"),
    DELEGATE_AGENT_NOTICE("PZLC020", "委托/代理通知"),
    DELEGATE_CONFIRM("PZLC021", "委托/代理确认提醒"),
    DELEGATE_TERMINATE("PZLC022", "委托/代理终止提醒"),
    DELEGATE_RESULT("PZLC023", "委托/代理确认结果提醒"),
    
    DELEGATE_OPERATE_APPROVAL("PZLC025", "委托操作(审批)提醒"),
    DELEGATE_OPERATE_INITIATE("PZLC027", "委托操作(发起)提醒"),
    
    TASK_STREAM_START("PZLC029", "任务流开始执行提醒"),
    TASK_STREAM_EXECUTE_FAILED("PZLC030", "任务流执行失败提醒"),
    DECISION_STREAM_START("PZLC031", "决策流开始执行提醒"),
    DECISION_STREAM_EXECUTE_FAILED("PZLC032", "决策流执行失败提醒");
    
    /**
     * 提醒编码
     */
    private final String code;
    
    /**
     * 提醒名称
     */
    private final String name;
    
    /**
     * 构造方法
     *
     * @param code 提醒编码
     * @param name 提醒名称
     */
    TaskMsgEnum(String code, String name) {
        this.code = code;
        this.name = name;
    }
    
}
