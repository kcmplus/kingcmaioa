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

import cn.hutool.core.util.ReflectUtil;
import com.kingcmaioa.i18n.provider.MessageSourceProvider;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.support.ReloadableResourceBundleMessageSource;

import java.io.IOException;
import java.io.StringReader;
import java.util.List;
import java.util.Locale;
import java.util.Properties;
import java.util.concurrent.ConcurrentMap;

/**
 * 本地动态消息来源
 *
 * @author KINGCMAIOA开发平台组
 * @user N
 * @copyright 高玥贸易有限公司
 * @date 2024/3/21 14:00
 */
@Slf4j
public class MyReloadableResourceBundleMessageSource extends ReloadableResourceBundleMessageSource {
    
    @Getter
    private final ConcurrentMap<String, PropertiesHolder> cachedPropertiesCopy;
    
    @Getter
    private final ConcurrentMap<Locale, PropertiesHolder> cachedMergedPropertiesCopy;
    
    private final List<MessageSourceProvider> messageSourceProviders;
    
    public MyReloadableResourceBundleMessageSource(List<MessageSourceProvider> messageSourceProviders) {
        this.messageSourceProviders = messageSourceProviders;
        cachedPropertiesCopy = (ConcurrentMap<String, PropertiesHolder>) ReflectUtil.getFieldValue(this,
                "cachedProperties");
        cachedMergedPropertiesCopy = (ConcurrentMap<Locale, PropertiesHolder>) ReflectUtil.getFieldValue(this,
                "cachedMergedProperties");
    }
    
    @Override
    protected PropertiesHolder refreshProperties(String filename, PropertiesHolder propHolder) {
        propHolder = super.refreshProperties(filename, propHolder);
        // 本地未获取到语言翻译文件, 从自定义来源获取
        if (propHolder.getProperties() == null && messageSourceProviders != null) {
            for (MessageSourceProvider messageSourceProvider : messageSourceProviders) {
                try {
                    String config = messageSourceProvider.loadMessageResource(filename, this);
                    if (config != null) {
                        propHolder = refreshConfig(filename, config);
                        break;
                    }
                } catch (Exception e) {
                    log.error("加载语言配置失败：{}, {}", filename, e.getMessage(), e);
                }
            }
        }
        return propHolder;
    }
    
    /**
     * 刷新语言配置文件
     *
     * @param filename 语言文件
     * @param config   properties内容
     * @throws IOException
     */
    public PropertiesHolder refreshConfig(String filename, String config) throws IOException {
        long refreshTimestamp = (getCacheMillis() < 0 ? -1 : System.currentTimeMillis());
        Properties properties = new Properties();
        properties.load(new StringReader(config));
        PropertiesHolder propertiesHolder = new PropertiesHolder(properties, refreshTimestamp);
        propertiesHolder.setRefreshTimestamp(refreshTimestamp);
        this.cachedPropertiesCopy.put(filename, propertiesHolder);
        this.cachedMergedPropertiesCopy.clear();
        return propertiesHolder;
    }
    
    /**
     * 更新某个语言中的配置
     *
     * @param filename 语言文件
     * @param property 语言标识符
     * @param value    语言内容
     */
    public void refreshConfig(String filename, String property, String value) {
        PropertiesHolder propertiesHolder = cachedPropertiesCopy.get(filename);
        Properties properties = propertiesHolder.getProperties();
        if (properties != null) {
            properties.setProperty(property, value);
            this.cachedMergedPropertiesCopy.clear();
        }
    }
}
