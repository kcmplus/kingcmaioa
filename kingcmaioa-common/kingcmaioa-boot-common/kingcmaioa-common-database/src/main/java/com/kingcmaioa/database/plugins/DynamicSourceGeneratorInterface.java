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
package com.kingcmaioa.database.plugins;

import com.kingcmaioa.database.util.DataSourceUtil;

/**
 * 动态生成数据源接口
 *
 * @author KINGCMAIOA开发平台组
 * @copyright 高玥贸易有限公司
 */
public interface DynamicSourceGeneratorInterface {
    
    /**
     * 获取当前需要切换的数据源配置
     *
     * @return
     */
    <T extends DataSourceUtil> T getDataSource();
    
    /**
     * 是否缓存链接
     *
     * @return true: 不可用时重新获取, false: 每次都重新获取配置
     */
    default boolean cachedConnection() {
        return true;
    }
    
}
