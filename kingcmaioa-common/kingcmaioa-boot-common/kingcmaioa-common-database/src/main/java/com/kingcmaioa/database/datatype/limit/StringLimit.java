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
import com.kingcmaioa.database.datatype.limit.base.DtLimitModel;
import com.kingcmaioa.database.datatype.limit.util.DtLimitUtil;
import com.kingcmaioa.database.datatype.model.DtModel;
import com.kingcmaioa.database.datatype.model.DtModelDTO;
import com.kingcmaioa.database.source.DbBase;
import lombok.NoArgsConstructor;

import java.util.function.BiFunction;

/**
 * 字符串数据类型
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.3
 * @copyright 高玥贸易有限公司
 * @date 2024-06-06
 */
@NoArgsConstructor
public class StringLimit extends DtLimitBase {
    
    public static final String CATEGORY = "type-String";
    
    public static final String JAVA_TYPE = "String";
    
    public StringLimit(Boolean modify) {
        this.isModifyFlag = modify;
    }
    
    @Override
    public String initDtCategory() {
        return CATEGORY;
    }
    
    @Override
    public DtModel convert(DtModelDTO dto) {
        DtInterface originEnum = dto.getDtEnum();
        DtInterface targetEnum = dto.getConvertTargetDtEnum();
        DtModel dataTypeModel = new DtModel(targetEnum);
        special(dto);
        if (Boolean.TRUE.equals(this.isModifyFlag)) {
            // 设置模型
            BiFunction<Long, DtLimitModel, Long> setMod = (inputVarLength, varLengthLm) -> {
                Long targetLength = DtLimitUtil.convertCharacter(inputVarLength, dto.getConvertType(), varLengthLm);
                // 获取字符类型显示
                dataTypeModel.setFormatLengthStr(targetLength.toString());
                return targetLength;
            };
            // 字节字符转换规则
            boolean originBigFlag = originEnum.getBitLengthLm() != null;
            boolean originCharFlag = originEnum.getCharLengthLm() != null;
            boolean targetBigFlag = targetEnum.getBitLengthLm() != null;
            boolean targetCharFlag = targetEnum.getCharLengthLm() != null;
            /* GBK 1字符=2字节，UTF8 1字符=3字节 */
            if (originBigFlag && targetCharFlag) {
                // 字节 -> 字符 /3
                dataTypeModel.setCharLength(setMod.apply(dto.getBitLength() / 3, targetEnum.getCharLengthLm()));
            } else if (originCharFlag && targetBigFlag) {
                // 字符 -> 字节 *3
                dataTypeModel.setBitLength(setMod.apply(dto.getCharLength() * 3, targetEnum.getBitLengthLm()));
            } else if (originBigFlag && targetBigFlag) {
                // 字节 -> 字节 ==
                dataTypeModel.setBitLength(setMod.apply(dto.getBitLength(), targetEnum.getBitLengthLm()));
            } else if (originCharFlag) {
                // 字符 -> 字符 ==
                dataTypeModel.setCharLength(setMod.apply(dto.getCharLength(), targetEnum.getCharLengthLm()));
            }
        }
        return dataTypeModel;
    }
    
    /**
     * 特殊情况
     */
    public void special(DtModelDTO dto) {
        DtInterface originEnum = dto.getDtEnum();
        if (originEnum.getDbType().equals(DbBase.MYSQL) && originEnum.getDataType()
                .equals(DtMySQLEnum.BIT.getDataType()) && 1 == dto.getCharLength()) {
            /* MySQL设置tinyint类型且长度为1时，JDBC读取时会变成BIT类型，java类型为Boolean类型。
            1:true , 0:false , 当前先转换成字符串格式，长度为5*/
            dto.setCharLength(15L);
        }
    }
    
}
