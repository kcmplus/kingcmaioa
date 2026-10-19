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

import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.common.URL;
import org.apache.dubbo.common.constants.CommonConstants;
import org.apache.dubbo.common.extension.Activate;
import org.apache.dubbo.rpc.Filter;
import org.apache.dubbo.rpc.Invocation;
import org.apache.dubbo.rpc.Invoker;
import org.apache.dubbo.rpc.Result;
import org.apache.dubbo.rpc.RpcException;

/**
 * Dubbo请求过滤器
 */
@Slf4j
@Activate(group = {CommonConstants.PROVIDER, CommonConstants.CONSUMER}, order = 100)
public class MyDubboRequestFilter implements Filter {
    
    @Override
    public Result invoke(Invoker<?> invoker, Invocation invocation) throws RpcException {
        Result result;
        URL url = invoker.getUrl();
        boolean isProvider = CommonConstants.PROVIDER_SIDE.equals(url.getParameter(CommonConstants.SIDE_KEY));
        //Provider端记录日志
        if (isProvider) {
            long startTime = System.currentTimeMillis();
            result = invoker.invoke(invocation);
            long elapsed = System.currentTimeMillis() - startTime;
            
            String baselog = "Client[" + CommonConstants.PROVIDER + "],InterfaceName=[" + invocation.getInvoker()
                    .getInterface()
                    .getSimpleName() + "],MethodName=[" + invocation.getMethodName() + "]";
            if (result.hasException()) {
                log.error("DUBBO - 处理异常： {}, Exception = {}", baselog, result.getException());
            } else {
                if (log.isDebugEnabled()) {
                    log.debug("DUBBO - 服务响应: {}, Elapsed=[{}ms]", baselog, elapsed);
                }
            }
            
        } else {
            result = invoker.invoke(invocation);
        }
        return result;
    }
    
}
