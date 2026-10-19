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
package com.kingcmaioa.flowable.model.time;

import com.kingcmaioa.flowable.model.task.FlowModel;
import com.kingcmaioa.flowable.model.templatenode.nodejson.NodeModel;
import lombok.Data;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * @author ：KINGCMAIOA开发平台组
 * @version: V3.1.0
 * @copyright 高玥贸易有限公司
 * @date ：2022/6/18 11:38
 */
@Data
public class FlowTimeModel {
    
    /**
     * 限时提醒
     */
    private Boolean on = false;
    
    /**
     * 主键
     */
    private String id;
    
    /**
     * 经办主键
     */
    private String operatorId;
    
    /**
     * 经办组主键
     */
    private List<String> operatorIdList = new ArrayList<>();
    
    /**
     * 实例主键
     */
    private String taskId;
    
    /**
     * 开始时间
     */
    private Date startDate = new Date();
    
    /**
     * 结束时间
     */
    private Date endDate = new Date();
    
    /**
     * 通知
     */
    private NodeModel childNode = new NodeModel();
    
    /**
     * 表单对象
     */
    private FlowModel flowModel = new FlowModel();
    
    /**
     * 是否超时
     */
    private Boolean overTime = false;
    
    /**
     * 时间间隔
     */
    private Integer during = 2;
    
    /**
     * 超时次数
     */
    private Integer num = 0;
    
    /**
     * 转审超时次数
     */
    private Integer transferNum = 0;
    
    /**
     * 暂停标识
     */
    private Boolean isPause = false;
    
}
