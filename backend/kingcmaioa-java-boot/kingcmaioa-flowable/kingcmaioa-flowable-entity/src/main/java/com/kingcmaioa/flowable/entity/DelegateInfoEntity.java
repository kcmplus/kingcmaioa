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
 * 类的描述
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/9/2 11:54
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("workflow_delegate_info")
public class DelegateInfoEntity extends SuperExtendEntity<String> {
    
    /**
     * 委托主键
     */
    @TableField("F_DELEGATE_ID")
    private String delegateId;
    
    /**
     * 被委托人id
     */
    @TableField("F_TO_USER_ID")
    private String toUserId;
    
    /**
     * 被委托人
     */
    @TableField("F_TO_USER_NAME")
    private String toUserName;
    
    /**
     * 状态(0.待确认 1.已接受 2.已拒绝)
     */
    @TableField("F_STATUS")
    private Integer status;
}
