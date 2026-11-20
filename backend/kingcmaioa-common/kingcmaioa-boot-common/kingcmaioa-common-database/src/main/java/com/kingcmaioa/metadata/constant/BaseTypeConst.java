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
package com.kingcmaioa.metadata.constant;

import com.kingcmaioa.config.ConfigValueUtil;
import com.kingcmaioa.util.context.SpringContext;

/**
 * 基准数据类型 常量类
 *
 * @author KINGCMAIOA开发平台组
 * @version v7.0.0
 * @copyright 高玥贸易有限公司
 * @date 2026/4/20 11:23:44
 */
public class BaseTypeConst {
    
    // 租户语言加载锁
    public static final String DATATYPE_URL =
            SpringContext.getBean(ConfigValueUtil.class).getApiDomain() + "/api/system/DataBase/DbBase";
    
    // 数据类型映射缓存key
    public static final String CACHE_KEY_BASE_TYPE = "basetype:";
    
    BaseTypeConst() {
    }
}
