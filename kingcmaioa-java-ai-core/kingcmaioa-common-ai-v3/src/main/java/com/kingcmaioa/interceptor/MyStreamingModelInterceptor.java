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
package com.kingcmaioa.interceptor;

import com.alibaba.cloud.ai.graph.agent.interceptor.ModelRequest;
import com.alibaba.cloud.ai.graph.agent.interceptor.StreamingModelInterceptor;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.model.tenant.TenantVO;
import com.kingcmaioa.util.TenantHolder;
import com.kingcmaioa.util.UserProvider;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.model.ChatResponse;

public class MyStreamingModelInterceptor implements StreamingModelInterceptor {
    
    private UserInfo userInfo;
    
    private TenantVO tenantVO;
    
    public MyStreamingModelInterceptor() {
        userInfo = UserProvider.getLocalLoginUser();
        tenantVO = TenantHolder.getLocalTenantCache();
    }
    
    @Override
    public ChatResponse onStreamChunk(ChatResponse chunk, ModelRequest request) {
        setLocalThread();
        return StreamingModelInterceptor.super.onStreamChunk(chunk, request);
    }
    
    @Override
    public void afterStreamComplete(AssistantMessage aggregatedMessage, ModelRequest request) {
        setLocalThread();
        StreamingModelInterceptor.super.afterStreamComplete(aggregatedMessage, request);
    }
    
    @Override
    public void onStreamError(Throwable error, ModelRequest request) {
        setLocalThread();
        StreamingModelInterceptor.super.onStreamError(error, request);
    }
    
    private void setLocalThread() {
        UserProvider.setLocalLoginUser(userInfo);
        TenantHolder.setLocalTenantCache(tenantVO);
    }
}
