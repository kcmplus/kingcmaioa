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
package com.kingcmaioa.message.model.websocket;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

/**
 * 消息列表单个模型
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024-07-05
 */
@Data
public class MessageListVo implements Serializable {
    
    /**
     * 内容
     */
    @Schema(description = "内容")
    private String content;
    
    /**
     * 内容类型
     */
    @Schema(description = "内容类型")
    private String contentType;
    
    /**
     * 主键
     */
    @Schema(description = "主键")
    private String id;
    
    /**
     * 已读时间
     */
    @Schema(description = "已读时间")
    private Long receiveTime;
    
    /**
     * 已读用户id
     */
    @Schema(description = "已读用户id")
    private String receiveUserId;
    
    /**
     * 发送时间
     */
    @Schema(description = "发送时间")
    private Long sendTime;
    
    /**
     * 发送用户id
     */
    @Schema(description = "发送用户id")
    private String sendUserId;
    
    /**
     * 状态
     */
    @Schema(description = "状态")
    private Integer state;
    
}
