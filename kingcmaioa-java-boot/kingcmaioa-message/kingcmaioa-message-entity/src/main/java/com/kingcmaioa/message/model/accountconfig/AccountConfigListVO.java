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
package com.kingcmaioa.message.model.accountconfig;

import com.alibaba.fastjson2.annotation.JSONField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

/**
 * @author KINGCMAIOA开发平台组
 * @version V3.2.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024-08-18
 */
@Data
public class AccountConfigListVO {
    
    @Schema(description = "id")
    private String id;
    
    /**
     * 名称
     **/
    @Schema(description = "名称")
    @JSONField(name = "fullName")
    private String fullName;
    
    @Schema(description = "类型")
    @JSONField(name = "category")
    private String category;
    
    /**
     * 配置类型
     **/
    @Schema(description = "配置类型")
    @JSONField(name = "type")
    private String type;
    
    /**
     * 编码
     **/
    @Schema(description = "编码")
    @JSONField(name = "enCode")
    private String enCode;
    
    /**
     * 发件人昵称
     **/
    @Schema(description = "发件人昵称")
    @JSONField(name = "addressorName")
    private String addressorName;
    
    /**
     * SMTP用户名
     **/
    @Schema(description = "SMTP用户名")
    @JSONField(name = "smtpUser")
    private String smtpUser;
    
    /**
     * 渠道
     **/
    @Schema(description = "供应商名称")
    @JSONField(name = "supplierName")
    private String supplierName;
    
    /**
     * 短信签名
     **/
    @Schema(description = "短信签名")
    @JSONField(name = "smsSignature")
    private String smsSignature;
    
    /**
     * WebHook类型
     **/
    @Schema(description = "WebHook类型")
    @JSONField(name = "webhookType")
    private String webhookType;
    
    /**
     * 排序
     **/
    @Schema(description = "排序")
    @JSONField(name = "sortCode")
    private Integer sortCode;
    
    /**
     * 状态
     **/
    @Schema(description = "状态")
    @JSONField(name = "enabledMark")
    private String enabledMark;
    
    /**
     * 创建时间
     **/
    @Schema(description = "创建时间")
    @JSONField(name = "creatorTime")
    private Date creatorTime;
    
    /**
     * 创建用户
     **/
    @Schema(description = "创建用户")
    @JSONField(name = "creatorUserId")
    private String creatorUserId;
    
    /**
     * 修改时间
     **/
    @Schema(description = "修改时间")
    @JSONField(name = "lastModifyTime")
    private Date lastModifyTime;
    
    @Schema(description = "创建人")
    private String creatorUser;
    
    @Schema(description = "默认")
    private Integer isDefault;
    
}
