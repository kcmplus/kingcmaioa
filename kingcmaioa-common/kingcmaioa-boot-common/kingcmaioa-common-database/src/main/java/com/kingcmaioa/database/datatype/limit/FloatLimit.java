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
package com.kingcmaioa.database.datatype.limit;

import com.kingcmaioa.database.datatype.db.interfaces.DtLimitBase;
import com.kingcmaioa.database.datatype.limit.util.DtLimitUtil;
import com.kingcmaioa.database.datatype.model.DtModel;
import com.kingcmaioa.database.datatype.model.DtModelDTO;
import com.kingcmaioa.database.source.DbBase;
import lombok.NoArgsConstructor;

import java.util.Objects;

/**
 * 浮点数据类型
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.3
 * @copyright 高玥贸易有限公司
 * @date 2024-06-06
 */
@NoArgsConstructor
public class FloatLimit extends DtLimitBase {
    
    public static final String CATEGORY = "type-Float";
    
    public static final String JAVA_TYPE = "float";
    
    public FloatLimit(Boolean modify) {
        this.isModifyFlag = modify;
    }
    
    @Override
    public String initDtCategory() {
        return CATEGORY;
    }
    
    @Override
    public DtModel convert(DtModelDTO viewDtModel) {
        DtModel dataTypeModel = DtLimitUtil.convertNumeric(viewDtModel);
        String dbType = viewDtModel.getDtEnum().getDbType();
        if (Objects.equals(Boolean.TRUE, this.isModifyFlag)) {
            if (DbBase.ORACLE.equals(dbType)) {
                dataTypeModel.setNumScale(null);
            }
            if (!DbBase.DM.equals(dbType)) {
                DtLimitUtil.getNumericLength(dataTypeModel);
            }
        }
        return dataTypeModel;
    }
    
}
