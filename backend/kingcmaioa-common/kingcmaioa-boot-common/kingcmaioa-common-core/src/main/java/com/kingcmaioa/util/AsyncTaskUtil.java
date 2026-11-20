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

import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import java.util.function.Function;

/**
 * 异步线程工具类
 *
 * @author KINGCMAIOA开发平台组
 * @version v7.0.0
 * @copyright 高玥贸易有限公司
 * @date 2026/6/1 15:06:33
 */
@Slf4j
public class AsyncTaskUtil {
    
    // 进程超时时间限制：默认60s
    public static final long DEFAULT_PROCESS_TIME = 60;
    
    AsyncTaskUtil() {
    }
    
    /**
     * 多任务线程(执行不同方法)
     *
     * @param tasks 任务列表
     */
    public static void executeAsync(Runnable... tasks) {
        CountDownLatch latch = new CountDownLatch(tasks.length);
        for (Runnable item : tasks) {
            ThreadPoolExecutorUtil.getExecutor().execute(() -> {
                try {
                    item.run();
                } catch (Exception e) {
                    log.error("线程执行错误：{}", e.getMessage(), e);
                } finally {
                    //每执行一次数值减少一
                    latch.countDown();
                }
            });
        }
        await(latch);
    }
    
    /**
     * 多任务线程(执行同方法)
     *
     * @param params 参数列表
     * @param task   任务列表
     */
    public static <T> void executeBatch(List<T> params, Consumer<T> task) {
        if (params == null || params.isEmpty()) {
            return;
        }
        
        CountDownLatch latch = new CountDownLatch(params.size());
        
        for (T param : params) {
            ThreadPoolExecutorUtil.getExecutor().execute(() -> {
                try {
                    task.accept(param);
                } catch (Exception e) {
                    log.error("批量任务执行错误，参数：{}，错误：{}", param, e.getMessage(), e);
                } finally {
                    latch.countDown();
                }
            });
        }
        
        await(latch);
    }
    
    /**
     * 多任务线程(执行同方法，并且返回数据)
     *
     * @param params 参数列表
     * @param task   任务列表
     */
    public static <T, R> List<R> executeBatch(List<T> params, Function<T, R> task) {
        if (params == null || params.isEmpty()) {
            return Collections.emptyList();
        }
        
        CountDownLatch latch = new CountDownLatch(params.size());
        List<R> results = new ArrayList<>(Collections.nCopies(params.size(), null));
        
        for (int i = 0; i < params.size(); i++) {
            final int index = i;
            final T param = params.get(index);
            
            ThreadPoolExecutorUtil.getExecutor().execute(() -> {
                try {
                    R result = task.apply(param);
                    results.set(index, result);
                } catch (Exception e) {
                    log.error("批量任务执行错误，参数：{}，错误：{}", param, e.getMessage(), e);
                } finally {
                    latch.countDown();
                }
            });
        }
        
        await(latch);
        
        return results;
    }
    
    // 等待线程结束
    private static void await(CountDownLatch latch) {
        try {
            // 等待计数器归零;设置超时时间，如果超过则不再等待。
            boolean completed = latch.await(DEFAULT_PROCESS_TIME, TimeUnit.SECONDS);
            if (completed) {
                log.info("所有任务执行完成");
            } else {
                log.warn("任务执行超时（{}秒），部分任务未完成", DEFAULT_PROCESS_TIME);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log.error("线程计数错误：{}", e.getMessage(), e);
        }
    }
}
