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

import cn.dev33.satoken.annotation.handler.SaAnnotationHandlerInterface;
import cn.dev33.satoken.context.SaHolder;
import cn.dev33.satoken.fun.strategy.SaHasElementFunction;
import cn.dev33.satoken.interceptor.SaInterceptor;
import cn.dev33.satoken.same.SaSameUtil;
import cn.dev33.satoken.strategy.SaAnnotationStrategy;
import cn.dev33.satoken.strategy.SaStrategy;
import jakarta.servlet.Filter;
import com.kingcmaioa.annotation.SaCheckSame;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.consts.AuthConsts;
import com.kingcmaioa.encrypt.EncryptRestInterceptor;
import com.kingcmaioa.filter.ClearThreadContextFilter;
import com.kingcmaioa.filter.RequestWrapperFilter;
import com.kingcmaioa.filter.SecurityFilter;
import com.kingcmaioa.handler.IRestHandler;
import com.kingcmaioa.properties.SecurityProperties;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import com.kingcmaioa.util.context.SpringContext;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.lang.reflect.AnnotatedElement;
import java.util.List;

/**
 * @author KINGCMAIOA开发平台组
 * @copyright 高玥贸易有限公司
 */
@Slf4j
@Configuration
@ConditionalOnWebApplication(type = ConditionalOnWebApplication.Type.SERVLET)
public class SecurityConfiguration implements WebMvcConfigurer {
    
    private SecurityProperties securityProperties;
    
    @Autowired
    public void setSecurityProperties(SecurityProperties securityProperties) {
        this.securityProperties = securityProperties;
    }
    
    /**
     * 注册sa-token的拦截器
     */
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        initSaInterfaceAuth(registry);
        initEncryptRestInterceptor(registry);
    }
    
    /**
     * 请求封装过滤器
     */
    @Bean("myRequestWrapperFilter")
    @ConditionalOnMissingBean(name = "myRequestWrapperFilter")
    public Filter getRequestWrapperFilter(List<IRestHandler> handlers) {
        return new RequestWrapperFilter(handlers);
    }
    
    /**
     * 线程变量清除过滤器
     */
    @Bean("myClearThreadContextFilter")
    @ConditionalOnMissingBean(name = "myClearThreadContextFilter")
    public Filter getClearThreadContextFilter() {
        return new ClearThreadContextFilter();
    }
    
    /**
     * 来源验证、用户、租户设置过滤器
     */
    @Bean("mySecurityFilter")
    @ConditionalOnMissingBean(name = "mySecurityFilter")
    public Filter getSecurityFilter(SecurityProperties securityProperties, ConfigValueUtil configValueUtil) {
        return new SecurityFilter(securityProperties, configValueUtil).addInclude("/**");
    }
    
    /**
     * 传输加密
     */
    @Bean("myEncryptRestInterceptor")
    @ConditionalOnMissingBean(name = "myEncryptRestInterceptor")
    @ConditionalOnProperty(prefix = "security", name = "enable-rest-encrypt", havingValue = "true")
    public HandlerInterceptor getEncryptRestInterceptor() {
        return new EncryptRestInterceptor();
    }
    
    protected void initEncryptRestInterceptor(InterceptorRegistry registry) {
        if (securityProperties.isEnableRestEncrypt()) {
            registry.addInterceptor(SpringContext.getBean("myEncryptRestInterceptor"));
        }
    }
    
    protected void initSaInterfaceAuth(InterceptorRegistry registry) {
        if (securityProperties.isEnablePreAuth()) {
            // 注册同源校验
            SaAnnotationStrategy.instance.registerAnnotationHandler(new SaAnnotationHandlerInterface<SaCheckSame>() {
                @Override
                public Class<SaCheckSame> getHandlerAnnotationClass() {
                    return SaCheckSame.class;
                }
                
                @Override
                public void checkMethod(SaCheckSame at, AnnotatedElement element) {
                    SaSameUtil.checkToken(SaHolder.getRequest().getHeader(AuthConsts.INNER_TOKEN_KEY));
                }
            });
            // 开启接口请求权限控制
            registry.addInterceptor(new SaInterceptor().isAnnotation(securityProperties.isEnablePreAuth()))
                    .addPathPatterns("/**");
        }
        //接口鉴权忽略管理员、内部请求
        SaHasElementFunction oldCheckFunc = SaStrategy.instance.hasElement;
        SaStrategy.instance.hasElement = (list, element) -> {
            //启用之后才验证
            if (securityProperties.isEnablePreAuth()) {
                UserInfo userInfo = UserProvider.getUser();
                //未获取到用户信息返回false
                if (StringUtil.isEmpty(userInfo.getUserId())) {
                    return false;
                }
                //管理员返回true
                if (Boolean.TRUE.equals(userInfo.getIsAdministrator())) {
                    return true;
                }
                boolean result = oldCheckFunc.apply(list, element);
                //如果鉴权失败， 检测是否来自内部请求
                if (!result) {
                    String innerToken = SaHolder.getRequest().getHeader(AuthConsts.INNER_TOKEN_KEY);
                    //来自内部请求(非网关) 无需鉴权
                    if (UserProvider.isValidInnerToken(innerToken)) {
                        result = true;
                    }
                }
                return result;
            }
            return true;
        };
    }
    
}
