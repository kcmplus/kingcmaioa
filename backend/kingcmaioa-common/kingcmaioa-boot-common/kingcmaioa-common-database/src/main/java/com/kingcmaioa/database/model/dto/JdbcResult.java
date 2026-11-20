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
package com.kingcmaioa.database.model.dto;

import lombok.AccessLevel;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

/**
 * 类功能
 *
 * @author KINGCMAIOA开发平台组
 * @version v3.4.3
 * @copyrignt 高玥贸易有限公司
 * @date 2024-10-20
 */
@Data
@Accessors(chain = true)
public class JdbcResult<R> {
    
    /**
     * 别名小写开关
     */
    private Boolean isLowerCase = false;
    
    /**
     * 别名开关
     */
    private Boolean isAlias = false;
    
    /**
     * 是查询结构还是查询值
     */
    private Boolean isValue = true;
    
    @Getter(value = AccessLevel.NONE)
    @Setter(value = AccessLevel.NONE)
    private MyFunction<JdbcResult<R>, R> func;
    
    public JdbcResult(MyFunction<JdbcResult<R>, R> func) {
        this.func = func;
    }
    
    /**
     * 在get的时候才进行查询操作
     */
    public R get() {
        return this.func.apply(this);
    }
    
    @FunctionalInterface
    public interface MyFunction<T, R> {
        
        R apply(T t);
    }
    
}
