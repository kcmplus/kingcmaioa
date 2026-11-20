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

import com.kingcmaioa.flowable.entity.OperatorEntity;
import com.kingcmaioa.flowable.entity.TaskEntity;
import com.kingcmaioa.flowable.entity.TriggerTaskEntity;
import com.kingcmaioa.flowable.model.task.FlowModel;
import com.kingcmaioa.flowable.model.templatenode.nodejson.NodeModel;
import com.kingcmaioa.flowable.model.util.FlowNature;
import com.kingcmaioa.flowable.model.util.SystemAuditModel;
import lombok.Data;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 类的描述
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/9/10 20:44
 */
@Data
public class ExecuteModel {
    
    private String id;
    
    private String flowId;
    
    private String taskId;
    
    private String nodeCode;
    
    private String nodeId;
    
    private String operatorId;
    
    private String groupId;
    
    private FlowModel flowModel = new FlowModel();
    
    private List<Map<String, Object>> dataList = new ArrayList<>();
    
    private String parentId = FlowNature.PARENT_ID;
    
    private Map<String, NodeModel> nodes = new HashMap<>();
    
    private String instanceId;
    
    private String recordId;
    
    private String deploymentId;
    
    private TaskEntity taskEntity = new TaskEntity();
    
    private TriggerTaskEntity triggerTask = new TriggerTaskEntity();
    
    private NodeModel nodeModel = new NodeModel();
    
    /**
     * 当前执行节点，用于获取最后的执行节点引擎id
     */
    private String currentNodeId;
    
    //当前节点
    private String triggerKey;
    
    //是否异步
    private Integer isAsync;
    
    //判断是否节点重试
    private Boolean nodeRetry = false;
    
    //判断触发节点是否存在同步
    private Boolean sync = false;
    
    //节点数据
    private Map<String, List<Map<String, Object>>> nodeDataMap = new HashMap<>();
    
    //审批用户
    private List<OperatorEntity> operatorList = new ArrayList<>();
    
    //自动审批
    private List<SystemAuditModel> systemList = new ArrayList<>();
    
    //子流程
    private List<TaskEntity> subTaskList = new ArrayList<>();
    
    //触发节点分组
    private Map<String, List<NodeModel>> groupMap = new HashMap<>();
    
    //-----------------------决策-----------------------------------
    //结果数据
    private Map<String, Object> resultData = new LinkedHashMap<>();
    
    //决策流数据
    private Map<String, Object> decisionData = new LinkedHashMap<>();
    
    //决策流使用的数据
    private List<String> list = new ArrayList<>();
    
    //决策类型
    private Integer decisionType = FlowNature.COVER;
    
}
