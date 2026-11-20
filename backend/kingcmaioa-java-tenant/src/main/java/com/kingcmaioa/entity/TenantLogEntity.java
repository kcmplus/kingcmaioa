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
package com.kingcmaioa.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.kingcmaioa.base.entity.SuperExtendEntity;
import lombok.Data;

import java.util.Date;

/**
 *
 * baseTenantlog
 * @版本： V3.1.0
 * @版权： 高玥贸易有限公司（https://www.kcm123.com）
 * @作者： KINGCMAIOA开发平台组
 * @日期： 2020-12-17 16:43:00
 */
@Data
@TableName("base_tenant_log")
public class TenantLogEntity extends SuperExtendEntity.SuperExtendDescriptionEntity<String> {

    @TableField("f_login_account")
    private String loginAccount;

    @TableField("f_login_ip_address")
    private String loginIpaddress;

    @TableField("f_login_ip_address_name")
    private String loginIpaddressName;

    @TableField("f_login_source_website")
    private String loginSourceBebsite;

    @TableField("f_login_time")
    private Date loginTime;
}
