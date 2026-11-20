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
package com.kingcmaioa.flowable.enums;

import lombok.Getter;

/**
 * 分流规则（网关类型）
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/4/19 9:21
 */
@Getter
public enum DivideRuleEnum {
    /**
     * 根据条件多分支流转(包容网关)
     */
    INCLUSION("inclusion"),
    /**
     * 根据条件单分支流转（排它网关）
     */
    EXCLUSIVE("exclusive"),
    /**
     * 所有分支都流转（并行网关）
     */
    PARALLEL("parallel"),
    /**
     * 选择分支
     */
    CHOOSE("choose"),
    /**
     * 网关
     */
    GATEWAY("gateway"),
    /**
     * 汇合网关
     */
    CONFLUENCE("confluence");
    
    private final String type;
    
    DivideRuleEnum(String type) {
        this.type = type;
    }
}
