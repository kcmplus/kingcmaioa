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
public class LoginLogVO {
    
    @Schema(description = "id")
    private String id;
    
    @Schema(description = "创建时间", example = "1")
    private Long creatorTime;
    
    @Schema(description = "登陆用户")
    private String userName;
    
    @Schema(description = "登陆IP")
    private String ipAddress;
    
    @Schema(description = "登陆平台")
    private String platForm;
    
    @Schema(description = "登陆日志摘要")
    private String abstracts;
    
    @Schema(description = "地点")
    private String ipAddressName;
    
    @Schema(description = "浏览器")
    private String browser;
    
    @Schema(description = "是否登录成功标志")
    private Integer loginMark;
    
    @Schema(description = "登录类型")
    private Integer loginType;
    
    /**
     * 请求耗时
     */
    private int requestDuration;
}
