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
package com.kingcmaioa.util.wxutil.mp.aes;

@SuppressWarnings("serial")
public class AesException extends Exception {
    
    public static final int VALIDATESIGNATUREERROR = -40001;
    
    public static final int PARSEXMLERROR = -40002;
    
    public static final int COMPUTESIGNATUREERROR = -40003;
    
    public static final int ILLEGALAESKEY = -40004;
    
    public static final int VALIDATEAPPIDERROR = -40005;
    
    public static final int ENCRYPTAESERROR = -40006;
    
    public static final int DECRYPTAESERROR = -40007;
    
    public static final int ILLEGALBUFFER = -40008;
    
    AesException(int code) {
        super(getMessage(code));
    }
    
    private static String getMessage(int code) {
        switch (code) {
            case VALIDATESIGNATUREERROR:
                return "签名验证错误";
            case PARSEXMLERROR:
                return "xml解析失败";
            case COMPUTESIGNATUREERROR:
                return "sha加密生成签名失败";
            case ILLEGALAESKEY:
                return "SymmetricKey非法";
            case VALIDATEAPPIDERROR:
                return "appid校验失败";
            case ENCRYPTAESERROR:
                return "aes加密失败";
            case DECRYPTAESERROR:
                return "aes解密失败";
            case ILLEGALBUFFER:
                return "解密后得到的buffer非法";
            default:
                return null;
        }
    }
    
}
