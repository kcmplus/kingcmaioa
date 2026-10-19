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

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 打印模板-实体类
 *
 * @author KINGCMAIOA开发平台组 YY
 * @version V3.2.0
 * @copyright 高玥贸易有限公司
 * @date 2024-09-30
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("base_print_version")
public class PrintVersionEntity extends SuperExtendEntity<String> {
    
    /**
     * 打印模板id
     */
    @TableField("F_TEMPLATE_ID")
    private String templateId;
    
    /**
     * 打印版本
     */
    @TableField("F_VERSION")
    private Integer version;
    
    /**
     * 状态(0.设计中,1.启用中,2.已归档)
     */
    @TableField("F_STATE")
    private Integer state;
    
    /**
     * 打印模板内容
     */
    @TableField("F_PRINT_TEMPLATE")
    private String printTemplate;
    
    /**
     * 转换配置
     */
    @TableField("F_CONVERT_CONFIG")
    private String convertConfig;
    
    /**
     * 全局配置
     */
    @TableField("F_GLOBAL_CONFIG")
    private String globalConfig;
    
    /**
     * 模板查询json
     */
    @TableField("f_query_list")
    private String queryList;
}
