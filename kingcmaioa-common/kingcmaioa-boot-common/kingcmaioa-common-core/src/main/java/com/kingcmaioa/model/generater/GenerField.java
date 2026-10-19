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
package com.kingcmaioa.model.generater;

import com.alibaba.fastjson2.annotation.JSONField;
import com.kingcmaioa.model.visualjson.props.PropsModel;
import lombok.Data;

@Data
public class GenerField {
    
    /**
     * 扩展属性
     */
    private GenerConfig config;
    
    /**
     * 字段编码
     */
    @JSONField(name = "vModel")
    private String vModel;
    
    /**
     * 字段名称
     */
    private String label;
    
    /**
     * 字段id（主表是字段id，副表和子表会拼上表名） 副表kingcmaioa_表名_kingcmaioa_字段编码 子表子表编码（tableFieldxxx）-字段编码
     */
    private String id;
    
    /**
     * 时间格式
     */
    private String format;
    
    /**
     * 接口参数（参数列表json字符串）
     */
    private String templateJson;
    
    /**
     * 数据接口id
     */
    private String interfaceId;
    
    /**
     * 关联字段
     */
    private String relationField;
    
    /**
     * 展示字段
     */
    private String showField;
    
    /**
     * 存储字段（弹窗和关联表单）
     */
    private String propsValue;
    
    /**
     * 部分控件存储字段和展示字段配置存储位置
     */
    private PropsModel props;
    
    /**
     * 下拉选项静态数据存储
     */
    private String options;
    
    /**
     * 是否多选
     */
    private Boolean multiple;
    
    /**
     * 分隔符
     */
    private String separator;
    
    /**
     * 精度
     */
    private Integer precision;
    
    /**
     * 列表查询：1-四舍五入，2-截断舍入，3-向上取整，4-向下取整
     */
    private Integer roundType;
    
    /**
     * 开关值 开 展示字段
     */
    private String activeTxt;
    
    /**
     * 开关值 关 展示字段
     */
    private String inactiveTxt;
    
    /**
     * 功能id，关联表单字段
     */
    private String modelId;
    
    /**
     * 可选范围类型（自定义和全部）
     */
    private String selectType;
    
    /**
     * 层级（区域控件用）
     */
    private Integer level;
    
    /**
     * 评分-最大值
     */
    private Integer count;
    
    /**
     * 评分-允许半选
     */
    private Boolean allowhalf;
    
    /**
     * 文本最大长度
     */
    private String maxlength;
    
    /**
     * 数字最小值
     */
    private Integer min;
    
    /**
     * 数字最大值
     */
    private Integer max;
    
    /**
     * 展示 存储数据  0-不存储，1-存储
     */
    private Integer isStorage;
    
    //数据过滤的字段
    
    /**
     * 符号（数据过滤的判断符号）
     */
    private String symbol;
    
    /**
     * 字段值（数据过滤判断值）
     */
    private String fieldValue;
    
    /**
     * 值字段类型（数据过滤判断值类型）
     */
    private Integer fieldValueType;
    
    /**
     * 查询方式 1.eq 2.like 3.between
     */
    private Integer searchType;
    
    /**
     * 查询字段是否可多选
     */
    private Boolean searchMultiple;
    
    /**
     * 是否选中数据及子信息(只针对视图)值boolean修改成string：1-选中值 2-选中值及子数据 3-选中值及子孙数据
     */
    private Boolean isIncludeSubordinate;
}
