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
 * 数据集管理
 *
 * @author KINGCMAIOA开发平台组
 * @version v5.0.0
 * @copyright 高玥贸易有限公司
 * @date 2024/5/6 18:21:15
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("base_data_set")
public class DataSetEntity extends SuperExtendEntity.SuperExtendDEEntity<String> {
    
    /**
     * 类型：1-sql语句，2-api，3-静态数据
     */
    @TableField("F_TYPE")
    private Integer type;
    
    /**
     * 编码
     */
    @TableField("F_EN_CODE")
    private String enCode;
    
    /**
     * 数据集名称
     */
    @TableField("F_FULL_NAME")
    private String fullName;
    
    /**
     * 分类
     */
    @TableField("F_CATEGORY")
    private String category;
    
    /**
     * 动作(1-增加，2-修改，3-查询，4-删除)
     */
    @TableField("f_action")
    private Integer action;
    
    /**
     * 输出类型（1-列表，2-键值对）
     */
    @TableField("f_return_type")
    private Integer returnType;
    
    /**
     * 分页字段
     */
    @TableField("F_HAS_PAGE")
    private Integer hasPage;
    
    /**
     * 变量输出（服务出参：0-否，1-是）
     */
    @TableField("f_variate_out")
    private Integer variateOut;
    
    /**
     * 数据sql语句
     */
    @TableField("F_DATA_CONFIG_JSON")
    private String dataConfigJson;
    
    /**
     * 参数json
     */
    @TableField("F_PARAMETER_JSON")
    private String parameterJson;
    
    /**
     * 字段json
     */
    @TableField("F_FIELD_JSON")
    private String fieldJson;
    
    /**
     * 数据回显json
     */
    @TableField("F_DATA_ECHO_JSON")
    private String dataEchoJson;
    
    /**
     * 异常验证json
     */
    @TableField("F_DATA_EXCEPTION_JSON")
    private String dataExceptionJson;
    
    /**
     * 数据处理json
     */
    @TableField("F_DATA_JS_JSON")
    private String dataJsJson;
    
}
