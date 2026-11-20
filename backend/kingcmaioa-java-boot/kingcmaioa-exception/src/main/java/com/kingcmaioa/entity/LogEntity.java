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
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * 系统日志
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2023/09/27
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("base_sys_log")
public class LogEntity extends SuperExtendEntity.SuperExtendDescriptionEntity<String> implements Serializable {
    
    /**
     * 用户主键
     */
    @TableField("F_USER_ID")
    private String userId;
    
    /**
     * 用户主键
     */
    @TableField("F_USER_NAME")
    private String userName;
    
    /**
     * 日志类型
     */
    @TableField("F_TYPE")
    private Integer type;
    
    /**
     * 日志级别
     */
    @TableField("F_LEVEL")
    private Integer levels;
    
    /**
     * IP地址
     */
    @TableField("F_IP_ADDRESS")
    private String ipAddress;
    
    /**
     * IP所在城市
     */
    @TableField("F_IP_ADDRESS_NAME")
    private String ipAddressName;
    
    /**
     * 请求地址
     */
    @TableField("F_REQUEST_URL")
    private String requestUrl;
    
    /**
     * 请求方法
     */
    @TableField("F_REQUEST_METHOD")
    private String requestMethod;
    
    /**
     * 请求耗时
     */
    @TableField("F_REQUEST_DURATION")
    private Integer requestDuration;
    
    /**
     * 日志内容
     */
    @TableField("F_JSON")
    private String jsons;
    
    /**
     * 平台设备
     */
    @TableField("F_PLAT_FORM")
    private String platForm;
    
    /**
     * 功能主键
     */
    @TableField("F_MODULE_ID")
    private String moduleId;
    
    /**
     * 功能名称
     */
    @TableField("F_MODULE_NAME")
    private String moduleName;
    
    /**
     * 对象Id
     */
    @TableField("F_OBJECT_ID")
    private String objectId;
    
    /**
     * 浏览器
     */
    @TableField("f_browser")
    private String browser;
    
    /**
     * 请求参数
     */
    @TableField("f_request_param")
    private String requestParam;
    
    /**
     * 请求方法
     */
    @TableField("f_request_target")
    private String requestTarget;
    
    /**
     * 是否登录成功标志
     */
    @TableField("f_login_mark")
    private Integer loginMark;
    
    /**
     * 登录类型
     */
    @TableField("f_login_type")
    private Integer loginType;
    
}
