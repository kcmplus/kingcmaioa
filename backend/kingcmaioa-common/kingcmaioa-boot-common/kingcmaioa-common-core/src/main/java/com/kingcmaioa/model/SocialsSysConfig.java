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

@Data
@Schema(description = "第三方同步配置属性")
public class SocialsSysConfig implements Serializable {
    
    //第三方同步属性-和消息推送
    @Schema(description = "企业微信-企业id")
    private String qyhCorpId;
    
    @Schema(description = "企业微信-应用id")
    private String qyhAgentId;
    
    @Schema(description = "企业微信-同步秘钥")
    private String qyhSyncSecret;
    
    @Schema(description = "企业微信-是否同步组织")
    private Integer qyhIsSynOrg;
    
    @Schema(description = "企业微信-是否同步用户")
    private Integer qyhIsSynUser;
    
    @Schema(description = "企业微信-同步最高级组织")
    private String qyhDepartment;
    
    @Schema(description = "企微绑定供应商id")
    private String qyhSupplierId;
    
    @Schema(description = "钉钉-应用id")
    private String dingAgentId;
    
    @Schema(description = "钉钉-应用key")
    private String dingSynAppKey;
    
    @Schema(description = "钉钉-应用秘钥")
    private String dingSynAppSecret;
    
    @Schema(description = "钉钉-是否同步组织")
    private Integer dingIsSynOrg;
    
    @Schema(description = "钉钉-是否同步用户")
    private Integer dingIsSynUser;
    
    @Schema(description = "钉钉-同步最高级组织")
    private String dingDepartment;
    
    @Schema(description = "钉钉绑定供应商id")
    private String dingSupplierId;
    
    @Schema(description = "飞书绑定部门")
    private String fsDepartment;
    
    @Schema(description = "飞书绑定供应商id")
    private String fsSupplierId;
    
    @Schema(description = "飞书是否同步组织")
    private Integer fsIsSynOrg;
    
    @Schema(description = "飞书是否同步用户")
    private Integer fsIsSynUser;
    
    @Schema(description = "聊天消息已读回执 0-关闭 1-开启")
    private Integer chatMessageReadReceipt;
    
    @Schema(description = "消息重发机制")
    private Integer messageResendMechanism;
    
    @Schema(description = "消息重发次数")
    private Integer messageResendNumber;
    
    @Schema(description = "站内消息已读回执")
    private Integer siteMessageReadReceipt;
    
}
