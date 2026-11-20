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
package com.kingcmaioa.flowable.model.message;

import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.flowable.entity.CirculateEntity;
import com.kingcmaioa.flowable.entity.OperatorEntity;
import com.kingcmaioa.flowable.entity.TaskEntity;
import com.kingcmaioa.flowable.entity.TemplateNodeEntity;
import com.kingcmaioa.flowable.enums.OpTypeEnum;
import com.kingcmaioa.flowable.model.templatenode.nodejson.MsgConfig;
import com.kingcmaioa.permission.entity.UserEntity;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author ：KINGCMAIOA开发平台组
 * @version: V3.1.0
 * @copyright 高玥贸易有限公司
 * @date ：2024/4/25 下午1:49
 */
@Data
@Accessors(chain = true)
@NoArgsConstructor
public class FlowMsgModel {
    
    private TaskEntity taskEntity = new TaskEntity();
    
    private UserInfo userInfo = new UserInfo();
    
    private String nodeCode;
    
    private List<TemplateNodeEntity> nodeList = new ArrayList<>();
    
    private List<OperatorEntity> operatorList = new ArrayList<>();
    
    private List<CirculateEntity> circulateList = new ArrayList<>();
    
    private Map<String, Map<String, Object>> formData = new HashMap<>();
    
    /**
     * 代办 (通知代办)
     */
    private Boolean wait = true;
    
    /**
     * 同意
     */
    private Boolean approve = false;
    
    /**
     * 退回
     */
    private Boolean back = false;
    
    /**
     * 抄送人
     */
    private Boolean copy = false;
    
    /**
     * 结束 (通知发起人)
     */
    private Boolean end = false;
    
    /**
     * 子流程通知
     */
    private Boolean launch = false;
    
    /**
     * 超时
     */
    private Boolean overtime = false;
    
    /**
     * 提醒
     */
    private Boolean notice = false;
    
    /**
     * 评论
     */
    private Boolean comment = false;
    
    /**
     * 拒绝
     */
    private Boolean reject = false;
    
    /**
     * 转审
     */
    private Boolean transfer = false;
    
    /**
     * 指派
     */
    private Boolean assign = false;
    
    /**
     * 催办
     */
    private Boolean press = false;
    
    /**
     * 协办
     */
    private Boolean assist = false;
    
    /**
     * 撤销
     */
    private Boolean revoke = false;
    
    /**
     * 签收
     */
    private Boolean sign = false;
    
    /**
     * 消息类型
     */
    private MsgConfig msgConfig = new MsgConfig();
    
    /**
     * 审批类型
     */
    private String opType = OpTypeEnum.LAUNCH_CREATE.getType();
    
    /**
     * 节点数据
     */
    private Map<String, Object> data = new HashMap<>();
    
    /**
     * 审批人
     */
    private List<String> userList = new ArrayList<>();
    
    /**
     *
     */
    private Map<String, String> contMsg = new HashMap<>();
    
    /**
     * 创建人
     */
    private UserEntity createUser;
    
    /**
     * 委托人
     */
    private UserEntity delegate;
}
