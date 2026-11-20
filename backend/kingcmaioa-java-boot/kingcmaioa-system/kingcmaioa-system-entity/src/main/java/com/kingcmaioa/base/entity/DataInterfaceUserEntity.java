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
package com.kingcmaioa.base.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.kingcmaioa.constant.TableFieldsNameConst;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * @author KINGCMAIOA开发平台组
 * @version V3.4.7
 * @copyright 高玥贸易有限公司
 * @date 2024/9/20 9:22
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("base_data_interface_user")
public class DataInterfaceUserEntity extends SuperBaseEntity<String> {
    
    /**
     * 用户主键
     */
    @TableField("f_user_id")
    private String userId;
    
    /**
     * 用户密钥
     */
    @TableField("f_user_key")
    private String userKey;
    
    /**
     * 接口认证主键
     */
    @TableField("f_oauth_id")
    private String oauthId;
    
    /**
     * 排序
     */
    @TableField("f_sort_code")
    private Long sortCode;
    
    /**
     * 创建时间
     */
    @TableField(value = TableFieldsNameConst.F_CREATOR_TIME, fill = FieldFill.INSERT)
    private Date creatorTime;
    
    /**
     * 创建用户
     */
    @TableField(value = TableFieldsNameConst.F_CREATOR_USER_ID, fill = FieldFill.INSERT)
    private String creatorUserId;
    
    /**
     * 租户id
     */
    @TableField(value = TableFieldsNameConst.F_TENANT_ID, fill = FieldFill.INSERT_UPDATE)
    private String tenantId;
}
