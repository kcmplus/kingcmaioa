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
package com.kingcmaioa.base.entity;

import lombok.Data;

import java.util.Date;

/**
 * 打印模板-流程经办记录
 *
 * @author KINGCMAIOA开发平台组 YY
 * @version V3.2.0
 * @copyright 高玥贸易有限公司
 * @date 2024-09-30
 */
@Data
public class OperatorRecordEntity {
    
    /**
     * 节点名称
     */
    private String nodeName;
    
    /**
     * 节点编码
     */
    private String nodeCode;
    
    /**
     * 节点id
     */
    private String nodeId;
    
    /**
     * 经办类型
     */
    private Integer handleType;
    
    /**
     * 经办人员
     */
    private String handleId;
    
    /**
     * 经办时间
     */
    private Date handleTimeOrigin;
    
    /**
     * 经办理由
     */
    private String handleOpinion;
    
    /**
     * 经办主键
     */
    private String operatorId;
    
    /**
     * 任务id
     */
    private String taskId;
    
    /**
     * 签名图片
     */
    private String signImg;
    
    /**
     * 状态，0.进行数据 1.加签数据 3.已办不显示数据 -1.作废
     */
    private Integer status;
    
    /**
     * 流转操作人
     */
    private String handleUserId;
    
    /**
     * 经办文件
     */
    private String fileList;
    
    /**
     * 经办人员
     */
    private String userName;
    
    /**
     * 执行动作
     */
    private Integer handleStatus;
    
    /**
     * 经办时间（时间戳）
     */
    private Long handleTime;
}

