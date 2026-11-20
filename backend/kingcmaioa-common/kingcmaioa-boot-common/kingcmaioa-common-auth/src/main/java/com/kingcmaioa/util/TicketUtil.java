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

import cn.dev33.satoken.SaManager;
import cn.dev33.satoken.temp.SaTempUtil;
import org.springframework.stereotype.Component;

/**
 *
 * @author KINGCMAIOA开发平台组
 * @copyright 高玥贸易有限公司
 */
@Component
public class TicketUtil {
    
    private TicketUtil() {
    }
    
    /**
     * 创建临时TOKEN
     *
     * @param value   值
     * @param timeout 有效时间, 秒
     * @return
     */
    public static String createTicket(Object value, long timeout) {
        return SaTempUtil.createToken(value, timeout);
    }
    
    /**
     * 获取临时TOKEN内的数据
     *
     * @param ticket 票据
     * @param <T>
     * @return
     * @see #createTicket(Object, long)
     */
    public static <T> T parseTicket(String ticket) {
        return (T) SaTempUtil.parseToken(ticket);
    }
    
    /**
     * 移除临时Token
     *
     * @param ticket
     */
    public static void deleteTicket(String ticket) {
        SaTempUtil.deleteToken(ticket);
    }
    
    /**
     * 更新Ticket内的内容
     *
     * @param ticket  票据
     * @param value   新值
     * @param timeout 超时时间, 秒, 可空为不更新
     * @see #createTicket(Object, long)
     */
    public static void updateTicket(String ticket, Object value, Long timeout) {
        Object obj = parseTicket(ticket);
        if (obj == null) {
            return;
        }
        String key = getTicketKey(ticket);
        if (timeout != null) {
            SaManager.getSaTokenDao().setObject(key, value, timeout);
        } else {
            SaManager.getSaTokenDao().updateObject(key, value);
        }
    }
    
    private static String getTicketKey(String ticket) {
        return SaManager.getSaTempTemplate().splicingTempTokenSaveKey(ticket);
    }
}
