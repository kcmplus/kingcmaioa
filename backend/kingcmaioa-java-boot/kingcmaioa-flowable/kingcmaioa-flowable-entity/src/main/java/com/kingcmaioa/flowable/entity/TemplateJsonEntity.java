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

/**
 * 流程引擎
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.4.2
 * @copyright 高玥贸易有限公司
 * @date 2024年7月11日 上午9:18
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("workflow_version")
public class TemplateJsonEntity extends SuperExtendEntity<String> implements Serializable {
    
    /**
     * 流程模板id
     */
    @TableField("F_TEMPLATE_ID")
    private String templateId;
    
    /**
     * 流程版本
     */
    @TableField("F_VERSION")
    private String version;
    
    /**
     * 状态(0.设计,1.启用,2.历史)
     */
    @TableField("F_STATUS")
    private Integer state;
    
    /**
     * 流程模板
     */
    @TableField("F_XML")
    private String flowXml;
    
    /**
     * flowable部署ID
     */
    @TableField("f_flowable_id")
    private String flowableId;
    
    /**
     * activiti部署ID
     */
    @TableField("f_activiti_id")
    private String activitiId;
    
    /**
     * camunda部署ID
     */
    @TableField("f_camunda_id")
    private String camundaId;
    
    /**
     * 消息配置id
     */
    @TableField("f_send_config_ids")
    private String sendConfigIds;
    
}
