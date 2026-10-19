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
package com.kingcmaioa.metadata.util;

import com.kingcmaioa.database.source.DbBase;
import com.kingcmaioa.metadata.provider.DataTypeProvider;
import com.kingcmaioa.util.context.SpringContext;

import java.util.Map;

/**
 * 动态映射关系
 *
 * @author KINGCMAIOA开发平台组
 * @version v7.0.0
 * @copyright 高玥贸易有限公司
 * @date 2026/4/22 15:20:16
 */
public class DynamicMappingUtil {
    
    private static final DataTypeProvider dataTypeProvider = SpringContext.getBean(DataTypeProvider.class);
    
    DynamicMappingUtil() {
    }
    
    /**
     * 获取全部数据库映射
     */
    public static Map<String, DbBase> getAllDbBase() {
        return dataTypeProvider.getAllDbMap();
    }
    
    /**
     * 根据数据库编码获取映射
     *
     * @param kingcmaioaDbCode 数据库编码
     */
    public static DbBase getDbBase(String kingcmaioaDbCode) {
        return dataTypeProvider.getDbByType(kingcmaioaDbCode);
    }
}
