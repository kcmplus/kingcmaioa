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
package com.kingcmaioa.flowable.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.kingcmaioa.base.entity.SuperExtendEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.Date;

/**
 * 经办记录
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/4/23 9:13
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("workflow_record")
public class RecordEntity extends SuperExtendEntity<String> implements Serializable {
    
    /**
     * 节点名称
     */
    @TableField("f_node_name")
    private String nodeName;
    
    /**
     * 节点编码
     */
    @TableField("f_node_code")
    private String nodeCode;
    
    /**
     * 节点id
     */
    @TableField("f_node_id")
    private String nodeId;
    
    /**
     * 经办类型
     */
    @TableField("f_handle_type")
    private Integer handleType;
    
    /**
     * 经办人员
     */
    @TableField("f_handle_id")
    private String handleId;
    
    /**
     * 经办时间
     */
    @TableField("f_handle_time")
    private Date handleTime;
    
    /**
     * 经办理由
     */
    @TableField("f_handle_opinion")
    private String handleOpinion;
    
    /**
     * 经办主键
     */
    @TableField("f_operator_id")
    private String operatorId;
    
    /**
     * 任务id
     */
    @TableField("f_task_id")
    private String taskId;
    
    /**
     * 签名图片
     */
    @TableField("f_sign_img")
    private String signImg;
    
    /**
     * 状态，0.进行数据 -1.作废
     */
    @TableField("f_status")
    private Integer status;
    
    /**
     * 流转操作人
     */
    @TableField("f_handle_user_id")
    private String handleUserId;
    
    /**
     * 经办文件
     */
    @TableField("f_file_list")
    private String fileList;
    
    /**
     * 拓展字段
     */
    @TableField("f_expand_field")
    private String expandField;
}
