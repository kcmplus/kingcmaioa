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
package com.kingcmaioa.message.model.message;

import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.message.entity.SendConfigTemplateEntity;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;
import java.util.Map;

/**
 * 不同渠道的发送参数模型
 *
 * @author KINGCMAIOA开发平台组
 * @version v7.0.0
 * @copyright 高玥贸易有限公司
 * @date 2026/6/26 16:02:11
 */
@Data
@AllArgsConstructor
public class SendModel {
    
    private String title;
    
    private String content;
    
    private List<String> toUserIdsList;
    
    private UserInfo userInfo;
    
    private String sendType;
    
    private SendConfigTemplateEntity entity;
    
    private Map<String, Object> parameterMap;
    
    private Map<String, String> contentMsg;
    
    private String monitorId;
    
    private boolean isRetry;
    
    private boolean isSync;

    /** 本次发送配置已含飞书正式通道时，站内镜像跳过飞书 */
    private boolean skipMirrorFeishu;

    /** 本次发送配置已含公众号正式通道时，站内镜像跳过公众号 */
    private boolean skipMirrorWechat;
    
    public SendModel(String title, String content, List<String> toUserIdsList, UserInfo userInfo, String sendType,
            SendConfigTemplateEntity entity, Map<String, Object> parameterMap, Map<String, String> contentMsg,
            String monitorId) {
        this.title = title;
        this.content = content;
        this.toUserIdsList = toUserIdsList;
        this.userInfo = userInfo;
        this.sendType = sendType;
        this.parameterMap = parameterMap;
        this.contentMsg = contentMsg;
        this.monitorId = monitorId;
        this.entity = entity;
        this.isRetry = false;
        this.isSync = false;
        this.skipMirrorFeishu = false;
        this.skipMirrorWechat = false;
    }
}
