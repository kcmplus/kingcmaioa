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
package com.kingcmaioa.visualdata.enums;

/**
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024年6月15日
 */
public enum VisualImgEnum {
    /**
     * 背景图片
     */
    BG("0", "bg"),
    /**
     * 图片框
     */
    BORDER("1", "border"),
    /**
     * 图片
     */
    SOURCE("2", "source"),
    /**
     * banner
     */
    BANNER("3", "banner"),
    /**
     * banner
     */
    BACKGROUND("5", "background"),
    /**
     * 大屏截图
     */
    SCREENSHOT("4", "screenShot");
    
    /**
     * 状态码
     */
    private final String code;
    
    /**
     * 消息
     */
    private final String message;
    
    VisualImgEnum(String code, String message) {
        this.code = code;
        this.message = message;
    }
    
    /**
     * 判断名称是否存在
     *
     * @return boolean
     */
    public static VisualImgEnum getByMessage(String type) {
        for (VisualImgEnum value : VisualImgEnum.values()) {
            if (value.code.contains(type) || value.getMessage().contains(type)) {
                return value;
            }
        }
        return null;
    }
    
    public String getCode() {
        return code;
    }
    
    public String getMessage() {
        return message;
    }
    
}
