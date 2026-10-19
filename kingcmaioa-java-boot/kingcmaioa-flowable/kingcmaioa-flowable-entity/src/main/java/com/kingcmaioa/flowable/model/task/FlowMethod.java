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
package com.kingcmaioa.flowable.model.task;

import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.flowable.entity.CirculateEntity;
import com.kingcmaioa.flowable.entity.LaunchUserEntity;
import com.kingcmaioa.flowable.entity.OperatorEntity;
import com.kingcmaioa.flowable.entity.TaskEntity;
import com.kingcmaioa.flowable.entity.TemplateNodeEntity;
import com.kingcmaioa.flowable.model.operator.AddSignModel;
import com.kingcmaioa.flowable.model.templatenode.FlowErrorModel;
import com.kingcmaioa.flowable.model.templatenode.TaskNodeModel;
import com.kingcmaioa.flowable.model.templatenode.nodejson.NodeModel;
import com.kingcmaioa.flowable.model.templatenode.nodejson.ProperCond;
import com.kingcmaioa.permission.entity.UserEntity;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author ：KINGCMAIOA开发平台组
 * @version: V3.1.0
 * @copyright 高玥贸易有限公司
 * @date ：2024/6/24 下午4:57
 */
@Data
@Accessors(chain = true)
public class FlowMethod {
    
    /**
     * 任务主键
     */
    private String taskId;
    
    /**
     * 抄送集合
     */
    private List<CirculateEntity> circulateList = new ArrayList<>();
    
    /**
     * 审批对象
     */
    private FlowModel flowModel;
    
    /**
     * 经办实体
     */
    private OperatorEntity operatorEntity;
    
    /**
     * 状态
     */
    private Integer state;
    
    /**
     * 节点
     */
    private NodeModel nodeModel;
    
    /**
     * flowable部署id
     */
    private String deploymentId;
    
    /**
     * 节点编码
     */
    private String nodeCode;
    
    /**
     * 节点对象
     */
    private List<TemplateNodeEntity> nodeEntityList;
    
    private List<String> nodeCodeList;
    
    private List<FlowErrorModel> errorList;
    
    /**
     * 表单数据
     */
    private Map<String, Object> formData = new HashMap<>();
    
    /**
     * 节点集合
     */
    private Map<String, NodeModel> nodes;
    
    /**
     * 任务
     */
    private TaskEntity taskEntity;
    
    /**
     * flowable主键
     */
    private String flowableTaskId;
    
    /**
     * 结果Map
     */
    private Map<String, Boolean> resMap = new HashMap<>();
    
    /**
     * 节点对象
     */
    private TemplateNodeEntity nodeEntity;
    
    /**
     * 是否保存表单数据
     */
    private Boolean isAssign = true;
    
    /**
     * 下一个节点
     */
    private List<NodeModel> nextNode = new ArrayList<>();
    
    /**
     * 记录操作类型，RecordEnum
     */
    private Integer type;
    
    /**
     * 流转操作人，如加签给谁
     */
    private String userId;
    
    /**
     * 审批用户
     */
    private List<String> userIds;
    
    /**
     * 异常规则
     */
    private Boolean errorRule = false;
    
    /**
     * 附加条件
     */
    private Boolean extraRule = false;
    
    /**
     * 默认审批通过
     */
    private Integer pass = 0;
    
    /**
     * 无法提交
     */
    private Integer notSubmit = 0;
    
    /**
     * 上一个节点审批人指定处理人
     */
    private Integer node = 0;
    
    /**
     * 数据传递的最后一个节点
     */
    private String resultNodeCode;
    
    /**
     * 出线集合
     */
    private List<String> outgoingFlows;
    
    /**
     * 条件
     */
    private List<ProperCond> conditions;
    
    /**
     * 条件匹配逻辑
     */
    private String matchLogic;
    
    /**
     * 打印对象
     */
    private List<TaskNodeModel> printNodeList;
    
    private String handId;
    
    /**
     * 未经过的节点
     */
    private List<String> tobePass;
    
    /**
     * 当前节点
     */
    private List<String> currentNodes;
    
    /**
     * 审批方式
     */
    private Integer handleStatus;
    
    /**
     * 加签审批方式
     */
    private AddSignModel addSignModel;
    
    /**
     * 当前用户
     */
    private UserEntity userEntity;
    
    /**
     * 创建人
     */
    private UserEntity createUser;
    
    /**
     * 委托人
     */
    private UserEntity delegate;
    
    /**
     * 用户信息
     */
    private UserInfo userInfo;
    
    /**
     * 候选人接口标识
     */
    private Boolean auditFlag = false;
    
    /**
     * 获取下一级节点，是否获取子流程节点
     */
    private Boolean nextSubFlow = false;
    
    /**
     * 子流程表单数据
     */
    private Map<String, Object> subFormData = new HashMap<>();
    
    /**
     * 是否撤销流程
     */
    private Boolean isRevoke = false;
    
    /**
     * 逐级用户
     */
    private LaunchUserEntity launchUser;
    
}
