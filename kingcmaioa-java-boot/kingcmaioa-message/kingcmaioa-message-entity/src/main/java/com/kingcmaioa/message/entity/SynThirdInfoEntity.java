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
package com.kingcmaioa.message.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.kingcmaioa.base.entity.SuperExtendEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * 第三方工具的公司-部门-用户同步表模型
 *
 * @版本： V3.1.0
 * @版权： 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @作者： KINGCMAIOA开发平台组
 * @日期： 2021/4/23 17:06
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("base_syn_third_info")
public class SynThirdInfoEntity extends SuperExtendEntity.SuperExtendDEEntity<String> implements Serializable {
    
    /**
     * 第三方类型(1:企业微信;2:钉钉)
     */
    @TableField("F_THIRD_TYPE")
    private Integer thirdType;
    
    /**
     * 数据类型(1:组织(公司与部门);2:用户)
     */
    @TableField("F_DATA_TYPE")
    private Integer dataType;
    
    /**
     * 系统对象ID(公司ID、部门ID、用户ID)
     */
    @TableField("F_SYS_OBJ_ID")
    private String sysObjId;
    
    /**
     * 第三对象ID(公司ID、部门ID、用户ID)
     */
    @TableField("F_THIRD_OBJ_ID")
    private String thirdObjId;
    
    /**
     * 第三对象名称
     */
    @TableField("F_THIRD_NAME")
    private String thirdName;
    
}
