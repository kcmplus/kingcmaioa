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
package com.kingcmaioa.database.datatype.limit.base;

import com.kingcmaioa.database.datatype.db.interfaces.DtInterface;
import lombok.Data;

/**
 * 类功能
 *
 * @author KINGCMAIOA开发平台组
 * @version v3.4.5
 * @copyrignt 高玥贸易有限公司
 * @date 2024-12-15
 */
@Data
public class DtModelBase {
    
    /**
     * 数据类型枚举
     */
    protected DtInterface dtEnum;
    
    /**
     * 字符长度（1个字母1个字节，1个汉字1个字节）
     */
    protected Long charLength;
    
    /**
     * 字节长度（1个字母1个字节，1个汉字GBK:2个字节,UTF8:3个字节）
     */
    protected Long bitLength;
    
    /**
     * 精度（数值整体长度）
     */
    protected Integer numPrecision;
    
    /**
     * 标度（数值小数点长度）
     */
    protected Integer numScale;
    
}
