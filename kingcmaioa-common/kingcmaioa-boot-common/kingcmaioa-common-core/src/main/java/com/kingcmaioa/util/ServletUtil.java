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
package com.kingcmaioa.util;

import cn.hutool.http.useragent.UserAgent;
import cn.hutool.http.useragent.UserAgentUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import com.kingcmaioa.constant.GlobalConst;
import org.apache.commons.lang3.StringUtils;
import org.springframework.util.AntPathMatcher;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.io.IOException;
import java.util.Collections;
import java.util.Enumeration;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 客户端工具类
 *
 * @author kingcmaioa
 */
public class ServletUtil {
    
    private static final AntPathMatcher ANT_PATH_MATCHER = new AntPathMatcher();
    
    private ServletUtil() {
    }
    
    /**
     * 获取request
     */
    public static HttpServletRequest getRequest() {
        ServletRequestAttributes request = getRequestAttributes();
        if (request == null) {
            return null;
        }
        return request.getRequest();
    }
    
    public static String getHeader(String name) {
        HttpServletRequest request = getRequest();
        if (request == null) {
            return null;
        }
        return request.getHeader(name);
    }
    
    /**
     * 判断是否是手机端登陆
     */
    public static boolean getIsMobileDevice() {
        return isMobileDevice(ServletUtil.getUserAgent());
    }
    
    /**
     * 判断是否是手机端登陆
     */
    public static boolean getIsMobileDevice(String userAgent) {
        return isMobileDevice(userAgent);
    }
    
    /**
     * 获取User-Agent
     */
    public static String getUserAgent() {
        return ServletUtil.getHeader("User-Agent");
    }
    
    /**
     * 判断是否是移动设备
     *
     * @param requestHeader
     * @return
     */
    public static boolean isMobileDevice(String requestHeader) {
        UserAgent userAgent = UserAgentUtil.parse(requestHeader);
        if (userAgent == null) {
            return false;
        }
        return userAgent.isMobile();
    }
    
    /**
     * 获取ServletPath
     */
    public static String getServletPath() {
        HttpServletRequest request = getRequest();
        if (request == null) {
            return null;
        }
        return request.getServletPath();
    }
    
    /**
     * 获取response
     */
    public static HttpServletResponse getResponse() {
        ServletRequestAttributes requestAttributes = getRequestAttributes();
        if (requestAttributes == null) {
            return null;
        }
        return requestAttributes.getResponse();
    }
    
    /**
     * 获取session
     */
    public static HttpSession getSession() {
        HttpServletRequest request = getRequest();
        if (request == null) {
            return null;
        }
        return request.getSession();
    }
    
    public static ServletRequestAttributes getRequestAttributes() {
        try {
            ServletRequestAttributes attributes =
                    (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
            // 测试是否被回收, 报错就是被回收了
            attributes.getRequest().getMethod();
            return attributes;
        } catch (Exception e) {
            return null;
        }
    }
    
    public static Map<String, String> getHeaders(HttpServletRequest request) {
        Map<String, String> map = new LinkedHashMap<>();
        Enumeration<String> enumeration = request.getHeaderNames();
        if (enumeration != null) {
            while (enumeration.hasMoreElements()) {
                String key = enumeration.nextElement();
                String value = request.getHeader(key);
                map.put(key, value);
            }
        }
        return map;
    }
    
    public static Map<String, Object> getParams(HttpServletRequest request) {
        Map<String, Object> parameters = new LinkedHashMap<>();
        Enumeration<String> parameterNames = request.getParameterNames();
        if (parameterNames != null) {
            while (parameterNames.hasMoreElements()) {
                String key = parameterNames.nextElement();
                if (key == null) {
                    continue;
                }
                parameters.put(key, request.getParameter(key));
            }
        }
        return parameters;
    }
    
    /**
     * 将字符串渲染到客户端
     *
     * @param response 渲染对象
     * @param string   待渲染的字符串
     * @return null
     */
    public static String renderString(HttpServletResponse response, String string) {
        try {
            response.setStatus(200);
            response.setContentType("application/json");
            response.setCharacterEncoding("utf-8");
            response.getWriter().print(string);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    /**
     * 是否是Ajax异步请求
     *
     * @param request
     */
    public static boolean isAjaxRequest(HttpServletRequest request) {
        String accept = request.getHeader("accept");
        if (accept != null && accept.contains("application/json")) {
            return true;
        }
        
        String xRequestedWith = request.getHeader("X-Requested-With");
        if (xRequestedWith != null && xRequestedWith.contains("XMLHttpRequest")) {
            return true;
        }
        
        String uri = request.getRequestURI();
        if (StringUtil.inStringIgnoreCase(uri, ".json", ".xml")) {
            return true;
        }
        
        String ajax = request.getParameter("__ajax");
        return StringUtil.inStringIgnoreCase(ajax, "json", "xml");
    }
    
    /**
     * 获取URL中的path变量
     *
     * @param pattern
     * @param path
     * @return
     */
    public static Map<String, String> getPathVariables(String pattern, String path) {
        Map<String, String> vars = null;
        try {
            if (!StringUtil.isEmpty(path)) {
                vars = ANT_PATH_MATCHER.extractUriTemplateVariables(pattern, path);
            }
        } catch (Exception e) {
            e.getStackTrace();
        }
        if (vars == null) {
            vars = Collections.emptyMap();
        }
        return vars;
    }
    
    /**
     * 获取当前访问地址中的path变量
     *
     * @param pattern
     * @return
     */
    public static Map<String, String> getPathVariables(String pattern) {
        return getPathVariables(pattern, getServletPath());
    }
    
    public static String getRequestHost() {
        HttpServletRequest request = getRequest();
        if (request != null) {
            String host = request.getHeader(GlobalConst.HEADER_HOST);
            if (StringUtil.isEmpty(host)) {
                host = request.getHeader("X-Forwarded-Host");
                if (StringUtil.isNotEmpty(host)) {
                    int index = host.lastIndexOf(",");
                    if (index != -1) {
                        return host.substring(index);
                    } else {
                        return host;
                    }
                } else {
                    host = request.getHeader("Host");
                }
            }
            if (StringUtil.isNotEmpty(host)) {
                return host;
            }
        }
        return StringUtils.EMPTY;
    }
}
