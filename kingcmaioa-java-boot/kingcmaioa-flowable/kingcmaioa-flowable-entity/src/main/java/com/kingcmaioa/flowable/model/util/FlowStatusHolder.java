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
package com.kingcmaioa.flowable.model.util;

import cn.hutool.core.collection.CollUtil;
import com.kingcmaioa.util.StringUtil;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FlowStatusHolder {
    
    private static final ThreadLocal<List<String>> TASK_LIST = new ThreadLocal<>();
    
    private static final ThreadLocal<Map<String, String>> DELETE_TASK_LIST = new ThreadLocal<>();
    
    private FlowStatusHolder() {
    }
    
    public static void addTaskIdList(List<String> taskIdList) {
        if (CollUtil.isNotEmpty(taskIdList)) {
            List<String> taskList = getTaskList();
            taskList.addAll(taskIdList);
            TASK_LIST.set(taskList);
        }
    }
    
    public static List<String> getTaskList() {
        return TASK_LIST.get() != null ? TASK_LIST.get() : new ArrayList<>();
    }
    
    public static void addDelTaskIdList(String taskId, String flowId) {
        if (StringUtil.isNotEmpty(taskId) && StringUtil.isNotEmpty(flowId)) {
            Map<String, String> delTaskMap = getDelTaskMap();
            delTaskMap.put(taskId, flowId);
            DELETE_TASK_LIST.set(delTaskMap);
        }
    }
    
    public static Map<String, String> getDelTaskMap() {
        return DELETE_TASK_LIST.get() != null ? DELETE_TASK_LIST.get() : new HashMap<>();
    }
    
    public static void clear() {
        TASK_LIST.remove();
        DELETE_TASK_LIST.remove();
    }
    
}
