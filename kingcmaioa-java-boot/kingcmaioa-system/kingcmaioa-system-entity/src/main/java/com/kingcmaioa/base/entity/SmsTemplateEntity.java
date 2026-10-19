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

import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * 短息模板表
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024年12月8日17:40:37
 */
//@TableName("base_sms_template")
@EqualsAndHashCode(callSuper = true)
@Data
public class SmsTemplateEntity extends SuperEntity<String> implements Serializable {
    
    /**
     * 短信提供商
     */
    @TableField(value = "F_COMPANY")
    private Integer company;
    
    /**
     * 应用编号
     */
    @TableField(value = "F_APPID")
    private String appId;
    
    /**
     * 签名内容
     */
    @TableField(value = "F_SIGNCONTENT")
    private String signContent;
    
    /**
     * 模板编号
     */
    @TableField(value = "F_TEMPLATEID")
    private String templateId;
    
    /**
     * 模板名称
     */
    @TableField(value = "F_FULLNAME")
    private String fullName;
    
    /**
     * 模板参数JSON
     */
    @TableField(value = "F_TEMPLATEJSON")
    private String templateJson;
    
    /**
     * 有效标志
     */
    @TableField("F_ENABLEDMARK")
    private Integer enabledMark;
    
    /**
     * 编码
     */
    @TableField("F_ENCODE")
    private String enCode;
    
    /**
     * endpoint
     */
    @TableField("F_ENDPOINT")
    private String endpoint;
    
    /**
     * 地域参数
     */
    @TableField("F_REGION")
    private String region;
    
}
