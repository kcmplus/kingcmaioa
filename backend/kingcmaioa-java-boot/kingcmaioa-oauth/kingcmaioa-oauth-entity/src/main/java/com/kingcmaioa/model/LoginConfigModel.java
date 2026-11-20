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
import com.kingcmaioa.model.login.LoginConfigModelParent;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

/**
 *
 * 通用登录配置 是否跳转 第三方登录配置
 *
 * @author KINGCMAIOA开发平台组
 * @copyright 高玥贸易有限公司
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class LoginConfigModel<T> extends LoginConfigModelParent {
    
    /**
     * 第三方登录列表
     */
    @Schema(description = "第三方登录列表")
    List<T> socialsList;
    
    /**
     * 是否跳转
     */
    @Schema(description = "是否跳转")
    private boolean redirect = false;
    
    /**
     * 跳转URL地址
     */
    @Schema(description = "跳转URL地址")
    private String url;
    
    /**
     * 跳转登录轮询票据参数名称
     */
    @Schema(description = "跳转登录轮询票据")
    private String ticketParams;
    
    @Schema(description = "是否多租户")
    private Boolean isTenant = false;
    
    @Schema(description = "是否新多租户")
    private Boolean isSaas = false;
    
    @Schema(description = "是否新单点登录")
    private Boolean kingcmaioaSso = false;
}
