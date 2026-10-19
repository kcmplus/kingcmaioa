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
package com.kingcmaioa.database.plugins;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import jakarta.annotation.Nonnull;
import jakarta.annotation.Nullable;
import com.kingcmaioa.database.util.LogicDeleteHelper;
import org.aopalliance.intercept.MethodInterceptor;
import org.aopalliance.intercept.MethodInvocation;
import org.springframework.aop.framework.ProxyFactory;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Configuration;

/**
 * MybatisPlus删除方法拦截, 若调用删除方法标记当前为删除操作, MybatisPlusMetaObjectHandler 自动填充删除时间、删除人员
 */
@Configuration
@ConditionalOnProperty(prefix = "mybatis-plus.global-config.db-config", name = "logic-delete-field")
public class MyLogicServiceBeanPostProcessor implements BeanPostProcessor {
    
    @Override
    public Object postProcessAfterInitialization(Object bean, String beanName) throws BeansException {
        Object obj = BeanPostProcessor.super.postProcessAfterInitialization(bean, beanName);
        if (obj != null && BaseMapper.class.isAssignableFrom(obj.getClass())) {
            ProxyFactory factory = new ProxyFactory();
            factory.setTarget(obj);
            factory.addAdvice(new MethodInterceptor() {
                @Nullable
                @Override
                public Object invoke(@Nonnull MethodInvocation invocation) throws Throwable {
                    if (invocation.getMethod().getName().startsWith("delete")) {
                        LogicDeleteHelper.setDeleteAction();
                    }
                    try {
                        return invocation.proceed();
                    } finally {
                        LogicDeleteHelper.clearDeleteAction();
                    }
                }
            });
            return factory.getProxy();
        }
        return obj;
    }
}
