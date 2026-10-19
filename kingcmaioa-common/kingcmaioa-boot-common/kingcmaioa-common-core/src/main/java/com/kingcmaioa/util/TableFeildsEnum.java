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
package com.kingcmaioa.util;

import com.kingcmaioa.constant.TableFieldsNameConst;
import com.kingcmaioa.util.dbcolum.ColumnType;
import lombok.Getter;

/**
 * 流程设计
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.4.2
 * @copyright 高玥贸易有限公司
 * @date 2023/1/13 15:50:25
 */
@Getter
public enum TableFeildsEnum {
    FID(TableFieldsNameConst.F_ID, "主键", "50", ColumnType.MYSQL_VARCHAR, true, "NOT NULL", false),
    TENANTID(TableFieldsNameConst.F_TENANT_ID, "租户id", "50", ColumnType.MYSQL_VARCHAR, true, "NOT NULL", false),
    VERSION(TableFieldsNameConst.F_VERSION, "乐观锁", "20", "int", false, "NULL", false),
    FLOWTASKID(TableFieldsNameConst.F_FLOW_TASK_ID, "流程任务主键", "50", ColumnType.MYSQL_VARCHAR, false, "NULL",
            false),
    FLOWID(TableFieldsNameConst.F_FLOW_ID, "流程id", "50", ColumnType.MYSQL_VARCHAR, false, "NULL", false),
    DELETEMARK(TableFieldsNameConst.F_DELETE_MARK, "删除标志", "20", "int", false, "NULL", false),
    DELETETIME(TableFieldsNameConst.F_DELETE_TIME, "删除时间", "0", "datetime", false, "NULL", false),
    DELETEUSERID(TableFieldsNameConst.F_DELETE_USER_ID, "删除用户", "50", ColumnType.MYSQL_VARCHAR, false, "NULL",
            false),
    FOREIGN(TableFieldsNameConst.F_FOREIGN_ID, "外键", "50", ColumnType.MYSQL_VARCHAR, false, "NULL", false),
    FLOWSTATE(TableFieldsNameConst.F_FLOW_STATE, "流程任务状态", "9", "int", false, "NULL", false);
    
    /**
     * 字段名
     */
    private final String field;
    
    /**
     * 注释
     */
    private final String comment;
    
    /**
     * 数据长度 (n,m) 或 (n)
     */
    private final String length;
    
    /**
     * 数据类型
     */
    private final String dataType;
    
    /**
     * 是否主键
     */
    private final Boolean primaryKey;
    
    /**
     * 是否非空 （允空非空及0与1较容易混淆，故使用标识传作参数）
     */
    private final String nullSign;
    
    /**
     * 是否自增
     */
    private final Boolean autoIncrement;
    
    TableFeildsEnum(String field, String comment, String length, String dataType, Boolean primaryKey, String nullSign,
            Boolean autoIncrement) {
        this.field = field;
        this.comment = comment;
        this.length = length;
        this.dataType = dataType;
        this.primaryKey = primaryKey;
        this.nullSign = nullSign;
        this.autoIncrement = autoIncrement;
    }
    
}

