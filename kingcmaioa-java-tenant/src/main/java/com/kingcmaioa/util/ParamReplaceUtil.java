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
package com.kingcmaioa.util;

import org.apache.commons.lang3.StringUtils;

/**
 * 参数替换工具类
 *
 * @author ：KINGCMAIOA开发平台组
 * @version: V3.1.0
 * @copyright 高玥贸易有限公司
 * @date ：2022/4/8 14:20
 */
public class ParamReplaceUtil {

    /**
     * 替换Host
     *
     * @param url  连接url
     * @param host
     * @return
     */
    public static String replaceHost(String url, String host) {
        if (StringUtils.isNotEmpty(host)) {
            return url.replace("{host}", host);
        }
        return url;
    }

    /**
     * 替换port
     *
     * @param url
     * @param port
     * @return
     */
    public static String replacePort(String url, String port) {
        if (StringUtils.isNotEmpty(port)) {
            return url.replace("{port}", port);
        }
        return url;
    }

    /**
     * 替换dbname
     *
     * @param url
     * @param dbname
     * @return
     */
    public static String replaceDbname(String url, String dbname) {
        if (StringUtils.isNotEmpty(dbname)) {
            return url.replace("{dbname}", dbname);
        }
        return url;
    }

    /**
     * 替换schema
     *
     * @param url
     * @param schema
     * @return
     */
    public static String replaceSchema(String url, String schema) {
        if (StringUtils.isNotEmpty(schema)) {
            return url.replace("{schema}", schema);
        }
        return url;
    }

}
