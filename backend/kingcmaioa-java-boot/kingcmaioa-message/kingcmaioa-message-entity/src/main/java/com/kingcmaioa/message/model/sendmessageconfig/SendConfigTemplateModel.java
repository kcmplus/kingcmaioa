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
package com.kingcmaioa.message.model.sendmessageconfig;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * 版本： V3.2.0 版权: 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>） 作者： KINGCMAIOA开发平台组 日期： 2022-08-19
 */
@Data
public class SendConfigTemplateModel {
    
    @Schema(description = "主键")
    private String id;
    
    /**
     * 消息发送配置id
     **/
    @Schema(description = "消息发送配置id")
    @JsonProperty("sendConfigId")
    private String sendConfigId;
    
    /**
     * 消息类型
     **/
    @Schema(description = "消息类型")
    @JsonProperty("messageType")
    private String messageType;
    
    /**
     * 消息模板id
     **/
    @Schema(description = "消息模板id")
    @JsonProperty("templateId")
    private String templateId;
    
    /**
     * 账号配置id
     **/
    @Schema(description = "账号配置id")
    @JsonProperty("accountConfigId")
    private String accountConfigId;
    
    /**
     * 接收人
     **/
    @Schema(description = "接收人")
    private List<String> toUser;
    
    /**
     * 模板参数
     **/
    @Schema(description = "模板参数")
    private Object paramJson;
    
    /**
     * 消息模板名称
     **/
    @Schema(description = "消息模板名称")
    private String msgTemplateName;
    
}
