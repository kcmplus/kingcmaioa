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
package com.kingcmaioa.database.datatype.sync.util;

import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.database.datatype.db.interfaces.DtInterface;
import com.kingcmaioa.database.source.DbBase;
import com.kingcmaioa.exception.DataException;

import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/**
 * 测试数据类型完整性
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.3
 * @copyright 高玥贸易有限公司
 * @date 2024-06-01
 */
public class DtSyncTest {
    
    private DtSyncTest() {
    }
    
    public static ActionResult<Map<String, List<String>>> getConvertRules(String fromDbType, String toDbType) {
        Map<String, List<String>> map = new LinkedHashMap<>();
        try {
            for (DtInterface dtInterface : DtInterface.getClz(fromDbType).getEnumConstants()) {
                List<String> list = new LinkedList<>();
                DtInterface[] allConverts = DtSyncUtil.getAllConverts(dtInterface, toDbType);
                for (DtInterface allConvert : allConverts) {
                    list.add(allConvert.getDataType());
                }
                map.put(dtInterface.getDataType(), list);
            }
        } catch (Exception e) {
            e.getStackTrace();
        }
        return ActionResult.success(map);
    }
    
    public static ActionResult<Map<String, String>> getDefaultRules(String fromDbType, String toDbType) {
        Map<String, String> map = new LinkedHashMap<>();
        try {
            for (DtInterface dtInterface : DtInterface.getClz(fromDbType).getEnumConstants()) {
                DtInterface toFixCovert = DtSyncUtil.getToFixCovert(dtInterface, toDbType);
                if (toFixCovert != null) {
                    map.put(dtInterface.getDataType(), toFixCovert.getDataType());
                } else {
                    throw new DataException(MsgCode.DB006.get());
                }
            }
        } catch (Exception e) {
            e.getStackTrace();
        }
        return ActionResult.success(map);
    }
    
    // 制表符
    public static String getTab(String str, String dbType) {
        int num = str.length();
        String tab = "\t\t";
        if (DbBase.ORACLE.equals(dbType) || DbBase.DM.equals(dbType)) {
            if (num >= 8) {
                tab = "\t";
            }
        } else {
            if (num > 8) {
                tab = "\t";
            }
        }
        return tab;
    }
    
}
