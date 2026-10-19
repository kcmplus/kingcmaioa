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

import cn.hutool.core.lang.Validator;

import java.util.regex.Pattern;

/**
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/16 10:55
 */
public class RegexUtils {
    
    private RegexUtils() {
    }
    
    /**
     * 验证Email
     *
     * @param email email地址，格式：zhangsan@zuidaima.com，zhangsan@xxx.com.cn，xxx代表邮件服务商
     * @return 验证成功返回true，验证失败返回false
     */
    public static boolean checkEmail(String email) {
        return Validator.isEmail(email);
    }
    
    /**
     * 验证手机号码（支持国际格式，+86135xxxx...（中国内地），+00852137xxxx...（中国香港））
     *
     * @param mobile 移动、联通、电信运营商的号码段
     *               <p>移动的号段：134(0-8)、135、136、137、138、139、147（预计用于TD上网卡）
     *               、150、151、152、157（TD专用）、158、159、187（未启用）、188（TD专用）</p>
     *               <p>联通的号段：130、131、132、155、156（世界风专用）、185（未启用）、186（3g）</p>
     *               <p>电信的号段：133、153、180（未启用）、189</p>
     * @return 验证成功返回true，验证失败返回false
     */
    public static boolean checkMobile(String mobile) {
        return Validator.isMobile(mobile);
    }
    
    /**
     * 编码正则 只能输入英文、数字和小数点且小数点不能放在首尾
     *
     * @return
     */
    public static boolean checkEnCode(String enCode) {
        String regex = "^[a-zA-Z0-9]$|^[a-zA-Z0-9][a-zA-Z0-9.]*[a-zA-Z0-9]$";
        return Pattern.matches(regex, enCode);
    }
    
    /**
     * 编码正则(翻译标记用) 只能输入字母、数字、点、横线和下划线，且以字母开头
     *
     * @return
     */
    public static boolean checkEnCode2(String enCode) {
        String regex = "^[a-zA-Z][\\w.-]*$";
        return Pattern.matches(regex, enCode);
    }
    
    /**
     * 名称和编码等使用 xxx不能含有特殊符号
     *
     * @return
     */
    public static boolean checkSpecoalSymbols(String enCode) {
        String regex = "^[\u4e00-\u9fa5a-zA-Z0-9]+$";
        return Pattern.matches(regex, enCode);
    }
    
    /**
     * 验证只能由字母、数字、下划线组成，且不能以数字开头 用于数据库表名，字段名
     *
     * @return
     */
    public static boolean checkName(String name) {
        String regex = "^[a-zA-Z_]\\w*$";
        return Pattern.matches(regex, name);
    }
}
