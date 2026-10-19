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

import com.kingcmaioa.flowable.enums.NodeEnum;
import com.kingcmaioa.flowable.model.task.FlowModel;
import lombok.Data;

import java.util.HashMap;
import java.util.Map;

/**
 * 类的描述
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/8/21 15:34
 */
@Data
public class EventModel {
    
    //节点事件
    private Integer status;
    
    private FlowModel flowModel;
    
    private String type = NodeEnum.APPROVER.getType();
    
    //外部事件
    private String id;
    
    private String upNode;
    
    private String taskId;
    
    private String nodeId;
    
    private String nodeName;
    
    private String nodeCode;
    
    private String interfaceId;
    
    private Map<String, String> parameterData = new HashMap<>();
    
    private Map<String, Map<String, Object>> allData = new HashMap<>();
}
