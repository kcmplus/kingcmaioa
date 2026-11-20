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
package cn.keking.utils;

import java.time.Instant;

/**
 * @author kl (http://kailing.pub)
 * @since 2023/8/11
 */
public class DateUtils {
    /**
     * 获取当前时间的秒级时间戳
     * @return
     */
    public static long getCurrentSecond() {
       return Instant.now().getEpochSecond();
    }

    /**
     * 计算当前时间与指定时间的秒级时间戳差值
     * @param datetime 指定时间
     * @return 差值
     */
    public static long calculateCurrentTimeDifference(long datetime) {
        return getCurrentSecond() - datetime;
    }
}
