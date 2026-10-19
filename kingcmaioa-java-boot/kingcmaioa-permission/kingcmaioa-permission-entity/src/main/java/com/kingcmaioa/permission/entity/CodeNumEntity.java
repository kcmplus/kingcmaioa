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
package com.kingcmaioa.permission.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.kingcmaioa.base.entity.SuperEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author KINGCMAIOA开发平台组
 * @version v6.0.0
 * @copyright 高玥贸易有限公司
 * @date 2025/2/28 11:08:05
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("base_code_num")
public class CodeNumEntity extends SuperEntity<String> {
    
    /**
     * 编码类型：ZZ-组织,GW-岗位，YHZ-用户组，YHJS-用户角色， ZZJS-组织角色，GWJS-岗位角色,SF-身份编码，LC-流程，MH-门户，BDHC-表单回传
     */
    @TableField("F_TYPE")
    private String type;
    
    /**
     * 日期（用户重置序号）
     */
    @TableField("F_DATE_VALUE")
    private Integer dateValue;
    
    /**
     * 编号（1开始）
     */
    @TableField("F_NUM")
    private Integer num;
}
