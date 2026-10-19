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
package com.kingcmaioa.i18n.util;

import com.kingcmaioa.constant.model.MCode;
import com.kingcmaioa.i18n.config.I18nProperties;
import com.kingcmaioa.util.context.SpringContext;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Component;

import java.util.Locale;

/**
 * 国际化工具类
 *
 * @author KINGCMAIOA开发平台组
 * @user N
 * @copyright 高玥贸易有限公司
 * @date 2024/3/21 14:00
 */
@Component
public class I18nUtil {
    
    private static final MessageSource MESSAGE_SOURCE = SpringContext.getBean(MessageSource.class, false);
    
    private static final I18nProperties I18N_PROPERTIES = SpringContext.getBean(I18nProperties.class, false);
    
    private I18nUtil() {
    }
    
    public static String getMessageStr(String code, String message, Locale locale, Object... args) {
        if (MESSAGE_SOURCE == null) {
            return message == null ? code : message;
        }
        if (message != null) {
            return MESSAGE_SOURCE.getMessage(code, args, message, locale);
        }
        return MESSAGE_SOURCE.getMessage(code, args, locale);
    }
    
    public static String getMessageStr(String code, String message, Object... args) {
        Locale locale;
        try {
            locale = LocaleContextHolder.getLocale();
        } catch (Exception e) {
            locale = Locale.forLanguageTag(I18N_PROPERTIES.getDefaultLanguage());
        }
        return getMessageStr(code, message, locale, args);
    }
    
    public static String getMessageStr(MCode mCode, Locale locale, Object... args) {
        return getMessageStr(mCode.getCode(), mCode.getDesc(), locale, args);
    }
    
    public static String getMessageStr(MCode mCode, Object... args) {
        return getMessageStr(mCode.getCode(), mCode.getDesc(), args);
    }
    
}
