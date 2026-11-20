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

import com.github.yitter.contract.IdGeneratorOptions;
import com.github.yitter.idgen.YitIdHelper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.security.SecureRandom;

/**
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/16 8:54
 */
@Slf4j
@Component
public class RandomUtil {
    
    private static final Long PARSES = 0L;
    
    private static final SecureRandom RAND = new SecureRandom();
    
    static {
        if (YitIdHelper.getIdGenInstance() == null) {
            IdGeneratorOptions options = new IdGeneratorOptions((short) 1);
            YitIdHelper.setIdGenerator(options);
        }
    }
    
    private RandomUtil() {
    }
    
    /**
     * 生成主键id
     *
     * @return
     */
    public static String uuId() {
        long newId = nextId();
        return newId + "";
    }
    
    public static Long nextId() {
        return YitIdHelper.nextId();
    }
    
    /**
     * 生成6位数随机英文
     *
     * @return
     */
    public static String enUuId() {
        StringBuilder str = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            //你想生bai成几个字符的，du就把3改成zhi几，dao如果改成１,那就生成一个1653随机字母．
            str.append(RAND.nextDouble() * 26 + 'a');
        }
        return str.toString();
    }
    
    /**
     * 生成排序编码
     *
     * @return
     */
    public static Long parses() {
        return PARSES;
    }
    
    /**
     * 生成短信验证码
     *
     * @return
     */
    public static String getRandomCode() {
        StringBuilder code = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            int ran = RAND.nextInt(10);
            code.append(ran);
        }
        return code.toString();
    }
    
}
