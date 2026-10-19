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

import cn.hutool.core.collection.CollUtil;
import com.kingcmaioa.util.StringUtil;

import java.util.List;

/**
 * 编码获取工具
 *
 * @author KINGCMAIOA开发平台组
 * @version v6.0.0
 * @copyright 高玥贸易有限公司
 * @date 2025/10/11 11:23:56
 */
public class CodeNumUtil {
    
    /**
     * 根据一组code获取最大编码数编码长度3
     *
     * @param list
     * @return
     */
    public static String getNewNum3(List<String> list) {
        return getNewNum(list, 3);
    }
    
    /**
     * 根据一组code获取最大编码数
     *
     * @param list
     * @param length
     * @return
     */
    public static String getNewNum(List<String> list, int length) {
        String lengthStr = "%0" + length + "d";
        int num = 1;
        if (CollUtil.isNotEmpty(list)) {
            int oldNum = list.stream()
                    .filter(s -> StringUtil.isNotEmpty(s) && s.length() == length)
                    .map(t -> t.substring(t.length() - length))
                    .filter(last3 -> last3.matches("\\d{" + length + "}"))
                    .mapToInt(Integer::parseInt)
                    .max()
                    .orElse(0);
            num = oldNum + 1;
        }
        return String.format(lengthStr, num);
    }
}
