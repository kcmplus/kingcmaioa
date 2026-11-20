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
package com.kingcmaioa.config;

import cn.hutool.http.useragent.Browser;
import cn.hutool.http.useragent.OS;
import cn.hutool.http.useragent.Platform;
import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.JSONWriter;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.kingcmaioa.i18n.config.I18nProperties;
import com.kingcmaioa.properties.GatewayWhite;
import com.kingcmaioa.properties.MvcSecurityProperties;
import com.kingcmaioa.properties.SecurityProperties;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.context.SpringContext;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingClass;
import org.springframework.boot.autoconfigure.jackson.JacksonProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import java.util.TimeZone;

@Configuration(proxyBeanMethods = false)
public class CoreAutoConfiguration implements InitializingBean {
    
    @Bean
    @ConditionalOnMissingBean
    @ConfigurationProperties(prefix = GatewayWhite.PREFIX)
    public GatewayWhite getGateWhite() {
        return new GatewayWhite();
    }
    
    @Bean
    @ConditionalOnMissingBean
    @ConfigurationProperties(prefix = SecurityProperties.PREFIX)
    public SecurityProperties getSecurityProperties() {
        SecurityProperties.setInstance(new SecurityProperties());
        return SecurityProperties.getInstance();
    }
    
    @Bean
    @ConditionalOnMissingBean
    @ConfigurationProperties(prefix = ConfigValueUtil.PREFIX)
    public ConfigValueUtil getConfigValueUtil() {
        return new ConfigValueUtil();
    }
    
    @Bean
    @Primary
    @ConfigurationProperties(prefix = "spring.messages")
    public I18nProperties getI18nProperties() {
        return new I18nProperties();
    }
    
    @Bean
    @ConditionalOnMissingBean
    @ConfigurationProperties(prefix = MvcSecurityProperties.PREFIX)
    public MvcSecurityProperties getCorsProperties() {
        return new MvcSecurityProperties();
    }
    
    @Bean
    public ApplicationStartErrorCheck getApplicationStartupErrorCheck() {
        return new ApplicationStartErrorCheck();
    }
    
    @Bean
    @ConditionalOnMissingClass
    public JavaTimeModule javaTime() {
        return new JavaTimeModule();
    }
    
    /*@Bean
    @Order(Ordered.HIGHEST_PRECEDENCE)
    public Jackson2ObjectMapperBuilderCustomizer jackson2ObjectMapperBuilderCustomizer() {
        return builder -> builder.modules(new JavaTimeModule());
    }*/
    
    @Override
    public void afterPropertiesSet() {
        // UserAgent
        initUserAgent();
        initFastJson();
    }
    
    private void initUserAgent() {
        String name = "OpenHarmony";
        
        // Harmony 鸿蒙OS
        OS.addCustomOs(name, name, "OpenHarmony\\s+(\\d+([._]\\d+)*)");
        // 鸿蒙OS移动端
        Platform platform = new Platform(name, "Phone;\\s*OpenHarmony\\s*");
        Platform.mobilePlatforms.add(platform);
        Platform.platforms.add(platform);
        Browser.browers.add(0, new Browser(name, "Phone;\\s*OpenHarmony.*ArkWeb", "ArkWeb\\/([\\d\\w\\.\\-]+)"));
        Browser.browers.add(1,
                new Browser("WindowsWechat", "MicroMessenger\\/.*WindowsWechat", "MicroMessenger\\/([\\d\\w\\.\\-]+)"));
        Browser.browers.add(1,
                new Browser("DingTalk-PC", "DTWKWebView Channel", "DTWKWebView Channel\\/([\\d\\w\\.\\-]+)"));
    }
    
    private void initFastJson() {
        JSON.config(JSONReader.Feature.DisableStringArrayUnwrapping, true);
        // 序列化的是key固定string。
        JSON.config(JSONWriter.Feature.WriteNonStringKeyAsString, true);
        JacksonProperties jacksonProperties = SpringContext.getBean(JacksonProperties.class, false);
        JSON.configWriterDateFormat("iso8601");
        JSON.configReaderDateFormat("yyyy-MM-dd HH:mm:ss");
        if (jacksonProperties != null) {
            TimeZone timeZone = jacksonProperties.getTimeZone();
            if (timeZone != null) {
                JSON.configWriterZoneId(timeZone.toZoneId());
                JSON.configReaderZoneId(timeZone.toZoneId());
            }
            String dateFormat = jacksonProperties.getDateFormat();
            if (Boolean.TRUE.equals(
                    jacksonProperties.getSerialization().get(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS))) {
                JSON.configWriterDateFormat("millis");
                JSON.configReaderDateFormat("millis");
            } else if (StringUtil.isNotEmpty(dateFormat)) {
                JSON.configWriterDateFormat(dateFormat);
                JSON.configReaderDateFormat(dateFormat);
            }
        }
    }
}
