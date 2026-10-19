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
package com.kingcmaioa.wrapper;

import cn.dev33.satoken.context.SaHolder;
import cn.hutool.core.net.url.UrlQuery;
import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import jakarta.servlet.ReadListener;
import jakarta.servlet.ServletInputStream;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletRequestWrapper;
import com.kingcmaioa.constant.GlobalConst;
import com.kingcmaioa.handler.IRestHandler;
import com.kingcmaioa.util.StringUtil;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.util.StreamUtils;
import org.springframework.util.StringUtils;

import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Request封装 处理类型： application/json application/x-www-form-urlencoded
 */
@Slf4j
public class MyRequestWrapper extends HttpServletRequestWrapper {
    
    private static final String[] EMPTY_ARRAY = new String[0];
    
    protected final HttpServletRequest req;
    
    private final List<IRestHandler> handlers;
    
    protected Map<String, String[]> paramHashValues;
    
    @Getter
    @Setter
    protected String requestBody = null;
    
    private boolean supportBody;
    
    private boolean supportParameter;
    
    public MyRequestWrapper(HttpServletRequest request, List<IRestHandler> handlers) throws IOException {
        super(request);
        this.req = request;
        this.handlers = handlers == null ? Collections.emptyList() : handlers;
        if (!handlers.isEmpty()) {
            try {
                if (isJsonBodyRequest()) {
                    if (this.handlers.stream().anyMatch(IRestHandler::supportBodyJson)) {
                        processBody();
                    }
                } else if (isParameterRequest()) {
                    if (this.handlers.stream().anyMatch(IRestHandler::supportParameter)) {
                        processParameter();
                    }
                    if (this.handlers.stream().anyMatch(IRestHandler::supportBodyJson)) {
                        processFormBody();
                    }
                }
            } catch (Exception e) {
                log.error("请求解析失败：{}", SaHolder.getRequest().getRequestPath());
                throw e;
            }
        }
    }
    
    public void wrapperRequestData() throws IOException {
        try {
            if (isJsonBodyRequest()) {
                processBody();
            } else if (isParameterRequest()) {
                processParameter();
                processFormBody();
            }
        } catch (Exception e) {
            log.error("请求解析失败：{}", SaHolder.getRequest().getRequestPath());
            throw e;
        }
    }
    
    private void processBody() throws IOException {
        List<IRestHandler> bodyHandlers = this.handlers.stream()
                .filter(IRestHandler::supportBodyJson)
                .collect(Collectors.toList());
        this.requestBody = convertInputStreamToString(req.getInputStream());
        if (StringUtil.isNotEmpty(this.requestBody)) {
            Object jsonData = JSON.parse(this.requestBody);
            for (IRestHandler bodyHandler : bodyHandlers) {
                jsonData = bodyHandler.initBodyJson(jsonData);
            }
            requestBody = jsonData.toString();
            supportBody = true;
        }
    }
    
    private void processParameter() {
        List<IRestHandler> parameterHandlers = this.handlers.stream()
                .filter(IRestHandler::supportParameter)
                .collect(Collectors.toList());
        paramHashValues = new HashMap<>();
        paramHashValues.putAll(req.getParameterMap());
        parameterHandlers.forEach(h -> paramHashValues = h.initParameter(paramHashValues));
        supportParameter = true;
    }
    
    private void processFormBody() throws IOException {
        List<IRestHandler> bodyHandlers = this.handlers.stream()
                .filter(IRestHandler::supportBodyJson)
                .collect(Collectors.toList());
        this.requestBody = convertInputStreamToString(req.getInputStream());
        if (StringUtil.isNotEmpty(this.requestBody)) {
            Map<CharSequence, CharSequence> uriToListToMap = new UrlQuery().parse(this.requestBody,
                    GlobalConst.DEFAULT_CHARSET).getQueryMap();
            requestBody = JSON.toJSONString(uriToListToMap);
        }
        if (StringUtil.isNotEmpty(this.requestBody)) {
            Object jsonData = JSON.parse(this.requestBody);
            for (IRestHandler bodyHandler : bodyHandlers) {
                jsonData = bodyHandler.initBodyJson(jsonData);
            }
            Map<String, Object> formJson = (JSONObject) jsonData;
            UrlQuery urlQuery = new UrlQuery();
            for (Map.Entry<String, Object> entry : formJson.entrySet()) {
                urlQuery.add(entry.getKey(), entry.getValue());
            }
            requestBody = urlQuery.build(GlobalConst.DEFAULT_CHARSET);
            supportBody = true;
        }
    }
    
    @Override
    public BufferedReader getReader() throws IOException {
        if (supportBody) {
            return new BufferedReader(new StringReader(requestBody));
        } else {
            return super.getReader();
        }
    }
    
    @Override
    public ServletInputStream getInputStream() throws IOException {
        if (supportBody) {
            return new ServletInputStream() {
                private final InputStream in = new ByteArrayInputStream(
                        requestBody.getBytes(req.getCharacterEncoding()));
                
                @Override
                public int read() throws IOException {
                    return in.read();
                }
                
                @Override
                public boolean isFinished() {
                    return false;
                }
                
                @Override
                public boolean isReady() {
                    return false;
                }
                
                @Override
                public void setReadListener(ReadListener readListener) {
                
                }
            };
        } else {
            return super.getInputStream();
        }
    }
    
    @Override
    public Map<String, String[]> getParameterMap() {
        if (supportParameter) {
            return this.paramHashValues;
        } else {
            return super.getParameterMap();
        }
    }
    
    @Override
    public String getParameter(String name) {
        if (supportParameter) {
            String[] parameter = this.paramHashValues.getOrDefault(name, EMPTY_ARRAY);
            return parameter.length == 0 ? null : parameter[0];
        } else {
            return super.getParameter(name);
        }
    }
    
    @Override
    public String[] getParameterValues(String name) {
        if (supportParameter) {
            return this.paramHashValues.get(name);
        } else {
            return super.getParameterValues(name);
        }
    }
    
    @Override
    public Enumeration<String> getParameterNames() {
        if (supportParameter) {
            return Collections.enumeration(this.paramHashValues.keySet());
        } else {
            return super.getParameterNames();
        }
    }
    
    // 增加多个参数
    public void addAllParameters(Map<String, Object> otherParams) {
        for (Map.Entry<String, Object> entry : otherParams.entrySet()) {
            addParameter(entry.getKey(), entry.getValue());
        }
    }
    
    // 增加参数
    public void addParameter(String name, Object value) {
        if (value != null && paramHashValues != null) {
            if (value instanceof String[]) {
                paramHashValues.put(name, (String[]) value);
            } else if (value instanceof String) {
                paramHashValues.put(name, new String[] {(String) value});
            } else {
                paramHashValues.put(name, new String[] {String.valueOf(value)});
            }
        }
    }
    
    protected boolean isParameterRequest() {
        String contentType = this.req.getContentType();
        return StringUtil.isNotEmpty(contentType) && StringUtils.substringMatch(contentType, 0,
                MediaType.APPLICATION_FORM_URLENCODED_VALUE);
    }
    
    protected boolean isJsonBodyRequest() {
        String contentType = this.req.getContentType();
        return StringUtil.isNotEmpty(contentType) && StringUtils.substringMatch(contentType, 0,
                MediaType.APPLICATION_JSON_VALUE);
    }
    
    protected String convertInputStreamToString(InputStream inputStream) throws IOException {
        return StreamUtils.copyToString(inputStream, GlobalConst.DEFAULT_CHARSET);
    }
}
