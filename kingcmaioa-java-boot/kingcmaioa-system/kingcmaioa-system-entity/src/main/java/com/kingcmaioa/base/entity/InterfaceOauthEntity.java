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

import com.baomidou.mybatisplus.annotation.FieldStrategy;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.Date;

/**
 * 接口认证对象
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.4.2
 * @copyright 高玥贸易有限公司
 * @date 2024/6/8 9:27
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("base_data_interface_oauth")
public class InterfaceOauthEntity extends SuperExtendEntity.SuperExtendDEEntity<String> implements Serializable {
    
    /**
     * 应用id appId
     */
    @TableField("f_app_id")
    private String appId;
    
    /**
     * 应用名称
     */
    @TableField("f_app_name")
    private String appName;
    
    /**
     * 验证签名:0-共有的,1-需要验证（无用户则指全部）
     */
    @TableField("f_verify_signature")
    private Integer verifySignature;
    
    /**
     * 使用期限
     */
    @TableField(value = "f_useful_life", updateStrategy = FieldStrategy.ALWAYS)
    private Date usefulLife;
    
    /**
     * 白名单
     */
    @TableField("f_white_list")
    private String whiteList;
    
    /**
     * 黑名单
     */
    @TableField("f_black_list")
    private String blackList;
    
    /**
     * 接口id
     */
    @TableField("f_data_interface_ids")
    private String dataInterfaceIds;
    
}
