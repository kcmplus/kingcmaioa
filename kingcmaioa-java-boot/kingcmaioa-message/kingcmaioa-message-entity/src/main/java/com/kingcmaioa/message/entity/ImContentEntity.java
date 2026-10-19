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
package com.kingcmaioa.message.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.kingcmaioa.base.entity.SuperExtendEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * 聊天内容
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2023/09/27
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("base_im_content")
public class ImContentEntity extends SuperExtendEntity.SuperExtendEnabledEntity<String> {
    
    /**
     * 发送者
     */
    @TableField("f_send_user_id")
    private String sendUserId;
    
    /**
     * 发送时间
     */
    @TableField("f_send_time")
    private Date sendTime;
    
    /**
     * 接收者
     */
    @TableField("f_receive_user_id")
    private String receiveUserId;
    
    /**
     * 接收时间
     */
    @TableField("f_receive_time")
    private Date receiveTime;
    
    /**
     * 内容
     */
    @TableField("f_content")
    private String content;
    
    /**
     * 内容
     */
    @TableField("f_content_type")
    private String contentType;
    
}
