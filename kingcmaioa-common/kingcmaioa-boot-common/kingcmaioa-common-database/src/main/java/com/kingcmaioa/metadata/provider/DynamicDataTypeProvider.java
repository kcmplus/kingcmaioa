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
package com.kingcmaioa.metadata.provider;

import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.metadata.constant.BaseTypeConst;
import com.kingcmaioa.metadata.model.DbBaseNew;
import com.kingcmaioa.util.Constants;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import lombok.extern.slf4j.Slf4j;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * 动态获取数据类型映射
 *
 * @author KINGCMAIOA开发平台组
 * @version v7.0.0
 * @copyright 高玥贸易有限公司
 * @date 2026/4/21 16:33:46
 */
@Slf4j
public class DynamicDataTypeProvider {
    
    private static final int TIMEOUT = 3000;
    
    /**
     * api获取全部数据库映射
     */
    public List<DbBaseNew> getAllDbType() {
        UserInfo userInfo = UserProvider.getUser();
        String token = userInfo.getToken();
        if (StringUtil.isNotEmpty(token)) {
            try (HttpResponse httpResponse = HttpRequest.get(BaseTypeConst.DATATYPE_URL)
                    .timeout(TIMEOUT)
                    .setReadTimeout(TIMEOUT)
                    .setConnectionTimeout(TIMEOUT)
                    .header(Constants.AUTHORIZATION, token)
                    .execute()) {
                if (httpResponse.isOk()) {
                    String result = httpResponse.body();
                    ActionResult<String> out = JSON.parseObject(result, new TypeReference<ActionResult<String>>() {
                    });
                    if (Objects.equals(Constants.SUCCESS, out.getCode())) {
                        return JsonUtil.getJsonToList(out.getData(), DbBaseNew.class);
                    }
                }
            } catch (Exception e) {
                log.error("数据库属性及字段映射信息获取失败: {}", e.getMessage());
            }
        }
        return Collections.emptyList();
    }
}
