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
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * 消息模板表
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024年12月8日17:40:37
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("base_msg_template")
public class MessageTemplateEntity extends SuperExtendEntity.SuperExtendEnabledEntity<String> implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * 分类（数据字典）
     */
    @TableField(value = "F_CATEGORY")
    private String category;
    
    /**
     * 模板名称
     */
    @TableField(value = "F_FULL_NAME")
    private String fullName;
    
    /**
     * 标题
     */
    @TableField(value = "F_TITLE")
    private String title;
    
    @TableField("f_wx_skip")
    private String wxSkip;
    
    @TableField("f_xcx_app_id")
    private String xcxAppId;
    
    @TableField("f_email_type")
    private String emailType;
    
    /**
     * 内容
     */
    @TableField(value = "F_CONTENT")
    private String content;
    
    @TableField("f_message_type")
    private String messageType;
    
    /**
     * 编码
     */
    @TableField("F_EN_CODE")
    private String enCode;
    
    @TableField("f_template_id")
    private String templateId;
    
}
