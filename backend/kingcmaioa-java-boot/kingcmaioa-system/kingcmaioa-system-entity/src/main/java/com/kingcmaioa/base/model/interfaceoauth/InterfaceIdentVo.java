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

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import com.kingcmaioa.base.model.datainterface.DataInterfaceVo;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * 接口认证vo
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.4.2
 * @copyright 高玥贸易有限公司
 * @date 2024/6/8 10:16
 */
@Data
public class InterfaceIdentVo {
    
    @Schema(description = "id")
    private String id;
    
    @Schema(description = "应用id")
    private String appId;
    
    @Schema(description = "应用名称")
    private String appName;
    
    @Schema(description = "验证签名")
    private Integer verifySignature;
    
    @Schema(description = "使用期限")
    @JsonFormat(shape = JsonFormat.Shape.NUMBER)
    private Date usefulLife;
    
    @Schema(description = "白名单")
    private String whiteList;
    
    @Schema(description = "黑名单")
    private String blackList;
    
    @Schema(description = "排序")
    private Long sortCode;
    
    @Schema(description = "状态")
    private Integer enabledMark;
    
    @Schema(description = "说明")
    private String description;
    
    @Schema(description = "创建人id")
    private String creatorUserId;
    
    @Schema(description = "创建人")
    private String creatorUser;
    
    @Schema(description = "创建时间")
    private Long creatorTime;
    
    @Schema(description = "修改人id")
    private String lastModifyUserId;
    
    @Schema(description = "修改人")
    private String lastModifyUser;
    
    @Schema(description = "修改时间")
    private Long lastModifyTime;
    
    @Schema(description = "租户id")
    private String tenantId;
    
    /**
     * 接口列表
     */
    @Schema(description = "接口列表字符串")
    private String dataInterfaceIds;
    
    @Schema(description = "授权用户列表")
    private List<String> userList;
    
    /**
     * 接口列表
     */
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    @Schema(description = "接口列表")
    private List<DataInterfaceVo> list;
}
