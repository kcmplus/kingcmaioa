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

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.FieldStrategy;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import com.kingcmaioa.base.entity.SuperBaseEntity;
import com.kingcmaioa.constant.TableFieldsNameConst;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * 消息实例
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2023/09/27
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("base_notice")
public class NoticeEntity extends SuperBaseEntity<String> {
    
    /**
     * 标题
     */
    @TableField("f_title")
    private String title;
    
    /**
     * 正文
     */
    @TableField("f_body_text")
    private String bodyText;
    
    /**
     * 收件用户
     */
    @TableField("f_to_user_ids")
    private String toUserIds;
    
    /**
     * 附件
     */
    @TableField("f_files")
    private String files;
    
    /**
     * 封面图片
     */
    @TableField("f_cover_image")
    private String coverImage;
    
    /**
     * 过期时间
     */
    @TableField("f_expiration_time")
    private Date expirationTime;
    
    /**
     * 分类 1-公告 2-通知
     */
    @TableField("f_category")
    private String category;
    
    /**
     * 提醒方式 1-站内信 2-自定义 3-不通知
     */
    @TableField("f_type")
    private Integer remindCategory;
    
    /**
     * 发送配置
     */
    @TableField("f_send_config_id")
    private String sendConfigId;
    
    /**
     * 描述
     */
    @TableField("f_description")
    private String excerpt;
    
    /**
     * 有效标志 (-1-删除，0-草稿，1-已发送，2-已过期，)
     */
    @TableField(value = "f_enabled_mark", fill = FieldFill.INSERT)
    private Integer enabledMark;
    
    /**
     * 排序码
     */
    @TableField("f_sort_code")
    private Long sortCode;
    
    /**
     * 删除标志
     */
    @TableField(value = "f_delete_mark", updateStrategy = FieldStrategy.ALWAYS)
    private Integer deleteMark;
    
    /**
     * 删除时间
     */
    @TableField(value = "f_delete_time", fill = FieldFill.UPDATE)
    private Date deleteTime;
    
    /**
     * 删除用户
     */
    @TableField(value = "f_delete_user_id", fill = FieldFill.UPDATE)
    private String deleteUserId;
    
    /**
     * 修改时间
     */
    @TableField(value = "f_last_modify_time", updateStrategy = FieldStrategy.ALWAYS)
    private Date lastModifyTime;
    
    /**
     * 修改用户
     */
    @TableField(value = "f_last_modify_user_id", updateStrategy = FieldStrategy.ALWAYS)
    private String lastModifyUserId;
    
    /**
     * 创建时间
     */
    @TableField(value = TableFieldsNameConst.F_CREATOR_TIME, fill = FieldFill.INSERT)
    private Date creatorTime;
    
    /**
     * 创建用户
     */
    @TableField(value = TableFieldsNameConst.F_CREATOR_USER_ID, fill = FieldFill.INSERT)
    private String creatorUserId;
    
    /**
     * 租户id
     */
    @TableField(value = TableFieldsNameConst.F_TENANT_ID, fill = FieldFill.INSERT_UPDATE)
    private String tenantId;
    
    @Schema(description = "回执类型 1-阅后回执 2-手动回执")
    @TableField("f_reply_type")
    private Integer replyType;
    
    @Schema(description = "定时发送时间")
    @TableField("f_send_time")
    private Date sendTime;
    
}
