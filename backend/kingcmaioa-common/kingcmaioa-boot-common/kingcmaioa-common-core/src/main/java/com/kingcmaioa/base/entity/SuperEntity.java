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

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.FieldStrategy;
import com.baomidou.mybatisplus.annotation.TableField;
import com.kingcmaioa.constant.TableFieldsNameConst;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.Date;

@Data
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public abstract class SuperEntity<T> extends SuperBaseEntity<T> {
    
    /**
     * 租户id
     */
    @TableField(value = TableFieldsNameConst.F_TENANT_ID, fill = FieldFill.INSERT_UPDATE)
    private String tenantId;
    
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
     * 修改时间
     */
    @TableField(value = TableFieldsNameConst.F_LAST_MODIFY_TIME, fill = FieldFill.UPDATE)
    private Date lastModifyTime;
    
    /**
     * 修改用户
     */
    @TableField(value = TableFieldsNameConst.F_LAST_MODIFY_USER_ID, fill = FieldFill.UPDATE)
    private String lastModifyUserId;
    
    /**
     * 删除标志
     */
    @TableField(value = TableFieldsNameConst.F_DELETE_MARK, updateStrategy = FieldStrategy.ALWAYS)
    private Integer deleteMark;
    
    /**
     * 删除时间
     */
    @TableField(value = TableFieldsNameConst.F_DELETE_TIME, fill = FieldFill.UPDATE)
    private Date deleteTime;
    
    /**
     * 删除用户
     */
    @TableField(value = TableFieldsNameConst.F_DELETE_USER_ID, fill = FieldFill.UPDATE)
    private String deleteUserId;
    
}
