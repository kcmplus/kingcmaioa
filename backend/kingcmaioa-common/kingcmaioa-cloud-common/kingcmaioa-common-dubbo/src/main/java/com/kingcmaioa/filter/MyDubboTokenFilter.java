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
package com.kingcmaioa.filter;

import cn.dev33.satoken.same.SaSameUtil;
import cn.hutool.extra.spring.SpringUtil;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.config.ConfigValueUtil;
import com.kingcmaioa.consts.AuthConsts;
import com.kingcmaioa.database.util.TenantDataSourceUtil;
import com.kingcmaioa.properties.SecurityProperties;
import com.kingcmaioa.util.Constants;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.TenantHolder;
import com.kingcmaioa.util.UserProvider;
import org.apache.dubbo.common.URL;
import org.apache.dubbo.common.constants.CommonConstants;
import org.apache.dubbo.common.extension.Activate;
import org.apache.dubbo.rpc.Filter;
import org.apache.dubbo.rpc.Invocation;
import org.apache.dubbo.rpc.Invoker;
import org.apache.dubbo.rpc.Result;
import org.apache.dubbo.rpc.RpcException;

/**
 * Dubbo过滤器 自动传递装载UserInfo
 */
@Activate(group = {CommonConstants.PROVIDER, CommonConstants.CONSUMER}, order = 101)
public class MyDubboTokenFilter implements Filter {
    
    private static final SecurityProperties SECURITY_PROPERTIES = SpringUtil.getBean(SecurityProperties.class);
    
    private static final ConfigValueUtil CONFIG_VALUE_UTIL = SpringUtil.getBean(ConfigValueUtil.class);
    
    @Override
    public Result invoke(Invoker<?> invoker, Invocation invocation) throws RpcException {
        UserInfo userInfo;
        String tenantId = null;
        Result result;
        URL url = invoker.getUrl();
        boolean isProvider = CommonConstants.PROVIDER_SIDE.equals(url.getParameter(CommonConstants.SIDE_KEY));
        //Provider端
        if (isProvider) {
            try {
                if (SECURITY_PROPERTIES.isEnableInnerAuth()) {
                    String innerToken = invocation.getAttachment(AuthConsts.INNER_TOKEN_KEY);
                    SaSameUtil.checkToken(innerToken);
                }
                //设置本地认证信息
                userInfo = (UserInfo) invocation.getObjectAttachment(Constants.AUTHORIZATION);
                UserProvider.setLocalLoginUser(userInfo);
                //设置租户信息
                if (CONFIG_VALUE_UTIL.isMultiTenancy()) {
                    if (StringUtil.isNotEmpty(userInfo.getTenantId())) {
                        TenantDataSourceUtil.switchTenant(userInfo.getTenantId());
                    } else {
                        tenantId = invocation.getAttachment(AuthConsts.INNER_TENANT_ID);
                        if (StringUtil.isNotEmpty(tenantId)) {
                            TenantDataSourceUtil.switchTenant(tenantId);
                        }
                    }
                }
                try {
                    result = invoker.invoke(invocation);
                } finally {
                    UserProvider.clearLocalUser();
                    TenantHolder.setLocalTenantCache(null);
                }
            } finally {
                //清除用户缓存
                UserProvider.clearLocalUser();
            }
        } else {
            //Consumer端
            //传递UserInfo
            userInfo = UserProvider.getUser();
            if (userInfo.getUserId() != null) {
                invocation.setAttachment(Constants.AUTHORIZATION, userInfo);
                tenantId = userInfo.getTenantId();
            }
            if (StringUtil.isEmpty(tenantId)) {
                tenantId = TenantHolder.getDatasourceId();
            }
            if (StringUtil.isNotEmpty(tenantId)) {
                invocation.setAttachment(AuthConsts.INNER_TENANT_ID, tenantId);
            }
            if (SECURITY_PROPERTIES.isEnableInnerAuth()) {
                invocation.setAttachment(AuthConsts.INNER_TOKEN_KEY, UserProvider.getInnerAuthToken());
            }
            result = invoker.invoke(invocation);
        }
        return result;
    }
    
}
