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

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationContextInitializer;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.Ordered;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.EnumerablePropertySource;
import org.springframework.core.env.PropertySource;

/**
 * 将Spring中的配置设置到系统属性中 conf2system: csp.sentinel.log.dir: log/${spring.application.name}/sentinel rocketmq.log.level:
 * "OFF" demo.enabled: false
 *
 * @author KINGCMAIOA开发平台组
 * @version V5.1.0
 * @copyright 高玥贸易有限公司（https://www.kcm123.com）
 * @date 2024-12-17
 */
@Slf4j
public class Conf2SystemConfiguration
        implements ApplicationContextInitializer<ConfigurableApplicationContext>, Ordered {
    
    private static final String PREFIX = "conf2system.";
    
    @Override
    public void initialize(ConfigurableApplicationContext applicationContext) {
        ConfigurableEnvironment environment = applicationContext.getEnvironment();
        for (PropertySource<?> source : applicationContext.getEnvironment().getPropertySources()) {
            if (source instanceof EnumerablePropertySource) {
                for (String propertyName : ((EnumerablePropertySource<?>) source).getPropertyNames()) {
                    if (propertyName.startsWith(PREFIX)) {
                        Object value = environment.getProperty(propertyName);
                        if (value != null) {
                            System.setProperty(propertyName.substring(PREFIX.length()), String.valueOf(value));
                            if (log.isDebugEnabled()) {
                                log.debug("Setting system property [{}] to [{}]",
                                        propertyName.substring(PREFIX.length()), value);
                            }
                        }
                    }
                }
            }
        }
    }
    
    @Override
    public int getOrder() {
        return Ordered.HIGHEST_PRECEDENCE + 1000;
    }
}
