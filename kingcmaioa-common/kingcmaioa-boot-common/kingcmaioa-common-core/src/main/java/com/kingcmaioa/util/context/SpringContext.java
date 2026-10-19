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

import com.kingcmaioa.exception.DataException;
import org.springframework.boot.web.context.ConfigurableWebServerApplicationContext;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextInitializer;
import org.springframework.context.ConfigurableApplicationContext;

/**
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/16 10:51
 */
public class SpringContext implements ApplicationContextInitializer<ConfigurableApplicationContext> {
    
    private static ApplicationContext applicationContext;
    
    public static ApplicationContext getApplicationContext() {
        assertApplicationContext();
        return applicationContext;
    }
    
    public static void setApplicationContext(ApplicationContext applicationContext) {
        SpringContext.applicationContext = applicationContext;
    }
    
    public static <T> T getBean(String beanName, boolean required) {
        assertApplicationContext();
        try {
            return (T) applicationContext.getBean(beanName);
        } catch (Exception e) {
            if (required) {
                throw e;
            }
        }
        return null;
    }
    
    public static <T> T getBean(Class<T> beanName, boolean required) {
        assertApplicationContext();
        try {
            return applicationContext.getBean(beanName);
        } catch (Exception e) {
            if (required) {
                throw e;
            }
        }
        return null;
    }
    
    public static <T> T getBean(String beanName) {
        return getBean(beanName, true);
    }
    
    public static <T> T getBean(Class<T> beanClass) {
        return getBean(beanClass, true);
    }
    
    private static void assertApplicationContext() {
        if (SpringContext.applicationContext == null) {
            throw new DataException("applicaitonContext属性为null,请检查是否注入了SpringContextHolder!");
        }
    }
    
    @Override
    public void initialize(ConfigurableApplicationContext applicationContext) {
        if (applicationContext instanceof ConfigurableWebServerApplicationContext) {
            setApplicationContext(applicationContext);
        }
    }
}
