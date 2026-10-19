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
package com.kingcmaioa.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/16 10:10
 */
@Data
public class LogInfoVO {
    
    @Schema(description = "请求时间")
    public Long creatorTime;
    
    @Schema(description = "主键")
    private String id;
    
    @Schema(description = "用户主键")
    private String userId;
    
    @Schema(description = "用户名称")
    private String userName;
    
    @Schema(description = "日志类型")
    private Integer type;
    
    @Schema(description = "日志级别")
    private Integer levels;
    
    @Schema(description = "IP地址")
    private String ipAddress;
    
    @Schema(description = "IP所在城市")
    private String ipAddressName;
    
    @Schema(description = "请求地址")
    private String requestUrl;
    
    @Schema(description = "请求方法")
    private String requestMethod;
    
    @Schema(description = "请求耗时")
    private Integer requestDuration;
    
    @Schema(description = "日志内容")
    private String jsons;
    
    @Schema(description = "平台设备")
    private String platForm;
    
    @Schema(description = "功能主键")
    private String moduleId;
    
    @Schema(description = "功能名称")
    private String moduleName;
    
    @Schema(description = "浏览器")
    private String browser;
    
    @Schema(description = "请求参数")
    private String requestParam;
    
    @Schema(description = "请求方法")
    private String requestTarget;
}

