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
package com.kingcmaioa.base.model.print;

import com.alibaba.fastjson2.annotation.JSONField;
import com.kingcmaioa.util.treeutil.SumTree;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 打印模板数树形视图对象
 *
 * @author KINGCMAIOA开发平台组 YY
 * @version V3.2.0
 * @copyright 高玥贸易有限公司
 * @date 2024-09-30
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class PrintDevTreeModel extends SumTree<PrintDevTreeModel> {
    
    /**
     * 分类下模板数量
     */
    private Integer num;
    
    /**
     * 主键_id
     */
    private String id;
    
    /**
     * 名称
     */
    private String fullName;
    
    /**
     * 编码
     */
    private String enCode;
    
    /**
     * 分类
     */
    private String category;
    
    /**
     * 类型
     */
    private Integer type;
    
    /**
     * 描述
     */
    private String description;
    
    /**
     * 排序码
     */
    private Integer sortCode;
    
    /**
     * 有效标志
     */
    private Integer enabledMark;
    
    /**
     * 创建时间
     */
    private Long creatorTime;
    
    /**
     * 创建用户_id
     */
    @JSONField(name = "creatorUserId")
    private String creatorUser;
    
    /**
     * 修改时间
     */
    private Long lastModifyTime;
    
    /**
     * 修改用户_id
     */
    @JSONField(name = "lastModifyUserId")
    private String lastModifyUser;
    
    /**
     * 删除标志
     */
    private Integer deleteMark;
    
    /**
     * 删除时间
     */
    private LocalDateTime deleteTime;
    
    /**
     * 删除用户_id
     */
    private String deleteUserId;
    
    /**
     * 连接数据 _id
     */
    private String dbLinkId;
    
    /**
     * sql语句
     */
    private String sqlTemplate;
    
    /**
     * 左侧字段
     */
    private String leftFields;
    
    /**
     * 打印模板
     */
    private String printTemplate;
    
    /**
     * 通用-将该模板设为通用(0-表单用，1-业务打印模板用)
     */
    private Integer commonUse;
    
    /**
     * 发布范围：1-公开，2-权限设置
     */
    private Integer visibleType;
    
    /**
     * 图标
     */
    private String icon;
    
    /**
     * 图标颜色
     */
    private String iconBackground;
}
