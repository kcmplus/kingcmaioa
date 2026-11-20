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
 * baseTenant
 * @版本： V3.1.0
 * @版权： 高玥贸易有限公司（https://www.kcm123.com）
 * @作者： KINGCMAIOA开发平台组
 * @日期： 2020-12-17 16:09:07
 */
@Data
@TableName("base_tenant")
public class TenantEntity extends SuperExtendEntity.SuperExtendDEEntity<String> {

    @TableField("f_en_code")
    private String enCode;

    @TableField("f_full_name")
    private String fullName;

    @TableField("f_start_time")
    private Date startTime;

    @TableField("f_end_time")
    private Date endTime;

    @TableField("f_account_num")
    private Long accountNum;

    @TableField("f_type")
    private Integer type;

    @TableField("f_db_type")
    private String dbType;

    @TableField("f_db_name")
    private String dbName;

    @TableField("f_unit_info_json")
    private String unitInfoJson;

    @TableField("f_user_info_json")
    private String userInfoJson;

}
