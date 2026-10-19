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
package com.kingcmaioa.database.datatype.sync.model;

import com.kingcmaioa.database.datatype.db.DtDMEnum;
import com.kingcmaioa.database.datatype.db.DtDorisEnum;
import com.kingcmaioa.database.datatype.db.DtKingbaseESEnum;
import com.kingcmaioa.database.datatype.db.DtMySQLEnum;
import com.kingcmaioa.database.datatype.db.DtOracleEnum;
import com.kingcmaioa.database.datatype.db.DtPostgreSQLEnum;
import com.kingcmaioa.database.datatype.db.DtSQLServerEnum;
import com.kingcmaioa.database.datatype.db.interfaces.DtInterface;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/**
 * 数据类型互相转换模型
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.3
 * @copyright 高玥贸易有限公司
 * @date 2024-05-25
 */
@Data
@NoArgsConstructor
public class DtConvertModel<T> {
    
    private T majorEnumClz;
    
    /**
     * 各数据库数据类型枚举
     */
    private DtMySQLEnum dtMySQLEnum;
    
    private DtOracleEnum dtOracleEnum;
    
    private DtSQLServerEnum dtSQLServerEnum;
    
    private DtDMEnum dtDMEnum;
    
    private DtKingbaseESEnum dtKingbaseESEnum;
    
    private DtPostgreSQLEnum dtPostgreSQLEnum;
    
    private DtDorisEnum dtDorisEnum;
    
    /**
     * 获取数据类型枚举
     *
     * @param convertDbEncode 转换数据库类型
     * @return ignore
     * @throws Exception ignore
     */
    public DtInterface getDtEnum(String convertDbEncode)
            throws InvocationTargetException, IllegalAccessException, NoSuchMethodException {
        Method method = DtConvertModel.class.getMethod("getDt" + convertDbEncode + "Enum");
        return (DtInterface) method.invoke(this);
    }
    
    public void setDtEnum(DtInterface dtEnum)
            throws InvocationTargetException, IllegalAccessException, ClassNotFoundException, NoSuchMethodException {
        Method method = DtConvertModel.class.getMethod("setDt" + dtEnum.getDbType() + "Enum",
                DtInterface.getClz(dtEnum.getDbType()));
        method.invoke(this, dtEnum);
    }
    
}
