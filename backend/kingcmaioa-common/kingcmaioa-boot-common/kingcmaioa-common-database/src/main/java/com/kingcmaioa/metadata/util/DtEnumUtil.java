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
package com.kingcmaioa.metadata.util;

import com.kingcmaioa.database.datatype.db.interfaces.DtLimitBase;
import com.kingcmaioa.database.datatype.limit.DateTimeLimit;
import com.kingcmaioa.database.datatype.limit.DecimalLimit;
import com.kingcmaioa.database.datatype.limit.FloatLimit;
import com.kingcmaioa.database.datatype.limit.IntegerLimit;
import com.kingcmaioa.database.datatype.limit.NumberLimit;
import com.kingcmaioa.database.datatype.limit.StringLimit;
import com.kingcmaioa.database.source.DbBase;
import com.kingcmaioa.metadata.model.CustomerDtInterface;
import com.kingcmaioa.metadata.model.MyDtInterface;

import java.util.Map;

/**
 * 数据类型 转换成java类
 *
 * @author KINGCMAIOA开发平台组
 * @version v7.0.0
 * @copyright 高玥贸易有限公司
 * @date 2026/4/24 10:12:33
 */
public class DtEnumUtil {
    
    public static final String INT = "int";
    
    public static final String FLOAT = "float";
    
    public static final String DECIMAL = "decimal";
    
    public static final String DATETIME = "datetime";
    
    public static final String VARCHAR = "varchar";
    
    public static final String TEXT = "text";
    
    public static final String BIGINT = "bigint";
    
    DtEnumUtil() {
    }
    
    /**
     * 获取字段规范
     *
     * @param dbCode       数据库编码
     * @param kingcmaioaDataType kingcmaioa基准类型
     * @return
     */
    public static MyDtInterface getDtLimitBase(String kingcmaioaDataType, String dbCode) {
        DtLimitBase dtLimitBase;
        DbBase dbBase = DynamicMappingUtil.getDbBase(dbCode);
        // 1-根据kingcmaioa基准类型转换对象
        if (dbBase != null) {
            Map<String, CustomerDtInterface> baseCurrent = dbBase.getBaseCurrent();
            CustomerDtInterface dt = baseCurrent.get(kingcmaioaDataType);
            // 2-根据数据库类型转换对象
            if (dt == null) {
                //当基准类型取不到就取数据库类型
                Map<String, CustomerDtInterface> currentBase = dbBase.getCurrentBase();
                CustomerDtInterface newDt = currentBase.get(kingcmaioaDataType);
                if (newDt != null) {
                    // 将数据库类型转成kingcmaioa基准类型生成对象
                    kingcmaioaDataType = newDt.getDataType();
                    dt = baseCurrent.get(kingcmaioaDataType);
                }
            }
            if (dt != null) {
                switch (kingcmaioaDataType) {
                    case INT:
                    case BIGINT:
                        if (DbBase.ORACLE.equals(dbCode)) {
                            dtLimitBase = new NumberLimit(true);
                        } else {
                            dtLimitBase = new IntegerLimit();
                        }
                        break;
                    case FLOAT:
                        if (DbBase.KINGBASE_ES.equals(dbCode) || DbBase.SQL_SERVER.equals(dbCode)
                                || DbBase.POSTGRE_SQL.equals(dbCode)) {
                            dtLimitBase = new FloatLimit();
                        } else {
                            dtLimitBase = new FloatLimit(true);
                        }
                        break;
                    case DECIMAL:
                        dtLimitBase = new DecimalLimit(true);
                        break;
                    case DATETIME:
                        dtLimitBase = new DateTimeLimit();
                        break;
                    case TEXT:
                        dtLimitBase = new StringLimit();
                        break;
                    default:
                        dtLimitBase = new StringLimit(true);
                        break;
                }
                Long precisionMax = dt.getPrecisionMax() == null ? 0L : dt.getPrecisionMax();
                Long precisionDefault = dt.getPrecisionDefault() == null ? 0L : dt.getPrecisionDefault();
                dtLimitBase.precision(dt.getPrecisionMax(), dt.getPrecisionDefault())
                        .scale(dt.getScaleMax(), dt.getScaleMin(), dt.getScaleDefault())
                        .bitLength(precisionMax, precisionDefault);
                return new MyDtInterface(dt.getDataType(), dbCode, dtLimitBase);
            }
        }
        return null;
    }
}
