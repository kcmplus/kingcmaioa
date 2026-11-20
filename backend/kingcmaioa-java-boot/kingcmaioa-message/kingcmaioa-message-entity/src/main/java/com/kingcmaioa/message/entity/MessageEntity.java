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
 * 消息接收
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2023/09/27
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("base_message")
public class MessageEntity extends SuperExtendEntity<String> {
    
    /**
     * 用户主键
     */
    @TableField("f_user_id")
    private String userId;
    
    /**
     * 是否阅读
     */
    @TableField("f_is_read")
    private Integer isRead;
    
    /**
     * 站内信息
     */
    @TableField("f_body_text")
    private String bodyText;
    
    /**
     * 标题
     */
    @TableField("f_title")
    private String title;
    
    /**
     * 类型(1-应用 2-系统 3-公告 4-流程 5-其他)
     */
    @TableField("f_type")
    private Integer type;
    
    /**
     * 流程类型(1:审批 2:委托)
     */
    @TableField("f_flow_type")
    private Integer flowType;
    
    @TableField("f_category")
    private String category;
    
    @TableField("f_monitor_id")
    private String monitorId;
    
    @TableField("f_read_time")
    private Date readTime;
    
}
