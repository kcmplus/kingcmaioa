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
package com.kingcmaioa.visualdata.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * 大屏数据源配置
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024年6月15日
 */
@Data
@TableName("blade_visual_db")
public class VisualDbEntity {
    
    /**
     * 主键
     */
    @TableId("ID")
    private String id;
    
    /**
     * 名称
     */
    @TableField("NAME")
    private String name;
    
    /**
     * 驱动类
     */
    @TableField("DRIVER_CLASS")
    private String driverClass;
    
    /**
     * 连接地址
     */
    @TableField("URL")
    private String url;
    
    /**
     * 用户名
     */
    @TableField("USERNAME")
    private String username;
    
    /**
     * 密码
     */
    @TableField("PASSWORD")
    private String password;
    
    /**
     * 备注
     */
    @TableField("REMARK")
    private String remark;
    
    /**
     * 创建人
     */
    @TableField("CREATE_USER")
    private String createUser;
    
    /**
     * 创建部门
     */
    @TableField("CREATE_DEPT")
    private String createDept;
    
    /**
     * 创建时间
     */
    @TableField("CREATE_TIME")
    private Date createTime;
    
    /**
     * 修改人
     */
    @TableField("UPDATE_USER")
    private String updateUser;
    
    /**
     * 修改时间
     */
    @TableField("UPDATE_TIME")
    private Date updateTime;
    
    /**
     * 状态
     */
    @TableField("STATUS")
    private String status;
    
    /**
     * 是否已删除
     */
    @TableField("IS_DELETED")
    private String isDeleted;
    
    @TableField("SYSTEM_ID")
    private String systemId;
    
    /**
     * 租户id
     */
    @TableField(value = "f_tenant_id", fill = FieldFill.INSERT)
    private String tenantId;
    
}
