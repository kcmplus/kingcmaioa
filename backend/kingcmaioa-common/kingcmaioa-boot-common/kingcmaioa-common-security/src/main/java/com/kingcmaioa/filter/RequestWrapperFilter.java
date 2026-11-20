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

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.kingcmaioa.handler.IRestHandler;
import com.kingcmaioa.wrapper.MyRequestWrapper;
import com.kingcmaioa.wrapper.MyResponseWrapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

/**
 * 请求内容
 */
@Slf4j
@Order(-97)
public class RequestWrapperFilter extends OncePerRequestFilter {
    
    private final List<IRestHandler> handlers;
    
    public RequestWrapperFilter(List<IRestHandler> handlers) {
        this.handlers = handlers;
    }
    
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        if (handlers.isEmpty()) {
            filterChain.doFilter(request, response);
        } else {
            MyRequestWrapper myRequest = new MyRequestWrapper(request, handlers);
            MyResponseWrapper wrapResponse = new MyResponseWrapper(response, handlers);
            filterChain.doFilter(myRequest, wrapResponse);
            wrapResponse.doFinal();
        }
    }
    
}
