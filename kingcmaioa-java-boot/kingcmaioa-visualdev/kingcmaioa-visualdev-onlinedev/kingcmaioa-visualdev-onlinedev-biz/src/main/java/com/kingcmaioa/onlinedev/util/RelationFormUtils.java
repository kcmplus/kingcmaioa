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
package com.kingcmaioa.onlinedev.util;

import com.kingcmaioa.onlinedev.model.online.VisualColumnSearchVO;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 关联表单工具类
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.2.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024/1/7
 */
public class RelationFormUtils {
    
    RelationFormUtils() {
    }
    
    /**
     * 转后后查询
     *
     */
    public static List<Map<String, Object>> getRelationListByKeyword(List<Map<String, Object>> dataVOList,
            List<VisualColumnSearchVO> searchVOList) {
        List<Map<String, Object>> passDataList = new ArrayList<>();
        for (Map<String, Object> dataMap : dataVOList) {
            int i = 0;
            for (VisualColumnSearchVO searchVO : searchVOList) {
                String s = String.valueOf(dataMap.get(searchVO.getVModel()));
                if (s.contains(String.valueOf(searchVO.getValue()))) {
                    i++;
                }
            }
            if (i > 0) {
                passDataList.add(dataMap);
            }
        }
        return passDataList;
    }
}
