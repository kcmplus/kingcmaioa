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
package com.kingcmaioa.database.datatype.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.database.datatype.db.interfaces.DtInterface;
import com.kingcmaioa.database.datatype.limit.base.DtModelBase;
import com.kingcmaioa.database.datatype.utils.DataTypeUtil;
import com.kingcmaioa.database.datatype.viewshow.ViewDataTypeEnum;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.metadata.util.DtEnumUtil;
import com.kingcmaioa.util.StringUtil;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * 前端数据类型模型
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.2.0
 * @copyright 高玥贸易有限公司
 * @date 2024/10/25
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Accessors(chain = true)
@NoArgsConstructor
public class DtModelDTO extends DtModelBase {
    
    /**
     * 数据库取到的值(不用转换直接使用)
     */
    public static final String DB_VAL = "DB_VAL";
    
    /**
     * 使用固定值
     */
    public static final String FIX_VAL = "FIX_VAL";
    
    /**
     * 主要转换：前端传来的参数
     */
    public static final String VIEW_VAL = "VIEW_VAL";
    
    /**
     * 转换目标类型
     */
    @JsonIgnore
    private DtInterface convertTargetDtEnum;
    
    /**
     * 转换类型
     */
    private String convertType = VIEW_VAL;
    
    /**
     * 初始化创建表使用
     * <p>
     * 析长度信息,例如 decimal(18,3) 中的 18,3
     *
     * @param dataType 数据类型
     * @param dtLength 数据精度、标度信息
     * @param dbEncode 数据库类型
     */
    public DtModelDTO(String dataType, String dtLength, String dbEncode, boolean viewFlag)
            throws ClassNotFoundException {
        // 设置长度
        if (StringUtil.isEmpty(dtLength)) {
            dtLength = "-1";
        }
        if (dtLength.contains(",")) {
            String[] split = dtLength.split(",");
            if (DataTypeUtil.numFlag(split[0], split[1])) {
                charLength = Long.parseLong(split[0]);
                bitLength = Long.parseLong(split[0]);
                numPrecision = Integer.parseInt(split[0]);
                numScale = Integer.parseInt(split[1]);
            }
        } else {
            if (DataTypeUtil.numFlag(dtLength)) {
                charLength = Long.parseLong(dtLength);
                bitLength = Long.parseLong(dtLength);
                numPrecision = Integer.parseInt(dtLength);
            }
        }
        // 新增-从动态映射里面取
        dtEnum = DtEnumUtil.getDtLimitBase(dataType, dbEncode);
        
        // 1、根据前端信息判断内置数据标准类型枚举
        if (viewFlag && dtEnum == null) {
            dtEnum = DtInterface.newInstanceByView(dataType, dbEncode);
        }
        // 2、直接使用前端数据类型作为数据库类型查询
        if (dtEnum == null) {
            dtEnum = DtInterface.newInstanceByDt(dataType, dbEncode);
        }
        if (dtEnum == null) {
            new DataException(MsgCode.DB013.get(dbEncode, dataType)).printStackTrace();
        }
        convertTargetDtEnum = dtEnum;
    }
    
    /**
     * 初始化显示表使用
     *
     * @param charLength   字符串长度
     * @param numPrecision 精度
     * @param numScale     标度
     */
    public DtModelDTO(DtInterface dtEnum, Long charLength, Integer numPrecision, Integer numScale) {
        this.dtEnum = dtEnum;
        this.numPrecision = numPrecision;
        this.numScale = numScale;
        if (dtEnum.getCharLengthLm() != null) {
            this.charLength = charLength;
        } else if (dtEnum.getBitLengthLm() != null) {
            this.bitLength = charLength;
        }
    }
    
    /**
     * 默认建表字符串数据类型（当数据类型失败时候，使用这个减低错误率）
     *
     * @param dbEncode 数据类型编码
     * @return 字符串数据类型Sql片段
     */
    public static String getStringFixedDt(String dbEncode) {
        DtInterface dtEnum = DtInterface.newInstanceByView(ViewDataTypeEnum.VARCHAR.getViewFieldType(), dbEncode);
        if (dtEnum != null) {
            DtModelDTO dto = new DtModelDTO(dtEnum, -1L, -1, -1);
            dto.setConvertType(FIX_VAL);
            return dto.convert().formatDataType();
        }
        return "varchar(50)";
    }
    
    public DtModel convert() {
        if (dtEnum == null) {
            throw new DataException("字段类型未映射，且底层不支持该类型");
        }
        return dtEnum.getDtLimit().convert(this);
    }
    
}
