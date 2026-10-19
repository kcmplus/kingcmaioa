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
package com.kingcmaioa.model.visualjson;

import lombok.Data;

/**
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/16 8:49
 */
@Data
public class FormDataModel {
    
    /**
     * 模块
     */
    private String areasName;
    
    /**
     * 功能名称
     */
    private String className;
    
    /**
     * 后端目录
     */
    private String serviceDirectory;
    
    /**
     * 所属模块
     */
    private String module;
    
    /**
     * 子表名称集合
     */
    private String subClassName;
    
    private String formRef;
    
    private String formModel;
    
    private String size;
    
    private String labelPosition;
    
    private Integer labelWidth;
    
    private String formRules;
    
    private String drawerWidth;
    
    private Integer gutter;
    
    private Boolean disabled;
    
    private String span;
    
    private Boolean formBtns;
    
    private Integer idGlobal;
    
    private String fields;
    
    private String popupType;
    
    private String fullScreenWidth;
    
    private String formStyle;
    
    private String generalWidth;
    
    private Boolean hasCancelBtn;
    
    private String cancelButtonText;
    
    private String cancelButtonTextI18nCode;
    
    private Boolean hasConfirmBtn;
    
    private String confirmButtonText;
    
    private String confirmButtonTextI18nCode;
    
    private Boolean hasPrintBtn;
    
    private String printButtonText;
    
    private String printButtonTextI18nCode;
    
    private Boolean hasConfirmAndAddBtn;
    
    private String confirmAndAddText;
    
    private String labelSuffix;
    
    private String[] printId;
    
    private FieLdsModel children;
    
    //主键策略 默认 雪花
    private Integer primaryKeyPolicy = 1;
    
    //并发锁
    private Boolean concurrencyLock = false;
    
    // 过滤规则
    private String ruleList;
    
    // 过滤规则app
    private String ruleListApp;
    
    //逻辑删除
    private Boolean logicalDelete = false;
    
    //数据日志
    private boolean dataLog;
    
    //业务主键属性
    private boolean useBusinessKey;
    
    private String[] businessKeyList;
    
    private String businessKeyTip;
    
    //自定义表名
    private String tableName;
    
    public void setPrimaryKeyPolicy(Integer primaryKeyPolicy) {
        if (primaryKeyPolicy == null) {
            this.primaryKeyPolicy = 1;
        } else {
            this.primaryKeyPolicy = primaryKeyPolicy;
        }
    }
}
