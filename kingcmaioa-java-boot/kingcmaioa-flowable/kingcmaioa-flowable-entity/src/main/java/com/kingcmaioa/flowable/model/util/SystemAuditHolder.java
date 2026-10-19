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

import com.kingcmaioa.flowable.model.task.FlowModel;
import com.kingcmaioa.util.JsonUtil;

import java.util.ArrayList;
import java.util.List;

/**
 * 类的描述
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/10/8 18:05
 */
public class SystemAuditHolder {
    
    private static final ThreadLocal<List<SystemAuditModel>> MODEL_LIST = new ThreadLocal<>();
    
    private SystemAuditHolder() {
    }
    
    public static void add(SystemAuditModel model) {
        if (null != model) {
            List<SystemAuditModel> list = MODEL_LIST.get() != null ? MODEL_LIST.get() : new ArrayList<>();
            SystemAuditModel auditModel = new SystemAuditModel();
            auditModel.setOperator(model.getOperator());
            FlowModel flowModel = JsonUtil.getJsonToBean(model.getFlowModel(), FlowModel.class);
            flowModel.setBranchList(new ArrayList<>());
            flowModel.setFreeFlowConfig(null);
            flowModel.setCopyIds(null);
            auditModel.setFlowModel(flowModel);
            list.add(auditModel);
            MODEL_LIST.set(list);
        }
    }
    
    public static List<SystemAuditModel> getAll() {
        return MODEL_LIST.get() != null ? MODEL_LIST.get() : new ArrayList<>();
    }
    
    public static void clear() {
        MODEL_LIST.remove();
    }
}
