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

import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import cn.hutool.http.Method;
import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import jakarta.servlet.http.HttpServletRequest;
import lombok.Cleanup;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/16 10:51
 */
@Slf4j
public class IpUtil {
    
    private static final String LOCALHOST = "localhost";
    
    private static final String IP = "127.0.0.1";
    
    private static final String UNKNOWN = "unknown";
    
    /**
     * 检测ip信息的网站
     */
    private static final String IP_URL =
            "https://sp0.baidu.com/8aQDcjqpAAV3otqbppnN2DJv/api" + ".php?query={ip}&resource_id=6006";
    
    /**
     * IP的正则
     */
    private static final Pattern IP_PATTERN = Pattern.compile("(1\\d{1,2}|2[0-4]\\d|25[0-5]|\\d{1,2})\\.");
    
    /**
     * 内网IP
     *
     * @return
     */
    private static final List<Pattern> IP_FILTER_REGEX_LIST = new ArrayList<>();
    
    static {
        Set<String> ipFilter = new HashSet<>();
        ipFilter.add(
                "^10\\.(1\\d{2}|2[0-4]\\d|25[0-5]|[1-9]\\d|[0-9])" + "\\.(1\\d{2}|2[0-4]\\d|25[0-5]|[1-9]\\d|[0-9])"
                        + "\\.(1\\d{2}|2[0-4]\\d|25[0-5]|[1-9]\\d|[0-9])$");
        // B类地址范围: 172.16.0.0---172.31.255.255
        ipFilter.add("^172\\.(1[6789]|2[0-9]|3[01])\\" + ".(1\\d{2}|2[0-4]\\d|25[0-5]|[1-9]\\d|[0-9])\\"
                + ".(1\\d{2}|2[0-4]\\d|25[0-5]|[1-9]\\d|[0-9])$");
        // C类地址范围: 192.168.0.0---192.168.255.255
        ipFilter.add("^192\\.168\\.(1\\d{2}|2[0-4]\\d|25[0-5]|[1-9]\\d|[0-9])\\"
                + ".(1\\d{2}|2[0-4]\\d|25[0-5]|[1-9]\\d|[0-9])$");
        ipFilter.add(IP);
        ipFilter.add("0.0.0.0");
        ipFilter.add(LOCALHOST);
        for (String tmp : ipFilter) {
            IP_FILTER_REGEX_LIST.add(Pattern.compile(tmp));
        }
    }
    
    private IpUtil() {
    }
    
    public static String getIpAddr() {
        HttpServletRequest request = ServletUtil.getRequest();
        if (request == null) {
            //任务调度调用数据接口, 无法获取IP
            return IP;
        }
        String xIp = request.getHeader("X-Real-IP");
        String xFor = request.getHeader("X-Forwarded-For");
        if (StringUtil.isNotEmpty(xFor) && !"unKnown".equalsIgnoreCase(xFor)) {
            int index = xFor.indexOf(",");
            if (index != -1) {
                xFor = xFor.substring(0, index);
            }
        } else {
            xFor = xIp;
        }
        if (StringUtils.isBlank(xFor) || UNKNOWN.equalsIgnoreCase(xFor)) {
            xFor = request.getHeader("Proxy-Client-IP");
        }
        if (StringUtils.isBlank(xFor) || UNKNOWN.equalsIgnoreCase(xFor)) {
            xFor = request.getHeader("WL-Proxy-Client-IP");
        }
        if (StringUtils.isBlank(xFor) || UNKNOWN.equalsIgnoreCase(xFor)) {
            xFor = request.getHeader("HTTP_CLIENT_IP");
        }
        if (StringUtils.isBlank(xFor) || UNKNOWN.equalsIgnoreCase(xFor)) {
            xFor = request.getHeader("HTTP_X_FORWARDED_FOR");
        }
        if (StringUtils.isBlank(xFor) || UNKNOWN.equalsIgnoreCase(xFor)) {
            xFor = request.getRemoteAddr();
        }
        return "0:0:0:0:0:0:0:1".equals(xFor) ? IP : xFor;
    }
    
    /**
     * 检查IP是否合法
     *
     * @param ip
     * @return
     */
    public static boolean isValid(String ip) {
        Matcher m = IP_PATTERN.matcher(ip);
        return m.matches();
    }
    
    /**
     * 获取ip信息
     */
    private static JSONObject getIpInfo(String ip) {
        JSONObject data = null;
        if (!ipIsInner(ip)) {
            try {
                String ipUrl = IP_URL.replace("{ip}", ip);
                HttpRequest request = HttpRequest.of(ipUrl).method(Method.GET);
                request.header("Content-type", "application/x-www-form-urlencoded");
                request.setReadTimeout(3000);
                @Cleanup HttpResponse response = request.execute();
                String body = response.body();
                JSONObject jsonObject = JSON.parseObject(body);
                data = JSON.parseObject(jsonObject.getJSONArray("data").get(0).toString());
            } catch (Exception e) {
                log.error("ip信息获取失败，请检查ip接口工具IPUtil。");
            }
        }
        
        return data;
    }
    
    /**
     * 获取ip所在的城市和宽带属于哪一家
     */
    public static String getIpCity(String ip) {
        if (LOCALHOST.equals(ip) || "0:0:0:0:0:0:0:1".equals(ip)) {
            ip = IP;
        }
        String region = Ip2RegionUtil.getIp2RegionStr(ip);
        if (StringUtils.isBlank(region)) {
            region = getIpCityByInternet(ip);
        }
        return region;
    }
    
    /**
     * 获取ip所在的城市和宽带属于哪一家
     */
    public static String getIpCityByInternet(String ip) {
        if (IP.equals(ip) || LOCALHOST.equals(ip)) {
            return "本地连接";
        }
        String ipInfo = null;
        if (ip != null) {
            JSONObject[] data = {null};
            Callable<JSONObject> task = () -> {
                data[0] = getIpInfo(ip);
                return data[0];
            };
            
            Future<JSONObject> future = ThreadPoolExecutorUtil.getExecutor().submit(task);
            try {
                //设置超时时间
                future.get(5, TimeUnit.SECONDS);
            } catch (InterruptedException e) {
                log.error("ip信息获取错误");
                Thread.currentThread().interrupt();
            } catch (ExecutionException e) {
                log.error("ip信息获取异常");
            } catch (TimeoutException e) {
                log.error("ip信息获取超时");
            }
            if (null == data[0]) {
                return "本地局域网";
            }
            ipInfo = data[0].getString("location");
            return ipInfo;
        }
        return ipInfo;
    }
    
    /**
     * 判断IP是否内网IP
     *
     * @param ip
     * @Title: ipIsInner
     * @return: boolean
     */
    public static boolean ipIsInner(String ip) {
        boolean isInnerIp = false;
        
        for (Pattern tmp : IP_FILTER_REGEX_LIST) {
            Matcher matcher = tmp.matcher(ip);
            if (matcher.find()) {
                isInnerIp = true;
                break;
            }
        }
        return isInnerIp;
    }
}
