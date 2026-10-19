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

import com.fasterxml.jackson.annotation.JsonInclude;
import com.kingcmaioa.base.model.module.ModuleModel;
import lombok.Data;

import java.util.List;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class TaskTo {
    
    //接收前端数据
    private List<String> flowToSignType;
    
    private List<String> flowTodoType;
    
    private List<String> flowDoingType;
    
    private List<String> flowDoneType;
    
    private List<String> flowCirculateType;
    
    //我的待签
    private Long flowToSign = 0L;
    
    //我的待办
    private Long flowTodo = 0L;
    
    //我的在办
    private Long flowDoing = 0L;
    
    //我的已办
    private Long flowDone = 0L;
    
    //抄送我的
    private Long flowCirculate = 0L;
    
    //我发起的
    private Long flowLaunch = 0L;
    
    private Boolean isToSign = false;
    
    private Boolean isTodo = false;
    
    private Boolean isDoing = false;
    
    private Boolean isDone = false;
    
    private Boolean isCirculate = false;
    
    private Boolean isLaunch = false;
    
    private List<ModuleModel> moduleList;
}
