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

import org.springframework.util.AntPathMatcher;
import org.springframework.util.ObjectUtils;

import java.util.List;

/**
 * URL匹配工具
 */
public class PathUtil {
    
    private static final AntPathMatcher ANT_PATH_MATCHER = new AntPathMatcher();
    
    private PathUtil() {
    }
    
    public static boolean isIgnorePath(String url, List<String> ignoreUrls) {
        if (ObjectUtils.isEmpty(url)) {
            return true;
        }
        if (ObjectUtils.isEmpty(ignoreUrls)) {
            return false;
        }
        return ignoreUrls.stream().anyMatch(u -> url.startsWith(u) || ANT_PATH_MATCHER.match(u, url));
    }
    
}
