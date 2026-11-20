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

import com.kingcmaioa.database.datatype.db.DtMySQLEnum;
import com.kingcmaioa.database.datatype.db.interfaces.DtInterface;
import com.kingcmaioa.database.datatype.db.interfaces.DtLimitBase;
import com.kingcmaioa.database.datatype.model.DtModel;
import com.kingcmaioa.database.datatype.model.DtModelDTO;
import com.kingcmaioa.database.datatype.sync.util.DtSyncUtil;
import com.kingcmaioa.database.source.DbBase;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * 整型数据类型
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.3
 * @copyright 高玥贸易有限公司
 * @date 2024-06-06
 */
@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
public class IntegerLimit extends DtLimitBase {
    
    public static final String CATEGORY = "type-Integer";
    
    public static final String JAVA_TYPE = "int";
    
    @Override
    public String initDtCategory() {
        return CATEGORY;
    }
    
    @Override
    public DtModel convert(DtModelDTO viewDtModel) {
        DtInterface targetDtEnum = viewDtModel.getConvertTargetDtEnum();
        DtModel toModel = new DtModel(targetDtEnum);
        // 当转换成Oracle的数字类型
        if (targetDtEnum.getDtCategory().equals(NumberLimit.CATEGORY)) {
            try {
                // 先当前数据库转成DtMySQL枚举
                DtMySQLEnum dtEnum = (DtMySQLEnum) DtSyncUtil.getToFixCovert(targetDtEnum, DbBase.MYSQL);
                // 在进行转换对比
                switch (dtEnum) {
                    case TINY_INT:
                        toModel.setNumPrecision(3);
                        break;
                    case SMALL_INT:
                        toModel.setNumPrecision(5);
                        break;
                    case MEDIUM_INT:
                        toModel.setNumPrecision(7);
                        break;
                    case INT:
                        toModel.setNumPrecision(10);
                        break;
                    case BIGINT:
                        toModel.setNumPrecision(19);
                        break;
                    default:
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (Boolean.TRUE.equals(this.isModifyFlag)) {
            toModel.setFormatLengthStr("");
        }
        return toModel;
    }
    
}
