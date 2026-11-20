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
package com.kingcmaioa.i18n.core;

import com.kingcmaioa.constant.model.MCode;
import com.kingcmaioa.i18n.provider.I18nMessageProvider;
import org.springframework.context.support.AbstractMessageSource;

import java.text.MessageFormat;
import java.util.Locale;

/**
 * 自定义消息来源
 */
public class DynamicMessageSource extends AbstractMessageSource {
    
    private final I18nMessageProvider i18nMessageProvider;
    
    public DynamicMessageSource(I18nMessageProvider i18nMessageProvider) {
        this.i18nMessageProvider = i18nMessageProvider;
    }
    
    @Override
    protected MessageFormat resolveCode(String code, Locale locale) {
        MCode i18nMessage = i18nMessageProvider.getI18nMessage(code, locale);
        if (i18nMessage != null) {
            return createMessageFormat(i18nMessage.getDesc(), locale);
        }
        return null;
    }
}
