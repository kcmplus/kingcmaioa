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
package com.kingcmaioa.base.model.shortlink;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 在线表单外链显示类
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.4.2
 * @copyright 高玥贸易有限公司
 * @date 2024/12/30 11:25:16
 */
@Data
@Schema(description = "外链配置详情")
public class VisualdevShortLinkVo {
    
    @Schema(description = "主键")
    private String id;
    
    @Schema(description = "短链接key")
    private String shortLink;
    
    @Schema(description = "表单开关0-关闭,1-开启")
    private Integer formUse = 0;
    
    @Schema(description = "表单外链")
    private String formLink;
    
    @Schema(description = "表单密码开关0-关闭,1-开启")
    private Integer formPassUse = 0;
    
    @Schema(description = "表单密码")
    private String formPassword;
    
    @Schema(description = "列表开关0-关闭,1-开启")
    private Integer columnUse = 0;
    
    @Schema(description = "列表外链")
    private String columnLink;
    
    @Schema(description = "列表密码开关0-关闭,1-开启")
    private Integer columnPassUse = 0;
    
    @Schema(description = "列表密码")
    private String columnPassword;
    
    @Schema(description = "列表条件字段")
    private String columnCondition;
    
    @Schema(description = "列表展示字段")
    private String columnText;
    
    @Schema(description = "用户id")
    private String userId;
    
    @Schema(description = "租户id")
    private String tenantId;
    
    @Schema(description = "是否启用")
    private Integer enabledMark;
    
    @Schema(description = "是否已保存")
    private boolean alreadySave = false;
}
