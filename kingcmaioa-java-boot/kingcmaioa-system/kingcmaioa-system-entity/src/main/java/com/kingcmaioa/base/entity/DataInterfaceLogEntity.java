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
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.Date;

/**
 * 数据接口调用日志
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024-06-03
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("base_data_interface_log")
public class DataInterfaceLogEntity extends SuperExtendEntity<String> implements Serializable {
    
    /**
     * 接口名称
     */
    @TableField("F_FULL_NAME")
    private String fullName;
    
    /**
     * 接口编码
     */
    @TableField("F_EN_CODE")
    private String enCode;
    
    /**
     * 调用时间
     */
    @TableField(value = "f_invok_time", fill = FieldFill.INSERT)
    private Date invokTime;
    
    /**
     * 调用者id
     */
    @TableField("f_user_id")
    private String userId;
    
    /**
     * 请求ip
     */
    @TableField("f_invok_ip")
    private String invokIp;
    
    /**
     * 请求设备
     */
    @TableField("f_invok_device")
    private String invokDevice;
    
    /**
     * 请求类型
     */
    @TableField("f_invok_type")
    private String invokType;
    
    /**
     * 请求路径
     */
    @TableField("f_invok_url")
    private String invokUrl;
    
    /**
     * 请求耗时
     */
    @TableField("f_invok_waste_time")
    private Integer invokWasteTime;
    
    /**
     * 接口授权AppId
     */
    @TableField("f_oauth_app_id")
    private String oauthAppId;
    
}
