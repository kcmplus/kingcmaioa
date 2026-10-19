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
package com.kingcmaioa.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 控件属性
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.4.3
 * @copyright 高玥贸易有限公司（https://www.kcm123.com）
 * @date 2024/9/19
 */
@Documented
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface KingcmaioaField {
    
    String vModel() default "";
    
    String label() default "";
    
    /**
     * 是否多选
     */
    boolean multiple() default false;
    
    String kingcmaioaKey() default "";
    
    /**
     * 显示层级
     */
    String showLevel() default "";
    
    /**
     * 省市区显示层级
     */
    String level() default "0";
    
    /**
     * 单据规则
     */
    String rule() default "";
    
    String activeTxt() default "开";
    
    String inactiveTxt() default "关";
    
    int min() default -1;
    
    int max() default -1;
    
    /**
     *
     * 是否唯一
     */
    boolean unique() default false;
    
    boolean isUpdate() default false;
    
    /**
     * 单行输入正则
     */
    String regex() default "";
    
    /**
     * 表名
     */
    String relationTable() default "";
    
    String tableName() default "";
    
    /**
     * 时间
     */
    String format() default "";
    
    /**
     * 数据接口
     */
    String dataType() default "";
    
    String dataLabel() default "fullName";
    
    String dataValue() default "id";
    
    String dataChildren() default "children";
    
    String propsUrl() default "";
    
    String dictionaryType() default "";
    
    String options() default "";
    
    String ableDepIds() default "[]";
    
    String ablePosIds() default "[]";
    
    String ableUserIds() default "[]";
    
    String ableRoleIds() default "[]";
    
    String ableGroupIds() default "[]";
    
    String ableIds() default "[]";
    
    String selectType() default "";
    
    /**
     * 开始时间
     */
    String startTime() default "";
    
    /**
     * 结束时间
     */
    String endTime() default "";
}
