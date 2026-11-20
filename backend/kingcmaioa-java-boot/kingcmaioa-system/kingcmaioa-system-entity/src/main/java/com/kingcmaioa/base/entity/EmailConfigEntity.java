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
 * 邮件配置
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024-09-26 上午9:18
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("ext_email_config")
public class EmailConfigEntity extends SuperExtendEntity.SuperExtendDEEntity<String> implements Serializable {
    
    /**
     * POP3服务
     */
    @TableField("F_POP3_HOST")
    private String pop3Host;
    
    /**
     * POP3端口
     */
    @TableField("F_POP3_PORT")
    private Integer pop3Port;
    
    /**
     * SMTP服务
     */
    @TableField("F_SMTP_HOST")
    private String smtpHost;
    
    /**
     * SMTP端口
     */
    @TableField("F_SMTP_PORT")
    private Integer smtpPort;
    
    /**
     * 账户
     */
    @TableField("F_ACCOUNT")
    private String account;
    
    /**
     * 密码
     */
    @TableField("F_PASSWORD")
    private String password;
    
    /**
     * SSL登录
     */
    @TableField("F_SSL")
    private Integer emailSsl = 0;
    
    /**
     * 发件人名称
     */
    @TableField("F_SENDER_NAME")
    private String senderName;
    
    /**
     * 我的文件夹
     */
    @TableField("F_FOLDER_JSON")
    private String folderJson;
    
}
