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
package com.kingcmaioa.base.util;

import com.kingcmaioa.base.model.variate.FunctionContent;
import com.kingcmaioa.util.JScriptUtil;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ComputeUtil {
    
    ComputeUtil() {
    
    }
    
    public static String compute(String content) {
        
        Object result;
        String builder =
                FunctionContent.GET_NUM + FunctionContent.SUM + FunctionContent.SUBTRACT + FunctionContent.PRODUCT
                        + FunctionContent.DIVIDE + FunctionContent.COUNT + FunctionContent.MAX + FunctionContent.MIN
                        + FunctionContent.MOD + FunctionContent.ROUND + FunctionContent.AVERAGE + FunctionContent.ABS
                        + FunctionContent.FIXED + FunctionContent.LARGE + FunctionContent.SMALL + FunctionContent.SQRT
                        + FunctionContent.POWER + FunctionContent.INT;
        String eval = builder + content;
        try {
            result = JScriptUtil.callJs(eval);
        } catch (Exception e) {
            return content;
        }
        return result.toString();
    }
}
