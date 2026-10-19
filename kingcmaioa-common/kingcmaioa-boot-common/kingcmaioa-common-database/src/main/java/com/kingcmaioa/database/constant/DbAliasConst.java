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
package com.kingcmaioa.database.constant;

import com.google.common.collect.ImmutableMap;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.exception.DataException;
import lombok.AllArgsConstructor;

import java.util.Map;
import java.util.Optional;

/**
 * 字段别名特殊标识
 *
 * @author KINGCMAIOA开发平台组
 * @version v3.4.6
 * @copyrignt 高玥贸易有限公司
 * @date 2023-02-11
 */
public class DbAliasConst {
    
    /**
     * 允空
     */
    public static final String NULL = "NULL";
    
    /**
     * 非空
     */
    public static final String NOT_NULL = "NOT NULL";
    
    /**
     * 允空 0:空值 NULL、1:非空值 NOT NULL
     */
    public static final NumFieldAttr<String> ALLOW_NULL = new NumFieldAttr<>(
            ImmutableMap.of(1, NULL, 0, NOT_NULL, -1, NOT_NULL));
    
    /**
     * 主键 0:非主键、1：主键
     */
    public static final NumFieldAttr<Boolean> PRIMARY_KEY = new NumFieldAttr<>(
            ImmutableMap.of(1, true, 0, false, -1, false));
    
    public static final NumFieldAttr<Boolean> AUTO_INCREMENT = new NumFieldAttr<>(
            ImmutableMap.of(1, true, 0, false, -1, false));
    
    private DbAliasConst() {
    }
    
    /**
     * 数值对应字段属性
     *
     * @param <T>
     */
    @AllArgsConstructor
    public static class NumFieldAttr<T> {
        
        private Map<Integer, T> config;
        
        /**
         * 获取标识
         */
        public T getSign(Integer i) {
            return config.get(i == null ? -1 : i);
        }
        
        /**
         * 获取数值
         */
        public Integer getNum(T sign) throws DataException {
            if (sign == null) {
                return 0;
            }
            Optional<Map.Entry<Integer, T>> first = config.entrySet()
                    .stream()
                    .filter(map -> map.getValue().equals(sign))
                    .findFirst();
            if (first.isPresent()) {
                return first.get().getKey();
            } else {
                throw new DataException(MsgCode.DB012.get());
            }
        }
    }
    
}
