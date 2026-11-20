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
package cn.keking.utils;

import org.springframework.boot.autoconfigure.task.TaskExecutionAutoConfiguration;
import org.springframework.core.task.AsyncTaskExecutor;
import org.springframework.stereotype.Component;
import org.springframework.util.Assert;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Method;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

@Component
public class ThreadPoolExecutorUtil {
    
    private static final AsyncTaskExecutor EXECUTOR;
    
    static {
        EXECUTOR = SpringContext.getBean(TaskExecutionAutoConfiguration.APPLICATION_TASK_EXECUTOR_BEAN_NAME);
    }
    
    public static AsyncTaskExecutor getExecutor() {
        return ThreadPoolExecutorUtil.EXECUTOR;
    }
    
    public static ExecutorService getExecutorService() {
        ThreadFactory factory = getThreadFactory();
        return Executors.newCachedThreadPool(factory);
    }
    
    public static ThreadFactory getThreadFactory() {
        if (EXECUTOR instanceof ThreadFactory) {
            return (ThreadFactory) EXECUTOR;
        } else {
            Method newInvokeMathod = ReflectionUtils.findMethod(EXECUTOR.getClass(), "getThreadFactory");
            Assert.notNull(newInvokeMathod, "线程池初始化失败");
            return (ThreadFactory) ReflectionUtils.invokeMethod(newInvokeMathod, EXECUTOR);
        }
    }
    
}
