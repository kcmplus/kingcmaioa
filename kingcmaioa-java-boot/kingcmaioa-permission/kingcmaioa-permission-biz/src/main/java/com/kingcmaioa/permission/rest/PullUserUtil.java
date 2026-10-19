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
package com.kingcmaioa.permission.rest;

import com.kingcmaioa.permission.connector.HttpRequestUserInfoService;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.context.SpringContext;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * 推送工具类
 *
 * @author ：KINGCMAIOA开发平台组
 * @version: V3.1.0
 * @copyright 高玥贸易有限公司
 * @date ：2022/7/28 20:56
 */
@Slf4j
@Component
public class PullUserUtil {
    
    private static final HttpRequestUserInfoService httpRequestUserInfoService = SpringContext.getBean(
            HttpRequestUserInfoService.class, false);
    
    PullUserUtil() {
    }
    
    /**
     * 推送到
     *
     */
    public static void syncUser(UserEntity userEntity, String method, String tenantId) {
        if (httpRequestUserInfoService != null) {
            Map<String, Object> map = JsonUtil.entityToMap(userEntity);
            httpRequestUserInfoService.syncUserInfo(map, method, tenantId);
        }
    }
    
}
