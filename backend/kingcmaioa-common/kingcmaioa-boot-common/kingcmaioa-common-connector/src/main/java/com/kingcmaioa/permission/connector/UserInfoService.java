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
package com.kingcmaioa.permission.connector;

import java.util.Map;

/**
 * 拉取用户
 *
 * @author ：KINGCMAIOA开发平台组
 * @version: V3.1.0
 * @copyright 高玥贸易有限公司
 * @date ：2022/7/28 14:27
 */
public interface UserInfoService {
    
    /**
     * 添加
     *
     * @param map
     */
    Boolean create(Map<String, Object> map);
    
    /**
     * 修改
     *
     * @param map
     */
    Boolean update(Map<String, Object> map);
    
    /**
     * 删除
     *
     * @param map
     */
    Boolean delete(Map<String, Object> map);
    
    /**
     * 获取信息
     *
     * @param id
     */
    Map<String, Object> getInfo(String id);
    
}
