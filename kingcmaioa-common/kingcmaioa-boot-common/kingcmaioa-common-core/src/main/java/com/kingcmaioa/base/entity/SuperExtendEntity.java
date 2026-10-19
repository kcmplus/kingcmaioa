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
import com.baomidou.mybatisplus.annotation.TableField;
import com.kingcmaioa.constant.TableFieldsNameConst;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Data
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public abstract class SuperExtendEntity<T> extends SuperEntity<T> {
    
    /**
     * 排序码
     */
    @TableField(TableFieldsNameConst.F_SORT_CODE)
    private Long sortCode;
    
    @Data
    @ToString(callSuper = true)
    @EqualsAndHashCode(callSuper = true)
    public abstract static class SuperExtendDescriptionEntity<T> extends SuperExtendEntity<T> {
        
        /**
         * 描述
         */
        @TableField(TableFieldsNameConst.F_DESCRIPTION)
        private String description;
        
    }
    
    @Data
    @ToString(callSuper = true)
    @EqualsAndHashCode(callSuper = true)
    public abstract static class SuperExtendEnabledEntity<T> extends SuperExtendEntity<T> {
        
        /**
         * 有效标志 (0-默认，禁用，1-启用)
         */
        @TableField(value = TableFieldsNameConst.F_ENABLED_MARK, fill = FieldFill.INSERT)
        private Integer enabledMark;
        
    }
    
    @Data
    @ToString(callSuper = true)
    @EqualsAndHashCode(callSuper = true)
    public abstract static class SuperExtendDEEntity<T> extends SuperExtendEntity<T> {
        
        /**
         * 描述
         */
        @TableField(TableFieldsNameConst.F_DESCRIPTION)
        private String description;
        
        /**
         * 有效标志 (0-默认，禁用，1-启用)
         */
        @TableField(value = TableFieldsNameConst.F_ENABLED_MARK, fill = FieldFill.INSERT)
        private Integer enabledMark;
        
    }
    
}
