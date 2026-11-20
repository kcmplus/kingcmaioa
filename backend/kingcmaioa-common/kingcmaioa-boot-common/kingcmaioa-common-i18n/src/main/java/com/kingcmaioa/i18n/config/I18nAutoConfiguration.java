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
package com.kingcmaioa.i18n.config;

import com.kingcmaioa.config.ConfigValueUtil;
import com.kingcmaioa.i18n.core.DynamicMessageSource;
import com.kingcmaioa.i18n.core.MyReloadableResourceBundleMessageSource;
import com.kingcmaioa.i18n.provider.DynamicMessageProvider;
import com.kingcmaioa.i18n.provider.I18nMessageProvider;
import com.kingcmaioa.i18n.provider.MessageSourceProvider;
import com.kingcmaioa.i18n.provider.MyDynamicMessageProvider;
import com.kingcmaioa.i18n.provider.MyI18nMessageProvider;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.context.MessageSourceProperties;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ReloadableResourceBundleMessageSource;
import org.springframework.util.StringUtils;

import java.time.Duration;
import java.util.Collection;
import java.util.List;

/**
 * 国际化语言配置类
 */
@Configuration(proxyBeanMethods = false)
public class I18nAutoConfiguration {
    
    @Primary
    @Bean(AbstractApplicationContext.MESSAGE_SOURCE_BEAN_NAME)
    public MessageSource messageSource(MessageSourceProperties properties,
            List<MessageSourceProvider> messageSourceProviders, DynamicMessageSource dynamicMessageSource) {
        ReloadableResourceBundleMessageSource messageSource = new MyReloadableResourceBundleMessageSource(
                messageSourceProviders);
        Object basename = properties.getBasename();
        if (basename != null) {
            if (basename instanceof String) {
                if (!((String) basename).isEmpty()) {
                    messageSource.setBasenames(StringUtils.commaDelimitedListToStringArray(
                            StringUtils.trimAllWhitespace((String) basename)));
                }
            } else if (basename instanceof Collection && !((Collection<?>) basename).isEmpty()) {
                messageSource.setBasenames(((Collection<?>) basename).toArray(new String[0]));
            }
        }
        if (properties.getEncoding() != null) {
            messageSource.setDefaultEncoding(properties.getEncoding().name());
        }
        messageSource.setFallbackToSystemLocale(properties.isFallbackToSystemLocale());
        Duration cacheDuration = properties.getCacheDuration();
        if (cacheDuration != null) {
            messageSource.setCacheMillis(cacheDuration.toMillis());
        }
        messageSource.setAlwaysUseMessageFormat(properties.isAlwaysUseMessageFormat());
        messageSource.setUseCodeAsDefaultMessage(properties.isUseCodeAsDefaultMessage());
        
        dynamicMessageSource.setParentMessageSource(messageSource);
        return dynamicMessageSource;
    }
    
    @Bean
    @ConditionalOnMissingBean
    public DynamicMessageSource getDynamicMessageSource(I18nMessageProvider i18nMessageProvider) {
        return new DynamicMessageSource(i18nMessageProvider);
    }
    
    @Bean
    @ConditionalOnMissingBean
    public DynamicMessageProvider getDynamicMessageProvider() {
        return new MyDynamicMessageProvider();
    }
    
    @Bean
    @ConditionalOnMissingBean
    public I18nMessageProvider getI18nMessageProvider(ConfigValueUtil configValueUtil,
            DynamicMessageProvider dynamicMessageProvider) {
        return new MyI18nMessageProvider(configValueUtil, dynamicMessageProvider);
    }
    
}
