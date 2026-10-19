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
package com.kingcmaioa.base.model.smstemplate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;
import java.util.Map;

/**
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024-12-09
 */
@Data
public class SmsTemplateCrForm implements Serializable {
    
    @NotBlank(message = "模板编号不能为空")
    private String templateId;
    
    @NotBlank(message = "模板名称不能为空")
    private String fullName;
    
    @NotNull(message = "短信厂家不能为空")
    private Integer company;
    
    private String appId;
    
    @NotBlank(message = "签名内容不能为空")
    private String signContent;
    
    private Integer enabledMark;
    
    /**
     * 测试短信接收人
     */
    private String phoneNumbers;
    
    private Map<String, Object> parameters;
    
    @NotBlank(message = "模板编码不能为空")
    private String enCode;
    
    /**
     * Endpoint
     */
    private String endpoint;
    
    /**
     * region
     */
    private String region;
}
