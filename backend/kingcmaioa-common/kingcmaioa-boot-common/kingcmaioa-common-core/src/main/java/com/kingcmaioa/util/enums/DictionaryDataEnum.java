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
package com.kingcmaioa.util.enums;

import java.util.Arrays;

/**
 * 数据字典分类id
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（https://www.kcm123.com）
 * @date 2024-10-20
 */
public enum DictionaryDataEnum {
    
    BUSINESSTYPE(1, "businessType"),
    /**
     * 数据连接
     */
    SYSTEM_DBLINK(7, "dbType"),
    /**
     * 数据接口
     */
    SYSTEM_DATAINTERFACE(12, "DataInterfaceType"),
    /**
     * 角色类型
     */
    PERMISSION_ROLE(9, "RoleType"),
    /**
     * 分组id
     */
    PERMISSION_GROUP(12, "groupType"),
    /**
     * 企业性质
     */
    ENTERPRISE_NATURE(13, "EnterpriseNature"),
    /**
     * 行业类别
     */
    INDUSTRY_TYPE(14, "IndustryType"),
    /**
     * 性别
     */
    SEX_TYPE(15, "sex"),
    /**
     * 职级
     */
    RANK(16, "Rank"),
    /**
     * 民族
     */
    NATION(17, "Nation"),
    /**
     * 证件类型
     */
    CERTIFICATE_TYPE(18, "certificateType"),
    /**
     * 文化程度
     */
    EDUCATION(19, "Education"),
    
    /**
     * 岗位分类
     */
    POSITION_TYPE(20, "PositionType");
    
    private final Integer type;
    
    private final String dictionaryTypeId;
    
    DictionaryDataEnum(Integer type, String dictionaryTypeId) {
        this.type = type;
        this.dictionaryTypeId = dictionaryTypeId;
    }
    
    /**
     * 获取通过type获取数据字典分类id
     *
     * @param type 类型
     * @return
     */
    public static String getTypeId(Integer type) {
        if (Arrays.asList(1, 2, 3, 4, 5, 6).contains(type)) {
            return BUSINESSTYPE.getDictionaryTypeId();
        } else {
            for (DictionaryDataEnum value : DictionaryDataEnum.values()) {
                if (type.equals(value.getType())) {
                    return value.getDictionaryTypeId();
                }
            }
        }
        return "";
    }
    
    public Integer getType() {
        return type;
    }
    
    public String getDictionaryTypeId() {
        return dictionaryTypeId;
    }
    
}
