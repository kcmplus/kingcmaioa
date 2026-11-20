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

/**
 * 邮件发送
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024-09-26 上午9:18
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("ext_email_send")
public class EmailSendEntity extends SuperExtendEntity.SuperExtendDEEntity<String> {
    
    /**
     * 类型 1-外部、0-内部
     */
    @TableField("F_TYPE")
    private Integer type;
    
    /**
     * 发件人
     */
    @TableField("F_SENDER")
    private String sender;
    
    /**
     * 收件人
     */
    @TableField("F_TO")
    private String recipient;
    
    /**
     * 抄送人
     */
    @TableField("F_CC")
    private String cc;
    
    /**
     * 密送人
     */
    @TableField("F_BCC")
    private String bcc;
    
    /**
     * 颜色
     */
    @TableField("F_COLOUR")
    private String colour;
    
    /**
     * 主题
     */
    @TableField("F_SUBJECT")
    private String subject;
    
    /**
     * 正文
     */
    @TableField("F_BODY_TEXT")
    private String bodyText;
    
    /**
     * 附件
     */
    @TableField("F_ATTACHMENT")
    private String attachment;
    
    /**
     * 状态 -1-草稿、0-正在投递、1-投递成功
     */
    @TableField("F_STATE")
    private Integer state;
    
}
