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
package com.xxl.job.executor.service.jobhandler;

import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import cn.hutool.json.JSONUtil;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import com.xxl.job.executor.core.config.XxlJobConfig;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * 默认数据接口处理器
 */
@Slf4j
@Component
public class ScheduleDefaultHandler {
    
    private XxlJobConfig xxlJobConfig;
    private final AtomicInteger currentIndex = new AtomicInteger(0);
    private final Map<String, Long> pausedUntil = new ConcurrentHashMap<>(); // URL -> resume timestamp (ms)
    private final Map<String, List<String>> defaultHeaders = new HashMap<>();
    
    private static final String RESULT_PREFIX = "远程执行结果: ";
    
    public ScheduleDefaultHandler(XxlJobConfig xxlJobConfig) {
        this.xxlJobConfig = xxlJobConfig;
        defaultHeaders.put("XXL-JOB-ACCESS-TOKEN", Collections.singletonList(xxlJobConfig.getAccessToken()));
    }
    
    // 超时配置
    // 1秒
    private static final int CONNECT_TIMEOUT_MS = 1000;
    // 2分钟
    private static final int READ_TIMEOUT_MS = 120_000;
    // 暂停1分钟
    private static final long PAUSE_DURATION_MS = 60_000;
    
    /**
     * 数据接口触发器
     */
    @XxlJob("defaultHandler")
    public void defaultHandler() {
        String param = XxlJobHelper.getJobParam();
        Map map = JSONUtil.toBean(param, Map.class);
        if(map.containsKey("userId")){
            String jobId = XxlJobHelper.getJobId();
            map.put("id", jobId);
            param = JSONUtil.toJsonStr(map);
            try{
                String result = sendPost(param);
                Map resultMap = JSONUtil.toBean(result, Map.class);
                if(!Objects.equals(200, resultMap.get("code"))){
                    XxlJobHelper.handleFail(RESULT_PREFIX + result);
                } else{
                    XxlJobHelper.handleSuccess(RESULT_PREFIX + result);
                }
            } catch (Exception e){
                XxlJobHelper.handleFail(RESULT_PREFIX + e.getMessage());
            }
            return;
        }
        XxlJobHelper.handleFail("任务配置错误, 未执行");
    }
    
    /**
     * 发送数据接口请求
     *
     * @param formData 表单数据，如 "key1=val1&key2=val2"
     * @return 响应体字符串
     * @throws Exception 当所有 URL 都不可用（全部暂停中）
     */
    public String sendPost(String formData) {
        int size = xxlJobConfig.getTriggerUrl().size();
        int attempts = 0;
        String currentUrl;
        
        while (attempts < size) {
            int index = currentIndex.getAndIncrement() % size;
            currentUrl = xxlJobConfig.getTriggerUrl().get(index);
            
            // 检查是否在暂停中
            Long resumeTime = pausedUntil.get(currentUrl);
            if (resumeTime != null && System.currentTimeMillis() < resumeTime) {
                attempts++;
                continue;
            }
            
            try {
                String response = doPost(currentUrl, formData);
                // 成功：移除暂停状态
                pausedUntil.remove(currentUrl);
                return response;
            } catch (Exception e) {
                log.error("远程任务调用失败: {}, {}", currentUrl, e.getMessage());
                if (isConnectionFailure(e)) {
                    // 服务器不可用, 暂停使用一分钟, 使用下一个URL
                    long now = System.currentTimeMillis();
                    pausedUntil.put(currentUrl, now + PAUSE_DURATION_MS);
                    XxlJobHelper.log("远程任务调用失败: {}, {}", currentUrl, e.getMessage());
                } else {
                    throw e;
                }
                attempts++;
            }
        }
        
        throw new IllegalStateException("未找到可用远程任务机器");
    }
    
    /**
     * 发起 POST 请求
     */
    private String doPost(String url, String formData) {
        try(HttpResponse response = HttpRequest.post(url)
                .setReadTimeout(READ_TIMEOUT_MS)
                .setConnectionTimeout(CONNECT_TIMEOUT_MS)
                .header(defaultHeaders)
                .body(formData)
                .execute()) {
            return response.body();
        }
    }
    
    /**
     * 判断异常是否属于连接失败类型
     */
    private boolean isConnectionFailure(Throwable e) {
        Throwable cause = e;
        while (cause != null) {
            Class<?> clazz = cause.getClass();
            String name = clazz.getName();
            if (name.endsWith("ConnectException") ||
                    name.endsWith("UnknownHostException") ||
                    name.endsWith("NoRouteToHostException") ||
                    name.endsWith("SSLHandshakeException") ||
                    name.endsWith("IOException")) {
                return true;
            }
            cause = cause.getCause();
        }
        return false;
    }
    
}
