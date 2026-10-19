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
package com.kingcmaioa.flowable.model.trigger;

import com.kingcmaioa.flowable.model.task.FlowModel;
import lombok.Data;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Data
public class ExtraData {
    
    //审批参数
    //主建id
    private String id;
    
    //小版本
    private String flowId;
    
    //实例id
    private String taskId;
    
    //触发节点
    private String nodeCode;
    
    //节点id
    private String nodeId;
    
    //分组id
    private String groupId;
    
    //代办id
    private String operatorId;
    
    //flowable的实例id
    private String instanceId;
    
    //记录id
    private String recordId;
    
    private FlowModel flowModel = new FlowModel();
    
    /**
     * flowable的部署id
     */
    private String deploymentId;
    
    /**
     * 当前执行节点
     */
    private String currentNodeId;
    
    //当前节点
    private String triggerKey;
    
    //是否异步
    private Integer isAsync;
    
    //判断触发节点是否存在同步
    private Boolean sync = false;
    
    //节点数据
    private Map<String, List<Map<String, Object>>> nodeDataMap = new HashMap<>();
    
    //暂停的流程
    private List<String> launchFlow = new ArrayList<>();
    
    private String triggerId;
    
    private Map<String, FlowModel> systemMap = new HashMap<>();
    
    private List<String> operatorIdList = new ArrayList<>();
    
    private List<String> subTaskIdList = new ArrayList<>();
}
