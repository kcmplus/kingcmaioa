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
package com.kingcmaioa.base;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import io.swagger.v3.oas.annotations.media.Schema;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.exception.DataException;

import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/**
 * 联合主键
 * <p>
 * 门户管理单条数据，可以由平台、门户ID、系统ID 三种数据定位 它们组合成门户管理的联合主键，此类将其看成一个主键来配合QueryWrapper使用
 *
 * @author KINGCMAIOA开发平台组
 * @version v3.4.8
 * @copyrignt 高玥贸易有限公司
 * @date 2023-04-20
 */
public abstract class MyBatisPrimaryBase<T> {
    
    @Schema(description = "查询器")
    protected final QueryWrapper<T> queryWrapper = new QueryWrapper<>();
    
    private T entity;
    
    protected MyBatisPrimaryBase() {
        ParameterizedType parameterizedType = (ParameterizedType) this.getClass().getGenericSuperclass();
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        Class<T> clz = (Class<T>) actualTypeArguments[0];
        try {
            entity = clz.getDeclaredConstructor().newInstance();
        } catch (Exception ignore) {
        
        }
    }
    
    @Schema(description = "获取处理后的查询器")
    public QueryWrapper<T> getQuery() {
        for (Field field : this.getClass().getDeclaredFields()) {
            try {
                TableField annotation = entity.getClass()
                        .getDeclaredField(field.getName())
                        .getAnnotation(TableField.class);
                String columnName;
                if (annotation != null) {
                    columnName = annotation.value();
                } else if ("id".equalsIgnoreCase(field.getName())) {
                    columnName = "F_Id";
                } else if ("creatorId".equalsIgnoreCase(field.getName())) {
                    columnName = "F_Creator_Id";
                } else {
                    columnName = field.getName();
                }
                Object value = field.get(this);
                if (value != null) {
                    queryWrapper.eq(columnName, value);
                }
            } catch (Exception ignore) {
            
            }
        }
        return queryWrapper;
    }
    
    @Schema(description = "获取实例")
    public T getEntity() throws IllegalAccessException {
        checkEntity();
        for (Field field : this.getClass().getDeclaredFields()) {
            for (Field entityField : entity.getClass().getDeclaredFields()) {
                if (entityField.getName().equals(field.getName())) {
                    entityField.setAccessible(true);
                    field.setAccessible(true);
                    entityField.set(entity, field.get(this));
                }
            }
        }
        return entity;
    }
    
    private void checkEntity() throws IllegalAccessException {
        for (Field field : this.getClass().getFields()) {
            Object o = field.get(this);
            if (o == null) {
                throw new DataException(MsgCode.DB011.get(field.getName()));
            }
        }
    }
    
}
