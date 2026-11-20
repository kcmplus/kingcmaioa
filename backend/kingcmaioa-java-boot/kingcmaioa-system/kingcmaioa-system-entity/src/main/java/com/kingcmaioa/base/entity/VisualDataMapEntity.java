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
package com.kingcmaioa.base.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.kingcmaioa.constant.TableFieldsNameConst;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * 大屏地图
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024-09-26 上午9:18
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("visualdata_map")
public class VisualDataMapEntity extends SuperBaseEntity<String> {
    
    /**
     * 名称
     */
    @TableField("F_FULLNAME")
    private String fullName;
    
    /**
     * 编码
     */
    @TableField("F_ENCODE")
    private String enCode;
    
    /**
     * 地图数据
     */
    @TableField("F_Data")
    private String data;
    
    /**
     * 排序
     */
    @TableField("F_SORTCODE")
    private Long sortCode;
    
    /**
     * 有效标识
     */
    @TableField("F_ENABLEDMARK")
    private Integer enabledMark;
    
    /**
     * 创建时间
     */
    @TableField("F_CREATORTIME")
    private Date creatorTime;
    
    /**
     * 创建人
     */
    @TableField("F_CREATORUSERID")
    private String creatorUser;
    
    /**
     * 修改时间
     */
    @TableField("F_LASTMODIFYTIME")
    private Date lastModifyTime;
    
    /**
     * 修改人
     */
    @TableField("F_LASTMODIFYUSERID")
    private String lastModifyUser;
    
    /**
     * 删除标志
     */
    @TableField("F_DELETEMARK")
    private Integer deleteMark;
    
    /**
     * 删除时间
     */
    @TableField("F_DELETETIME")
    private Date deleteTime;
    
    /**
     * 删除人
     */
    @TableField("F_DELETEUSERID")
    private String deleteUserId;
    
    /**
     * 租户id
     */
    @TableField(value = TableFieldsNameConst.F_TENANT_ID, fill = FieldFill.INSERT_UPDATE)
    private String tenantId;
    
}

