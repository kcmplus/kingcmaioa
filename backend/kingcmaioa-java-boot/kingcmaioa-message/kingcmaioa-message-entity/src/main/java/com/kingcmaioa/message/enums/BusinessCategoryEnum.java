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
package com.kingcmaioa.message.enums;

import com.kingcmaioa.util.StringUtil;

/**
 * 消息动作枚举（根据不同的type跳转处理）
 *
 * @author KINGCMAIOA开发平台组
 * @version v7.0.0
 * @copyright 高玥贸易有限公司
 * @date 2026/6/16 10:31:40
 */
public enum BusinessCategoryEnum {
    
    OTHER(0, "其他", "other"),
    
    NOTICE(1, "公告", "announce"),
    
    FLOW(2, "流程", "flow"),
    
    SYS(3, "系统", "sys"),
    
    SCHEDLE(4, "日程", "sys"),
    
    FORM(5, "表单", "flow"),
    
    APP(6, "应用", "app");
    
    // 日程
    public static final String PREFIX_SCHEDLE = "sys_schedule";
    
    // 表单
    public static final String PREFIX_FORM = "flow_edit";
    
    public final String enCode;
    
    /**
     * 为防止与系统后续更新的功能的消息类型code冲突，客户自定义添加的消息类型code请以ZDY开头。例如：ZDY1
     */
    
    private final Integer type;
    
    private final String categoryName;
    
    BusinessCategoryEnum(Integer type, String categoryName, String enCode) {
        this.type = type;
        this.categoryName = categoryName;
        this.enCode = enCode;
    }
    
    /**
     * 根据状态code获取枚举值
     */
    public static BusinessCategoryEnum getByCode(Integer code) {
        for (BusinessCategoryEnum status : BusinessCategoryEnum.values()) {
            if (status.getType().equals(code)) {
                return status;
            }
        }
        return null;
    }
    
    public static BusinessCategoryEnum getByCategoryName(String message) {
        for (BusinessCategoryEnum status : BusinessCategoryEnum.values()) {
            if (status.getCategoryName().equals(message)) {
                return status;
            }
        }
        return null;
    }
    
    public static Integer getTypeByEnCode(String enCode) {
        Integer type = OTHER.getType();
        if (StringUtil.isNotEmpty(enCode)) {
            String[] split = enCode.split("_");
            switch (split[0]) {
                case "announce":
                    type = NOTICE.getType();
                    break;
                case "flow":
                    type = FLOW.getType();
                    if (enCode.startsWith(PREFIX_FORM)) {
                        type = FORM.getType();
                    }
                    break;
                case "sys":
                    type = SYS.getType();
                    if (enCode.startsWith(PREFIX_SCHEDLE)) {
                        type = SCHEDLE.getType();
                    }
                    break;
                case "app":
                    type = APP.getType();
                    break;
                default:
                    break;
            }
            
        }
        return type;
    }
    
    public Integer getType() {
        return type;
    }
    
    public String getCategoryName() {
        return categoryName;
    }
    
    public String getEnCode() {
        return enCode;
    }
}
