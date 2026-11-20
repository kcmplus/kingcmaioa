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

import jodd.util.StringUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class AuthUtil {

    private static RedisUtils redisUtils;
    
    private static boolean checkToken;
    
    @Value("${kk.checkToken:true}")
    public void setCheckToken(boolean checkToken) {
        AuthUtil.checkToken = checkToken;
    }
    
    @Autowired
    public void setRedisUtils(RedisUtils redisUtils) {
        AuthUtil.redisUtils = redisUtils;
    }
    
    public static boolean checkUser(String token){
        boolean invalid = false;
        if(checkToken) {
            String realToken = JwtUtil.getRealToken(token);
            //兼容DotNet
            if (StringUtil.isEmpty(realToken) && !StringUtil.isEmpty(token)) {
                if (!JwtUtil.getExp(token).after(new Date())) {
                    invalid = true;
                }
            } else {
                if (StringUtil.isEmpty(realToken)) {
                    invalid = true;
                } else {
                    token = token.replaceAll("bearer ", "");
                    String redisCacheKey = "Authorization:login:token:" + token;
                    if (!redisUtils.isExist(redisCacheKey) && !redisUtils.isExist(realToken)) {
                        invalid = true;
                    }
                }
            }
        }
        return !invalid;
    }
    
}
