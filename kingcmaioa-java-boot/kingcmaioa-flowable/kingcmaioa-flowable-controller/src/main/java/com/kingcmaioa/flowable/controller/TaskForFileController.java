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
package com.kingcmaioa.flowable.controller;

import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.flowable.model.task.FlowModel;
import com.kingcmaioa.flowable.model.task.TaskTo;
import com.kingcmaioa.flowable.service.TaskService;
import com.kingcmaioa.flowable.util.OperatorUtil;
import com.kingcmaioa.workflow.service.TaskApi;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/**
 * 类的描述
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/5/28 14:32
 */
@Component
@RequiredArgsConstructor
public class TaskForFileController implements TaskApi {
    
    private final TaskService taskService;
    
    private final OperatorUtil operatorUtil;
    
    @Override
    public ActionResult<Object> launchFlow(FlowModel flowModel) {
        try {
            operatorUtil.launchFlow(flowModel);
            return ActionResult.success(MsgCode.SU006.get());
        } catch (Exception e) {
            e.getStackTrace();
            return ActionResult.fail(e.getMessage());
        }
    }
    
    @Override
    public TaskTo getFlowTodoCount(TaskTo taskTo) {
        return taskService.getFlowTodoCount(taskTo);
    }
    
}
