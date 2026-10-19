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
package com.kingcmaioa.flowable.model.templatenode;

import lombok.Data;

import java.io.Serializable;

/**
 * 类的描述
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/5/16 16:56
 */
@Data
public class ButtonModel implements Serializable {
    
    /**
     * 通过按钮开关
     */
    private Boolean hasAuditBtn = false;
    
    /**
     * 拒绝按钮开关
     */
    private Boolean hasRejectBtn = false;
    
    /**
     * 退回按钮开关
     */
    private Boolean hasBackBtn = false;
    
    /**
     * 加签按钮开关
     */
    private Boolean hasFreeApproverBtn = false;
    
    /**
     * 减签按钮开关
     */
    private Boolean hasReduceApproverBtn = false;
    
    /**
     * 转审按钮开关
     */
    private Boolean hasTransferBtn = false;
    
    /**
     * 协办按钮开关
     */
    private Boolean hasAssistBtn = false;
    
    /**
     * 审批暂存按钮开关
     */
    private Boolean hasSaveAuditBtn = false;
    
    /**
     * 暂存
     */
    private Boolean hasSaveBtn = false;
    
    /**
     * 提交按钮开关
     */
    private Boolean hasSubmitBtn = false;
    
    /**
     * 发起撤回按钮开关
     */
    private Boolean hasRecallLaunchBtn = false;
    
    /**
     * 催办按钮开关
     */
    private Boolean hasPressBtn = false;
    
    /**
     * 撤销按钮开关
     */
    private Boolean hasRevokeBtn = false;
    
    /**
     * 审批撤回按钮开关
     */
    private Boolean hasRecallAuditBtn = false;
    
    /**
     * 签收按钮开关
     */
    private Boolean hasSignBtn = false;
    
    /**
     * 办理按钮开关
     */
    private Boolean hasTransactBtn = false;
    
    /**
     * 退签按钮开关
     */
    private Boolean hasReduceSignBtn = false;
    
    /**
     * 终止按钮开关
     */
    private Boolean hasCancelBtn = false;
    
    /**
     * 协办保存
     */
    private Boolean hasAssistSaveBtn = false;
    
    /**
     * 指派
     */
    private Boolean hasAssignBtn = false;
    
    /**
     * 复活
     */
    private Boolean hasActivateBtn = false;
    
    /**
     * 暂停
     */
    private Boolean hasPauseBtn = false;
    
    /**
     * 恢复
     */
    private Boolean hasRebootBtn = false;
    
    /**
     * 打印
     */
    private Boolean hasPrintBtn = false;
    
    /**
     * 归档按钮
     */
    private Boolean hasFileBtn = false;
    
    /**
     * 查看发起表单
     */
    private Boolean hasViewStartFormBtn = false;
    
    /**
     * 委托发起按钮
     */
    private Boolean hasDelegateSubmitBtn = false;
    
    /**
     * 代理标识
     */
    private Boolean proxyMark = false;
}
