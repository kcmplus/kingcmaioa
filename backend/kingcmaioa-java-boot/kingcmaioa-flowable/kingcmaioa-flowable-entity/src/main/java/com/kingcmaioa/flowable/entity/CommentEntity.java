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
package com.kingcmaioa.flowable.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.kingcmaioa.base.entity.SuperExtendEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 流程评论
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("workflow_comment")
public class CommentEntity extends SuperExtendEntity.SuperExtendEnabledEntity<String> {
    
    /**
     * 任务主键
     */
    @TableField("F_TASK_ID")
    private String taskId;
    
    /**
     * 评论id
     */
    @TableField("F_REPLY_ID")
    private String replyId;
    
    /**
     * 文本
     */
    @TableField("F_TEXT")
    private String text;
    
    /**
     * 图片
     */
    @TableField("F_IMAGE")
    private String image;
    
    /**
     * 附件
     */
    @TableField("F_FILE")
    private String files;
    
    /**
     * 评论删除
     */
    @TableField("f_delete_show")
    private Integer deleteShow;
    
}
