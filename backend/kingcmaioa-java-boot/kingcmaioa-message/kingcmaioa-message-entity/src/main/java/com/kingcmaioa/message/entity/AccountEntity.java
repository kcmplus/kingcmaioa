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
package com.kingcmaioa.message.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.kingcmaioa.base.entity.SuperExtendEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@TableName("base_msg_account")
public class AccountEntity extends SuperExtendEntity.SuperExtendDEEntity<String> {
    
    @TableField("f_category")
    private String category;
    
    @TableField("f_full_name")
    private String fullName;
    
    @TableField("f_en_code")
    private String enCode;
    
    @TableField("f_supplier_id")
    private String supplierId;
    
    @TableField("f_address_name")
    private String addressName;
    
    @TableField("f_smtp_server")
    private String smtpServer;
    
    @TableField("f_smtp_port")
    private Integer smtpPort;
    
    @TableField("f_ssl_link")
    private Integer sslLink;
    
    @TableField("f_smtp_user")
    private String smtpUser;
    
    @TableField("f_smtp_password")
    private String smtpPassword;
    
    @TableField("f_message_type")
    private String messageType;
    
    @TableField("f_token")
    private String token;
    
    @TableField("f_aes_key")
    private String aesKey;
    
    @TableField("f_region")
    private String region;
    
    @TableField("f_sdk_app_id")
    private String sdkAppId;
    
    @TableField("f_webhook_address")
    private String webhookAddress;
    
    @TableField("f_approve_type")
    private Integer approveType;
    
    @TableField("f_is_default")
    private Integer isDefault;
    
    @TableField("f_sms_signature")
    private String smsSignature;
    
    @TableField("f_end_point")
    private String endPoint;
    
}
