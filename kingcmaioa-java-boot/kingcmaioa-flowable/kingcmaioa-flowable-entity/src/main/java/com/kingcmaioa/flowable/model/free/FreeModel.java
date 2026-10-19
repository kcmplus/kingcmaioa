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
package com.kingcmaioa.flowable.model.free;

import com.kingcmaioa.flowable.model.templatenode.nodejson.Assign;
import com.kingcmaioa.flowable.model.templatenode.nodejson.CounterSignConfig;
import com.kingcmaioa.flowable.model.templatenode.nodejson.TemplateJsonModel;
import lombok.Data;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

@Data
public class FreeModel implements Serializable {
    
    /**
     * 是否结束
     */
    private Boolean isEnd;
    
    /**
     * 节点id
     */
    private String nodeId;
    
    /**
     * 节点名称
     */
    private String nodeName;
    
    /**
     * 是否自有节点
     */
    private Boolean freeNode;
    
    /**
     * 自行结束
     */
    private Boolean oneSelfEndApproval;
    
    /**
     * 是否候选人
     */
    private Boolean isCandidates;
    
    /**
     * 允许自选抄送人
     */
    private Boolean isCustomCopy;
    
    /**
     * 启动自动同意
     */
    private Boolean hasAutoApprover;
    
    /**
     * 自由次数
     */
    private Integer approvalNumber;
    
    /**
     * 可见的连线集合
     */
    private List<String> connectList;
    
    /**
     * 用户
     */
    private List<String> approvers;
    
    /**
     * 审批类型（0：或签 1：会签  2：依次审批）
     */
    private Integer counterSign;
    
    /**
     * 审批方式
     */
    private Integer assigneeType;
    
    /**
     * 会签比例
     */
    private CounterSignConfig counterSignConfig;
    
    /**
     * 依次顺序
     */
    private List<String> approversSortList;
    
    /**
     * 数据传递
     */
    private List<Assign> assignList;
    
    /**
     * 分流规则
     */
    private String divideRule;
    
    /**
     * 外部接口参数
     */
    private Map<String, List<TemplateJsonModel>> outsideOptions;
    
    /**
     * 决策接口参数
     */
    private Map<String, List<TemplateJsonModel>> decisionOptions;
    
}
