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

import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.Cleanup;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.security.SecureRandom;
import java.util.Objects;

/**
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/16 10:45
 */
public class CodeUtil {
    
    /**
     * 放到session中的key
     */
    public static final String RANDOMCODEKEY = "RANDOMCODEKEY";
    
    private static final SecureRandom RANDOM = new SecureRandom();
    
    /**
     * 随机产生的字符串
     */
    private static final String RAND_STRING = "abcdefghjklmnopqrstuvwxyz23456789ABCDEFGHJKLMNPQRSTUVWXYZ";
    
    /**
     * 图片宽
     */
    private static final int WIDTH = 120;
    
    /**
     * 图片高
     */
    private static final int HEIGHT = 40;
    
    /**
     * 干扰线数量
     */
    private static final int LINE_SIZE = 10;
    
    private CodeUtil() {
    }
    
    /**
     * 获得字体
     */
    private static Font getFont() {
        return new Font("Fixedsys", Font.CENTER_BASELINE, 18);
    }
    
    /**
     * 获得颜色
     */
    private static Color getRandColor(int fc, int bc) {
        if (fc > 255) {
            fc = 255;
        }
        if (bc > 255) {
            bc = 255;
        }
        int r = fc + RANDOM.nextInt(bc - fc - 16);
        int g = fc + RANDOM.nextInt(bc - fc - 14);
        int b = fc + RANDOM.nextInt(bc - fc - 18);
        return new Color(r, g, b);
    }
    
    /**
     * 生成随机图片
     */
    public static void getRandcode(HttpServletResponse response, Integer stringLength) {
        try {
            //BufferedImage类是具有缓冲区的Image类,Image类是用于描述图像信息的类
            BufferedImage image = new BufferedImage(WIDTH, HEIGHT, BufferedImage.TYPE_INT_BGR);
            //产生Image对象的Graphics对象,改对象可以在图像上进行各种绘制操作
            Graphics g = image.getGraphics();
            g.fillRect(0, 0, WIDTH, HEIGHT);
            g.setFont(new Font("Times New Roman", Font.ROMAN_BASELINE, 20));
            g.setColor(getRandColor(110, 133));
            //绘制干扰线
            for (int i = 0; i <= LINE_SIZE; i++) {
                drowLine(g);
            }
            //随机产生字符数量
            int stringNum = 4;
            //绘制随机字符
            String randomString = "";
            if (Objects.nonNull(stringLength)) {
                stringNum = stringLength;
            }
            for (int i = 1; i <= stringNum; i++) {
                randomString = drowString(g, randomString, i);
            }
            HttpSession session = ServletUtil.getSession();
            session.removeAttribute(RANDOMCODEKEY);
            session.setAttribute(RANDOMCODEKEY, randomString);
            g.dispose();
            @Cleanup ServletOutputStream outputStream = response.getOutputStream();
            //将内存中的图片通过流动形式输出到客户端
            ImageIO.write(image, "JPEG", outputStream);
        } catch (Exception e) {
            e.getStackTrace();
        }
    }
    
    /**
     * 绘制字符串
     */
    private static String drowString(Graphics g, String randomString, int i) {
        g.setFont(getFont());
        g.setColor(new Color(RANDOM.nextInt(101), RANDOM.nextInt(111), RANDOM.nextInt(121)));
        String rand = getRandomString(RANDOM.nextInt(RAND_STRING.length()));
        randomString += rand;
        g.translate(RANDOM.nextInt(3), RANDOM.nextInt(3));
        g.drawString(rand, 15 * i, 22);
        return randomString;
    }
    
    /**
     * 绘制干扰线
     */
    private static void drowLine(Graphics g) {
        int x = RANDOM.nextInt(WIDTH);
        int y = RANDOM.nextInt(HEIGHT);
        int xl = RANDOM.nextInt(13);
        int yl = RANDOM.nextInt(15);
        g.drawLine(x, y, x + xl, y + yl);
    }
    
    /**
     * 获取随机的字符
     */
    public static String getRandomString(int num) {
        return String.valueOf(RAND_STRING.charAt(num));
    }
}
