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
package com.kingcmaioa.message.model;

import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.util.StringUtil;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 消息模型
 *
 * @版本： V3.1.0
 * @版权： 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @作者： KINGCMAIOA开发平台组
 * @日期： 2021/4/20 11:44
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SentMessageForm {
    
    /**
     * 接收人员用户ID组
     */
    private List<String> toUserIds;
    
    /**
     * 消息模板Id
     */
    private String templateId;
    
    /**
     * 内容
     */
    private String content;
    
    /**
     * 参数
     */
    private Map<String, Object> parameterMap = new HashMap<>();
    
    /**
     * 站内信
     */
    private String title;
    
    /**
     * 流程信息
     */
    private String flowName;
    
    /**
     * 发起人
     */
    private String userName;
    
    /**
     * 站内信
     */
    private Map<String, String> contentMsg;
    
    /**
     * 用户信息
     */
    private UserInfo userInfo;
    
    /**
     * 流程类型(1:审批 2:委托)
     */
    private Integer flowType = 1;
    
    /**
     * 消息类别
     */
    private String id;
    
    /**
     * 消息id
     */
    private String receiveId;
    
    private String category;
    
    private String monitorId;
    
    public SentMessageForm(String templateId, UserInfo userInfo, List<String> toUserIds) {
        this.templateId = templateId;
        this.userInfo = userInfo;
        this.toUserIds = toUserIds;
    }
    
    public UserInfo getUserInfo() {
        if (userInfo == null) {
            userInfo = new UserInfo();
        }
        if (StringUtil.isEmpty(userInfo.getUserId())) {
            userInfo.setUserId("349057407209541");
            userInfo.setId("349057407209541");
        }
        return userInfo;
    }
}
