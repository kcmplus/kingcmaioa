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
package com.kingcmaioa.i18n.provider;

import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.TypeReference;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.i18n.constant.I18nApiConst;
import com.kingcmaioa.util.Constants;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;

import java.util.Locale;
import java.util.Objects;

/**
 * 国际化翻译源提供者
 */
@Slf4j
public class MyDynamicMessageProvider implements DynamicMessageProvider {
    
    private static final int TIMEOUT = 3000;
    
    @Override
    public String getI18nList(Locale locale) {
        UserInfo userInfo = UserProvider.getUser();
        String token = userInfo.getToken();
        if (StringUtil.isNotEmpty(token)) {
            try (HttpResponse httpResponse = HttpRequest.get(I18nApiConst.I18NLISTURL)
                    .timeout(TIMEOUT)
                    .setReadTimeout(TIMEOUT)
                    .setConnectionTimeout(TIMEOUT)
                    .header(Constants.AUTHORIZATION, token)
                    .header(HttpHeaders.ACCEPT_LANGUAGE, locale.toLanguageTag())
                    .execute()) {
                if (httpResponse.isOk()) {
                    String result = httpResponse.body();
                    ActionResult<JSONArray> out = JSON.parseObject(result,
                            new TypeReference<ActionResult<JSONArray>>() {
                            });
                    if (Objects.equals(Constants.SUCCESS, out.getCode())) {
                        JSONArray messages = out.getData();
                        StringBuilder stringBuilder = new StringBuilder();
                        for (int i = 0; i < messages.size(); i++) {
                            JSONObject obj = messages.getJSONObject(i);
                            String code = obj.getString("enCode");
                            String msg = obj.getString("fullName");
                            stringBuilder.append(String.format("%s=%s%n", code, msg));
                        }
                        return stringBuilder.toString();
                    }
                }
            } catch (Exception e) {
                log.error("语言翻译内容获取失败: {}", e.getMessage());
            }
        }
        return null;
    }
}
