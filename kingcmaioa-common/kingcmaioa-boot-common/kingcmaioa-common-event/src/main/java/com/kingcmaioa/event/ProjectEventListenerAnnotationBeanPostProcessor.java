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
package com.kingcmaioa.event;

import cn.hutool.core.util.ReflectUtil;
import com.kingcmaioa.config.ApplicationStartErrorCheck;
import com.kingcmaioa.constant.GlobalConst;
import com.kingcmaioa.module.ProjectEvent;
import com.kingcmaioa.module.ProjectEventInstance;
import com.kingcmaioa.util.StringUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.aop.support.AopUtils;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.core.annotation.AnnotatedElementUtils;
import org.springframework.util.Assert;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 自定义事件处理器扫描
 */
@Slf4j
public class ProjectEventListenerAnnotationBeanPostProcessor implements BeanPostProcessor {
    
    private final List<String> scanPackages = Arrays.asList(GlobalConst.PROJECT_SCAN_PACKAGES.split(";"));
    
    private final List<Class<?>> initedClass = new ArrayList<>();
    
    @Override
    public Object postProcessAfterInitialization(Object bean, String beanName) throws BeansException {
        Class<?> targetClass = AopUtils.isAopProxy(bean) ? AopUtils.getTargetClass(bean) : bean.getClass();
        boolean isMatch = scanPackages.stream().anyMatch(s -> targetClass.getName().startsWith(s));
        if (isMatch && !initedClass.contains(targetClass)) {
            ApplicationStartErrorCheck.addTask(() -> {
                try {
                    initedClass.add(targetClass);
                    Method[] uniqueDeclaredMethods = ReflectionUtils.getUniqueDeclaredMethods(targetClass,
                            ReflectionUtils.USER_DECLARED_METHODS);
                    for (Method method : uniqueDeclaredMethods) {
                        ProjectEventListener listener = AnnotatedElementUtils.findMergedAnnotation(method,
                                ProjectEventListener.class);
                        if (listener != null) {
                            String[] channel = listener.channel();
                            String[] channelPattern = listener.channelRegex();
                            String[] channelSpel = listener.channelSpel();
                            Set<String> channelSet = Arrays.stream(channel)
                                    .filter(StringUtil::isNotEmpty)
                                    .collect(Collectors.toSet());
                            Set<String> channelPatternSet = Arrays.stream(channelPattern)
                                    .filter(StringUtil::isNotEmpty)
                                    .collect(Collectors.toSet());
                            Set<String> channelSpelSet = Arrays.stream(channelSpel)
                                    .filter(StringUtil::isNotEmpty)
                                    .collect(Collectors.toSet());
                            if (channelSet.isEmpty() && channelPatternSet.isEmpty() && channelSpelSet.isEmpty()) {
                                throw new IllegalArgumentException(getLogText(beanName, method.getName(),
                                        "channel和channelPattern和channelSpel必须填写一个"));
                            }
                            
                            // 检查参数数量小于等于1
                            int paramCount = method.getParameterCount();
                            if (paramCount > 1) {
                                throw new IllegalArgumentException(
                                        getLogText(beanName, method.getName(), "参数只能小于1个"));
                            } else if (paramCount == 1 && !method.getParameterTypes()[0].equals(
                                    ProjectEventInstance.class)) {
                                throw new IllegalArgumentException(getLogText(beanName, method.getName(),
                                        "参数只能是com.kingcmaioa.module.ProjectEventInstance"));
                            }
                            
                            String topic = listener.toptic();
                            Assert.hasLength(topic, "主题不允许为空");
                            for (String s : channelSet) {
                                ProjectEventHolder.addEventListener(topic, new ProjectEventKeyMatcher.Text(s),
                                        event -> invokeMethod(bean, method, event));
                            }
                            for (String s : channelPatternSet) {
                                ProjectEventHolder.addEventListener(topic, new ProjectEventKeyMatcher.Pattern(s),
                                        event -> invokeMethod(bean, method, event));
                            }
                            for (String s : channelSpelSet) {
                                ProjectEventHolder.addEventListener(topic, new ProjectEventKeyMatcher.Spel(s),
                                        event -> invokeMethod(bean, method, event));
                            }
                            if (log.isDebugEnabled()) {
                                log.debug(getLogText(beanName, method.getName(), "注册成功"));
                            }
                        }
                    }
                } catch (Exception e) {
                    ApplicationStartErrorCheck.setStartError();
                    throw e;
                }
            });
        }
        
        return bean;
    }
    
    private void invokeMethod(Object bean, Method method, ProjectEvent topicEvent) {
        ReflectUtil.invoke(bean, method, topicEvent);
    }
    
    private String getLogText(String bean, String method, String text) {
        return "@ProjectEventListener注解的对象[" + bean + "]方法[" + method + "]" + text;
    }
}
