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
package com.kingcmaioa.util.context;

import com.kingcmaioa.constant.GlobalConst;
import com.kingcmaioa.constant.KingcmaioaConst;
import com.kingcmaioa.util.ServletUtil;
import com.kingcmaioa.util.StringUtil;

import java.net.URLDecoder;
import java.util.Objects;

/**
 * @author KINGCMAIOA开发平台组
 * @version V3.5.0
 * @copyright 高玥贸易有限公司
 * @date 2023/9/11 00:00
 */
public class RequestContext {
    
    private RequestContext() {
    }
    
    public static boolean isVue3() {
        //2, 3
        return Objects.equals(ServletUtil.getHeader("vue-version"), "3");
    }
    
    public static boolean isOrignPc() {
        //pc, app
        return !Objects.equals(ServletUtil.getHeader("kingcmaioa-origin"), "app");
    }
    
    /**
     * 获取请求头参数，应用id
     *
     * @return
     */
    public static String getAppCode() {
        //主系统为空
        String appCode = ServletUtil.getHeader("app-code");
        if (StringUtil.isEmpty(appCode)) {
            appCode = KingcmaioaConst.MAIN_SYSTEM_CODE;
        }
        try {
            appCode = URLDecoder.decode(appCode, "UTF-8");
        } catch (Exception e) {
            e.getStackTrace();
        }
        return appCode;
    }
    
    public static String getLanguage() {
        String language = ServletUtil.getHeader("accept-language");
        if (StringUtil.isEmpty(language)) {
            language = GlobalConst.DEFAULT_LANGUAGE;
        }
        return language;
    }
}
