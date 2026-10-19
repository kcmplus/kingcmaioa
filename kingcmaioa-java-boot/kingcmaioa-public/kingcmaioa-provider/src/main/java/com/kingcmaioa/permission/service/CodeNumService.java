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
package com.kingcmaioa.permission.service;

import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.permission.entity.CodeNumEntity;

import java.util.List;
import java.util.function.Predicate;
import java.util.function.Supplier;

/**
 * 编码序号
 *
 * @author KINGCMAIOA开发平台组
 * @version v6.0.0
 * @copyright 高玥贸易有限公司
 * @date 2025/2/28 11:14:52
 */
public interface CodeNumService extends SuperService<CodeNumEntity> {
    
    /**
     * 根据类型获取数据
     *
     */
    Integer getNumByType(String type, Integer times);
    
    /**
     *
     *
     */
    List<String> getCode(String type, Integer num);
    
    /**
     * 获取一次编码
     *
     */
    String getCodeOnce(String type);
    
    /**
     * 函数式获取编码
     *
     * @param getCode   获取编码
     * @param existCode 判断编码是否存在
     */
    String getCodeFunction(Supplier<String> getCode, Predicate<String> existCode);
}
