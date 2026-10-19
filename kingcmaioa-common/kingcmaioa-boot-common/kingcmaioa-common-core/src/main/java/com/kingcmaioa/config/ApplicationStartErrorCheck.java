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

import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.SmartInitializingSingleton;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

import java.util.concurrent.atomic.AtomicBoolean;

/**
 * 程序启动线程初始化类
 */
@Slf4j
public class ApplicationStartErrorCheck implements SmartInitializingSingleton {
    
    private static final AtomicBoolean START_ERROR = new AtomicBoolean(false);
    
    private static final ThreadPoolTaskExecutor APPLICATION_INIT_THREAD_POOL = new ThreadPoolTaskExecutor();
    
    static {
        APPLICATION_INIT_THREAD_POOL.initialize();
    }
    
    public static void addTask(Runnable runnable) {
        APPLICATION_INIT_THREAD_POOL.execute(runnable);
    }
    
    public static void setStartError() {
        ApplicationStartErrorCheck.START_ERROR.set(true);
    }
    
    @SneakyThrows
    @Override
    public void afterSingletonsInstantiated() {
        long count = 0;
        long sleep = 100L;
        //最多等待程序启动5分钟
        long maxCount = 5 * 60000 / sleep;
        boolean isComplete = true;
        // 等待启动期间的Bean初始化完成， 不包含全部任务
        while (!APPLICATION_INIT_THREAD_POOL.getThreadPoolExecutor().getQueue().isEmpty()
                || APPLICATION_INIT_THREAD_POOL.getActiveCount() > 0) {
            if (log.isDebugEnabled()) {
                log.debug("等待初始化线程全部结束");
            }
            Thread.sleep(sleep);
            if (++count > maxCount || START_ERROR.get()) {
                isComplete = false;
                break;
            }
        }
        if (START_ERROR.get()) {
            APPLICATION_INIT_THREAD_POOL.shutdown();
            throw new IllegalStateException("Bean初始化发生错误, 请检查启动日志");
        }
        if (!isComplete) {
            log.error("容器初始化时间过长 请检查是否存在问题");
            System.exit(0);
        }
        // 不停止线程池, 后续还可能触发
        if (log.isDebugEnabled()) {
            log.debug("容器初始化结束");
        }
    }
}
