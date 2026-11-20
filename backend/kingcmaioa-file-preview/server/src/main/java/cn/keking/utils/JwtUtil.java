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

import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;

import java.text.ParseException;
import java.util.Date;

/**
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/16 8:49
 */
public class JwtUtil {

    /**
     * 获取jwt中的携带的Redis的token
     * @param token
     * @return
     */
    public static String getRealToken(String token) {
        try {
            Object val = getValue(token, "token");
            if(val != null){
                return val.toString();
            }
        } catch (Exception e) {
        }
        return null;
    }

    /**
     * 获取jwt中的携带的Redis的token
     * @param token
     * @return
     */
    public static Integer getSingleLogin(String token) {
        try {
            Object val = getValue(token, "singleLogin");
            if(val != null){
                return Integer.parseInt(String.valueOf(val));
            }
        } catch (Exception e) {
        }
        return 1;
    }

    /**
     * 获取jwt中的过期时间
     * @param token
     * @return
     */
    public static Date getExp(String token){
        try {
            return getClaims(token).getDateClaim("exp");
        } catch (Exception e) {
        }
        return null;
    }

    public static Object getValue(String token , String key) {
        try {
            return getClaims(token).getClaim(key);
        } catch (ParseException e) {
            return null;
        }
    }

    public static JWTClaimsSet getClaims(String token) throws ParseException {
        token.replace("Bearer%20", "Bearer ");
        String[] sr = token.split(" ");
        return SignedJWT.parse(sr[sr.length-1]).getJWTClaimsSet();
    }

}
