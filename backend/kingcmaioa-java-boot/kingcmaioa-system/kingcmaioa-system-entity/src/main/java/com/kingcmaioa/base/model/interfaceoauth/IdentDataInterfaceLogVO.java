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
package com.kingcmaioa.base.model.interfaceoauth;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 数据接口调用日志
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.4.2
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024-06-10
 */
@Data
public class IdentDataInterfaceLogVO implements Serializable {
    
    @Schema(description = "主键")
    private String id;
    
    @Schema(description = "调用id")
    private String invokId;
    
    @Schema(description = "调用时间")
    private Date invokTime;
    
    @Schema(description = "用户id")
    private String userId;
    
    @Schema(description = "调用ip")
    private String invokIp;
    
    @Schema(description = "调用设备")
    private String invokDevice;
    
    @Schema(description = "调用类型")
    private String invokType;
    
    @Schema(description = "接口路径")
    private String invokUrl;
    
    @Schema(description = "调用响应时间")
    private Integer invokWasteTime;
    
    @Schema(description = "租户id")
    private String tenantId;
    
    @Schema(description = "授权码")
    private String oauthAppId;
    
    @Schema(description = "名称")
    private String fullName;
    
    @Schema(description = "编码")
    private String enCode;
    
}
