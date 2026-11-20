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
package com.kingcmaioa.base.model.variate;

public enum SystemVariateEnum {
    
    USER_ID("@userId", "当前用户"),
    USER_AND_SUB("@userAndSub", "当前用户及下属"),
    USER_AND_PROGENY("@userAndProgeny", "当前用户及子孙下属"),
    ORGANIZE("@organizeId", "当前用户所属组织"),
    ORGANIZE_AND_SUB("@organizeAndSub", "当前用户所属组织及子组织"),
    ORGANIZE_AND_PROGENY("@organizeAndProgeny", "当前用户所属组织及子孙组织"),
    POSITION_ID("@positionId", "当前用户所属岗位"),
    POSITION_AND_SUB("@positionAndSub", "当前用户所属岗位及子岗位"),
    POSITION_AND_PROGENY("@positionAndProgeny", "当前用户所属岗位及子孙岗位"),
    FORM_ID("@formId", "表单ID"),
    FLOW_ID("@flowId", "流程ID"),
    TASK_ID("@taskId", "任务ID"),
    TASK_NODE_ID("@taskNodeId", "任务节点ID"),
    FLOW_FULL_NAME("@flowFullName", "流程名称"),
    TASK_FULL_NAME("@taskFullName", "任务标题"),
    LAUNCH_USER_ID("@launchUserId", "发起用户ID"),
    LAUNCH_USER_NAME("@launchUserName", "发起用户名称"),
    FLOW_OPERATOR_USER_ID("@flowOperatorUserId", "当前操作用户ID");
    
    private final String name;
    
    private final String description;
    
    SystemVariateEnum(String name, String description) {
        this.name = name;
        this.description = description;
    }
    
    public String getName() {
        return name;
    }
    
    public String getDescription() {
        return description;
    }
}
