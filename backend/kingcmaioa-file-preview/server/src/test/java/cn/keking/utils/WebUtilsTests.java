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

import org.junit.jupiter.api.Test;

public class WebUtilsTests {

    // @Test
    void encodeUrlFileNameTest() {
        // 测试对URL中的文件名部分进行UTF-8编码
        String in = "https://file.keking.cn/demo/hello#0.txt";
        String out = "https://file.keking.cn/demo/hello%230.txt";
        assert WebUtils.encodeUrlFileName(in).equals(out);
    }

    // @Test
    void encodeUrlFileNameTestWithParams() {
        // 测试对URL中的文件名部分进行UTF-8编码
        // URL带参数
        // 文件名"#hello&world"中的"&"应该被编码成为"%26"，而?后的参数列表中的"&"不会被编码
        String in = "https://file.keking.cn/demo/#hello&world.txt?param0=0&param1=1";
        String out = "https://file.keking.cn/demo/%23hello%26world.txt?param0=0&param1=1";
        assert WebUtils.encodeUrlFileName(in).equals(out);
    }
}
