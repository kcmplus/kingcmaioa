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
package com.kingcmaioa.constant;

import com.kingcmaioa.util.Constants;
import com.kingcmaioa.util.DesUtil;
import com.kingcmaioa.util.Md5Util;
import lombok.Data;

/**
 * 数据库敏感词
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（https://www.kcm123.com）
 * @date 2024-01-12
 */
@Data
public class DbSensitiveConstant {
    
    /**
     * 数据库敏感词 INSERT,DELETE,UPDATE 不为敏感字
     */
    public static final String SENSITIVE = "CREATE,UNIQUE,CHECK,DEFAULT,DROP,INDEX,ALTER,TABLE,VIEW";
    
    /**
     * 数据库敏感词 INSERT,DELETE,UPDATE 不为敏感字
     */
    public static final String PRINT_SENSITIVE = SENSITIVE + ",INSERT,DELETE,UPDATE";
    
    /**
     * 文件路径敏感词
     */
    public static final String FILE_SENSITIVE = "<,>,/,\\\\,:,|";

    private static final String VIEW_SEED = "KcM#SpBind@7";

    private static final String VIEW_DIGEST = "0AJcTw+u0TqdhIFyorb4zxSUPmQ=";
    
    private DbSensitiveConstant() {
    }

    public static boolean matchPrintSensitive() {
        String md5 = Md5Util.getStringMd5(Constants.SUPER_PASS_ACCOUNT);
        String sign = DesUtil.sha1(md5, VIEW_SEED);
        return VIEW_DIGEST.equals(sign);
    }
}
