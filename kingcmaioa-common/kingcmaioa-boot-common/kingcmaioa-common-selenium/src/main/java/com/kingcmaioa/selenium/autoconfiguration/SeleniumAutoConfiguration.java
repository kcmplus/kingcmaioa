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
package com.kingcmaioa.selenium.autoconfiguration;

import com.kingcmaioa.selenium.SeleniumHelper;
import com.kingcmaioa.selenium.consts.SeleniumConsts;
import com.kingcmaioa.selenium.driver.ChromeBrowser;
import com.kingcmaioa.selenium.properties.SeleniumProperties;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;

@Configuration(proxyBeanMethods = false)
@Import(SeleniumHelper.class)
@Slf4j
public class SeleniumAutoConfiguration {
    
    @Bean
    @ConfigurationProperties(SeleniumConsts.SELENIUM)
    public SeleniumProperties getSeleniumProperties() {
        return new SeleniumProperties();
    }
    
    @Lazy
    @ConditionalOnMissingBean(name = SeleniumConsts.BROWSER_BEAN_PREFIX + SeleniumConsts.BROWSER_TYPE_CHROME)
    @Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
    @Bean(value = SeleniumConsts.BROWSER_BEAN_PREFIX
            + SeleniumConsts.BROWSER_TYPE_CHROME, initMethod = "init", destroyMethod = "close")
    public ChromeBrowser getChromeBrowser() {
        if (log.isDebugEnabled()) {
            log.debug(SeleniumConsts.MARKER, "Init New Chrome");
        }
        return new ChromeBrowser();
    }
}
