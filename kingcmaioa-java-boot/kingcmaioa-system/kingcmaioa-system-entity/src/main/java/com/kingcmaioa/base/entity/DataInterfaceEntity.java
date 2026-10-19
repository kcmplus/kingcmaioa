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

import java.io.Serializable;

/**
 * 数据接口
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("base_data_interface")
public class DataInterfaceEntity extends SuperExtendEntity.SuperExtendDEEntity<String> implements Serializable {
    
    /**
     * 分类
     */
    @TableField("f_category")
    private String category;
    
    /**
     * 接口名称
     */
    @TableField("f_full_name")
    private String fullName;
    
    /**
     * 接口编码
     */
    @TableField("f_en_code")
    private String enCode;
    
    /**
     * 类型(1-sql，2-api)
     */
    @TableField("f_type")
    private Integer type;
    
    /**
     * 动作(1-增加，2-修改，3-查询，4-删除)
     */
    @TableField("f_action")
    private Integer action;
    
    /**
     * 分页(0-禁用，1-启用)
     */
    @TableField("f_has_page")
    private Integer hasPage;
    
    /**
     * 后置接口(0-否 1-是)
     */
    @TableField("f_is_postposition")
    private Integer isPostPosition;
    
    /**
     * 数据配置json
     */
    @TableField("f_data_config_json")
    private String dataConfigJson;
    
    /**
     * 数据统计json
     */
    @TableField("f_data_count_json")
    private String dataCountJson;
    
    /**
     * 数据回显json
     */
    @TableField("f_data_echo_json")
    private String dataEchoJson;
    
    /**
     * 异常验证json
     */
    @TableField("f_data_exception_json")
    private String dataExceptionJson;
    
    /**
     * 数据处理json
     */
    @TableField("f_data_js_json")
    private String dataJsJson;
    
    /**
     * 参数json
     */
    @TableField("f_parameter_json")
    private String parameterJson;
    
    /**
     * 字段JSON
     */
    @TableField("f_field_json")
    private String fieldJson;
    
}
