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

import com.baomidou.lock.aop.LockAnnotationAdvisor;
import com.baomidou.lock.aop.LockInterceptor;
import org.springframework.aop.Pointcut;
import org.springframework.aop.aspectj.AspectJExpressionPointcut;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;

/**
 * Lock4jAop开关
 */
@Configuration(proxyBeanMethods = false)
public class Lock4jAutoConfiguration {
    
    @Bean
    @ConditionalOnProperty(prefix = "lock4j.aop", name = "enabled", havingValue = "true")
    public LockAnnotationAdvisor lockAnnotationAdvisor(LockInterceptor lockInterceptor) {
        return createLockAnnotationAdvisor(lockInterceptor);
    }
    
    private LockAnnotationAdvisor createLockAnnotationAdvisor(LockInterceptor lockInterceptor) {
        AspectJExpressionPointcut pointcut = new AspectJExpressionPointcut();
        pointcut.setExpression("within(com.kingcmaioa..*) && @annotation(com.baomidou.lock.annotation.Lock4j)");
        return new LockAnnotationAdvisor(lockInterceptor, Ordered.HIGHEST_PRECEDENCE) {
            @Override
            public Pointcut getPointcut() {
                return pointcut;
            }
        };
    }
    
    @Bean
    @ConditionalOnProperty(prefix = "lock4j.aop", name = "enabled", havingValue = "false", matchIfMissing = true)
    public LockAnnotationAdvisor lockAnnotationAdvisor2(LockInterceptor lockInterceptor) {
        return createLockAnnotationAdvisor2(lockInterceptor);
    }
    
    private LockAnnotationAdvisor createLockAnnotationAdvisor2(LockInterceptor lockInterceptor) {
        AspectJExpressionPointcut pointcut = new AspectJExpressionPointcut();
        pointcut.setExpression("within(com.kingcmaioa.config.*) && @annotation(com.baomidou.lock.annotation.Lock4j)");
        return new LockAnnotationAdvisor(lockInterceptor, Ordered.HIGHEST_PRECEDENCE) {
            @Override
            public Pointcut getPointcut() {
                return pointcut;
            }
        };
    }
}
