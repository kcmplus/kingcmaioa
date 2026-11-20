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

import com.kingcmaioa.database.datatype.db.DtOracleEnum;
import com.kingcmaioa.database.datatype.db.interfaces.DtLimitBase;
import com.kingcmaioa.database.datatype.limit.util.DtLimitUtil;
import com.kingcmaioa.database.datatype.model.DtModel;
import com.kingcmaioa.database.datatype.model.DtModelDTO;
import com.kingcmaioa.database.source.DbBase;

/**
 * 数字数据类型
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.3
 * @copyright 高玥贸易有限公司
 * @date 2024-06-06
 */
public class NumberLimit extends DtLimitBase {
    
    public static final String CATEGORY = "type-Number";
    
    public static final String JAVA_TYPE = "number";
    
    public NumberLimit(Boolean modify) {
        this.isModifyFlag = modify;
    }
    
    @Override
    public String initDtCategory() {
        return CATEGORY;
    }
    
    @Override
    public DtModel convert(DtModelDTO viewDtModel) {
        DtModel dataTypeModel;
        switch (viewDtModel.getDtEnum().getDtCategory()) {
            case DecimalLimit.CATEGORY:
            case IntegerLimit.CATEGORY:
            case NumberLimit.CATEGORY:
                dataTypeModel = DtLimitUtil.convertNumeric(viewDtModel);
                break;
            default:
                dataTypeModel = new DtModel(viewDtModel.getDtEnum());
        }
        if (Boolean.TRUE.equals(viewDtModel.getConvertTargetDtEnum().getIsModifyFlag())) {
            if (viewDtModel.getConvertTargetDtEnum().getDbType().equals(DbBase.ORACLE)
                    && dataTypeModel.getNumPrecision().equals(0) && dataTypeModel.getNumScale().equals(0)) {
                dataTypeModel.setNumPrecision(
                        Integer.valueOf(DtOracleEnum.NUMBER.getNumPrecisionLm().getDefaults().toString()));
                dataTypeModel.setNumScale(
                        Integer.valueOf(DtOracleEnum.NUMBER.getNumScaleLm().getDefaults().toString()));
            }
            
            DtLimitUtil.getNumericLength(dataTypeModel);
        }
        return dataTypeModel;
    }
    
}
