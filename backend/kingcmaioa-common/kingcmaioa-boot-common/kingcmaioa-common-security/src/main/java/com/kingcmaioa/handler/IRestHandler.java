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
package com.kingcmaioa.handler;

import java.util.Map;

public interface IRestHandler {
    
    /**
     * 是否处理Header
     */
    default boolean supportHeader() {
        return false;
    }
    
    /**
     * 是否处理Form表单数据
     */
    default boolean supportParameter() {
        return false;
    }
    
    /**
     * 是否处理Body JSON
     */
    default boolean supportBodyJson() {
        return false;
    }
    
    /**
     * 是否处理返回结果
     */
    default boolean supportResponse() {
        return false;
    }
    
    /**
     * 初始化Body JSON
     */
    default Object initBodyJson(Object jsonContent) {
        return jsonContent;
    }
    
    /**
     * 初始化Form表单数据
     */
    default Map<String, String[]> initParameter(Map<String, String[]> parameter) {
        return parameter;
    }
    
    /**
     * 处理返回结果
     */
    default String processResponse(String data) {
        return data;
    }
    
}
