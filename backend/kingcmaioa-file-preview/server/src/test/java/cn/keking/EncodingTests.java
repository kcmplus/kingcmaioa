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
package cn.keking;

import cn.keking.utils.EncodingDetects;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.File;
import java.net.URISyntaxException;

/**
 * 编码检测测试类
 *
 * @author asiawu3
 * @create 2023-07-24 16:53
 **/
@SpringBootTest
public class EncodingTests {
    // @Test
    void testCharDet() throws URISyntaxException {
        for (int i = 0; i < 29; i++) {
            File dir = new File(getClass().getClassLoader().getResource("testData\\" + i).toURI());
            String dirPath = dir.getPath();
            String textFileName = dir.list()[0];
            String textFilePath = dirPath + "/" + textFileName;
            System.out.printf("%-15s -->\t %-10s\n", textFileName, EncodingDetects.getJavaEncode(textFilePath));
        }
    }
}
