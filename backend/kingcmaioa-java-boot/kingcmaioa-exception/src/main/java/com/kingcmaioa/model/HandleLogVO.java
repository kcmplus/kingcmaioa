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

import java.io.Serializable;

/**
 * 操作日志模型
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/16 10:10
 */
@Data
public class HandleLogVO implements Serializable {
    
    /**
     * id
     */
    private String id;
    
    /**
     * 请求时间
     */
    private Long creatorTime;
    
    /**
     * 请求用户名
     */
    private String userName;
    
    /**
     * 请求IP
     */
    private String ipAddress;
    
    /**
     * 请求设备
     */
    private String platForm;
    
    /**
     * 操作模块
     */
    private String moduleName;
    
    /**
     * 操作类型
     */
    private String requestMethod;
    
    /**
     * 请求耗时
     */
    private int requestDuration;
    
    @Schema(description = "地点")
    private String ipAddressName;
    
    @Schema(description = "浏览器")
    private String browser;
    
    @Schema(description = "请求地址")
    private String requestUrl;
    
}
