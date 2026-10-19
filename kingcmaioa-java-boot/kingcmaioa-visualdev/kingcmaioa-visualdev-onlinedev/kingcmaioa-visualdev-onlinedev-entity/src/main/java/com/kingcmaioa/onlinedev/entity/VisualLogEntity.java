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
package com.kingcmaioa.onlinedev.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.kingcmaioa.base.entity.SuperEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 在线开发-数据日志实体类
 *
 * @author KINGCMAIOA开发平台组
 * @version v5.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/8/27 15:50:10
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("base_visual_log")
public class VisualLogEntity extends SuperEntity<String> {
    
    /**
     * 模板id
     */
    @TableField("F_MODEL_ID")
    private String modelId;
    
    /**
     * 日志类型：0-新建，1-编辑
     */
    @TableField("F_TYPE")
    private Integer type;
    
    /**
     * 数据id
     */
    @TableField("F_DATA_ID")
    private String dataId;
    
    /**
     * 日志内容
     */
    @TableField("F_DATA_LOG")
    private String dataLog;
}
