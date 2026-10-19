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

import com.kingcmaioa.database.datatype.db.interfaces.DtInterface;
import com.kingcmaioa.database.datatype.limit.base.DtModelBase;
import com.kingcmaioa.util.StringUtil;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 数据类型模型
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.2.0
 * @copyright 高玥贸易有限公司
 * @date 2024/10/25
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class DtModel extends DtModelBase {
    
    /**
     * 显示长度
     */
    private String formatLengthStr;
    
    public DtModel(DtInterface dtEnum) {
        this.dtEnum = dtEnum;
    }
    
    /**
     * 表字段数据类型名
     */
    public String getDataType() {
        return this.dtEnum.getDataType();
    }
    
    /**
     * java数据类型
     */
    public String getJavaType() {
        return this.dtEnum.getJavaType();
    }
    
    /**
     * 当精度（>=1）小于标度 重置标度，让其小于精度(精度-1)
     */
    public void formatNumLength(Integer numPrecision, Integer numScale) {
        if (numScale != null && numPrecision < numScale) {
            this.numScale = numPrecision - 1;
        }
    }
    
    public String formatDataType() {
        String lengthInfo = getFormatLengthStr();
        return getDataType() + (StringUtil.isNotEmpty(lengthInfo) ? "(" + lengthInfo + ")" : "");
    }
    
}
