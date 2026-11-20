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
package com.kingcmaioa.database.sql.param;

import com.alibaba.druid.proxy.jdbc.NClobProxyImpl;
import lombok.Cleanup;

import java.io.BufferedReader;
import java.io.IOException;
import java.sql.SQLException;

/**
 * 类功能
 *
 * @author KINGCMAIOA开发平台组
 * @version v3.4.5
 * @copyrignt 高玥贸易有限公司
 * @date 2024-12-06
 */
public class FormatSqlDM {
    
    private FormatSqlDM() {
    }
    
    public static String getClob(NClobProxyImpl nClobProxy) throws IOException, SQLException {
        @Cleanup BufferedReader br = new BufferedReader(nClobProxy.getCharacterStream());
        String s = br.readLine();
        StringBuilder sb = new StringBuilder();
        // 执行循环将字符串全部取出付值给StringBuffer由StringBuffer转成STRING
        while (s != null) {
            sb.append(s).append("\n");
            s = br.readLine();
        }
        return sb.toString();
    }
    
}
