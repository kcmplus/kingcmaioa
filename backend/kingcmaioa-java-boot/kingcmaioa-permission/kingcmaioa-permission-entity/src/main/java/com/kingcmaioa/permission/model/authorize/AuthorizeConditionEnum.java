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
package com.kingcmaioa.permission.model.authorize;

import com.kingcmaioa.constant.DataInterfaceVarConst;
import com.kingcmaioa.util.visiual.KingcmaioaKeyConsts;

import java.util.ArrayList;
import java.util.List;

/**
 * 数据权限过滤条件字段
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.2
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024/10/9
 */
public enum AuthorizeConditionEnum {
    /**
     * 表单主键
     */
    FORMID(DataInterfaceVarConst.FORM_ID, "表单主键"),
    
    /**
     * 用户
     */
    USER(DataInterfaceVarConst.USER, "当前用户"),
    USERANDUNDER(DataInterfaceVarConst.USERANDSUB, "当前用户及下属"),
    USERANDPROGENY(DataInterfaceVarConst.USERANDPROGENY, "当前用户及子孙下属"),
    /**
     * 组织
     */
    ORGANIZE(DataInterfaceVarConst.ORG, "当前组织"),
    ORGANDSUB(DataInterfaceVarConst.ORGANDSUB, "当前组织及子组织"),
    ORGANIZEANDPROGENY(DataInterfaceVarConst.ORGANIZEANDPROGENY, "当前组织及子组织"),
    /**
     * 岗位
     */
    POSITIONID(DataInterfaceVarConst.POSITIONID, "当前岗位"),
    POSITIONANDSUB(DataInterfaceVarConst.POSITIONANDSUB, "当前岗位及子岗位"),
    POSITIONANDPROGENY(DataInterfaceVarConst.POSITIONANDPROGENY, "当前岗位及子岗位"),
    
    /**
     * 当前时间
     */
    CURRENTTIME(DataInterfaceVarConst.CURRENTTIME, "当前时间"),
    /**
     * 任意文本
     */
    TEXT(KingcmaioaKeyConsts.COM_INPUT, "任意文本"),
    DATATIME(KingcmaioaKeyConsts.DATE, "日期选择"),
    INPUTNUMBER(KingcmaioaKeyConsts.NUM_INPUT, "数字输入"),
    COMSELECT(KingcmaioaKeyConsts.COMSELECT, "组织选择"),
    DEPSELECT(KingcmaioaKeyConsts.DEPSELECT, "部门选择"),
    POSSELECT(KingcmaioaKeyConsts.POSSELECT, "岗位选择"),
    ROLESELECT(KingcmaioaKeyConsts.ROLESELECT, "角色选择"),
    GROUPSELECT(KingcmaioaKeyConsts.GROUPSELECT, "分组选择"),
    USERSELECT(KingcmaioaKeyConsts.USERSELECT, "用户选择");
    
    private final String condition;
    
    private final String message;
    
    AuthorizeConditionEnum(String condition, String message) {
        this.condition = condition;
        this.message = message;
    }
    
    public static AuthorizeConditionEnum getByMessage(String condition) {
        for (AuthorizeConditionEnum status : AuthorizeConditionEnum.values()) {
            if (status.getCondition().equals(condition)) {
                return status;
            }
        }
        return null;
    }
    
    public static List<String> getResListType() {
        List<String> resList = new ArrayList<>();
        resList.add(USERANDUNDER.getCondition());
        resList.add(USERANDPROGENY.getCondition());
        resList.add(ORGANIZE.getCondition());
        resList.add(ORGANDSUB.getCondition());
        resList.add(ORGANIZEANDPROGENY.getCondition());
        resList.add(POSITIONID.getCondition());
        resList.add(POSITIONANDSUB.getCondition());
        resList.add(POSITIONANDPROGENY.getCondition());
        return resList;
    }
    
    public String getCondition() {
        return condition;
    }
    
    public String getMessage() {
        return message;
    }
}
