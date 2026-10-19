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
package com.kingcmaioa.onlinedev.model.online;

import com.alibaba.fastjson2.annotation.JSONField;
import com.kingcmaioa.model.visualjson.TemplateJsonModel;
import com.kingcmaioa.model.visualjson.config.ConfigModel;
import com.kingcmaioa.model.visualjson.props.PropsModel;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/**
 * @author KINGCMAIOA开发平台组
 * @version V3.2.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024/8/9
 */
@Data
public class VisualColumnSearchVO {
    
    /**
     * 查询字段全key：如tableField113-datePickerField117
     */
    private String id;
    
    /**
     * 查询字段全名：如设计子表-子表年月日
     */
    private String fullName;
    
    /**
     * 查询条件类型 1.等于 2.模糊 3.范围
     */
    private String searchType;
    
    @JSONField(name = "vModel", alternateNames = {"__vModel__"})
    private String vModel;
    
    /**
     * 查询值
     */
    private Object value;
    
    /**
     * 是否多选
     */
    private Boolean multiple;
    
    private Boolean searchMultiple;
    
    @JSONField(name = "config", alternateNames = {"__config__"})
    private ConfigModel config;
    
    /**
     * 省市区
     */
    private Integer level;
    
    /**
     * 时间类型格式
     */
    private String format;
    
    private String type;
    
    /**
     * 数据库字段
     */
    private String field;
    
    private String table;
    
    private PropsModel props;
    
    private SlotModel slot;
    
    private String options;
    
    private List<TemplateJsonModel> templateJson = new ArrayList<>();
    
    private String interfaceId;
    
    private String selectType;
    
    private String ableDepIds;
    
    private String ableIds;
    
    private String ablePosIds;
    
    private String ableUserIds;
    
    private String ableRoleIds;
    
    private String ableGroupIds;
    
    /**
     * 列表字段是否关键词
     */
    private Boolean isKeyword = false;
    
    /**
     * 是否选中数据及子信息(只针对视图)
     */
    private Boolean isIncludeSubordinate = false;
}
